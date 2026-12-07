package com.yunke.rpa.uni;
final class UiObject$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    boolean b;
    synthetic Object c;
    final synthetic com.yunke.rpa.uni.UiObject d;
    int e;

    UiObject$b(com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.A(0, 0, 0, this);
    }
}
