# com.yunke.versioncontrol

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.versioncontrol.apk`（8.8MB，已 gitignore 不入库） |
| SHA256 | `c7ecdb947906cec9d34b25bd189296f85c651e8133da6221e414226915fd06c1` |
| 业务类 | 525 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/versioncontrol/` — 292 类
- `com/yunke/enterprise/` — 210 类
- `com/yunke/enterprisep/` — 20 类
- `com/yunke/librarykeystorage/` — 2 类
- `com/yunke/HeartBeatReceiver/` — 1 类