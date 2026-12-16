package org.chromium.android_webview;

import J.N;
import WV.AbstractC0721ah;
import WV.E8;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AwPacProcessor {
    public final long a = N.J(2);
    public Network b;
    public E8 c;

    public final void a(Network network, LinkProperties linkProperties) {
        long j;
        ArrayList arrayList = new ArrayList();
        if (network != null && linkProperties != null) {
            j = network.getNetworkHandle();
            Iterator<LinkAddress> it = linkProperties.getLinkAddresses().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getAddress().getHostAddress());
            }
        } else {
            j = 0;
        }
        N.VJJO(2, this.a, j, arrayList);
    }

    public void destroy() {
        if (this.c != null) {
            ((ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")).unregisterNetworkCallback(this.c);
            this.c = null;
        }
        N.VJO(12, this.a, this);
    }

    public Network getNetwork() {
        return this.b;
    }

    public String makeProxyRequest(String str) {
        return (String) N.OJOO(2, this.a, this, str);
    }

    public void setNetwork(Network network) {
        this.b = network;
        if (network != null) {
            if (this.c == null) {
                this.c = new E8(this);
                ((ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")).registerNetworkCallback(new NetworkRequest.Builder().build(), this.c);
            }
        } else if (this.c != null) {
            ((ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")).unregisterNetworkCallback(this.c);
            this.c = null;
        }
        a(network, ((ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")).getLinkProperties(network));
    }

    public boolean setProxyScript(String str) {
        return N.ZJOO(0, this.a, this, str);
    }
}
