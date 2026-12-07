package com.yunke.helper.appwidget.glance.action;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic android.content.Context a;
    public final synthetic String b;

    public synthetic a(android.content.Context p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.a(this.a, this.b);
        return;
    }
}
