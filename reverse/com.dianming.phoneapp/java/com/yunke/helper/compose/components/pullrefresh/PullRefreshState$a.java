package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState a;

    PullRefreshState$a(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).floatValue(), ((Number) p2).floatValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(float p1, float p2)
    {
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState.h(this.a, p1);
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v2_1 = this.a;
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState.i(v2_1, com.yunke.helper.compose.components.pullrefresh.PullRefreshState.b(v2_1, p1));
        return;
    }
}
