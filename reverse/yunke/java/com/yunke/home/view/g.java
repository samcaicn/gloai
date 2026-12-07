package com.yunke.home.view;
public final synthetic class g implements java.lang.Runnable {
    public final synthetic com.yunke.home.view.DownloadProgress a;
    public final synthetic int b;

    public synthetic g(com.yunke.home.view.DownloadProgress p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.view.DownloadProgress.a(this.a, this.b);
        return;
    }
}
