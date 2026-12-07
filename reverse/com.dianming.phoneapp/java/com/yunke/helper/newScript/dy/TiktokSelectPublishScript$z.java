package com.yunke.helper.newScript.dy;
final class TiktokSelectPublishScript$z extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.newScript.dy.TiktokSelectPublishScript b;
    int c;

    TiktokSelectPublishScript$z(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.A(this);
    }
}
