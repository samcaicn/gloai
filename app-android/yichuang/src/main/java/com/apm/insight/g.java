package com.apm.insight;

import android.app.Application;
import android.content.Context;
import androidx.core.os.EnvironmentCompat;
import com.apm.applog.network.INetworkClient;
import com.apm.insight.k.j;
import com.apm.insight.k.m;
import com.apm.insight.k.n;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static Context f626a = null;

    /* renamed from: b, reason: collision with root package name */
    private static Application f627b = null;

    /* renamed from: c, reason: collision with root package name */
    private static long f628c = 0;
    private static String d = "default";
    private static boolean e = false;
    private static com.apm.insight.runtime.d f;
    private static volatile ConcurrentHashMap<Integer, String> i;
    private static volatile String n;
    private static ConfigManager g = new ConfigManager();
    private static a h = new a();
    private static u j = null;
    private static volatile String k = null;
    private static Object l = new Object();
    private static volatile int m = 0;
    private static int o = 0;
    private static INetworkClient p = null;
    private static boolean q = true;
    private static boolean r = true;
    private static boolean s = false;
    private static boolean t = true;

    public static j a(String str, String str2, Map<String, String> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        INetworkClient iNetworkClient = p;
        return (iNetworkClient == null || ZeusTransformUtils.instanceOf(iNetworkClient, com.apm.insight.k.h.class)) ? new m(str, str2, map2, z) : new n(str, str2, map2, z);
    }

    public static com.apm.insight.runtime.d a() {
        if (f == null) {
            f = com.apm.insight.runtime.j.a(f626a);
        }
        return f;
    }

    public static String a(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(f());
        sb.append('_');
        sb.append(z ? "oom_" : "normal_");
        sb.append(j());
        sb.append('_');
        sb.append(z2 ? "ignore_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append("G");
        return sb.toString();
    }

    public static void a(int i2) {
        o = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i2, String str) {
        if (i == null) {
            synchronized (g.class) {
                if (i == null) {
                    i = new ConcurrentHashMap<>();
                }
            }
        }
        i.put(Integer.valueOf(i2), str);
    }

    public static void a(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        if (application2 != null) {
            f627b = application2;
        }
    }

    public static void a(Application application, Context context) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f627b == null) {
            f628c = System.currentTimeMillis();
            f626a = context2;
            f627b = application2;
            k = Long.toHexString(new Random().nextLong()) + "G";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Application application, Context context, ICommonParams iCommonParams) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICommonParams iCommonParams2 = (ICommonParams) ZeusTransformUtils.wrapperContextForParams(iCommonParams, ICommonParams.class, "com.byted.broadcast.lite");
        a(application2, context2);
        f = new com.apm.insight.runtime.d(f626a, iCommonParams2, a());
    }

    public static synchronized void a(Context context, ICommonParams iCommonParams) {
        Application application;
        synchronized (g.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ICommonParams iCommonParams2 = (ICommonParams) ZeusTransformUtils.wrapperContextForParams(iCommonParams, ICommonParams.class, "com.byted.broadcast.lite");
            if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) != null) {
                application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            } else if (ZeusTransformUtils.instanceOf(context2, Application.class)) {
                application = (Application) ZeusTransformUtils.preCheckCast(context2, Application.class, "com.byted.broadcast.lite");
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                    throw new IllegalArgumentException("初始化时传入的Application还未attach, 请在init时传入attachBaseContext的参数, 并在init之前手动调用Npth.setApplication(Application).");
                }
            } else {
                application = (Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
                if (application == null) {
                    throw new IllegalArgumentException("初始化时传入了baseContext, 导致无法获取Application实例, 请在init之前手动调用Npth.setApplication(Application).");
                }
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                }
            }
            a(application, context2, iCommonParams2);
        }
    }

    public static void a(INetworkClient iNetworkClient) {
        p = (INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite");
    }

    public static void a(com.apm.insight.runtime.d dVar) {
        f = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        d = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(boolean z) {
        e = z;
    }

    public static a b() {
        return h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(int i2, String str) {
        m = i2;
        n = str;
    }

    public static void b(boolean z) {
        q = z;
    }

    public static u c() {
        if (j == null) {
            synchronized (g.class) {
                j = new u(f626a);
            }
        }
        return j;
    }

    public static void c(boolean z) {
        r = z;
    }

    public static void d(boolean z) {
        s = z;
    }

    public static boolean d() {
        return i().isDebugMode() && n().contains("local_test");
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + "G";
    }

    public static void e(boolean z) {
        t = z;
    }

    public static String f() {
        if (k == null) {
            synchronized (l) {
                if (k == null) {
                    k = Long.toHexString(new Random().nextLong()) + "U";
                }
            }
        }
        return k;
    }

    public static Context g() {
        return f626a;
    }

    public static Application h() {
        return f627b;
    }

    public static ConfigManager i() {
        return g;
    }

    public static long j() {
        return f628c;
    }

    public static String k() {
        return d;
    }

    public static int l() {
        return o;
    }

    public static boolean m() {
        return e;
    }

    public static String n() {
        Object obj = a().a().get("channel");
        return obj == null ? EnvironmentCompat.MEDIA_UNKNOWN : String.valueOf(obj);
    }

    public static ConcurrentHashMap<Integer, String> o() {
        return i;
    }

    public static int p() {
        return m;
    }

    public static String q() {
        return n;
    }

    public static INetworkClient r() {
        if (p == null) {
            p = new com.apm.insight.k.h();
        }
        return p;
    }

    public static boolean s() {
        return q;
    }

    public static boolean t() {
        return r;
    }

    public static boolean u() {
        return s;
    }

    public static boolean v() {
        return t;
    }
}
