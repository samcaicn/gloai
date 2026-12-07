package com.yunke.helper.compose.components.pullrefresh;
final class PullToRefreshKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic long a;
    final synthetic float b;

    PullToRefreshKt$a(long p1, float p3)
    {
        this.a = p1;
        this.b = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "$this$Canvas");
        androidx.compose.ui.graphics.drawscope.DrawScope.drawArc-yD3GUKo$default(p20, this.a, -1028390912, (this.b * 1133248512), 0, 0, 0, 0, new androidx.compose.ui.graphics.drawscope.Stroke(p20.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4612811918334230528))), 0, androidx.compose.ui.graphics.StrokeCap.Companion.getRound-KaPHkGw(), 0, 0, 26, 0), 0, 0, 880, 0);
        return;
    }
}
