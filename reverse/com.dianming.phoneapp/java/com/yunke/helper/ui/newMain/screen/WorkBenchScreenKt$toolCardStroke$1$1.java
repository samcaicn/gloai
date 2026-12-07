package com.yunke.helper.ui.newMain.screen;
final class WorkBenchScreenKt$toolCardStroke$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.ui.graphics.Path a;
    final synthetic float b;

    WorkBenchScreenKt$toolCardStroke$1$1(androidx.compose.ui.graphics.Path p1, float p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$this$onDrawBehind");
        androidx.compose.ui.graphics.drawscope.DrawScope.drawPath-LG529CI$default(p14, this.a, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, new androidx.compose.ui.graphics.drawscope.Stroke(this.b, 0, 0, 0, 0, 30, 0), 0, 0, 52, 0);
        return;
    }
}
