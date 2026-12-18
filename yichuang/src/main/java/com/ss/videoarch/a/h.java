package com.ss.videoarch.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.videoarch.live.ttquic.PreloadManager;
import com.ss.videoarch.live.ttquic.TTRequestParam;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONObject;

/* compiled from: PreloadHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    private TTRequestParam A;
    private String B;
    private final String C;
    private final Context a;
    private final i b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private final com.ss.videoarch.a.a_.b f1305d;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.videoarch.live.ttquic.b f1306e;

    /* renamed from: f, reason: collision with root package name */
    private String f1307f;

    /* renamed from: g, reason: collision with root package name */
    private String f1308g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private String m;
    private String n;
    private final ArrayList<String> o;
    private final LinkedList<Integer> p;
    private volatile boolean q;
    private boolean r;
    private final Object s;
    private HandlerThread t;
    private b u;
    private final Object v;
    private HandlerThread w;
    private Handler x;
    private final c y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context, i iVar, com.ss.videoarch.a.a_.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.h = 1000;
        this.i = 5000;
        this.j = 0;
        this.k = 0;
        this.l = 3;
        this.m = "";
        this.n = "";
        this.o = new ArrayList<>();
        this.p = new LinkedList<>();
        this.q = false;
        this.r = false;
        this.s = new Object();
        this.v = new Object();
        this.y = new c();
        this.z = false;
        this.B = "";
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = iVar;
        this.c = iVar.hashCode();
        this.f1305d = bVar;
        this.C = context2.getFilesDir().getAbsolutePath() + "/pullstream.scfg";
    }

    public int a(String str) {
        JSONObject jSONObject;
        try {
            ZeusTransformUtils.forName("com.ss.videoarch.live.ttquic.PreloadManager", "com.byted.broadcast.lite");
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (jSONObject.has("Enable") && jSONObject.optInt("Enable") == 0) {
                Log.w("tt_preload", "preload is disable");
                return -1;
            }
            if (jSONObject.has("EngineConfig")) {
                this.f1307f = jSONObject.optString("EngineConfig");
            }
            if (TextUtils.isEmpty(this.f1307f)) {
                Log.w("tt_preload", "EngineConfig is null");
                return -1;
            }
            if (jSONObject.has("StrategyConfig")) {
                this.f1308g = jSONObject.optString("StrategyConfig");
            }
            if (TextUtils.isEmpty(this.f1308g)) {
                Log.w("tt_preload", "StrategyConfig is null");
                return -1;
            }
            JSONObject jSONObject2 = new JSONObject(this.f1308g);
            if (jSONObject2.has("TmerInterval")) {
                this.h = jSONObject2.optInt("TmerInterval");
            }
            if (jSONObject2.has("StallWindowTimeMs")) {
                this.i = jSONObject2.optInt("StallWindowTimeMs");
            }
            if (jSONObject2.has("BufferNoStallThresholdMs")) {
                this.j = jSONObject2.optInt("BufferNoStallThresholdMs");
            }
            if (jSONObject2.has("BufferStallThresholdMs")) {
                this.k = jSONObject2.optInt("BufferStallThresholdMs");
            }
            if (jSONObject2.has("StallCountThreshold")) {
                this.l = jSONObject2.optInt("StallCountThreshold");
            }
            if (jSONObject2.has("NetType")) {
                this.m = jSONObject2.optString("NetType");
            }
            if (jSONObject2.has("NetConnectType")) {
                this.n = jSONObject2.optString("NetConnectType");
            }
            int init = PreloadManager.getInstance().init(this.a, this.f1307f);
            if (init != 0) {
                Log.w("tt_preload", "Preload Manager init error : " + init);
                return init;
            }
            this.r = true;
            return 0;
        } catch (Exception e3) {
            Log.w("tt_preload", "preload class load error : " + e3);
            return -1;
        }
    }

    public void a() {
        if (!this.r) {
            Log.w("tt_preload", "startPreload: PreloadHelper initialize error");
            return;
        }
        if (this.q) {
            Log.w("tt_preload", "startPreload: PreloadHelper have running");
            return;
        }
        Log.d("tt_preload", "startPreload : " + this.c);
        this.f1306e = new a();
        PreloadManager.getInstance().setPreloadListener(this.f1306e);
        d();
        f();
        this.q = true;
    }

    public void b() {
        if (!this.r) {
            Log.w("tt_preload", "stopPreload: PreloadHelper initialize error");
            return;
        }
        if (!this.q) {
            Log.w("tt_preload", "stopPreload: PreloadHelper no running");
            return;
        }
        Log.d("tt_preload", "stopPreload : " + this.c);
        this.u.sendEmptyMessage(1);
        g();
        e();
        this.f1306e = null;
        this.q = false;
    }

    public void c() {
        if (!this.r) {
            Log.w("tt_preload", "tryCancelPreload: PreloadHelper initialize error");
            return;
        }
        if (!this.q) {
            Log.w("tt_preload", "tryCancelPreload: PreloadHelper no running");
            return;
        }
        Log.d("tt_preload", "tryCancelPreload : " + this.c);
        synchronized (this.s) {
            b bVar = this.u;
            if (bVar != null) {
                bVar.sendEmptyMessage(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, int i2, String str2, String str3) {
        com.ss.videoarch.a.a_.b bVar = this.f1305d;
        if (bVar != null) {
            bVar.a(i, str, i2, str2, str3);
        }
    }

    private void d() {
        HandlerThread handlerThread = new HandlerThread("PRELOAD_EVENT");
        this.t = handlerThread;
        handlerThread.start();
        this.u = new b(this.t.getLooper());
    }

    private void e() {
        synchronized (this.s) {
            this.u.removeCallbacksAndMessages(null);
            this.u = null;
            this.t.quit();
            this.t = null;
        }
    }

    private void f() {
        HandlerThread handlerThread = new HandlerThread("PRELOAD_TIMER");
        this.w = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.w.getLooper());
        this.x = handler;
        handler.post(this.y);
    }

    private void g() {
        synchronized (this.v) {
            this.x.removeCallbacksAndMessages(null);
            this.x = null;
            this.w.quit();
            this.w = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(String str, TTRequestParam tTRequestParam) {
        com.ss.videoarch.a.c_.a aVar = new com.ss.videoarch.a.c_.a();
        try {
            com.ss.videoarch.a.c_.b bVar = new com.ss.videoarch.a.c_.b(new JSONObject(str));
            String a2 = bVar.a();
            aVar.a(bVar.b());
            int a3 = a(aVar, a2, "main");
            if (a3 != 0) {
                return a3;
            }
            int a4 = a(aVar, a2, "main", tTRequestParam);
            if (a4 != 0) {
                return a4;
            }
            int c2 = c(aVar, a2, "main", tTRequestParam);
            if (c2 != 0) {
                return c2;
            }
            tTRequestParam.url = b(aVar, a2, "main", tTRequestParam);
            if (TextUtils.isEmpty(tTRequestParam.url)) {
                return -2001;
            }
            return c2;
        } catch (Exception e2) {
            Log.w("tt_preload", "streamData invalid : " + e2.toString());
            return AVMDLDataLoader.AVMDLErrorIsInvalidContentLenth;
        }
    }

    private int a(com.ss.videoarch.a.c_.a aVar, String str, String str2) {
        return !TextUtils.equals("cmaf", aVar.f(str, str2)) ? -2002 : 0;
    }

    private int a(com.ss.videoarch.a.c_.a aVar, String str, String str2, TTRequestParam tTRequestParam) {
        String g2 = aVar.g(str, str2);
        if (TextUtils.equals("h2", g2)) {
            tTRequestParam.httpVersion = 2;
            tTRequestParam.lowProtocol = 1;
            tTRequestParam.cryptoProtocol = 2;
        } else {
            if (!TextUtils.equals("h2q", g2)) {
                return -2003;
            }
            tTRequestParam.httpVersion = 2;
            tTRequestParam.lowProtocol = 2;
            tTRequestParam.cryptoProtocol = 1;
        }
        return 0;
    }

    private String b(com.ss.videoarch.a.c_.a aVar, String str, String str2, TTRequestParam tTRequestParam) {
        String a2 = aVar.a(str, "cmaf", str2);
        String g2 = aVar.g(str, str2);
        try {
            URL url = new URL(a2);
            String protocol = url.getProtocol();
            String host = url.getHost();
            int port = url.getPort();
            String file = url.getFile();
            if (TextUtils.equals("h2", g2) || TextUtils.equals("h2q", g2)) {
                protocol = "https";
                port = 443;
            }
            return protocol + "://" + host + ":" + port + file;
        } catch (Exception e2) {
            e2.printStackTrace();
            return a2;
        }
    }

    private int c(com.ss.videoarch.a.c_.a aVar, String str, String str2, TTRequestParam tTRequestParam) {
        try {
            JSONObject jSONObject = new JSONObject(aVar.d(str, str2));
            if (jSONObject.has("CmafEnableFastOpen")) {
                tTRequestParam.cmafEnableFastOpen = jSONObject.optInt("CmafEnableFastOpen");
            }
            if (jSONObject.has("CmafStartSegmentOffset")) {
                tTRequestParam.cmafStartSegOffset = jSONObject.optInt("CmafStartSegmentOffset");
            }
            if (jSONObject.has("httpx")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("httpx"));
                if (jSONObject2.has("HttpQuicVersion")) {
                    tTRequestParam.quicVersion = jSONObject2.optInt("HttpQuicVersion");
                }
                if (jSONObject2.has("HttpEnableCertVerify")) {
                    tTRequestParam.enableCertVerify = jSONObject2.optInt("HttpEnableCertVerify");
                }
                if (jSONObject2.has("HttpCacheMaxAge")) {
                    tTRequestParam.httpCacheMaxAgeSec = jSONObject2.optInt("HttpCacheMaxAge");
                }
            }
            if (!jSONObject.has("EnableSaveSCFG")) {
                return 0;
            }
            int optInt = jSONObject.optInt("EnableSaveSCFG");
            boolean z = true;
            if (1 != optInt) {
                z = false;
            }
            if (!z) {
                return 0;
            }
            tTRequestParam.quicSCFGAddr = this.C;
            return 0;
        } catch (Exception e2) {
            Log.w("tt_preload", "sdk params invalid : " + e2.toString());
            return -2004;
        }
    }

    /* compiled from: PreloadHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                a();
                return;
            }
            if (i == 1) {
                b();
            } else if (i == 2) {
                c();
            } else {
                if (i != 3) {
                    return;
                }
                d();
            }
        }

        private void a() {
            if (h.this.z) {
                return;
            }
            while (true) {
                if (h.this.o.size() <= 0) {
                    break;
                }
                String str = (String) ZeusTransformUtils.preCheckCast(h.this.o.get(0), String.class, "com.byted.broadcast.lite");
                h.this.A = new TTRequestParam();
                h hVar = h.this;
                if (hVar.a(str, hVar.A) == 0) {
                    h.this.B = str;
                    break;
                } else {
                    h.this.o.remove(0);
                    h.this.A = null;
                }
            }
            if (h.this.o.size() == 0) {
                return;
            }
            h.this.z = true;
            if (PreloadManager.getInstance().preloadResource(h.this.c, h.this.A) != 0) {
                h.this.o.remove(0);
                h.this.A = null;
                h.this.z = false;
            }
        }

        private void b() {
            if (h.this.z) {
                PreloadManager.getInstance().cancelPreloadResource(h.this.c, h.this.A.url);
                h.this.A = null;
                h.this.z = false;
            }
        }

        private void c() {
            if (h.this.o.size() > 0) {
                h.this.o.remove(0);
            }
            h.this.B = null;
            h.this.A = null;
            h.this.z = false;
        }

        private void d() {
            if (h.this.o.size() > 0) {
                h.this.o.remove(0);
            }
            h.this.B = null;
            h.this.A = null;
            h.this.z = false;
        }
    }

    /* compiled from: PreloadHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c implements Runnable {
        public c() {
        }

        private boolean a() {
            try {
                if (!h.this.m.contains(h.this.b.l())) {
                    return false;
                }
                if (!h.this.n.contains(h.this.b.m())) {
                    return false;
                }
                int ag = h.this.b.ag();
                long ah = h.this.b.ah();
                long ai = h.this.b.ai();
                if (h.this.p.size() < h.this.i / h.this.h) {
                    h.this.p.offer(Integer.valueOf(ag));
                    return false;
                }
                if (ag < ((Integer) ZeusTransformUtils.preCheckCast(h.this.p.peekLast(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
                    h.this.p.clear();
                    return false;
                }
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(h.this.p.pollFirst(), Integer.class, "com.byted.broadcast.lite")).intValue();
                h.this.p.offer(Integer.valueOf(ag));
                int i = ag - intValue;
                if (i == 0) {
                    if (ah < h.this.j || ai < h.this.j) {
                        return false;
                    }
                } else if (h.this.l <= i || ah < h.this.k || ai < h.this.k) {
                    return false;
                }
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (h.this.v) {
                long uptimeMillis = SystemClock.uptimeMillis() + h.this.h;
                if (a()) {
                    b();
                } else {
                    c();
                }
                if (h.this.x != null) {
                    h.this.x.postAtTime(this, uptimeMillis);
                }
            }
        }

        private void b() {
            if (h.this.u != null) {
                h.this.u.sendEmptyMessage(0);
            }
        }

        private void c() {
            if (h.this.u != null) {
                h.this.u.sendEmptyMessage(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreloadHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a implements com.ss.videoarch.live.ttquic.b {
        a() {
        }

        @Override // com.ss.videoarch.live.ttquic.b
        public void a(String str) {
            Log.d("tt_preload", "preload onStart url : " + str);
            h hVar = h.this;
            hVar.a(0, str, 0, "", hVar.B);
        }

        @Override // com.ss.videoarch.live.ttquic.b
        public void b(String str) {
            Log.d("tt_preload", "preload onSuccess url : " + str);
            synchronized (h.this.s) {
                if (h.this.u != null) {
                    h.this.u.sendEmptyMessage(2);
                }
            }
            h.this.a(1, str, 0, "", "");
        }

        @Override // com.ss.videoarch.live.ttquic.b
        public void a(String str, int i, String str2) {
            Log.d("tt_preload", "preload onFailed url : " + str + "\tcode : " + i + "\terror : " + str2);
            synchronized (h.this.s) {
                if (h.this.u != null) {
                    h.this.u.sendEmptyMessage(3);
                }
            }
            h.this.a(2, str, i, str2, "");
        }
    }
}
