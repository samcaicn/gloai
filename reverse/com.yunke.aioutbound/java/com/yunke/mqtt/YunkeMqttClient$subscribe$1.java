package com.yunke.mqtt;
public final class YunkeMqttClient$subscribe$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    public final synthetic String a;
    public final synthetic com.yunke.mqtt.YunkeMqttClient b;
    public final synthetic int c;

    public YunkeMqttClient$subscribe$1(String p1, com.yunke.mqtt.YunkeMqttClient p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p1, Throwable p2)
    {
        wk4.a.g("YunkeMqttClient");
        Object[] v0_2 = new Object[0];
        mi4.c(v0_2);
        return;
    }

    public final void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p2)
    {
        wk4.a.g("YunkeMqttClient");
        java.util.concurrent.ConcurrentHashMap v2_2 = this.b.f;
        java.util.Objects.toString(v2_2);
        Integer v0_3 = new Object[0];
        mi4.a(v0_3);
        v2_2.put(this.a, Integer.valueOf(this.c));
        return;
    }
}
