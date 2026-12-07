package com.yunke.helper.script.sendMsg;
final class WechatSendGrowAllMsg$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg b;
    int c;

    WechatSendGrowAllMsg$b(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b(this.b, 0, this);
    }
}
