# com.dianming.phoneapp

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.dianming.phoneapp.apk`（60.6MB，已 gitignore 不入库） |
| SHA256 | `1566fcb24eca630e5067a1b3566b50014af5e983f8d7965ac1082ceb7893100a` |
| 业务类 | 16815 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/helper/` — 14008 类
- `com/yunke/repository/` — 801 类
- `com/yunke/common/` — 733 类
- `com/yunke/material/` — 428 类
- `com/yunke/login/` — 202 类
- `com/yunke/rpa/` — 145 类
- `com/yunke/util/` — 110 类
- `com/yunke/view/` — 103 类
- `com/yunke/dispatcher/` — 97 类
- `com/yunke/mqtt/` — 47 类