package com.yunke.yunxiaozhi.bridge;
public class NativeWebSocketBridge {
    public static final String BRIDGE_NAME = "nativeWebSocketBridge";
    private static final int CLOSE_CODE_CONNECT_FAILED = 4401;
    private static final int CLOSE_CODE_NORMAL = 1000;
    private static final long PCM_BATCH_MS = 100;
    public static final String SHIM_JS = "(function(){ if(window.NativeWebSocket) return; var seq=0, map={}; window.__xzAudioContexts = window.__xzAudioContexts || []; try {  var OrigAudioCtx = window.AudioContext || window.webkitAudioContext;  if (OrigAudioCtx) {   var HookedAudioCtx = function() {    var inst = Reflect.construct(OrigAudioCtx, arguments);    window.__xzAudioContexts.push(inst);    return inst;   };   HookedAudioCtx.prototype = OrigAudioCtx.prototype;   try { Object.setPrototypeOf(HookedAudioCtx, OrigAudioCtx); } catch(e2) {}   window.AudioContext = HookedAudioCtx;   if (window.webkitAudioContext) window.webkitAudioContext = HookedAudioCtx;  } } catch(e) {} function call(j){ try{ window.nativeWebSocketBridge.post(j); }catch(e){} } function WS(url,opt){ opt=opt||{}; this.readyState=0; this.onopen=null; this.onmessage=null;  this.onclose=null; this.onerror=null; this._id=++seq; map[this._id]=this;  call(JSON.stringify({op:'open',id:this._id,url:url,headers:opt.headers||{}})); } WS.prototype.send=function(d){ call(JSON.stringify({op:'send',id:this._id,data:d})); }; WS.prototype.close=function(){ call(JSON.stringify({op:'close',id:this._id})); }; WS._dispatch=function(j){ var m; try{ m=(typeof j==='string')?JSON.parse(j):j; }catch(e){ return; }  var ws=map[m.id]; if(!ws) return; try{   if(m.event==='open'){ ws.readyState=1; if(ws.onopen) ws.onopen({}); }   else if(m.event==='message'){ ws.readyState=1; var ev={data:m.data}; if(m.binary) ev.binary=true; if(ws.onmessage) ws.onmessage(ev); }   else if(m.event==='close'){ ws.readyState=3; delete map[m.id]; if(ws.onclose) ws.onclose({code:m.code,reason:m.reason}); }  }catch(e){} }; window.NativeWebSocket=WS; })();";
    private static final String TAG = "TTS桥";
    private static volatile okhttp3.OkHttpClient defaultClient;
    private final java.util.Map buf;
    private final Object bufLock;
    private final java.util.Set closeDispatchedIds;
    private final java.util.Set closedIds;
    private final String configuredTtsWssUrl;
    private final java.util.Map connecting;
    private volatile boolean destroyed;
    private final android.os.Handler handler;
    private final java.util.Map pending;
    private final java.util.Set scheduledFlushIds;
    private final java.util.Map sockets;
    private final Object stateLock;
    private final okhttp3.WebSocket$Factory webSocketFactory;
    private final ref.WeakReference webViewRef;

    public NativeWebSocketBridge(android.webkit.WebView p3)
    {
        this(p3, com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.getDefaultClient(), "wss://middleware.yunke.ai/api/v1/audio/streaming-tts");
        return;
    }

    public NativeWebSocketBridge(android.webkit.WebView p2, okhttp3.WebSocket$Factory p3)
    {
        this(p2, p3, "wss://middleware.yunke.ai/api/v1/audio/streaming-tts");
        return;
    }

