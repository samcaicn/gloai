package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$u extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript e;
    int f;

    SyncXhsSendPrivateMsgScript$u(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.e0(this.e, this);
    }
}
