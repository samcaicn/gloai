package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsg$r extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg g;
    int h;

    WechatSendGrowToOnlyMsg$r(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.w(this.g, 0, 0, 0, this);
    }
}
