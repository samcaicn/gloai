package com.yunke.helper.script.wechat;
final class WechatArticleMassSendFriendsScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript e;
    int f;

    WechatArticleMassSendFriendsScript$a(com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.a(0, 0, 0, this);
    }
}
