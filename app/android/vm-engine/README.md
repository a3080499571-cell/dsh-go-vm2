# vm-engine — Wayondroid engine imported into DSH Go

This directory is the `app/android/vm-engine` Gradle library module used by the
`vm` branch of dsh-go-vm2. It carries the rootless Android-in-Android engine
from **[Wayondroid](https://github.com/yoro1836/wayondroid)** (upstream author:
LEE JAE YONG / yoro1836), integrated into DSH Go so that DSH Go can boot
Waydroid LineageOS 20 (Android 13) images inside a normal, unrooted Android app.

This is a **downstream integration**, not an upstream Wayondroid release. The
engine keeps its upstream package name `com.hexadecinull.vineos` and its native
namespace `vine`; it is not maintained by, affiliated with, or endorsed by
DeepSeek or the DSH Go upstream.

## Upstream source

| Item | Value |
|---|---|
| Project | Wayondroid — a second Android inside an ordinary app, without root |
| Repository | https://github.com/yoro1836/wayondroid |
| Imported revision | `99f64b19a62500f03ee3b82175fe06ebcf54299c` (`main`, 2026-10-25) |
| Upstream license | GPL-3.0 (`LICENSE` at the repository root of the upstream project) |
| Upstream `tawcroot/` | tawcroot — fast rootless chroot via systrap, MIT (Copyright (c) 2026 Sophie Winter) |

The upstream revision was imported into `app/android/vm-engine/` by commit
`020e5563` ("feat(vm): M2-2 — import Wayondroid engine sources into vm-engine
library module"), with build fixes in `01d3886e`, `747cca02`, `84f6a5ea` and
`fca79edd`.

## File mapping

The upstream project is an Android **application** module; here it is an
Android **library** module. The correspondence is:

| This repository | Upstream |
|---|---|
| `app/android/vm-engine/src/main/**` | `app/src/main/**` |
| `app/android/vm-engine/tawcroot/**` | `tawcroot/**` |
| `app/android/vm-engine/rom/**` | `rom/**` |
| `app/android/vm-engine/scripts/**` | `scripts/**` |
| `app/android/vm-engine/deps/**` | `deps/**` |

263 of the 268 imported files are byte-for-byte identical to upstream
`99f64b19`. The five files that differ locally are listed below.

## Local changes to upstream files

| File | Change |
|---|---|
| `src/main/AndroidManifest.xml` | Removed the `android:name=".VineApplication"` application entry (the host app uses `DshVmApplication`), dropped comments/blank lines; package visibility of `MainActivity` and `VineService` kept private |
| `src/main/cpp/CMakeLists.txt` | Adjusted two relative include paths (`../../../../tawcroot/include`, `../../../../rom/hwc` → `../../../...`) for the library module layout |
| `src/main/java/com/hexadecinull/vineos/VineApplication.kt` | Reduced to a constants-only class (`CHANNEL_VM_RUNNING`, `CHANNEL_ROM_DOWNLOAD`); the Hilt `@HiltAndroidApp` entry moved to `io.github.ccch1mneyyy.dsh_app.DshVmApplication` |
| `src/main/java/com/hexadecinull/vineos/data/repository/VineDatabase.kt` | `exportSchema = true` → `false` |
| `tawcroot/build.sh` | `JNILIBS_DIR` points to the module's `src/main/jniLibs` instead of the upstream app's `app/src/main/jniLibs` |

## Files not imported from upstream

The import is limited to what compiles and runs the engine:

- `src/main/`: 164 files upstream, 141 imported. The 23 omitted are all under
  `src/main/cpp/tests/` (native/display/pulse/rootless test sources and stubs).
- `tawcroot/`: the imported tree keeps `src/` (59), `include/` (63),
  `binderd/` (1), `build.sh`, `build-fixtures.sh` and `test.sh`. It drops
  upstream `tests/` (132), `perf/` (19), `README.md`, `Makefile` and
  `LICENSE.MIT` (a copy of the MIT text is re-added at
  `tawcroot/LICENSE.MIT` in this directory).
- The upstream `gradle/` wrapper, `gradlew`, the app's `gpu/` prebuilt outputs,
  `docs/`, CI files, and the upstream root `LICENSE`/`README.md` were not copied
  (the GPL-3.0 text is re-added at `LICENSE` in this directory).

Module-local additions that are **not** upstream code:
`build.gradle.kts` (rewritten as an Android library with Hilt/KSP/Room and the
tawcroot/binderd Gradle build tasks), `THIRD_PARTY_NOTICES.md` and `LICENSE`
in this directory, and the DSH Go glue in `app/android/app/`
(`DshVmApplication.kt`, `vm/VmPlugin.kt`).

## Licenses

- **Wayondroid engine code** — GPL-3.0. The full license text is in
  `app/android/vm-engine/LICENSE` in this directory and in the upstream
  repository's root `LICENSE`. The repository as a whole is distributed under
  AGPL-3.0, which is compatible with GPL-3.0.
- **tawcroot** — MIT, Copyright (c) 2026 Sophie Winter. The MIT text is in
  `app/android/vm-engine/tawcroot/LICENSE.MIT`.
- Other components used by the engine (Waydroid/LineageOS images, gfxstream,
  Mesa, QEMU, Jetpack Compose, Hilt, Room) retain their own licenses; see the
  upstream README's license table.

See the repository-level `THIRD_PARTY_NOTICES.md` ("Wayondroid（GPL-3.0，已导入并改写）")
for the entry that records this import.