    public NativeWebSocketBridge(android.webkit.WebView p3, okhttp3.WebSocket$Factory p4, String p5)
    {
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.stateLock = new Object();
        this.sockets = new java.util.concurrent.ConcurrentHashMap();
        this.connecting = new java.util.concurrent.ConcurrentHashMap();
        this.pending = new java.util.concurrent.ConcurrentHashMap();
        this.closedIds = new java.util.HashSet();
        this.closeDispatchedIds = new java.util.HashSet();
        this.bufLock = new Object();
        this.buf = new java.util.concurrent.ConcurrentHashMap();
        this.scheduledFlushIds = new java.util.HashSet();
        this.destroyed = 0;
        this.webViewRef = new ref.WeakReference(p3);
        if (p4 == null) {
            p4 = com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.getDefaultClient();
        }
        this.webSocketFactory = p4;
        this.configuredTtsWssUrl = p5;
        return;
    }

    static synthetic Object access$000(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.stateLock;
    }

    static synthetic java.util.Map access$100(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.connecting;
    }

    static synthetic java.util.Set access$1000(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.scheduledFlushIds;
    }

    static synthetic android.os.Handler access$1100(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.handler;
    }

    static synthetic boolean access$1200(int p0)
    {
        return com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.isValidCloseCode(p0);
    }

    static synthetic void access$1300(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0, int p1)
    {
        p0.flush(p1);
        return;
    }

    static synthetic void access$1400(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0, int p1, int p2, String p3)
    {
        p0.dispatchCloseOnce(p1, p2, p3);
        return;
    }

    static synthetic void access$1500(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0, int p1)
    {
        p0.clearBuffer(p1);
        return;
    }

    static synthetic boolean access$200(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.destroyed;
    }

    static synthetic java.util.Set access$300(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.closedIds;
    }

    static synthetic java.util.Map access$400(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.sockets;
    }

    static synthetic java.util.Map access$500(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.pending;
    }

    static synthetic void access$600(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0, int p1, String p2, String p3, boolean p4, int p5, String p6)
    {
        p0.dispatch(p1, p2, p3, p4, p5, p6);
        return;
    }

    static synthetic String access$700(String p0)
    {
        return com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.summarizeTextFrame(p0);
    }

    static synthetic Object access$800(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.bufLock;
    }

    static synthetic java.util.Map access$900(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p0)
    {
        return p0.buf;
    }

    private void clearBuffer(int p4)
    {
        try {
            this.scheduledFlushIds.remove(Integer.valueOf(p4));
            this.buf.remove(Integer.valueOf(p4));
            return;
        } catch (Throwable v4_1) {
            throw v4_1;
        }
    }

    private void close(int p5)
    {
        this.closedIds.add(Integer.valueOf(p5));
        this.pending.remove(Integer.valueOf(p5));
        String v1_2 = ((okhttp3.WebSocket) this.sockets.remove(Integer.valueOf(p5)));
        okhttp3.WebSocket v2_3 = ((okhttp3.WebSocket) this.connecting.remove(Integer.valueOf(p5)));
        this.clearBuffer(p5);
        if (v1_2 != null) {
            v1_2.close(1000, "client closed");
        }
        if (v2_3 != null) {
            v2_3.cancel();
        }
        if (!this.destroyed) {
            this.dispatchCloseOnce(p5, 1000, "client closed");
        }
        return;
    }

