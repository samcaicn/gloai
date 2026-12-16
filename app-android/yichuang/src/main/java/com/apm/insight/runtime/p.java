package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.CrashInfoCallback;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.IUploadCallback;
import com.apm.insight.nativecrash.NativeImpl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f860a = false;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f861b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f862c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static c f = new c();
    private static volatile boolean g = false;
    private static boolean h = false;

    public static c a() {
        return f;
    }

    public static void a(long j) {
        NativeImpl.a(j);
    }

    public static synchronized void a(Application application, Context context, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        synchronized (p.class) {
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            long uptimeMillis = SystemClock.uptimeMillis();
            if (f860a) {
                return;
            }
            f860a = true;
            if (context2 == null || application2 == null) {
                throw new IllegalArgumentException("context or Application must be not null.");
            }
            com.apm.insight.g.a(application2, context2);
            if (com.apm.insight.g.u() && (a(application2) || b(application2) || q())) {
                Log.e("apminsight", "Inner npth checked.");
                return;
            }
            if (z || z2) {
                com.apm.insight.g.a a2 = com.apm.insight.g.a.a();
                if (z2) {
                    a2.a(new com.apm.insight.i.b(context2));
                }
                if (z) {
                    a2.b(new com.apm.insight.g.d(context2));
                }
                f861b = true;
            }
            NativeImpl.a();
            if (z3) {
                boolean a3 = NativeImpl.a(context2);
                d = a3;
                if (!a3) {
                    e = true;
                }
            }
            if (z4 && Looper.myLooper() == Looper.getMainLooper()) {
                g = true;
                NativeImpl.h();
            }
            g(z4);
            com.apm.insight.l.q.a((Object) ("Npth.init takes " + (SystemClock.uptimeMillis() - uptimeMillis) + " ms."));
        }
    }

    public static synchronized void a(Context context, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        Application application;
        synchronized (p.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) != null) {
                application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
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
            a(application, context2, z, z2, z3, z4, j);
        }
    }

    public static void a(CrashInfoCallback crashInfoCallback) {
        a().a(crashInfoCallback);
    }

    public static void a(ICrashCallback iCrashCallback, CrashType crashType) {
        a().a((ICrashCallback) ZeusTransformUtils.wrapperContextForParams(iCrashCallback, ICrashCallback.class, "com.byted.broadcast.lite"), crashType);
    }

    public static void a(IOOMCallback iOOMCallback) {
        a().a((IOOMCallback) ZeusTransformUtils.wrapperContextForParams(iOOMCallback, IOOMCallback.class, "com.byted.broadcast.lite"));
    }

    public static void a(IOOMCallback iOOMCallback, CrashType crashType) {
        a().b((IOOMCallback) ZeusTransformUtils.wrapperContextForParams(iOOMCallback, IOOMCallback.class, "com.byted.broadcast.lite"));
    }

    public static void a(com.apm.insight.d dVar) {
        com.apm.insight.g.i().setEncryptImpl((com.apm.insight.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.apm.insight.d.class, "com.byted.broadcast.lite"));
    }

    public static void a(com.apm.insight.k.k kVar) {
        com.apm.insight.k.f.a((com.apm.insight.k.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.apm.insight.k.k.class, "com.byted.broadcast.lite"));
    }

    public static void a(k kVar) {
        l.a((k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite"));
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.apm.insight.d.a.a(str);
    }

    public static void a(String str, com.apm.insight.a.b bVar, com.apm.insight.a.c cVar) {
    }

    public static void a(String str, com.apm.insight.e eVar) {
        q.b().a(new Runnable(str, (com.apm.insight.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.apm.insight.e.class, "com.byted.broadcast.lite")) { // from class: com.apm.insight.runtime.p.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f863a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.apm.insight.e f864b;

            {
                this.f864b = (com.apm.insight.e) ZeusTransformUtils.wrapperContextForParams(r4, com.apm.insight.e.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.apm.insight.l.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    com.apm.insight.b.d.a(this.f863a, this.f864b);
                }
            }
        });
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, IUploadCallback iUploadCallback) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        IUploadCallback iUploadCallback2 = (IUploadCallback) ZeusTransformUtils.wrapperContextForParams(iUploadCallback, IUploadCallback.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.apm.insight.d.a.a(str, map3, map4, iUploadCallback2);
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, IUploadCallback iUploadCallback) {
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        Map map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite");
        IUploadCallback iUploadCallback2 = (IUploadCallback) ZeusTransformUtils.wrapperContextForParams(iUploadCallback, IUploadCallback.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.apm.insight.d.a.a(str, map4, map5, map6, iUploadCallback2);
    }

    @Deprecated
    public static void a(Throwable th) {
        if (com.apm.insight.g.i().isReportErrorEnable()) {
            com.apm.insight.g.a.a(th);
        }
    }

    public static void a(boolean z) {
        com.apm.insight.g.b(z);
    }

    private static boolean a(Context context) {
        try {
            return new File(com.apm.insight.l.o.j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "npth").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void b(long j) {
        NativeImpl.b(j);
    }

    public static void b(ICrashCallback iCrashCallback, CrashType crashType) {
        a().b((ICrashCallback) ZeusTransformUtils.wrapperContextForParams(iCrashCallback, ICrashCallback.class, "com.byted.broadcast.lite"), crashType);
    }

    @Deprecated
    public static void b(String str) {
        if (com.apm.insight.g.i().isReportErrorEnable()) {
            com.apm.insight.g.a.c(str);
        }
    }

    public static void b(boolean z) {
        com.apm.insight.g.c(z);
    }

    public static boolean b() {
        return f861b;
    }

    private static boolean b(Context context) {
        try {
            return new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void c(long j) {
        NativeImpl.c(j);
    }

    public static void c(String str) {
        NativeImpl.b(str);
    }

    public static void c(boolean z) {
        com.apm.insight.g.d(z);
    }

    public static boolean c() {
        return f862c;
    }

    public static void d(boolean z) {
        com.apm.insight.g.e(z);
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        return f860a;
    }

    public static void f() {
        if (!f860a || f861b) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        com.apm.insight.g.a a2 = com.apm.insight.g.a.a();
        a2.a(new com.apm.insight.i.b(context));
        a2.b(new com.apm.insight.g.d(context));
    }

    public static void g() {
        if (f860a) {
            com.apm.insight.b.g.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a();
            f862c = true;
        }
    }

    private static void g(final boolean z) {
        q.b().a(new Runnable() { // from class: com.apm.insight.runtime.p.2
            @Override // java.lang.Runnable
            public void run() {
                if (z && !p.g) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apm.insight.runtime.p.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean unused = p.g = true;
                            NativeImpl.h();
                        }
                    });
                }
                p.h(z);
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h(boolean r4) {
        /*
            android.content.Context r0 = com.apm.insight.g.g()
            java.lang.String r1 = "com.byted.broadcast.lite"
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            com.apm.insight.runtime.a.f.a()
            com.apm.insight.runtime.n.a()
            java.lang.String r2 = "Npth.initAsync-createCallbackThread"
            com.apm.insight.i.a(r2)
            int r2 = com.apm.insight.nativecrash.NativeImpl.b()
            com.apm.insight.i.a()
            com.apm.insight.nativecrash.NativeImpl.c()
            boolean r3 = com.apm.insight.runtime.p.e
            if (r3 == 0) goto L35
            com.apm.insight.c r2 = com.apm.insight.b.a()
            java.lang.String r3 = "NativeLibraryLoad faild"
        L31:
            r2.a(r3)
            goto L3e
        L35:
            if (r2 >= 0) goto L3e
            com.apm.insight.c r2 = com.apm.insight.b.a()
            java.lang.String r3 = "createCallbackThread faild"
            goto L31
        L3e:
            java.lang.String r2 = "Npth.initAsync-NpthDataManager"
            com.apm.insight.i.a(r2)
            com.apm.insight.e.a r2 = com.apm.insight.e.a.a()
            r2.a(r0)
            com.apm.insight.i.a()
            com.apm.insight.b.a()
            java.lang.String r2 = "Npth.initAsync-LaunchScanner"
            com.apm.insight.i.a(r2)
            com.apm.insight.k.l.a(r0)
            com.apm.insight.i.a()
            if (r4 == 0) goto L6e
            java.lang.String r2 = "Npth.initAsync-CrashANRHandler"
            com.apm.insight.i.a(r2)
            com.apm.insight.b.g r2 = com.apm.insight.b.g.a(r0)
            r2.a()
            com.apm.insight.i.a()
            com.apm.insight.runtime.p.f862c = r4
        L6e:
            java.lang.String r2 = "Npth.initAsync-EventUploadQueue"
            com.apm.insight.i.a(r2)
            com.apm.insight.k.i r2 = com.apm.insight.k.i.a()
            r2.b()
            com.apm.insight.i.a()
            java.lang.String r2 = "Npth.initAsync-BlockMonitor"
            com.apm.insight.i.a(r2)
            com.apm.insight.i.a()
            java.lang.String r2 = "Npth.initAsync-OriginExceptionMonitor"
            com.apm.insight.i.a(r2)
            com.apm.insight.i.a()
            com.apm.insight.h.a()
            if (r4 == 0) goto Lc5
            com.apm.insight.nativecrash.NativeImpl.f()
            java.lang.String r4 = "fastbot"
            java.io.File r4 = r0.getExternalFilesDir(r4)     // Catch: java.lang.Throwable -> Lc5
            android.content.Context r0 = com.apm.insight.g.g()     // Catch: java.lang.Throwable -> Lc5
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)     // Catch: java.lang.Throwable -> Lc5
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> Lc5
            boolean r0 = com.apm.insight.l.a.b(r0)     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Lc5
            if (r4 == 0) goto Lc5
            boolean r0 = r4.exists()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Lc5
            java.lang.String r4 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> Lc5
            com.apm.insight.runtime.p$3 r0 = new com.apm.insight.runtime.p$3     // Catch: java.lang.Throwable -> Lc5
            r0.<init>()     // Catch: java.lang.Throwable -> Lc5
            com.apm.insight.b.d.a(r4, r0)     // Catch: java.lang.Throwable -> Lc5
        Lc5:
            com.apm.insight.k.o.d()
            com.apm.insight.nativecrash.NativeImpl.j()
            java.lang.String r4 = "afterNpthInitAsync"
            java.lang.String r0 = "noValue"
            com.apm.insight.runtime.s.a(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.p.h(boolean):void");
    }

    public static boolean h() {
        if (f860a && !d) {
            boolean a2 = NativeImpl.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            d = a2;
            if (!a2) {
                e = true;
            }
        }
        return d;
    }

    public static boolean i() {
        return com.apm.insight.b.c.c();
    }

    public static void j() {
        if (f860a) {
            com.apm.insight.b.g.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b();
            f862c = false;
        }
    }

    public static boolean k() {
        return com.apm.insight.g.a.b() || NativeImpl.d();
    }

    public static boolean l() {
        return com.apm.insight.g.a.c() || NativeImpl.d();
    }

    public static boolean m() {
        return com.apm.insight.g.a.b();
    }

    public static boolean n() {
        return h;
    }

    public static void o() {
        h = true;
    }

    private static boolean q() {
        return false;
    }
}
