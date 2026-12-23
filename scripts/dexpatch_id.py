#!/usr/bin/env python3
"""把注入 dex 中硬编码的【原易创 apk 资源 id】精确重写为当前 APK 实际分配值。

为什么必须精确：dex 里 4 字节值可能落在任意字节偏移。全文件暴力扫描（无论步长
1 还是 2）都有两个致命问题：漏相位漏改、相邻重叠窗口把已改好的值二次改坏。
本工具只改两类【运行时真正取资源 ID】的位置，其余数据一律不动：

  1) code_item 指令流里的 const 系列操作数（javac 把 public static final int
     内联成字面量的产物）——按 dalvik 指令长度表逐条解码定位；
  2) R$<type>.class 的静态字段初始值（encoded_array，含 styleable 的数组嵌套），
     字段名=资源名、顺序=static_fields 顺序。

同时修复 dex 头 checksum(adler32) / signature(sha1)。

用法: python3 dexpatch_id.py <idmap.txt> <in_dir> <out_dir> [--r-prefix Lcom/luxin/yichuang/R]
idmap 每行: old_hex new_hex
"""
import os
import sys
import struct
import zlib
import hashlib

# ---- dalvik 指令长度表（单位 2 字节 code unit）；payload 由 0x00 引导单独处理 ----
SIZES = {}
def _fill(rng, sz):
    for op in rng:
        SIZES[op] = sz
