# vm-engine 第三方声明（Third-Party Notices）

本文件只覆盖 `app/android/vm-engine/` 模块内的第三方代码；仓库级声明见
`THIRD_PARTY_NOTICES.md` 中的「Wayondroid（GPL-3.0，已导入并改写）」条目。

## Wayondroid（GPL-3.0）

- 项目：Wayondroid — https://github.com/yoro1836/wayondroid
- 导入版本：提交 `99f64b19a62500f03ee3b82175fe06ebcf54299c`（main，2026-10-25）
- 版权：Wayondroid 项目及其贡献者（上游根目录 `LICENSE` 为 GPL-3.0 正文，未单列版权行）
- 许可：GPL-3.0，全文见本目录 `LICENSE`
- 导入来源：「Waydroid on Android: a second Android inside an ordinary app,
  without root」，无 root 用户态容器引擎 `tawcroot` + `binderd`
- 本地改动：见本目录 `README.md` 的「Local changes to upstream files」

## tawcroot（MIT）

- 版权：Copyright (c) 2026 Sophie Winter
- 许可：MIT，全文见本目录 `tawcroot/LICENSE.MIT`
- 来源：随 Wayondroid 上游 `tawcroot/` 一起导入的源码（`src/`、`include/`、`binderd/`）

## 上游 Wayondroid README 列出的其他组件

以下组件不由本模块打包，仅在用户自行导入 Waydroid/LineageOS 镜像或开启 GPU 时使用，
各自许可随上游或对应项目：

| 组件 | 许可 | 用途 |
|---|---|---|
| Waydroid / LineageOS 镜像 | Apache-2.0 及其他 | guest ROM |
| gfxstream / Mesa | Apache-2.0、MIT | GPU 加速 |
| QEMU | GPL-2.0-or-later | 32 位模拟（root engine） |
| Jetpack Compose、Hilt、Room | Apache-2.0 | App |
