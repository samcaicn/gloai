package com.yunke.helper.ui.newMain.material;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic android.content.Context a;
    public final synthetic String b;
    public final synthetic kotlin.jvm.functions.Function1 c;

    public synthetic f(android.content.Context p1, String p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$2.a(this.a, this.b, this.c);
        return;
    }
}
