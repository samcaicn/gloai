package com.yunke.mqtt.service;
public final synthetic class b implements java.util.concurrent.ThreadFactory {

    public synthetic b()
    {
        return;
    }

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.mqtt.service.MqttKeepAliveService.b(p1);
    }
}
