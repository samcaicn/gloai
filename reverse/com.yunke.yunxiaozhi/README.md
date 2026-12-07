# com.yunke.yunxiaozhi

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.yunxiaozhi.apk`（3.8MB，已 gitignore 不入库） |
| SHA256 | `bdbaafc82c5a21862f30dd5fb204f3d407118d0b6f0362a7ca67bd2ed19cdc93` |
| 业务类 | 194 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/yunxiaozhi/` — 194 类