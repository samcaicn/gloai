package com.yunke.helper.script.util;
final class WechatScriptUtil$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.WechatScriptUtil d;
    int e;

    WechatScriptUtil$c(com.yunke.helper.script.util.WechatScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.f(0, 0, this);
    }
}
