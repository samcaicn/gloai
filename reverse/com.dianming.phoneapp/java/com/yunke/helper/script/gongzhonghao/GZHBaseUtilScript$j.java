package com.yunke.helper.script.gongzhonghao;
final class GZHBaseUtilScript$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript b;
    int c;

    GZHBaseUtilScript$j(com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return this.b.p(0, this);
    }
}
