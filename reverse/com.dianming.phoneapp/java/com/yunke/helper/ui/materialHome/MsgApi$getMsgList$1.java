package com.yunke.helper.ui.materialHome;
final class MsgApi$getMsgList$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.ui.materialHome.MsgApi b;
    int c;

    MsgApi$getMsgList$1(com.yunke.helper.ui.materialHome.MsgApi p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.c(0, 0, this);
    }
}
