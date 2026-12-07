package com.yunke.mqtt.manager;
public final class ReconnectManager$registerNetworkCallback$callback$1 extends android.net.ConnectivityManager$NetworkCallback {
    public static final synthetic int b;
    public final synthetic com.yunke.mqtt.manager.ReconnectManager a;

    public ReconnectManager$registerNetworkCallback$callback$1(com.yunke.mqtt.manager.ReconnectManager p1)
    {
        this.a = p1;
        return;
    }

    public final void onAvailable(android.net.Network p1)
    {
        p1.getClass();
        return;
    }

    public final void onCapabilitiesChanged(android.net.Network p2, android.net.NetworkCapabilities p3)
    {
        p2.getClass();
        p3.getClass();
        if ((p3.hasCapability(12)) && (p3.hasCapability(16))) {
            com.yunke.mqtt.manager.ReconnectManager v1_1 = this.a;
            v1_1.b.post(new vr3(v1_1, 3));
        }
        return;
    }
}
