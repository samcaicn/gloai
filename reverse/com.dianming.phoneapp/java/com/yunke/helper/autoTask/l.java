package com.yunke.helper.autoTask;
public final synthetic class l implements java.util.function.IntConsumer {
    public final synthetic StringBuilder a;

    public synthetic l(StringBuilder p1)
    {
        this.a = p1;
        return;
    }

    public final void accept(int p2)
    {
        com.yunke.helper.autoTask.NotifyFriendRequestSession.a(this.a, p2);
        return;
    }
}
