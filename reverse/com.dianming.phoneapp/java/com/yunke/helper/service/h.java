package com.yunke.helper.service;
public final synthetic class h implements java.lang.Runnable {
    public final synthetic com.yunke.helper.service.TransferCallbackService a;
    public final synthetic CharSequence b;

    public synthetic h(com.yunke.helper.service.TransferCallbackService p1, CharSequence p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.service.TransferCallbackService.a(this.a, this.b);
        return;
    }
}
