package com.yunke.helper.ui.newMain.material;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic android.app.Activity b;
    public final synthetic java.util.ArrayList c;
    public final synthetic kotlin.jvm.functions.Function1 d;

    public synthetic a(String p1, android.app.Activity p2, java.util.ArrayList p3, kotlin.jvm.functions.Function1 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$download$3.a(this.a, this.b, this.c, this.d);
        return;
    }
}
