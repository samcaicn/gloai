package com.yunke.helper.script.sendMsg;
final class WechatSendAllMsg$g extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendAllMsg f;
    int g;

    WechatSendAllMsg$g(com.yunke.helper.script.sendMsg.WechatSendAllMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.V(0, 0, this);
    }
}
