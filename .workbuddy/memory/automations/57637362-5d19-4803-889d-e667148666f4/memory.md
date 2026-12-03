# 2026-11-28 19:00 执行记录

- 设备经 WiFi 192.168.1.4:44513 / USB 3K663H005AY00000 连接（192.168.1.9:46397 已漂移）。
- run 46123554260 的 fp32 artifact 实为 speech-apk-143（versionCode=143），日志"130-fp32"命名有误；已下载 ci_apk/tuptup-speech-1.0-143-fp32.apk 并安装 Success。
- 模型已推：zipvoice fp32 五件套 + anchor model.onnx(326MB) 推外部 anchor 目录（App 外部目录优先，无需 run-as）；旧 int8 已删。
- 冒烟无 FATAL，AnchorVoice fp32 加载成功（warmUp OK 3931ms）。
- 经验：GitHub artifact 慢时用签名 URL 并发分段下载，SAS URL 几分钟过期需重取。
