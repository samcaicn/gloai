#!/usr/bin/env python3
"""把注入 dex 中硬编码的【原易创 apk 资源 id】批量重写为当前 APK 实际分配值。

背景：dex 由原 apk 编译产物直接注入，其中 R.id/R.layout 等是字面整数；
本工程重新编译资源后同名资源的 id 值不同，运行时 findViewById/inflate 全部错位。
本工具按 code_item 精确解码指令流，仅替换 const 系列指令的操作数，不动其他数据。

用法: python3 dexpatch_id.py <idmap.txt> <in_dir> <out_dir>
idmap 每行: old_hex new_hex
"""
import struct
import sys
import os

SIZES = {}
def _fill(rng, sz):
    for op in rng:
        SIZES[op] = sz

_fill(range(0x00, 0x12), 1)
SIZES.update({0x12: 1, 0x13: 2, 0x14: 3, 0x15: 2, 0x16: 2, 0x17: 3, 0x18: 5, 0x19: 2,
              0x1a: 2, 0x1b: 3, 0x1c: 2, 0x1d: 1, 0x1e: 1, 0x1f: 2, 0x20: 2, 0x21: 1,  # 0x1d/0x1e=monitor-enter/exit(1) 0x1f=check-cast(2)
              0x22: 2, 0x23: 3, 0x24: 3, 0x25: 5, 0x26: 3, 0x27: 1,
              0x28: 1, 0x29: 2, 0x2a: 3, 0x2b: 3, 0x2c: 3})
_fill(range(0x2d, 0x3e), 2)
_fill(range(0x3e, 0x44), 1)
_fill(range(0x44, 0x52), 2)
_fill(range(0x52, 0x60), 2)
_fill(range(0x60, 0x6e), 2)
_fill(range(0x6e, 0x73), 3)
_fill(range(0x73, 0x79), 3)
_fill(range(0x79, 0x7b), 1)
_fill(range(0x7b, 0x90), 1)
_fill(range(0x90, 0xb0), 2)
_fill(range(0xb0, 0xd0), 1)
_fill(range(0xd0, 0xe3), 2)
SIZES[0xfa] = 4; SIZES[0xfb] = 4; SIZES[0xfc] = 3; SIZES[0xfd] = 3; SIZES[0xfe] = 2; SIZES[0xff] = 2


def load_map(path):
    m = {}
    for line in open(path):
        parts = line.split()
        if len(parts) == 2:
            m[int(parts[0], 16)] = int(parts[1], 16)
    return m


def u16(b, o):
    return struct.unpack_from('<H', b, o)[0]


def u32(b, o):
    return struct.unpack_from('<I', b, o)[0]


def find_code_items(b):
    code_offs = []
    class_defs_size, class_defs_off = u32(b, 0x60), u32(b, 0x64)

    def uleb(off):
        r = 0
        s = 0
        n = 0
        while n < 5:
            x = b[off]; off += 1
            r |= (x & 0x7f) << s
            if not (x & 0x80):
                return r, off
            s += 7
            n += 1
        raise ValueError('uleb@%x' % off)

    print('  class_defs=%d @%x' % (class_defs_size, class_defs_off), file=sys.stderr, flush=True)
    for ci in range(class_defs_size):
        base = class_defs_off + ci * 32
        class_data_off = u32(b, base + 24)
        if class_data_off == 0:
            continue
        p = class_data_off
        try:
            static_n, p = uleb(p)
            instance_n, p = uleb(p)
            direct_n, p = uleb(p)
            virtual_n, p = uleb(p)
        except Exception as e:
            print('  hdr err cls#%d @%x %s' % (ci, class_data_off, e), file=sys.stderr, flush=True)
            continue
        if max(static_n, instance_n, direct_n, virtual_n) > 200000:
            print('  suspicious counts cls#%d: %d %d %d %d' % (ci, static_n, instance_n, direct_n, virtual_n), file=sys.stderr, flush=True)
            continue
        try:
            for _ in range(static_n + instance_n):
                _, p = uleb(p)
                _, p = uleb(p)
            for group_n in (direct_n, virtual_n):
                last = 0
                for _ in range(group_n):
                    d, p = uleb(p)
                    last += d
                    _, p = uleb(p)
                    co, p = uleb(p)
                    if co:
                        code_offs.append(co)
        except Exception as e:
            print('  body err cls#%d: %s' % (ci, e), file=sys.stderr, flush=True)
    return sorted(set(code_offs))


