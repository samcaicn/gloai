package com.yunke.helper.assistreply;
public final synthetic class g implements java.lang.Runnable {
    public final synthetic android.content.Context a;
    public final synthetic String b;

    public synthetic g(android.content.Context p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.assistreply.AssistReplyManager.c(this.a, this.b);
        return;
    }
}
