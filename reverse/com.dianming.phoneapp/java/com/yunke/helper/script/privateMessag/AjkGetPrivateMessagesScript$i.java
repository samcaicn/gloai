package com.yunke.helper.script.privateMessag;
final class AjkGetPrivateMessagesScript$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript d;
    int e;

    AjkGetPrivateMessagesScript$i(com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.p(0, this);
    }
}
