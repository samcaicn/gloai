package com.yunke.util;
final class FunctionalFrequencyUtil$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$b a;

    static FunctionalFrequencyUtil$b()
    {
        com.yunke.util.FunctionalFrequencyUtil$b.a = new com.yunke.util.FunctionalFrequencyUtil$b();
        return;
    }

    FunctionalFrequencyUtil$b()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        p2.setSearchBatchCount((p2.getSearchBatchCount() + 1));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
