package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingGradientChipKt$ChipLabel$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic boolean b;
    final synthetic float c;
    final synthetic float d;
    final synthetic int e;

    HostingGradientChipKt$ChipLabel$1(String p1, boolean p2, float p3, float p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.access$ChipLabel-T43hY1o(this.a, this.b, this.c, this.d, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)));
        return;
    }
}
