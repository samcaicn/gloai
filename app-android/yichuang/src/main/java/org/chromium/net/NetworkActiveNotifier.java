package org.chromium.net;

import J.N;
import WV.AbstractC0721ah;
import android.net.ConnectivityManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NetworkActiveNotifier implements ConnectivityManager.OnNetworkActiveListener {
    public final ConnectivityManager a = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity");
    public final long b;
    public boolean c;

    public NetworkActiveNotifier(long j) {
        this.b = j;
    }

    public static NetworkActiveNotifier build(long j) {
        return new NetworkActiveNotifier(j);
    }

    public final void disableNotifications() {
        this.c = false;
        this.a.removeDefaultNetworkActiveListener(this);
    }

    public final void enableNotifications() {
        this.c = true;
        this.a.addDefaultNetworkActiveListener(this);
    }

    public final void fakeDefaultNetworkActive() {
        if (this.c) {
            onNetworkActive();
        }
    }

    public final boolean isDefaultNetworkActive() {
        return this.a.isDefaultNetworkActive();
    }

    @Override // android.net.ConnectivityManager.OnNetworkActiveListener
    public final void onNetworkActive() {
        N.VJ(80, this.b);
    }
}
