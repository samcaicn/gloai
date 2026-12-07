package com.yunke.helper.ui;
public final synthetic class v5 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.RequestLoadingErrorDialog a;

    public synthetic v5(com.yunke.helper.ui.RequestLoadingErrorDialog p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        this.a.cancel();
        return;
    }
}
