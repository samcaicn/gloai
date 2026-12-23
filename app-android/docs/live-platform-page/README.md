# 智享直播「直播平台页」原版源码（交接）

> 方向：yingling（soundlive 复刻线）。本目录**只放原版源码，未自造实现**。
> 交给接手人：**以这里的代码为准复刻该页面**，不要用此前 `LiveSheet` 里自造的平台列表 UI。

## 一、这是什么

原版「智享直播」（包名 `com.metal.ealive`，即手机上的 `metal.zxzb`；复刻基线 APK：
`reverse/apks/yingling/soundlive-v317.apk`）底部「直播」tab 对应的页面：

- **页面类**：`com.metal.ealive.feature.live.LivePlatformScreen`（源文件名 `LivePlatformScreen.kt:44`）
- **作用**：全量列出 14 个直播平台（图标 + 名称），点击进入对应平台
- **数据来源**：平台枚举 `z2.i`（label / script / loginUrl / liveUrl），页面用 `chunked(3)` 按 **3 列网格**渲染

## 二、文件清单（均为原版反编译 smali 源码）

| 文件 | 原类 | 说明 |
|---|---|---|
| `LivePlatformScreen.smali` | `X2/i.1` | 页面本体：3 列网格 + 平台项 + 点击回调 |
| `PlatformItem_X2_X.smali` | `X2/X` | 平台项数据类：`(类型 z2.i, 图标资源ID, 名称)` |
| `PlatformType_z2_i.smali` | `z2.i` | 平台枚举（14 个）：label / script / loginUrl / liveUrl |
| `Navigator_A2_c.smali` | `A2/c` | 导航器接口（页面点击后跳转用） |
| `LiveTabNavKey.smali` | `LiveTabNavKey` | 「直播」tab 的路由 key |

smali 里中文是 `\uXXXX` 转义（如 `\u6296\u97f3\u76f4\u64ad` = 抖音直播），字符串含义可直接读。

## 三、复现方式（原版 APK → 这些 smali）

```bash
# reverse/tools 下已有工具
java -jar reverse/tools/apktool.jar d -f -o apktool_out <apk>
# 或 baksmali 单 dex
java -jar reverse/tools/baksmali.jar d classes2.dex -o out
```

## 四、重要限制（接手前必读）

1. **只有 smali，没有 Java/Kotlin 源码**：jadx 下载被网络阻断（github.com release 资产直连超时）。
   需要 java 源码时用 `jadx-cli` 重跑上述 dex 即可（工具链：`java -cp <jadx lib/*> jadx.cli.JadxCLI`）。
2. **smali 无法直接编进 app-android 的 Kotlin 工程**，仅作复刻依据。
3. 工程内现有的 `Platforms.ALL`（`data/Platforms.kt`）已按 `z2.i` 录入了 14 个平台的
   label/script/loginUrl/liveUrl，可作为数据源直接使用。
4. **`LiveSheet.kt` 里的平台 chip 列表 / 未登录引导是早期自造实现，不要在此基础上改**，
   按本目录原版页面重做「直播」入口即可。

## 五、原版页面结构速记（读 smali 用）

- 页面入口：`X2/i.1->a(LA2/c;Landroidx/compose/runtime/Composer;I)V`
- 平台列表字段：`X2/i.a`（前 3 个：抖音/快手/淘宝）、`X2/i.b`（其余 11 个）
- 渲染：`List.chunked(3)` → `Row` + `RowScopeInstance`，每项 = 图标(`X2/X.b` 资源ID) + 名称(`X2/X.c`)
- 点击：`X2/h` lambda，捕获 navigator 与平台项 → 调 navigator 打开该平台
