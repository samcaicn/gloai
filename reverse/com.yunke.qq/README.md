# com.yunke.qq

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.qq.apk`（22.8MB，已 gitignore 不入库） |
| SHA256 | `72d4adc5514395a1c8b2d8fd98abad17dc267b249ba130bd75c57890ca97d640` |
| 业务类 | 43 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/enterprisep/` — 17 类
- `com/yunke/util/` — 13 类
- `com/yunke/qq/` — 9 类
- `com/yunke/librarykeystorage/` — 2 类
- `com/yunke/HeartBeatReceiver$1/` — 1 类
- `com/yunke/HeartBeatReceiver/` — 1 类