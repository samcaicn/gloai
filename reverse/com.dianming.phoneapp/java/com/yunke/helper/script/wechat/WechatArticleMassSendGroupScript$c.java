package com.yunke.helper.script.wechat;
final class WechatArticleMassSendGroupScript$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript e;
    int f;

    WechatArticleMassSendGroupScript$c(com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.d = p3;
        this.f = (this.f | -2147483648);
        return this.e.e(0, 0, this);
    }
}
