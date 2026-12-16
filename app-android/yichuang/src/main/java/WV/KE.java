package WV;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KE extends ConnectivityManager.NetworkCallback {
    public LinkProperties a;
    public GE b;
    public final /* synthetic */ WE c;

    public KE(WE we) {
        this.c = we;
    }

    public final TE a(Network network) {
        int i;
        int i2;
        int i3;
        int i4 = -1;
        if (!this.b.b(1) && !this.b.b(5)) {
            boolean b = this.b.b(0);
            WE we = this.c;
            if (b) {
                NetworkInfo f = we.g.f(network);
                if (f != null) {
                    i4 = f.getSubtype();
                }
                i2 = i4;
                i = 0;
            } else {
                if (this.b.b(3)) {
                    i3 = 9;
                } else if (this.b.b(2)) {
                    i3 = 7;
                } else if (this.b.b(4)) {
                    NetworkInfo d = we.g.d(network);
                    if (d != null) {
                        i3 = d.getType();
                    } else {
                        i3 = 17;
                    }
                } else {
                    i = -1;
                    i2 = -1;
                }
                i = i3;
            }
            return new TE(true, i, i2, !this.b.a(11), String.valueOf(network.getNetworkHandle()), this.a.isPrivateDnsActive(), this.a.getPrivateDnsServerName());
        }
        i = 1;
        i2 = -1;
        return new TE(true, i, i2, !this.b.a(11), String.valueOf(network.getNetworkHandle()), this.a.isPrivateDnsActive(), this.a.getPrivateDnsServerName());
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.a = null;
        this.b = null;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        this.b = new GE(networkCapabilities);
        WE we = this.c;
        if (we.j && this.a != null) {
            we.c(a(network));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a = linkProperties;
        WE we = this.c;
        if (we.j && linkProperties != null && this.b != null) {
            we.c(a(network));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.a = null;
        this.b = null;
        WE we = this.c;
        if (we.j) {
            we.c(new TE(false, -1, -1, false, null, false, ""));
        }
    }
}
