package com.ss.videoarch.live;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.videoarch.strategy.IFunctionCalledByStrategyEngine;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveIOWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    private static com.ss.videoarch.live.a a;
    private static Context l;
    private boolean b = false;
    private long c = 5000;

    /* renamed from: d, reason: collision with root package name */
    private int f1325d = 10;

    /* renamed from: e, reason: collision with root package name */
    private int f1326e = 0;

    /* renamed from: f, reason: collision with root package name */
    private e f1327f = new e();

    /* renamed from: g, reason: collision with root package name */
    private String f1328g = null;
    private com.ss.videoarch.live.b h = null;
    private Handler i = null;
    private HandlerThread j = null;
    private int k = -1;
    private final PluginBroadcastReceiver m = new PluginBroadcastReceiver() { // from class: com.ss.videoarch.live.h.1
        public void onReceive(Context context, Intent intent) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                try {
                    if (h.this.i != null) {
                        Message message = new Message();
                        message.what = 1026;
                        message.obj = context2;
                        h.this.i.sendMessage(message);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    };
    private final com.ss.videoarch.live.c n = new com.ss.videoarch.live.c() { // from class: com.ss.videoarch.live.h.2
        @Override // com.ss.videoarch.live.c
        public void a(String str) {
            if (h.a == null && str == null) {
                return;
            }
            h.a.a(4, str);
        }
    };
    private final g o = new g() { // from class: com.ss.videoarch.live.h.3
        @Override // com.ss.videoarch.live.g
        public void a(String str, String str2) {
            if (h.a == null || str2 == null || str == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("category", jSONObject);
                h.a.a(str, jSONObject2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    };

    static /* synthetic */ int d(h hVar) {
        int i = hVar.f1326e;
        hVar.f1326e = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveIOWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private static h a = new h();
    }

    public static h a() {
        return a.a;
    }

    public int b() {
        com.ss.videoarch.live.b bVar = this.h;
        if (bVar == null) {
            return -1;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(bVar.a("network_type", SchedulerSupport.NONE), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.equals("wifi")) {
            return 0;
        }
        if (str.equals("2g")) {
            return 2;
        }
        if (str.equals("3g")) {
            return 3;
        }
        if (str.equals("4g")) {
            return 1;
        }
        return str.equals("5g") ? 4 : -1;
    }

    public void a(Context context, com.ss.videoarch.live.b bVar, d dVar) throws JSONException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.ss.videoarch.live.b bVar2 = (com.ss.videoarch.live.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.videoarch.live.b.class, "com.byted.broadcast.lite");
        if (context2 == null || bVar2 == null) {
            return;
        }
        Log.w("LiveIOWrapper", "start liveio");
        l = context2;
        this.c = ((Integer) ZeusTransformUtils.preCheckCast(bVar2.a("liveio_load_so_interval", 5000), Integer.class, "com.byted.broadcast.lite")).intValue();
        Log.w("LiveIOWrapper", "load so interval: " + this.c);
        this.f1325d = ((Integer) ZeusTransformUtils.preCheckCast(bVar2.a("liveio_load_so_maxcount", 10), Integer.class, "com.byted.broadcast.lite")).intValue();
        Log.w("LiveIOWrapper", "load so max count: " + this.f1325d);
        a(bVar2, dVar);
        if (this.j == null) {
            HandlerThread handlerThread = new HandlerThread("startliveio");
            this.j = handlerThread;
            handlerThread.start();
        }
        if (this.i == null) {
            c cVar = new c(this.j.getLooper());
            this.i = cVar;
            cVar.sendEmptyMessage(1025);
        }
    }

    public void a(com.ss.videoarch.live.a aVar) {
        a = (com.ss.videoarch.live.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.live.a.class, "com.byted.broadcast.lite");
    }

    public void a(com.ss.videoarch.live.b bVar, d dVar) throws JSONException {
        com.ss.videoarch.live.b bVar2 = (com.ss.videoarch.live.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.videoarch.live.b.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        if (dVar != null) {
            jSONObject.put("app_info", "{\"device_id\":\"" + dVar.b + "\",\"app_id\":" + dVar.c + ",\"device_score\":" + dVar.f1323d + "}");
            jSONObject.put("cache_dir", dVar.a);
        }
        if (bVar2 != null) {
            this.h = bVar2;
            jSONObject.put("commom_container_conf", bVar2.a("commom_container_conf", "{}"));
            jSONObject.put("http_container_conf", bVar2.a("http_container_conf", "{}"));
            jSONObject.put("connect_pool_container_conf", bVar2.a("connect_pool_container_conf", "{}"));
            jSONObject.put("pcdn_container_conf", bVar2.a("pcdn_container_conf", "{}"));
            jSONObject.put("preconnect_container_conf", bVar2.a("preconnect_container_conf", "{}"));
        }
        this.f1328g = jSONObject.toString();
        Log.w("LiveIOWrapper", "LiveIO settings: " + this.f1328g);
    }

    public boolean c() {
        if (LiveIOManager.getInstance().isRunning()) {
            Log.w("LiveIOWrapper", "LiveIO is already running");
            return true;
        }
        try {
            new JSONObject(this.f1328g);
            LiveIOManager.getInstance().setConfig(1000, this.f1328g);
            LiveIOManager.getInstance().setListener(DownloadErrorCode.ERROR_CRONET_ERROR_BASE, this.n);
            LiveIOManager.getInstance().setListener(2001, this.o);
            if (LiveIOManager.getInstance().start() != 0) {
                Log.e("LiveIOWrapper", "start LiveIO fail");
                return false;
            }
            int b2 = b();
            Log.w("LiveIOWrapper", "initial networkType: " + b2);
            LiveIOManager.getInstance().setIntValue(1005, b2);
            LiveStrategyManager.inst().setIFunctionCalledByStrategyEngine(new b());
            return true;
        } catch (JSONException unused) {
            Log.e("LiveIOWrapper", "not valid json for init LiveIO");
            return false;
        }
    }

    public boolean d() {
        return LiveIOManager.getInstance().isRunning();
    }

    /* compiled from: LiveIOWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message == null) {
                return;
            }
            int i = message.what;
            if (i == 1025) {
                int i2 = 0;
                try {
                    e unused = h.this.f1327f;
                    i2 = e.a("liveio");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (i2 == 0) {
                    Log.w("LiveIOWrapper", "load so success");
                    try {
                        e unused2 = h.this.f1327f;
                        e.a("ttquic");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (h.a().c()) {
                        Log.w("LiveIOWrapper", "initLiveIO success");
                        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.l, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                            if (ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.l, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.ACCESS_NETWORK_STATE") == 0) {
                                ZeusTransformUtils.registerReceiver((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.l, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), h.this.m, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), "com.byted.broadcast.lite");
                                return;
                            } else {
                                Log.w("LiveIOWrapper", "not permiss ACCESS_NETWORK_STATE");
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                h.d(h.this);
                if (h.this.f1326e <= h.this.f1325d) {
                    h.this.i.sendEmptyMessageDelayed(1025, h.this.c);
                    return;
                } else {
                    Log.w("LiveIOWrapper", "load so reaches limit, not load again");
                    return;
                }
            }
            if (i == 1026 && message.obj != null) {
                int b = h.this.b();
                Log.w("LiveIOWrapper", "notify LiveIO network changes to: " + b);
                LiveIOManager.getInstance().setIntValue(1005, b);
            }
        }
    }

    public void a(String str, String str2) {
        if (d()) {
            LiveIOManager.getInstance().prepare(str, str2);
        }
    }

    public void b(String str, String str2) {
        if (d()) {
            LiveIOManager.getInstance().notifyFinish(str, str2);
        }
    }

    public void a(int i, String str, long j) {
        if (d()) {
            LiveIOManager.getInstance().setInt64ValueByStrKey(i, str, j);
        }
    }

    public long a(int i) {
        if (d()) {
            return LiveIOManager.getInstance().getLongValue(i);
        }
        return -1L;
    }

    public long a(String str, int i) {
        if (d()) {
            return LiveIOManager.getInstance().getLongValueByStr(str, i);
        }
        return -1L;
    }

    public String b(int i) {
        if (d()) {
            return LiveIOManager.getInstance().getStringValue(i);
        }
        return null;
    }

    public String a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            Log.e("LiveIOWrapper", "should not get live url with empty string");
            return null;
        }
        try {
            str2 = URLEncoder.encode(str, "UTF-8");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "live://127.0.0.1" + ("?u0=" + str2);
    }

    /* compiled from: LiveIOWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b implements IFunctionCalledByStrategyEngine {
        @Override // com.ss.videoarch.strategy.IFunctionCalledByStrategyEngine
        public <T> T callFunctionByKey(int i, T t) {
            if (t != null && i == 1) {
                String valueOf = String.valueOf(t);
                if (!h.a().d()) {
                    Log.w("LiveIOWrapper", "LiveIO is not running");
                    return null;
                }
                if (t != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(valueOf);
                        String optString = jSONObject.optString("url_info");
                        String optString2 = jSONObject.optString("preconn_params");
                        if (optString != null) {
                            LiveIOManager.getInstance().preConnect(optString, optString2);
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            return null;
        }
    }
}
