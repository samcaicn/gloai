package com.yunke.util;
final class FunctionalFrequencyUtil$p extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$p a;

    static FunctionalFrequencyUtil$p()
    {
        com.yunke.util.FunctionalFrequencyUtil$p.a = new com.yunke.util.FunctionalFrequencyUtil$p();
        return;
    }

    FunctionalFrequencyUtil$p()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getSearchHourCount());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p1));
    }
}
