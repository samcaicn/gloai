package com.yunke.helper.autoTask;
public final synthetic class k implements java.lang.Runnable {
    public final synthetic android.content.Context a;
    public final synthetic String b;
    public final synthetic String c;
    public final synthetic String d;
    public final synthetic com.yunke.repository.db.table.AggregateChatModel e;
    public final synthetic int f;

    public synthetic k(android.content.Context p1, String p2, String p3, String p4, com.yunke.repository.db.table.AggregateChatModel p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.MessageReplyUtil.a(this.a, this.b, this.c, this.d, this.e, this.f);
        return;
    }
}
