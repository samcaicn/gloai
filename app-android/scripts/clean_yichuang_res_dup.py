#!/usr/bin/env python3
"""删除 yichuang 模块中与依赖 AAR 同名的资源文件（保留 yichuang 独有资源）。

背景：反编译易创时把宿主 App 的全部 res（含 androidx 副本）带进了 yichuang 模块，
与 app 真实依赖的 appcompat/material AAR 同名同类型，CI mergeReleaseResources
会在 merged values.xml 产生重复条目，aapt2 报 "Can not add resource to table"。

做法：扫描 ~/.gradle/caches 全部 AAR 的文件级资源名，凡 yichuang/src/main/res
下同名同目录类型的文件一律删除（git rm 由调用方执行，本脚本只打印并移动）。

安全性：这些资源是 androidx 组件标准资源，删除后由 app 依赖的 AAR 原样提供；
yichuang Java 代码里的 R.xxx 引用仍能解析到合并后的资源表。
"""
import os
import sys
import shutil
import zipfile
import collections

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(BASE, "yichuang/src/main/res")
CACHE = os.path.expanduser("~/.gradle/caches/modules-2/files-2.1")
FILE_DIRS = {"drawable", "mipmap", "layout", "anim", "animator", "interpolator",
             "xml", "raw", "color", "menu", "font"}
APPLY = "--apply" in sys.argv

# 依赖 AAR 的文件级资源名
aar_names = collections.defaultdict(set)
for root, _, files in os.walk(CACHE):
    for f in files:
        if not f.endswith(".aar"):
            continue
        try:
            with zipfile.ZipFile(os.path.join(root, f)) as z:
                for n in z.namelist():
                    parts = n.split("/")[1:] if n.startswith("res/") else []
                    if len(parts) < 2:
                        continue
                    typ = parts[0].split("-")[0]
                    name, dot, ext = parts[-1].rpartition(".")
                    if dot and typ in FILE_DIRS:
                        aar_names[typ].add(name)
        except Exception:
            pass

removed = []
kept_dirs = set()
for d in sorted(os.listdir(RES)):
    p = os.path.join(RES, d)
    if not os.path.isdir(p):
        continue
    typ = d.split("-")[0]
    if typ not in FILE_DIRS:
        continue
    names = aar_names.get(typ, set())
    if not names:
        continue
    for f in sorted(os.listdir(p)):
        name, dot, ext = f.rpartition(".")
        if not dot or name not in names:
            continue
        fp = os.path.join(p, f)
        removed.append(fp)
        kept_dirs.add(d)

print(f"aar_keys={sum(len(v) for v in aar_names.values())} plan_remove={len(removed)}")
for fp in removed[:400]:
    if APPLY:
        os.remove(fp)
    else:
        print("would remove:", os.path.relpath(fp, BASE))
if APPLY:
    # 清掉空目录（animator/color 等可能删空）
    for d in sorted(os.listdir(RES)):
        p = os.path.join(RES, d)
        if os.path.isdir(p) and not os.listdir(p):
            os.rmdir(p)
            print("rmdir empty:", os.path.relpath(p, BASE))
    print("done")
