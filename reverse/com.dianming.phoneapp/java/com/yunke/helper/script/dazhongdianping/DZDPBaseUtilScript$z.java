package com.yunke.helper.script.dazhongdianping;
final class DZDPBaseUtilScript$z extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript b;
    int c;

    DZDPBaseUtilScript$z(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return this.b.N(0, this);
    }
}
