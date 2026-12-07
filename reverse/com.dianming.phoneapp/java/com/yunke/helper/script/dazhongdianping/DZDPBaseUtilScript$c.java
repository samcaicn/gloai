package com.yunke.helper.script.dazhongdianping;
final class DZDPBaseUtilScript$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    int f;
    synthetic Object g;
    final synthetic com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript h;
    int i;

    DZDPBaseUtilScript$c(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p1, kotlin.coroutines.Continuation p2)
    {
        this.h = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.i = (this.i | -2147483648);
        return this.h.g(this);
    }
}
