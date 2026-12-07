package com.yunke.helper.compose.components;
final class CalendarCardKt$n extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.time.YearMonth a;
    final synthetic java.time.LocalDate b;
    final synthetic java.time.LocalDate c;
    final synthetic java.util.Set d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic int f;

    CalendarCardKt$n(java.time.YearMonth p1, java.time.LocalDate p2, java.time.LocalDate p3, java.util.Set p4, kotlin.jvm.functions.Function1 p5, int p6)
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
        com.yunke.helper.compose.components.CalendarCardKt.access$MonthGrid(this.a, this.b, this.c, this.d, this.e, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)));
        return;
    }
}
