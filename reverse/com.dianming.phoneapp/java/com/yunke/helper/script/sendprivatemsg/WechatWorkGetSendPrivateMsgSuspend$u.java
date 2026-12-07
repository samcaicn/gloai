package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$u extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend d;
    int e;

    WechatWorkGetSendPrivateMsgSuspend$u(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.q(this.d, 0, 0, this);
    }
}
