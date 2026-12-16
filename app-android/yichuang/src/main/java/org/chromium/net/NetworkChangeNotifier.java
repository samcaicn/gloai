package org.chromium.net;

import J.N;
import WV.AbstractC1410lN;
import WV.C1339kG;
import WV.C1403lG;
import WV.HE;
import WV.Q6;
import WV.TE;
import WV.VE;
import WV.WE;
import android.net.Network;
import android.os.Trace;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NetworkChangeNotifier {
    public static NetworkChangeNotifier f;
    public WE c;
    public int d = 0;
    public int e = 0;
    public final ArrayList a = new ArrayList();
    public final C1403lG b = new C1403lG();

    public static void fakeConnectionCostChanged(int i) {
        setAutoDetectConnectivityState(false);
        f.a(i);
    }

    public static void fakeConnectionSubtypeChanged(int i) {
        setAutoDetectConnectivityState(false);
        f.b(i);
    }

    public static void fakeDefaultNetwork(long j, int i) {
        setAutoDetectConnectivityState(false);
        f.c(i, j);
    }

    public static void fakeNetworkConnected(long j, int i) {
        int i2 = 0;
        setAutoDetectConnectivityState(false);
        NetworkChangeNotifier networkChangeNotifier = f;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long j2 = j;
            int i3 = i;
            N.VIJJO(6, i3, ((Long) obj).longValue(), j2, networkChangeNotifier);
            i = i3;
            j = j2;
        }
    }

    public static void fakeNetworkDisconnected(long j) {
        int i = 0;
        setAutoDetectConnectivityState(false);
        NetworkChangeNotifier networkChangeNotifier = f;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long j2 = j;
            N.VJJO(13, ((Long) obj).longValue(), j2, networkChangeNotifier);
            j = j2;
        }
    }

    public static void fakeNetworkSoonToBeDisconnected(long j) {
        int i = 0;
        setAutoDetectConnectivityState(false);
        NetworkChangeNotifier networkChangeNotifier = f;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long j2 = j;
            N.VJJO(14, ((Long) obj).longValue(), j2, networkChangeNotifier);
            j = j2;
        }
    }

    public static void fakePurgeActiveNetworkList(long[] jArr) {
        int i = 0;
        setAutoDetectConnectivityState(false);
        NetworkChangeNotifier networkChangeNotifier = f;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            N.VJOO(29, ((Long) obj).longValue(), networkChangeNotifier, jArr);
        }
    }

    public static void forceConnectivityState(boolean z) {
        boolean z2;
        int i = 0;
        setAutoDetectConnectivityState(false);
        NetworkChangeNotifier networkChangeNotifier = f;
        if (networkChangeNotifier.d != 6) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            if (!z) {
                i = 6;
            }
            networkChangeNotifier.d = i;
            networkChangeNotifier.c(i, networkChangeNotifier.getCurrentDefaultNetId());
            networkChangeNotifier.b(!z ? 1 : 0);
        }
    }

    public static NetworkChangeNotifier init() {
        if (f == null) {
            f = new NetworkChangeNotifier();
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, WV.VE] */
    public static void setAutoDetectConnectivityState(boolean z) {
        f.d(z, new Object(), true);
    }

    public final void a(int i) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            N.VIJO(27, i, ((Long) obj).longValue(), this);
        }
    }

    public final void addNativeObserver(long j) {
        this.a.add(Long.valueOf(j));
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            N.VIJO(28, i, ((Long) obj).longValue(), this);
        }
    }

    public final void c(int i, long j) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            NetworkChangeNotifier networkChangeNotifier = this;
            int i3 = i;
            long j2 = j;
            N.VIJJO(5, i3, ((Long) obj).longValue(), j2, networkChangeNotifier);
            i = i3;
            j = j2;
            this = networkChangeNotifier;
        }
        C1403lG c1403lG = this.b;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        if (!a.hasNext()) {
            return;
        }
        a.next().getClass();
        throw new ClassCastException();
    }

    public final void d(boolean z, VE ve, boolean z2) {
        int i;
        AbstractC1410lN.a("NetworkChangeNotifier.setAutoDetectConnectivityStateInternal");
        try {
            if (z) {
                if (this.c == null) {
                    WE we = new WE(new HE(this), ve);
                    this.c = we;
                    if (z2) {
                        we.i();
                    }
                    TE e = this.c.e();
                    int b = e.b();
                    this.d = b;
                    c(b, getCurrentDefaultNetId());
                    if (e.d) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    this.e = i;
                    a(i);
                    b(e.a());
                }
            } else {
                WE we2 = this.c;
                if (we2 != null) {
                    we2.e.c();
                    we2.h();
                    this.c = null;
                }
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

    public final int getCurrentConnectionCost() {
        return this.e;
    }

    /* JADX WARN: Finally extract failed */
    public final int getCurrentConnectionSubtype(boolean z) {
        AbstractC1410lN.a("NetworkChangeNotifier.getCurrentConnectionSubtype");
        try {
            WE we = this.c;
            if (we == null) {
                Trace.endSection();
                return 0;
            }
            if (z) {
                we.i();
            }
            int a = this.c.e().a();
            Trace.endSection();
            return a;
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final int getCurrentConnectionType() {
        return this.d;
    }

    public final long getCurrentDefaultNetId() {
        Network b;
        WE we = this.c;
        if (we == null || (b = we.g.b()) == null) {
            return -1L;
        }
        return b.getNetworkHandle();
    }

    public final long[] getCurrentNetworksAndTypes() {
        long[] f2;
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.getCurrentNetworksAndTypes");
        try {
            WE we = this.c;
            if (we == null) {
                f2 = new long[0];
            } else {
                f2 = we.f();
            }
            Trace.endSection();
            return f2;
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final boolean registerNetworkCallbackFailed() {
        WE we = this.c;
        if (we == null) {
            return false;
        }
        return we.n;
    }

    public final void removeNativeObserver(long j) {
        this.a.remove(Long.valueOf(j));
    }
}
