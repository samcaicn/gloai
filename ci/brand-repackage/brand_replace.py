# -*- coding: utf-8 -*-
"""Byte-level brand replace in an apktool-decoded tree.

Usage: python3 brand_replace.py <decoded-dir>
Replaces UTF-8 易创相机 -> 绿幕AI and residual 易创 -> 绿幕AI in:
  - all *.xml (res, AndroidManifest.xml)
  - text files (.html/.htm/.json/.txt/.js/.css) under assets/
"""
import os
import sys

REPL = [
    ("易创相机".encode("utf-8"), "绿幕AI".encode("utf-8")),
    ("易创".encode("utf-8"), "绿幕AI".encode("utf-8")),
]
TEXT_EXT = {".html", ".htm", ".json", ".txt", ".js", ".css"}


def main():
    root = sys.argv[1] if len(sys.argv) > 1 else "."
    files = []
    for base, _, names in os.walk(root):
        for n in names:
            p = os.path.join(base, n)
            if n.endswith(".xml") or n == "AndroidManifest.xml":
                files.append(p)
            elif os.path.splitext(n)[1].lower() in TEXT_EXT and os.sep + "assets" + os.sep in p:
                files.append(p)
    total = 0
    touched = 0
    for p in files:
        with open(p, "rb") as f:
            data = f.read()
        c = 0
        for a, b in REPL:
            cnt = data.count(a)
            if cnt:
                data = data.replace(a, b)
                c += cnt
        if c:
            with open(p, "wb") as f:
                f.write(data)
            total += c
            touched += 1
    print("replacements:", total, "files:", touched)


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    main()
