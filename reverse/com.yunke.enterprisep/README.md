# com.yunke.enterprisep

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.enterprisep.apk`（74.8MB，已 gitignore 不入库） |
| SHA256 | `6dd93193e6dc582c2273542bdebb5162bd27994a381e93cbeff26622c2f598db` |
| 业务类 | 497 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/module_auxiliary/` — 202 类
- `com/yunke/enterprise/` — 159 类
- `com/yunke/enterprisep/` — 42 类
- `com/yunke/tingwuasr/` — 37 类
- `com/yunke/recording/` — 20 类
- `com/yunke/stream/` — 12 类
- `com/yunke/phonebridge/` — 8 类
- `com/yunke/b/` — 1 类
- `com/yunke/ThirdPartyRecordingService$3/` — 1 类
- `com/yunke/ThirdPartyRecordingService$2/` — 1 类