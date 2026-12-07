# 云客 xucm（`com.yunke.*`）反编译源码

## 能“完全反编译”拿到代码吗？

**不能还原成原始源码，但能拿到等价的、可读的 Java 代码。**

- DEX 是 Kotlin/Java 的编译产物，**注释、原始局部变量名、Kotlin 语法糖、泛型签名**在编译期就丢失了，任何工具都拿不回来；反编译出来的代码也不可能直接编译回原 App。
- 本次 9521 个类**全部反编译成功（0 错误）**。因为云客几乎没有做名字混淆（业务类名、方法名、字符串原样保留），可读性很高：包名、类名、方法名、字段名、字符串常量、控制流、调用链都完整保留。
- 另外 App 里的 uni-app JS 是**原样打包**的，之前已解出到 `reverse/uni-app/js/`，那部分接近原始代码（详见 `reverse/reports/ANALYSIS.md`）。

## 来源

| 项 | 值 |
|---|---|
| 包名 | `com.xucm.testlive`（云客 AI 无人直播 / 导播台） |
| 版本 | 3.1.9.18（versionCode 63208） |
| APK | `reverse/apks/phone/com.xucm.testlive.apk`（77MB，**已 gitignore，不入库**） |
| SHA256 | `6c0936a87817e6a646c4f38887aca9c3bf2e60dcd...`（完整值见 `java/_stats.json`） |
| 获取方式 | 从真机 `192.168.1.5:37131` 通过 `adb pull` 拉取，与 12-02 保存的 `xucm_testlive.apk` 哈希一致 |
| 反编译工具 | Python 3.13 + androguard DAD 反编译器（`DecompilerDAD.get_source_class`），无 JVM 依赖 |
| 反编译时间 | 2026-12-07 |

## 目录

```
reverse/yunke/
├── README.md                 本说明
├── java/                     9521 个 .java 文件，按原包名目录组织
│   ├── com/yunke/...         反编译源码主体
│   ├── _stats.json           类数/体积/包分布/APK 哈希
│   └── _decompile_errors.json 反编译失败清单（本次为空）
```

## 重点模块索引

| 目录 | 类数 | 内容 |
|---|---:|---|
| `java/com/yunke/home/ui/liveStream/` | 2049 | 直播流 / 导播台 UI（`quicklive/studio` 等整套场景编排） |
| `java/com/yunke/home/ui/interactionbank/` | 355 | 互动话术库 |
| `java/com/yunke/live/business/director/` | 318 | 导播业务层 |
| `java/com/yunke/home/ui/pasterbank/` | 294 | 贴片素材库 |
| `java/com/yunke/rpa/business/scripts/` | 259 | 无障碍 RPA 脚本（抖音/微信视频号） |
| `java/com/yunke/home/ui/timbre/` | 214 | 音色库 |
| `java/com/yunke/rpa/business/interaction/` | 214 | RPA 互动触发 |
| `java/com/yunke/home/ui/voicebank/` | 208 | 话术/音频库 |
| `java/com/yunke/home/ui/newai/` | 206 | AI 能力 |
| `java/com/yunke/home/ui/script/` | 190 | 脚本编排 |

之前调研过的具体类可以直接查：
- 抖音图灵/活体验证：`java/com/yunke/rpa/business/scripts/douyin/`（`onHandleTuringLiveDetectGuide` 相关）
- 导播台分析结论：`reverse/reports/DAOBOTAI_ANALYSIS.md`

## 局限

1. 反编译代码是 **Java 级等价代码**，不是 Kotlin 源码；`this = new Xxx()` 这类写法是 DAD 的还原风格，语义正确但不符合 Java 编译规范，**不能直接编译**。
2. 中文字符串已把 `\uXXXX` 解码为正常中文；emoji 代理对（surrogate）保留原转义。
3. 少量 lambda/内联类会带 `$$inlined$` 之类后缀，是 Kotlin 编译器生成的真实类名。
4. 仅保留 `com.yunke.*` 业务包；第三方库（okhttp、kotlin、androidx 等）未反编译。

## 复现方法

```bash
# 1. 解 dex
cd /tmp && rm -rf xucm_dex && mkdir xucm_dex && cd xucm_dex
unzip -o -q /Volumes/d/ai/zhibo/mobile/reverse/apks/phone/com.xucm.testlive.apk 'classes*.dex'

# 2. 反编译环境（纯 Python，无 JVM）
python3 -m venv /tmp/ag-venv
/tmp/ag-venv/bin/pip install --no-deps androguard loguru apkInspector asn1crypto colorama mutf8 lxml
/tmp/ag-venv/bin/pip install --only-binary :all: cryptography
/tmp/ag-venv/bin/pip install pygments networkx

# 3. 逐 dex 反编译（单 dex 单进程，避免大对象常驻）
/tmp/ag-venv/bin/python /tmp/dad_one.py /tmp/xucm_dex/classes3.dex
```
