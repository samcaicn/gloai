package com.yunke.helper.newScript.wechat;
final class WakeUpSendMessageScript$q extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    long b;
    long c;
    synthetic Object d;
    final synthetic com.yunke.helper.newScript.wechat.WakeUpSendMessageScript e;
    int f;

    WakeUpSendMessageScript$q(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.d0(this.e, this);
    }
}
