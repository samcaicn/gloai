package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendPrivateMsgScript$t extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript d;
    int e;

    SyncTiktokSendPrivateMsgScript$t(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript.c0(this.d, 0, this);
    }
}
