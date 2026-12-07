package com.yunke.mqtt;
public final class YunkeMqttClient$unsubscribe$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    final synthetic String a;
    final synthetic com.yunke.mqtt.YunkeMqttClient b;

    YunkeMqttClient$unsubscribe$1(String p1, com.yunke.mqtt.YunkeMqttClient p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p1, Throwable p2)
    {
        return;
    }

    public void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p2)
    {
        com.yunke.mqtt.YunkeMqttClient.s(this.b).remove(this.a);
        return;
    }
}