def patch_dex(data, idmap):
    b = bytearray(data)
    hits = 0
    codes = find_code_items(b)
    print('  code_items=%d' % len(codes), file=sys.stderr, flush=True)
    for co in codes:
        try:
            pos = co + 16
            insns_size = u32(b, pos)
            pos += 4
            i = 0
            while i < insns_size and pos + (i + 6) * 2 <= len(b):
                op = b[pos + i * 2] & 0xff
                if op == 0x00 and (b[pos + i * 2 + 1] & 0xff) != 0:
                    ident = b[pos + i * 2 + 1]
                    if ident in (1, 2):
                        size = u16(b, pos + (i + 1) * 2)
                        # packed-switch: ident+size+first_key+targets = size*2+4 units
                        # sparse-switch: ident+size+keys+targets  = size*4+2 units
                        i += (size * 2 + 4) if ident == 1 else (size * 4 + 2)
                    elif ident == 3:
                        ew = b[pos + (i + 1) * 2]
                        sz = u16(b, pos + (i + 2) * 2)
                        i += 4 + (ew * sz + 1) // 2
                    else:
                        i += 1
                    continue
                v = None
                if op == 0x13:
                    v = u16(b, pos + (i + 1) * 2)
                elif op in (0x14, 0x17):
                    v = u32(b, pos + (i + 1) * 2)
                elif op in (0x15, 0x19):
                    v = u16(b, pos + (i + 1) * 2) << 16
                if v is not None and v in idmap:
                    nv = idmap[v]
                    if op == 0x13:
                        struct.pack_into('<H', b, pos + (i + 1) * 2, nv & 0xffff)
                    elif op in (0x14, 0x17):
                        struct.pack_into('<I', b, pos + (i + 1) * 2, nv)
                    elif op in (0x15, 0x19):
                        struct.pack_into('<H', b, pos + (i + 1) * 2, nv >> 16)
                    hits += 1
                i += SIZES.get(op, 1)
        except Exception as e:
            print('  code err @%x: %s' % (co, e), file=sys.stderr, flush=True)
    # 修复 dex 头 signature(SHA-1@12) 与 checksum(adler32@8)
    b = bytearray(b)
    import hashlib
    sig = hashlib.sha1(bytes(b[32:])).digest()
    b[12:32] = sig
    a1, a2 = 1, 0
    for x in b[12:]:
        a1 = (a1 + x) % 65521
        a2 = (a2 + a1) % 65521
    struct.pack_into('<I', b, 8, (a2 << 16) | a1)
    return bytes(b), hits


def _work(args):
    name, src_dir, dst_dir, mapfile = args
    idmap = load_map(mapfile)
    data = open(os.path.join(src_dir, name), 'rb').read()
    out, hits = patch_dex(data, idmap)
    open(os.path.join(dst_dir, name), 'wb').write(out)
    return name, hits


def main():
    mapfile, src_dir, dst_dir = sys.argv[1], sys.argv[2], sys.argv[3]
    os.makedirs(dst_dir, exist_ok=True)
    names = [n for n in sorted(os.listdir(src_dir)) if n.endswith('.dex')]
    from multiprocessing import Pool
    total = 0
    with Pool(min(8, len(names))) as pool:
        for name, hits in pool.imap_unordered(_work, [(n, src_dir, dst_dir, mapfile) for n in names]):
            total += hits
            print('%s: patched %d refs' % (name, hits), flush=True)
    print('TOTAL patched:', total)


if __name__ == '__main__':
    main()
