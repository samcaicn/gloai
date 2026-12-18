#!/usr/bin/env python3
"""用 AAR 的 R.txt（权威资源清单）对比 yichuang values 条目，找出同名冲突。

上一步只清了「文件级」资源；CI 仍报 29 个 values 表重复，说明冲突在
style/string/color 等 values 条目上（yichuang styles.xml 3480 行 vs appcompat/material）。
R.txt 每行格式：int <type> <name> 0x...
"""
import os
import re
import zipfile
import collections

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(BASE, "yichuang/src/main/res")
CACHE = os.path.expanduser("~/.gradle/caches/modules-2/files-2.1")

# 1) AAR R.txt -> set of (type,name)
aar = collections.defaultdict(set)
for root, _, files in os.walk(CACHE):
    for f in files:
        if not f.endswith(".aar"):
            continue
        try:
            with zipfile.ZipFile(os.path.join(root, f)) as z:
                try:
                    data = z.read("R.txt").decode("utf-8", "ignore")
                except KeyError:
                    continue
                for line in data.splitlines():
                    parts = line.split()
                    if len(parts) >= 3 and parts[0] == "int":
                        aar[parts[1]].add(parts[2])
        except Exception:
            pass
print(f"aar_types={len(aar)} aar_entries={sum(len(v) for v in aar.values())}")

# 2) yichuang values 条目
yc = collections.defaultdict(set)
for d in sorted(os.listdir(RES)):
    p = os.path.join(RES, d)
    if not os.path.isdir(p) or not d.startswith("values"):
        continue
    q = "" if d == "values" else d[len("values-"):]
    for f in sorted(os.listdir(p)):
        fp = os.path.join(p, f)
        s = open(fp, encoding="utf-8", errors="ignore").read()
        for m in re.finditer(r"<(\w+)[^>]*?name=\"([^\"]+)\"", s):
            tag, name = m.group(1), m.group(2)
            if tag in ("item", "enum", "flag"):
                continue
            yc[tag].add((name, q))

hits = []
for t, entries in yc.items():
    names_aar = aar.get(t, set())
    if not names_aar:
        continue
    for name, q in sorted(entries):
        if name in names_aar:
            hits.append((t, name, q))
print(f"conflicts={len(hits)}")
cnt = collections.Counter(t for t, _, _ in hits)
print("by_type:", dict(cnt))
for t, n, q in sorted(hits)[:80]:
    print(t, n, q)
