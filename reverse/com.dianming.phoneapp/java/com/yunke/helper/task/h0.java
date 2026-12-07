package com.yunke.helper.task;
public final synthetic class h0 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic int b;
    public final synthetic com.yunke.repository.db.table.WechatFriendInformationModel c;
    public final synthetic int d;

    public synthetic h0(String p1, int p2, com.yunke.repository.db.table.WechatFriendInformationModel p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.j(this.a, this.b, this.c, this.d);
        return;
    }
}
