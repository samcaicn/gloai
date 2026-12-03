#!/usr/bin/env bash
# 调试连接时保持屏幕常亮，断开后恢复原值。
# 用法：
#   ./tools/adb-stay-awake.sh start <serial>   # 后台守护（默认 192.168.1.9:5555）
#   ./tools/adb-stay-awake.sh stop             # 停止守护并恢复
#   ./tools/adb-stay-awake.sh once <serial>    # 前台单次：保持到 Ctrl-C

set -u
ADB="${ADB:-adb}"
SERIAL="${2:-192.168.1.9:5555}"
PID_FILE="/tmp/tuptup-adb-stay-awake.pid"
KEY="stay_on_while_plugged_in"
ORIG_FILE="/tmp/tuptup-stay-awake-orig"

get_val() { "$ADB" -s "$1" shell settings get global "$KEY" 2>/dev/null | tr -d '\r' | head -1; }
set_val() { "$ADB" -s "$1" shell settings put global "$KEY" "$2" >/dev/null 2>&1; }
online() { "$ADB" -s "$1" get-state 2>/dev/null | grep -q device; }

restore() {
  if [ -f "$ORIG_FILE" ]; then
    orig=$(cat "$ORIG_FILE")
    if online "$SERIAL"; then set_val "$SERIAL" "$orig"; fi
    rm -f "$ORIG_FILE"
  fi
}

watch() {
  trap 'restore; exit 0' INT TERM EXIT
  if ! online "$SERIAL"; then echo "设备不在线: $SERIAL" >&2; return 1; fi
  if [ ! -f "$ORIG_FILE" ]; then get_val "$SERIAL" > "$ORIG_FILE"; fi
  echo "守护 ${SERIAL}：连接时常亮，断开恢复原值 $(cat "$ORIG_FILE")"
  while true; do
    if online "$SERIAL"; then
      set_val "$SERIAL" 7
    else
      echo "设备断开，恢复原值 $(cat "$ORIG_FILE" 2>/dev/null || echo 0)"
      restore
    fi
    sleep 3
  done
}

case "${1:-}" in
  start)
    if [ -f "$PID_FILE" ] && kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
      echo "守护已在运行 pid=$(cat "$PID_FILE")"; exit 0
    fi
    nohup "$0" once "$SERIAL" >/tmp/tuptup-adb-stay-awake.log 2>&1 &
    echo $! > "$PID_FILE"
    echo "已启动 pid=$(cat "$PID_FILE")，日志 /tmp/tuptup-adb-stay-awake.log"
    ;;
  stop)
    if [ -f "$PID_FILE" ]; then
      kill "$(cat "$PID_FILE")" 2>/dev/null || true
      rm -f "$PID_FILE"
      echo "已停止守护并恢复设置"
    else
      echo "守护未运行"
    fi
    ;;
  once) watch ;;
  *) echo "用法: $0 {start|stop|once} [serial]" >&2; exit 1 ;;
esac
