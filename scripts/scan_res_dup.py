#!/usr/bin/env python3
"""扫描 app/yichuang 资源冲突（CI "Can not add resource to table" 根因定位）。

两类冲突都统计：
  A. 文件级资源（drawable/anim/layout/xml/mipmap/raw…）：文件名（去扩展名）即资源名，
     同 type+name 出现在两个模块 → merge 后 aapt2 表内重复。
  B. values 条目（string/color/style/dimen…）：同 type+name+qualifier 多来源。
排除 enum/flag/item。
"""
import os
import re
import collections

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ROOTS = ["app/src/main/res", "yichuang/src/main/res"]
# 文件级资源的目录前缀（小写类型名）
FILE_DIRS = {"drawable", "mipmap", "layout", "anim", "animator", "interpolator",
             "xml", "raw", "color", "menu", "font"}

where = collections.defaultdict(list)

def scan(root):
    p_root = os.path.join(BASE, root)
    if not os.path.isdir(p_root):
        return
    for d in sorted(os.listdir(p_root)):
        if "-" in d:
            typ, _, q = d.partition("-")
        else:
            typ, q = d, ""
        p_dir = os.path.join(p_root, d)
        if not os.path.isdir(p_dir):
            continue
        if typ in FILE_DIRS:
            for f in sorted(os.listdir(p_dir)):
                name, dot, ext = f.rpartition(".")
                if not dot:
                    continue
                where[("file:" + typ, name, q)].append(f"{root}/{d}/{f}")
        elif typ == "values":
            for f in sorted(os.listdir(p_dir)):
                fp = os.path.join(p_dir, f)
                if not os.path.isfile(fp):
                    continue
                s = open(fp, encoding="utf-8", errors="ignore").read()
                for m in re.finditer(r"<(\w+)[^>]*?name=\"([^\"]+)\"", s):
                    tag, name = m.group(1), m.group(2)
                    if tag in ("item", "enum", "flag") or tag.startswith("!--"):
                        continue
                    where[("val:" + tag, name, q)].append(f"{root}/{d}/{f}")

for r in ROOTS:
    scan(r)

dup = [(k, v) for k, v in where.items() if len(v) > 1]
print(f"total_keys={len(where)} dup_keys={len(dup)}")
by_type = collections.Counter(k[0] for k, _ in dup)
print("dup_by_type:", dict(by_type))
for k, v in sorted(dup)[:60]:
    print(len(v), k, v[:4])
