# 原版 APK 归档

| 文件 | 包名 | 说明 |
|---|---|---|
| `com.metal.zxzb.apk` | `com.metal.zxzb` | 智享直播原版（从真机 `pm path` 拉取） |
| `yinglingchuangke.apk` | `com.metal.ealive.App` | 萤瓴创客原版 |

用途：反编译对照、UI/逻辑复刻、热更新资源提取。

## 获取方式

```bash
# 列出包路径
adb shell pm path com.metal.zxzb
# 拉取
adb pull <上面的路径> ./com.metal.zxzb.apk
```
