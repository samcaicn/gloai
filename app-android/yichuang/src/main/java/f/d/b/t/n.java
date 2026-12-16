package f.d.b.t;

import android.util.Log;
import androidx.annotation.NonNull;
import f.d.b.w.q;
import f.d.b.w.r;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {
    public static File a;
    public static volatile boolean b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f962c;

    /* renamed from: d, reason: collision with root package name */
    public static Map<String, String> f963d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            n.f();
            if (n.d(false)) {
                f.d.b.t.a.a();
            }
        }
    }

    public static void a(String str) {
        if (f963d == null) {
            f963d = new HashMap();
        }
        f963d.put(str, String.valueOf(System.currentTimeMillis()));
    }

    public static void b(boolean z, JSONArray jSONArray) {
        try {
            f.d.b.u.i.m(new File(f.d.b.u.n.H(f.d.b.n.x()), "apminsight/configCrash/configFile"), jSONArray, false);
        } catch (IOException unused) {
        }
        try {
            f.d.b.u.i.l(j(), f963d);
        } catch (Throwable unused2) {
        }
    }

    public static boolean c() {
        return b;
    }

    public static boolean d(boolean z) {
        File j = j();
        try {
            Map<String, String> map = f963d;
            if (map == null) {
                map = f.d.b.u.i.F(j);
            }
            f963d = map;
            if (map == null) {
                f963d = new HashMap();
                return true;
            }
            if (map.size() < f.d.b.k.b.n()) {
                return true;
            }
            Iterator<String> it = f.d.b.k.b.o().iterator();
            while (it.hasNext()) {
                if (!f963d.containsKey(it.next())) {
                    return true;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = false;
            for (Map.Entry<String, String> entry : f963d.entrySet()) {
                try {
                    long longValue = Long.decode(entry.getValue()).longValue();
                    if (f.d.b.w.f.f(entry.getKey())) {
                        if (currentTimeMillis - longValue > f.d.b.w.f.k(entry.getKey())) {
                            z2 = true;
                        }
                    }
                } catch (Throwable th) {
                    f.d.b.u.p.f(th);
                }
            }
            f.d.b.u.p.a(z2 ? "config should be updated" : "config should not be updated");
            return z2;
        } catch (Throwable th2) {
            Log.e("npth", "err", th2);
            return true;
        }
    }

    public static boolean e() {
        return f962c;
    }

    public static void f() {
        try {
            if (!b && q.F()) {
                f962c = true;
                File file = new File(f.d.b.u.n.H(f.d.b.n.x()), "apminsight/configCrash/configFile");
                if (file.exists()) {
                    f.d.b.w.b.f(new JSONArray(f.d.b.u.i.z(file)), false);
                    b = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void g() {
        f();
        if (d(false)) {
            f.d.b.t.a.a();
        }
    }

    public static void h() {
        r.b().e(new a());
    }

    public static void i() {
        Map<String, String> map = f963d;
        if (map != null) {
            map.clear();
        }
    }

    @NonNull
    public static File j() {
        if (a == null) {
            a = new File(f.d.b.u.n.H(f.d.b.n.x()), "apminsight/configCrash/configInvalid");
        }
        return a;
    }
}
