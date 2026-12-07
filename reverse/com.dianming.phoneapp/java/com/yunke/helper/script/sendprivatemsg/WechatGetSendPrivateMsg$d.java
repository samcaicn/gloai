package com.yunke.helper.script.sendprivatemsg;
final class WechatGetSendPrivateMsg$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg b;
    int c;

    WechatGetSendPrivateMsg$d(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p7)
    {
        this.a = p7;
        this.c = (this.c | -2147483648);
        return this.b.d(0, 0, 0, 0, this);
    }
}
