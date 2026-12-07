package com.yunke.helper.script.wechat;
final class WechatShareScript$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wechat.WechatShareScript d;
    int e;

    WechatShareScript$f(com.yunke.helper.script.wechat.WechatShareScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.n(0, 0, this);
    }
}
