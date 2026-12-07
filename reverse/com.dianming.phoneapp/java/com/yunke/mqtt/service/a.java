package com.yunke.mqtt.service;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.mqtt.service.MqttKeepAliveService a;

    public synthetic a(com.yunke.mqtt.service.MqttKeepAliveService p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.mqtt.service.MqttKeepAliveService.c(this.a);
        return;
    }
}
