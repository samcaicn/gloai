package com.yunke.helper.newScript.core;
final class BaseScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.newScript.core.BaseScript d;
    int e;

    BaseScript$d(com.yunke.helper.newScript.core.BaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.newScript.core.BaseScript.c(this.d, 0, this);
    }
}
