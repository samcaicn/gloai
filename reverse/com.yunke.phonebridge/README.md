# com.yunke.phonebridge

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.phonebridge.apk`（12.0MB，已 gitignore 不入库） |
| SHA256 | `3a80a9c906cd016168d0bb7d260abdac98afd669d6be1031e7e3a2d2a9f31a3d` |
| 业务类 | 14 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/phonebridge/` — 13 类
- `com/yunke/enterprisep/` — 1 类