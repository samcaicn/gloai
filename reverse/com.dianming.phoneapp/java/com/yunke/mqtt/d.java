package com.yunke.mqtt;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic com.yunke.mqtt.YunkeMqttClient a;

    public synthetic d(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.mqtt.YunkeMqttClient.b(this.a);
        return;
    }
}
