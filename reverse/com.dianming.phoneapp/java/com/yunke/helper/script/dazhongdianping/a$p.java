package com.yunke.helper.script.dazhongdianping;
final class a$p extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.dazhongdianping.a c;
    int d;

    a$p(com.yunke.helper.script.dazhongdianping.a p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.dazhongdianping.a.V(this.c, this);
    }
}
