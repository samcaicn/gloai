package com.yunke.view;
public final synthetic class g implements java.lang.Runnable {
    public final synthetic com.yunke.view.SmartProgressBar a;
    public final synthetic float b;

    public synthetic g(com.yunke.view.SmartProgressBar p1, float p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.view.SmartProgressBar.d(this.a, this.b);
        return;
    }
}
