package com.yunke.helper.compose.components;
final class Texts$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.compose.components.Texts a;
    final synthetic String b;
    final synthetic com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle c;
    final synthetic androidx.compose.ui.Modifier d;
    final synthetic int e;
    final synthetic int f;

    Texts$a(com.yunke.helper.compose.components.Texts p1, String p2, com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle p3, androidx.compose.ui.Modifier p4, int p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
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
        this.a.a(this.b, this.c, this.d, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)), this.f);
        return;
    }
}
