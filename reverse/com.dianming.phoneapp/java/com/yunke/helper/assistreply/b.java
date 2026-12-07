package com.yunke.helper.assistreply;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic kotlin.jvm.functions.Function0 a;
    public final synthetic boolean b;

    public synthetic b(kotlin.jvm.functions.Function0 p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.b(this.a, this.b);
        return;
    }
}
