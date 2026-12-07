package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsg$h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg f;
    int g;

    WechatSendGrowToOnlyMsg$h(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.i(this.f, 0, this);
    }
}
