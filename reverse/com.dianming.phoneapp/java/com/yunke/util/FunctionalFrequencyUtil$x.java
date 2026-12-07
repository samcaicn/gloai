package com.yunke.util;
final class FunctionalFrequencyUtil$x extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$x a;

    static FunctionalFrequencyUtil$x()
    {
        com.yunke.util.FunctionalFrequencyUtil$x.a = new com.yunke.util.FunctionalFrequencyUtil$x();
        return;
    }

    FunctionalFrequencyUtil$x()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getDayCount());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p1));
    }
}
