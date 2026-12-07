package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendPrivateMsgScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript f;
    int g;

    SyncTiktokSendPrivateMsgScript$a(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript.Q(this.f, 0, this);
    }
}
