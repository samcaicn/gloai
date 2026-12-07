package com.yunke.helper.script.bilibili;
final class BiliBiliBaseUtilScript$t extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript b;
    int c;

    BiliBiliBaseUtilScript$t(com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.y(this);
    }
}
