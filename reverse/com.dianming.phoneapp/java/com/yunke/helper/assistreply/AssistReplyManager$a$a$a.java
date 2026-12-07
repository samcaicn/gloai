package com.yunke.helper.assistreply;
final class AssistReplyManager$a$a$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.assistreply.AssistReplyManager$a$a b;
    int c;

    AssistReplyManager$a$a$a(com.yunke.helper.assistreply.AssistReplyManager$a$a p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.a(0, this);
    }
}
