package com.yunke.helper.script.util;
final class AjkScriptUtil$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.AjkScriptUtil d;
    int e;

    AjkScriptUtil$a(com.yunke.helper.script.util.AjkScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.a(0, this);
    }
}
