package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendScript$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.newScript.wechat.SyncTiktokSendScript g;
    int h;

    SyncTiktokSendScript$e(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendScript.U(this.g, this);
    }
}
