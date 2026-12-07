package com.yunke.enterprise.service.common.support;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.enterprise.service.common.support.TopObserveManager b;
    public final synthetic android.content.Context c;

    public synthetic c(com.yunke.enterprise.service.common.support.TopObserveManager p1, android.content.Context p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.support.TopObserveManager.a(this.b, this.c);
                return;
            default:
                com.yunke.enterprise.service.common.support.TopObserveManager.e(this.b, this.c);
                return;
        }
    }
}
