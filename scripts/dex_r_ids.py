#!/usr/bin/env python3
"""从预置 dex(yichuang-dex.jar) 自身的 R 类中提取「资源名 -> 原易创包 ID」表。

为什么需要它：
  预置 dex 由易创原包编译产物直接注入，代码里的 R.id/R.layout 等已被 javac 内联成
  字面量；重新打包后 aapt2 会重新编号，必须把 dex 里的旧 ID 改写为本次构建的新 ID。
  旧 ID 无法从 dex 指令流反推名字，但 dex 里保留了完整的 `L<pkg>/R$<type>;` 类
  （字段名 = 资源名，static_values = 原包 ID），因此可以直接重建 old 侧资源表。

  相比提交一份静态资源表：不会随构建漂移、无需手工同步、换易创版本时自动适配。

用法: dex_r_ids.py <jar|dir> <out_ids.txt>
  输出格式与 `aapt2 dump resources` 一致(resource 0x........ type/name)，
  可直接喂给 gen_idmap.py。
"""
import os
import struct
import sys
import zipfile
from multiprocessing import Pool

PKG_PREFIX = 'Lcom/luxin/yichuang/R'
MIN_ENTRIES = 1000


def u32(b, o):
    return struct.unpack_from('<I', b, o)[0]


def uleb(b, o):
    r = 0
    s = 0
    for _ in range(5):
        x = b[o]
        o += 1
        r |= (x & 0x7f) << s
        if not (x & 0x80):
            return r, o
        s += 7
    raise ValueError('uleb')


def mutf8(b, o):
    end = b.index(b'\x00', o)
    return b[o:end].decode('utf-8', 'replace'), end + 1


class Dex:
    def __init__(self, data):
        self.b = data
        b = data
        self.string_ids_off = u32(b, 0x3c)
        self.type_ids_off = u32(b, 0x44)
        self.field_ids_off = u32(b, 0x54)
        self.class_defs_off = u32(b, 0x64)
        self.class_defs_size = u32(b, 0x60)

    def string(self, idx):
        off = u32(self.b, self.string_ids_off + idx * 4)
        _, p = uleb(self.b, off)
        s, _ = mutf8(self.b, p)
        return s

    def type_name(self, idx):
        return self.string(u32(self.b, self.type_ids_off + idx * 4))

    def field_name(self, idx):
        base = self.field_ids_off + idx * 8
        return self.string(struct.unpack_from('<I', self.b, base + 4)[0])

    def r_classes(self):
        """返回 [(res_type, [field_idx...])]"""
        out = []
        for ci in range(self.class_defs_size):
            base = self.class_defs_off + ci * 32
            desc = self.type_name(u32(self.b, base))
            if desc == PKG_PREFIX + ';':
                continue
            if not desc.startswith(PKG_PREFIX + '$'):
                continue
            typ = desc[len(PKG_PREFIX) + 1:-1]
            fids = self._static_fields(base)
            if fids:
                out.append((typ, fids, base))
        return out

    def _static_fields(self, class_base):
        off = u32(self.b, class_base + 24)
        if off == 0:
            return []
        p = off
        static_n, p = uleb(self.b, p)
        inst_n, p = uleb(self.b, p)
        dir_n, p = uleb(self.b, p)
        virt_n, p = uleb(self.b, p)
        out = []
        last = 0
        for _ in range(static_n):
            d, p = uleb(self.b, p)
            last += d
            _, p = uleb(self.b, p)
            out.append(last)
        return out

    def static_values(self, class_base):
        off = u32(self.b, class_base + 28)
        if off == 0:
            return []
        n, p = uleb(self.b, off)
        vals = []
        for _ in range(n):
            arg_type = self.b[p]
            p += 1
            arg = arg_type >> 5
            typ = arg_type & 0x1f
            if typ == 0x04:  # int
                v = 0
                for i in range(arg + 1):
                    v |= self.b[p + i] << (8 * i)
                p += arg + 1
                if v & (1 << (8 * (arg + 1) - 1)):
                    v -= 1 << (8 * (arg + 1))
                vals.append(v)
            elif typ == 0x1f:  # boolean
                vals.append(1 if arg else 0)
            elif typ == 0x1e:  # null
                vals.append(None)
            elif typ == 0x1c:  # array
                cnt, p = uleb(self.b, p)
                vals.append([None] * cnt)
            else:
                raise ValueError('encoded_value type %#x unsupported' % typ)
        return vals


def _scan(item):
    path, name = item
    try:
        data = open(os.path.join(path, name), 'rb').read()
        d = Dex(data)
        rows = []
        for typ, fids, base in d.r_classes():
            vals = d.static_values(base)
            for i, fid in enumerate(fids):
                nm = d.field_name(fid)
                v = vals[i] if i < len(vals) else None
                if isinstance(v, int):
                    rows.append((v, typ, nm))
        return name, rows, None
    except Exception as e:
        return name, [], '%s: %s' % (name, e)


def _unzip(jar, work):
    os.makedirs(work, exist_ok=True)
    with zipfile.ZipFile(jar) as zf:
        for n in zf.namelist():
            if n.endswith('.dex'):
                zf.extract(n, work)


def collect(src):
    if os.path.isdir(src):
        names = sorted(n for n in os.listdir(src) if n.endswith('.dex'))
        path = src
    else:
        import tempfile
        tmp = tempfile.mkdtemp(prefix='dexrids_')
        _unzip(src, tmp)
        path = tmp
        names = sorted((n for n in os.listdir(tmp) if n.endswith('.dex')),
                       key=lambda n: int(''.join(c for c in n if c.isdigit()) or 0))
    jobs = [(path, n) for n in names]
    rows = []
    errs = []
    with Pool(min(8, max(1, len(jobs)))) as pool:
        for name, rs, err in pool.imap_unordered(_scan, jobs):
            if err:
                errs.append(err)
            rows.extend(rs)
            print('  %-22s %6d 条' % (name, len(rs)), flush=True)
    return rows, errs


def main():
    src, dst = sys.argv[1], sys.argv[2]
    keep_dup = '--keep-dup' in sys.argv[3:]
    rows, errs = collect(src)
    rows.sort()
    uniq = rows
    if not keep_dup:
        seen = set()
        uniq = []
        for rid, typ, nm in rows:
            k = (typ, nm)
            if k in seen:
                continue
            seen.add(k)
            uniq.append((rid, typ, nm))
    with open(dst, 'w', encoding='utf-8') as f:
        for rid, typ, nm in uniq:
            f.write('resource 0x%08x %s/%s\n' % (rid, typ, nm))
    # 同名多条目必须保留：同 type 下重名字段对应不同旧 ID，去掉任何一条都会让那条旧 ID 失去映射
    print('dex=%s -> %d 条(输出 %d, 丢弃重复 %d, keep_dup=%s) -> %s'
          % (src, len(rows), len(uniq), len(rows) - len(uniq), keep_dup, dst))
    if len(uniq) < MIN_ENTRIES:
        print('::error::只提取到 %d 条资源(<%d)：R 类缺失或被 R8 混淆，无法生成可靠 idmap'
              % (len(uniq), MIN_ENTRIES))
        sys.exit(1)
    for e in errs[:5]:
        print('warn:', e, file=sys.stderr)


if __name__ == '__main__':
    main()
