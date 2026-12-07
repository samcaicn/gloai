package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript d;
    int e;

    SyncXhsSendPrivateMsgScript$a(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.O(this.d, this);
    }
}
