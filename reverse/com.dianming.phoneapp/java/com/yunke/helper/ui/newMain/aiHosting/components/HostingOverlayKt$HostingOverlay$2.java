package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingOverlayKt$HostingOverlay$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic Integer c;
    final synthetic boolean d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic int f;
    final synthetic int g;

    HostingOverlayKt$HostingOverlay$2(boolean p1, kotlin.jvm.functions.Function0 p2, Integer p3, boolean p4, kotlin.jvm.functions.Function2 p5, int p6, int p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingOverlay(this.a, this.b, this.c, this.d, this.e, p9, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)), this.g);
        return;
    }
}
