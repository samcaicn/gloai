package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendScript$b0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.SyncTiktokSendScript c;
    int d;

    SyncTiktokSendScript$b0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendScript.d0(this.c, this);
    }
}
