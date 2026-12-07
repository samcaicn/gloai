package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$a0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.wechat.WechatLastMessageScript f;
    int g;

    WechatLastMessageScript$a0(com.yunke.helper.script.wechat.WechatLastMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.script.wechat.WechatLastMessageScript.w(this.f, this);
    }
}
