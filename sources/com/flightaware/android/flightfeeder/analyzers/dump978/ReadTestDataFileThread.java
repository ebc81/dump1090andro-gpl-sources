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

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;

import com.flightaware.android.flightfeeder.analyzers.AnalyzerBridge;

//import com.flightaware.android.flightfeeder.BuildConfig;

public class ReadTestDataFileThread extends Thread {
	public static final int BUFFER_SIZE = 128 * 1024;

	public ReadTestDataFileThread() {
		setName("ReadTestDataFileThread");
	}

	@Override
	public void run() {
		if (AnalyzerBridge.isDebug())
			System.out.println("Started reading test data file");

		BufferedInputStream stream = null;

		try {
			File file = new File("/mnt/sdcard", "sample1843.bin");
			FileInputStream fis = new FileInputStream(file);
			stream = new BufferedInputStream(fis);

			byte[] buffer = new byte[BUFFER_SIZE];

			int length = 0;

			while (!Dump978.sExit) { // && length != BUFFER_SIZE) {
				length = stream.read(buffer);

				if (length == -1)
					break;

				RtlSdrDataQueue.offer(Arrays.copyOf(buffer, length));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (stream != null) {
				try {
					stream.close();
				} catch (Exception e) {
					// swallow
				}
			}
		}

		if (AnalyzerBridge.isDebug())
			System.out.println("Stopped reading test data file");
	}
}
