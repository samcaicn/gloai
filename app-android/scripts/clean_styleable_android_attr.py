#!/usr/bin/env python3
"""删除 yichuang attrs*.xml 中 <declare-styleable> 内对 android: 框架属性的引用。

上一步删除顶层 <attr> 后，CI 诊断显示剩余 285 个 attr 重复，全部是
android:alpha / android:background / android:id … 这类框架属性——原因是
多个 <declare-styleable> 都用 <attr name="android:xxx"/> 引用了同一框架属性，
AGP merge 把每条引用都写进 merged values.xml，aapt2 视为重复。

框架属性由系统提供，styleable 内的引用仅用于生成 R.styleable.Xxx_android_yyy
索引；删除后不影响运行时 a.obtainStyledAttributes 的解析（仍可按 attr id 取值）。
反编译代码一般不用这些生成的索引常量，故安全删除。
"""
import os
import sys
import re

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(BASE, "yichuang/src/main/res")
APPLY = "--apply" in sys.argv

total = 0
files = 0
for d in sorted(os.listdir(RES)):
    if not d.startswith("values"):
        continue
    p_dir = os.path.join(RES, d)
    if not os.path.isdir(p_dir):
        continue
    for f in sorted(os.listdir(p_dir)):
        if not f.startswith("attrs") or not f.endswith(".xml"):
            continue
        fp = os.path.join(p_dir, f)
        s = open(fp, encoding="utf-8", errors="ignore").read()
        # 删除 declare-styleable 内 <attr name="android:xxx" .../> 行（含注释行不计）
        new_lines = []
        removed = 0
        for line in s.split("\n"):
            if re.search(r'<attr\s+name="android:', line):
                removed += 1
                continue
            new_lines.append(line)
        if removed:
            new_s = "\n".join(new_lines)
            new_s = re.sub(r'\n{3,}', "\n\n", new_s)
            total += removed
            files += 1
            print(f"{os.path.relpath(fp, BASE)}: removed {removed} android: attr refs")
            if APPLY:
                open(fp, "w", encoding="utf-8").write(new_s)
print(f"total_removed={total} files={files} apply={APPLY}")