    private void dispatch(int p4, String p5, String p6, boolean p7, int p8, String p9)
    {
        if (!this.destroyed) {
            if (this.webViewRef.get() != null) {
                try {
                    org.json.JSONObject v1_4 = new org.json.JSONObject();
                    v1_4.put("id", p4);
                    v1_4.put("event", p5);
                } catch (String v4_6) {
                    com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", "序列化 WebSocket 回调事件失败", v4_6);
                    return;
                }
                if (p6 != null) {
                    v1_4.put("data", p6);
                }
                if (p7) {
                    v1_4.put("binary", 1);
                }
                if (p8 != 0) {
                    v1_4.put("code", p8);
                }
                if (p9 != null) {
                    v1_4.put("reason", p9);
                }
                this.handler.post(new com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge$$ExternalSyntheticLambda0(this, new StringBuilder("window.NativeWebSocket&&window.NativeWebSocket._dispatch(").append(v1_4.toString().replace(" ", "\ ").replace(" ", "\ ")).append(");").toString()));
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private void dispatchCloseOnce(int p9, int p10, String p11)
    {
        if (this.closeDispatchedIds.add(Integer.valueOf(p9))) {
            this.dispatch(p9, "close", 0, 0, p10, p11);
            return;
        } else {
            return;
        }
    }

    private void flush(int p10)
    {
        byte[] v1_2;
        this.scheduledFlushIds.remove(Integer.valueOf(p10));
        byte[] v1_1 = ((java.io.ByteArrayOutputStream) this.buf.remove(Integer.valueOf(p10)));
        if ((v1_1 == null) || (v1_1.size() <= 0)) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.toByteArray();
        }
        if ((v1_2 != null) && (!this.destroyed)) {
            this.dispatch(p10, "message", android.util.Base64.encodeToString(v1_2, 2), 1, 0, 0);
        }
        return;
    }

    private static okhttp3.OkHttpClient getDefaultClient()
    {
        if (com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.defaultClient == null) {
            try {
                if (com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.defaultClient == null) {
                    com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.defaultClient = new okhttp3.OkHttpClient$Builder().connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS).readTimeout(30, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(15, java.util.concurrent.TimeUnit.SECONDS).build();
                }
            } catch (okhttp3.OkHttpClient v1_4) {
                throw v1_4;
            }
        }
        return com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.defaultClient;
    }

    private static boolean isValidCloseCode(int p1)
    {
        if ((p1 < 1000) || ((p1 > 4999) || ((p1 == 1004) || ((p1 == 1005) || (p1 == 1006))))) {
            int v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        return v1_1;
    }

    static synthetic java.util.List lambda$send$1(Integer p0)
    {
        return new java.util.ArrayList();
    }

    private void open(int p7, org.json.JSONObject p8)
    {
        if (!this.destroyed) {
            this.resumeAudioContexts();
            StringBuilder v0_7 = p8.optString("url");
            if (!android.text.TextUtils.isEmpty(v0_7)) {
                StringBuilder v0_3 = com.yunke.yunxiaozhi.data.AppEnvironment.resolveTtsWssUrl(v0_7, this.configuredTtsWssUrl);
                try {
                    Throwable v8_4 = p8.optJSONObject("headers");
                    java.util.Map v1_8 = new okhttp3.Request$Builder().url(v0_3);
                } catch (Throwable v8_8) {
                    com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", new StringBuilder("创建 WebSocket 失败 id=").append(p7).toString(), v8_8);
                    this.closedIds.add(Integer.valueOf(p7));
                    this.pending.remove(Integer.valueOf(p7));
                    this.connecting.remove(Integer.valueOf(p7));
                    this.sockets.remove(Integer.valueOf(p7));
                    this.dispatchCloseOnce(p7, 4401, new StringBuilder("connect failed: ").append(v8_8).toString());
                    return;
                }
                if (v8_4 != null) {
                    Integer v3_3 = v8_4.keys();
                    while (v3_3.hasNext()) {
                        String v4_4 = ((String) v3_3.next());
                        if ((!android.text.TextUtils.isEmpty(v4_4)) && (!v8_4.isNull(v4_4))) {
                            v1_8.header(v4_4, v8_4.optString(v4_4, ""));
                        }
                    }
                }
                Throwable v8_5 = com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(v0_3);
                com.yunke.yunxiaozhi.common.XzLog.i("TTS桥", new StringBuilder().append("发起 WebSocket 连接 id=").append(p7).append(" url=").append(v8_5).toString());
                Throwable v8_6 = this.webSocketFactory.newWebSocket(v1_8.build(), new com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge$1(this, p7, v8_5));
                if (this.destroyed) {
                    v8_6.cancel();
                } else {
                    if (!this.closedIds.contains(Integer.valueOf(p7))) {
                        if (!this.sockets.containsKey(Integer.valueOf(p7))) {
                            this.connecting.put(Integer.valueOf(p7), v8_6);
                        }
                    } else {
                    }
                }
                return;
            } else {
                this.dispatchCloseOnce(p7, 4401, "connect failed: empty url");
                return;
            }
        } else {
            return;
        }
    }

    private void resumeAudioContexts()
    {
        if (!this.destroyed) {
            this.handler.post(new com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge$$ExternalSyntheticLambda2(this, "(function(){ try { var ctxs = window.__xzAudioContexts; if (ctxs && ctxs.length) {  for (var i = 0; i < ctxs.length; i++) {   var c = ctxs[i];   if (c && c.state === \'suspended\') { try { c.resume().catch(function(){}); } catch (e) {} }  } }} catch(e) {} })();"));
            return;
        } else {
            return;
        }
    }

    private void send(int p4, String p5)
    {
        try {
            if (!this.destroyed) {
                if (!this.closedIds.contains(Integer.valueOf(p4))) {
                    java.util.Map v1_2 = ((okhttp3.WebSocket) this.sockets.get(Integer.valueOf(p4)));
                    if (v1_2 != null) {
                        v1_2.send(p5);
                        return;
                    } else {
                        ((java.util.List) this.pending.computeIfAbsent(Integer.valueOf(p4), new com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge$$ExternalSyntheticLambda1())).add(p5);
                        return;
                    }
                } else {
                }
            }
        } catch (java.util.List v4_4) {
            throw v4_4;
        }
        return;
    }

    private static String summarizeTextFrame(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            Exception v0_3 = p5.trim();
            if (v0_3.startsWith("{")) {
                try {
                    String v1_0 = new org.json.JSONObject(v0_3);
                    Exception v0_2 = new StringBuilder();
                    StringBuilder v2_1 = v1_0.optString("type");
                    int v3_1 = v1_0.optString("code");
                    String v1_1 = v1_0.optString("message");
                } catch (Exception v0_4) {
                    com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", "解析文本帧摘要失败，回退长度输出", v0_4);
                }
                if (!android.text.TextUtils.isEmpty(v2_1)) {
                    v0_2.append("type=").append(v2_1);
                }
                if (!android.text.TextUtils.isEmpty(v3_1)) {
                    if (v0_2.length() > 0) {
                        v0_2.append(32);
                    }
                    v0_2.append("code=").append(v3_1);
                }
                if (!android.text.TextUtils.isEmpty(v1_1)) {
                    if (v0_2.length() > 0) {
                        v0_2.append(32);
                    }
                    if (v1_1.length() > 80) {
                        v1_1 = new StringBuilder().append(v1_1.substring(0, 80)).append("...").toString();
                    }
                    v0_2.append("msg=").append(v1_1);
                }
                if (v0_2.length() > 0) {
                    return v0_2.toString();
                }
            }
            return new StringBuilder("len=").append(p5.length()).toString();
        } else {
            return "len=0";
        }
    }

    private static String urlOf(okhttp3.WebSocket p1)
    {
        if (p1 != null) {
            try {
                return String.valueOf(p1.request().url());
            } catch (Exception) {
                return "";
            }
        } else {
            return "";
        }
    }

    public void closeAll()
    {
        Throwable v0_1 = new java.util.ArrayList();
        v0_1.addAll(this.sockets.keySet());
        v0_1.addAll(this.connecting.keySet());
        Throwable v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            int v1_2 = ((Integer) v0_2.next());
            if (v1_2 != 0) {
                this.close(v1_2.intValue());
            }
        }
        return;
    }

    public void destroy()
    {
        this.destroyed = 1;
        this.handler.removeCallbacksAndMessages(0);
        java.util.Iterator v0_7 = new java.util.ArrayList();
        Exception v1_6 = new java.util.ArrayList();
        this.pending.clear();
        v0_7.addAll(this.sockets.values());
        this.sockets.clear();
        v1_6.addAll(this.connecting.values());
        this.connecting.clear();
        this.closedIds.clear();
        this.closeDispatchedIds.clear();
        this.buf.clear();
        this.scheduledFlushIds.clear();
        java.util.Iterator v0_3 = v0_7.iterator();
        while (v0_3.hasNext()) {
            try {
                ((okhttp3.WebSocket) v0_3.next()).close(1000, "page destroyed");
            } catch (String v2_6) {
                com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", "销毁关闭 WebSocket 异常", v2_6);
            }
        }
        java.util.Iterator v0_5 = v1_6.iterator();
        while (v0_5.hasNext()) {
            try {
                ((okhttp3.WebSocket) v0_5.next()).cancel();
            } catch (Exception v1_4) {
                com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", "销毁取消 WebSocket 异常", v1_4);
            }
        }
        return;
    }

    public void interruptTts()
    {
        java.util.Iterator v0_1 = new java.util.ArrayList();
        String v2_10 = this.sockets.keySet().iterator();
        while (v2_10.hasNext()) {
            String v3_7 = ((Integer) v2_10.next());
            if ((v3_7 != null) && (com.yunke.yunxiaozhi.data.AppEnvironment.isStreamingTtsUrl(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.urlOf(((okhttp3.WebSocket) this.sockets.get(v3_7)))))) {
                v0_1.add(v3_7);
            }
        }
        String v2_2 = this.connecting.keySet().iterator();
        while (v2_2.hasNext()) {
            String v3_5 = ((Integer) v2_2.next());
            if ((v3_5 != null) && ((!v0_1.contains(v3_5)) && (com.yunke.yunxiaozhi.data.AppEnvironment.isStreamingTtsUrl(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.urlOf(((okhttp3.WebSocket) this.connecting.get(v3_5))))))) {
                v0_1.add(v3_5);
            }
        }
        if (!v0_1.isEmpty()) {
            com.yunke.yunxiaozhi.common.XzLog.i("TTS桥", new StringBuilder("抢话打断：断开 ").append(v0_1.size()).append(" 条流式 TTS 连接").toString());
            java.util.Iterator v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                this.close(((Integer) v0_2.next()).intValue());
            }
            return;
        } else {
            return;
        }
    }

