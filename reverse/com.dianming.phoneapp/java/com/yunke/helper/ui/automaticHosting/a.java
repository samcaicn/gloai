package com.yunke.helper.ui.automaticHosting;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic android.content.Context a;
    public final synthetic com.yunke.entity.YunkeDataEntity b;

    public synthetic a(android.content.Context p1, com.yunke.entity.YunkeDataEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil$getNewTask$1.a(this.a, this.b);
        return;
    }
}
