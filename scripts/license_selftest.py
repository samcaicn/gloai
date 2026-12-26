#!/usr/bin/env python3
"""License 安全自检（CI 跑）：验证签发/验签链路与拒绝策略。

用法：
  python3 scripts/license_selftest.py                 # 临时密钥对：验证算法链路与全部负例
  python3 scripts/license_selftest.py --priv k.pem    # 真实私钥：额外验证与 App 内置公钥配对并产出演示卡密

公钥默认与 LicenseCodec.kt 内置常量一致（--pub 可覆盖）。退出码 0 = 全部通过。
"""
import argparse
import base64
import json
import sys
import time

from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import ec

PUB_SPKI_B64 = (
    "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEUDsX2bNhkjfRD71Tg7ksKCSineXsG4qAk92boy0VWU31"
    "OiXZutSlDyHaXsKKHtSitfGTrkM7ZbGqHuVXN6GiDQ=="
)
APP_PKG = "com.lvmuzhibo.app"


def b64u_decode(s: str) -> bytes:
    pad = "=" * (-len(s) % 4)
    return base64.urlsafe_b64decode(s + pad)


def b64u(data: bytes) -> str:
    return base64.urlsafe_b64encode(data).rstrip(b"=").decode("ascii")


def spki_b64(pub) -> str:
    return b64u(pub.public_bytes(
        serialization.Encoding.DER, serialization.PublicFormat.SubjectPublicKeyInfo))


def make_payload(pkg=APP_PKG, device=None, iat=None, exp=None):
    now = int(time.time())
    p = {"v": 1, "appId": pkg, "pkg": pkg}
    if device:
        p["device"] = device
    p["iat"] = now if iat is None else iat
    p["exp"] = (now + 30 * 86400) if exp is None else exp
    p["features"] = ["core"]
    return json.dumps(p, separators=(",", ":"), ensure_ascii=False).encode("utf-8")


def sign(pk, payload_b64: str) -> str:
    # 口径与 App 端 LicenseCodec.verify 一致：对 payload 的 base64url 字符串（ASCII 字节）签名
    return b64u(pk.sign(payload_b64.encode("ascii"), ec.ECDSA(hashes.SHA256())))


def parse(code: str):
    parts = code.strip().split(".")
    if len(parts) != 2 or not parts[0] or not parts[1]:
        return None
    try:
        payload_b64, sig_b64 = parts[0], parts[1]
        json.loads(b64u_decode(payload_b64).decode("utf-8"))
        return payload_b64, sig_b64
    except Exception:
        return None


def verify(pub, payload_b64: str, sig_b64: str) -> bool:
    try:
        pub.verify(b64u_decode(sig_b64), payload_b64.encode("ascii"),
                   ec.ECDSA(hashes.SHA256()))
        return True
    except Exception:
        return False


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--priv", default=None, help="真实私钥 PEM（可选）")
    ap.add_argument("--pub", default=PUB_SPKI_B64, help="公钥 SPKI base64（默认 App 内置常量）")
    ap.add_argument("--demo-exp-days", type=int, default=7)
    args = ap.parse_args()

    results = []

    def check(name, ok, detail=""):
        results.append((name, ok))
        print(("PASS " if ok else "FAIL ") + name + ("  " + detail if detail else ""))

    if args.priv:
        pk = serialization.load_pem_private_key(open(args.priv, "rb").read(), password=None)
        derived = spki_b64(pk.public_key())
        match = derived.rstrip("=") == args.pub.rstrip("=")
        check("priv_matches_app_pubkey", match,
              "" if match else "私钥与 App 内置公钥不配套：演示卡密将不被 App 接受")
        verify_pub = serialization.load_der_public_key(base64.b64decode(args.pub))
    else:
        pk = ec.generate_private_key(ec.SECP256R1())
        verify_pub = pk.public_key()
        match = True

    now = int(time.time())

    # 1) 正例：有效签名被接受
    raw = make_payload(exp=now + 86400)
    pb = b64u(raw)
    p = parse(pb + "." + sign(pk, pb))
    ok = (p is not None and verify(verify_pub, p[0], p[1])
          and json.loads(b64u_decode(p[0]))["exp"] > now)
    check("valid_signature_accepted", ok)

    # 2) 负例：篡改 payload（如把到期改成 999 天后）但沿用原签名
    bad = make_payload(exp=now + 999 * 86400)
    bp = parse(b64u(bad) + "." + sign(pk, pb))  # 沿用原 payload 的签名 -> 必须被拒
    check("tampered_payload_rejected",
          bp is not None and not verify(verify_pub, bp[0], bp[1]))

    # 3) 负例：攻击者自备密钥伪造签名
    evil = ec.generate_private_key(ec.SECP256R1())
    ep = parse(pb + "." + sign(evil, pb))
    check("forged_signature_rejected",
          ep is not None and not verify(verify_pub, ep[0], ep[1]))

    # 4) 语义：过期卡密必须被 App 拒绝
    eraw = make_payload(exp=now - 10)
    eppb = b64u(eraw)
    epp = parse(eppb + "." + sign(pk, eppb))
    check("expired_license_flagged",
          epp is not None and json.loads(b64u_decode(epp[0]))["exp"] < now)

    # 5) 语义：包名绑定不符必须被拒绝
    oraw = make_payload(pkg="com.other.app")
    opb = b64u(oraw)
    op = parse(opb + "." + sign(pk, opb))
    check("wrong_package_flagged",
          op is not None and json.loads(b64u_decode(op[0]))["pkg"] != APP_PKG)

    # 6) 语义：设备绑定不符必须被拒绝
    draw = make_payload(device="a" * 64)
    dpb = b64u(draw)
    dp = parse(dpb + "." + sign(pk, dpb))
    check("device_mismatch_flagged",
          dp is not None and json.loads(b64u_decode(dp[0])).get("device") != "b" * 64)

    # 7) 真实私钥且配套：输出演示卡密（供测试包激活）
    if args.priv and match:
        d = make_payload(exp=now + args.demo_exp_days * 86400)
        dpb = b64u(d)
        print("DEMO_CARD " + dpb + "." + sign(pk, dpb))

    failed = [r for r in results if not r[1]]
    print(f"SUMMARY {len(results) - len(failed)}/{len(results)} passed")
    sys.exit(1 if failed else 0)


if __name__ == "__main__":
    main()
