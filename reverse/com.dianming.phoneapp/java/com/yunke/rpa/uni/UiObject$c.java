package com.yunke.rpa.uni;
final class UiObject$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.rpa.uni.UiObject d;
    int e;

    UiObject$c(com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.c = p3;
        this.e = (this.e | -2147483648);
        return this.d.O0(0, 0, 0, this);
    }
}
