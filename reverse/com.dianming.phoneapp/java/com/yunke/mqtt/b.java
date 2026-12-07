package com.yunke.mqtt;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.mqtt.YunkeMqttClient a;

    public synthetic b(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.mqtt.YunkeMqttClient.c(this.a);
        return;
    }
}
