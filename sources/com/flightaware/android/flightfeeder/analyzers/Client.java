/*
 * Originally from FlightAware ADSB Flight Scanner for Android
 * Copyright (C) FlightAware, LLC
 * Licensed under the GNU General Public License, version 2 (GPLv2).
 *
 * This file has been modified by ebctech (https://github.com/ebc81), 2024-2025.
 * Modifications:
 *   - Entire class body commented out; TCP client functionality
 *     is now handled by eu.ebctech.dump1090.export.client.ExportClientWorker
 *
 * Source of modified GPLv2 components:
 * https://github.com/ebc81/dump1090andro-gpl-sources
 */
package com.flightaware.android.flightfeeder.analyzers;
/*
import java.io.OutputStream;
import java.net.Socket;

public class Client {

	private volatile boolean mConnected = true;
	private final Socket mSocket;

	public Client(Socket socket) {
		mSocket = socket;
	}

	public void close() {
		if (mSocket != null) {
			try {
				mSocket.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public boolean isConnected() {
		return mConnected;
	}

	public void send(final byte[] bytes) {
		new Thread() {
			@Override
			public void run() {
				try {
					OutputStream out = mSocket.getOutputStream();
					out.write(bytes);
					out.flush();
				} catch (Exception e) {
					e.printStackTrace();

					mConnected = false;
				}
			}
		}.start();
	}
}
*/