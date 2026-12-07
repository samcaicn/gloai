package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript f;
    int g;

    SyncXhsSendPrivateMsgScript$b(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.Q(this.f, 0, this);
    }
}
