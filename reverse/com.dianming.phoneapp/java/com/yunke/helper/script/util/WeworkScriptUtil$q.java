package com.yunke.helper.script.util;
final class WeworkScriptUtil$q extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    boolean b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.WeworkScriptUtil d;
    int e;

    WeworkScriptUtil$q(com.yunke.helper.script.util.WeworkScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.c = p3;
        this.e = (this.e | -2147483648);
        return this.d.F(0, 0, this);
    }
}
