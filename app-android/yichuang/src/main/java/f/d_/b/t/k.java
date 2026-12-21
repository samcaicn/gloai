package f.d_.b.t;

import android.content.Context;
import com.apm.insight.nativecrash.NativeImpl;
import f.d_.b.w.r;
import f.d_.b.w.u;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k implements Runnable {
    public Context a;

    public k(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        b(context, 0);
    }

    public static void b(Context context, int i) {
        r.b().f(new k(context), i);
    }

    public static boolean c() {
        return c.b().s() || !f.d_.b.u.a.i(f.d_.b.n.x());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            f.d_.b.c.g.g();
        } catch (Throwable unused) {
        }
        try {
            if (f.d_.b.u.a.i(this.a)) {
                c.b().k(f.d_.b.u.o.c(this.a));
            } else {
                NativeImpl.B();
            }
            u.b().f(f.d_.b.n.b().d(), f.d_.b.k.b.l());
            if (r.b().a() == null || f.d_.b.l.b() == null) {
            }
        } catch (Throwable th) {
            try {
                f.d_.b.u.p.h(th);
            } finally {
                u.b().f(f.d_.b.n.b().d(), f.d_.b.k.b.l());
                if (r.b().a() != null && f.d_.b.l.b() != null) {
                    f.d_.b.s.d.a(r.b().a(), this.a).b();
                }
            }
        }
    }
}
