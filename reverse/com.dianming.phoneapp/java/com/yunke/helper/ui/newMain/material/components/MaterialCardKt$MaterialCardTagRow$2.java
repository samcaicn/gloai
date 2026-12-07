package com.yunke.helper.ui.newMain.material.components;
final class MaterialCardKt$MaterialCardTagRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List a;
    final synthetic androidx.compose.ui.Modifier b;
    final synthetic boolean c;
    final synthetic int d;
    final synthetic int e;

    MaterialCardKt$MaterialCardTagRow$2(java.util.List p1, androidx.compose.ui.Modifier p2, boolean p3, int p4, int p5)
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
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardTagRow(this.a, this.b, this.c, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.d | 1)), this.e);
        return;
    }
}
