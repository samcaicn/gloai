package com.yunke.helper.compose.components;
final class FunctionLabelKt$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic String c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic boolean e;
    final synthetic androidx.compose.ui.Modifier f;
    final synthetic int g;
    final synthetic int h;

    FunctionLabelKt$g(int p1, kotlin.jvm.functions.Function1 p2, String p3, kotlin.jvm.functions.Function0 p4, boolean p5, androidx.compose.ui.Modifier p6, int p7, int p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(this.a, this.b, this.c, this.d, this.e, this.f, p10, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.g | 1)), this.h);
        return;
    }
}
