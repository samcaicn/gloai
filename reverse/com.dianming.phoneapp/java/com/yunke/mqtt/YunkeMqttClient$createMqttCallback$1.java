package com.yunke.mqtt;
public final class YunkeMqttClient$createMqttCallback$1 implements org.eclipse.paho.client.mqttv3.MqttCallback {
    final synthetic com.yunke.mqtt.YunkeMqttClient a;

    YunkeMqttClient$createMqttCallback$1(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public void connectionLost(Throwable p3)
    {
        com.yunke.mqtt.YunkeMqttClient.B(this.a, com.yunke.mqtt.MqttConnectionState.f);
        com.yunke.mqtt.callback.MqttConnectionCallback v0_2 = com.yunke.mqtt.YunkeMqttClient.i(this.a);
        if (v0_2 != null) {
            v0_2.d(p3);
        }
        com.yunke.mqtt.YunkeMqttClient.A(this.a);
        com.yunke.mqtt.YunkeMqttClient.z(this.a);
        return;
    }

    public void deliveryComplete(org.eclipse.paho.client.mqttv3.IMqttDeliveryToken p1)
    {
        return;
    }

    public void messageArrived(String p9, org.eclipse.paho.client.mqttv3.MqttMessage p10)
    {
        if ((p9 != null) && (p10 != null)) {
            this.a.hashCode();
            p10.getId();
            p10.getQos();
            p10.isRetained();
            p10.isDuplicate();
            com.yunke.mqtt.callback.MqttMessageCallback v0_7 = p10.getPayload();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "message.payload");
            String v1_2 = new String(v0_7, kotlin.text.Charsets.UTF_8);
            com.yunke.mqtt.callback.MqttMessageCallback v0_0 = p10.getQos();
            String v2_2 = new StringBuilder();
            v2_2.append(p9);
            v2_2.append(":");
            v2_2.append(v1_2);
            v2_2.append(":");
            v2_2.append(v0_0);
            com.yunke.mqtt.callback.MqttMessageCallback v0_2 = v2_2.toString();
            String v2_3 = System.currentTimeMillis();
            Long v4_3 = ((Long) com.yunke.mqtt.YunkeMqttClient.q(this.a).get(v0_2));
            if ((v4_3 == null) || ((v2_3 - v4_3.longValue()) >= com.yunke.mqtt.YunkeMqttClient.n(this.a))) {
                com.yunke.mqtt.YunkeMqttClient.q(this.a).put(v0_2, Long.valueOf(v2_3));
                com.yunke.mqtt.YunkeMqttClient.e(this.a, v2_3);
                com.yunke.mqtt.utils.NetworkUtils.a.m(v1_2, this.a.P());
                com.yunke.mqtt.callback.MqttMessageCallback v0_6 = com.yunke.mqtt.YunkeMqttClient.m(this.a);
                if (v0_6 != null) {
                    v0_6.a(p9, p10);
                }
            } else {
                return;
            }
        }
        return;
    }
}
