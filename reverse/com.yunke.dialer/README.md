# com.yunke.dialer

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.dialer.apk`（97.9MB，已 gitignore 不入库） |
| SHA256 | `c683262ba02cac5eccef36a022081a32f7f79c71f90200c382ea30b8ffdc250c` |
| 业务类 | 7 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/enterprisep/` — 4 类
- `com/yunke/librarykeystorage/` — 2 类
- `com/yunke/HeartBeatReceiver/` — 1 类