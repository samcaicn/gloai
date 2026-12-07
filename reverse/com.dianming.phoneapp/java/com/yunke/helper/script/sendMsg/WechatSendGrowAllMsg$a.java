package com.yunke.helper.script.sendMsg;
final class WechatSendGrowAllMsg$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg d;
    int e;

    WechatSendGrowAllMsg$a(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.a(this.d, 0, this);
    }
}
