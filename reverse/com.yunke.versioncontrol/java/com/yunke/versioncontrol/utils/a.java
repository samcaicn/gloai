package com.yunke.versioncontrol.utils;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic String b;
    public final synthetic com.yunke.versioncontrol.model.DownloadInfo c;

    public synthetic a(String p1, com.yunke.versioncontrol.model.DownloadInfo p2, int p3)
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
                com.yunke.versioncontrol.utils.PhoneUtil.b(this.b, this.c);
                return;
            default:
                com.yunke.versioncontrol.utils.PhoneUtil.c(this.b, this.c);
                return;
        }
    }
}
