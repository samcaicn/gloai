package com.yunke.helper.script.util;
final class WechatScriptUtil$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.util.WechatScriptUtil b;
    int c;

    WechatScriptUtil$j(com.yunke.helper.script.util.WechatScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.util.WechatScriptUtil.b(this.b, this);
    }
}
