package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    float b;
    synthetic Object c;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState d;
    int e;

    PullRefreshState$c(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.compose.components.pullrefresh.PullRefreshState.e(this.d, 0, this);
    }
}
