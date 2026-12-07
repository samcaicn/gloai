package com.yunke.helper.script.util;
final class AjkScriptUtil$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.util.AjkScriptUtil c;
    int d;

    AjkScriptUtil$d(com.yunke.helper.script.util.AjkScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.g(0, this);
    }
}
