package com.yunke.helper.script.sendMsg;
final class WechatSendAllMsg$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    int g;
    int h;
    int i;
    synthetic Object j;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendAllMsg k;
    int l;

    WechatSendAllMsg$f(com.yunke.helper.script.sendMsg.WechatSendAllMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.k = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.j = p3;
        this.l = (this.l | -2147483648);
        return com.yunke.helper.script.sendMsg.WechatSendAllMsg.o(this.k, 0, 0, this);
    }
}
