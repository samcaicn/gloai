package org.chromium.content.browser;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1663pK;
import WV.K2;
import WV.UE;
import WV.WE;
import android.os.Process;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BackgroundSyncNetworkObserver implements UE {
    public static BackgroundSyncNetworkObserver e;
    public WE a;
    public ArrayList b;
    public int c;
    public boolean d;

    /* JADX WARN: Type inference failed for: r0v2, types: [org.chromium.content.browser.BackgroundSyncNetworkObserver, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, WV.VE] */
    public static BackgroundSyncNetworkObserver createObserver(long j) {
        if (e == null) {
            ?? obj = new Object();
            obj.b = new ArrayList();
            e = obj;
        }
        BackgroundSyncNetworkObserver backgroundSyncNetworkObserver = e;
        backgroundSyncNetworkObserver.getClass();
        if (K2.a(AbstractC0721ah.a, "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
            if (backgroundSyncNetworkObserver.a == null) {
                backgroundSyncNetworkObserver.a = new WE(backgroundSyncNetworkObserver, new Object());
                AbstractC1663pK.c("BackgroundSync.NetworkObserver.HasPermission", true);
            }
            backgroundSyncNetworkObserver.b.add(Long.valueOf(j));
            backgroundSyncNetworkObserver.a.i();
            N.VIJO(12, backgroundSyncNetworkObserver.a.e().b(), j, backgroundSyncNetworkObserver);
        } else {
            AbstractC1663pK.c("BackgroundSync.NetworkObserver.HasPermission", false);
        }
        return e;
    }

    @Override // WV.UE
    public final void a(int i, long j) {
        h(i);
    }

    @Override // WV.UE
    public final void b(int i) {
        h(i);
    }

    @Override // WV.UE
    public final void d(long j) {
        this.a.i();
        h(this.a.e().b());
    }

    public final void h(int i) {
        if (!this.d || i != this.c) {
            this.d = true;
            this.c = i;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                N.VIJO(12, i, ((Long) obj).longValue(), this);
            }
        }
    }

    public final void removeObserver(long j) {
        WE we;
        ArrayList arrayList = this.b;
        arrayList.remove(Long.valueOf(j));
        if (arrayList.size() == 0 && (we = this.a) != null) {
            we.e.c();
            we.h();
            this.a = null;
        }
    }

    @Override // WV.UE
    public final void c(long[] jArr) {
    }

    @Override // WV.UE
    public final void e(int i) {
    }

    @Override // WV.UE
    public final void f(long j) {
    }

    @Override // WV.UE
    public final void g(int i) {
    }
}
