package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$s extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.newScript.dy.TiktokReplyCommentScript b;
    int c;

    TiktokReplyCommentScript$s(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.newScript.dy.TiktokReplyCommentScript.X(this.b, this);
    }
}
