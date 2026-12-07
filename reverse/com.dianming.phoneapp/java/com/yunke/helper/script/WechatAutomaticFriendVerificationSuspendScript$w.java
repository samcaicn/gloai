package com.yunke.helper.script;
final class WechatAutomaticFriendVerificationSuspendScript$w extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript c;
    int d;

    WechatAutomaticFriendVerificationSuspendScript$w(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.p0(this);
    }
}
