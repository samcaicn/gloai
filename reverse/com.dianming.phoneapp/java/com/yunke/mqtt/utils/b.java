package com.yunke.mqtt.utils;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;

    public synthetic b(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.mqtt.utils.NetworkUtils.a(this.a, this.b);
        return;
    }
}
