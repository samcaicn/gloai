package com.apm.applog;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import ca.da.ca.fa.g;
import ca.da.ca.fa.h;
import ca.da.ca.fa.j;
import ca.da.ca.ja.r;
import com.apm.applog.network.INetworkClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: AppLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f497a = true;

    /* renamed from: b, reason: collision with root package name */
    public static int f498b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static volatile ca.da.ca.ca.a f499c;
    public static Application d;
    public static volatile boolean e;
    public static volatile ca.da.ca.ea.a f;
    public static INetworkClient i;
    public volatile g l;
    public volatile h m;
    public ca.da.ca.da.c n;
    public Map<String, String> o;
    public static ConcurrentHashMap<String, a> g = new ConcurrentHashMap<>();
    public static INetworkClient h = new ca.da.ca.ja.c();
    public static boolean j = true;
    public static boolean k = true;

    public a() {
        r.a((Throwable) null);
    }

    public static a a(Context context, d dVar) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), dVar, null);
    }

    public static a a(String str) {
        return (a) ZeusTransformUtils.preCheckCast(g.get(str), a.class, "com.byted.broadcast.lite");
    }

    public static INetworkClient a() {
        INetworkClient iNetworkClient = i;
        return iNetworkClient != null ? iNetworkClient : h;
    }

    public static void a(ca.da.ca.ia.b bVar) {
        ConcurrentHashMap<String, a> concurrentHashMap = g;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        Iterator<a> it = g.values().iterator();
        while (it.hasNext()) {
            ca.da.ca.da.c cVar = ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).n;
            if (cVar != null) {
                cVar.a(bVar);
            }
        }
    }

    public static void a(INetworkClient iNetworkClient) {
        i = (INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite");
    }

    public static void a(boolean z) {
        j = z;
    }

    public static boolean a(Context context) {
        j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        return false;
    }

    public static ca.da.ca.a b() {
        return null;
    }

    public static void b(boolean z) {
        k = z;
    }

    public static boolean c() {
        return f497a;
    }

    public static ca.da.ca.d d() {
        return null;
    }

    public static boolean e() {
        return j;
    }

    public static boolean f() {
        return k;
    }

    public static Context getContext() {
        return d;
    }

    public void a(b bVar) {
        ca.da.ca.ja.b.a(i()).a((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    public void a(boolean z, String str) {
        ca.da.ca.da.c cVar = this.n;
        if (cVar != null) {
            cVar.g.removeMessages(15);
            cVar.g.obtainMessage(15, new Object[]{Boolean.valueOf(z), str}).sendToTarget();
        }
    }

    public a b(Context context, d dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (dVar.b() != null) {
            r.a(context2, dVar.b());
        }
        r.a("Inited Begin", (Throwable) null);
        if (d == null) {
            d = (Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        g.put(dVar.h(), this);
        this.l = new g(d, dVar);
        this.m = new h(d, this.l);
        this.n = new ca.da.ca.da.c(d, this.l, this.m);
        dVar.o();
        f499c = new ca.da.ca.ca.a();
        if (dVar.G()) {
            d.registerActivityLifecycleCallbacks(f499c);
        }
        e = e || dVar.c();
        StringBuilder a2 = ca.ca.ca.ca.a.a("Inited Config Did:");
        a2.append(dVar.a());
        a2.append(" aid:");
        a2.append(dVar.h());
        r.a(a2.toString(), (Throwable) null);
        return this;
    }

    public void g() {
        ca.da.ca.da.c cVar = this.n;
        if (cVar != null) {
            cVar.a((String[]) null, true);
        }
    }

    public String h() {
        if (this.m == null) {
            return null;
        }
        h hVar = this.m;
        if (hVar.f338a) {
            return hVar.d.optString("ab_sdk_version", "");
        }
        g gVar = hVar.f340c;
        return gVar != null ? gVar.b() : "";
    }

    public String i() {
        return this.m != null ? this.m.a() : "";
    }

    public String j() {
        return this.m != null ? this.m.b() : "";
    }

    public String k() {
        return this.m != null ? this.m.f() : "";
    }

    public String l() {
        return this.m != null ? this.m.g() : "";
    }

    public Map<String, String> m() {
        return this.o;
    }

    public static a a(Context context, d dVar, Map<String, String> map) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        a aVar = (a) ZeusTransformUtils.preCheckCast(g.get(dVar.h()), a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            Map<String, String> map3 = aVar.o;
            if (map3 == null) {
                aVar.o = map2;
            } else if (map2 != null) {
                map3.putAll(map2);
            }
            return aVar;
        }
        return new a(context2, dVar, map2);
    }

    public void a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            r.a("event name is empty", (Throwable) null);
        } else {
            this.n.a(new ca.da.ca.ia.g(str, false, jSONObject != null ? jSONObject.toString() : null));
        }
    }

    public a(Context context, d dVar, Map<String, String> map) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.o = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        b(context2, dVar);
    }

    public void a(String str, Bundle bundle) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        Iterator<String> it = bundle.keySet().iterator();
                        while (it.hasNext()) {
                            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        r.a(th);
                        a(str, jSONObject);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        a(str, jSONObject);
    }
}
