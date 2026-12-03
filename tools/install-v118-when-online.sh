#!/usr/bin/env bash
# 等待 PLT120 上线后自动安装 v118（端侧 ZipVoice 版）。
# 用法：./tools/install-v118-when-online.sh [超时秒数，默认 600]
# 支持 USB 与无线两种连接；找到设备后 install -r，失败会重试。
set -u
export PATH=/usr/local/bin:$PATH
ADB="${ADB:-adb}"
APK=/Volumes/d/ai/zhibo/mobile/ci_apk/tuptup-speech-1.0-118.apk
TIMEOUT="${1:-600}"
SERIAL=""

[ -f "$APK" ] || { echo "APK 不存在: $APK" >&2; exit 1; }

echo "等待设备上线（最多 ${TIMEOUT}s）… APK=$(basename "$APK")"
start=$(date +%s)
while [ $(( $(date +%s) - start )) -lt "$TIMEOUT" ]; do
  # 优先 USB 序列，其次任何 device 状态设备
  SERIAL=$("$ADB" devices | awk '$2=="device" && $1 ~ /^[0-9A-Fa-f]{8,}$/ {print $1; exit}')
  [ -z "$SERIAL" ] && SERIAL=$("$ADB" devices | awk '$2=="device" {print $1; exit}')
  if [ -n "$SERIAL" ]; then
    echo "发现设备 $SERIAL，安装中…"
    if "$ADB" -s "$SERIAL" install -r "$APK" 2>&1 | tee /tmp/v118_install.log | grep -q Success; then
      "$ADB" -s "$SERIAL" shell monkey -p com.tuptup.speech -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
      echo "安装并启动成功：$SERIAL"
      "$ADB" -s "$SERIAL" shell dumpsys package com.tuptup.speech | grep -E 'versionCode|versionName' | head -2
      exit 0
    fi
    echo "安装未完成（可能 ColorOS 弹窗待确认），30s 后重试"
  fi
  sleep 5
done
echo "超时：设备未上线或安装未成功" >&2
exit 1
