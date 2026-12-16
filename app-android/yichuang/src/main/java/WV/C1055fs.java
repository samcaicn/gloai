package WV;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1055fs implements Handler.Callback {
    public static final Status o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object q = new Object();
    public static C1055fs r;
    public long a;
    public boolean b;
    public TelemetryData c;
    public C0737ax d;
    public final Context e;
    public final C0458Rr f;
    public final C0484Sr g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public final C0682a4 k;
    public final C0682a4 l;
    public final HandlerC0710aW m;
    public volatile boolean n;

    public C1055fs(Context context, Looper looper) {
        C0458Rr c0458Rr = C0458Rr.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = new C0682a4(0);
        this.l = new C0682a4(0);
        this.n = true;
        this.e = context;
        HandlerC0710aW handlerC0710aW = new HandlerC0710aW(looper, this);
        this.m = handlerC0710aW;
        this.f = c0458Rr;
        this.g = new C0484Sr();
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC2071vj.d == null) {
            AbstractC2071vj.d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC2071vj.d.booleanValue()) {
            this.n = false;
        }
        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(6));
    }

    public static C1055fs a(Context context) {
        C1055fs c1055fs;
        HandlerThread handlerThread;
        synchronized (q) {
            if (r == null) {
                synchronized (C0251Jr.g) {
                    try {
                        handlerThread = C0251Jr.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C0251Jr.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C0251Jr.i;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C0458Rr.c;
                r = new C1055fs(applicationContext, looper);
            }
            c1055fs = r;
        }
        return c1055fs;
    }

    public static Status g(R2 r2, ConnectionResult connectionResult) {
        return new Status(17, "API: " + r2.b.b + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult), connectionResult.c, connectionResult);
    }

    public final boolean b() {
        int i;
        if (!this.b) {
            RootTelemetryConfiguration rootTelemetryConfiguration = EL.a().a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.b) {
                C0484Sr c0484Sr = this.g;
                synchronized (c0484Sr.a) {
                    i = c0484Sr.a.get(203400000, -1);
                }
                if (i != -1 && i != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(WV.C2183xT r9, int r10, WV.AbstractC0406Pr r11) {
        /*
            r8 = this;
            if (r10 == 0) goto L74
            WV.R2 r3 = r11.f
            boolean r11 = r8.b()
            r0 = 0
            if (r11 != 0) goto Ld
        Lb:
            r1 = r8
            goto L63
        Ld:
            WV.EL r11 = WV.EL.a()
            com.google.android.gms.common.internal.RootTelemetryConfiguration r11 = r11.a
            r1 = 1
            if (r11 == 0) goto L49
            boolean r2 = r11.b
            if (r2 != 0) goto L1b
            goto Lb
        L1b:
            java.util.concurrent.ConcurrentHashMap r2 = r8.j
            java.lang.Object r2 = r2.get(r3)
            WV.bs r2 = (WV.C0797bs) r2
            if (r2 == 0) goto L47
            WV.A2 r4 = r2.b
            boolean r5 = r4 instanceof com.google.android.gms.common.internal.a
            if (r5 != 0) goto L2c
            goto Lb
        L2c:
            com.google.android.gms.common.internal.a r4 = (com.google.android.gms.common.internal.a) r4
            com.google.android.gms.common.internal.ConnectionInfo r5 = r4.v
            if (r5 == 0) goto L47
            boolean r5 = r4.r()
            if (r5 != 0) goto L47
            com.google.android.gms.common.internal.ConnectionTelemetryConfiguration r11 = WV.C1656pD.b(r2, r4, r10)
            if (r11 != 0) goto L3f
            goto Lb
        L3f:
            int r0 = r2.l
            int r0 = r0 + r1
            r2.l = r0
            boolean r1 = r11.c
            goto L49
        L47:
            boolean r1 = r11.c
        L49:
            WV.pD r0 = new WV.pD
            r4 = 0
            if (r1 == 0) goto L54
            long r6 = java.lang.System.currentTimeMillis()
            goto L55
        L54:
            r6 = r4
        L55:
            if (r1 == 0) goto L5b
            long r4 = android.os.SystemClock.elapsedRealtime()
        L5b:
            r1 = r6
            r6 = r4
            r4 = r1
            r1 = r8
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r6)
        L63:
            if (r0 == 0) goto L74
            WV.ET r8 = r9.a
            WV.aW r9 = r1.m
            java.util.Objects.requireNonNull(r9)
            WV.Wr r10 = new WV.Wr
            r10.<init>()
            r8.a(r10, r0)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1055fs.c(WV.xT, int, WV.Pr):void");
    }

    public final void d(ConnectionResult connectionResult, int i) {
        if (!f(connectionResult, i)) {
            HandlerC0710aW handlerC0710aW = this.m;
            handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(5, i, 0, connectionResult));
        }
    }

    public final C0797bs e(AbstractC0406Pr abstractC0406Pr) {
        R2 r2 = abstractC0406Pr.f;
        ConcurrentHashMap concurrentHashMap = this.j;
        C0797bs c0797bs = (C0797bs) concurrentHashMap.get(r2);
        if (c0797bs == null) {
            c0797bs = new C0797bs(this, abstractC0406Pr);
            concurrentHashMap.put(r2, c0797bs);
        }
        if (c0797bs.b.a()) {
            this.l.add(r2);
        }
        c0797bs.c();
        return c0797bs;
    }

    public final boolean f(ConnectionResult connectionResult, int i) {
        PendingIntent pendingIntent;
        boolean z;
        PendingIntent pendingIntent2;
        Boolean bool;
        C0458Rr c0458Rr = this.f;
        Context context = this.e;
        c0458Rr.getClass();
        synchronized (AbstractC1059fw.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC1059fw.a;
            pendingIntent = null;
            if (context2 != null && (bool = AbstractC1059fw.b) != null && context2 == applicationContext) {
                z = bool.booleanValue();
            } else {
                AbstractC1059fw.b = null;
                boolean isInstantApp = applicationContext.getPackageManager().isInstantApp();
                AbstractC1059fw.b = Boolean.valueOf(isInstantApp);
                AbstractC1059fw.a = applicationContext;
                z = isInstantApp;
            }
        }
        if (!z) {
            int i2 = connectionResult.b;
            if (i2 == 0 || (pendingIntent2 = connectionResult.c) == null) {
                Intent a = c0458Rr.a(i2, context, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
                pendingIntent2 = pendingIntent;
            }
            if (pendingIntent2 != null) {
                int i3 = connectionResult.b;
                int i4 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent2);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                c0458Rr.g(context, i3, PendingIntent.getActivity(context, 0, intent, 134217728 | AbstractC2299zH.a));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x037f  */
    /* JADX WARN: Type inference failed for: r10v1, types: [WV.Pr, WV.ax] */
    /* JADX WARN: Type inference failed for: r2v22, types: [WV.Pr, WV.ax] */
    /* JADX WARN: Type inference failed for: r2v28, types: [WV.Pr, WV.ax] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instructions count: 1214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1055fs.handleMessage(android.os.Message):boolean");
    }
}
