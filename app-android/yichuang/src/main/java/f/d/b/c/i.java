package f.d.b.c;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i {
    public static volatile boolean a;
    public static Printer b;

    /* renamed from: d, reason: collision with root package name */
    public static e f891d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile b f892e;

    /* renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArrayList<e> f890c = new CopyOnWriteArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f893f = false;
    public static long g = 0;
    public static int h = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Printer {
        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            boolean z = false;
            if (str.charAt(0) == '>') {
                z = true;
            } else if (str.charAt(0) != '<') {
                return;
            }
            i.c(z, str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        void a(long j);
    }

    public static void a() {
        if (a) {
            return;
        }
        a = true;
        b = new a();
        j.a();
        j.b(b);
    }

    public static void b(e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f890c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void c(boolean z, String str) {
        e eVar;
        e eVar2;
        long nanoTime = System.nanoTime();
        e.b = nanoTime / 1000000;
        e.f864c = SystemClock.currentThreadTimeMillis();
        if (z && (eVar2 = f891d) != null && eVar2.b()) {
            f891d.a(str);
        }
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f890c;
        for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
            e eVar3 = copyOnWriteArrayList.get(i);
            if (eVar3 != null && eVar3.b()) {
                boolean z2 = eVar3.a;
                if (z) {
                    if (!z2) {
                        eVar3.a(str);
                    }
                } else if (z2) {
                    eVar3.c(str);
                }
            } else if (!z && eVar3.a) {
                eVar3.c(BuildConfig.FLAVOR);
            }
        }
        if (!z && (eVar = f891d) != null && eVar.b()) {
            f891d.c(BuildConfig.FLAVOR);
        }
        if (f893f) {
            g += System.nanoTime() - nanoTime;
            int i2 = h;
            h = i2 + 1;
            if (i2 >= 1000) {
                if (f892e != null) {
                    f892e.a(g);
                }
                h = 0;
                g = 0L;
                f893f = false;
            }
        }
    }
}
