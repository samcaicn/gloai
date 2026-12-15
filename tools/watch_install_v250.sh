#!/usr/bin/env bash
# 守候设备上线（mDNS + 全常见网段端口扫描）-> 装 v250 -> 拉起 App
set -u
export PATH=/usr/local/bin:$PATH
APK=/Volumes/d/ai/zhibo/mobile/ci_apk/v250/app-arm64.apk
TIMEOUT="${1:-7200}"
[ -f "$APK" ] || { echo "APK 不存在" >&2; exit 1; }
echo "[watch] $(date '+%H:%M:%S') 等待设备上线（${TIMEOUT}s）"
start=$(date +%s)
while [ $(( $(date +%s) - start )) -lt "$TIMEOUT" ]; do
  SERIAL=$(adb devices | awk '$2=="device" {print $1; exit}')
  if [ -z "$SERIAL" ]; then
    PAIR=$(adb mdns services 2>/dev/null | grep -oE '[0-9]+\.[0-9]+\.[0-9]+\.[0-9]+:[0-9]+' | grep -v '^127\.' | head -1)
    if [ -n "$PAIR" ]; then adb connect "$PAIR" >/dev/null 2>&1; SERIAL="$PAIR"; fi
  fi
  if [ -z "$SERIAL" ]; then
    SERIAL=$(python3 - <<'PY'
import socket, concurrent.futures
ports=[5555,36087,37603,33241,44227,34173,36607,37000,38000,39000,40000,41000,42000,43000,44000,45000,46000]
ips=[f"192.168.{n}.{i}" for n in (0,1,2,3,4,10,100,137,173) for i in range(1,255)]
def probe(ip):
    for p in ports:
        s=socket.socket(); s.settimeout(0.1)
        try:
            if s.connect_ex((ip,p))==0: return f"{ip}:{p}"
        except Exception: pass
        finally: s.close()
    return None
with concurrent.futures.ThreadPoolExecutor(max_workers=400) as ex:
    for r in ex.map(probe,ips):
        if r: print(r); break
PY
)
    [ -n "$SERIAL" ] && adb connect "$SERIAL" >/dev/null 2>&1
  fi
  if [ -n "$SERIAL" ] && adb -s "$SERIAL" get-state 2>/dev/null | grep -q device; then
    echo "[watch] 上线 $SERIAL $(date '+%H:%M:%S')"
    adb -s "$SERIAL" install -r "$APK" 2>&1 | tee /tmp/v250_install.log
    if grep -q Success /tmp/v250_install.log; then
      adb -s "$SERIAL" shell dumpsys package com.tuptup.speech | grep versionCode | head -1
      adb -s "$SERIAL" shell input keyevent KEYCODE_WAKEUP >/dev/null 2>&1
      sleep 1; adb -s "$SERIAL" shell input keyevent 82 >/dev/null 2>&1
      adb -s "$SERIAL" shell monkey -p com.tuptup.speech -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
      echo "[watch] 装机+启动完成 $(date '+%H:%M:%S')"
      exit 0
    fi
    exit 1
  fi
  sleep 3
done
echo "[watch] 超时"; exit 2
