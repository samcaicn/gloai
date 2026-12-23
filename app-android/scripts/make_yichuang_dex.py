#!/usr/bin/env python3
"""把「易创相机」的 classes*.dex 打成 pre-dex jar，接入 :yichuang。

用法:
    # 1) 原始 APK（未加壳时可直接用）
    python scripts/make_yichuang_dex.py <原易创APK路径>
    # 2) 脱壳 dex 目录（本 APK 是加壳包，真正的 dex 由脱壳工具导出到 work/ycdump）
    python scripts/make_yichuang_dex.py ../reverse/apks/yichuang/work/ycdump
    # 3) 只要主程序引用闭包内的 dex（推荐，见下）
    python scripts/make_yichuang_dex.py <dex目录> --closure

产物:
    yichuang/libs/yichuang-dex.jar        （压缩后 < 95MB 时）
    yichuang/libs/yichuang-dex-1.jar ...  （超过时自动分片，每片 < 95MB）
    每个 jar 内 dex 条目位于根，命名 classes<1000+i>.dex。

关键说明:
    - 原 yichuang_7.2.0.apk 是加壳包：内含仅 3 个空壳 dex（约 3MB），真正的代码
      由脱壳流程导出为 work/ycdump/yc_dex_*.dex（约 198MB，含 LmZbActivity）。
    - 脱壳集混入了多个「世界」的 dex（不同次构建/插件化框架改写版），存在同名类
      不同父类的冲突（如 RxJava 混淆版 k.a.g 与未混淆版 io.reactivex.Observable）。
      ART 按 dex 顺序取第一个定义，因此 --closure 会：
        a) 以主程序 dex（默认 yc_dex_10_035.dex）为锚点做引用闭包，丢弃无关世界；
        b) 对仍冲突的文件排序，让与主程序一致的定义排在前面（混淆 rxjava 优先、
           插件改写版靠后、未混淆 rxjava 垫底），从而决定同名类的最终生效版本。
    - 压缩后通常单个文件即可（< GitHub 100MB 上限）；超限自动分片。
    - yichuang/build.gradle.kts 扫描 libs/*.jar 全量接入（含分片）。
"""
import hashlib
import os
import re
import struct
import sys
import zipfile

CHUNK_MAX = 95 * 1024 * 1024   # 留余量，别顶到 GitHub 100MB 硬上限
# 预置 dex 在 jar/APK 里的起始编号：必须与 app 自身 dex 数量衔接、整体连续
# （classes.dex, classes2.dex ...）。ART 的 DexPathList 按编号顺序加载，遇到断号
# 就停止，后面的 dex 全部不生效（表现为 ClassNotFoundException /「未装入 dex」）。
# 当前 app 侧产出 4 个 dex（classes.dex..classes4.dex），故从 5 起；
# 若将来 app 侧 dex 数变化，打包会因条目重名直接报错，据此调整此常量。
DEX_NAME_BASE = 5
DEFAULT_ANCHOR = "yc_dex_10_035.dex"

# 冲突文件排序：越靠前，其同名类定义越优先被 ART 采用
PREFER_FIRST = ["yc_dex_12_035.dex", "yc_dex_17_035.dex", "yc_dex_15_035.dex"]
PREFER_LAST = ["yc_dex_11_035.dex", "yc_dex_1_035.dex",
               "yc_dex_8_035.dex", "yc_dex_9_039.dex", "yc_dex_0_035.dex"]

CLS_RE = re.compile(r"^L[a-zA-Z0-9_$/]+;$")


def dex_key(name):
    if name == "classes.dex":
        return 0
    if name.startswith("classes") and name.endswith(".dex"):
        try:
            return int(name[len("classes"):-len(".dex")])
        except ValueError:
            pass
    return 9999


# ---------------------------------------------------------------- DEX 轻量解析
def _uleb128(b, off):
    r = 0
    s = 0
    while True:
        x = b[off]
        off += 1
        r |= (x & 0x7F) << s
        if not (x & 0x80):
            break
        s += 7
    return r, off


def dex_info(path):
    """返回 (定义的类名集合, 引用到的类型描述符集合)。只读 header/string/type/class_def。"""
    b = open(path, "rb").read()
    if b[:4] != b"dex\n":
        raise ValueError("bad dex magic")
    s_size, s_off = struct.unpack_from("<II", b, 56)
    t_size, t_off = struct.unpack_from("<II", b, 64)
    c_size, c_off = struct.unpack_from("<II", b, 96)
    str_off = struct.unpack_from("<%dI" % s_size, b, s_off)
    strings = []
    for so in str_off:
        _, p = _uleb128(b, so)
        e = b.index(b"\x00", p)
        strings.append(b[p:e].decode("utf-8", "replace"))
    types = struct.unpack_from("<%dI" % t_size, b, t_off)
    defs = set()
    for i in range(c_size):
        ci = struct.unpack_from("<I", b, c_off + i * 32)[0]
        defs.add(strings[types[ci]])
    refs = {s for s in strings if CLS_RE.match(s)}
    return defs, refs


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


