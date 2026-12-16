package WV;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.io, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1245io {
    public final C1917tJ a;
    public final ExecutorService b;

    public C1245io(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String b;
        C1917tJ c1917tJ;
        C1629oo c1629oo = new C1629oo(context);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
        Context context2 = c1629oo.a;
        Account account = AbstractC1836s2.b;
        C0021Av j = AbstractC0125Ev.j();
        if (context2 != null) {
            z = true;
        } else {
            z = false;
        }
        HI.a(z, "Context cannot be null", new Object[0]);
        String packageName = context2.getPackageName();
        HI.a(AbstractC1836s2.a.matcher("app_doctor").matches(), "Module must match [a-z]+(_[a-z]+)*: %s", "app_doctor");
        HI.a(!AbstractC1836s2.c.contains("app_doctor"), "Module name is reserved and cannot be used: %s", "app_doctor");
        Account account2 = AbstractC1578o0.a;
        if (account.type.indexOf(58) == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        HI.a(z2, "Account type contains ':'.", new Object[0]);
        if (account.type.indexOf(47) == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        HI.a(z3, "Account type contains '/'.", new Object[0]);
        if (account.name.indexOf(47) == -1) {
            z4 = true;
        } else {
            z4 = false;
        }
        HI.a(z4, "Account name contains '/'.", new Object[0]);
        if (AbstractC1578o0.a.equals(account)) {
            b = "shared";
        } else {
            b = AbstractC1960u.b(account.type, ":", account.name);
        }
        Uri build = new Uri.Builder().scheme("android").authority(packageName).path(AbstractC1915tH.a("/files/app_doctor/", b, "/AppDoctor.pb")).encodedFragment(AbstractC2343zz.a(j.e())).build();
        byte b2 = (byte) (((byte) 2) | 1);
        if (build != null) {
            C1051fo c1051fo = C1051fo.f;
            if (c1051fo != null) {
                LK lk = LK.e;
                if (b2 == 3) {
                    C2159x5 c2159x5 = new C2159x5(build, c1051fo, lk);
                    C2045vJ c2045vJ = c1629oo.b;
                    synchronized (c2045vJ) {
                        try {
                            c1917tJ = (C1917tJ) c2045vJ.a.get(build);
                            if (c1917tJ == null) {
                                c1917tJ = c2045vJ.b(c2159x5);
                                c2045vJ.a.put(build, c1917tJ);
                                c2045vJ.b.put(build, c2159x5);
                            } else {
                                C2045vJ.a(c2159x5, (C2159x5) c2045vJ.b.get(build));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    this.a = c1917tJ;
                    this.b = unconfigurableExecutorService;
                    return;
                }
                StringBuilder sb = new StringBuilder();
                if ((b2 & 1) == 0) {
                    sb.append(" useGeneratedExtensionRegistry");
                }
                if ((b2 & 2) == 0) {
                    sb.append(" enableTracing");
                }
                throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb)));
            }
            throw new NullPointerException("Null schema");
        }
        throw new NullPointerException("Null uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [WV.G, com.google.common.util.concurrent.p, WV.H, java.lang.Runnable] */
    public final G a() {
        InterfaceFutureC1704pz interfaceFutureC1704pz;
        C1917tJ c1917tJ = this.a;
        C0335My c0335My = c1917tJ.i;
        c0335My.b();
        AbstractC1772r2.a.a();
        QG qg = c1917tJ.g;
        boolean isDone = qg.f.isDone();
        Executor executor = EnumC0295Lj.a;
        if (isDone) {
            interfaceFutureC1704pz = c1917tJ.c.a();
        } else {
            RunnableC1285jQ a = c0335My.a("Get " + c1917tJ.a);
            try {
                F d = AbstractC0587Wq.d(qg.a(), VV.b(new B10(1, c1917tJ)), executor);
                a.a(d);
                a.close();
                interfaceFutureC1704pz = d;
            } catch (Throwable th) {
                try {
                    a.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
        c1917tJ.d.getClass();
        AbstractC0587Wq.c(c1917tJ.b);
        InterfaceFutureC1704pz c = AbstractC0587Wq.c(interfaceFutureC1704pz);
        Object obj = new Object();
        int i = H.g;
        ?? h = new H(c, obj);
        Executor executor2 = this.b;
        if (executor2 != executor) {
            executor2 = new XD(executor2, h);
        }
        c.a(h, executor2);
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [WV.G, WV.H, java.lang.Runnable, com.google.common.util.concurrent.m] */
    public final G b(C0793bo c0793bo) {
        C1181ho c1181ho = new C1181ho(c0793bo);
        final ExecutorService executorService = this.b;
        final C1917tJ c1917tJ = this.a;
        c1917tJ.getClass();
        final UV b = VV.b(new B10(2, c1181ho));
        NF nf = c1917tJ.d;
        C0608Xl c0608Xl = c1917tJ.e;
        AbstractC1772r2.a.a();
        RunnableC1285jQ a = c1917tJ.i.a("Update " + c1917tJ.a);
        try {
            final com.google.common.util.concurrent.m a2 = c1917tJ.g.a();
            InterfaceC0876d4 interfaceC0876d4 = new InterfaceC0876d4() { // from class: WV.C10
                @Override // WV.InterfaceC0876d4
                public final InterfaceFutureC1704pz call() {
                    return com.google.common.util.concurrent.m.this;
                }
            };
            EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
            c0608Xl.a(interfaceC0876d4, enumC0295Lj);
            InterfaceFutureC1704pz a3 = c0608Xl.a(VV.a(new InterfaceC0876d4() { // from class: WV.D10
                @Override // WV.InterfaceC0876d4
                public final InterfaceFutureC1704pz call() {
                    final C1917tJ c1917tJ2 = C1917tJ.this;
                    c1917tJ2.getClass();
                    final UV uv = b;
                    final ExecutorService executorService2 = executorService;
                    return AbstractC0587Wq.d(a2, VV.b(new InterfaceC0940e4() { // from class: WV.E10
                        @Override // WV.InterfaceC0940e4
                        public final InterfaceFutureC1704pz apply(Object obj) {
                            GP gp = C1917tJ.this.c;
                            return gp.i.a(VV.a(new DP(gp, gp.a(), uv, executorService2)), EnumC0295Lj.a);
                        }
                    }), EnumC0295Lj.a);
                }
            }), enumC0295Lj);
            if (!a2.isDone()) {
                if (a3.isDone()) {
                    if (a3 instanceof com.google.common.util.concurrent.m) {
                        ((com.google.common.util.concurrent.m) a3).r(a2);
                    } else if (a3.isCancelled()) {
                        a2.cancel(false);
                    }
                } else {
                    RunnableC0561Vq runnableC0561Vq = new RunnableC0561Vq();
                    runnableC0561Vq.b = a3;
                    runnableC0561Vq.c = a2;
                    a3.a(runnableC0561Vq, enumC0295Lj);
                    a2.a(runnableC0561Vq, enumC0295Lj);
                }
            }
            nf.getClass();
            AbstractC0587Wq.c(c1917tJ.b);
            Object obj = new Object();
            int i = H.g;
            ?? h = new H(a3, obj);
            a3.a(h, enumC0295Lj);
            a.a(h);
            a.close();
            return h;
        } catch (Throwable th) {
            try {
                a.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }
}
