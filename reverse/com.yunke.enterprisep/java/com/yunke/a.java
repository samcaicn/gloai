package com.yunke;
public final synthetic class a implements java.io.FilenameFilter {
    public final synthetic java.io.File a;

    public synthetic a(java.io.File p1)
    {
        this.a = p1;
        return;
    }

    public final boolean accept(java.io.File p2, String p3)
    {
        return com.yunke.HeartBeatReceiver.a(this.a, p2, p3);
    }
}
