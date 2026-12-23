#!/bin/bash
# 把预置 dex(yichuang-dex.jar) 中写死的旧资源 ID 重映射为本次构建的新 ID。
#
# 用法: remap_yichuang_dex.sh <old_ids.txt> <new_ids.txt> <in.jar> <out.jar>
#   old_ids.txt: aapt2 dump resources 原易创 APK（dex 里写死的 ID 来源）
#   new_ids.txt: aapt2 dump resources 本次构建的 APK（CI 随包导出的 res_ids.txt）
set -euo pipefail

OLD_IDS=$1
NEW_IDS=$2
IN_JAR=$3
OUT_JAR=$4
WORK=${WORK_DIR:-/Volumes/d/ai/zhibo/mobile/.work}
REPO=$(cd "$(dirname "$0")/.." && pwd)

mkdir -p "$WORK/remap"
cd "$WORK/remap"
rm -rf dexin dexout idmap.txt
mkdir -p dexin dexout

# 1) 生成 old -> new 映射（同名资源且 ID 不同者）
python3 "$REPO/scripts/gen_idmap.py" "$OLD_IDS" "$NEW_IDS" idmap.txt

# 2) 编译重映射工具
cc -O2 -o dexremap "$REPO/scripts/dexremap.c"

# 3) 解出 jar 内 dex，逐个重映射并重打包（条目名保持不变）
(cd dexin && unzip -o -j "$IN_JAR" >/dev/null)
for f in dexin/*.dex; do
  b=$(basename "$f")
  ./dexremap idmap.txt "$f" "dexout/$b"
done
rm -f "$OUT_JAR"
(cd dexout && zip -q -r -X "$OUT_JAR" '*.dex')
echo "wrote $OUT_JAR"
python3 - "$IN_JAR" "$OUT_JAR" <<'PY'
import sys, zipfile
a = set(zipfile.ZipFile(sys.argv[1]).namelist())
b = set(zipfile.ZipFile(sys.argv[2]).namelist())
print('entries in=%d out=%d missing=%s' % (len(a), len(b), sorted(a - b)[:5]))
PY
