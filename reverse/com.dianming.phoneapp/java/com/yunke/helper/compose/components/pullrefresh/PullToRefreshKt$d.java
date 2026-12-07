package com.yunke.helper.compose.components.pullrefresh;
final class PullToRefreshKt$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState b;
    final synthetic float c;
    final synthetic boolean d;

    PullToRefreshKt$d(boolean p1, com.yunke.helper.compose.components.pullrefresh.PullRefreshState p2, float p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.GraphicsLayerScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p5)
    {
        float v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$this$graphicsLayer");
        if ((this.a) || (this.b.q() <= 0)) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if ((!this.a) && (v0_1 == 0)) {
            float v0_2 = 0;
        } else {
            v0_2 = 1065353216;
        }
        p5.setAlpha(v0_2);
        p5.setTranslationY(((this.b.q() * p5.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 80)))) - p5.toPx-0680j_4(this.c)));
        if (this.d) {
            float v0_11 = kotlin.ranges.RangesKt.coerceIn(this.b.q(), 0, 1065353216);
            p5.setScaleX(v0_11);
            p5.setScaleY(v0_11);
        }
        return;
    }
}
