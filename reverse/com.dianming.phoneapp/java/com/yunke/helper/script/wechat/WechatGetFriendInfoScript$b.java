package com.yunke.helper.script.wechat;
final class WechatGetFriendInfoScript$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wechat.WechatGetFriendInfoScript d;
    int e;

    WechatGetFriendInfoScript$b(com.yunke.helper.script.wechat.WechatGetFriendInfoScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.b(0, this);
    }
}
