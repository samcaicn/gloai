#!/bin/bash
# 把 APK 内的 classes*.dex 重排为连续编号，并可选用 idmap 把预置 dex 写死的旧资源 ID
# 一并改写为本次构建的新 ID。
#
# 背景：
#  1) AGP 把外部 jar（yichuang/libs/*.jar）里的 dex 以【原始文件名】打进 APK，
#     形如 classes10.dex / classes58.dex 这种非连续编号不会被 DexPathList 加载
#     （实测真机 ClassNotFoundException），必须在打包后统一重排。
#  2) 预置 dex 由易创原包编译产物直接注入，R.id/R.layout 等已被 javac 内联成字面量；
#     本工程重新编译资源后同名资源 ID 不同，必须按本次构建的资源表改写，否则运行时
#     findViewById/inflate 全部错位。
#
# 用法:
#   scripts/renumber_dex.sh <in.apk> <out.apk> [--idmap <old_hex new_hex 映射文件>]
# 环境变量（可选）:
#   SIGNING_STORE_FILE / SIGNING_STORE_PASSWORD / SIGNING_KEY_ALIAS / SIGNING_KEY_PASSWORD
#   —— 正式签名；缺省回退到 KS / KS_PASS / KEY_ALIAS / KEY_PASS，再缺省用 debug.keystore
set -euo pipefail

SRC="$1"; OUT="$2"; shift 2
IDMAP=""
while [ $# -gt 0 ]; do
  case "$1" in
    --idmap) IDMAP="$2"; shift 2 ;;
    *) echo "未知参数: $1" >&2; exit 2 ;;
  esac
done

REPO="$(cd "$(dirname "$0")/.." && pwd)"
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
cp "$SRC" "$WORK/in.apk"
IN="$WORK/in.apk"

echo "[1/6] 解出 dex ..."
unzip -o -q "$IN" 'classes*.dex' -d "$WORK"
mapfile -t DEXES < <(ls "$WORK"/classes*.dex | sort -V)
echo "      共 $((${#DEXES[@]})) 个 dex"

if [ -n "$IDMAP" ]; then
  echo "[2/6] 按 idmap 改写预置 dex 的资源 ID ..."
  if [ ! -s "$IDMAP" ]; then
    echo "      idmap 为空($IDMAP)：jar 内 ID 已与本次构建一致，跳过改写"
  else
  CC_BIN="${CC:-}"
  if [ -z "$CC_BIN" ]; then
    for c in cc gcc clang; do command -v "$c" >/dev/null 2>&1 && { CC_BIN="$c"; break; }; done
  fi
  [ -n "$CC_BIN" ] || { echo "::error::找不到 C 编译器(cc/gcc/clang)，无法构建 dexremap"; exit 1; }
  "$CC_BIN" -O2 -o "$WORK/dexremap" "$REPO/scripts/dexremap.c"
  TOTAL=0
  for f in "${DEXES[@]}"; do
    LINE="$("$WORK/dexremap" "$IDMAP" "$f" "$f.tmp" 2>&1 | tail -1)"
    echo "      $(basename "$f"): $LINE"
    N="$(echo "$LINE" | sed -n 's/.* \([0-9][0-9]*\) replacements.*/\1/p')"
    TOTAL=$((TOTAL + ${N:-0}))
    mv "$f.tmp" "$f"
  done
  echo "      idmap 条目=$(grep -c . "$IDMAP")  改写命中总数=$TOTAL"
  if [ "$TOTAL" -eq 0 ]; then
    echo "::warning::预置 dex 没有任何资源 ID 被改写：jar 内 ID 已与本次构建一致，或 jar/R 类已变更"
  fi
  fi
else
  echo "[2/6] 未提供 --idmap，跳过资源 ID 改写"
fi

echo "[3/6] 删除旧条目 ..."
cd "$WORK"
for d in classes*.dex; do zip -q -d "$IN" "$d"; done

echo "[4/6] 按连续编号重排 ..."
i=0
for src in "${DEXES[@]}"; do
  i=$((i+1))
  if [ "$i" -eq 1 ]; then name="classes.dex"; else name="classes${i}.dex"; fi
  cp "$(basename "$src")" "$WORK/_renum_tmp.dex"
  mv "$WORK/_renum_tmp.dex" "$name"
  zip -q "$IN" "$name"
done

echo "[5/6] zipalign (so 页对齐) ..."
BT="${ANDROID_HOME:-$HOME/Library/Android/sdk}/build-tools"
VER="$(ls "$BT" | sort -V | tail -1)"
"$BT/$VER/zipalign" -f -p 16 "$IN" "$OUT.aligned"

echo "[6/6] 签名 ..."
export JAVA_HOME="${JAVA_HOME:-$HOME/.jdk/jdk-17.0.21.1+2/Contents/Home}"
KS="${SIGNING_STORE_FILE:-${KS:-$HOME/.android/debug.keystore}}"
KS_PASS="${SIGNING_STORE_PASSWORD:-${KS_PASS:-android}}"
KEY_ALIAS="${SIGNING_KEY_ALIAS:-${KEY_ALIAS:-androiddebugkey}}"
KEY_PASS="${SIGNING_KEY_PASSWORD:-${KEY_PASS:-android}}"
"$BT/$VER/apksigner" sign --ks "$KS" --ks-pass "pass:$KS_PASS" \
    --ks-key-alias "$KEY_ALIAS" --key-pass "pass:$KEY_PASS" \
    --out "$OUT" "$OUT.aligned"
rm -f "$OUT.aligned"
echo "完成: $OUT (dex 条目 $(unzip -l "$OUT" | grep -c 'classes.*\.dex'))"
