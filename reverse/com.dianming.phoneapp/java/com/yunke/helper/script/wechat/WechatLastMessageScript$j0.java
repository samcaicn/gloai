package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$j0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.wechat.WechatLastMessageScript g;
    int h;

    WechatLastMessageScript$j0(com.yunke.helper.script.wechat.WechatLastMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.wechat.WechatLastMessageScript.H(this.g, 0, this);
    }
}
