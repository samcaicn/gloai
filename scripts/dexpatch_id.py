#!/usr/bin/env python3
"""把注入 dex 中硬编码的【原易创 apk 资源 id】精确重写为当前 APK 实际分配值。

为什么必须精确：dex 里 4 字节值可能落在任意字节偏移。全文件暴力扫描（无论步长
1 还是 2）都有两个致命问题：漏相位漏改、相邻重叠窗口把已改好的值二次改坏。
本工具只改两类【运行时真正取资源 ID】的位置，其余数据一律不动：

  1) R$<type>.class 的静态字段初始值（encoded_array）：按【字段名】查表改写。
     旧包里存在「多个资源名共享同一旧 ID」的一对多，只有字段名能区分，数值映射
     在这种旧 ID 上二义，故按名写入；
  2) code_item 指令流里的 const 系列操作数（javac 把 public static final int
     内联成字面量的产物）——按 dalvik 指令长度表逐条解码定位。这类常量不带资源名，
     遇到一对多歧义旧 ID 无法判断指向谁，只能跳过并计数。

同时修复 dex 头 checksum(adler32) / signature(sha1)。

用法: python3 dexpatch_id.py <idmap_prefix> <in_dir> <out_dir> [--r-prefix Lcom/luxin/yichuang/R]
读取三个映射文件（由 gen_idmap.py 生成）：
  <prefix>        old_hex new_hex        —— 无歧义旧 ID 的数值映射
  <prefix>.names  old_hex new_hex type/name —— 逐资源名映射（R 类 encoded_array 用）
  <prefix>.ambig  每行一个旧 ID          —— 一对多歧义，指令常量遇到即跳过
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


def make_string_reader(b):
    str_ids_off = u32(b, 0x3c)
    lim = len(b)

    def string(idx):
        if idx < 0:
            raise ValueError('负字符串索引')
        off = u32(b, str_ids_off + idx * 4)
        if not (0 < off < lim):
            raise ValueError('string off 越界')
        _, p = uleb(b, off)
        if p >= lim:
            raise ValueError('string 体越界')
        end = b.index(b'\x00', p)
        return b[p:end].decode('utf-8', 'replace')
    return string


# ---------------------------------------------------------------- 映射加载
def load_maps(prefix):
    """返回 (oid_map, names, ambig)。
    oid_map: {old_int: new_int} 仅无歧义
    names:   {(r_subtype, res_type, res_name): new_int}
    ambig:   {old_int, ...}
    """
    oid_map = {}
    try:
        for line in open(prefix):
            parts = line.split()
            if len(parts) == 2:
                oid_map[int(parts[0], 16)] = int(parts[1], 16)
    except FileNotFoundError:
        pass
    names = {}
    try:
        for line in open(prefix + '.names'):
            parts = line.split()
            if len(parts) >= 3:
                nid = int(parts[1], 16)
                t, n = parts[2].split('/', 1)
                # R 子类名即资源类型；同一 (类型, 名) 在新表中唯一
                names[(t, n)] = nid
    except FileNotFoundError:
        pass
    ambig = set()
    try:
        for line in open(prefix + '.ambig'):
            s = line.split()
            if s:
                ambig.add(int(s[0], 16))
    except FileNotFoundError:
        pass
    return oid_map, names, ambig


def load_map(path):
    oid_map, _, _ = load_maps(path)
    return oid_map


# ---------------------------------------------------------------- encoded_array
def patch_encoded_array(b, off, getval, depth=0, sub_getval=None):
    """就地改写 encoded_array 中的 int 值；返回 (命中数, 新偏移)。
    array 元素值定宽编码，替换保持原 arg 宽度（截断/符号扩展到同样的字节数）。
    getval(i, old_value) -> 新值或 None。sub_getval 用于嵌套数组元素（无字段名上下文）。"""
    if depth > 8:
        raise ValueError('encoded_array 嵌套过深')
    n, p = uleb(b, off)
    hits = 0
    for i in range(n):
        hdr = b[p]; p += 1
        arg = hdr >> 5
        typ = hdr & 0x1f
        width = arg + 1
        if typ == VALUE_INT:
            v = int.from_bytes(b[p:p + width], 'little', signed=True)
            nv = getval(i, v)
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
            sg = sub_getval if sub_getval is not None else (lambda j, v: None)
            sub, p = patch_encoded_array(b, p, sg, depth + 1, sub_getval=sub_getval)
            hits += sub
        elif typ in (VALUE_NULL, VALUE_BOOLEAN):
            continue
        elif typ == VALUE_ANNOTATION:
            raise ValueError('encoded_array 内含 annotation，未支持')
        else:
            p += width          # byte/short/char/long/float/double/字符串索引等定宽类型
    return hits, p


# ---------------------------------------------------------------- class_defs
def iter_r_classes(b, r_prefix):
    """生成器：产出 (rtype, class_data_off, static_values_off, string_reader)。
    rtype 为 R 的子类名（资源种类，如 id/drawable/attr）。"""
    cd_size, cd_off = u32(b, 0x60), u32(b, 0x64)
    type_ids_off = u32(b, 0x44)
    str_ids_off = u32(b, 0x3c)
    lim = len(b)
    string = make_string_reader(b)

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
            cdo = u32(b, base + 24)
            so = u32(b, base + 28)
            rtype = desc[len(r_prefix) + 1:-1]
            yield rtype, cdo, so, string


def read_class_data_static_fields(b, cdo):
    """返回 (static_n, [field_idx,...])；失败返回 None。"""
    lim = len(b)
    p = cdo
    try:
        static_n, p = uleb(b, p)
        _, p = uleb(b, p)
        _, p = uleb(b, p)
        _, p = uleb(b, p)
        idxs = []
        last = 0
        for _ in range(static_n):
            d, p = uleb(b, p)
            _, p = uleb(b, p)
            last += d
            idxs.append(last)
        if p > lim:
            return None
        return static_n, idxs
    except Exception:
        return None


def field_res_names(b, idxs, r_prefix, string):
    """把 static field 索引翻译成 (rtype, res_name)；任一环节失败该字段为 None。"""
    fids_size, fids_off = u32(b, 0x50), u32(b, 0x54)
    type_ids_off = u32(b, 0x44)
    lim = len(b)
    out = []
    for fi in idxs:
        if fi >= fids_size or fids_off + fi * 8 + 8 > lim:
            out.append(None)
            continue
        # field_id = (class_idx u16, type_idx u16, name_idx u32)；
        # 声明类(class_idx) 才标识字段属于哪个 R$<type>，值类型恒为 I。
        cls = u16(b, fids_off + fi * 8)
        ni = u32(b, fids_off + fi * 8 + 4)
        try:
            tdesc = string(u32(b, type_ids_off + cls * 4))
            nm = string(ni)
            if tdesc.startswith(r_prefix + '$') and tdesc.endswith(';'):
                out.append((tdesc[len(r_prefix) + 1:-1], nm))
            else:
                out.append(None)
        except Exception:
            out.append(None)
    return out


def patch_r_arrays(b, r_prefix, oid_map, names):
    """按字段名改写所有 R$* 类的 static encoded_array。"""
    hits = 0
    ncls = 0
    ncls_bad = 0
    for rtype, cdo, so, string in iter_r_classes(b, r_prefix):
        ncls += 1
        if not (0 < so < len(b)):
            continue
        parsed = read_class_data_static_fields(b, cdo) if cdo else None
        if parsed:
            static_n, idxs = parsed
            fnames = field_res_names(b, idxs, r_prefix, string)
        else:
            static_n, fnames = 0, []
        try:
            n_elems = uleb(b, so)[0]
        except Exception:
            n_elems = -1
        # 元素数必须等于静态字段数，否则无法按字段名对齐（脱壳产物可能错位），整类跳过
        if n_elems != static_n or n_elems <= 0:
            ncls_bad += 1
            continue

        def getval(i, v, rtype=rtype, fnames=fnames):
            if i < len(fnames):
                nm = fnames[i]
                if nm is not None:
                    nv = names.get((nm[0], nm[1]))
                    if nv is not None:
                        return nv
            return oid_map.get(v)

        try:
            h, _ = patch_encoded_array(b, so, getval, sub_getval=oid_map.get)
            hits += h
        except Exception as e:
            print('  static_values@%x err: %s' % (so, e), file=sys.stderr)
    return hits, ncls, ncls_bad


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


def patch_code_items(b, oid_map, ambig):
    hits = 0
    skipped_high16 = 0
    skipped_ambiguous = 0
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
                if v in ambig:
                    skipped_ambiguous += 1
                else:
                    nv = oid_map.get(v)
                    if nv is not None:
                        struct.pack_into('<I', b, ip + 2, nv)
                        hits += 1
            elif op == 0x15 or op == 0x19:   # const/high16, const-wide/high16
                imm = u16(b, ip + 2)
                v = imm << 16
                if v & 0x80000000:
                    v -= 1 << 32
                if v in ambig:
                    skipped_ambiguous += 1
                else:
                    nv = oid_map.get(v)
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
                if v in ambig:
                    skipped_ambiguous += 1
                else:
                    nv = oid_map.get(v)
                    if nv is not None:
                        struct.pack_into('<q', b, ip + 2, nv)
                        hits += 1
            i += SIZES.get(op, 1)
    return hits, skipped_high16, skipped_ambiguous


def fix_header(b):
    sig = hashlib.sha1(bytes(b[32:])).digest()
    b[12:32] = sig
    struct.pack_into('<I', b, 8, zlib.adler32(bytes(b[12:])) & 0xffffffff)


def patch_dex(data, maps, r_prefix):
    oid_map, names, ambig = maps
    b = bytearray(data)
    hits_arrays, ncls, ncls_bad = patch_r_arrays(b, r_prefix, oid_map, names)
    hits_code, sk_h, sk_a = patch_code_items(b, oid_map, ambig)
    fix_header(b)
    return bytes(b), hits_arrays, hits_code, sk_h, sk_a, ncls, ncls_bad


_MAPS = None


def _pool_init(mapfile, only_file):
    global _MAPS, _ONLY
    _MAPS = load_maps(mapfile)
    _ONLY = None
    if only_file:
        try:
            with open(only_file) as f:
                _ONLY = {ln.strip() for ln in f if ln.strip()}
        except FileNotFoundError:
            _ONLY = None


_ONLY = None          # 只允许改写的 dex 名集合（None=不限）


def _work(args):
    name, src_dir, dst_dir, r_prefix = args
    try:
        data = open(os.path.join(src_dir, name), 'rb').read()
        if _ONLY is not None and name not in _ONLY:
            open(os.path.join(dst_dir, name), 'wb').write(data)
            return name, -1, 0, 0, 0, 0, 0, None
        out, ha, hc, skh, ska, ncls, nbad = patch_dex(data, _MAPS, r_prefix)
        open(os.path.join(dst_dir, name), 'wb').write(out)
        return name, ha, hc, skh, ska, ncls, nbad, None
    except Exception as e:
        return name, 0, 0, 0, 0, 0, 0, '%s: %s' % (name, e)


def main():
    if len(sys.argv) < 4:
        print(__doc__)
        return 2
    mapfile, src_dir, dst_dir = sys.argv[1], sys.argv[2], sys.argv[3]
    r_prefix = R_PREFIX
    if '--r-prefix' in sys.argv:
        r_prefix = sys.argv[sys.argv.index('--r-prefix') + 1]
    only_file = None
    if '--only' in sys.argv:
        only_file = sys.argv[sys.argv.index('--only') + 1]
    os.makedirs(dst_dir, exist_ok=True)
    names = [n for n in sorted(os.listdir(src_dir)) if n.endswith('.dex')]
    from multiprocessing import Pool
    jobs = [(n, src_dir, dst_dir, r_prefix) for n in names]
    ta = tc = tk = ta2 = 0
    badcls = 0
    copied = 0
    errs = []
    with Pool(min(8, max(1, len(jobs))), initializer=_pool_init,
              initargs=(mapfile, only_file)) as pool:
        for name, ha, hc, skh, ska, ncls, nbad, err in pool.imap_unordered(_work, jobs):
            if err:
                errs.append(err)
                print('::error::%s' % err, flush=True)
                continue
            if ha < 0:
                copied += 1
                print('%s: 非预置 jar dex，原样复制' % name, flush=True)
                continue
            ta += ha; tc += hc; tk += skh; ta2 += ska; badcls += nbad
            print('%s: arrays %d, code %d, skipped_high16 %d, skipped_ambiguous %d'
                  % (name, ha, hc, skh, ska), flush=True)
    print('TOTAL arrays:', ta, ' code:', tc, ' sum:', ta + tc,
          ' skipped_high16:', tk, ' skipped_ambiguous:', ta2,
          ' skipped_misaligned_classes:', badcls, ' untouched_dex:', copied)
    if errs:
        sys.exit(1)


if __name__ == '__main__':
    sys.exit(main())
