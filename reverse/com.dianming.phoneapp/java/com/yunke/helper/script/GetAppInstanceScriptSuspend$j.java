package com.yunke.helper.script;
final class GetAppInstanceScriptSuspend$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.GetAppInstanceScriptSuspend b;
    int c;

    GetAppInstanceScriptSuspend$j(com.yunke.helper.script.GetAppInstanceScriptSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return this.b.m(0, this);
    }
}
