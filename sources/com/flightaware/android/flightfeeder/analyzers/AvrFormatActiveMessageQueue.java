/*
 * Originally from FlightAware ADSB Flight Scanner for Android
 * as AvrFormatMessageQueue.java
 * Copyright (C) FlightAware, LLC
 * Licensed under the GNU General Public License, version 2 (GPLv2).
 *
 * This file has been modified by ebctech (https://github.com/ebc81), 2024-2025.
 * Modifications:
 *   - Renamed class from AvrFormatMessageQueue to AvrFormatActiveMessageQueue
 *   - Reduced queue capacity from 100 to 80 elements
 *   - Reorganized imports
 *
 * Source of modified GPLv2 components:
 * https://github.com/ebc81/dump1090andro-gpl-sources
 */
package com.flightaware.android.flightfeeder.analyzers;

import com.flightaware.android.flightfeeder.analyzers.dump1090.ModeSMessage;

import java.util.concurrent.LinkedBlockingQueue;

public class AvrFormatActiveMessageQueue {
    private static final LinkedBlockingQueue<ModeSMessage> sMessageQueue = new LinkedBlockingQueue<ModeSMessage>(
            80);
    public static void offer(ModeSMessage message) {
        if (message != null)
            while (!sMessageQueue.offer(message))
                sMessageQueue.poll();
    }

    public static ModeSMessage take() {
        try {
            return sMessageQueue.take();
        } catch (Exception e) {
            // swallow
            return null;
        }
    }

    public static int size() {
        return sMessageQueue.size();
    }

    public static void clear() {
        sMessageQueue.clear();
    }
}
