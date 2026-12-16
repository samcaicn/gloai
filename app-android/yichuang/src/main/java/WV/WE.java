package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.Arrays;
import org.chromium.net.NetworkChangeNotifierAutoDetect$NetworkConnectivityIntentFilter;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WE extends BroadcastReceiver {
    public static final /* synthetic */ int o = 0;
    public final Looper a;
    public final Handler b;
    public final NetworkChangeNotifierAutoDetect$NetworkConnectivityIntentFilter c;
    public final UE d;
    public final VE e;
    public ConnectivityManager.NetworkCallback f;
    public final LE g;
    public SE h;
    public final NetworkRequest i;
    public boolean j;
    public TE k;
    public boolean l;
    public final boolean m;
    public boolean n;

    /* JADX WARN: Type inference failed for: r3v4, types: [org.chromium.net.NetworkChangeNotifierAutoDetect$NetworkConnectivityIntentFilter] */
    public WE(UE ue, VE ve) {
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.constructor");
        try {
            Looper myLooper = Looper.myLooper();
            this.a = myLooper;
            this.b = new Handler(myLooper);
            this.d = ue;
            this.g = new LE(AbstractC0721ah.a);
            int i = Build.VERSION.SDK_INT;
            this.h = new SE(this);
            this.i = new NetworkRequest.Builder().addCapability(12).removeCapability(15).build();
            if (i >= 30) {
                this.f = new KE(this);
            } else {
                this.f = new ME(this);
            }
            i();
            this.c = new IntentFilter() { // from class: org.chromium.net.NetworkChangeNotifierAutoDetect$NetworkConnectivityIntentFilter
                {
                    addAction("android.net.conn.CONNECTIVITY_CHANGE");
                }
            };
            this.l = false;
            this.m = false;
            this.e = ve;
            ve.d(this);
            this.m = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public static int a(int i, int i2) {
        if (i != 0) {
            if (i != 1) {
                if (i != 4 && i != 5) {
                    if (i != 6) {
                        if (i == 7) {
                            return 7;
                        }
                        if (i == 9) {
                            return 1;
                        }
                        return 0;
                    }
                    return 5;
                }
            } else {
                return 2;
            }
        }
        if (i2 != 20) {
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return 3;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return 4;
                case 13:
                    return 5;
                default:
                    return 0;
            }
        }
        return 8;
    }

    public static Network[] d(LE le, Network network) {
        GE c;
        Network[] allNetworks = le.a.getAllNetworks();
        if (allNetworks == null) {
            allNetworks = new Network[0];
        }
        int i = 0;
        for (Network network2 : allNetworks) {
            if (!network2.equals(network) && (c = le.c(network2)) != null && c.a(12)) {
                if (c.b(4)) {
                    if (LE.g(network2)) {
                        return new Network[]{network2};
                    }
                } else {
                    allNetworks[i] = network2;
                    i++;
                }
            }
        }
        return (Network[]) Arrays.copyOf(allNetworks, i);
    }

    public final void b() {
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.connectionTypeChanged");
        try {
            c(this.g.e());
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (r7.g.equals(r0.g) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(WV.TE r7) {
        /*
            r6 = this;
            int r0 = r7.b()
            WV.TE r1 = r6.k
            int r1 = r1.b()
            WV.UE r2 = r6.d
            if (r0 != r1) goto L2c
            WV.TE r0 = r6.k
            java.lang.String r0 = r0.e
            java.lang.String r1 = r7.e
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            WV.TE r0 = r6.k
            boolean r1 = r0.f
            boolean r3 = r7.f
            if (r3 != r1) goto L2c
            java.lang.String r0 = r0.g
            java.lang.String r1 = r7.g
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L33
        L2c:
            int r0 = r7.b()
            r2.b(r0)
        L33:
            int r0 = r7.b()
            WV.TE r1 = r6.k
            int r1 = r1.b()
            if (r0 != r1) goto L4b
            int r0 = r7.a()
            WV.TE r1 = r6.k
            int r1 = r1.a()
            if (r0 == r1) goto L52
        L4b:
            int r0 = r7.a()
            r2.e(r0)
        L52:
            r0 = 1
            r1 = 2
            boolean r3 = r7.d
            if (r3 == 0) goto L5a
            r4 = r1
            goto L5b
        L5a:
            r4 = r0
        L5b:
            WV.TE r5 = r6.k
            boolean r5 = r5.d
            if (r5 == 0) goto L63
            r5 = r1
            goto L64
        L63:
            r5 = r0
        L64:
            if (r4 == r5) goto L6c
            if (r3 == 0) goto L69
            r0 = r1
        L69:
            r2.g(r0)
        L6c:
            r6.k = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.WE.c(WV.TE):void");
    }

    public final TE e() {
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.getCurrentNetworkState");
        try {
            TE te = this.k;
            Trace.endSection();
            return te;
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final long[] f() {
        LE le = this.g;
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.getNetworksAndTypes");
        try {
            Network[] d = d(le, null);
            long[] jArr = new long[d.length * 2];
            int i = 0;
            for (Network network : d) {
                int i2 = i + 1;
                jArr[i] = network.getNetworkHandle();
                i += 2;
                jArr[i2] = le.a(r5);
            }
            Trace.endSection();
            return jArr;
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final void g(final Runnable runnable) {
        if (this.a == Looper.myLooper()) {
            runnable.run();
        } else {
            this.b.post(new Runnable() { // from class: WV.IE
                @Override // java.lang.Runnable
                public final void run() {
                    if (WE.this.j) {
                        runnable.run();
                    }
                }
            });
        }
    }

    public final void h() {
        if (!this.j) {
            return;
        }
        this.j = false;
        SE se = this.h;
        LE le = this.g;
        if (se != null) {
            le.a.unregisterNetworkCallback(se);
        }
        ConnectivityManager.NetworkCallback networkCallback = this.f;
        if (networkCallback != null) {
            le.a.unregisterNetworkCallback(networkCallback);
        } else {
            AbstractC0721ah.a.unregisterReceiver(this);
        }
    }

    public final void i() {
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.updateCurrentNetworkState");
        try {
            this.k = this.g.e();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        g(new JE(this));
    }
}
