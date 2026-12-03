#!/bin/bash
# 一键预置 ZipVoice 端侧克隆模型到手机（无需 root）
# 用法: ./push_zipvoice_model.sh [设备序列号]
# 模型从 tools/zipvoice-model/ 读取（本地缓存，不入库）。
# 换设备先从 hf-mirror 下载齐这 5 个文件（fp32：text_encoder.onnx→encoder.onnx、fm_decoder.onnx→decoder.onnx）。
set -e
export PATH=/usr/local/bin:$PATH
DIR="$(cd "$(dirname "$0")" && pwd)"
MODEL="$DIR/zipvoice-model"
REMOTE="/sdcard/Android/data/com.tuptup.speech/files/zipvoice"

DEV="${1:-}"
if [ -z "$DEV" ]; then
  DEV=$(adb devices | awk '$2=="device"{print $1; exit}')
fi
[ -z "$DEV" ] && { echo "没有在线设备"; exit 1; }
echo "设备: $DEV"

for f in encoder.onnx decoder.onnx tokens.txt lexicon.txt vocos_24khz.onnx; do
  [ -f "$MODEL/$f" ] || { echo "缺少 $MODEL/$f"; exit 1; }
done

adb -s "$DEV" shell "mkdir -p $REMOTE"
for f in encoder.onnx decoder.onnx tokens.txt lexicon.txt vocos_24khz.onnx; do
  echo "push $f ..."
  adb -s "$DEV" push "$MODEL/$f" "$REMOTE/$f" >/dev/null
  adb -s "$DEV" shell "chmod 666 $REMOTE/$f"
done
# 目录权限必须放开，否则 App 无法写 .part（EACCES）
adb -s "$DEV" shell "chmod 777 $REMOTE"
echo "完成。重启 App 后音色页应显示「模型：已就绪」。"
echo "注意：vocos_24khz.onnx 必须是官方版（GitHub release vocoder-models），"
echo "      不能用 wetdog 的 mel_spec_24khz.onnx（格式不兼容，合成会 SIGSEGV）。"
