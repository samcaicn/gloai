package f.d.b.c;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j {
    public static int a = 5;
    public static b b;

    /* renamed from: c, reason: collision with root package name */
    public static a f894c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f895d;

    /* renamed from: e, reason: collision with root package name */
    public static Printer f896e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        void a(long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b implements Printer {
        public List<Printer> a = new ArrayList();
        public List<Printer> b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public List<Printer> f897c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        public boolean f898d = false;

        /* renamed from: e, reason: collision with root package name */
        public boolean f899e = false;

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long currentTimeMillis = j.f894c != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.f899e) {
                for (Printer printer : this.f897c) {
                    if (!this.a.contains(printer)) {
                        this.a.add(printer);
                    }
                }
                this.f897c.clear();
                this.f899e = false;
            }
            if (this.a.size() > j.a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.f898d) {
                for (Printer printer3 : this.b) {
                    this.a.remove(printer3);
                    this.f897c.remove(printer3);
                }
                this.b.clear();
                this.f898d = false;
            }
            if (j.f894c == null || currentTimeMillis <= 0) {
                return;
            }
            j.f894c.a(System.currentTimeMillis() - currentTimeMillis);
        }
    }

    public static void a() {
        if (f895d) {
            return;
        }
        f895d = true;
        b = new b();
        Printer e2 = e();
        f896e = e2;
        if (e2 != null) {
            b.a.add(e2);
        }
        Looper.getMainLooper().setMessageLogging(b);
    }

    public static void b(Printer printer) {
        if (printer == null || b.f897c.contains(printer)) {
            return;
        }
        b.f897c.add(printer);
        b.f899e = true;
    }

    public static Printer e() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }
}