    synthetic void lambda$dispatch$2$com-yunke-yunxiaozhi-bridge-NativeWebSocketBridge(String p3)
    {
        android.webkit.WebView v0_2 = ((android.webkit.WebView) this.webViewRef.get());
        if ((!this.destroyed) && (v0_2 != null)) {
            v0_2.evaluateJavascript(p3, 0);
        }
        return;
    }

    synthetic void lambda$resumeAudioContexts$0$com-yunke-yunxiaozhi-bridge-NativeWebSocketBridge(String p3)
    {
        android.webkit.WebView v0_2 = ((android.webkit.WebView) this.webViewRef.get());
        if ((!this.destroyed) && (v0_2 != null)) {
            v0_2.evaluateJavascript(p3, 0);
        }
        return;
    }

    public void post(String p5)
    {
        if ((!this.destroyed) && (!android.text.TextUtils.isEmpty(p5))) {
            try {
                String v1_4 = new org.json.JSONObject(p5);
                Exception v5_1 = v1_4.optInt("id", -1);
            } catch (Exception v5_2) {
                com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", "处理 WebSocket 桥指令异常", v5_2);
            }
            if (v5_1 > null) {
                boolean v2_1 = v1_4.optString("op");
                if (!"open".equals(v2_1)) {
                    if (!"send".equals(v2_1)) {
                        if ("close".equals(v2_1)) {
                            this.close(v5_1);
                        }
                    } else {
                        if ((v1_4.has("data")) && (!v1_4.isNull("data"))) {
                            this.send(v5_1, v1_4.optString("data"));
                        }
                    }
                } else {
                    this.open(v5_1, v1_4);
                }
            } else {
                return;
            }
        }
        return;
    }
}
