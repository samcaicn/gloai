package org.chromium.content.browser;

import J.N;
import WV.AbstractC0468Sb;
import WV.AbstractC0651Zc;
import WV.AbstractC0721ah;
import WV.AbstractC2129wd;
import WV.C0003Ad;
import WV.C0185Hd;
import WV.C0258Jy;
import WV.C0263Kd;
import WV.C0284Ky;
import WV.C0395Pg;
import WV.C0521Uc;
import WV.C0547Vc;
import WV.C0599Xc;
import WV.C0625Yc;
import WV.C1796rQ;
import WV.C1809rd;
import WV.InterfaceC1056ft;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.chromium.base.BuildInfo;
import org.chromium.base.SysUtils;
import org.chromium.base.process_launcher.FileDescriptorInfo;
import org.chromium.base.task.PostTask;
import org.chromium.content.app.SandboxedProcessService;
import org.chromium.content.browser.ChildProcessLauncherHelperImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ChildProcessLauncherHelperImpl {
    public static boolean k;
    public static C1796rQ l;
    public static AbstractC0651Zc m;
    public static C0263Kd n;
    public static C0599Xc p;
    public static int r;
    public static volatile Bundle s;
    public final C0263Kd a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public boolean e;
    public final C0003Ad f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public static final HashMap o = new HashMap();
    public static final int q = -1;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public ChildProcessLauncherHelperImpl(long r10, java.lang.String[] r12, org.chromium.base.process_launcher.FileDescriptorInfo[] r13, boolean r14, boolean r15, boolean r16, WV.BinderC1952ts r17, android.os.IBinder r18) {
        /*
            r9 = this;
            r9.<init>()
            WV.Ed r3 = new WV.Ed
            r3.<init>(r9)
            r1 = 1
            r9.i = r1
            r9.g = r10
            r9.b = r14
            r9.c = r15
            r10 = r16
            r9.d = r10
            android.content.Context r10 = WV.AbstractC0721ah.a
            WV.Zc r6 = a(r10, r14)
            WV.Ad r10 = new WV.Ad
            android.os.Handler r2 = org.chromium.content.browser.LauncherThread.b
            r11 = 0
            if (r17 != 0) goto L29
            r7 = r11
            r1 = r10
            r4 = r12
            r5 = r13
            r8 = r18
            goto L38
        L29:
            android.os.IBinder[] r1 = new android.os.IBinder[r1]
            r4 = 0
            r1[r4] = r17
            java.util.List r1 = java.util.Arrays.asList(r1)
            r7 = r1
            r4 = r12
            r5 = r13
            r8 = r18
            r1 = r10
        L38:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.f = r1
            java.lang.String r10 = "type"
            WV.AbstractC0473Sg.a(r10, r12)
            if (r14 == 0) goto L49
            WV.Kd r10 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.n
            r9.a = r10
            goto L4b
        L49:
            r9.a = r11
        L4b:
            java.util.Map r9 = org.chromium.base.ApplicationStatus.a
            monitor-enter(r9)
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L50
            return
        L50:
            r0 = move-exception
            r10 = r0
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L50
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.content.browser.ChildProcessLauncherHelperImpl.<init>(long, java.lang.String[], org.chromium.base.process_launcher.FileDescriptorInfo[], boolean, boolean, boolean, WV.ts, android.os.IBinder):void");
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, WV.Dd] */
    public static AbstractC0651Zc a(Context context, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        AbstractC0651Zc c0625Yc;
        boolean z5 = AbstractC2129wd.i;
        boolean z6 = false;
        if (z5 && AbstractC2129wd.e) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z5 && AbstractC2129wd.c) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = -1;
        if (!z) {
            if (p == null) {
                boolean b = C0395Pg.b.b("AndroidFallbackToNextSlot");
                Handler handler = LauncherThread.b;
                String str2 = AbstractC2129wd.a;
                if (str2 == null) {
                    str2 = AbstractC0721ah.a.getPackageName();
                }
                String str3 = str2;
                String str4 = AbstractC2129wd.g;
                if (str4 == null) {
                    str4 = "org.chromium.content.app.PrivilegedProcessService";
                }
                String str5 = str4;
                Bundle bundle = context.getPackageManager().getApplicationInfo(str3, 128).metaData;
                if (bundle != null) {
                    i = bundle.getInt("org.chromium.content.browser.NUM_PRIVILEGED_SERVICES", -1);
                }
                int i2 = i;
                if (i2 >= 0) {
                    AbstractC0651Zc.a(context, str3, str5);
                    p = new C0599Xc(handler, null, str3, str5, z2, z3, true, b, i2, z);
                } else {
                    throw new RuntimeException();
                }
            }
            return p;
        }
        if (m == null) {
            String str6 = AbstractC2129wd.b;
            if (str6 == null) {
                str6 = AbstractC0721ah.a.getPackageName();
            }
            String str7 = str6;
            ?? obj = new Object();
            int i3 = q;
            String str8 = null;
            if (i3 != -1) {
                if (TextUtils.isEmpty(null)) {
                    str8 = SandboxedProcessService.class.getName();
                }
                c0625Yc = new C0599Xc(new Handler(), obj, str7, str8, z2, z3, false, false, i3, z);
            } else {
                Handler handler2 = LauncherThread.b;
                String str9 = AbstractC2129wd.h;
                if (str9 == null) {
                    str9 = "org.chromium.content.app.SandboxedProcessService";
                }
                String str10 = str9;
                AbstractC0651Zc.a(context, str7, str10);
                BuildInfo buildInfo = AbstractC0468Sb.a;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 == 29 && buildInfo.i.startsWith("OnePlus/")) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i4 == 29 && !z4 && !((UserManager) AbstractC0721ah.a.getSystemService("user")).isSystemUser()) {
                    c0625Yc = new C0547Vc(handler2, obj, str7, str10, z2, z3, z);
                } else {
                    if (SysUtils.a() || z4) {
                        z6 = true;
                    }
                    if (z6) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    if (!z6) {
                        str8 = str10.concat("1");
                    }
                    c0625Yc = new C0625Yc(handler2, obj, str7, str10.concat(str), str8, z2, z3, z);
                }
            }
            m = c0625Yc;
            n = new C0263Kd();
        }
        return m;
    }

    public static void b(Bundle bundle) {
        boolean z;
        if (AbstractC2129wd.i) {
            bundle.putInt("org.chromium.content.common.child_service_params.library_process_type", AbstractC2129wd.d);
        }
        if (AbstractC2129wd.i && AbstractC2129wd.e) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("org.chromium.base.process_launcher.extra.bind_to_caller", z);
        C0258Jy c0258Jy = C0284Ky.i.d;
        if (!c0258Jy.a) {
            c0258Jy.b.getClass();
            c0258Jy.a = true;
        }
        c0258Jy.b.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.os.Binder, android.os.IInterface] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.chromium.content.browser.ChildProcessLauncherHelperImpl createAndStart(long r15, java.lang.String[] r17, org.chromium.base.process_launcher.FileDescriptorInfo[] r18, boolean r19, android.os.IBinder r20) {
        /*
            r0 = r17
            java.lang.String r1 = "type"
            java.lang.String r1 = WV.AbstractC0473Sg.a(r1, r0)
            boolean r2 = org.chromium.base.TraceEvent.b
            r3 = 1
            if (r2 == 0) goto L1b
            int r2 = r0.length
            int r2 = r2 + r3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r2 = r0.length
            int r2 = r2 - r3
            java.lang.String r4 = "--trace-early-java-in-child"
            r0[r2] = r4
        L1b:
            r8 = r0
            java.lang.String r0 = "renderer"
            boolean r0 = r0.equals(r1)
            java.lang.String r2 = "gpu-process"
            r4 = 0
            if (r0 != 0) goto L49
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L38
            WV.Pg r0 = WV.C0395Pg.b
            java.lang.String r5 = "ReduceGpuPriorityOnBackground"
            boolean r0 = r0.b(r5)
            r11 = r0
            r10 = r4
            goto L4b
        L38:
            java.lang.String r0 = "service-sandbox-type"
            java.lang.String r0 = WV.AbstractC0473Sg.a(r0, r8)
            java.lang.String r5 = "none"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L49
            r10 = r4
            r11 = r10
            goto L4b
        L49:
            r10 = r3
            r11 = r4
        L4b:
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L5d
            WV.ts r0 = new WV.ts
            r0.<init>()
            java.lang.String r1 = "org.chromium.content.common.IGpuProcessCallback"
            r0.attachInterface(r0, r1)
        L5b:
            r13 = r0
            goto L5f
        L5d:
            r0 = 0
            goto L5b
        L5f:
            org.chromium.content.browser.ChildProcessLauncherHelperImpl r5 = new org.chromium.content.browser.ChildProcessLauncherHelperImpl
            r6 = r15
            r9 = r18
            r12 = r19
            r14 = r20
            r5.<init>(r6, r8, r9, r10, r11, r12, r13, r14)
            WV.Ad r0 = r5.f
            r0.c()
            long r0 = java.lang.System.currentTimeMillis()
            r5.h = r0
            if (r10 == 0) goto La1
            boolean r0 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.k
            if (r0 != 0) goto La1
            org.chromium.content.browser.ChildProcessLauncherHelperImpl.k = r3
            WV.Kd r0 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.n
            if (r0 == 0) goto La1
            r0 = 11
            boolean r0 = J.N.Z(r0)
            if (r0 == 0) goto La1
            WV.Kd r0 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.n
            r0.e = r3
            r0.c()
            boolean r1 = r0.f
            if (r1 == 0) goto L96
            goto La1
        L96:
            android.os.Handler r1 = r0.a
            java.lang.Runnable r2 = r0.d
            r6 = 1000(0x3e8, double:4.94E-321)
            r1.postDelayed(r2, r6)
            r0.f = r3
        La1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.content.browser.ChildProcessLauncherHelperImpl.createAndStart(long, java.lang.String[], org.chromium.base.process_launcher.FileDescriptorInfo[], boolean, android.os.IBinder):org.chromium.content.browser.ChildProcessLauncherHelperImpl");
    }

    public static FileDescriptorInfo makeFdInfo(int i, int i2, boolean z, long j, long j2) {
        ParcelFileDescriptor fromFd;
        if (z) {
            fromFd = ParcelFileDescriptor.adoptFd(i2);
        } else {
            try {
                fromFd = ParcelFileDescriptor.fromFd(i2);
            } catch (IOException e) {
                Log.e("cr_ChildProcLH", "Invalid FD provided for process connection, aborting connection.", e);
                return null;
            }
        }
        return new FileDescriptorInfo(i, fromFd, j, j2);
    }

    public static void stop(int i) {
        ChildProcessLauncherHelperImpl childProcessLauncherHelperImpl = (ChildProcessLauncherHelperImpl) o.get(Integer.valueOf(i));
        if (childProcessLauncherHelperImpl != null) {
            C1809rd c1809rd = childProcessLauncherHelperImpl.f.h;
            int i2 = c1809rd.o;
            c1809rd.k();
            C0521Uc c0521Uc = c1809rd.g;
            if (c0521Uc != null) {
                c1809rd.g = null;
                c0521Uc.b(c1809rd);
            }
        }
    }

    public final void dumpProcessStack(int i) {
        InterfaceC1056ft interfaceC1056ft;
        ChildProcessLauncherHelperImpl childProcessLauncherHelperImpl = (ChildProcessLauncherHelperImpl) o.get(Integer.valueOf(i));
        if (childProcessLauncherHelperImpl != null && (interfaceC1056ft = childProcessLauncherHelperImpl.f.h.k) != null) {
            try {
                interfaceC1056ft.q();
            } catch (RemoteException e) {
                Log.e("cr_ChildProcessConn", "Failed to dump process stack.", e);
            }
        }
    }

    public final int getEffectiveChildBindingState() {
        int i;
        C1809rd c1809rd = this.f.h;
        if (c1809rd == null) {
            return 0;
        }
        synchronized (c1809rd.a) {
            i = c1809rd.F;
        }
        return i;
    }

    public final void getTerminationInfoAndStop(long j) {
        final String str;
        int i;
        boolean z;
        boolean z2;
        C1809rd c1809rd = this.f.h;
        if (c1809rd == null) {
            return;
        }
        synchronized (c1809rd.a) {
            str = c1809rd.K;
        }
        boolean z3 = true;
        if (str != null && !this.e) {
            this.e = true;
            final int i2 = 0;
            PostTask.c(6, new Runnable() { // from class: WV.Bd
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            boolean z4 = ChildProcessLauncherHelperImpl.k;
                            J.N.VO(6, AbstractC0761bI.a((String) str));
                            return;
                        default:
                            C1809rd c1809rd2 = ((ChildProcessLauncherHelperImpl) str).f.h;
                            int i3 = c1809rd2.o;
                            c1809rd2.k();
                            C0521Uc c0521Uc = c1809rd2.g;
                            if (c0521Uc != null) {
                                c1809rd2.g = null;
                                c0521Uc.b(c1809rd2);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        synchronized (c1809rd.a) {
            i = c1809rd.G;
        }
        synchronized (c1809rd.a) {
            z = c1809rd.H;
        }
        synchronized (c1809rd.a) {
            z2 = c1809rd.L;
        }
        if (str == null) {
            z3 = false;
        }
        N.VIJZZZ(0, i, j, z, z2, z3);
        final int i3 = 1;
        LauncherThread.b.post(new Runnable() { // from class: WV.Bd
            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        boolean z4 = ChildProcessLauncherHelperImpl.k;
                        J.N.VO(6, AbstractC0761bI.a((String) this));
                        return;
                    default:
                        C1809rd c1809rd2 = ((ChildProcessLauncherHelperImpl) this).f.h;
                        int i32 = c1809rd2.o;
                        c1809rd2.k();
                        C0521Uc c0521Uc = c1809rd2.g;
                        if (c0521Uc != null) {
                            c1809rd2.g = null;
                            c0521Uc.b(c1809rd2);
                            return;
                        }
                        return;
                }
            }
        });
    }

    public final void setPriority(int i, boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, int i2) {
        boolean z7;
        int i3;
        if (((ChildProcessLauncherHelperImpl) o.get(Integer.valueOf(i))) == null) {
            return;
        }
        final C1809rd c1809rd = this.f.h;
        int i4 = 0;
        if (AbstractC2129wd.i && AbstractC2129wd.f) {
            z = false;
            z7 = false;
        } else {
            z7 = z5;
        }
        if ((!z || j != 0) && i2 != 2 && !z2) {
            if ((!z || j <= 0 || !z4) && !z7 && i2 != 1 && !z3 && !z6) {
                i3 = 0;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 2;
        }
        if (this.i != i3 && i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    if (!c1809rd.f()) {
                        Log.w("cr_ChildProcessConn", "The connection is not bound for " + c1809rd.o);
                    } else {
                        if (c1809rd.A == 0) {
                            c1809rd.w.a();
                            c1809rd.l();
                        }
                        c1809rd.A++;
                    }
                }
            } else if (!c1809rd.f()) {
                Log.w("cr_ChildProcessConn", "The connection is not bound for " + c1809rd.o);
            } else {
                if (c1809rd.B == 0) {
                    c1809rd.x.a();
                    c1809rd.l();
                }
                c1809rd.B++;
            }
        }
        C0263Kd c0263Kd = this.a;
        if (c0263Kd != null) {
            while (true) {
                ArrayList arrayList = c0263Kd.c;
                if (i4 < arrayList.size()) {
                    if (((C0185Hd) arrayList.get(i4)).a == c1809rd) {
                        break;
                    } else {
                        i4++;
                    }
                } else {
                    i4 = -1;
                    break;
                }
            }
            C0185Hd c0185Hd = (C0185Hd) c0263Kd.c.get(i4);
            c0185Hd.b = z;
            c0185Hd.c = j;
            c0185Hd.d = z4;
            c0185Hd.e = i2;
            c0263Kd.b(i4);
        }
        final int i5 = this.i;
        if (i5 != i3 && i5 != 0) {
            Runnable runnable = new Runnable() { // from class: WV.Cd
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z8 = ChildProcessLauncherHelperImpl.k;
                    int i6 = i5;
                    if (i6 != 0) {
                        C1809rd c1809rd2 = c1809rd;
                        if (i6 != 1) {
                            if (i6 == 2 && c1809rd2.f()) {
                                int i7 = c1809rd2.A - 1;
                                c1809rd2.A = i7;
                                if (i7 == 0) {
                                    c1809rd2.w.b();
                                    c1809rd2.l();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (c1809rd2.f()) {
                            int i8 = c1809rd2.B - 1;
                            c1809rd2.B = i8;
                            if (i8 == 0) {
                                c1809rd2.x.b();
                                c1809rd2.l();
                            }
                        }
                    }
                }
            };
            if (System.currentTimeMillis() - this.h < 1000) {
                LauncherThread.b.postDelayed(runnable, 500L);
            } else {
                runnable.run();
            }
        }
        this.i = i3;
    }
}
