package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$z extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript d;
    int e;

    SyncXhsSendPrivateMsgScript$z(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.k0(this.d, 0, this);
    }
}