def plan_dir(d, closure=False, anchor=DEFAULT_ANCHOR):
    """返回 (有序文件列表, 说明信息)。"""
    files = sorted(f for f in os.listdir(d) if f.endswith(".dex"))
    if not files:
        return [], "no dex"
    info = {}
    for f in files:
        try:
            info[f] = dex_info(os.path.join(d, f))
        except Exception as exc:  # noqa: BLE001
            print("skip(unreadable) %s: %s" % (f, exc))
    usable = sorted(info)

    kept = usable
    note = ""
    if closure:
        if anchor not in info:
            print("WARNING: anchor %s 不在目录中，退化为全量" % anchor)
        else:
            definers = {}
            for f, (defs, _) in info.items():
                for c in defs:
                    definers.setdefault(c, []).append(f)
            included = {anchor}
            changed = True
            while changed:
                changed = False
                defined = set()
                for f in included:
                    defined |= info[f][0]
                missing = set()
                for f in included:
                    missing |= info[f][1]
                missing -= defined
                newf = set()
                for c in missing:
                    for f in definers.get(c, []):
                        if f not in included:
                            newf.add(f)
                if newf:
                    included |= newf
                    changed = True
            kept = sorted(included)
            note = "closure(anchor=%s): %d/%d files" % (anchor, len(kept), len(usable))

    def rank(f):
        if f in PREFER_FIRST:
            return 0
        if f in PREFER_LAST:
            return 2
        return 1

    ordered = sorted(kept, key=lambda f: (rank(f), f))
    return ordered, note


R_PREFIX = "Lcom/luxin/yichuang/R"


def _patch_one(item):
    """multiprocessing worker(必须是模块级函数, Windows spawn 才能 pickle):
    对单个 dex 套用映射, 返回 (新dex, 命中数)。"""
    data, maps = item
    here = os.path.dirname(os.path.abspath(__file__))
    if here not in sys.path:
        sys.path.insert(0, here)
    from dexpatch_id import patch_dex
    out, ha, hc, skh, ska, ncls, nbad = patch_dex(data, maps, R_PREFIX)
    return out, ha + hc


def main():
    args = [a for a in sys.argv[1:] if not a.startswith("--")]
    opts = [a for a in sys.argv[1:] if a.startswith("--")]
    # --idmap <file>: 打包时一并把 dex 内硬编码的旧资源 ID 改写为新工程的值
    # (映射由 scripts/make_idmap.py 对比新旧 public.xml 生成)
    idmap_file = None
    if "--idmap" in opts:
        i = sys.argv.index("--idmap")
        if i + 1 >= len(sys.argv):
            print("usage: python scripts/make_yichuang_dex.py <apk|dex目录> [--closure] [--idmap <file>]")
            return 2
        idmap_file = sys.argv[i + 1]
        args = [a for a in args if a != idmap_file]
    if not args:
        print("usage: python scripts/make_yichuang_dex.py <apk|dex目录> [--closure] [--idmap <file>]")
        return 2
    src = args[0]
    if not os.path.exists(src):
        print("not found:", src)
        return 2

    if os.path.isfile(src):
        blobs = collect_from_apk(src)
        note = "apk"
    else:
        ordered, note = plan_dir(src, closure="--closure" in opts)
        if not ordered:
            print("no usable dex in:", src)
            return 1
        blobs = [open(os.path.join(src, f), "rb").read() for f in ordered]

    if not blobs:
        print("no dex found in:", src)
        return 1
    for i, b in enumerate(blobs):
        if not b.startswith(b"dex\n"):
            print("bad dex magic at index", i)
            return 1

    hits_total = 0
    if idmap_file:
        if not os.path.exists(idmap_file):
            print("not found:", idmap_file)
            return 2
        sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
        from dexpatch_id import load_maps
        maps = load_maps(idmap_file)
        print("映射: 数值 %d 条 / 资源名 %d 条 / 歧义 %d 个 -> patch ..."
              % (len(maps[0]), len(maps[1]), len(maps[2])))
        from multiprocessing import Pool

        # 脱壳集可达 198MB, 逐指令解码很慢; 按 dex 并行(与 dexpatch_id.py 一致)
        with Pool(min(8, len(blobs))) as pool:
            results = pool.map(_patch_one, [(b, maps) for b in blobs])
        blobs = [r[0] for r in results]
        hits_total = sum(r[1] for r in results)

    found = any(b"LmZbActivity" in d for d in blobs)

    root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    out_dir = os.path.join(root, "yichuang", "libs")
    os.makedirs(out_dir, exist_ok=True)
    for f in os.listdir(out_dir):
        if f.startswith("yichuang-dex") and f.endswith(".jar"):
            os.remove(os.path.join(out_dir, f))

    total = sum(len(b) for b in blobs)

    def dex_name(i):
        return "classes%d.dex" % (DEX_NAME_BASE + i)

    def pack(chunk, start=0):
        name = "yichuang-dex.jar" if len(chunk) == len(blobs) else "yichuang-dex-%d.jar" % (chunks.index(chunk) + 1)
        out = os.path.join(out_dir, name)
        with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as zout:
            for i, data in enumerate(chunk):
                zout.writestr(dex_name(start + i), data)
        return out, os.path.getsize(out)

    out, sz = pack(blobs)
    if sz <= CHUNK_MAX:
        chunks, outs = [blobs], [(out, sz)]
    else:
        os.remove(out)
        chunks, cur, cur_size = [], [], 0
        for b in blobs:
            if cur and cur_size + len(b) > CHUNK_MAX:
                chunks.append(cur)
                cur, cur_size = [], 0
            cur.append(b)
            cur_size += len(b)
        if cur:
            chunks.append(cur)
        outs, start = [], 0
        for c in chunks:
            outs.append(pack(c, start))
            start += len(c)

    for out, sz in outs:
        print("wrote %s | %.1f MB | sha256=%s" % (
            os.path.relpath(out, root), sz / 1048576.0,
            hashlib.sha256(open(out, "rb").read()).hexdigest()[:16]))
    print("source=%s | dex_total=%d (%.1f MB) chunks=%d LmZbActivity=%s patched_refs=%d" % (
        note, len(blobs), total / 1048576.0, len(chunks), found, hits_total))
    if not found:
        print("WARNING: LmZbActivity not found — 这不是易创相机的完整 dex 集")
    return 0


if __name__ == "__main__":
    sys.exit(main())
