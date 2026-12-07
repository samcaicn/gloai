package com.yunke.helper.assistreply;
final class AssistReplyManager$u extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.assistreply.AssistReplyManager c;
    int d;

    AssistReplyManager$u(com.yunke.helper.assistreply.AssistReplyManager p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.assistreply.AssistReplyManager.z(this.c, 0, this);
    }
}
