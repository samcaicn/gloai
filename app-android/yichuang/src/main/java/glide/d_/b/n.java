package glide.d_.b;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.runtime.ConfigManager;
import glide.d_.a.f.a_;
import glide.d_.b.t.g;
import glide.d_.b.t.i;
import glide.d_.b.t.m;
import glide.d_.b.w.e;
import glide.d_.b.w.k;
import glide.d_.b.w.v;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n {
    public static Context a = null;
    public static Application b = null;

    /* renamed from: c, reason: collision with root package name */
    public static long f929c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static String f930d = "default";

    /* renamed from: e, reason: collision with root package name */
    public static boolean f931e;

    /* renamed from: f, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static e f932f;
    public static volatile ConcurrentHashMap<Integer, String> i;
    public static volatile String n;
    public static ConfigManager g = new ConfigManager();
    public static b h = new b();
    public static v j = null;
    public static volatile String k = null;
    public static Object l = new Object();
    public static volatile int m = 0;
    public static int o = 0;
    public static a p = null;
    public static boolean q = true;
    public static boolean r = true;
    public static boolean s = false;
    public static boolean t = true;

    public static long A() {
        return f929c;
    }

    public static String B() {
        return f930d;
    }

    public static int C() {
        return o;
    }

    public static boolean D() {
        return f931e;
    }

    public static String E() {
        Object obj = b().b().get("channel");
        return obj == null ? "unknown" : String.valueOf(obj);
    }

    public static ConcurrentHashMap<Integer, String> F() {
        return i;
    }

    public static int G() {
        return m;
    }

    public static String H() {
        return n;
    }

    public static a I() {
        if (p == null) {
            p = new g();
        }
        return p;
    }

    public static boolean J() {
        return q;
    }

    public static boolean K() {
        return r;
    }

    public static boolean L() {
        return s;
    }

    public static boolean M() {
        return t;
    }

    public static i a(String str, String str2, Map<String, String> map, boolean z) {
        a aVar = p;
        return (aVar == null || (aVar instanceof g)) ? new glide.d_.b.t.l(str, str2, map, z) : new m(str, str2, map, z);
    }

    public static e b() {
        if (f932f == null) {
            f932f = k.a(a);
        }
        return f932f;
    }

    public static String c(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(w());
        sb.append('_');
        sb.append(z ? "oom_" : "normal_");
        sb.append(A());
        sb.append('_');
        sb.append(z2 ? "ignore_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append("G");
        return sb.toString();
    }

    public static void d(int i2) {
        o = i2;
    }

    public static void e(int i2, String str) {
        if (i == null) {
            synchronized (n.class) {
                if (i == null) {
                    i = new ConcurrentHashMap<>();
                }
            }
        }
        i.put(Integer.valueOf(i2), str);
    }

    public static void f(Application application) {
        if (application != null) {
            b = application;
        }
    }

    public static void g(Application application, Context context) {
        if (b == null) {
            f929c = System.currentTimeMillis();
            a = context;
            b = application;
            k = Long.toHexString(new Random().nextLong()) + "G";
        }
    }

    public static void h(Application application, Context context, ICommonParams iCommonParams) {
        g(application, context);
        f932f = new e(a, iCommonParams, b());
    }

    public static synchronized void i(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        Application application;
        synchronized (n.class) {
            if (y() != null) {
                application = y();
            } else if (context instanceof Application) {
                application = (Application) context;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("初始化时传入的Application还未attach, 请在init时传入attachBaseContext的参数, 并在init之前手动调用Npth.setApplication(Application).");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application == null) {
                    throw new IllegalArgumentException("初始化时传入了baseContext, 导致无法获取Application实例, 请在init之前手动调用Npth.setApplication(Application).");
                }
                if (application.getBaseContext() != null) {
                    context = application.getBaseContext();
                }
            }
            h(application, context, iCommonParams);
        }
    }

    public static void j(a aVar) {
        p = aVar;
    }

    public static void k(e eVar) {
        f932f = eVar;
    }

    public static void l(String str) {
        f930d = str;
    }

    public static void m(boolean z) {
        f931e = z;
    }

    public static b n() {
        return h;
    }

    public static void o(int i2, String str) {
        m = i2;
        n = str;
    }

    public static void p(boolean z) {
        q = z;
    }

    public static v q() {
        if (j == null) {
            synchronized (n.class) {
                j = new v(a);
            }
        }
        return j;
    }

    public static void r(boolean z) {
        r = z;
    }

    public static void s(boolean z) {
        s = z;
    }

    public static boolean t() {
        return z().isDebugMode() && E().contains("local_test");
    }

    public static String u() {
        return w() + '_' + Long.toHexString(new Random().nextLong()) + "G";
    }

    public static void v(boolean z) {
        t = z;
    }

    public static String w() {
        if (k == null) {
            synchronized (l) {
                if (k == null) {
                    k = Long.toHexString(new Random().nextLong()) + "U";
                }
            }
        }
        return k;
    }

    public static Context x() {
        return a;
    }

    public static Application y() {
        return b;
    }

    public static ConfigManager z() {
        return g;
    }
}
