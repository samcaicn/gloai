package com.yunke.helper.stellar.screen;
final class StellarHomeScreenKt$n extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.stellar.StellarViewModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic androidx.compose.ui.Modifier g;
    final synthetic int h;
    final synthetic int i;

    StellarHomeScreenKt$n(com.yunke.helper.stellar.StellarViewModel p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6, androidx.compose.ui.Modifier p7, int p8, int p9)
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
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen(this.a, this.b, this.c, this.d, this.e, this.f, this.g, p11, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.h | 1)), this.i);
        return;
    }
}
