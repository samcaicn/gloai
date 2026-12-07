package com.yunke.helper.script.util;
final class TiktokScriptUtil$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.TiktokScriptUtil d;
    int e;

    TiktokScriptUtil$c(com.yunke.helper.script.util.TiktokScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.util.TiktokScriptUtil.a(this.d, 0, this);
    }
}
