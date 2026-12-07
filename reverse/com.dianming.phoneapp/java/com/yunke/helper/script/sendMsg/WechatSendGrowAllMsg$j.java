package com.yunke.helper.script.sendMsg;
final class WechatSendGrowAllMsg$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg g;
    int h;

    WechatSendGrowAllMsg$j(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.r(this.g, 0, 0, 0, this);
    }
}
