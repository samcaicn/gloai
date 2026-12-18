#!/usr/bin/env python3
"""删除 yichuang styles.xml 中与依赖 AAR 同名的 <style> 定义。

根因：yichuang 反编译把宿主 App 的 styles.xml 整包带入，含 231 个
TextAppearance.AppCompat.* / Base.MaterialAlertDialog.* 等与 appcompat、
material AAR 同名的 style。AGP merge 同名 style 时会连带触发 declare-styleable
内 framework attr 引用重复，aapt2 报 "Can not add resource to table"。

AAR R.txt 的 style 名用下划线（TextAppearance_AppCompat_Body1），yichuang
styles.xml 用点号，对比时统一转下划线。删除 yichuang 中与 AAR 同名的 style
块（从 <style name="X"> 到 </style>），保留 yichuang 独有 style。
"""
import os
import sys
import re
import zipfile

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(BASE, "yichuang/src/main/res")
CACHE = os.path.expanduser("~/.gradle/caches/modules-2/files-2.1")
APPLY = "--apply" in sys.argv

# 1) AAR R.txt style 名集合（下划线形式）
aar_style = set()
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
                    if len(parts) >= 3 and parts[0] == "int" and parts[1] == "style":
                        aar_style.add(parts[2])  # TextAppearance_AppCompat_Body1
        except Exception:
            pass
print(f"aar_style={len(aar_style)}")

# 2) 遍历 yichuang values*/styles*.xml，删除与 AAR 同名的 style 块
total = 0
files = 0
for d in sorted(os.listdir(RES)):
    if not d.startswith("values"):
        continue
    p_dir = os.path.join(RES, d)
    if not os.path.isdir(p_dir):
        continue
    for f in sorted(os.listdir(p_dir)):
        if not f.startswith("styles") and f != "themes.xml" and not f.endswith(".xml"):
            continue
        if not f.endswith(".xml"):
            continue
        fp = os.path.join(p_dir, f)
        s = open(fp, encoding="utf-8", errors="ignore").read()
        # 逐行扫描，识别 <style name="X" ...> 到 </style> 的块
        lines = s.split("\n")
        out = []
        i = 0
        removed = 0
        while i < len(lines):
            line = lines[i]
            m = re.match(r'^(\s*)<style\b[^>]*name="([^"]+)"', line)
            if m:
                name_dot = m.group(2)
                name_under = name_dot.replace(".", "_")
                if name_under in aar_style:
                    # 收集整个 style 块
                    block = [line]
                    i += 1
                    if "/>" not in line:
                        while i < len(lines) and "</style>" not in lines[i]:
                            block.append(lines[i])
                            i += 1
                        if i < len(lines):
                            block.append(lines[i])
                            i += 1
                    removed += 1
                    continue
            out.append(line)
            i += 1
        if removed:
            total += removed
            files += 1
            new_s = "\n".join(out)
            new_s = re.sub(r'\n{3,}', "\n\n", new_s)
            print(f"{os.path.relpath(fp, BASE)}: removed {removed} styles")
            if APPLY:
                open(fp, "w", encoding="utf-8").write(new_s)
print(f"total_removed={total} files={files} apply={APPLY}")
