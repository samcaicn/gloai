package com.yunke.helper.script.wechat;
final class WechatSendMoneyScript$k extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    long b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wechat.WechatSendMoneyScript d;
    int e;

    WechatSendMoneyScript$k(com.yunke.helper.script.wechat.WechatSendMoneyScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p4)
    {
        this.c = p4;
        this.e = (this.e | -2147483648);
        return this.d.q(0, 0, this);
    }
}
