# com.yunke.aioutbound

反编译自手机上拉取的 APK，业务包 Java 源码。

| 项 | 值 |
|---|---|
| APK | `reverse/apks/phone/com.yunke.aioutbound.apk`（138.4MB，已 gitignore 不入库） |
| SHA256 | `f7eddd436108aba216c55f4812d9ff0b02cc8f6db63b23530a0a945eef3c3695` |
| 业务类 | 2221 个 .java |
| 工具 | androguard DAD（纯 Python，逐 dex 反编译） |
| 局限 | Java 级等价代码，非原始源码；注释/局部变量名/Kotlin 语法糖不可恢复，不能直接编译 |

## 主要包

- `com/yunke/aioutbound/` — 1080 类
- `com/yunke/lib_call/` — 294 类
- `com/yunke/module_api/` — 249 类
- `com/yunke/module_db/` — 189 类
- `com/yunke/lib_common/` — 120 类
- `com/yunke/module_base/` — 64 类
- `com/yunke/earphonehub/` — 60 类
- `com/yunke/module_call/` — 60 类
- `com/yunke/lib_http/` — 47 类
- `com/yunke/mqtt/` — 34 类