package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    boolean c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechat.WechatLastMessageScript e;
    int f;

    WechatLastMessageScript$b(com.yunke.helper.script.wechat.WechatLastMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.d = p3;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.wechat.WechatLastMessageScript.b(this.e, 0, 0, this);
    }
}
