package com.yunke.helper.compose.components;
final class CalendarCardKt$k extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.time.LocalDate a;
    final synthetic boolean b;
    final synthetic boolean c;
    final synthetic boolean d;
    final synthetic String e;
    final synthetic boolean f;
    final synthetic String g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic androidx.compose.ui.Modifier i;
    final synthetic int j;
    final synthetic int k;

    CalendarCardKt$k(java.time.LocalDate p1, boolean p2, boolean p3, boolean p4, String p5, boolean p6, String p7, kotlin.jvm.functions.Function1 p8, androidx.compose.ui.Modifier p9, int p10, int p11)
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
        com.yunke.helper.compose.components.CalendarCardKt.access$DayCell(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, p13, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.j | 1)), this.k);
        return;
    }
}
