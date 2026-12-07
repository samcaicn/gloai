package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendPrivateMsgScript$o extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript b;
    int c;

    SyncTiktokSendPrivateMsgScript$o(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript.X(this.b, this);
    }
}
