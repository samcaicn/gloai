package e.b.b;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import e.b.a.f;
import e.b.b.i;
import e.b.b.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Oaid.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n {
    public static final String i;
    public static final String j;
    public static final List<e.b.a.f> k;
    public static String l;
    public final o b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f343c;

    /* renamed from: d, reason: collision with root package name */
    public final q f344d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f345e;
    public Map<String, String> g;
    public Long h;
    public final ReentrantLock a = new ReentrantLock();

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f346f = new AtomicBoolean(false);

    /* compiled from: Oaid.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.f();
        }
    }

    static {
        String str = n.class.getSimpleName() + "#";
        i = str;
        j = str;
        k = new ArrayList();
    }

    public n(Context context) {
        this.f345e = context.getApplicationContext();
        o oVar = null;
        if (e.b.a.m.p.d()) {
            oVar = new s(new x());
        } else if (x.c()) {
            oVar = new x();
        } else if (r.d()) {
            oVar = new r();
        } else if (!e.b.a.m.p.c().toUpperCase().contains("HUAWEI") && !e.b.a.m.p.f()) {
            String str = Build.MANUFACTURER;
            if ("OnePlus".equalsIgnoreCase(str)) {
                oVar = new s(null);
            } else {
                String str2 = Build.BRAND;
                if (str2 == null ? false : str2.toLowerCase(Locale.ENGLISH).contains("meizu")) {
                    oVar = new l();
                } else if (Build.VERSION.SDK_INT > 28) {
                    boolean z = true;
                    if ("samsung".equalsIgnoreCase(str2) || "samsung".equalsIgnoreCase(str)) {
                        oVar = new v();
                    } else if (e.b.a.m.p.c().toUpperCase().contains("NUBIA")) {
                        oVar = new m();
                    } else {
                        String str3 = Build.FINGERPRINT;
                        if (!TextUtils.isEmpty(str3)) {
                            z = str3.contains("VIBEUI_V2");
                        } else {
                            String b = e.b.a.m.p.b("ro.build.version.incremental");
                            if (TextUtils.isEmpty(b) || !b.contains("VIBEUI_V2")) {
                                z = false;
                            }
                        }
                        if (z) {
                            oVar = new k();
                        } else if (e.b.a.m.p.c().toUpperCase().contains("ASUS")) {
                            oVar = new e.b.b.a();
                        } else {
                            oVar = new f();
                        }
                    }
                } else if (!e.b.a.m.p.g() && i.c(context)) {
                    oVar = new i();
                }
            }
        } else {
            oVar = new i();
        }
        this.b = oVar;
        if (oVar != null) {
            this.f343c = oVar.b(context);
        } else {
            this.f343c = false;
        }
        this.f344d = new q(context);
    }

    public static void b(@Nullable f.a aVar, Object[] objArr) {
        if (aVar == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((e.b.a.f) obj).a(aVar);
        }
    }

    public static <K, V> void d(Map<K, V> map, K k2, V v) {
        if (k2 == null || v == null) {
            return;
        }
        map.put(k2, v);
    }

    public static void e(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static Object[] g() {
        Object[] array;
        List<e.b.a.f> list = k;
        synchronized (list) {
            array = list.size() > 0 ? list.toArray() : null;
        }
        return array;
    }

    public void a() {
        if (this.f346f.compareAndSet(false, true)) {
            a aVar = new a();
            String a2 = e.a.a.a.a.a(new StringBuilder(), j, "-query");
            if (TextUtils.isEmpty(a2)) {
                a2 = "TrackerDr";
            }
            new Thread(new h(aVar, a2), a2).start();
        }
    }

    public final void f() {
        String str;
        Boolean bool;
        o.a a2;
        try {
            this.a.lock();
            p a3 = this.f344d.a();
            String str2 = "Oaid#initOaid fetch=" + a3;
            if (a3 != null) {
                l = a3.a;
                this.g = a3.a();
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.f345e;
            o oVar = this.b;
            p pVar = null;
            String str3 = null;
            if (oVar == null || (a2 = oVar.a(context)) == null) {
                str = null;
                bool = null;
            } else {
                str = a2.a;
                bool = Boolean.valueOf(a2.b);
                if (a2 instanceof i.b) {
                    this.h = Long.valueOf(((i.b) a2).f342c);
                }
            }
            Pair pair = new Pair(str, bool);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            if (pair.first != null) {
                int i2 = -1;
                int i3 = 1;
                if (a3 != null) {
                    str3 = a3.b;
                    i2 = a3.f350f.intValue() + 1;
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = UUID.randomUUID().toString();
                }
                if (i2 > 0) {
                    i3 = i2;
                }
                p pVar2 = new p((String) pair.first, str3, (Boolean) pair.second, Long.valueOf(elapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i3), this.h);
                this.f344d.b(pVar2);
                pVar = pVar2;
            }
            if (pVar != null) {
                l = pVar.a;
                this.g = pVar.a();
            }
            String str4 = "Oaid#initOaid oaidModel=" + pVar;
        } finally {
            this.a.unlock();
            b(new f.a(l), g());
        }
    }
}
