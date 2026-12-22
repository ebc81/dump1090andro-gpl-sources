# dump1090andro-gpl-sources

**GPLv2 Source Code Offer for Dump1090 for Android**

This repository fulfills the written offer requirement of the
**GNU General Public License, version 2 (GPLv2)** for the
**Dump1090 for Android** application, available on Google Play:

> **https://play.google.com/store/apps/details?id=eu.ebctech.dump1090**

---

## What is this?

The Dump1090 for Android app incorporates source code from
[FlightAware ADSB Flight Scanner for Android](https://github.com/flightaware/adsb-flight-scanner-android),
licensed under GPLv2.

Under **GPLv2 Section 3(b)**, distributors of applications that contain
GPLv2-licensed code must make the complete corresponding source code
available. This repository contains all modified and unmodified GPLv2
components used in Dump1090 for Android.

---

## Upstream Source

| | |
|---|---|
| **Original project** | [flightaware/adsb-flight-scanner-android](https://github.com/flightaware/adsb-flight-scanner-android) |
| **Original copyright** | Copyright (C) 2014-2016, FlightAware LLC |
| **Original license** | GNU General Public License, version 2 |

---

## Modifications Summary

The following files were modified from the original FlightAware project.
Each file contains a prominent notice of modification per GPLv2 §2(a).

### Modified from original

| File | Modification compared to original |
|------|----------------------------------|
| `analyzers/Aircraft.java` | Added per-aircraft file-export timestamp field and accessors; removed unused `mMessage` field and its accessor methods; made `mSignalStrengthCache` `final`; ICAO addresses keep their leading zeros |
| `analyzers/Analyzer.java` | Removed `getDeviceName()` USB-path utility method; removed `sRange` and `sReadThread` fields; stubbed `computeRange()` to a no-op (range computation delegated to application layer); removed `LocationService` and `android.location` imports |
| `analyzers/AvrFormatActiveMessageQueue.java` | Renamed from original `AvrFormatMessageQueue`; reduced internal queue capacity |
| `analyzers/Client.java` | Original TCP client implementation stubbed out; class skeleton retained for binary compatibility |
| `analyzers/NanoWebServer.java` | Replaced `FlightAware App` and `LocationService` direct references with `AnalyzerBridge.getLocation()` for decoupled location access; removed `BuildConfig` import |
| `analyzers/util/MovingAverage.java` | Relocated from `com.flightaware.android.flightfeeder.util` to `analyzers.util` sub-package |
| `analyzers/dump1090/Decoder.java` | Extended `MAX_RANGE` constant from 250 nm to 300 nm; replaced `LocationService` and `BuildConfig` references with `AnalyzerBridge` interface calls; no longer decodes the DF5 identity (squawk) field as an altitude; fixed the sign of the selected heading (type 29, subtype 1); starts with a new `Aircraft` after the stall timeout |
| `analyzers/dump1090/DecodeFramesThread.java` | Replaced `FlightAware App` / `MainActivity` local-broadcast mechanism with `AnalyzerBridge.getStatusNotifier()` for decoded-aircraft notification; added export dispatch via `AnalyzerBridge.getExportDispatcher()`; replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()`; updated `MovingAverage` import to `analyzers.util` |
| `analyzers/dump1090/DetectModeSThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()`; added raw-frame export dispatch via `AnalyzerBridge.getExportDispatcher()`; fixed an integer overflow in the signal power |
| `analyzers/dump1090/Dump1090.java` | Removed USB hardware and RTL-SDR integration (`UsbManager`, `UsbDevice`, `RtlTcp`, `RtlTcpProcessListener`); replaced static `start(UsbManager, UsbDevice)` / `stop()` with instance methods for TCP-based socket data input; removed `BuildConfig` import |
| `analyzers/dump1090/GetRtlSdrDataThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()` |
| `analyzers/dump978/ConvertToPhiThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()` |
| `analyzers/dump978/DecodeFramesThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()` |
| `analyzers/dump978/DetectFramesThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()` |
| `analyzers/dump978/GetRtlSdrDataThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()` |
| `analyzers/dump978/ReadTestDataFileThread.java` | Replaced `BuildConfig.DEBUG` with `AnalyzerBridge.isDebug()` |

### New files (added 2025 — interface decoupling layer)

These files are **new additions** within the GPLv2 component, carrying GPLv2 headers.
They define a stable interface boundary between the FlightAware analyzer components
and the surrounding application layer, eliminating all direct compile-time dependencies
on application-specific classes from within the analyzer code.

| File | Purpose |
|------|---------|
| `analyzers/AnalyzerBridge.java` | Static registry providing no-op fallbacks for all interfaces; concrete implementations are registered by the application at startup |
| `analyzers/ILocationProvider.java` | Interface: `getLocation() → LatLng?` |
| `analyzers/IAnalyzerLogger.java` | Interface: `d/i/e()` log methods |
| `analyzers/IAnalyzerStatusNotifier.java` | Interface: `onNewAircraftDecoded()` |
| `analyzers/IAnalyzerExportDispatcher.java` | Interface: `onRawFrameDetected()`, `onAircraftUpdated()`, `onReadyAircraftUpdated()` |

---

## Source Layout

```
sources/com/flightaware/android/flightfeeder/analyzers/
├── Aircraft.java
├── Analyzer.java
├── AnalyzerBridge.java          ← NEW (2025, GPLv2 boundary refactoring)
├── AvrFormatActiveMessageQueue.java
├── Client.java
├── IAnalyzerExportDispatcher.java ← NEW (2025, GPLv2 boundary refactoring)
├── IAnalyzerLogger.java          ← NEW (2025, GPLv2 boundary refactoring)
├── IAnalyzerStatusNotifier.java  ← NEW (2025, GPLv2 boundary refactoring)
├── ILocationProvider.java        ← NEW (2025, GPLv2 boundary refactoring)
├── NanoHTTPD.java
├── NanoWebServer.java
├── RawPosition.java
├── RecentAircraftCache.java
├── util/
│   └── MovingAverage.java
├── dump1090/
│   ├── ComputeMagnitudeVectorThread.java
│   ├── Decoder.java
│   ├── DecodeFramesThread.java
│   ├── DetectModeSThread.java
│   ├── Dump1090.java
│   ├── ErrorInfo.java
│   ├── GetRtlSdrDataThread.java
│   ├── MagnitudeVectorQueue.java
│   ├── ModeSMessage.java
│   ├── ModeSMessageQueue.java
│   └── RtlSdrDataQueue.java
└── dump978/
    ├── ConvertToPhiThread.java
    ├── DecodeFramesThread.java
    ├── Decoder.java
    ├── DetectFramesThread.java
    ├── Dump978.java
    ├── Fec.java
    ├── FrameQueue.java
    ├── GetRtlSdrDataThread.java
    ├── PhiQueue.java
    ├── ReadTestDataFileThread.java
    └── RtlSdrDataQueue.java
```

---

## How to Build these Components

GPLv2 requires providing source code with enough context to compile it.
These components are part of an Android application. The information below
lets any developer compile these files.

### Requirements

| Tool | Version |
|------|---------|
| Android Studio | Ladybug or newer |
| Android Gradle Plugin | 9.x (built with 9.3.1 on Gradle 9.7.0) |
| compileSdk | 36 |
| minSdk | 24 (Android 7.0) |
| Java source compatibility | Java 17 |

### Package context

All sources live under the package root:
```
com.flightaware.android.flightfeeder.analyzers
```

They depend only on:
- **Android SDK** (standard `android.*` APIs)
- **Google Play Services Maps** (`com.google.android.gms:play-services-maps`) — for `com.google.android.gms.maps.model.LatLng` used in `ILocationProvider`
- Each other within the `com.flightaware.android.flightfeeder` package tree

`LatLng` is the only external type used in the interface files; all other classes require only the Android SDK.

### Compiling

1. Create a new Android project in Android Studio (or add to an existing one).
2. Copy the `sources/com/` tree into `app/src/main/java/`.
3. Set `compileSdk 36` and `minSdk 24` in `app/build.gradle`.
4. Build with:
   ```bash
   ./gradlew assembleDebug
   ```

The classes compile stand-alone. Full integration additionally requires
an implementation of the `AnalyzerBridge` interfaces (registered at startup
from the application layer). The five new interface/bridge files
(`AnalyzerBridge.java`, `ILocationProvider.java`, `IAnalyzerLogger.java`,
`IAnalyzerStatusNotifier.java`, `IAnalyzerExportDispatcher.java`) have
**no dependencies** on application-specific packages and compile with only
the Android SDK and Google Play Services Maps
(`com.google.android.gms:play-services-maps`) for the `LatLng` type.

---

## License

All files in `sources/` are licensed under the
**GNU General Public License, version 2 (GPLv2)**.

See [COPYING](COPYING) for the full license text.

Note: `NanoHTTPD.java` is embedded from the
[NanoHTTPD project](https://github.com/NanoHttpd/nanohttpd) under the
Modified BSD Licence. Its copyright header is preserved in the file.

---

## Contact

For questions about this source release, open an issue in this repository
or find the app on Google Play:

> https://play.google.com/store/apps/details?id=eu.ebctech.dump1090
