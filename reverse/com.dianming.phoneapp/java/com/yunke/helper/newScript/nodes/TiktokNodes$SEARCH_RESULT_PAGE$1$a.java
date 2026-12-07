package com.yunke.helper.newScript.nodes;
final class TiktokNodes$SEARCH_RESULT_PAGE$1$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 b;
    int c;

    TiktokNodes$SEARCH_RESULT_PAGE$1$a(com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.b(this);
    }
}
