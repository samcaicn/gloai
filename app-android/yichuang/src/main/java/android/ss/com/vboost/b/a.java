package android.ss.com.vboost.b;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.FragmentTransaction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: CHRYBoostFramework.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f52a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Class<?> f53b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f54c;
    private static Object d;

    private void b() {
        synchronized (a.class) {
            if (!f52a) {
                try {
                    if (Build.VERSION.SDK_INT == 29) {
                        f53b = android.ss.com.vboost.e.b.a("android.scrollerboostmanager.ScrollerBoostManager");
                        f54c = android.ss.com.vboost.e.b.a(f53b, "listFling", Integer.TYPE);
                    } else if (Build.VERSION.SDK_INT == 28 || Build.VERSION.SDK_INT == 27 || Build.VERSION.SDK_INT == 26) {
                        Class<?> a2 = android.ss.com.vboost.e.b.a("android.iawareperf.UniPerf");
                        f53b = a2;
                        f54c = android.ss.com.vboost.e.b.a(a2, "uniPerfEvent", Integer.TYPE, String.class, int[].class);
                        android.ss.com.vboost.e.c.b("CHRYBoostFramework", "CHRYBoostFramework is loaded.");
                    }
                } catch (Exception e) {
                    android.ss.com.vboost.e.c.d("CHRYBoostFramework", "CHRYBoostFramework() : Exception_1 = " + e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context) {
        b();
        try {
            if (f53b != null) {
                if (Build.VERSION.SDK_INT == 29) {
                    d = android.ss.com.vboost.e.b.a(f53b, "getInstance", new Class[0]).invoke(f53b, new Object[0]);
                    android.ss.com.vboost.e.b.a(f53b, "init", new Class[0]).invoke(d, new Object[0]);
                    f52a = true;
                } else if (Build.VERSION.SDK_INT == 28 || Build.VERSION.SDK_INT == 27 || Build.VERSION.SDK_INT == 26) {
                    d = android.ss.com.vboost.e.b.a(f53b, "getInstance", new Class[0]).invoke(null, new Object[0]);
                    f52a = true;
                }
            }
        } catch (Exception e) {
            android.ss.com.vboost.e.c.d("CHRYBoostFramework", "CHRYBoostFramework() : Exception_2 = " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return f52a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(long j) {
        int i = -1;
        try {
            if (Build.VERSION.SDK_INT == 29) {
                f54c.invoke(d, Integer.valueOf((int) j));
                android.ss.com.vboost.e.c.b("CHRYBoostFramework", "invoke listFling result  for " + j);
            } else if (Build.VERSION.SDK_INT == 28 || Build.VERSION.SDK_INT == 27 || Build.VERSION.SDK_INT == 26) {
                i = ((Integer) ZeusTransformUtils.preCheckCast(f54c.invoke(d, Integer.valueOf(FragmentTransaction.TRANSIT_FRAGMENT_FADE), "canBoost=true|screenOn=1", new int[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
                android.ss.com.vboost.e.c.b("CHRYBoostFramework", "invoke uniPerfEvent result " + i + " for " + j);
            }
        } catch (Throwable th) {
            android.ss.com.vboost.e.c.c("cpuboost boost fail:", th.getMessage());
        }
        return i;
    }
}
