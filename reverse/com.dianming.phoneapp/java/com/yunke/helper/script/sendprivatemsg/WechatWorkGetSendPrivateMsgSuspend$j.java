package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend e;
    int f;

    WechatWorkGetSendPrivateMsgSuspend$j(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g(this.e, 0, this);
    }
}
