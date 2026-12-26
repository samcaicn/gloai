#!/usr/bin/env python3
"""检查 APK 的 classes*.dex 内确实内置了 LicenseCodec 的公钥常量。

CI 在打包完成后调用，防止「公钥常量被裁剪/类没打进包」导致全盘激活失败。
用法: python3 scripts/check_apk_pubkey.py dist/app-arm64.apk [公钥base64]
"""
import sys
import zipfile

PUB_SPKI_B64 = (
    "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEUDsX2bNhkjfRD71Tg7ksKCSineXsG4qAk92boy0VWU31"
    "OiXZutSlDyHaXsKKHtSitfGTrkM7ZbGqHuVXN6GiDQ=="
)


def main():
    if len(sys.argv) < 2:
        print("usage: check_apk_pubkey.py <apk> [pub-spki-b64]", file=sys.stderr)
        return 2
    apk = sys.argv[1]
    pub = sys.argv[2] if len(sys.argv) > 2 else PUB_SPKI_B64
    need = pub[:48].encode("ascii")  # 前 48 字符足以唯一标识
    with zipfile.ZipFile(apk) as z:
        dexes = [n for n in z.namelist() if n.endswith(".dex")]
        if not dexes:
            print(f"{apk}: no classes*.dex found", file=sys.stderr)
            return 1
        hits = []
        for n in dexes:
            try:
                if need in z.read(n):
                    hits.append(n)
            except KeyError:
                pass
    if not hits:
        print(f"{apk}: license public key NOT found in any dex "
              f"(searched {len(dexes)} dex entries)", file=sys.stderr)
        return 1
    print(f"license pubkey embedded in: {', '.join(hits)}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
