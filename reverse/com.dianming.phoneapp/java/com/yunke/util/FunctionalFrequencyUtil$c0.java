package com.yunke.util;
final class FunctionalFrequencyUtil$c0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$c0 a;

    static FunctionalFrequencyUtil$c0()
    {
        com.yunke.util.FunctionalFrequencyUtil$c0.a = new com.yunke.util.FunctionalFrequencyUtil$c0();
        return;
    }

    FunctionalFrequencyUtil$c0()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getHourCount());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p1));
    }
}
