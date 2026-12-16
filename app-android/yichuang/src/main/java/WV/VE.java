package WV;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Trace;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class VE {
    public WE a;

    public void b() {
        e();
    }

    public abstract void c();

    public abstract void d(WE we);

    public final void e() {
        NetworkRequest networkRequest;
        SE se;
        C1670pR c;
        boolean z;
        WE we = this.a;
        we.getClass();
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.register");
        try {
            if (we.j) {
                we.b();
                Trace.endSection();
                return;
            }
            boolean z2 = we.m;
            if (z2) {
                we.b();
            }
            ConnectivityManager.NetworkCallback networkCallback = we.f;
            Handler handler = we.b;
            LE le = we.g;
            if (networkCallback != null) {
                try {
                    le.a.registerDefaultNetworkCallback(networkCallback, handler);
                } catch (RuntimeException unused) {
                    we.f = null;
                }
            }
            if (we.f == null) {
                if (AbstractC0721ah.c(AbstractC0721ah.a, we, we.c) != null) {
                    z = true;
                } else {
                    z = false;
                }
                we.l = z;
            }
            we.j = true;
            SE se2 = we.h;
            if (se2 != null) {
                se2.a();
                try {
                    networkRequest = we.i;
                    se = we.h;
                    le.getClass();
                    c = C1670pR.c();
                } catch (RuntimeException unused2) {
                    we.n = true;
                    we.h = null;
                }
                try {
                    le.a.registerNetworkCallback(networkRequest, se, handler);
                    c.close();
                    if (!we.n && z2) {
                        Network[] d = WE.d(le, null);
                        long[] jArr = new long[d.length];
                        for (int i = 0; i < d.length; i++) {
                            jArr[i] = d[i].getNetworkHandle();
                        }
                        we.d.c(jArr);
                    }
                } catch (Throwable th) {
                    try {
                        c.close();
                    } catch (Throwable unused3) {
                    }
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable unused4) {
            }
            throw th2;
        }
    }
}
