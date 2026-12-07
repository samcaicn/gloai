package com.yunke.helper.script.wechat;
final class WechatLabelSyncingScript$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    int f;
    synthetic Object g;
    final synthetic com.yunke.helper.script.wechat.WechatLabelSyncingScript h;
    int i;

    WechatLabelSyncingScript$c(com.yunke.helper.script.wechat.WechatLabelSyncingScript p1, kotlin.coroutines.Continuation p2)
    {
        this.h = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.i = (this.i | -2147483648);
        return this.h.f(0, this);
    }
}
