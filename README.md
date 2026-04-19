# dump1090andro-gpl-sources

**GPLv2 Source Code Offer for Dump1090 for Android**

This repository fulfills the written offer requirement of the
**GNU General Public License, version 2 (GPLv2)** for the
[Dump1090 for Android](https://github.com/ebc81/dump1090andro) application.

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

| File | Modification |
|------|-------------|
| `analyzers/Aircraft.java` | Added file export timestamp tracking |
| `analyzers/Analyzer.java` | Removed USB/LocationService logic; stubbed `computeRange()` |
| `analyzers/AvrFormatActiveMessageQueue.java` | Renamed from `AvrFormatMessageQueue`; queue size reduced |
| `analyzers/Client.java` | Class body commented out; replaced by custom export layer |
| `analyzers/NanoWebServer.java` | Service references updated to ebctech classes |
| `analyzers/util/MovingAverage.java` | Relocated from `flightfeeder.util` to `analyzers.util` |
| `analyzers/dump1090/Decoder.java` | Import updates; MAX_RANGE extended to 300 nm |
| `analyzers/dump1090/DecodeFramesThread.java` | Integrated multi-format export queues; removed Intent broadcast |
| `analyzers/dump1090/Dump1090.java` | Removed USB/RTL-SDR; replaced with `startEbc()`/`stopEbc()` |

---

## Source Layout

```
sources/com/flightaware/android/flightfeeder/analyzers/
├── Aircraft.java
├── Analyzer.java
├── AvrFormatActiveMessageQueue.java
├── Client.java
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

## License

All files in `sources/` are licensed under the
**GNU General Public License, version 2 (GPLv2)**.

See [COPYING](COPYING) for the full license text.

Note: `NanoHTTPD.java` is embedded from the
[NanoHTTPD project](https://github.com/NanoHttpd/nanohttpd) under the
Modified BSD Licence. Its copyright header is preserved in the file.

---

## Contact

For questions about this source release: open an issue on
[github.com/ebc81/dump1090andro](https://github.com/ebc81/dump1090andro)
