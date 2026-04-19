/*
 * Originally from FlightAware ADSB Flight Scanner for Android
 * Copyright (C) FlightAware, LLC
 * Licensed under the GNU General Public License, version 2 (GPLv2).
 *
 * This file has been modified by ebctech (https://github.com/ebc81), 2025.
 * Modifications:
 *   - Replaced eu.ebctech.dump1090.BuildConfig.DEBUG with AnalyzerBridge.isDebug() (GPLv2 boundary refactoring, 2025)
 *
 * Source of modified GPLv2 components:
 * https://github.com/ebc81/dump1090andro-gpl-sources
 */package com.flightaware.android.flightfeeder.analyzers.dump978;

import android.os.SystemClock;


import com.flightaware.android.flightfeeder.analyzers.Aircraft;
import com.flightaware.android.flightfeeder.analyzers.Analyzer;
import com.flightaware.android.flightfeeder.analyzers.util.MovingAverage;

import com.flightaware.android.flightfeeder.analyzers.AnalyzerBridge;


public class DecodeFramesThread extends Thread {
	public DecodeFramesThread() {
		setName("DecodeUatFramesThread");
	}

	@Override
	public void run() {
		if (AnalyzerBridge.isDebug())
			System.out.println("Started decoding uat frames");

		// Start a child thread to compute the frame rate at 1 Hertz
		Thread thread = new Thread() {
			public void run() {
				while (!Dump978.sExit) {
					MovingAverage.addSample(Analyzer.sFrameCount);
					Analyzer.sFrameCount = 0;

					SystemClock.sleep(1000);
				}
			}
		};
		thread.setName("MovingAverage");
		thread.start();

		//Intent intent = new Intent(MainActivity.ACTION_UPDATE_RX);
		//  TO DO ebc

		while (!Dump978.sExit) {
			int[] frame = FrameQueue.take();

			if (frame == null)
				continue;

			Aircraft aircraft = Decoder.decodeUatFrame(frame);

			if (aircraft == null)
				continue;

			Analyzer.sFrameCount++;

			//App.sBroadcastManager.sendBroadcast(intent);
			// ebc TO DO

			long now = SystemClock.uptimeMillis();
			if (!aircraft.isReady(now))
				continue;

			Analyzer.computeRange(aircraft);

			int altitude = aircraft.getAltitude();
			Integer vertRate = aircraft.getVerticalRate();
			Integer headingDelta = aircraft.getHeadingDelta();
		}

		if (AnalyzerBridge.isDebug())
			System.out.println("Stopped decoding uat frames");
	}
}
