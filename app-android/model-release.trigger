# 修改本文件即触发 model-publish workflow（推送 SenseVoice 模型到 asr-models Release）。
# 首次发布用 sha256=auto 记录基准；发布后把 workflow 里的 SHA_* 改成真实 sha256 钉死。
triggered: initial-sense-voice-int8-publish
