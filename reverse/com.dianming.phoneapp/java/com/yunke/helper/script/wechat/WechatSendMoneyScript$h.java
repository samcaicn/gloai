package com.yunke.helper.script.wechat;
final class WechatSendMoneyScript$h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    synthetic Object g;
    final synthetic com.yunke.helper.script.wechat.WechatSendMoneyScript h;
    int i;

    WechatSendMoneyScript$h(com.yunke.helper.script.wechat.WechatSendMoneyScript p1, kotlin.coroutines.Continuation p2)
    {
        this.h = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.i = (this.i | -2147483648);
        return this.h.n(0, this);
    }
}
