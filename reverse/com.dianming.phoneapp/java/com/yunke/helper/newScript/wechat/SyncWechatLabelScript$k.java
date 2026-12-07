package com.yunke.helper.newScript.wechat;
final class SyncWechatLabelScript$k extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    boolean a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.SyncWechatLabelScript c;
    int d;

    SyncWechatLabelScript$k(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncWechatLabelScript.S(this.c, this);
    }
}
