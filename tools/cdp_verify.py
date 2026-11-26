"""用 CDP 在真实浏览器里验证纯端侧 mobile 前端（手机视口）+ JS 报错。

依赖：本机 9222 CDP + E:/pylibs 的 websocket-client + 一个静态服务器托管 web/。
默认访问 http://127.0.0.1:8020 （任何静态服务器均可，前端不需要后端）。
"""
import base64
import json
import os
import sys
import time
import urllib.parse
import urllib.request

sys.path.insert(0, "E:/pylibs")
import websocket  # noqa: E402

PORT = 9222
TARGET = os.environ.get("MOBILE_URL", "http://127.0.0.1:8020/")
OUT = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),
                   "data", "mobile_preview.png")


def http_json(path, method="GET"):
    req = urllib.request.Request(f"http://127.0.0.1:{PORT}{path}", method=method)
    with urllib.request.urlopen(req, timeout=5) as r:
        return json.loads(r.read().decode("utf-8"))


class CDP:
    def __init__(self, ws_url):
        self.ws = websocket.create_connection(ws_url, timeout=20)
        self.i = 0
        self.errors = []

    def call(self, method, params=None):
        self.i += 1
        mid = self.i
        self.ws.send(json.dumps({"id": mid, "method": method, "params": params or {}}))
        while True:
            msg = json.loads(self.ws.recv())
            if msg.get("method") == "Runtime.exceptionThrown":
                self.errors.append(msg["params"]["exceptionDetails"].get("text", ""))
            if msg.get("id") == mid:
                return msg.get("result", {})

    def eval(self, expr):
        r = self.call("Runtime.evaluate", {
            "expression": expr, "returnByValue": True, "awaitPromise": True})
        return r.get("result", {}).get("value")


def main():
    new = http_json("/json/new?" + urllib.parse.quote(TARGET, safe=":/"), method="PUT")
    ws_url, tab_id = new["webSocketDebuggerUrl"], new["id"]
    c = CDP(ws_url)
    try:
        c.call("Page.enable")
        c.call("Runtime.enable")
        c.call("Emulation.setDeviceMetricsOverride", {
            "width": 390, "height": 844, "deviceScaleFactor": 2, "mobile": True})
        c.call("Emulation.setTouchEmulationEnabled", {"enabled": True})
        c.call("Page.navigate", {"url": TARGET})
        time.sleep(1.5)
        # 清掉旧版 Service Worker 缓存，确保加载最新端侧前端
        c.eval("(async()=>{if(navigator.serviceWorker){var rs=await navigator.serviceWorker.getRegistrations();rs.forEach(r=>r.unregister());}if(window.caches){var ks=await caches.keys();ks.forEach(k=>caches.delete(k));}})()")
        c.call("Network.setCacheDisabled", {"cacheDisabled": True})
        c.call("Page.reload", {"ignoreCache": True})
        time.sleep(3.5)

        title = c.eval("document.title")
        tabs = c.eval("document.querySelectorAll('.tab').length")
        cards = c.eval("document.querySelectorAll('.card').length")
        status = c.eval("document.getElementById('statusText').textContent")
        prod_count = c.eval("document.getElementById('prodCount').textContent")
        voices = c.eval("document.querySelectorAll('.voice').length")
        engine_info = c.eval("document.getElementById('engineInfo').textContent")

        # 点生成（本地模板模式，零下载），轮询等结果
        c.eval("document.getElementById('btnGen').click()")
        line_count = 0
        for _ in range(15):
            time.sleep(1.0)
            line_count = c.eval("document.querySelectorAll('.line').length")
            if line_count >= 2:
                break

        shot = c.call("Page.captureScreenshot", {"format": "png", "captureBeyondViewport": False})
        with open(OUT, "wb") as f:
            f.write(base64.b64decode(shot["data"]))

        print("title:", title)
        print("tabs:", tabs, "cards:", cards, "voices:", voices)
        print("products:", prod_count)
        print("status:", status)
        print("engine:", engine_info)
        print("生成话术行数:", line_count)
        print("JS errors:", c.errors if c.errors else "无")
        print("screenshot:", OUT)
        ok = (tabs == 5 and cards >= 4 and line_count >= 2
              and "2 个" in str(prod_count) and not c.errors)
        print("VERIFY:", "PASS" if ok else "FAIL")
        return 0 if ok else 1
    finally:
        c.ws.close()
        try:
            http_json("/json/close/" + tab_id)
        except Exception:
            pass


if __name__ == "__main__":
    sys.exit(main())
