package com.yunke.helper.script.wework;
final class WeWorkSendMessageFromSearchScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript f;
    int g;

    WeWorkSendMessageFromSearchScript$d(com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.c(0, 0, 0, this);
    }
}
