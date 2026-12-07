package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$w extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript b;
    int c;

    SyncXhsSendPrivateMsgScript$w(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.h0(this.b, this);
    }
}
