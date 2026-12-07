package com.yunke.helper.compose.components.pullrefresh;
final class PullToRefreshKt$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState b;
    final synthetic androidx.compose.ui.Modifier c;
    final synthetic long d;
    final synthetic long e;
    final synthetic boolean f;
    final synthetic int g;
    final synthetic int h;

    PullToRefreshKt$f(boolean p1, com.yunke.helper.compose.components.pullrefresh.PullRefreshState p2, androidx.compose.ui.Modifier p3, long p4, long p6, boolean p8, int p9, int p10)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p6;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p12, int p13)
    {
        com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(this.a, this.b, this.c, this.d, this.e, this.f, p12, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.g | 1)), this.h);
        return;
    }
}
