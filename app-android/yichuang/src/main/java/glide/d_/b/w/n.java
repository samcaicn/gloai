package glide.d_.b.w;

import android.os.SystemClock;
import android.util.Printer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {

    /* renamed from: d, reason: collision with root package name */
    public static Printer f1002d;

    /* renamed from: e, reason: collision with root package name */
    public static n f1003e;

    /* renamed from: f, reason: collision with root package name */
    public static final Printer f1004f = new a();
    public long a = -1;
    public final List<Printer> b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final List<Printer> f1005c = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Printer {
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.charAt(0) == '>') {
                n.a().b(str);
            } else if (str.charAt(0) == '<') {
                n.a().d(str);
            }
            if (n.f1002d == null || n.f1002d == n.f1004f) {
                return;
            }
            n.f1002d.println(str);
        }
    }

    public static n a() {
        if (f1003e == null) {
            synchronized (n.class) {
                if (f1003e == null) {
                    f1003e = new n();
                }
            }
        }
        return f1003e;
    }

    public static void c(List<? extends Printer> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Printer printer = list.get(i);
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th) {
            glide.d_.b.u.p.f(th);
        }
    }

    public void b(String str) {
        glide.d_.b.c.f.a(false);
        this.a = -1L;
        try {
            c(this.b, str);
        } catch (Exception e2) {
            glide.d_.b.u.p.f(e2);
        }
    }

    public void d(String str) {
        this.a = SystemClock.uptimeMillis();
        try {
            c(this.f1005c, str);
        } catch (Exception e2) {
            glide.d_.b.u.p.h(e2);
        }
    }

    public boolean e() {
        return this.a != -1 && SystemClock.uptimeMillis() - this.a > 5000;
    }
}
