# com.yunke.douyin

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.douyin.apk`（24.2MB，已 gitignore 不入库） |
| SHA256 | `33df20a5b91300a13b607044f90113d5a1c9f2fb255d0d28ed276a73e645eed6` |
| 业务类 | 306 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/enterprise/` — 253 类
- `com/yunke/util/` — 16 类
- `com/yunke/entity/` — 12 类
- `com/yunke/douyin/` — 9 类
- `com/yunke/net/` — 8 类
- `com/yunke/enterprisep/` — 5 类
- `com/yunke/librarykeystorage/` — 2 类
- `com/yunke/HeartBeatReceiver/` — 1 类