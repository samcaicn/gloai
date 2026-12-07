package com.yunke.helper.compose.components.pullrefresh;
final class PullToRefreshKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic float a;
    final synthetic long b;
    final synthetic androidx.compose.ui.Modifier c;
    final synthetic int d;
    final synthetic int e;

    PullToRefreshKt$b(float p1, long p2, androidx.compose.ui.Modifier p4, int p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.access$CircularArrowIndicator-3IgeMak(this.a, this.b, this.c, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.d | 1)), this.e);
        return;
    }
}
