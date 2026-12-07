package com.yunke.helper.newScript.core;
final class BaseScript$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.core.BaseScript c;
    int d;

    BaseScript$e(com.yunke.helper.newScript.core.BaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.newScript.core.BaseScript.d(this.c, 0, 0, this);
    }
}
