package com.yunke.util;
final class FunctionalFrequencyUtil$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$c a;

    static FunctionalFrequencyUtil$c()
    {
        com.yunke.util.FunctionalFrequencyUtil$c.a = new com.yunke.util.FunctionalFrequencyUtil$c();
        return;
    }

    FunctionalFrequencyUtil$c()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        p2.setDayCount((p2.getDayCount() + 1));
        p2.setHourCount((p2.getHourCount() + 1));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
