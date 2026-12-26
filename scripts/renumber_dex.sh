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
# 用 python zipfile 提取: unzip 会按 entry 的 Unix mode 设文件权限(预置 jar 的 dex 常为
# 0444/0644), 解出的只读文件会让后续 dexpatch 覆写时报 Permission denied。
python3 - "$IN" "$WORK" <<'PY'
import re, sys, zipfile
z = zipfile.ZipFile(sys.argv[1])
for n in z.namelist():
    if re.fullmatch(r'classes\d*\.dex', n.split('/')[-1]):
        with open(sys.argv[2] + '/' + n.split('/')[-1], 'wb') as f:
            f.write(z.read(n))
PY
chmod -R u+w "$WORK"/classes*.dex 2>/dev/null || true
mapfile -t DEXES < <(ls "$WORK"/classes*.dex | sort -V)
echo "      共 $((${#DEXES[@]})) 个 dex"

if [ -n "$IDMAP" ]; then
  echo "[2/6] 按 idmap 精确改写预置 dex 的资源 ID（R 类 encoded_array + dalvik const 指令）..."
  if [ ! -s "$IDMAP" ]; then
    echo "      idmap 为空($IDMAP)：jar 内 ID 已与本次构建一致，跳过改写"
  else
    # 结构化改写：只碰 encoded_array 元素和 const/32、const/high16 等指令立即数，
    # 不做全文件数值扫描（旧 dexremap 逐字节替换会污染相邻重叠窗口，产生错误中间值）。
    # 只改写【预置 jar 的 dex】(按 jar 内条目名与 APK 条目名求交集)：app 自身 dex 的
    # R.*/常量本来就是本次构建的新 ID，若一并按 jar 旧表改写会被误伤(实测 115 个字段被改错)。
    LOG="$WORK/idmap_patch.log"
    ONLY_ARG=()
    # 预置 dex 可能来自多个 jar（yichuang-dex + lansong-dex），都需要参与匹配。
    : > "$WORK/jar_names.txt"
    JAR_FOUND=0
    for JAR_BIN in ${YICHUANG_JARS:-$REPO/yichuang/libs/yichuang-dex.jar $REPO/yichuang/libs/lansong-dex.jar}; do
      [ -f "$JAR_BIN" ] || continue
      JAR_FOUND=1
      unzip -Z1 "$JAR_BIN" 2>/dev/null | grep -E '^classes[0-9]*\.dex$' >> "$WORK/jar_names.txt"
    done
    sort -u "$WORK/jar_names.txt" -o "$WORK/jar_names.txt"
    if [ "$JAR_FOUND" = 1 ]; then
      : > "$WORK/only.txt"
      for f in "${DEXES[@]}"; do
        b="$(basename "$f")"
        grep -qx "$b" "$WORK/jar_names.txt" && echo "$b" >> "$WORK/only.txt"
      done
      echo "      预置 jar dex 匹配 $(wc -l < "$WORK/only.txt")/${#DEXES[@]} 个（其余为 app 自身 dex，原样保留）"
      ONLY_ARG=(--only "$WORK/only.txt")
    else
      echo "      ::warning::未找到任何 yichuang/libs/*.jar，无法区分预置 dex，将改写全部 dex"
    fi
    python3 "$REPO/scripts/dexpatch_id.py" "$IDMAP" "$WORK" "$WORK.patched" "${ONLY_ARG[@]}" 2>&1 | tee "$LOG"
    [ "${PIPESTATUS[0]}" -eq 0 ] || { echo "::error::dexpatch_id.py 执行失败"; exit 1; }
    for f in "${DEXES[@]}"; do
      b="$(basename "$f")"
      [ -s "$WORK.patched/$b" ] && mv "$WORK.patched/$b" "$f"
    done
    STAT="$(grep 'TOTAL' "$LOG" || true)"
    echo "      ${STAT:-改写统计缺失}"
    SK="$(echo "$STAT" | sed -n 's/.*skipped_high16: \([0-9]*\).*/\1/p')"
    if [ "${SK:-0}" -gt 0 ]; then
      echo "::warning::${SK} 处 const/high16 的旧值其新值低 16 位非零，无法原地改写已跳过（这些引用仍指向旧 ID）"
    fi
    SA="$(echo "$STAT" | sed -n 's/.*skipped_ambiguous: \([0-9]*\).*/\1/p')"
    if [ "${SA:-0}" -gt 0 ]; then
      echo "::warning::${SA} 处指令常量的旧 ID 在新旧资源表一对多歧义，无法确定唯一目标值已跳过（这些引用仍指向旧 ID）"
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
