package com.android.webview.chromium;

import WV.AbstractC1410lN;
import WV.AbstractC1663pK;
import WV.AbstractC2163x9;
import WV.C0686a8;
import WV.C0752b9;
import WV.FS;
import WV.OZ;
import WV.PZ;
import WV.QV;
import WV.QZ;
import WV.SO;
import WV.WZ;
import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.android_webview.AwTracingController;
import org.chromium.android_webview.variations.VariationsSeedLoader;
import org.chromium.base.EarlyTraceEvent;
import org.chromium.base.ThreadUtils;
import org.chromium.base.task.PostTask;
import org.chromium.net.NetworkChangeNotifier;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class N {
    public C2344a a;
    public C2346c b;
    public WebViewDatabaseAdapter c;
    public PZ d;
    public VariationsSeedLoader e;
    public Thread f;
    public boolean i;
    public final WebViewChromiumFactoryProvider k;
    public final Object g = new Object();
    public final Object h = new Object();
    public final AtomicInteger j = new AtomicInteger(0);
    public final QZ l = new QZ();
    public final WZ m = new WZ();

    public N(WebViewChromiumFactoryProvider webViewChromiumFactoryProvider) {
        this.k = webViewChromiumFactoryProvider;
        if (EarlyTraceEvent.c()) {
            ThreadUtils.c().setMessageLogging(QV.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, WV.VE] */
    public static void a(Context context) {
        AbstractC1410lN.a("WebViewChromiumAwInit.doNetworkInitializations");
        try {
            boolean z = !C0686a8.b.b("WebViewUseInitialNetworkStateAtStartup");
            if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
                NetworkChangeNotifier.init();
                NetworkChangeNotifier.f.d(true, new Object(), z);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final void b(int i, boolean z) {
        c(i, z);
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger.get() != 1) {
            AbstractC1410lN.a("WebViewChromiumAwInit.waitForUIThreadInit");
            try {
                long uptimeMillis = SystemClock.uptimeMillis();
                while (atomicInteger.get() != 1) {
                    try {
                        this.g.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.Startup.CreationTime.waitForUIThreadInit");
                Trace.endSection();
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable unused2) {
                }
                throw th;
            }
        }
    }

    public final void c(int i, boolean z) {
        Looper myLooper;
        if (this.j.get() == 1) {
            return;
        }
        synchronized (this.h) {
            try {
                if (!this.i) {
                    if (z) {
                        myLooper = Looper.getMainLooper();
                    } else {
                        myLooper = Looper.myLooper();
                    }
                    Looper.getMainLooper().equals(myLooper);
                    String.valueOf(myLooper);
                    ThreadUtils.g(myLooper);
                    this.i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ThreadUtils.f()) {
            QZ qz = this.l;
            Throwable th2 = new Throwable("Location where Chromium init was started synchronously on the UI thread");
            synchronized (qz.a) {
                qz.d = th2;
            }
            g(i, true);
            return;
        }
        AbstractC2163x9.b(new OZ(this, i));
    }

    public final AwTracingController d() {
        AwTracingController awTracingController;
        synchronized (this.g) {
            try {
                if (this.d == null) {
                    b(0, true);
                }
                awTracingController = this.d.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return awTracingController;
    }

    public final C0752b9 e() {
        C0752b9 c0752b9;
        synchronized (this.g) {
            try {
                if (this.d == null) {
                    b(5, true);
                }
                c0752b9 = this.d.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0752b9;
    }

    public final SO f() {
        SO so;
        synchronized (this.g) {
            try {
                if (this.d == null) {
                    b(3, true);
                    SO.c = true;
                }
                so = this.d.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return so;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0163, code lost:
    
        if (WV.AbstractC0721ah.a.getApplicationInfo().targetSdkVersion >= 33) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015b A[Catch: all -> 0x0228, TryCatch #7 {all -> 0x0228, blocks: (B:3:0x000b, B:8:0x001c, B:10:0x0022, B:11:0x002c, B:14:0x0044, B:17:0x007e, B:20:0x008e, B:22:0x0091, B:25:0x009b, B:27:0x009e, B:28:0x00a7, B:30:0x00c9, B:36:0x00e4, B:42:0x00ed, B:46:0x00ee, B:49:0x0104, B:52:0x0129, B:54:0x0132, B:59:0x0144, B:60:0x014b, B:62:0x0151, B:65:0x0165, B:66:0x016a, B:68:0x0174, B:69:0x017c, B:71:0x018c, B:73:0x0198, B:74:0x019e, B:76:0x01a8, B:77:0x01b0, B:103:0x015b, B:111:0x020d, B:115:0x00fc, B:117:0x00a2, B:123:0x0213, B:129:0x0216, B:130:0x021b, B:137:0x0221, B:146:0x0227, B:13:0x003f, B:51:0x0120, B:32:0x00ce, B:34:0x00d2, B:35:0x00dc, B:16:0x0059), top: B:2:0x000b, inners: #2, #5, #6, #8, #13, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0144 A[Catch: all -> 0x0228, TryCatch #7 {all -> 0x0228, blocks: (B:3:0x000b, B:8:0x001c, B:10:0x0022, B:11:0x002c, B:14:0x0044, B:17:0x007e, B:20:0x008e, B:22:0x0091, B:25:0x009b, B:27:0x009e, B:28:0x00a7, B:30:0x00c9, B:36:0x00e4, B:42:0x00ed, B:46:0x00ee, B:49:0x0104, B:52:0x0129, B:54:0x0132, B:59:0x0144, B:60:0x014b, B:62:0x0151, B:65:0x0165, B:66:0x016a, B:68:0x0174, B:69:0x017c, B:71:0x018c, B:73:0x0198, B:74:0x019e, B:76:0x01a8, B:77:0x01b0, B:103:0x015b, B:111:0x020d, B:115:0x00fc, B:117:0x00a2, B:123:0x0213, B:129:0x0216, B:130:0x021b, B:137:0x0221, B:146:0x0227, B:13:0x003f, B:51:0x0120, B:32:0x00ce, B:34:0x00d2, B:35:0x00dc, B:16:0x0059), top: B:2:0x000b, inners: #2, #5, #6, #8, #13, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151 A[Catch: all -> 0x0228, TryCatch #7 {all -> 0x0228, blocks: (B:3:0x000b, B:8:0x001c, B:10:0x0022, B:11:0x002c, B:14:0x0044, B:17:0x007e, B:20:0x008e, B:22:0x0091, B:25:0x009b, B:27:0x009e, B:28:0x00a7, B:30:0x00c9, B:36:0x00e4, B:42:0x00ed, B:46:0x00ee, B:49:0x0104, B:52:0x0129, B:54:0x0132, B:59:0x0144, B:60:0x014b, B:62:0x0151, B:65:0x0165, B:66:0x016a, B:68:0x0174, B:69:0x017c, B:71:0x018c, B:73:0x0198, B:74:0x019e, B:76:0x01a8, B:77:0x01b0, B:103:0x015b, B:111:0x020d, B:115:0x00fc, B:117:0x00a2, B:123:0x0213, B:129:0x0216, B:130:0x021b, B:137:0x0221, B:146:0x0227, B:13:0x003f, B:51:0x0120, B:32:0x00ce, B:34:0x00d2, B:35:0x00dc, B:16:0x0059), top: B:2:0x000b, inners: #2, #5, #6, #8, #13, #15 }] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.N.g(int, boolean):void");
    }

    public final void h(final FS fs, boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (!z) {
                fs.a(this.l);
                return;
            }
            this.m.a(new Runnable() { // from class: WV.KZ
                @Override // java.lang.Runnable
                public final void run() {
                    fs.a(com.android.webview.chromium.N.this.l);
                }
            });
            synchronized (this.g) {
                c(10, true);
            }
            return;
        }
        throw new IllegalStateException("startUpWebView should not be called on the Android main looper");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [org.chromium.android_webview.variations.VariationsSeedLoader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Binder, android.os.IInterface, WV.OX] */
    public final void i() {
        synchronized (this.g) {
            try {
                if (this.e == null) {
                    final ?? obj = new Object();
                    ?? binder = new Binder();
                    binder.attachInterface(binder, "org.chromium.android_webview.common.services.IVariationsSeedServerCallback");
                    obj.b = binder;
                    this.e = obj;
                    FutureTask futureTask = new FutureTask(new Callable() { // from class: WV.LX
                        /* JADX WARN: Code restructure failed: missing block: B:6:0x0046, code lost:
                        
                            if (new java.util.Date().getTime() > (WV.UX.c(org.chromium.android_webview.variations.VariationsSeedLoader.c, "finch-seed-expiration-age") + r12)) goto L14;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.concurrent.Callable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object call() {
                            /*
                                r14 = this;
                                int r0 = org.chromium.android_webview.variations.VariationsSeedLoader.g
                                org.chromium.android_webview.variations.VariationsSeedLoader r2 = org.chromium.android_webview.variations.VariationsSeedLoader.this
                                java.io.File r14 = WV.UX.d()
                                java.io.File r0 = WV.UX.e()
                                boolean r1 = org.chromium.android_webview.variations.VariationsSeedLoader.d(r14)
                                r3 = 0
                                r7 = 1
                                r4 = 0
                                if (r1 == 0) goto L1f
                                long r0 = r14.lastModified()
                                r12 = r0
                                r14 = r3
                                r3 = r7
                                r9 = r3
                                goto L30
                            L1f:
                                boolean r14 = org.chromium.android_webview.variations.VariationsSeedLoader.d(r0)
                                if (r14 == 0) goto L2d
                                long r0 = r0.lastModified()
                                r12 = r0
                                r14 = r3
                                r9 = r7
                                goto L30
                            L2d:
                                r14 = r3
                                r9 = r14
                                r12 = r4
                            L30:
                                if (r9 == 0) goto L4b
                                java.lang.String r0 = "finch-seed-expiration-age"
                                long r10 = org.chromium.android_webview.variations.VariationsSeedLoader.c
                                long r0 = WV.UX.c(r10, r0)
                                java.util.Date r6 = new java.util.Date
                                r6.<init>()
                                long r10 = r6.getTime()
                                long r0 = r0 + r12
                                int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                                if (r0 <= 0) goto L49
                                goto L4b
                            L49:
                                r4 = r14
                                goto L78
                            L4b:
                                java.util.Date r0 = new java.util.Date
                                r0.<init>()
                                long r0 = r0.getTime()
                                java.io.File r6 = new java.io.File
                                java.lang.String r8 = org.chromium.base.PathUtils.b(r14)
                                java.lang.String r10 = "variations_stamp"
                                r6.<init>(r8, r10)
                                long r10 = r6.lastModified()
                                int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
                                if (r4 != 0) goto L68
                                goto L76
                            L68:
                                java.lang.String r4 = "finch-seed-min-update-period"
                                long r5 = org.chromium.android_webview.variations.VariationsSeedLoader.d
                                long r4 = WV.UX.c(r5, r4)
                                long r4 = r4 + r10
                                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                                if (r0 >= 0) goto L76
                                r14 = r7
                            L76:
                                r14 = r14 ^ r7
                                goto L49
                            L78:
                                if (r9 == 0) goto L81
                                r14 = 5
                                long r0 = J.N.J(r14)
                            L7f:
                                r5 = r0
                                goto L84
                            L81:
                                r0 = -9223372036854775808
                                goto L7f
                            L84:
                                WV.MX r1 = new WV.MX
                                r1.<init>()
                                org.chromium.base.task.PostTask.c(r7, r1)
                                WV.NX r8 = new WV.NX
                                r10 = r5
                                r8.<init>(r9, r10, r12)
                                return r8
                            */
                            throw new UnsupportedOperationException("Method not decompiled: WV.LX.call():java.lang.Object");
                        }
                    });
                    obj.a = futureTask;
                    PostTask.c(5, futureTask);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(boolean z) {
        synchronized (this.g) {
            b(2, z);
        }
    }
}
