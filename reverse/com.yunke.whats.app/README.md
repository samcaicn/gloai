# com.yunke.whats.app

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.whats.app.apk`（34.9MB，已 gitignore 不入库） |
| SHA256 | `48d5b7002d483f180eee264c98c578e2001771e6c008e84db5e8a2df9f542f7d` |
| 业务类 | 116 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/util/` — 42 类
- `com/yunke/entity/` — 24 类
- `com/yunke/net/` — 20 类
- `com/yunke/whats/` — 16 类
- `com/yunke/enterprisep/` — 12 类
- `com/yunke/librarykeystorage/` — 2 类