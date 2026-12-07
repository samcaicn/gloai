package com.yunke.helper.script;
final class GetAppInstanceScriptSuspend$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.GetAppInstanceScriptSuspend f;
    int g;

    GetAppInstanceScriptSuspend$f(com.yunke.helper.script.GetAppInstanceScriptSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.e = p3;
        this.g = (this.g | -2147483648);
        return this.f.h(0, 0, this);
    }
}
