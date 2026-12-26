#!/usr/bin/env bash
# Rebrand the yichuang 7.2 APK -> 绿幕AI, keep original dex/assets untouched.
#
# Source acquisition order:
#   1. ./yichuang720.apk already present (assembled upstream)
#   2. GitHub mirror: samcaicn/gloai reverse/ (public https + anonymous git-lfs)
#   3. Tencent Gongfeng mirror: AImarketing/aizhibo reverse/apks/yichuang/
#   4. assemble from local ./parts shards if present
# Then verify sha256 and continue.
set -euo pipefail
cd "$(dirname "$0")"
exec > >(tee build.log) 2>&1

APKTOOL="${APKTOOL:-/tmp/apktool.jar}"
if [ ! -s "$APKTOOL" ]; then
  curl -fsSL --retry 3 -o "$APKTOOL" \
    https://github.com/iBotPeaches/Apktool/releases/download/v2.11.1/apktool_2.11.1.jar
fi

SRC=yichuang720.apk
SHA=264100ecd3b6c621353aac81781286ccc49f95a753ad571c2a12f17a65742e1d
LFS_OID=264100ecd3b6c621353aac81781286ccc49f95a753ad571c2a12f17a65742e1d
LFS_SIZE=192837725

# Anonymous LFS batch-API download (works for public repos without git-lfs).
fetch_via_lfs_api() { # $1 = repo url like https://github.com/samcaicn/gloai
  local repo="$1" resp href
  resp="$(curl -fsSL --max-time 60 -X POST \
    -H 'Accept: application/vnd.git-lfs+json' -H 'Content-Type: application/vnd.git-lfs+json' \
    -d "{\"operation\":\"download\",\"transfers\":[\"basic\"],\"objects\":[{\"oid\":\"$LFS_OID\",\"size\":$LFS_SIZE}]}" \
    "$repo.git/info/lfs/objects/batch")" || return 1
  href="$(printf '%s' "$resp" | python3 -c "import sys,json;d=json.load(sys.stdin);o=d['objects'][0];print(o.get('actions',{}).get('download',{}).get('href',''))" 2>/dev/null)" || true
  [ -n "$href" ] || return 1
  curl -fsSL --max-time 900 -o "$SRC" "$href"
}

try_fetch() { # $1 = git url, $2 = branch, $3 = in-repo path
  local url="$1" br="$2" rel="$3" tmp
  command -v git-lfs >/dev/null 2>&1 || return 1
  tmp="$(mktemp -d)"
  git clone --depth 1 --branch "$br" --no-checkout "$url" "$tmp/r" >/dev/null 2>&1 || { rm -rf "$tmp"; return 1; }
  git -C "$tmp/r" checkout HEAD -- "$rel" || { rm -rf "$tmp"; return 1; }
  git -C "$tmp/r" lfs pull -I "$rel" >/dev/null 2>&1 || true
  if [ -s "$tmp/r/$rel" ] && [ "$(stat -c%s "$tmp/r/$rel")" -gt 100000000 ]; then
    cp "$tmp/r/$rel" "$SRC"; rm -rf "$tmp"; return 0
  fi
  rm -rf "$tmp"; return 1
}

if [ ! -s "$SRC" ]; then
  echo "== fetch via anonymous LFS batch API: GitHub gloai =="
  fetch_via_lfs_api https://github.com/samcaicn/gloai || true
  if [ -s "$SRC" ]; then echo "$SHA  $SRC" | sha256sum -c - 2>/dev/null || rm -f "$SRC"; fi
fi
if [ ! -s "$SRC" ]; then
  echo "== fetch via git clone + lfs pull: GitHub gloai =="
  try_fetch https://github.com/samcaicn/gloai.git feat/lansong-sdk reverse/apks/yichuang/yichuang_7.2.0.apk || true
fi
if [ ! -s "$SRC" ]; then
  echo "== fetch via git clone + lfs pull: gongfeng aizhibo =="
  try_fetch https://git.code.tencent.com/AImarketing/aizhibo.git feat/lansong-sdk reverse/apks/yichuang/yichuang_7.2.0.apk || true
fi
if [ ! -s "$SRC" ] && ls parts/yichuang720.apk.* >/dev/null 2>&1; then
  echo "== assemble from local shards =="
  cat parts/yichuang720.apk.* > "$SRC"
fi
[ -s "$SRC" ] || { echo "::error::no source apk available"; exit 1; }
echo "$SHA  $SRC" | sha256sum -c -

echo "== decode (-s: keep raw dex) =="
java -jar "$APKTOOL" d -s -f -o yc720 "$SRC"

echo "== rebrand text =="
python3 brand_replace.py yc720

echo "== launcher icon + login logo =="
cp icon_login_logo.png yc720/res/drawable-xxhdpi/icon_login_logo.png
for d in mdpi hdpi xhdpi xxhdpi xxxhdpi; do
  for cand in "yc720/res/mipmap-$d" "yc720/res/mipmap-$d-v4"; do
    if [ -d "$cand" ]; then cp "icons/ic_launcher_$d.png" "$cand/ic_launcher.png"; fi
  done
done

echo "== rebuild =="
java -jar "$APKTOOL" b yc720 -o unsigned.apk --use-aapt2

echo "== signing =="
if [ -n "${BRAND_KS:-}" ]; then
  # 固定证书（与 lansong 系列同源 secrets），跨版本覆盖安装不冲突
  KS="$BRAND_KS"; ALIAS="${BRAND_ALIAS:-lvmu}"
  KS_PASS="${BRAND_STORE_PASS:-}"; KEY_PASS="${BRAND_KEY_PASS:-}"
  echo "using fixed signing keystore: alias=$ALIAS"
else
  keytool -genkeypair -keystore lvmu-release.jks -storetype PKCS12 -alias lvmu \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -storepass 'lvmu@2026' -keypass 'lvmu@2026' \
    -dname 'CN=LvMuZhibo, OU=Mobile, O=LvMu, L=HZ, ST=ZJ, C=CN'
  KS=lvmu-release.jks; ALIAS=lvmu; KS_PASS='lvmu@2026'; KEY_PASS='lvmu@2026'
  echo "using fresh self-signed keystore (no SIGNING_* secrets)"
fi

APKSIGNER="$(ls -d "${ANDROID_HOME}"/build-tools/*/apksigner 2>/dev/null | sort -V | tail -1)"
[ -n "$APKSIGNER" ] || { echo "::error::apksigner not found"; exit 1; }

mkdir -p dist
"$APKSIGNER" sign \
  --ks "$KS" --ks-pass "pass:$KS_PASS" --key-pass "pass:$KEY_PASS" \
  --ks-key-alias "$ALIAS" \
  --out dist/lvmu-greenai-7.2-green.apk unsigned.apk

echo "== verify =="
"$APKSIGNER" verify dist/lvmu-greenai-7.2-green.apk
echo "built: $(stat -c%s dist/lvmu-greenai-7.2-green.apk) bytes"
