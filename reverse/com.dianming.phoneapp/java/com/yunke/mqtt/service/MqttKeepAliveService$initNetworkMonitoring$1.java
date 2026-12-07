package com.yunke.mqtt.service;
public final class MqttKeepAliveService$initNetworkMonitoring$1 extends android.net.ConnectivityManager$NetworkCallback {
    final synthetic com.yunke.mqtt.service.MqttKeepAliveService a;

    MqttKeepAliveService$initNetworkMonitoring$1(com.yunke.mqtt.service.MqttKeepAliveService p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.mqtt.service.MqttKeepAliveService p0)
    {
        com.yunke.mqtt.service.MqttKeepAliveService$initNetworkMonitoring$1.b(p0);
        return;
    }

    private static final void b(com.yunke.mqtt.service.MqttKeepAliveService p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.mqtt.service.MqttKeepAliveService.d(p1);
        return;
    }

    public void onAvailable(android.net.Network p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "network");
        super.onAvailable(p7);
        com.yunke.mqtt.service.MqttKeepAliveService v0_2 = System.currentTimeMillis();
        if ((v0_2 - com.yunke.mqtt.service.MqttKeepAliveService.f(this.a)) > 6000) {
            com.yunke.mqtt.service.MqttKeepAliveService.i(this.a, v0_2);
            com.yunke.mqtt.service.MqttKeepAliveService.e(this.a).postDelayed(new com.yunke.mqtt.service.d(this.a), 4000);
        }
        return;
    }

    public void onCapabilitiesChanged(android.net.Network p2, android.net.NetworkCapabilities p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "network");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "networkCapabilities");
        super.onCapabilitiesChanged(p2, p3);
        p3.hasCapability(12);
        p3.hasTransport(1);
        p3.hasTransport(0);
        return;
    }

    public void onLost(android.net.Network p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "network");
        super.onLost(p2);
        com.yunke.mqtt.MqttConnectionState v2_2 = com.yunke.mqtt.service.MqttKeepAliveService.g(this.a);
        if (v2_2 != null) {
            java.util.Objects.toString(v2_2.R());
        }
        return;
    }
}
