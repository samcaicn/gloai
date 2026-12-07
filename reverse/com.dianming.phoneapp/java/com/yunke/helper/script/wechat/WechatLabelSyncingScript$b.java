package com.yunke.helper.script.wechat;
final class WechatLabelSyncingScript$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.wechat.WechatLabelSyncingScript f;
    int g;

    WechatLabelSyncingScript$b(com.yunke.helper.script.wechat.WechatLabelSyncingScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.e = p3;
        this.g = (this.g | -2147483648);
        return this.f.d(0, 0, this);
    }
}
