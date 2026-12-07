package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$t extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend c;
    int d;

    WechatWorkGetSendPrivateMsgSuspend$t(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.b = p3;
        this.d = (this.d | -2147483648);
        return this.c.d0(0, 0, 0, this);
    }
}
