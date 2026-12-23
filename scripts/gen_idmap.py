#!/usr/bin/env python3
"""由两份 aapt2 dump 资源表生成预置 dex 改写所需的映射。

为什么不能只做 old_id -> new_id：
  易创旧包里存在「多个资源名共享同一个旧 ID」的情况（如 attr/actionModeCopyDrawable
  与 attr/actionModePasteDrawable 同为 0x7f040016），而本次构建把它们拆成了不同 ID。
  裸 ID 映射无法区分这种一对多，任取一个都会把另一批字段改错。

输出三个文件（out 为前缀）：
  <out>        每行 "old_hex new_hex"：可安全按数值替换的 ID（该旧 ID 在旧表中只指向
               一个新值）。一对多且新值冲突的旧 ID 不写入。
  <out>.names  每行 "old_hex new_hex type/name"：逐资源名映射，供 R$* 类的 encoded_array
               按【字段名】精确改写——同一旧 ID 在不同字段可以写成不同新值。
  <out>.ambig  每行一个十六进制旧 ID：一对多且新值不一致。dalvik 指令里的内联常量
               不带资源名，无法判断指向哪个资源，改写时跳过并计数。

用法: gen_idmap.py <old_ids.txt> <new_ids.txt> <out_prefix>
"""
import re
import sys


def parse(path, multi=False):
    """multi=True 时返回 name -> [id,...]（保留同 type 重名字段的多条旧 ID）。"""
    m = {}
    for line in open(path, encoding='utf-8', errors='ignore'):
        mm = re.search(r'resource 0x([0-9a-fA-F]+) (\S+)/(\S+)\s*$', line)
        if not mm:
            continue
        k = f'{mm.group(2)}/{mm.group(3)}'
        v = int(mm.group(1), 16)
        if multi:
            m.setdefault(k, []).append(v)
        else:
            m[k] = v
    return m


def main():
    old = parse(sys.argv[1], multi=True)
    new = parse(sys.argv[2])
    out = sys.argv[3]

    rows = []            # (old_id, new_id, type/name)
    by_oid = {}          # old_id -> new_id（出现新值不一致时记入歧义）
    ambiguous = set()
    for name, oids in old.items():
        nid = new.get(name)
        if nid is None:
            continue
        for oid in oids:
            rows.append((oid, nid, name))
            cur = by_oid.get(oid)
            if cur is None:
                by_oid[oid] = nid
            elif cur != nid:
                ambiguous.add(oid)

    with open(out, 'w') as f:
        for k in sorted(by_oid):
            if k not in ambiguous:
                f.write(f'{k:08x} {by_oid[k]:08x}\n')
    with open(out + '.names', 'w') as f:
        for oid, nid, name in sorted(rows):
            f.write(f'{oid:08x} {nid:08x} {name}\n')
    with open(out + '.ambig', 'w') as f:
        for k in sorted(ambiguous):
            f.write(f'{k:08x}\n')

    missing = [k for k in old if k not in new]
    print(f'old={len(old)} new={len(new)} names={len(rows)} '
          f'unique_oid={len(by_oid) - len(ambiguous)} ambiguous={len(ambiguous)} '
          f'missing_in_new={len(missing)}')
    if ambiguous:
        print('ambiguous sample:', [f'{x:08x}' for x in sorted(ambiguous)[:5]])
    if missing:
        print('missing sample:', missing[:5])


if __name__ == '__main__':
    main()
