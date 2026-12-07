package com.yunke.helper.script.wechat;
final class WechatSearchFriendSendMessageTaskScript$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript e;
    int f;

    WechatSearchFriendSendMessageTaskScript$c(com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.c(0, 0, this);
    }
}
