package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$j0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript b;
    int c;

    WechatMassTextingScript$j0(com.yunke.helper.script.wechat.WechatMassTextingScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wechat.WechatMassTextingScript.r0(this.b, this);
    }
}
