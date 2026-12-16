package f.d.b.c;

import android.os.SystemClock;
import f.d.b.w.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    public static long f859d;
    public final b a;
    public boolean b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f860c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.b) {
                return;
            }
            c.this.a.t();
            long unused = c.f859d = SystemClock.uptimeMillis();
            f.b();
            r.b().f(c.this.f860c, 500L);
            f.d.b.w.c.c(c.f859d);
        }
    }

    public c(b bVar) {
        a aVar = new a();
        this.f860c = aVar;
        this.a = bVar;
        r.b().f(aVar, 5000L);
    }

    public static boolean g() {
        return SystemClock.uptimeMillis() - f859d <= 15000;
    }

    public void b() {
        if (this.b) {
            return;
        }
        r.b().f(this.f860c, 5000L);
    }

    public void e() {
        this.b = true;
    }
}
