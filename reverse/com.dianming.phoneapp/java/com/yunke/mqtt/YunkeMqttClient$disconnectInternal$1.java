package com.yunke.mqtt;
public final class YunkeMqttClient$disconnectInternal$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    final synthetic com.yunke.mqtt.YunkeMqttClient a;

    YunkeMqttClient$disconnectInternal$1(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p1, Throwable p2)
    {
        com.yunke.mqtt.YunkeMqttClient.B(this.a, com.yunke.mqtt.MqttConnectionState.a);
        return;
    }

    public void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p2)
    {
        com.yunke.mqtt.YunkeMqttClient.B(this.a, com.yunke.mqtt.MqttConnectionState.a);
        return;
    }
}
