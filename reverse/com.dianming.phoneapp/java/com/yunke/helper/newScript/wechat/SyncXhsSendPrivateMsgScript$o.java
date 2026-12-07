package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$o extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript e;
    int f;

    SyncXhsSendPrivateMsgScript$o(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.Y(this.e, this);
    }
}
