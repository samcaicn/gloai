package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.Executor;
import org.chromium.base.MemoryPressureListener;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1809rd {
    public static int M;
    public static boolean N;
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public C0911dd I;

    /* renamed from: J, reason: collision with root package name */
    public C1040fd f7J;
    public String K;
    public boolean L;
    public final Object a = new Object();
    public final Handler b = new Handler();
    public final ExecutorC1235id c = new Executor() { // from class: WV.id
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C1809rd.this.b.post(runnable);
        }
    };
    public final ComponentName d;
    public final Bundle e;
    public final boolean f;
    public C0521Uc g;
    public C1682pd h;
    public C2321zd i;
    public C2321zd j;
    public InterfaceC1056ft k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public final C1298jd q;
    public final C1426ld r;
    public final String s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public ServiceConnectionC0418Qd w;
    public ServiceConnectionC0418Qd x;
    public ServiceConnectionC0418Qd y;
    public ServiceConnectionC0418Qd z;

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.id] */
    public C1809rd(Context context, ComponentName componentName, ComponentName componentName2, boolean z, boolean z2, Bundle bundle, String str, boolean z3, boolean z4) {
        this.d = componentName2;
        this.e = bundle;
        bundle.putBoolean("org.chromium.base.process_launcher.extra.bind_to_caller", z);
        bundle.putString("org.chromium.base.process_launcher.extra.browser_package_name", AbstractC0468Sb.a.e);
        this.f = z;
        this.s = str;
        this.t = z3;
        this.u = z4;
        this.v = z2;
        this.q = new C1298jd(this, context);
        this.r = new C1426ld(this);
        if (N && !z3 && componentName2 != null) {
            componentName = componentName2;
        }
        c(componentName);
    }

    public static String e() {
        ClassLoader classLoader = C1809rd.class.getClassLoader();
        return classLoader.toString() + classLoader.hashCode();
    }

    public final boolean a(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean b = b(z);
        boolean z5 = N;
        boolean z6 = this.t;
        if (z5 && !z6) {
            z2 = true;
        } else {
            z2 = false;
        }
        ComponentName componentName = this.d;
        if (z2 && componentName != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((!z5 || z6) && componentName != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!b && !z3 && z4) {
            i();
            b = b(z);
            z4 = false;
            z3 = true;
        }
        if (b && !z3 && z4) {
            this.b.postDelayed(new RunnableC1170hd(0, this), 10000L);
            if (this.u) {
                AbstractC1663pK.h(0, 4, "Android.ChildProcessConectionEventCounts");
                return b;
            }
            AbstractC1663pK.h(1, 4, "Android.ChildProcessConectionEventCounts");
        }
        return b;
    }

    public final boolean b(boolean z) {
        boolean a;
        if (z) {
            a = this.w.a();
            if (a) {
                this.A++;
            }
        } else {
            a = this.x.a();
            if (a) {
                this.B++;
            }
        }
        if (a) {
            this.z.a();
            l();
        }
        return a;
    }

    public final void c(ComponentName componentName) {
        int i;
        Intent intent = new Intent();
        intent.setComponent(componentName);
        Bundle bundle = this.e;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (this.v) {
            i = Integer.MIN_VALUE;
        } else {
            i = 0;
        }
        C1298jd c1298jd = this.q;
        C1426ld c1426ld = this.r;
        String str = this.s;
        this.x = c1298jd.a(intent, i | 1, c1426ld, str);
        this.y = c1298jd.a(intent, i | 257, c1426ld, str);
        this.w = c1298jd.a(intent, i | 65, c1426ld, str);
        this.z = c1298jd.a(intent, i | 33, c1426ld, str);
    }

    public final void d() {
        try {
            TraceEvent.a("ChildProcessConnection.doConnectionSetup", null);
            BinderC1618od binderC1618od = new BinderC1618od(this);
            try {
                InterfaceC1056ft interfaceC1056ft = this.k;
                C1682pd c1682pd = this.h;
                interfaceC1056ft.u(c1682pd.a, binderC1618od, c1682pd.b, c1682pd.c);
            } catch (RemoteException e) {
                Log.e("cr_ChildProcessConn", "Failed to setup connection.", e);
            }
            this.h = null;
        } finally {
            TraceEvent.b("ChildProcessConnection.doConnectionSetup");
        }
    }

    public final boolean f() {
        if (this.k != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        if (java.util.Arrays.equals(r2.sharedLibraryFiles, r10.sharedLibraryFiles) != false) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Object, WV.fd] */
    /* JADX WARN: Type inference failed for: r10v18, types: [WV.dd] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, WV.et] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(android.os.IBinder r10) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1809rd.g(android.os.IBinder):void");
    }

    public final void h() {
        String str;
        String str2;
        String str3;
        String str4;
        if (!this.n) {
            this.n = true;
            int i = this.o;
            StringBuilder sb = new StringBuilder("bindings:");
            if (!this.z.h) {
                str = " ";
            } else {
                str = "W";
            }
            sb.append(str);
            if (!this.x.h) {
                str2 = " ";
            } else {
                str2 = "V";
            }
            sb.append(str2);
            ServiceConnectionC0418Qd serviceConnectionC0418Qd = this.y;
            if (serviceConnectionC0418Qd == null || !serviceConnectionC0418Qd.h) {
                str3 = " ";
            } else {
                str3 = "N";
            }
            sb.append(str3);
            if (!this.w.h) {
                str4 = " ";
            } else {
                str4 = "S";
            }
            sb.append(str4);
            Log.w("cr_ChildProcessConn", "onServiceDisconnected (crash or killed by oom): pid=" + i + " " + sb.toString());
            k();
            C0521Uc c0521Uc = this.g;
            if (c0521Uc != null) {
                this.g = null;
                c0521Uc.b(this);
            }
            C2321zd c2321zd = this.i;
            if (c2321zd != null) {
                c2321zd.d();
                this.i = null;
            }
        }
    }

    public final void i() {
        StringBuilder sb = new StringBuilder("Fallback to ");
        ComponentName componentName = this.d;
        sb.append(componentName);
        Log.w("cr_ChildProcessConn", sb.toString());
        ServiceConnectionC0418Qd serviceConnectionC0418Qd = this.w;
        serviceConnectionC0418Qd.f = null;
        serviceConnectionC0418Qd.b();
        ServiceConnectionC0418Qd serviceConnectionC0418Qd2 = this.x;
        serviceConnectionC0418Qd2.f = null;
        serviceConnectionC0418Qd2.b();
        ServiceConnectionC0418Qd serviceConnectionC0418Qd3 = this.y;
        if (serviceConnectionC0418Qd3 != null) {
            serviceConnectionC0418Qd3.f = null;
            serviceConnectionC0418Qd3.b();
        }
        ServiceConnectionC0418Qd serviceConnectionC0418Qd4 = this.z;
        serviceConnectionC0418Qd4.f = null;
        serviceConnectionC0418Qd4.b();
        c(componentName);
    }

    public final void j(boolean z, C0521Uc c0521Uc) {
        try {
            TraceEvent.a("ChildProcessConnection.start", null);
            this.g = c0521Uc;
            if (!a(z)) {
                Log.e("cr_ChildProcessConn", "Failed to establish the service connection.");
                C0521Uc c0521Uc2 = this.g;
                if (c0521Uc2 != null) {
                    this.g = null;
                    c0521Uc2.b(this);
                }
            }
        } finally {
            TraceEvent.b("ChildProcessConnection.start");
        }
    }

    public final void k() {
        this.k = null;
        this.h = null;
        this.E = true;
        this.w.b();
        this.z.b();
        ServiceConnectionC0418Qd serviceConnectionC0418Qd = this.y;
        if (serviceConnectionC0418Qd != null) {
            serviceConnectionC0418Qd.b();
        }
        this.x.b();
        l();
        C0911dd c0911dd = this.I;
        if (c0911dd != null) {
            ThreadUtils.d(new RunnableC0975ed(c0911dd, 1));
            this.I = null;
        }
        C1040fd c1040fd = this.f7J;
        if (c1040fd != null) {
            MemoryPressureListener.b.c(c1040fd);
            this.f7J = null;
        }
    }

    public final void l() {
        int i;
        if (this.E) {
            i = 0;
        } else if (this.w.h) {
            i = 4;
        } else if (this.x.h) {
            i = 3;
        } else {
            ServiceConnectionC0418Qd serviceConnectionC0418Qd = this.y;
            if (serviceConnectionC0418Qd != null && serviceConnectionC0418Qd.h) {
                i = 2;
            } else {
                i = 1;
            }
        }
        synchronized (this.a) {
            try {
                this.F = i;
                if (!this.E) {
                    this.G = i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(int i, int i2) {
        if (this.C != i || this.D != i2) {
            this.C = i;
            this.D = i2;
            if (f()) {
                ServiceConnectionC0418Qd serviceConnectionC0418Qd = this.z;
                if (serviceConnectionC0418Qd.h) {
                    try {
                        serviceConnectionC0418Qd.a.updateServiceGroup(serviceConnectionC0418Qd, i, i2);
                        Handler handler = serviceConnectionC0418Qd.d;
                        Intent intent = serviceConnectionC0418Qd.b;
                        int i3 = serviceConnectionC0418Qd.c;
                        Context context = serviceConnectionC0418Qd.a;
                        String str = serviceConnectionC0418Qd.g;
                        if (str != null) {
                            context.bindIsolatedService(intent, i3, str, serviceConnectionC0418Qd.e, serviceConnectionC0418Qd);
                            return;
                        }
                        try {
                            AbstractC1935tb.a(context, intent, serviceConnectionC0418Qd, i3, handler);
                        } catch (ReflectiveOperationException e) {
                            try {
                                context.bindService(intent, serviceConnectionC0418Qd, i3);
                            } catch (RuntimeException e2) {
                                throw new RuntimeException(e2.getMessage(), e);
                            }
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
        }
    }
}
