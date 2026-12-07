package com.yunke.helper.script.util;
final class WeworkScriptUtil$c0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.WeworkScriptUtil d;
    int e;

    WeworkScriptUtil$c0(com.yunke.helper.script.util.WeworkScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.k0(0, this);
    }
}
