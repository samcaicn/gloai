# com.yunke.aivoicerecorder

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.aivoicerecorder.apk`（7.4MB，已 gitignore 不入库） |
| SHA256 | `b45a3683a8c2403bc59ea20064f72ffffaa5a04d7dbd8322dbb7bd0f645ddd15` |
| 业务类 | 169 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/aivoicerecorder/` — 169 类