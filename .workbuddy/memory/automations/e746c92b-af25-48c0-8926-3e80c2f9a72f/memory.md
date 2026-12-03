## 2026-11-27 21:37 重试安装语音 App versionCode 129
- 无线 ADB 192.168.1.9:46397 拒绝连接；mdns 无服务；全网段 46397/5555/16388 扫描无开放端口 → 无线路径不可达。
- 改走 USB 直连设备 3K663H005AY00000（PLT120，OPPO 系）安装成功。
- `adb install -r tuptup-speech-1.0-129.apk` → Success（Streamed Install）。
- 验证：versionCode=129 ✓；/sdcard/.../zipvoice/*.onnx 共 3 个（decoder.int8 / encoder.int8 / vocos_24khz）✓，espeak-ng-data、lexicon.txt、tokens.txt、reference.wav 完好。
- 结论：安装完成，外部模型未受影响。
