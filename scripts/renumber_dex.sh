#!/bin/bash
# 把 APK 内的 classes*.dex 全部重排为连续编号（classes.dex, classes2.dex, ...）。
#
# 背景：AGP 把外部 jar（如 yichuang/libs/*.jar）里的 dex 以【原始文件名】打进 APK。
# 形如 classes1000.dex 这种非连续编号不会被 Android 的 DexPathList 加载
# （实测真机 ClassNotFoundException），本脚本在打包后统一重排修复。
#
# 用法:
#   scripts/renumber_dex.sh <in.apk> <out.apk> [--keep-align]
# 环境变量（可选）:
#   KS / KS_PASS / KEY_ALIAS / KEY_PASS —— 正式签名；缺省时用 ~/.android/debug.keystore
set -euo pipefail

SRC="$1"; OUT="$2"; shift 2
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
cp "$SRC" "$WORK/in.apk"
IN="$WORK/in.apk"

echo "[1/5] 解出 dex ..."
unzip -o -q "$IN" 'classes*.dex' -d "$WORK"
mapfile -t DEXES < <(ls "$WORK"/classes*.dex | sort -V)
echo "      共 $((${#DEXES[@]})) 个 dex"

echo "[2/5] 删除旧条目 ..."
cd "$WORK"
for d in classes*.dex; do zip -q -d "$IN" "$d"; done

echo "[3/5] 按连续编号重排 ..."
i=0
for src in "${DEXES[@]}"; do
    i=$((i+1))
    if [ "$i" -eq 1 ]; then name="classes.dex"; else name="classes${i}.dex"; fi
    cp "$(basename "$src")" "/tmp/_renum_tmp.dex"
    mv /tmp/_renum_tmp.dex "$name"
    zip -q "$IN" "$name"
done

echo "[4/5] zipalign (so 页对齐) ..."
BT="${ANDROID_HOME:-$HOME/Library/Android/sdk}/build-tools"
VER="$(ls "$BT" | sort -V | tail -1)"
"$BT/$VER/zipalign" -f -p 16 "$IN" "$OUT.aligned"

echo "[5/5] 签名 ..."
export JAVA_HOME="${JAVA_HOME:-$HOME/.jdk/jdk-17.0.21.1+2/Contents/Home}"
# CI 工作流注入的是 SIGNING_* 名，本地调试可用 KS/KS_PASS/KEY_ALIAS/KEY_PASS。
KS="${KS:-${SIGNING_STORE_FILE:-$HOME/.android/debug.keystore}}"
KS_PASS="${KS_PASS:-${SIGNING_STORE_PASSWORD:-android}}"
KEY_ALIAS="${KEY_ALIAS:-${SIGNING_KEY_ALIAS:-androiddebugkey}}"
KEY_PASS="${KEY_PASS:-${SIGNING_KEY_PASSWORD:-android}}"
# build-tools 35 的 apksigner 只认 --ks-key-alias（--key-alias 已 Unsupported）。
"$BT/$VER/apksigner" sign --ks "$KS" --ks-pass "pass:$KS_PASS" \
    --ks-key-alias "$KEY_ALIAS" --key-pass "pass:$KEY_PASS" \
    --out "$OUT" "$OUT.aligned"
rm -f "$OUT.aligned"
echo "完成: $OUT"
