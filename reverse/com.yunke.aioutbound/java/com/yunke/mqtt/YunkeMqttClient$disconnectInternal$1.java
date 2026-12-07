package com.yunke.mqtt;
public final class YunkeMqttClient$disconnectInternal$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {

    public final void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p1, Throwable p2)
    {
        wk4.a.g("YunkeMqttClient");
        int v0_2 = new Object[0];
        mi4.c(v0_2);
        this = com.yunke.mqtt.YunkeMqttClient.p;
        throw 0;
    }

    public final void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p1)
    {
        wk4.a.g("YunkeMqttClient");
        int v0_2 = new Object[0];
        mi4.d(v0_2);
        this = com.yunke.mqtt.YunkeMqttClient.p;
        throw 0;
    }
}
