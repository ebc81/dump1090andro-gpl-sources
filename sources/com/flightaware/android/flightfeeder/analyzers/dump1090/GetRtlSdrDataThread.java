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
 */package com.flightaware.android.flightfeeder.analyzers.dump1090;

import java.io.InputStream;
import java.net.Socket;
import java.util.Arrays;

import javax.net.SocketFactory;

import android.os.SystemClock;

import com.flightaware.android.flightfeeder.analyzers.AnalyzerBridge;


public class GetRtlSdrDataThread extends Thread {
	public static final int BUFFER_SIZE = 256 * 1024;

	public GetRtlSdrDataThread() {
		setName("GetRtlSdrDataThread");
	}

	@Override
	public void run() {
		if (AnalyzerBridge.isDebug())
			System.out.println("Started reading RTLSDR data socket");

		Socket socket = null;
		long maxWait = 3000;
		long waited = 0;



		try {
			while (socket == null && waited < maxWait) {
				SystemClock.sleep(100);
				try {
					socket = SocketFactory.getDefault().createSocket(
							"127.0.0.1", 1234);
				} catch (Exception e) {
					// swallow
					if (socket != null) {
						socket.close();
						socket = null;
					}
				} finally {
					waited += 100;
				}
			}

			InputStream stream = socket.getInputStream();

			byte[] buffer = new byte[BUFFER_SIZE];

			while (!Dump1090.sExit) {
				RtlSdrDataQueue
						.offer(Arrays.copyOf(buffer, stream.read(buffer)));
			}
		} catch (Exception e) {
			// swallow;
		} finally {
			if (socket != null) {
				try {
					socket.close();
				} catch (Exception e) {
					// swallow
				}
			}
		}

		if (AnalyzerBridge.isDebug())
			System.out.println("Stopped reading RTLSDR data socket");
	}
}
