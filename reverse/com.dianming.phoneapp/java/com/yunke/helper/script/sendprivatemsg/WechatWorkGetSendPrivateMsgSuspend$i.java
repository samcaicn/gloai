package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend b;
    int c;

    WechatWorkGetSendPrivateMsgSuspend$i(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.f(this.b, this);
    }
}
