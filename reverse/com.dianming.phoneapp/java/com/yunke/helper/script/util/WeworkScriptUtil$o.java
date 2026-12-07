package com.yunke.helper.script.util;
final class WeworkScriptUtil$o extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.util.WeworkScriptUtil c;
    int d;

    WeworkScriptUtil$o(com.yunke.helper.script.util.WeworkScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.v(0, this);
    }
}
