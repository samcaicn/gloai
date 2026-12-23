#!/usr/bin/env python3
"""由两份 aapt2 dump 资源表生成 old_id -> new_id 映射。

用法: gen_idmap.py <old_ids.txt> <new_ids.txt> <out_idmap.txt>
"""
import re
import sys


def parse(path, multi=False):
    m = {}
    for line in open(path, encoding='utf-8', errors='ignore'):
        mm = re.search(r'resource 0x([0-9a-fA-F]+) (\S+)/(\S+)\s*$', line)
        if mm:
            k = f'{mm.group(2)}/{mm.group(3)}'
            v = int(mm.group(1), 16)
            if multi:
                # 同名多条目（同 type 重名字段）各有独立旧 ID，必须全部保留，否则丢的那条无法映射
                m.setdefault(k, []).append(v)
            else:
                m[k] = v
    return m


def main():
    old = parse(sys.argv[1], multi=True)
    new = parse(sys.argv[2])
    out = sys.argv[3]
    mapping = {}
    for name, oids in old.items():
        nid = new.get(name)
        if nid is None:
            continue
        for oid in oids:
            if nid != oid:
                mapping[oid] = nid
    with open(out, 'w') as f:
        for k in sorted(mapping):
            f.write(f'{k:08x} {mapping[k]:08x}\n')
    missing = [k for k in old if k not in new]
    dup_old = sum(1 for v in old.values() if len(v) > 1)
    print(f'old={len(old)}(dup名 {dup_old}) new={len(new)} changed={len(mapping)} missing_in_new={len(missing)}')
    if missing:
        print('missing sample:', missing[:5])


if __name__ == '__main__':
    main()
