package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogRow$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic float a;
    final synthetic androidx.compose.ui.graphics.Brush b;
    final synthetic float c;
    final synthetic float d;
    final synthetic androidx.compose.ui.graphics.PathEffect e;

    HostingLogSectionKt$HostingLogRow$1$1$1(float p1, androidx.compose.ui.graphics.Brush p2, float p3, float p4, androidx.compose.ui.graphics.PathEffect p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$this$onDrawBehind");
        androidx.compose.ui.graphics.Brush v3_3 = this.a;
        if (androidx.compose.ui.geometry.Size.getHeight-impl(p17.getSize-NH-jbRc()) > v3_3) {
            androidx.compose.ui.graphics.drawscope.DrawScope.drawLine-1RTmtNc$default(p17, this.b, androidx.compose.ui.geometry.OffsetKt.Offset(this.c, v3_3), androidx.compose.ui.geometry.OffsetKt.Offset(this.c, androidx.compose.ui.geometry.Size.getHeight-impl(p17.getSize-NH-jbRc())), this.d, 0, this.e, 1061997773, 0, 0, 400, 0);
        }
        return;
    }
}
