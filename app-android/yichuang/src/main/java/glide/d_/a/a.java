package glide.d_.a;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import e.b.a.i.g;
import e.b.a.i.h;
import e.b.a.i.j;
import e.b.a.m.r;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: AppLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static boolean f838e = true;

    /* renamed from: f, reason: collision with root package name */
    public static int f839f = 1;
    public static volatile e.b.a.c.a g;
    public static Application h;
    public static volatile boolean i;
    public static volatile e.b.a.g.a j;
    public static glide.d_.a.f.a m;

    @SuppressLint({"StaticFieldLeak"})
    public volatile g a;

    @SuppressLint({"StaticFieldLeak"})
    public volatile h b;

    /* renamed from: c, reason: collision with root package name */
    public e.b.a.e.b f840c;

    /* renamed from: d, reason: collision with root package name */
    public Map<String, String> f841d;
    public static ConcurrentHashMap<String, a> k = new ConcurrentHashMap<>();
    public static glide.d_.a.f.a l = new e.b.a.m.c();
    public static boolean n = true;
    public static boolean o = true;

    public a() {
        r.d(null);
    }

    public static e.b.a.a e() {
        return null;
    }

    public static boolean g() {
        return f838e;
    }

    public static e.b.a.d h() {
        return null;
    }

    public static a i(String str) {
        return k.get(str);
    }

    public static glide.d_.a.f.a j() {
        glide.d_.a.f.a aVar = m;
        return aVar != null ? aVar : l;
    }

    public static a n(@NonNull Context context, @NonNull d dVar) {
        return o(context, dVar, null);
    }

    public static a o(@NonNull Context context, @NonNull d dVar, Map<String, String> map) {
        a aVar = k.get(dVar.d());
        if (aVar != null) {
            Map<String, String> map2 = aVar.f841d;
            if (map2 == null) {
                aVar.f841d = map;
            } else if (map != null) {
                map2.putAll(map);
            }
            return aVar;
        }
        return new a(context, dVar, map);
    }

    public static boolean q() {
        return n;
    }

    public static boolean r(Context context) {
        j.b(context);
        return false;
    }

    public static boolean s() {
        return o;
    }

    public static void v(e.b.a.l.b bVar) {
        ConcurrentHashMap<String, a> concurrentHashMap = k;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        Iterator<a> it = k.values().iterator();
        while (it.hasNext()) {
            e.b.a.e.b bVar2 = it.next().f840c;
            if (bVar2 != null) {
                bVar2.c(bVar);
            }
        }
    }

    public static void w(boolean z) {
        n = z;
    }

    public static void x(glide.d_.a.f.a aVar) {
        m = aVar;
    }

    public static void y(boolean z) {
        o = z;
    }

    public void a(b bVar) {
        e.b.a.m.b.c(d()).d(bVar);
    }

    public void b() {
        e.b.a.e.b bVar = this.f840c;
        if (bVar != null) {
            bVar.e(null, true);
        }
    }

    public String c() {
        if (this.b == null) {
            return null;
        }
        h hVar = this.b;
        if (hVar.a) {
            return hVar.f298d.optString("ab_sdk_version", BuildConfig.FLAVOR);
        }
        g gVar = hVar.f297c;
        return gVar != null ? gVar.c() : BuildConfig.FLAVOR;
    }

    public String d() {
        return this.b != null ? this.b.a() : BuildConfig.FLAVOR;
    }

    public String f() {
        return this.b != null ? this.b.f() : BuildConfig.FLAVOR;
    }

    public Map<String, String> k() {
        return this.f841d;
    }

    public String l() {
        return this.b != null ? this.b.k() : BuildConfig.FLAVOR;
    }

    public String m() {
        return this.b != null ? this.b.l() : BuildConfig.FLAVOR;
    }

    public a p(@NonNull Context context, @NonNull d dVar) {
        if (dVar.p() != null) {
            r.a(context, dVar.p());
        }
        r.c("Inited Begin", null);
        if (h == null) {
            h = (Application) context.getApplicationContext();
        }
        k.put(dVar.d(), this);
        this.a = new g(h, dVar);
        this.b = new h(h, this.a);
        this.f840c = new e.b.a.e.b(h, this.a, this.b);
        dVar.s();
        g = new e.b.a.c.a();
        if (dVar.a()) {
            h.registerActivityLifecycleCallbacks(g);
        }
        i = i || dVar.b();
        StringBuilder b = e.a.a.a.a_.b("Inited Config Did:");
        b.append(dVar.k());
        b.append(" aid:");
        b.append(dVar.d());
        r.c(b.toString(), null);
        return this;
    }

    public void t(@NonNull String str, @Nullable Bundle bundle) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        r.d(th);
                        u(str, jSONObject);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        u(str, jSONObject);
    }

    public void u(@NonNull String str, @Nullable JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            r.c("event name is empty", null);
        } else {
            this.f840c.c(new e.b.a.l.g(str, false, jSONObject != null ? jSONObject.toString() : null));
        }
    }

    public void z(boolean z, String str) {
        e.b.a.e.b bVar = this.f840c;
        if (bVar != null) {
            bVar.g.removeMessages(15);
            bVar.g.obtainMessage(15, new Object[]{Boolean.valueOf(z), str}).sendToTarget();
        }
    }

    public a(@NonNull Context context, @NonNull d dVar, Map<String, String> map) {
        this.f841d = map;
        p(context, dVar);
    }
}
