# com.yunke.oppo.voip

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.oppo.voip.apk`（6.8MB，已 gitignore 不入库） |
| SHA256 | `5755d365481858637c12f59c242e509e83efc415556004ab7eb2666d8fbf3320` |
| 业务类 | 135 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/enterprise/` — 84 类
- `com/yunke/oppo/` — 51 类