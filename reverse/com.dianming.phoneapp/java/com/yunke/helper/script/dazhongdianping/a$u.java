package com.yunke.helper.script.dazhongdianping;
final class a$u extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.dazhongdianping.a b;
    int c;

    a$u(com.yunke.helper.script.dazhongdianping.a p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.dazhongdianping.a.a0(this.b, 0, this);
    }
}
