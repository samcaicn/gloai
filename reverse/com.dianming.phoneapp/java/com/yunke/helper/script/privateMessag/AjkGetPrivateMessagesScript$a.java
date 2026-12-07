package com.yunke.helper.script.privateMessag;
final class AjkGetPrivateMessagesScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript e;
    int f;

    AjkGetPrivateMessagesScript$a(com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.c(this);
    }
}
