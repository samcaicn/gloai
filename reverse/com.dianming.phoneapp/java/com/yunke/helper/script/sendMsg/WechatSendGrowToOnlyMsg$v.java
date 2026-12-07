package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsg$v extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg b;
    int c;

    WechatSendGrowToOnlyMsg$v(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return this.b.S0(0, 0, this);
    }
}
