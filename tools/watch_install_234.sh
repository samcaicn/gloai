#!/usr/bin/env bash
# 守候设备无线调试端口开放 -> 自动装 v234 -> 拉 tts_debug.mp3 + 日志
# 用法：bash tools/watch_install_234.sh [超时秒，默认 1800]
set -u
export PATH=/usr/local/bin:$PATH
ADB="${ADB:-adb}"
APK=/Volumes/d/ai/zhibo/mobile/ci_apk/tuptup-speech-234.apk
PHONE=192.168.1.4
TIMEOUT="${1:-1800}"
SERIAL=""

[ -f "$APK" ] || { echo "APK 不存在: $APK" >&2; exit 1; }

echo "[watch] 开始 $(date '+%H:%M:%S') 等待 $PHONE 的 ADB 端口开放（${TIMEOUT}s）"
start=$(date +%s)
while [ $(( $(date +%s) - start )) -lt "$TIMEOUT" ]; do
  # 1) 已 adb connected?
  SERIAL=$("$ADB" devices | awk '$2=="device" {print $1; exit}')
  # 2) mdns 发现
  if [ -z "$SERIAL" ]; then
    PAIR=$("$ADB" mdns services 2>/dev/null | grep "$PHONE" | grep -oE "${PHONE}:[0-9]+" | head -1)
    if [ -n "$PAIR" ]; then
      "$ADB" connect "$PAIR" >/dev/null 2>&1
      SERIAL=$(echo "$PAIR")
    fi
  fi
  # 3) 扫常见漂移端口 + 全段快扫
  if [ -z "$SERIAL" ]; then
    for p in 33241 44227 34173 36607 5555 37000 38000 39000 40000 41000 42000 43000 44000 45000 46000; do
      if nc -z -G 1 "$PHONE" "$p" 2>/dev/null; then
        "$ADB" connect "$PHONE:$p" >/dev/null 2>&1
        SERIAL="$PHONE:$p"
        break
      fi
    done
  fi
  if [ -n "$SERIAL" ] && "$ADB" -s "$SERIAL" get-state 2>/dev/null | grep -q device; then
    echo "[watch] 设备上线 $SERIAL $(date '+%H:%M:%S')"
    "$ADB" -s "$SERIAL" install -r "$APK" 2>&1 | tee /tmp/v234_install.log
    if grep -q Success /tmp/v234_install.log; then
      "$ADB" -s "$SERIAL" shell monkey -p com.tuptup.speech -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
      "$ADB" -s "$SERIAL" shell dumpsys package com.tuptup.speech | grep -E 'versionCode|versionName' | head -2
      "$ADB" -s "$SERIAL" logcat -c
      echo "[watch] 装机完成，等待 TTS 触发后拉存档…"
      sleep 20
      "$ADB" -s "$SERIAL" pull /sdcard/Download/tts_debug.mp3 /Volumes/d/ai/zhibo/mobile/ci_apk/tts_debug_from_phone.mp3 2>&1
      "$ADB" -s "$SERIAL" logcat -d -s DoubaoTTS:* TuptupTTS:* VhRpa:* LlmApi:* 2>/dev/null | tail -80 > /tmp/v234_logcat.txt
      echo "[watch] 日志已存 /tmp/v234_logcat.txt"
      exit 0
    fi
    echo "[watch] install 未成功（ColorOS 弹窗？）60s 后重试"
    sleep 60
  fi
  sleep 5
done
echo "[watch] 超时：设备未上线" >&2
exit 1
