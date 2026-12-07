package com.yunke.helper.script.wechat;
final class WechatWindowSearchSendMessageScript$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript c;
    int d;

    WechatWindowSearchSendMessageScript$i(com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.u(this);
    }
}
