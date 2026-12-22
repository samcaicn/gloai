#!/usr/bin/env python3
"""生成 dexpatch_id.py 需要的资源 ID 映射表(idmap.txt)。

背景: 注入的 dex 里 R.id/R.layout 等是【原易创 APK】编译期分配的字面整数;
本工程重新编译资源后同名资源的 id 会变化, 直接注入会导致运行时
findViewById/inflate 全部错位。把原 apk 与新工程产物(构建出的 APK)各自的
资源符号表 public.xml 对比, 按 (type, name) 配对输出 old→new 映射,
交给 dexpatch_id.py 按 code_item 精确改写。

用法:
    # Apktool 解包目录(内含 res/values/public.xml)
    python3 scripts/make_idmap.py <原apk解包目录> <新APK解包目录> [out.txt]
    # 或直接给 public.xml 文件
    python3 scripts/make_idmap.py old/public.xml new/public.xml idmap.txt

输出每行: old_hex new_hex   (形如 0x7f0b0012 0x7f0c0033)
只输出【发生变化】的条目; 新旧 id 相同的不写(省体积, 行为等价)。
"""
import os
import re
import sys

PUB = os.path.join("res", "values", "public.xml")
RE = re.compile(r'<public\s+type="([^"]+)"\s+name="([^"]+)"\s+id="([^"]+)"')


def load(path):
    """返回 ({(type,name): id}, 实际读取路径, 重复符号数)。"""
    if os.path.isdir(path):
        path = os.path.join(path, PUB)
    symbols = {}
    dup = 0
    with open(path, encoding="utf-8", errors="ignore") as f:
        for line in f:
            m = RE.search(line)
            if not m:
                continue
            key = (m.group(1), m.group(2))
            val = int(m.group(3), 16)
            if key in symbols and symbols[key] != val:
                dup += 1
            else:
                symbols[key] = val
    return symbols, path, dup


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        sys.exit(1)
    old, old_path, dup_old = load(sys.argv[1])
    new, new_path, dup_new = load(sys.argv[2])
    out = sys.argv[3] if len(sys.argv) > 3 else "idmap.txt"

    changed, missing_in_new = [], 0
    for key, old_id in sorted(old.items()):
        new_id = new.get(key)
        if new_id is None:
            missing_in_new += 1
            continue
        if new_id != old_id:
            changed.append("0x%08x 0x%08x" % (old_id, new_id))

    with open(out, "w", encoding="ascii") as f:
        if changed:
            f.write("\n".join(changed) + "\n")

    matched = len(old) - missing_in_new
    added = len(new) - matched
    print("old: %s (%d 项)" % (old_path, len(old)))
    print("new: %s (%d 项)" % (new_path, len(new)))
    print("映射条目(仅变化的): %d -> %s" % (len(changed), out))
    print("旧有新无(资源已删, 跳过): %d ; 新有旧无(新增资源): %d ; 重复符号: %d/%d"
          % (missing_in_new, added, dup_old, dup_new))


if __name__ == "__main__":
    main()
