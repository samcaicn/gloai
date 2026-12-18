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

# 对前 5 个重复 attr，打印其在 values.xml 里的原始行上下文（看是否带 android: 前缀/styleable）
sample_names = [k[1] for k, _ in sorted(dup)[:5] if k[0] == "attr"][:5]
if sample_names:
    print("=== sample attr context ===")
    tree = ET.parse(PATH)
    root = tree.getroot()
    for name in sample_names:
        # 找所有 name= 的 attr 节点（含带命名空间 android: 的）
        found = 0
        for elem in root.iter():
            tag = elem.tag
            if tag == "attr" and elem.get("name") == name:
                print(f"  [attr] name={name} text={(elem.text or '').strip()[:40]}")
                found += 1
        # 也搜带 android: 前缀的
        raw = open(PATH, encoding="utf-8", errors="ignore").read()
        import re as _re
        hits = _re.findall(r'<attr[^>]*name="' + _re.escape(name) + r'"[^>]*/?>', raw)
        print(f"  raw_hits_for_{name}={len(hits)} sample={hits[:3]}")
        # 打印第一个 android:alpha 在文件里的上下文（前后各 3 行），看是否在 declare-styleable 内
        idx = raw.find('name="' + name + '"')
        if idx >= 0:
            start = max(0, raw.rfind("\n", 0, idx - 200))
            end = raw.find("\n", idx + 50)
            ctx = raw[start:end]
            print(f"  --- context for {name} ---")
            print(ctx[:600])

for (t, n, c), v in sorted(dup)[:80]:
    print(f"{v}x {t} {n}")
