# Live Transcription

A fast, offline, on-device speech-to-text Android app powered by OpenAI Whisper running via `whisper.cpp`.

> Transcribes your voice in near real-time — entirely on-device, no internet required.

---

## Features

- ⚡ **Near-Instantaneous Transcription** — Powered by `whisper.cpp` with native ARM NEON optimizations and 8-bit quantized models
- 🔒 **Fully Offline** — No data leaves your device. No API keys, no cloud.
- 🎙️ **Works with Standard Android Keyboards** — Integrates via the standard Android IME voice input API
- 🌍 **Multilingual Support** — Supports 17+ languages including English, Spanish, French, German, Japanese, Chinese, and more
- 🧠 **Multiple Model Sizes** — Choose between speed and accuracy (Tiny → Small)
- ⚙️ **Simple Settings** — Languages, Model selection, and Advanced options

---

## Demo

### Main Screen
The app opens directly on the transcription testing screen. Tap the microphone to start speaking.

```
┌─────────────────────────────────────┐
│  Live Transcription          ⚙️     │
├─────────────────────────────────────┤
│                                     │
│   [Voice input text appears here]   │
│                                     │
│         ┌──────────────┐            │
│         │  🎙️  Tap     │            │
│         │  to speak    │            │
│         └──────────────┘            │
└─────────────────────────────────────┘
```

### Settings (Gear Icon)
Tap the ⚙️ gear icon in the top right to access:
- **Languages** — Choose your target language(s)
- **Model** — Select Tiny (fastest) or Small (most accurate)
- **Advanced** — Toggle beam search, suppress non-speech, verbose mode

---

## How It Works (Technical)

Live Transcription is fast because it follows three core principles:

1. **Native C++ Engine** — Inference runs in compiled C++ (`whisper.cpp`) via JNI, not in the JVM
2. **8-bit Quantized Models** — Models are compressed from FP32 → Q8_0 (4x smaller, 3-4x faster)
3. **Memory Mapping** — The model file is memory-mapped directly to native memory (zero-copy load)

```
Audio (PCM 16kHz)
       │
       ▼
  AudioRecognizer.kt (Kotlin)
       │
       ▼
  WhisperGGML.kt → JNI Bridge
       │
       ▼
  whisper.cpp (Native C++)
  ├── ARM NEON SIMD acceleration
  ├── 8-bit quantized weights (Q8_0)
  └── whisper_full() inference
       │
       ▼
  Transcription result (String)
```

---

## Supported Languages

English, Chinese, German, Spanish, Russian, French, Portuguese, Korean, Japanese, Turkish, Polish, Italian, Swedish, Dutch, Catalan, Finnish, Indonesian

---

## Keyboard Compatibility

This app integrates with standard Android IME voice input. Compatible keyboards include:

| Keyboard | Status |
|----------|--------|
| HeliBoard | ✅ Supported |
| FlorisBoard | ✅ Supported |
| AnySoftKeyboard | ✅ Supported |
| Unexpected Keyboard (v1.23+) | ✅ Supported |
| AOSP Keyboard (LineageOS etc.) | ✅ Supported |
| Microsoft SwiftKey | ✅ Supported |
| Grammarly Keyboard | ✅ Supported |
| Gboard | ❌ Hardcoded to Google Voice Input |
| Samsung Keyboard | ❌ Hardcoded to Samsung/Google only |

---

## Build

Open in Android Studio (Ladybug or newer) and sync Gradle. Or via command line:

```bash
./gradlew assembleDevSameIdRelease
```

Install on device:
```bash
adb install app/build/outputs/apk/devSameId/release/app-devSameId-release.apk
```

> **Note:** The first launch will download the default Whisper model. Ensure you have ~200MB of free storage.

---

## Requirements

- Android 7.0+ (API 24)
- ARM64 device (all modern phones)
- ~200MB storage for default model

---

## Credits

This project builds on the work of:
- [OpenAI Whisper](https://github.com/openai/whisper/) — the underlying speech recognition model
- [whisper.cpp](https://github.com/ggerganov/whisper.cpp) — the fast C++ inference engine by Georgi Gerganov
- [android-vad](https://github.com/Konovalov-Nik/android-vad) — Voice Activity Detection by Georgiy Konovalov
- [PocketFFT](https://gitlab.mpcdf.mpg.de/mtr/pocketfft) — FFT library by Max-Planck-Society

---

## License

Licensed under the [FUTO Source First License 1.0](LICENSE.md)