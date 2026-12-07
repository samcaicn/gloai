package com.yunke.helper.newScript.wechat;
final class SyncWechatPublishVideoAccountScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    int c;
    Object d;
    synthetic Object e;
    final synthetic com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript f;
    int g;

    SyncWechatPublishVideoAccountScript$a(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript.P(this.f, this);
    }
}
