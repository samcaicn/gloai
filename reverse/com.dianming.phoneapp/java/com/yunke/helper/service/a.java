package com.yunke.helper.service;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.helper.service.BackgroundService a;
    public final synthetic com.yunke.entity.DataEntity b;

    public synthetic a(com.yunke.helper.service.BackgroundService p1, com.yunke.entity.DataEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.service.BackgroundService$getFunctionalFrequency$1.a(this.a, this.b);
        return;
    }
}
