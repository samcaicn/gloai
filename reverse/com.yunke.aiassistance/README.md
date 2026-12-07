# com.yunke.aiassistance

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.aiassistance.apk`（26.3MB，已 gitignore 不入库） |
| SHA256 | `ec63df59c358e7465085a46bf62e629e96ffa51e0be510ff1d1396e01115f136` |
| 业务类 | 500 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/auxiliary/` — 264 类
- `com/yunke/enterprise/` — 189 类
- `com/yunke/enterprisep/` — 19 类
- `com/yunke/phonebridge/` — 17 类
- `com/yunke/aiassistance/` — 11 类