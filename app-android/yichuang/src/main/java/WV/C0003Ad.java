package WV;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.List;
import org.chromium.base.TraceEvent;
import org.chromium.base.process_launcher.FileDescriptorInfo;
import org.chromium.content.browser.ChildProcessLauncherHelperImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ad, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0003Ad {
    public final Handler a;
    public final C0107Ed b;
    public final String[] c;
    public final FileDescriptorInfo[] d;
    public final AbstractC0651Zc e;
    public final List f;
    public final IBinder g;
    public volatile C1809rd h;

    public C0003Ad(Handler handler, C0107Ed c0107Ed, String[] strArr, FileDescriptorInfo[] fileDescriptorInfoArr, AbstractC0651Zc abstractC0651Zc, List list, IBinder iBinder) {
        this.a = handler;
        handler.getLooper();
        Looper.myLooper();
        this.c = strArr;
        this.e = abstractC0651Zc;
        this.b = c0107Ed;
        this.d = fileDescriptorInfoArr;
        this.f = list;
        this.g = iBinder;
    }

    public final boolean a(final C2321zd c2321zd) {
        RunnableC0081Dd runnableC0081Dd;
        Bundle bundle = new Bundle();
        this.b.getClass();
        ChildProcessLauncherHelperImpl.b(bundle);
        AbstractC0651Zc abstractC0651Zc = this.e;
        Context context = AbstractC0721ah.a;
        abstractC0651Zc.getClass();
        this.h = abstractC0651Zc.b(context, bundle, new C0521Uc(abstractC0651Zc, c2321zd));
        if (this.h == null) {
            AbstractC0651Zc abstractC0651Zc2 = this.e;
            Runnable runnable = new Runnable() { // from class: WV.xd
                @Override // java.lang.Runnable
                public final void run() {
                    C0003Ad.this.a(c2321zd);
                }
            };
            ArrayDeque arrayDeque = abstractC0651Zc2.b;
            boolean isEmpty = arrayDeque.isEmpty();
            arrayDeque.add(runnable);
            if (isEmpty && (runnableC0081Dd = abstractC0651Zc2.a) != null) {
                runnableC0081Dd.run();
            }
            return false;
        }
        b();
        return true;
    }

    public final void b() {
        C2321zd c2321zd = new C2321zd(this);
        C2321zd c2321zd2 = new C2321zd(this);
        Bundle bundle = new Bundle();
        bundle.putStringArray("org.chromium.base.process_launcher.extra.command_line", this.c);
        bundle.putParcelableArray("org.chromium.base.process_launcher.extra.extraFiles", this.d);
        this.b.getClass();
        bundle.putInt("com.google.android.apps.chrome.extra.cpu_count", J.N.I(2));
        bundle.putLong("com.google.android.apps.chrome.extra.cpu_features", J.N.J(7));
        if (ChildProcessLauncherHelperImpl.s != null) {
            bundle.putAll(ChildProcessLauncherHelperImpl.s);
        } else {
            C0284Ky.i.d.b.getClass();
        }
        C1809rd c1809rd = this.h;
        List list = this.f;
        IBinder iBinder = this.g;
        if (c1809rd.n) {
            Log.w("cr_ChildProcessConn", "Tried to setup a connection that already disconnected.");
            c2321zd2.d();
            return;
        }
        TraceEvent i = TraceEvent.i("ChildProcessConnection.setupConnection", null);
        try {
            c1809rd.i = c2321zd2;
            c1809rd.j = c2321zd;
            c1809rd.h = new C1682pd(bundle, list, iBinder);
            if (c1809rd.m) {
                c1809rd.d();
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003f A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:3:0x0003, B:6:0x004e, B:8:0x0054, B:12:0x005d, B:15:0x0016, B:17:0x001a, B:20:0x0021, B:22:0x0026, B:27:0x0030, B:29:0x0034, B:32:0x0039, B:34:0x003f), top: B:2:0x0003 }] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r8 = this;
            java.lang.String r0 = "ChildProcessLauncher.start"
            r1 = 0
            org.chromium.base.TraceEvent.a(r0, r1)     // Catch: java.lang.Throwable -> L5b
            WV.zd r2 = new WV.zd     // Catch: java.lang.Throwable -> L5b
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L5b
            WV.Ed r3 = r8.b     // Catch: java.lang.Throwable -> L5b
            WV.Zc r4 = r8.e     // Catch: java.lang.Throwable -> L5b
            org.chromium.content.browser.ChildProcessLauncherHelperImpl r3 = r3.a     // Catch: java.lang.Throwable -> L5b
            boolean r5 = r3.d     // Catch: java.lang.Throwable -> L5b
            if (r5 != 0) goto L16
            goto L4e
        L16:
            boolean r3 = r3.b     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L1d
            WV.rQ r3 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.l     // Catch: java.lang.Throwable -> L5b
            goto L1e
        L1d:
            r3 = r1
        L1e:
            if (r3 != 0) goto L21
            goto L4e
        L21:
            WV.rd r5 = r3.b     // Catch: java.lang.Throwable -> L5b
            r6 = 0
            if (r5 == 0) goto L2d
            WV.zd r7 = r3.d     // Catch: java.lang.Throwable -> L5b
            if (r7 == 0) goto L2b
            goto L2d
        L2b:
            r7 = r6
            goto L2e
        L2d:
            r7 = 1
        L2e:
            if (r7 != 0) goto L4e
            WV.Zc r7 = r3.a     // Catch: java.lang.Throwable -> L5b
            if (r7 != r4) goto L4e
            WV.zd r4 = r3.d     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L39
            goto L4e
        L39:
            r3.d = r2     // Catch: java.lang.Throwable -> L5b
            boolean r4 = r3.c     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L4d
            WV.qQ r4 = new WV.qQ     // Catch: java.lang.Throwable -> L5b
            r4.<init>()     // Catch: java.lang.Throwable -> L5b
            android.os.Handler r7 = org.chromium.content.browser.LauncherThread.b     // Catch: java.lang.Throwable -> L5b
            r7.post(r4)     // Catch: java.lang.Throwable -> L5b
            r3.b = r1     // Catch: java.lang.Throwable -> L5b
            r3.c = r6     // Catch: java.lang.Throwable -> L5b
        L4d:
            r1 = r5
        L4e:
            r8.h = r1     // Catch: java.lang.Throwable -> L5b
            WV.rd r1 = r8.h     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L5d
            r8.b()     // Catch: java.lang.Throwable -> L5b
            org.chromium.base.TraceEvent.b(r0)
            return
        L5b:
            r8 = move-exception
            goto L64
        L5d:
            r8.a(r2)     // Catch: java.lang.Throwable -> L5b
            org.chromium.base.TraceEvent.b(r0)
            return
        L64:
            org.chromium.base.TraceEvent.b(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0003Ad.c():void");
    }
}
