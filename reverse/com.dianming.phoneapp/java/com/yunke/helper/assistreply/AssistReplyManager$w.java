package com.yunke.helper.assistreply;
final class AssistReplyManager$w extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.assistreply.AssistReplyManager d;
    int e;

    AssistReplyManager$w(com.yunke.helper.assistreply.AssistReplyManager p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.assistreply.AssistReplyManager.C(this.d, 0, this);
    }
}
