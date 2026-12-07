package com.yunke.util;
final class FunctionalFrequencyUtil$v extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$v a;

    static FunctionalFrequencyUtil$v()
    {
        com.yunke.util.FunctionalFrequencyUtil$v.a = new com.yunke.util.FunctionalFrequencyUtil$v();
        return;
    }

    FunctionalFrequencyUtil$v()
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
