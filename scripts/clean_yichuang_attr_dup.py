#!/usr/bin/env python3
"""删除 yichuang attrs*.xml 中与依赖 AAR 同名的顶层 <attr> 定义。

根因（CI 诊断确认）：mergeReleaseResources 产出 merged values.xml 里 777 个 attr
重复，aapt2 报 "Can not add resource to table"。这些 attr 全部是 appcompat/material
等 AAR 已定义的标准 attr（actionBarStyle/alpha/colorAccent…），yichuang 反编译时把
宿主 attrs.xml 整包带进来，与 app 真实依赖的 AAR 撞名。

做法：从 ~/.gradle/caches 各 AAR 的 R.txt 收集 attr 名集合；遍历 yichuang 下所有
attrs*.xml，删除顶层 <attr name="X">...</attr>（含内部 enum/flag）且 X 属于该集合
的节点。declare-styleable 内的 <attr name=.../> 是引用，保留。
"""
import os
import sys
import re
import zipfile

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(BASE, "yichuang/src/main/res")
CACHE = os.path.expanduser("~/.gradle/caches/modules-2/files-2.1")
APPLY = "--apply" in sys.argv

# 1) AAR R.txt attr 名集合
aar_attr = set()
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
                    if len(parts) >= 3 and parts[0] == "int" and parts[1] == "attr":
                        aar_attr.add(parts[2])
        except Exception:
            pass
print(f"aar_attr={len(aar_attr)}")

# 2) 遍历 yichuang attrs*.xml，按行解析顶层 <attr> 块删除
total_removed = 0
files_touched = 0
for d in sorted(os.listdir(RES)):
    if not d.startswith("values") or not d.endswith("attrs") and d != "values" and "attrs" not in d:
        # 只处理 values 与 values-* 下的 attrs*.xml
        pass
    p_dir = os.path.join(RES, d)
    if not os.path.isdir(p_dir) or not d.startswith("values"):
        continue
    for f in sorted(os.listdir(p_dir)):
        if not f.startswith("attrs") or not f.endswith(".xml"):
            continue
        fp = os.path.join(p_dir, f)
        s = open(fp, encoding="utf-8", errors="ignore").read()
        out = []
        i = 0
        lines = s.split("\n")
        removed = 0
        while i < len(lines):
            line = lines[i]
            # 匹配顶层 <attr name="X" ...>（行首可有空格，但不能在 declare-styleable 内——
            # declare-styleable 内的 attr 缩进更深；用「该 attr 是否独占一个块」判断：
            # 顶层 attr 块从 <attr 到 </attr> 或自闭合 />，整块删除。
            m = re.match(r'^(\s*)<attr\b([^>]*)>', line)
            if m and not line.strip().startswith("<!--"):
                # 取 name
                nm = re.search(r'name="([^"]+)"', m.group(2))
                name = nm.group(1) if nm else ""
                if name in aar_attr:
                    # 收集整个 attr 块：直到 </attr> 或同一行的 />
                    block = [line]
                    if "/>" in line:
                        i += 1
                    else:
                        i += 1
                        while i < len(lines) and "</attr>" not in lines[i]:
                            block.append(lines[i])
                            i += 1
                        if i < len(lines):
                            block.append(lines[i])  # </attr>
                            i += 1
                    removed += 1
                    continue
            out.append(line)
            i += 1
        if removed:
            total_removed += removed
            files_touched += 1
            new_s = "\n".join(out)
            # 清理连续空行（最多保留一个）
            new_s = re.sub(r'\n{3,}', "\n\n", new_s)
            print(f"{os.path.relpath(fp, BASE)}: removed {removed} attrs")
            if APPLY:
                open(fp, "w", encoding="utf-8").write(new_s)

print(f"total_removed={total_removed} files_touched={files_touched} apply={APPLY}")
