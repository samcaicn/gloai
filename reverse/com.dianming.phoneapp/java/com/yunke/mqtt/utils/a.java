package com.yunke.mqtt.utils;
public final synthetic class a implements java.util.concurrent.ThreadFactory {

    public synthetic a()
    {
        return;
    }

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.mqtt.utils.NetworkUtils.b(p1);
    }
}
