<p align="center">
  <img src="docs/logo.png" alt="LaBLEr" width="120">
</p>

<h1 align="center">LaBLEr</h1>

LaBLEr is a label printer app for Bluetooth Low Energy thermal label printers of the Marklife family (P15, P12, L13). Design your own labels right on your phone with text, symbols and frames, save them as templates, and print them again anytime.

It talks to the printer directly over Bluetooth LE, with no account, no cloud, and no vendor app.

## Install

[<img src="https://f-droid.org/badge/get-it-on.png" alt="Get it on F-Droid" height="80">](https://f-droid.org/packages/io.github.toolicious.labler/)

F-Droid is the recommended way to install LaBLEr. It builds the app from source, signs it, and keeps it up to date for you. LaBLEr has no update check of its own (it has no `INTERNET` permission), so a store or an updater is the only way to hear about a new version.

New versions appear in the [latest GitHub release](https://github.com/toolicious/labler/releases/latest) first, a few days before F-Droid rebuilds them. If you prefer that APK directly, [Obtainium](https://github.com/ImranR98/Obtainium) can watch the releases and keep it updated for you.

Pick one source and stay with it: the F-Droid build is signed with F-Droid's key and the GitHub APK with the project's own, so Android will not update one over the other. Switching sources means uninstalling first, so export your templates beforehand.

## Screenshots

<p align="center">
  <a href="docs/overview.png"><img src="docs/overview.png" alt="Label library" height="470"></a>
  <a href="docs/editor.png"><img src="docs/editor.png" alt="Editor with the outline renderer" height="470"></a>
  <a href="docs/codes.png"><img src="docs/codes.png" alt="QR codes and barcodes in the editor" height="470"></a>
  <br>
  <sub>Your label library, the outline renderer, and QR codes / barcodes (click to enlarge)</sub>
</p>

<p align="center">
  <img src="docs/printed.jpg" alt="A label printed on the P15" width="600">
  <br>
  <sub>A label designed in the app, printed on the P15</sub>
</p>

## Features

- **Design on your phone:** multi-line text (size, bold / italic / underline, alignment, several bundled fonts plus your own TTF and OTF files), symbols, emoji and over 2000 searchable icons, frames (rectangle, rounded, horizontal or vertical lines), imported images, and **QR codes and barcodes** (Code 128, EAN-13, UPC-A, Code 39, ITF, each with an optional caption) with typed QR content for links, Wi-Fi, email, phone, and contacts.
- **Direct-manipulation editor:** pinch to zoom and pan, tap to select, drag to move, resize from the corner, and rotate, with snapping to the center, the edges, and other elements. Whatever an element lines up with is highlighted while you drag, so you can see which object it aligned to and which of its edges was matched. Double tap and keep the second tap held to drag an element freely, without snapping, when you need pixel-exact placement. Symbols, emoji, and imported images are rendered for the 1-bit thermal head either as a clean **outline** or with dithering. The outline comes in two styles, **Graphic** (region tracing, best for logos and emoji) and **Photo** (Canny edge detection, best for photos), with an optional **Smooth** pass and an **Invert** toggle; the dithering alternatives are a hard threshold or Floyd-Steinberg / Atkinson, with adjustable sensitivity, line thickness, and contrast.
- **Templates:** save, rename, duplicate, and delete; mark favorites; search; export or import a single label as a JSON file, or back up and restore the whole library at once (with a choice to replace or add on import).
- **Placeholders:** drop in the date, the time, a running number, or a free-text value you are asked for at print time. The running number counts up per copy for serial labels.
- **Exact preview and printing:** a 1-bit preview shows precisely what will be printed. Pick the number of copies and die-cut or continuous media, and watch the progress.
- **Print history:** every print is logged and can be reproduced exactly.
- **Stays connected:** reconnects to your saved printer automatically; when the printer reports it, its battery, model, firmware, and hardware version appear in the printer settings.
- **Localized:** per-app language switcher, Material 3 design, light and dark following the system.

## Supported printers

Three families, each with its own print-head geometry:

- **Marklife P15, P12, L13** thermal label printers, 12 mm tape and a 96-dot print head. Only the P15 is verified on-device so far; the other two use the same protocol.
- **GOOJPRT PT-210**, continuous 58 mm receipt rolls and a 384-dot (48 mm) print head.
- **Dymo LetraTag 200B**, 12 mm tape and a 30-dot print head. Implemented from the published protocol description and not yet verified on-device, so treat it as untested.

A label remembers which printer it was designed for, so its rendering matches that printer's print-head resolution. Existing labels stay Marklife labels and are unaffected.

Requires Android 8.0 (API 26) or newer and a device with Bluetooth Low Energy.

## Building from source

The project uses the Gradle wrapper and a JDK 17 or newer (the JBR bundled with Android Studio works well).

```bash
# Point JAVA_HOME at a JDK, e.g. the Android Studio JBR:
export JAVA_HOME="/path/to/Android Studio/jbr"

# Debug APK:
./gradlew :app:assembleDebug

# Golden-byte unit tests for the protocol module:
./gradlew :printer:test
```

The release build shrinks with R8 (`./gradlew :app:assembleRelease`) to an APK of about 3 MB.

## Project layout

- **`:printer`** is pure Kotlin/JVM with no Android dependencies: the printer protocol, image packing, and print-job building, covered by golden-byte unit tests. It is an independent, from-scratch implementation and bundles no third-party code.
- **`:app`** is the Android app: a single-Activity Jetpack Compose UI (Material 3), Room for templates and print history, DataStore for settings, and kotlinx.serialization for templates and JSON export/import.

## Localization

Available in Chinese (Simplified), Dutch, English, French, German, Italian, Japanese, Polish, Portuguese (Brazil), Russian, Spanish, Turkish, and Ukrainian.

## Privacy

LaBLEr is a fully local app. It talks only to the printer over Bluetooth LE, never to the network. Specifically:

- **No `INTERNET` permission.** It is not declared in the manifest, so the OS will not let the process open a socket. No account, no cloud, no analytics, no crash reporting, no auto-update check, no phone-home.
- **No data collection.** Your templates, print history, and settings live in the app's private storage on the device (Room and DataStore) and never leave it. Export and import go through a file you pick yourself.
- **Permissions, only what a feature needs:**
  - On Android 12 and newer: `BLUETOOTH_SCAN` (with `neverForLocation`) and `BLUETOOTH_CONNECT`, to find the printer and talk to it.
  - On Android 11 and older: `BLUETOOTH` / `BLUETOOTH_ADMIN`, plus `ACCESS_FINE_LOCATION` because the OS required a location permission for any Bluetooth LE scan back then. These are capped to those versions and are never used for location.

The source is open, so you can verify.

## License

[GPLv3-or-later](./LICENSE) (GNU General Public License, version 3 or later). Fork freely; any modified version you distribute must stay under GPL and ship its source.

### Bundled fonts

The label fonts that ship with the app are unmodified originals from [Google Fonts](https://github.com/google/fonts), all licensed under the [SIL Open Font License 1.1](https://openfontlicense.org):

- [Caveat](https://fonts.google.com/specimen/Caveat), copyright 2014 The Caveat Project Authors
- [Comfortaa](https://fonts.google.com/specimen/Comfortaa), copyright 2011 The Comfortaa Project Authors
- [Oswald](https://fonts.google.com/specimen/Oswald), copyright 2016 The Oswald Project Authors
- [Pacifico](https://fonts.google.com/specimen/Pacifico), copyright 2018 The Pacifico Project Authors
- [Zilla Slab](https://fonts.google.com/specimen/Zilla+Slab), copyright 2017 The Mozilla Foundation

The full copyright notices and license texts ship inside the app in [`app/src/main/assets/licenses/fonts.txt`](app/src/main/assets/licenses/fonts.txt).

### Bundled icons

The icon tab of the symbol picker draws on the unmodified [Material Icons](https://github.com/google/material-design-icons) font by Google, licensed under the [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0). Its search runs on the icon names and keywords from Google's own [icon metadata](https://fonts.google.com/metadata/icons), which are English. Notice and license text ship inside the app in [`app/src/main/assets/licenses/icons.txt`](app/src/main/assets/licenses/icons.txt).

Beyond those, you can add your own TTF and OTF files under Settings, Fonts. They are copied into the app's private storage and stay on the device, so backups and exported templates carry only the font name. A template whose font is not installed renders in a default font and picks its own font back up as soon as you add it again.

## Thanks

With thanks to the open-source Chrome web app [BleWebler](https://github.com/josb25/BleWebler), which made the P15 protocol accessible, and to [dymo-bluetooth](https://github.com/ysfchn/dymo-bluetooth) for documenting the LetraTag 200B protocol.
