package glide.d_.b.w;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashInfoCallback;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.IUploadCallback;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.File;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class q {
    public static boolean a;
    public static boolean b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f1008c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f1009d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f1010e;

    /* renamed from: f, reason: collision with root package name */
    public static d f1011f = new d();
    public static volatile boolean g = false;
    public static boolean h = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ glide.d_.b.j b;

        public a(String str, glide.d_.b.j jVar) {
            this.a = str;
            this.b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (glide.d_.b.u.a.i(glide.d_.b.n.x())) {
                glide.d_.b.c.d.d(this.a, this.b);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b implements Runnable {
        public final /* synthetic */ boolean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class a implements Runnable {
            public a(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean unused = q.g = true;
                NativeImpl.A();
            }
        }

        public b(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a && !q.g) {
                new Handler(Looper.getMainLooper()).post(new a(this));
            }
            q.L(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c implements glide.d_.b.j {
        @Override // glide.d_.b.j
        @Nullable
        public String a(String str, String str2) {
            try {
                if (!str2.startsWith("anr")) {
                    return null;
                }
                return glide.d_.b.u.i.h(str + "/" + str2, "\n");
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static void A(String str) {
        NativeImpl.m(str);
    }

    public static void B(boolean z) {
        glide.d_.b.n.s(z);
    }

    public static boolean C() {
        return f1008c;
    }

    public static void D(boolean z) {
        glide.d_.b.n.v(z);
    }

    public static boolean E() {
        return f1009d;
    }

    public static boolean F() {
        return a;
    }

    public static void H() {
        if (!a || b) {
            return;
        }
        Context x = glide.d_.b.n.x();
        glide.d_.b.m.a c2 = glide.d_.b.m.a.c();
        c2.g(new glide.d_.b.q.b(x));
        c2.n(new glide.d_.b.m.d(x));
    }

    public static void J() {
        if (a) {
            glide.d_.b.c.g.a(glide.d_.b.n.x()).c();
            f1008c = true;
        }
    }

    public static void K(boolean z) {
        r.b().f(new b(z), 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void L(boolean r3) {
        /*
            android.content.Context r0 = glide.d_.b.n.x()
            glide.d_.b.w.a.f.e()
            glide.d_.b.w.o.a()
            java.lang.String r1 = "Npth.initAsync-createCallbackThread"
            glide.d_.b.r.b(r1)
            int r1 = com.apm.insight.nativecrash.NativeImpl.j()
            glide.d_.b.r.a()
            com.apm.insight.nativecrash.NativeImpl.p()
            boolean r2 = glide.d_.b.w.q.f1010e
            if (r2 == 0) goto L27
            glide.d_.b.f r1 = glide.d_.b.d.a()
            java.lang.String r2 = "NativeLibraryLoad faild"
        L23:
            r1.a(r2)
            goto L30
        L27:
            if (r1 >= 0) goto L30
            glide.d_.b.f r1 = glide.d_.b.d.a()
            java.lang.String r2 = "createCallbackThread faild"
            goto L23
        L30:
            java.lang.String r1 = "Npth.initAsync-NpthDataManager"
            glide.d_.b.r.b(r1)
            glide.d_.b.i.b r1 = glide.d_.b.i.b.a()
            r1.b(r0)
            glide.d_.b.r.a()
            glide.d_.b.d.a()
            java.lang.String r1 = "Npth.initAsync-LaunchScanner"
            glide.d_.b.r.b(r1)
            glide.d_.b.t.k.a(r0)
            glide.d_.b.r.a()
            if (r3 == 0) goto L60
            java.lang.String r1 = "Npth.initAsync-CrashANRHandler"
            glide.d_.b.r.b(r1)
            glide.d_.b.c.g r1 = glide.d_.b.c.g.a(r0)
            r1.c()
            glide.d_.b.r.a()
            glide.d_.b.w.q.f1008c = r3
        L60:
            java.lang.String r1 = "Npth.initAsync-EventUploadQueue"
            glide.d_.b.r.b(r1)
            glide.d_.b.t.h r1 = glide.d_.b.t.h.a()
            r1.f()
            glide.d_.b.r.a()
            java.lang.String r1 = "Npth.initAsync-BlockMonitor"
            glide.d_.b.r.b(r1)
            glide.d_.b.r.a()
            java.lang.String r1 = "Npth.initAsync-OriginExceptionMonitor"
            glide.d_.b.r.b(r1)
            glide.d_.b.r.a()
            glide.d_.b.p.a()
            if (r3 == 0) goto Lab
            com.apm.insight.nativecrash.NativeImpl.v()
            java.lang.String r3 = "fastbot"
            java.io.File r3 = r0.getExternalFilesDir(r3)     // Catch: java.lang.Throwable -> Lab
            android.content.Context r0 = glide.d_.b.n.x()     // Catch: java.lang.Throwable -> Lab
            boolean r0 = glide.d_.b.u.a.i(r0)     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto Lab
            if (r3 == 0) goto Lab
            boolean r0 = r3.exists()     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto Lab
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Throwable -> Lab
            glide.d_.b.w.q$c r0 = new glide.d_.b.w.q$c     // Catch: java.lang.Throwable -> Lab
            r0.<init>()     // Catch: java.lang.Throwable -> Lab
            glide.d_.b.c.d.d(r3, r0)     // Catch: java.lang.Throwable -> Lab
        Lab:
            glide.d_.b.t.n.g()
            com.apm.insight.nativecrash.NativeImpl.D()
            java.lang.String r3 = "afterNpthInitAsync"
            java.lang.String r0 = "noValue"
            glide.d_.b.w.t.d(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.b.w.q.L(boolean):void");
    }

    public static boolean M() {
        if (a && !f1009d) {
            boolean i = NativeImpl.i(glide.d_.b.n.x());
            f1009d = i;
            if (!i) {
                f1010e = true;
            }
        }
        return f1009d;
    }

    public static boolean N() {
        return glide.d_.b.c.c.g();
    }

    public static void O() {
        if (a) {
            glide.d_.b.c.g.a(glide.d_.b.n.x()).d();
            f1008c = false;
        }
    }

    public static boolean P() {
        return glide.d_.b.m.a.o() || NativeImpl.s();
    }

    public static boolean Q() {
        return glide.d_.b.m.a.v() || NativeImpl.s();
    }

    public static boolean R() {
        return glide.d_.b.m.a.o();
    }

    public static boolean S() {
        return h;
    }

    public static void T() {
        h = true;
    }

    public static boolean V() {
        return false;
    }

    public static d a() {
        return f1011f;
    }

    public static void b(long j) {
        NativeImpl.d(j);
    }

    public static synchronized void c(@NonNull Application application, @NonNull Context context, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        synchronized (q.class) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (a) {
                return;
            }
            a = true;
            if (context == null || application == null) {
                throw new IllegalArgumentException("context or Application must be not null.");
            }
            glide.d_.b.n.g(application, context);
            if (glide.d_.b.n.L() && (s(application) || y(application) || V())) {
                Log.e("apminsight", "Inner npth checked.");
                return;
            }
            if (z || z2) {
                glide.d_.b.m.a c2 = glide.d_.b.m.a.c();
                if (z2) {
                    c2.g(new glide.d_.b.q.b(context));
                }
                if (z) {
                    c2.n(new glide.d_.b.m.d(context));
                }
                b = true;
            }
            NativeImpl.h();
            if (z3) {
                boolean i = NativeImpl.i(context);
                f1009d = i;
                if (!i) {
                    f1010e = true;
                }
            }
            if (z4 && Looper.myLooper() == Looper.getMainLooper()) {
                g = true;
                NativeImpl.A();
            }
            K(z4);
            glide.d_.b.u.p.a("Npth.init takes " + (SystemClock.uptimeMillis() - uptimeMillis) + " ms.");
        }
    }

    public static synchronized void d(@NonNull Context context, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        Application application;
        synchronized (q.class) {
            if (glide.d_.b.n.y() != null) {
                application = glide.d_.b.n.y();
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
            c(application, context, z, z2, z3, z4, j);
        }
    }

    public static void e(CrashInfoCallback crashInfoCallback) {
        a().b(crashInfoCallback);
    }

    public static void f(ICrashCallback iCrashCallback, CrashType crashType) {
        a().c(iCrashCallback, crashType);
    }

    public static void g(IOOMCallback iOOMCallback) {
        a().d(iOOMCallback);
    }

    public static void h(IOOMCallback iOOMCallback, CrashType crashType) {
        a().g(iOOMCallback);
    }

    public static void i(@NonNull glide.d_.b.h hVar) {
        glide.d_.b.n.z().setEncryptImpl(hVar);
    }

    public static void j(glide.d_.b.t.j jVar) {
        com.apm.insight.k.f.i(jVar);
    }

    public static void k(l lVar) {
        m.b(lVar);
    }

    public static void l(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        glide.d_.b.g.a.a(str);
    }

    public static void m(String str, glide.d_.b.a.b bVar, glide.d_.b.a.c cVar) {
    }

    public static void n(String str, glide.d_.b.j jVar) {
        r.b().e(new a(str, jVar));
    }

    public static void o(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable IUploadCallback iUploadCallback) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        glide.d_.b.g.a.b(str, map, map2, iUploadCallback);
    }

    public static void p(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable IUploadCallback iUploadCallback) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        glide.d_.b.g.a.c(str, map, map2, map3, iUploadCallback);
    }

    @Deprecated
    public static void q(@NonNull Throwable th) {
        if (glide.d_.b.n.z().isReportErrorEnable()) {
            glide.d_.b.m.a.k(th);
        }
    }

    public static void r(boolean z) {
        glide.d_.b.n.p(z);
    }

    public static boolean s(Context context) {
        try {
            return new File(glide.d_.b.u.n.H(context), "npth").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void t(long j) {
        NativeImpl.l(j);
    }

    public static void u(ICrashCallback iCrashCallback, CrashType crashType) {
        a().f(iCrashCallback, crashType);
    }

    @Deprecated
    public static void v(String str) {
        if (glide.d_.b.n.z().isReportErrorEnable()) {
            glide.d_.b.m.a.t(str);
        }
    }

    public static void w(boolean z) {
        glide.d_.b.n.r(z);
    }

    public static boolean x() {
        return b;
    }

    public static boolean y(Context context) {
        try {
            return new File(context.getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void z(long j) {
        NativeImpl.q(j);
    }
}
