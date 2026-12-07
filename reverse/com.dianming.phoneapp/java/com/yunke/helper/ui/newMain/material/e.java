package com.yunke.helper.ui.newMain.material;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic java.util.List a;
    public final synthetic kotlin.jvm.functions.Function1 b;

    public synthetic e(java.util.List p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$1.a(this.a, this.b);
        return;
    }
}
