package com.yunke.helper.script.wechat;
final class WechatArticleMassSendGroupScript$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript b;
    int c;

    WechatArticleMassSendGroupScript$f(com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.k(this);
    }
}
