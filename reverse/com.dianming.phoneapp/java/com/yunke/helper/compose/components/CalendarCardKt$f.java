package com.yunke.helper.compose.components;
final class CalendarCardKt$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.time.LocalDate a;
    final synthetic java.time.YearMonth b;
    final synthetic boolean c;
    final synthetic androidx.compose.ui.Modifier d;
    final synthetic java.time.LocalDate e;
    final synthetic java.util.Set f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic kotlin.jvm.functions.Function0 i;
    final synthetic int j;
    final synthetic int k;

    CalendarCardKt$f(java.time.LocalDate p1, java.time.YearMonth p2, boolean p3, androidx.compose.ui.Modifier p4, java.time.LocalDate p5, java.util.Set p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function0 p9, int p10, int p11)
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
        this.j = p10;
        this.k = p11;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p13, int p14)
    {
        com.yunke.helper.compose.components.CalendarCardKt.CalendarCard(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, p13, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.j | 1)), this.k);
        return;
    }
}
