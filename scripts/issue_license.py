#!/usr/bin/env python3
"""离线授权卡密签发器（私钥只在签发侧，严禁入库/入包）。

卡密形态：code = payload_b64url + "." + sig_b64url
  payload(JSON, UTF-8): {"v":1,"appId":pkg,"pkg":pkg,"device":<可选>,"iat":..,"exp":..,"features":["core"]}
  sig: ECDSA P-256 / SHA-256（DER）对 payload 原始字节的签名

App 端（LicenseCodec.kt）内置对应公钥做验签，双方以 payload 原始字节为准。
"""
import argparse
import base64
import json
import sys
import time

from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import ec

APP_PKG = "com.lvmuzhibo.app"


def b64u(data: bytes) -> str:
    return base64.urlsafe_b64encode(data).rstrip(b"=").decode("ascii")


def issue(priv_pem: bytes, exp_days: int, device: str = None, pkg: str = APP_PKG):
    pk = serialization.load_pem_private_key(priv_pem, password=None)
    now = int(time.time())
    payload = {"v": 1, "appId": pkg, "pkg": pkg}
    if device:
        payload["device"] = device
    payload["iat"] = now
    payload["exp"] = now + exp_days * 86400
    payload["features"] = ["core"]
    raw = json.dumps(payload, separators=(",", ":"), ensure_ascii=False).encode("utf-8")
    payload_b64 = b64u(raw)
    # 口径必须与 App 端 LicenseCodec.verify 完全一致：对 payload 的 base64url
    # 字符串（ASCII 字节）签名，而不是对 JSON 原始字节签名。
    sig = pk.sign(payload_b64.encode("ascii"), ec.ECDSA(hashes.SHA256()))
    return payload_b64 + "." + b64u(sig), payload


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--priv", required=True, help="PEM 私钥路径（或 - 从 stdin 读）")
    ap.add_argument("--exp-days", type=int, required=True)
    ap.add_argument("--device", default=None, help="设备摘要 sha256hex（绑定用，可空）")
    ap.add_argument("--pkg", default=APP_PKG)
    args = ap.parse_args()

    priv = sys.stdin.buffer.read() if args.priv == "-" else open(args.priv, "rb").read()
    code, payload = issue(priv, args.exp_days, args.device, args.pkg)
    print(code)
    print(json.dumps(payload, ensure_ascii=False), file=sys.stderr)


if __name__ == "__main__":
    main()
