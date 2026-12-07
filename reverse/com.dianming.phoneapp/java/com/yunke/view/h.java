package com.yunke.view;
public final synthetic class h implements java.lang.Runnable {
    public final synthetic com.yunke.view.SmartProgressBar a;
    public final synthetic float b;
    public final synthetic long c;

    public synthetic h(com.yunke.view.SmartProgressBar p1, float p2, long p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.view.SmartProgressBar.c(this.a, this.b, this.c);
        return;
    }
}
