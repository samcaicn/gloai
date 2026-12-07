package com.yunke.helper.script.wework;
final class WeworkSendGroupTaskScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wework.WeworkSendGroupTaskScript d;
    int e;

    WeworkSendGroupTaskScript$d(com.yunke.helper.script.wework.WeworkSendGroupTaskScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.n(0, this);
    }
}
