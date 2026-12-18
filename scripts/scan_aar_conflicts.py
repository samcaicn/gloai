#!/usr/bin/env python3
"""对比 yichuang 模块资源与 app 全部依赖 AAR 的资源，找出跨来源同名冲突。

CI mergeReleaseResources 报 "Can not add resource to table"：merged values.xml 出现
同 (type,name,config) 的两条。本地静态法：把 ~/.gradle/caches 里所有 AAR 的 res
文件名提取成集合，再看 yichuang/src/main/res 里哪些名字与之重合。
"""
import os
import zipfile
import collections
import subprocess

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(BASE, "yichuang/src/main/res")
CACHE = os.path.expanduser("~/.gradle/caches/modules-2/files-2.1")

FILE_DIRS = {"drawable", "mipmap", "layout", "anim", "animator", "interpolator",
             "xml", "raw", "color", "menu", "font"}

# 1) 收集依赖 AAR 的资源名：type -> set(name)
aar_names = collections.defaultdict(set)
aars = 0
for root, _, files in os.walk(CACHE):
    for f in files:
        if not f.endswith(".aar"):
            continue
        aars += 1
        try:
            with zipfile.ZipFile(os.path.join(root, f)) as z:
                for n in z.namelist():
                    if not n.startswith("res/"):
                        continue
                    parts = n.split("/")[1:]
                    if len(parts) < 2:
                        continue
                    typ = parts[0].split("-")[0]
                    fname = parts[-1]
                    name, dot, ext = fname.rpartition(".")
                    if not dot:
                        continue
                    if typ in FILE_DIRS:
                        aar_names["file:" + typ].add(name)
                    elif typ == "values":
                        # AAR 内 values 已是编译产物 values.xml，只能按二进制跳过；
                        # 用 aapt 不现实，这里仅统计文件名级。
                        pass
        except Exception:
            pass
print(f"scanned_aars={aars} aar_file_keys={sum(len(v) for v in aar_names.values())}")

# 2) yichuang 资源名
yc = collections.defaultdict(set)
for d in sorted(os.listdir(RES)):
    p = os.path.join(RES, d)
    if not os.path.isdir(p):
        continue
    typ = d.split("-")[0]
    for f in sorted(os.listdir(p)):
        name, dot, ext = f.rpartition(".")
        if not dot:
            continue
        if typ in FILE_DIRS:
            yc["file:" + typ].add(name)

# 3) 交集
hits = []
for k, names in yc.items():
    overlap = names & aar_names.get(k, set())
    for n in sorted(overlap):
        hits.append((k, n))
print(f"yichuang_file_keys={sum(len(v) for v in yc.values())} conflicts={len(hits)}")
for k, n in sorted(hits)[:80]:
    print(k, n)
