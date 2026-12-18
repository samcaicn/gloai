#!/usr/bin/env python3
"""CI 资源合并失败诊断：解析 mergeReleaseResources 产出的 merged.dir/values/values.xml，
列出重复的 (type, name, config) 条目——直接定位 aapt2 "Can not add resource to table"。

用法：python3 scripts/diag_res_dup.py [path/to/values.xml]
"""
import sys
import collections
import xml.etree.ElementTree as ET

PATH = sys.argv[1] if len(sys.argv) > 1 else \
    "app/build/intermediates/incremental/release/mergeReleaseResources/merged.dir/values/values.xml"

entries = []
for _, elem in ET.iterparse(PATH, events=("end",)):
    tag = elem.tag
    if tag in ("resources",):
        continue
    name = elem.get("name")
    if not name:
        continue
    # enum/flag 属于 attr 内部取值，item type=... 才是独立资源
    if tag == "item":
        t = elem.get("type")
        if not t:
            elem.clear()
            continue
        key = (t, name, "")
    elif tag in ("enum", "flag"):
        elem.clear()
        continue
    else:
        key = (tag, name, "")
    entries.append(key)
    elem.clear()

cnt = collections.Counter(entries)
dup = [(k, v) for k, v in cnt.items() if v > 1]
print(f"total_entries={len(entries)} unique={len(cnt)} dup_keys={len(dup)}")
by_type = collections.Counter(k[0] for k, _ in dup)
print("dup_by_type:", dict(by_type))
for (t, n, c), v in sorted(dup)[:80]:
    print(f"{v}x {t} {n}")
