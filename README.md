# 空间专注舱 Focus Cabin

![空间专注舱海报](docs/poster-2560x1440.jpg)

PICO Space Program 2026 中国开发者大赛参赛作品（PICO Spatial 赛道，Android / Kotlin / Compose）。

把今日三件事清单、25/5 专注计时、4-4 呼吸放松三面板放在眼前同一面墙。无需账号、无需联网、所有操作在本机完成。适合在空间里开一个安静的角落：先定今天三件事，再开始一轮专注，休息时跟着圆圈呼吸。

![界面详情](docs/detail-2560x1440.jpg)

## 功能 / 操作说明

- **今日三件事**：点选复选框标记完成，底部显示已完成数，可一键重置清单。
- **专注计时**：开始 / 暂停 / 重置；25 分钟专注结束后自动进入 5 分钟休息并计一轮，休息结束自动回到专注；另有「快速体验 5 分钟」便于评审快速走完一轮流程。
- **呼吸放松**：开始后跟随圆圈 4 秒吸气、4 秒呼气，显示当前秒数，可随时停止。

## 评审快速体验（约 2 分钟）

1. 安装参赛 APK 后启动「空间专注舱」，确认三面板同屏显示。
2. 勾选任意一件今日事项，确认「已完成」计数变化；点「重置清单」恢复。
3. 点专注计时「开始」，确认倒计时走动；点「暂停 / 重置」确认状态切换；可用「快速体验 5 分钟」缩短等待。
4. 点「开始呼吸」，确认圆圈在吸气 / 呼气之间切换并显示秒数；点「停止」结束。
5. 全程无需登录、无需联网。

## 技术栈

- Kotlin + PICO Spatial SDK（planar 模板，SDK 6.3.4），包名 `si.khaan.focuscabin`
- 单个 planar WindowContainer（1080×640 dp）内三面板并排，Compose 状态驱动计时与呼吸节奏
- 开发过程使用 PICO CLI 与 AI 编程助手辅助（AI 工具使用情况如实申报）

## 构建

需要 JDK 17、Android SDK 35 与 PICO Spatial SDK 依赖（见 `gradle/libs.versions.toml` 与 `settings.gradle.kts` 的仓库配置）。

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/
```

## 参赛包

- 文件名：`FocusCabin-debug.apk`（debug 构建，随 GitHub Release 附件发布）
- SHA-256：`ce17d5b0589cc2d82077278d985314a3f4eb5fc9aeabb8b4fb30d7ed43d27c1f`
- 已做完整性校验：ZIP 结构完整、AndroidManifest / classes.dex / resources.arsc 齐全；尚未在真机上运行验证，评审安装后如遇启动问题请以源码构建版为准。

---

# Focus Cabin

An entry for the PICO Space Program 2026 China Developer Contest (PICO Spatial track, Android / Kotlin / Compose).

Three panels on one wall in front of you: today's top-three list, a 25/5 focus timer, and a 4-4 breathing exercise. No account, no network — everything runs on device.

## Features

- **Top Three Today**: check items off, see the done count, reset the list.
- **Focus Timer**: start / pause / reset; 25 minutes of focus rolls into a 5-minute break and counts a round; a 5-minute quick mode is included for reviewers.
- **Breathing**: follow the circle — 4 seconds in, 4 seconds out, with a per-second counter; stop any time.

## Quick review path (about 2 minutes)

Install the APK, launch Focus Cabin, tick a task, start and pause the timer, then start and stop the breathing exercise. No login or network needed at any step.

## Tech

Kotlin + PICO Spatial SDK (planar template, SDK 6.3.4), package `si.khaan.focuscabin`. Built with the PICO CLI and AI coding assistance, disclosed as required.

## Build

Requires JDK 17, Android SDK 35, and the PICO Spatial SDK dependencies declared in `gradle/libs.versions.toml` / `settings.gradle.kts`.

```bash
./gradlew assembleDebug
```

The contest APK (debug build, integrity-checked, not yet verified on a physical device) is attached to the GitHub Release as `FocusCabin-debug.apk`, SHA-256 `ce17d5b0589cc2d82077278d985314a3f4eb5fc9aeabb8b4fb30d7ed43d27c1f`.
