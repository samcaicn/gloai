package com.yunke.util;
final class FunctionalFrequencyUtil$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$a a;

    static FunctionalFrequencyUtil$a()
    {
        com.yunke.util.FunctionalFrequencyUtil$a.a = new com.yunke.util.FunctionalFrequencyUtil$a();
        return;
    }

    FunctionalFrequencyUtil$a()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        p2.setDayCount((p2.getDayCount() + 1));
        p2.setBatchCount((p2.getBatchCount() + 1));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
