package com.yunke.helper.script.wechat;
final class WechatSendMoneyScript$n extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wechat.WechatSendMoneyScript d;
    int e;

    WechatSendMoneyScript$n(com.yunke.helper.script.wechat.WechatSendMoneyScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.s(this);
    }
}
