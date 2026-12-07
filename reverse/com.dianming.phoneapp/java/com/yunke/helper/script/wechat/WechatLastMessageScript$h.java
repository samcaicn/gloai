package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.wechat.WechatLastMessageScript g;
    int h;

    WechatLastMessageScript$h(com.yunke.helper.script.wechat.WechatLastMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return this.g.V(this);
    }
}
