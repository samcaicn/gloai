package com.yunke.helper.script.sendprivatemsg;
final class WechatGetSendPrivateMsg$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg g;
    int h;

    WechatGetSendPrivateMsg$e(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return this.g.C(0, this);
    }
}
