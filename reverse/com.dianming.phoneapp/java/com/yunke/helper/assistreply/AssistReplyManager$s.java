package com.yunke.helper.assistreply;
final class AssistReplyManager$s extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.assistreply.AssistReplyManager c;
    int d;

    AssistReplyManager$s(com.yunke.helper.assistreply.AssistReplyManager p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.b = p3;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.assistreply.AssistReplyManager.x(this.c, 0, 0, this);
    }
}
