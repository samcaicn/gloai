package com.yunke.helper.mqtt;
public final synthetic class c implements com.yunke.mqtt.callback.MqttMessageCallback {
    public final synthetic com.yunke.helper.mqtt.d a;

    public synthetic c(com.yunke.helper.mqtt.d p1)
    {
        this.a = p1;
        return;
    }

    public final void a(String p2, org.eclipse.paho.client.mqttv3.MqttMessage p3)
    {
        com.yunke.helper.mqtt.d.a(this.a, p2, p3);
        return;
    }
}
