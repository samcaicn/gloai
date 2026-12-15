#!/usr/bin/env python3
"""
大文件下载铁律 —— CI/服务端参考实现（客户端对应 ModelDownloader.kt）。

用法:
  python3 scripts/fetch_model.py --out model.int8.onnx \
      --size-min 200000000 --sha256 <hex|auto> \
      --url <源1> --url <源2> --url <源3>

行为:
  1. 按传入顺序逐个源尝试（CI 境外优先 huggingface.co 直链）；
  2. 每源下载到 .part，校验 size 下限 + sha256（--sha256 auto 表示首源成功后回写期望值）；
  3. 任一源校验通过即 atomic rename 到目标并打印 JSON 元信息；
  4. 全部失败 exit 1（不让坏包进入 Release）。

源顺序由调用方按铁律给出：AZURE/HF/MODELSCOPE/R2/GITHUB。
本脚本与客户端共用同一套“size+sha256 双校验、.part 原子落盘、失败切源”铁律。
"""
import argparse
import hashlib
import json
import os
import sys
import urllib.request

CHUNK = 1 << 20


def sha256_of(path: str) -> str:
    h = hashlib.sha256()
    with open(path, "rb") as f:
        while True:
            b = f.read(CHUNK)
            if not b:
                break
            h.update(b)
    return h.hexdigest()


def download(url: str, part: str, size_min: int) -> int:
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0 (compatible; ModelFetch/1.0)"})
    with urllib.request.urlopen(req, timeout=120) as resp, open(part, "wb") as out:
        total = 0
        while True:
            b = resp.read(CHUNK)
            if not b:
                break
            out.write(b)
            total += len(b)
    if total < size_min:
        raise RuntimeError(f"too small: {total} < {size_min}")
    return total


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--out", required=True)
    ap.add_argument("--size-min", type=int, default=1000)
    ap.add_argument("--sha256", default="", help="期望 sha256 hex；'auto'=未知，首源成功后回写")
    ap.add_argument("--url", action="append", required=True, help="候选源，可多次，按优先级")
    args = ap.parse_args()

    part = args.out + ".part"
    expect = "" if args.sha256 == "auto" else args.sha256.lower()
    last = "no source"
    for url in args.url:
        try:
            print(f"try {url}", file=sys.stderr)
            if os.path.exists(part):
                os.remove(part)
            download(url, part, args.size_min)
            got = sha256_of(part)
            if expect and got != expect:
                raise RuntimeError(f"sha256 mismatch: {got} != {expect}")
            os.replace(part, args.out)
            result = {"ok": True, "file": args.out, "size": os.path.getsize(args.out), "sha256": got, "via": url}
            print(json.dumps(result))
            return 0
        except Exception as e:  # noqa: BLE001 - 任一源失败切下一个
            last = f"{url}: {e}"
            print(f"source failed: {last}", file=sys.stderr)
    print(json.dumps({"ok": False, "error": last}))
    return 1


if __name__ == "__main__":
    sys.exit(main())
