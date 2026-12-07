package com.yunke.helper.ui.newMain.material.components;
final class MaterialBubbleKt$MaterialBubbleList$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List a;
    final synthetic androidx.compose.ui.Modifier b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic Integer f;
    final synthetic kotlin.jvm.functions.Function3 g;
    final synthetic int h;
    final synthetic int i;

    MaterialBubbleKt$MaterialBubbleList$2(java.util.List p1, androidx.compose.ui.Modifier p2, int p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, Integer p6, kotlin.jvm.functions.Function3 p7, int p8, int p9)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubbleList(this.a, this.b, this.c, this.d, this.e, this.f, this.g, p11, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.h | 1)), this.i);
        return;
    }
}