_fill(range(0x00, 0x12), 1)
SIZES.update({0x12: 1, 0x13: 2, 0x14: 3, 0x15: 2, 0x16: 2, 0x17: 3, 0x18: 5, 0x19: 2,
              0x1a: 2, 0x1b: 3, 0x1c: 2, 0x1d: 1, 0x1e: 1, 0x1f: 2, 0x20: 2, 0x21: 1,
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

VALUE_BYTE=0x00; VALUE_SHORT=0x02; VALUE_CHAR=0x03; VALUE_INT=0x04; VALUE_LONG=0x06
VALUE_FLOAT=0x10; VALUE_DOUBLE=0x11; VALUE_METHOD_TYPE=0x15; VALUE_METHOD_HANDLE=0x16
VALUE_STRING=0x17; VALUE_TYPE=0x18; VALUE_FIELD=0x19; VALUE_METHOD=0x1a; VALUE_ENUM=0x1b
VALUE_ARRAY=0x1c; VALUE_ANNOTATION=0x1d; VALUE_NULL=0x1e; VALUE_BOOLEAN=0x1f

R_PREFIX = 'Lcom/luxin/yichuang/R'


def u16(b, o): return struct.unpack_from('<H', b, o)[0]
def u32(b, o): return struct.unpack_from('<I', b, o)[0]


def uleb(b, o):
    r = 0; s = 0
    for _ in range(5):
        x = b[o]; o += 1
        r |= (x & 0x7f) << s
        if not (x & 0x80):
            return r, o
        s += 7
    raise ValueError('uleb')


def load_map(path):
    m = {}
    for line in open(path):
        parts = line.split()
        if len(parts) == 2:
            m[int(parts[0], 16)] = int(parts[1], 16)
    return m


# ---------------------------------------------------------------- encoded_array
def patch_encoded_array(b, off, idmap, depth=0):
    """就地改写 encoded_array 中的 int 值；返回 (新偏移, 命中数)。array 元素值定宽编码，
    替换保持原 arg 宽度（截断/符号扩展到同样的字节数）。"""
    if depth > 8:
        raise ValueError('encoded_array 嵌套过深')
    n, p = uleb(b, off)
    hits = 0
    for _ in range(n):
        hdr = b[p]; p += 1
        arg = hdr >> 5
        typ = hdr & 0x1f
        width = arg + 1
        if typ == VALUE_INT:
            v = int.from_bytes(b[p:p + width], 'little', signed=True)
            nv = idmap.get(v)
            if nv is not None:
                lo = 1 << (8 * width - 1)
                hi = lo - 1
                sv = nv if nv < lo else nv - 2 * lo
                if not (-lo <= sv <= hi):
                    raise ValueError('新值 %d 超出原宽度 %d 字节' % (nv, width))
                b[p:p + width] = sv.to_bytes(width, 'little', signed=True)
                hits += 1
            p += width
        elif typ == VALUE_ARRAY:
            sub, p = patch_encoded_array(b, p, idmap, depth + 1)
            hits += sub
        elif typ in (VALUE_NULL, VALUE_BOOLEAN):
            continue
        elif typ == VALUE_ANNOTATION:
            raise ValueError('encoded_array 内含 annotation，未支持')
        else:
            p += width          # byte/short/char/long/float/double/字符串索引等定宽类型
    return hits, p


# ---------------------------------------------------------------- class_defs
def iter_r_static_values(b, r_prefix):
    """生成器：产出所有 R$<type>; 类的 encoded_array 偏移。"""
    cd_size, cd_off = u32(b, 0x60), u32(b, 0x64)
    type_ids_off = u32(b, 0x44)
    str_ids_off = u32(b, 0x3c)

    lim = len(b)

    def string(idx):
        off = u32(b, str_ids_off + idx * 4)
        if not (0 < off < lim):
            raise ValueError('string off 越界')
        _, p = uleb(b, off)
        if p >= lim:
            raise ValueError('string 体越界')
        end = b.index(b'\x00', p)
        return b[p:end].decode('utf-8', 'replace')

    for ci in range(cd_size):
        base = cd_off + ci * 32
        if base + 32 > lim:
            break
        tidx = u32(b, base)
        if type_ids_off + tidx * 4 + 4 > lim:
            # 个别 dex(如 classes56)尾部 class_def 的 class_idx 无效，跳过避免整体失败
            continue
        # type_ids[class_idx] 才是描述符的字符串索引，必须做一次间接寻址
        if str_ids_off + u32(b, type_ids_off + tidx * 4) * 4 + 4 > lim:
            continue
        try:
            desc = string(u32(b, type_ids_off + tidx * 4))
        except Exception:
            continue
        if desc.startswith(r_prefix + '$') and desc.endswith(';'):
            so = u32(b, base + 28)
            if 0 < so < lim:
                yield so


def find_code_items(b):
    code_offs = []
    cd_size, cd_off = u32(b, 0x60), u32(b, 0x64)
    lim = len(b)
    for ci in range(cd_size):
        base = cd_off + ci * 32
        cdo = u32(b, base + 24)
        if cdo == 0:
            continue
        p = cdo
        try:
            static_n, p = uleb(b, p)
            instance_n, p = uleb(b, p)
            direct_n, p = uleb(b, p)
            virtual_n, p = uleb(b, p)
        except Exception:
            continue
        if max(static_n, instance_n, direct_n, virtual_n) > 200000:
            continue
        try:
            for _ in range(static_n + instance_n):
                _, p = uleb(b, p); _, p = uleb(b, p)
            for group_n in (direct_n, virtual_n):
                last = 0
                for _ in range(group_n):
                    d, p = uleb(b, p); last += d
                    _, p = uleb(b, p)
                    co, p = uleb(b, p)
                    if co and 0 < co < lim - 16:
                        code_offs.append(co)
        except Exception:
            continue
    return sorted(set(code_offs))


def patch_code_items(b, idmap):
    hits = 0
    skipped_high16 = 0
    for co in find_code_items(b):
        pos = co + 16
        insns_size = u32(b, pos)
        if insns_size == 0 or pos + insns_size * 2 > len(b):
            continue
        pos += 4
        i = 0
        while i < insns_size:
            ip = pos + i * 2
            if ip + 2 > len(b):
                break
            op = b[ip] & 0xff
            if op == 0x00 and (b[ip + 1] & 0xff) != 0:
                ident = b[ip + 1]
                if ident in (1, 2):          # packed/sparse-switch payload
                    size = u16(b, pos + (i + 1) * 2)
                    i += (size * 2 + 1) if ident == 1 else (size * 4 + 1)
                elif ident == 3:             # fill-array-data payload
                    ew = b[pos + (i + 1) * 2]
                    sz = u16(b, pos + (i + 2) * 2)
                    i += 4 + (ew * sz + 1) // 2
                else:
                    i += 1
                continue
            if op == 0x14 or op == 0x17:     # const/32, const-wide/32
                v = struct.unpack_from('<I', b, ip + 2)[0]
                nv = idmap.get(v)
                if nv is not None:
                    struct.pack_into('<I', b, ip + 2, nv)
                    hits += 1
            elif op == 0x15 or op == 0x19:   # const/high16, const-wide/high16
                imm = u16(b, ip + 2)
                v = imm << 16
                if v & 0x80000000:
                    v -= 1 << 32
                nv = idmap.get(v)
                if nv is not None:
                    if nv & 0xffff:
                        # high16 无法表达低16位非零的新值；强改会让指令长度变化、全体跳转失效。
                        # 这类旧值极少(每种资源表首个 ID 恰为 xx0000 时)，跳过并留痕。
                        skipped_high16 += 1
                    else:
                        struct.pack_into('<H', b, ip + 2, nv >> 16)
                        hits += 1
            elif op == 0x13 or op == 0x16:   # const/16, const-wide/16（值域太小不会命中，跳过）
                pass
            elif op == 0x18:                 # const-wide（8 字节原样）
                v = struct.unpack_from('<q', b, ip + 2)[0]
                nv = idmap.get(v)
                if nv is not None:
                    struct.pack_into('<q', b, ip + 2, nv)
                    hits += 1
            i += SIZES.get(op, 1)
    return hits, skipped_high16


def fix_header(b):
    sig = hashlib.sha1(bytes(b[32:])).digest()
    b[12:32] = sig
    struct.pack_into('<I', b, 8, zlib.adler32(bytes(b[12:])) & 0xffffffff)


def patch_dex(data, idmap, r_prefix):
    b = bytearray(data)
    hits_arrays = 0
    for so in iter_r_static_values(b, r_prefix):
        try:
            h, _ = patch_encoded_array(b, so, idmap)
            hits_arrays += h
        except Exception as e:
            print('  static_values@%x err: %s' % (so, e), file=sys.stderr)
    hits_code, skipped = patch_code_items(b, idmap)
    fix_header(b)
    return bytes(b), hits_arrays, hits_code, skipped


def _work(args):
    name, src_dir, dst_dir, mapfile, r_prefix = args
    try:
        idmap = load_map(mapfile)
        data = open(os.path.join(src_dir, name), 'rb').read()
        out, ha, hc, sk = patch_dex(data, idmap, r_prefix)
        open(os.path.join(dst_dir, name), 'wb').write(out)
        return name, ha, hc, sk, None
    except Exception as e:
        return name, 0, 0, 0, '%s: %s' % (name, e)


def main():
    if len(sys.argv) < 4:
        print(__doc__)
        return 2
    mapfile, src_dir, dst_dir = sys.argv[1], sys.argv[2], sys.argv[3]
    r_prefix = R_PREFIX
    if '--r-prefix' in sys.argv:
        r_prefix = sys.argv[sys.argv.index('--r-prefix') + 1]
    os.makedirs(dst_dir, exist_ok=True)
    names = [n for n in sorted(os.listdir(src_dir)) if n.endswith('.dex')]
    from multiprocessing import Pool
    jobs = [(n, src_dir, dst_dir, mapfile, r_prefix) for n in names]
    ta = tc = tk = 0
    errs = []
    with Pool(min(8, max(1, len(jobs)))) as pool:
        for name, ha, hc, sk, err in pool.imap_unordered(_work, jobs):
            if err:
                errs.append(err)
                print('::error::%s' % err, flush=True)
                continue
            ta += ha; tc += hc; tk += sk
            print('%s: arrays %d, code %d, skipped_high16 %d'
                  % (name, ha, hc, sk), flush=True)
    print('TOTAL arrays:', ta, ' code:', tc, ' sum:', ta + tc,
          ' skipped_high16:', tk)
    if errs:
        sys.exit(1)


if __name__ == '__main__':
    sys.exit(main())
