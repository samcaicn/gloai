package com.yunke.helper.script.wechat;
final class WechatLabelSyncingScript$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.wechat.WechatLabelSyncingScript b;
    int c;

    WechatLabelSyncingScript$e(com.yunke.helper.script.wechat.WechatLabelSyncingScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wechat.WechatLabelSyncingScript.a(this.b, this);
    }
}
