package com.yunke.helper.stellar.screen;
final class StellarHomeScreenKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic String c;
    final synthetic boolean d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic int f;

    StellarHomeScreenKt$b(String p1, kotlin.jvm.functions.Function1 p2, String p3, boolean p4, kotlin.jvm.functions.Function0 p5, int p6)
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
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.access$CommandSection(this.a, this.b, this.c, this.d, this.e, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)));
        return;
    }
}
