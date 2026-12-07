package com.yunke.helper.script;
final class GetAppInstanceScriptSuspend$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    int g;
    int h;
    synthetic Object i;
    final synthetic com.yunke.helper.script.GetAppInstanceScriptSuspend j;
    int k;

    GetAppInstanceScriptSuspend$e(com.yunke.helper.script.GetAppInstanceScriptSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.j = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.i = p3;
        this.k = (this.k | -2147483648);
        return this.j.g(0, 0, this);
    }
}
