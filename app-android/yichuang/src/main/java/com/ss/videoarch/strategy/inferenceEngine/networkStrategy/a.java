package com.ss.videoarch.strategy.inferenceEngine.networkStrategy;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.ss.videoarch.strategy.b_.f;
import com.ss.videoarch.strategy.inferenceEngine.networkStrategy.LSPreconnTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LSPreconnManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    static long a = 10;
    private int b = 80;
    private int c = 100;

    /* renamed from: d, reason: collision with root package name */
    private String f1381d = null;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.videoarch.strategy.a f1382e = null;

    /* renamed from: f, reason: collision with root package name */
    private List<String> f1383f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private Context f1384g = ZeusTransformUtils.wrapperContext(null, "com.byted.broadcast.lite");
    private boolean h = false;
    private boolean i = false;
    private LSPreconnTask.a j = new LSPreconnTask.a() { // from class: com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a.1
        @Override // com.ss.videoarch.strategy.inferenceEngine.networkStrategy.LSPreconnTask.a
        public void a(String str, String str2, int i) {
            synchronized (a.class) {
                if (a.this.k.containsKey(str)) {
                    c cVar = (c) ZeusTransformUtils.preCheckCast(a.this.k.get(str), c.class, "com.byted.broadcast.lite");
                    Log.d("LSPreconnManager", "connect callback host: " + str + " ret: " + i);
                    if (i == 100) {
                        a.this.i = true;
                    }
                    if (i != 0) {
                        a.this.k.remove(str);
                    } else {
                        cVar.a(str2, i);
                    }
                }
            }
        }
    };
    private final Map<String, c> k = new ArrayMap();
    private final f l = new f();
    private b m;

    /* compiled from: LSPreconnManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        String a(String str);
    }

    /* compiled from: LSPreconnManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c {
        private String b = "0.0.0.0";
        private long c = -1;

        public c() {
        }

        public void a(String str, int i) {
            this.b = str;
            this.c = System.currentTimeMillis();
        }
    }

    /* compiled from: LSPreconnManager.java */
    /* renamed from: com.ss.videoarch.strategy.inferenceEngine.networkStrategy.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class C0065a {
        private static final a a = new a();
    }

    public static a a() {
        return C0065a.a;
    }

    public boolean b() {
        boolean z;
        synchronized (a.class) {
            z = this.i;
        }
        return z;
    }

    public void a(b bVar) {
        this.m = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public void a(Context context, com.ss.videoarch.strategy.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.ss.videoarch.strategy.a aVar2 = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
        this.f1384g = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f1382e = aVar2;
        c();
        this.f1381d = this.f1384g.getFilesDir().getAbsolutePath() + "/pullstream.scfg";
        synchronized (a.class) {
            this.f1383f = (List) ZeusTransformUtils.preCheckCast(this.f1382e.a("live_stream_strategy_preconnect_domains", new ArrayList()), List.class, "com.byted.broadcast.lite");
        }
        Log.d("LSPreconnManager", "preconnect domains: " + this.f1383f);
    }

    public void a(String str) {
        Log.d("LSPreconnManager", "setRoomInfo: type - preprocess:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String a2 = a(new JSONObject(new JSONObject(str).optString("stream_info")));
            if (TextUtils.isEmpty(a2)) {
                Log.e("LSPreconnManager", "preconnect: get domain failed!");
                return;
            }
            Log.d("LSPreconnManager", "preconnect: get domain successed: " + a2);
            b bVar = this.m;
            if (bVar == null) {
                Log.e("LSPreconnManager", "preconnect: dnsListener is null");
                return;
            }
            String a3 = bVar.a(a2);
            boolean z = true;
            synchronized (a.class) {
                if (!this.i && this.f1383f.contains(a2)) {
                    long j = a;
                    a = j - 1;
                    if (j > 0) {
                        z = false;
                    }
                }
            }
            a(a2, a3, z);
        } catch (JSONException e2) {
            Log.e("LSPreconnManager", "preconnect: " + e2.toString());
        }
    }

    public void a(String str, String str2) {
        boolean z;
        synchronized (a.class) {
            if (!this.i && this.f1383f.contains(str)) {
                long j = a;
                a = j - 1;
                z = j <= 0;
            }
        }
        a(str, str2, z);
        if (z) {
            return;
        }
        a(str, str2, true);
    }

    private boolean c() {
        Boolean bool = true;
        try {
            Class forName = ZeusTransformUtils.forName("com.ss.avframework.transport.ContextUtils", "com.byted.broadcast.lite");
            if (forName != null) {
                Method method = forName.getMethod("initApplicationContext", Context.class);
                method.setAccessible(true);
                method.invoke(null, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f1384g.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            Class forName2 = ZeusTransformUtils.forName("com.ss.avframework.transport.JNIUtils", "com.byted.broadcast.lite");
            if (forName2 != null) {
                Method method2 = forName2.getMethod("setClassLoader", ClassLoader.class);
                method2.setAccessible(true);
                method2.invoke(null, this.f1384g.getClassLoader());
            }
        } catch (Throwable th) {
            bool = false;
            Log.e("LSPreconnManager", "disable quic cert verify, " + th.toString());
        }
        boolean booleanValue = bool.booleanValue();
        this.h = booleanValue;
        return booleanValue;
    }

    private int a(String str, String str2, boolean z) {
        boolean containsKey;
        if (!this.h && c()) {
            return 0;
        }
        if (!this.f1383f.contains(str)) {
            Log.d("LSPreconnManager", "The domain is not in the PreconnDomainList!" + str);
            return 0;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            Log.d("LSPreconnManager", "The information is not complete.ip: " + str2 + " domain: " + str);
            return -1;
        }
        synchronized (a.class) {
            containsKey = this.k.containsKey(str);
        }
        if (containsKey) {
            Log.d("LSPreconnManager", "This host has already been connected: " + str);
            return 0;
        }
        synchronized (a.class) {
            this.k.put(str, new c());
        }
        a(str, str2, z ? this.f1381d : "");
        return 0;
    }

    private void a(String str, String str2, String str3) {
        Log.d("LSPreconnManager", "Will start to PreConnect the host: " + str + " ip:" + str2 + " scfg:" + str3);
        this.l.a(new LSPreconnTask(this.j, str, str2, this.b, str3));
    }

    private String a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str;
        try {
            JSONObject jSONObject4 = jSONObject.getJSONObject("data");
            jSONObject2 = jSONObject4.getJSONObject("origin").getJSONObject("main");
            try {
                jSONObject3 = new JSONObject(jSONObject2.optString("sdk_params"));
                try {
                    String optString = jSONObject3.optString("SuggestFormat");
                    String optString2 = jSONObject3.optString("SuggestProtocol");
                    Log.d("LSPreconnManager", "__getDomainFromStreamInfo resolutionList: " + jSONObject4);
                    Log.d("LSPreconnManager", "__getDomainFromStreamInfo resolutionInfo: " + jSONObject2);
                    Log.d("LSPreconnManager", "__getDomainFromStreamInfo suggestFormat: " + optString + " suggestProtocol: " + optString2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("__getDomainFromStreamInfo sdkParamsJson: ");
                    sb.append(jSONObject3);
                    Log.d("LSPreconnManager", sb.toString());
                    if (!optString2.equals("quic")) {
                        Log.d("LSPreconnManager", "__getDomainFromStreamInfo not quic");
                        return "";
                    }
                    String optString3 = jSONObject2.optString(optString);
                    try {
                        return new URL(optString3).getHost();
                    } catch (MalformedURLException | JSONException e2) {
                        str = optString3;
                        e = e2;
                        Log.e("LSPreconnManager", "__getDomainFromStreamInfo urlstr: " + str + " sdkParams:" + jSONObject3 + " resInfo:" + jSONObject2);
                        e.printStackTrace();
                        return "";
                    }
                } catch (MalformedURLException e3) {
                    e = e3;
                    str = "";
                    Log.e("LSPreconnManager", "__getDomainFromStreamInfo urlstr: " + str + " sdkParams:" + jSONObject3 + " resInfo:" + jSONObject2);
                    e.printStackTrace();
                    return "";
                } catch (JSONException e4) {
                    e = e4;
                    str = "";
                    Log.e("LSPreconnManager", "__getDomainFromStreamInfo urlstr: " + str + " sdkParams:" + jSONObject3 + " resInfo:" + jSONObject2);
                    e.printStackTrace();
                    return "";
                }
            } catch (MalformedURLException | JSONException e5) {
                e = e5;
                jSONObject3 = null;
            }
        } catch (MalformedURLException | JSONException e6) {
            e = e6;
            jSONObject2 = null;
            jSONObject3 = null;
        }
    }
}
