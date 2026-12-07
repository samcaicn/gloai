# com.yunke.whats4b

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.whats4b.apk`（33.0MB，已 gitignore 不入库） |
| SHA256 | `e0033fce05148f1c522de897e336d5c3c6dab94487847d3f0a882fb4a0063efc` |
| 业务类 | 454 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/whats4b/` — 258 类
- `com/yunke/taskmanager/` — 95 类
- `com/yunke/util/` — 42 类
- `com/yunke/entity/` — 24 类
- `com/yunke/net/` — 20 类
- `com/yunke/enterprisep/` — 12 类
- `com/yunke/librarykeystorage/` — 2 类
- `com/yunke/HeartBeatReceiver/` — 1 类