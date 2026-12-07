package com.yunke.mqtt;
public final class YunkeMqttClient$connectInternal$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    final synthetic com.yunke.mqtt.YunkeMqttClient a;

    YunkeMqttClient$connectInternal$1(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p2, Throwable p3)
    {
        com.yunke.mqtt.YunkeMqttClient.B(this.a, com.yunke.mqtt.MqttConnectionState.e);
        com.yunke.mqtt.YunkeMqttClient v2_9 = com.yunke.mqtt.YunkeMqttClient.i(this.a);
        if (v2_9 != null) {
            v2_9.a(p3);
        }
        if (!com.yunke.mqtt.YunkeMqttClient.v(this.a)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(String.valueOf(p3), "无权连接 (5)")) {
                com.yunke.mqtt.YunkeMqttClient v2_5 = com.yunke.mqtt.YunkeMqttClient.r(this.a);
                if (v2_5 != null) {
                    v2_5.u();
                }
            }
            com.yunke.mqtt.YunkeMqttClient.z(this.a);
            return;
        } else {
            com.yunke.mqtt.YunkeMqttClient.v(this.a);
            return;
        }
    }

    public void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p8)
    {
        com.yunke.mqtt.YunkeMqttClient.B(this.a, com.yunke.mqtt.MqttConnectionState.c);
        com.yunke.mqtt.manager.ReconnectManager v8_17 = com.yunke.mqtt.YunkeMqttClient.i(this.a);
        if (v8_17 != null) {
            v8_17.onConnected();
        }
        com.yunke.mqtt.YunkeMqttClient.w(this.a);
        java.util.Objects.toString(com.yunke.mqtt.YunkeMqttClient.s(this.a).keySet());
        com.yunke.mqtt.service.MqttKeepAliveService.q.b(com.yunke.mqtt.YunkeMqttClient.j(this.a), com.yunke.mqtt.YunkeMqttClient.g(this.a), com.yunke.mqtt.YunkeMqttClient.t(this.a), com.yunke.mqtt.YunkeMqttClient.p(this.a), com.yunke.mqtt.YunkeMqttClient.u(this.a), com.yunke.mqtt.YunkeMqttClient.l(this.a));
        if (com.yunke.mqtt.YunkeMqttClient.h(this.a).q()) {
            com.yunke.mqtt.YunkeMqttClient.y(this.a);
        }
        com.yunke.mqtt.manager.ReconnectManager v8_16 = com.yunke.mqtt.YunkeMqttClient.r(this.a);
        if (v8_16 != null) {
            v8_16.v();
        }
        return;
    }
}
