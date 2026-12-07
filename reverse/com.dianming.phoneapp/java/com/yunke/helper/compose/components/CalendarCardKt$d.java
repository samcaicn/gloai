package com.yunke.helper.compose.components;
final class CalendarCardKt$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic java.time.YearMonth b;

    CalendarCardKt$d(kotlin.jvm.functions.Function1 p1, java.time.YearMonth p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        kotlin.jvm.functions.Function1 v0 = this.a;
        java.time.YearMonth v1_1 = this.b.minusMonths(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "currentYearMonth.minusMonths(1)");
        v0.invoke(v1_1);
        return;
    }
}
