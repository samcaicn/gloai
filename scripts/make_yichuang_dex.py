#!/usr/bin/env python3
"""把「易创相机」的 classes*.dex 打成 pre-dex jar，接入 :yichuang。

用法:
    # 1) 原始 APK（未加壳时可直接用）
    python scripts/make_yichuang_dex.py <原易创APK路径>
    # 2) 脱壳 dex 目录（本 APK 是加壳包，真正的 dex 由脱壳工具导出到 work/ycdump/）
    python scripts/make_yichuang_dex.py ../reverse/apks/yichuang/work/ycdump

产物:
    yichuang/libs/yichuang-dex.jar        （总量 < 95MB 时）
    yichuang/libs/yichuang-dex-1.jar ...  （超过时自动分片，每片 < 95MB）
    jar 内 dex 从 classes5.dex 起连续编号（classes5.dex ... classes81.dex）。

重要 — 起始编号必须是 DEX_START=5：
    app 自身编译产物已占用 classes.dex ~ classes4.dex（实测 4 个）。
    AGP 把 jar 里的 classes*.dex 原样并入 APK，不做重命名；
    若 jar 内第一个 dex 叫 classes.dex/packageRelease 会报
    "Zip file ... already contains entry 'classes.dex', cannot overwrite"。
    从 classes5.dex 起既避开 app 主 dex，又保持编号连续（Android 只按
    classes.dex, classes2.dex ... 顺序加载，跳号会导致后续 dex 不被加载）。

说明:
    - 原 yichuang_7.2.0.apk 是加壳包：内含仅 3 个空壳 dex（约 3MB），
      真正的代码由脱壳流程导出为 77 个 yc_dex_*.dex（约 198MB，含 LmZbActivity）。
      因此本机必须用「目录」方式打包；直接喂 APK 会因缺类而白跑。
    - 单个 jar 超过 GitHub 100MB 文件上限会被推送拒绝，故自动分片。
    - yichuang/build.gradle.kts 扫描 libs/*.jar 全量接入（含分片）。
"""
import hashlib
import os
import struct
import sys
import zipfile

CHUNK_MAX = 95 * 1024 * 1024  # 留余量，别顶到 GitHub 100MB 硬上限
DEX_START = 5                 # app 自身已占 classes.dex~classes4.dex，必须从此编号起


def dex_header_ok(b):
    """校验 dex 头：脱壳产出的 dex 偶发头部被破坏（header_size 非 112、
    endian_tag 非 0x12345678、file_size 与实际不符）。这类坏 dex 会被 AGP
    原样并入 APK，构建通过但手机安装时 dexopt 校验失败（安装报错退出）。
    必须在打包前剔除。"""
    if len(b) < 112 or b[:5] != b"dex\n0":
        return False
    header_size = struct.unpack_from("<I", b, 0x24)[0]
    file_size = struct.unpack_from("<I", b, 0x20)[0]
    endian_tag = struct.unpack_from("<I", b, 0x28)[0]
    return header_size == 112 and file_size == len(b) and endian_tag == 0x12345678


def dex_key(name):
    if name == "classes.dex":
        return 0
    if name.startswith("classes") and name.endswith(".dex"):
        try:
            return int(name[len("classes"):-len(".dex")])
        except ValueError:
            pass
    return 9999


def collect_from_apk(apk):
    """从 APK 里取 classes*.dex（未加壳场景）。"""
    with zipfile.ZipFile(apk) as zin:
        names = sorted([n for n in zin.namelist()
                        if n == "classes.dex" or
                        (n.startswith("classes") and n.endswith(".dex"))],
                       key=dex_key)
        if not names:
            return []
        return [zin.read(n) for n in names]


def collect_from_dir(d):
    """从脱壳目录取 *.dex，按文件名排序。"""
    names = sorted(n for n in os.listdir(d) if n.endswith(".dex"))
    if not names:
        return []
    return [open(os.path.join(d, n), "rb").read() for n in names]


def main():
    if len(sys.argv) != 2:
        print("usage: python scripts/make_yichuang_dex.py <apk|dex目录>")
        return 2
    src = sys.argv[1]
    if not os.path.exists(src):
        print("not found:", src)
        return 2

    blobs = collect_from_apk(src) if os.path.isfile(src) else collect_from_dir(src)
    if not blobs:
        print("no dex found in:", src)
        return 1
    # 剔除头损坏的 dex（脱壳常见），避免构建过但手机安装时 dexopt 失败
    good = [b for b in blobs if dex_header_ok(b)]
    dropped = len(blobs) - len(good)
    if dropped:
        print("dropped %d bad-header dex (脱壳头部损坏)" % dropped)
    blobs = good
    if not blobs:
        print("all dex have bad headers:", src)
        return 1

    found = any(b"LmZbActivity" in d for d in blobs)

    root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    out_dir = os.path.join(root, "yichuang", "libs")
    os.makedirs(out_dir, exist_ok=True)
    # 清掉旧产物，避免残留分片
    for f in os.listdir(out_dir):
        if f.startswith("yichuang-dex") and f.endswith(".jar"):
            os.remove(os.path.join(out_dir, f))

    total = sum(len(b) for b in blobs)

    # chunk = (start_idx, blobs, seq)；编号全局连续：classes[DEX_START + global_i].dex
    def pack(start_idx, chunk, seq):
        name = "yichuang-dex.jar" if seq == 0 else "yichuang-dex-%d.jar" % seq
        out = os.path.join(out_dir, name)
        with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as zout:
            for j, data in enumerate(chunk):
                n = DEX_START + start_idx + j
                zout.writestr("classes.dex" if n == 1 else "classes%d.dex" % n, data)
        return out, os.path.getsize(out)

    # 先按整包打一个 jar；dex 压缩率通常很高，多数情况单文件即可
    out, sz = pack(0, blobs, 0)
    if sz <= CHUNK_MAX:
        chunks, outs = [blobs], [(out, sz)]
    else:
        os.remove(out)
        # 超限再按未压缩体积分片，保证每片压缩后仍在限额内
        chunks, cur, cur_size, cur_start = [], [], 0, 0
        for idx, b in enumerate(blobs):
            if cur and cur_size + len(b) > CHUNK_MAX:
                chunks.append((cur_start, cur))
                cur, cur_size, cur_start = [], 0, idx
            cur.append(b)
            cur_size += len(b)
        if cur:
            chunks.append((cur_start, cur))
        outs = [pack(s, c, i + 1) for i, (s, c) in enumerate(chunks)]

    for out, sz in outs:
        print("wrote %s | %.1f MB | sha256=%s" % (
            os.path.relpath(out, root), sz / 1048576.0,
            hashlib.sha256(open(out, "rb").read()).hexdigest()[:16]))
    print("dex_total=%d (%.1f MB) chunks=%d LmZbActivity=%s" % (
        len(blobs), total / 1048576.0, len(chunks), found))
    if not found:
        print("WARNING: LmZbActivity not found — 这不是易创相机的完整 dex 集")
    return 0


if __name__ == "__main__":
    sys.exit(main())
