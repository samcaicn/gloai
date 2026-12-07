package com.yunke.helper.script.wechat;
final class WechatChattingSendMessageScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    boolean c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechat.WechatChattingSendMessageScript e;
    int f;

    WechatChattingSendMessageScript$a(com.yunke.helper.script.wechat.WechatChattingSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.d = p3;
        this.f = (this.f | -2147483648);
        return this.e.a(0, 0, this);
    }
}
