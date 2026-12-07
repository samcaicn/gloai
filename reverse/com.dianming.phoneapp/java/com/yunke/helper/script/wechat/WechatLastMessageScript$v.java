package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$v extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    boolean f;
    synthetic Object g;
    final synthetic com.yunke.helper.script.wechat.WechatLastMessageScript h;
    int i;

    WechatLastMessageScript$v(com.yunke.helper.script.wechat.WechatLastMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.h = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.i = (this.i | -2147483648);
        return com.yunke.helper.script.wechat.WechatLastMessageScript.r(this.h, this);
    }
}
