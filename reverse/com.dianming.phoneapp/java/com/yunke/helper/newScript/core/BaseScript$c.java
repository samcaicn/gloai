package com.yunke.helper.newScript.core;
final class BaseScript$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.newScript.core.BaseScript g;
    int h;

    BaseScript$c(com.yunke.helper.newScript.core.BaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.f = p3;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.newScript.core.BaseScript.b(this.g, 0, 0, this);
    }
}
