#!/usr/bin/env bash
# 守候设备无线调试端口开放 -> 自动装 v241 -> 验证 versionCode + 拉日志
set -u
export PATH=/usr/local/bin:$PATH
ADB="${ADB:-adb}"
APK=/Volumes/d/ai/zhibo/mobile/ci_apk/v241/app-arm64.apk
PHONE=192.168.1.4
TIMEOUT="${1:-1800}"
SERIAL=""
[ -f "$APK" ] || { echo "APK 不存在: $APK" >&2; exit 1; }
echo "[watch] $(date '+%H:%M:%S') 等待 $PHONE ADB 端口（${TIMEOUT}s）"
start=$(date +%s)
while [ $(( $(date +%s) - start )) -lt "$TIMEOUT" ]; do
  SERIAL=$("$ADB" devices | awk '$2=="device" {print $1; exit}')
  if [ -z "$SERIAL" ]; then
    PAIR=$("$ADB" mdns services 2>/dev/null | grep "$PHONE" | grep -oE "${PHONE}:[0-9]+" | head -1)
    if [ -n "$PAIR" ]; then "$ADB" connect "$PAIR" >/dev/null 2>&1; SERIAL="$PAIR"; fi
  fi
  if [ -z "$SERIAL" ]; then
    for p in 33241 44227 34173 36607 37603 5555 37000 38000 39000 40000 41000 42000 43000 44000 45000 46000; do
      if nc -z -G 1 "$PHONE" "$p" 2>/dev/null; then "$ADB" connect "$PHONE:$p" >/dev/null 2>&1; SERIAL="$PHONE:$p"; break; fi
    done
  fi
  if [ -n "$SERIAL" ] && "$ADB" -s "$SERIAL" get-state 2>/dev/null | grep -q device; then
    echo "[watch] 设备上线 $SERIAL $(date '+%H:%M:%S')"
    "$ADB" -s "$SERIAL" install -r "$APK" 2>&1 | tee /tmp/v241_install.log
    if grep -q Success /tmp/v241_install.log; then
      "$ADB" -s "$SERIAL" shell dumpsys package com.tuptup.speech | grep -E 'versionCode|versionName' | head -2
      "$ADB" -s "$SERIAL" shell monkey -p com.tuptup.speech -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
      "$ADB" -s "$SERIAL" logcat -c
      echo "[watch] 启动完成，等话术池自动生成…"
      sleep 25
      "$ADB" -s "$SERIAL" logcat -d -s DoubaoTTS:* TuptupTTS:* VhRpa:* LlmApi:* 2>/dev/null | tail -100 > /tmp/v241_logcat.txt
      cat /tmp/v241_logcat.txt
      exit 0
    fi
    exit 1
  fi
  sleep 3
done
echo "[watch] 超时未等到设备"; exit 2
