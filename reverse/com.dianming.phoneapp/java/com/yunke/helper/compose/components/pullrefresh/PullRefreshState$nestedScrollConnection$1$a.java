package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$nestedScrollConnection$1$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    float a;
    synthetic Object b;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1 c;
    int d;

    PullRefreshState$nestedScrollConnection$1$a(com.yunke.helper.compose.components.pullrefresh.PullRefreshState$nestedScrollConnection$1 p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.b = p3;
        this.d = (this.d | -2147483648);
        return this.c.onPreFling-QWom1Mo(0, this);
    }
}
