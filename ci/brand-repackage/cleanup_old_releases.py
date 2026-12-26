# -*- coding: utf-8 -*-
"""Delete every brand-* release and its tag except the current run's.

Runs inside the brand-apk workflow with GITHUB_TOKEN (contents: write).
Env: GITHUB_REPOSITORY, GITHUB_RUN_ID, GH_TOKEN.
Idempotent; never raises (individual failures are logged).
"""
import json
import os
import urllib.parse
import urllib.request

REPO = os.environ["GITHUB_REPOSITORY"]
TOKEN = os.environ["GH_TOKEN"]
# 保留的 release tag：优先 BRAND_KEEP_TAG（稳定名），否则回退到本次 run 的临时 tag
KEEP = os.environ.get("BRAND_KEEP_TAG") or ("brand-" + os.environ.get("GITHUB_RUN_ID", ""))
# BRAND_CLEANUP_ALL=1 时删除仓库内除 KEEP 之外的全部 release（不限 brand- 前缀）
ALL = os.environ.get("BRAND_CLEANUP_ALL") == "1"


def api(path, method="GET"):
    req = urllib.request.Request(
        "https://api.github.com" + path,
        method=method,
        headers={
            "Authorization": "Bearer " + TOKEN,
            "Accept": "application/vnd.github+json",
            "User-Agent": "brand-cleanup",
        },
    )
    return urllib.request.urlopen(req, timeout=60)


def main():
    rels = json.load(api("/repos/%s/releases?per_page=100" % REPO))
    if ALL:
        targets = [r for r in rels if r["tag_name"] != KEEP]
    else:
        targets = [r for r in rels if r["tag_name"].startswith("brand-") and r["tag_name"] != KEEP]
    print("current:", KEEP, "| to delete:", [r["tag_name"] for r in targets])
    for r in targets:
        t = r["tag_name"]
        try:
            api("/repos/%s/releases/%d" % (REPO, r["id"]), "DELETE").read()
            print("deleted release:", t)
        except Exception as e:  # noqa: BLE001
            print("release delete FAILED:", t, e)
        try:
            api("/repos/%s/git/refs/tags/%s" % (REPO, urllib.parse.quote(t)), "DELETE").read()
            print("deleted tag:", t)
        except Exception as e:  # noqa: BLE001
            print("tag delete FAILED:", t, e)
    rels2 = json.load(api("/repos/%s/releases?per_page=100" % REPO))
    rem = [r["tag_name"] for r in rels2 if r["tag_name"].startswith("brand-")]
    print("remaining brand releases:", rem)


if __name__ == "__main__":
    main()
