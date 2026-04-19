/*
 * Originally from FlightAware ADSB Flight Scanner for Android
 * Copyright (C) FlightAware, LLC
 * Licensed under the GNU General Public License, version 2 (GPLv2).
 *
 * This file has been modified by ebctech (https://github.com/ebc81), 2024-2025.
 * Modifications:
 *   - Removed FlightAware App, MainActivity, BuildConfig imports
 *   - Added eu.ebctech.dump1090 export queue integration
 *     (ExportManager, ExportMessage, ExportBaseStationServerMessageQueue,
 *      ExportBeastServerMessageQueue, ExportClientMessageQueue, ExportFileMessageQueue)
 *   - Replaced Intent broadcast with GlobalServiceStatus notification
 *   - Replaced System.out.println with LoggerEbc
 *   - Relocated MovingAverage import to analyzers.util sub-package
 *
 * Source of modified GPLv2 components:
 * https://github.com/ebc81/dump1090andro-gpl-sources
 */
package com.flightaware.android.flightfeeder.analyzers.dump1090;

import android.os.SystemClock;


import com.flightaware.android.flightfeeder.analyzers.Aircraft;
import com.flightaware.android.flightfeeder.analyzers.Analyzer;
import com.flightaware.android.flightfeeder.analyzers.util.MovingAverage;


import eu.ebctech.dump1090.databindings.GlobalServiceStatus;
import eu.ebctech.dump1090.export.ExportManager;
import eu.ebctech.dump1090.export.ExportMessage;
import eu.ebctech.dump1090.export.basestation.ExportBaseStationServerMessageQueue;
import eu.ebctech.dump1090.export.beast.ExportBeastServerMessageQueue;
import eu.ebctech.dump1090.export.client.ExportClientMessageQueue;
import eu.ebctech.dump1090.export.file.ExportFileMessageQueue;
import eu.ebctech.dump1090.tools.LoggerEbc;

public class DecodeFramesThread extends Thread {

	public DecodeFramesThread() {
		setName("DecodeAdsbFramesThread");
	}

	@Override
	public void run() {
		LoggerEbc.i("DecodeFramesThread: Started decoding mode-s messages.");


		// Start a child thread to compute the frame rate at 1 Hertz
		Thread thread = new Thread() {
			public void run() {
				while (!Dump1090.sExit) {
					MovingAverage.addSample(Analyzer.sFrameCount);
					Analyzer.sFrameCount = 0;

					SystemClock.sleep(1000);
				}
			}
		};
		thread.setName("MovingAverage");
		thread.start();

		//Intent intent = new Intent(MainActivity.ACTION_UPDATE_RX);

		while (!Dump1090.sExit) {
			ModeSMessage message = ModeSMessageQueue.take();

			if (message == null)
				continue;

			Aircraft aircraft = Decoder.decodeModeS(message);

			if (aircraft == null)
				continue;

			Analyzer.sFrameCount++;

			//LoggerEbc.i("######################################## Aircarft "+aircraft.getIcao());

			//App.sBroadcastManager.sendBroadcast(intent);
			GlobalServiceStatus.Companion.getInstance().set_NotificationNewAirplaneAvaliable(false);





			if (ExportManager.Companion.getExport_baseStationServerEnabled() || ExportManager.Companion.getExport_ClientEnabled() || ExportManager.Companion.getExport_baseStationFileEnabled())
			{
				ExportMessage expMsg = new ExportMessage();
				expMsg.setModeSMessage(message);
				expMsg.setAircraft(aircraft);

				if ( ExportManager.Companion.getExport_baseStationServerEnabled())
				{
					ExportBaseStationServerMessageQueue.offer(expMsg);
				}
				if ( ExportManager.Companion.getExport_ClientEnabled())
				{
					ExportClientMessageQueue.offer(expMsg);
				}

				if ( ExportManager.Companion.getExport_baseStationFileEnabled() && ExportManager.Companion.getExport_baseStationFileReduceData() == false)
				{
					ExportFileMessageQueue.offer(expMsg);
				}

			}

			long now = SystemClock.uptimeMillis();

			if (!aircraft.isReady(now))
				continue;

			// Maybe to the file export here to reduce the data
			if ( ExportManager.Companion.getExport_baseStationFileEnabled() && ExportManager.Companion.getExport_baseStationFileReduceData() == true)
			{
				ExportMessage expMsg = new ExportMessage();
				expMsg.setModeSMessage(message);
				expMsg.setAircraft(aircraft);
				aircraft.setTimeStampFileExport(now);
				ExportFileMessageQueue.offer(expMsg);
			}

			Analyzer.computeRange(aircraft);

			int altitude = aircraft.getAltitude();
			Integer vertRate = aircraft.getVerticalRate();
			Integer headingDelta = aircraft.getHeadingDelta();
		}

		LoggerEbc.i("DecodeFramesThread: Stopped decoding mode-s messages.");

	}
}