# 奇妙认知卡 (Wonder Flashcards)

一款面向低龄儿童与亲子启蒙的 **Android 原生认知闪卡 App**（Kotlin + Jetpack Compose + Material 3），全部图片与音效均离线内置，无需联网即可流畅使用。

## 功能特性

- **138 张离线认知卡片（8 大主题分类）**：
  - **动物世界（51 种）**：支持按「常见」「陆地」「海洋」「天空」「全部动物」筛选，内置 35 种真实动物叫声
  - **恐龙世界（10 种）**：霸王龙、腕龙、三角龙、剑龙、翼龙、甲龙、迅猛龙、棘龙、副栉龙、蛇颈龙（统一 3D 卡通风格）
  - **各种车辆（23 种）**：挖掘机、推土机、吊车、搅拌车、翻斗车、压路机、叉车、拖拉机、消防车、救护车、警车、垃圾车，以及中国车型实拍的小轿车、公交车、出租车、货车、摩托车、电动车、自行车、99 式坦克、绿皮火车、复兴号高铁、地铁
  - **常见水果（15 种）** & **常见蔬菜（15 种）**
  - **日常用品（12 种）** & **自然与宇宙（12 种）**
- **卡通 / 写实双模式切换**：顶部胶囊开关平滑淡入淡出切换 3D 卡通与实拍写实图；写实图采用「完整原图 + 虚化背景」展示，不裁切主体。
- **拼音汉字 + 中英双语朗读**：点击拼音/汉字读中文名，点击英文读英文发音，点击喇叭播放真实叫声；支持慢速 / 标准 / 较快三档语速调节。
- **一句话趣味小百科**：点击卡片左上角「小百科」弹出并朗读对应科普小知识。
- **「找一找」互动小游戏**：按当前分类自动语音出题 + 2×2 大图四选一 + 星星计分 + 语音鼓励。
- **儿童友好细节**：自动放映循环模式、随机乱序、定时护眼休息提醒、首页左右边缘防误触拦截与双击防误退保护。

## 技术栈

- **语言**：Kotlin
- **UI**：Jetpack Compose + Material 3 + `HorizontalPager`
- **语音与音效**：Android `TextToSpeech`（中/英双语） + `MediaPlayer`（离线 `assets` 音频）
- **构建**：Gradle 9.5 + Android Gradle Plugin 9.3.1（`minSdk = 24`, `compileSdk = 36.1`）

## 本地构建与运行

1. 使用 Android Studio 打开本项目，或配置本地 `local.properties` 指向你的 Android SDK 目录。
2. 运行单元测试（校验全部 138 张卡片的元数据及 276 张内置图片可正常解码）：
   ```bash
   ./gradlew testDebugUnitTest
   ```
3. 编译安装 Debug APK：
   ```bash
   ./gradlew assembleDebug
   ```
4. 如需打签名 Release 包，在 `app/` 目录下准备 `release-keystore.jks`（或配置环境变量 `RELEASE_STORE_PASSWORD` / `RELEASE_KEY_ALIAS` / `RELEASE_KEY_PASSWORD`），然后执行：
   ```bash
   ./gradlew assembleRelease
   ```
