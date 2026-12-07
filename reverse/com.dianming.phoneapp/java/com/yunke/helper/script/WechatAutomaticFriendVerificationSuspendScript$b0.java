package com.yunke.helper.script;
final class WechatAutomaticFriendVerificationSuspendScript$b0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript f;
    int g;

    WechatAutomaticFriendVerificationSuspendScript$b0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.C(this.f, 0, this);
    }
}
