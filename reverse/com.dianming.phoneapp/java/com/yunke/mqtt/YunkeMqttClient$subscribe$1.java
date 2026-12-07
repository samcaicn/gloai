package com.yunke.mqtt;
public final class YunkeMqttClient$subscribe$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    final synthetic String a;
    final synthetic com.yunke.mqtt.YunkeMqttClient b;
    final synthetic int c;

    YunkeMqttClient$subscribe$1(String p1, com.yunke.mqtt.YunkeMqttClient p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p1, Throwable p2)
    {
        return;
    }

    public void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p3)
    {
        java.util.Objects.toString(com.yunke.mqtt.YunkeMqttClient.s(this.b));
        com.yunke.mqtt.YunkeMqttClient.s(this.b).put(this.a, Integer.valueOf(this.c));
        return;
    }
}
