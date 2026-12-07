package com.yunke.module_auxiliary.service;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.module_auxiliary.service.CallingService b;

    public synthetic a(com.yunke.module_auxiliary.service.CallingService p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        com.yunke.module_auxiliary.service.CallingService v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.module_auxiliary.service.CallingService.t(v1);
                return;
            case 1:
                com.yunke.module_auxiliary.service.CallingService.o(v1);
                return;
            case 2:
                com.yunke.module_auxiliary.service.CallingService.m(v1);
                return;
            case 3:
                com.yunke.module_auxiliary.service.CallingService.D(v1);
                return;
            case 4:
                com.yunke.module_auxiliary.service.CallingService.B(v1);
                return;
            case 5:
                com.yunke.module_auxiliary.service.CallingService.g(v1);
                return;
            case 6:
                com.yunke.module_auxiliary.service.CallingService.i(v1);
                return;
            case 7:
                com.yunke.module_auxiliary.service.CallingService.k(v1);
                return;
            case 8:
                com.yunke.module_auxiliary.service.CallingService.f(v1);
                return;
            default:
                com.yunke.module_auxiliary.service.CallingService.b(v1);
                return;
        }
    }
}
