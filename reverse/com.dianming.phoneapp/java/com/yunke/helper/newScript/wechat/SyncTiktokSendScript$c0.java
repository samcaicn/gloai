package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendScript$c0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.SyncTiktokSendScript c;
    int d;

    SyncTiktokSendScript$c0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendScript.e0(this.c, this);
    }
}
