package com.yunke.helper.newScript.wechat;
final class WechatGroupScriptUtil$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupScriptUtil f;
    int g;

    WechatGroupScriptUtil$c(com.yunke.helper.newScript.wechat.WechatGroupScriptUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.e = p3;
        this.g = (this.g | -2147483648);
        return this.f.c(0, 0, this);
    }
}
