package glide.d_.b;

import glide.d_.b.l;
import glide.d_.b.w.o;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    public f() {
        l.b.a();
    }

    public void a(String str) {
        b(str, "EnsureNotReachHere", null);
    }

    public void b(String str, String str2, Map<String, String> map) {
        if (n.z().isEnsureEnable()) {
            l.c.i(Thread.currentThread().getStackTrace(), 5, str, str2, map);
        }
    }

    public void c(String str, Throwable th) {
        o.b(th, str);
    }

    public void d(Throwable th, String str) {
        if (e(th)) {
            l.c.d(th, str, true);
        }
    }

    public boolean e(Throwable th) {
        return n.z().isEnsureEnable() && !glide.d_.b.u.j.b(th);
    }
}
