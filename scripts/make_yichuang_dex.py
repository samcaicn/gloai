#!/usr/bin/env python3
"""把原「易创相机」APK 的 classes*.dex 打成 pre-dex jar，接入 :yichuang。

用法:
    python scripts/make_yichuang_dex.py <原易创APK路径>

产物:
    yichuang/libs/yichuang-dex.jar   (classes.dex / classes2.dex ... 位于 jar 根)

AGP/D8 会把 jar 内的 dex 作为既有 dex 直接合并，不再编译任何反编译 Java 源码。
未执行本脚本时模块只提供 res/assets/jniLibs，app 侧反射启动走降级提示。
"""
import hashlib
import os
import sys
import zipfile


def dex_key(name):
    if name == "classes.dex":
        return 0
    if name.startswith("classes") and name.endswith(".dex"):
        try:
            return int(name[len("classes"):-len(".dex")])
        except ValueError:
            pass
    return 9999


def main():
    if len(sys.argv) != 2:
        print("usage: python scripts/make_yichuang_dex.py <原易创APK路径>")
        return 2
    apk = sys.argv[1]
    if not os.path.isfile(apk):
        print("APK not found:", apk)
        return 2

    root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    out_dir = os.path.join(root, "yichuang", "libs")
    os.makedirs(out_dir, exist_ok=True)
    out = os.path.join(out_dir, "yichuang-dex.jar")

    with zipfile.ZipFile(apk) as zin:
        dexes = sorted([n for n in zin.namelist()
                        if n == "classes.dex" or
                        (n.startswith("classes") and n.endswith(".dex"))],
                       key=dex_key)
        if not dexes:
            print("no classes*.dex in APK:", apk)
            return 1
        blobs = []
        for n in dexes:
            data = zin.read(n)
            if not data.startswith(b"dex\n"):
                print("bad dex magic:", n)
                return 1
            blobs.append(data)

    found = any(b"LmZbActivity" in d for d in blobs)
    if not found:
        print("WARNING: LmZbActivity not found in dex — 这似乎不是易创相机 APK")

    with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as zout:
        for i, data in enumerate(blobs):
            zout.writestr("classes.dex" if i == 0 else "classes%d.dex" % (i + 1), data)

    print("wrote %s | %d dex | %.1f MB | LmZbActivity=%s | sha256=%s" % (
        out, len(blobs), os.path.getsize(out) / 1048576.0, found,
        hashlib.sha256(open(out, "rb").read()).hexdigest()[:16]))
    return 0


if __name__ == "__main__":
    sys.exit(main())
