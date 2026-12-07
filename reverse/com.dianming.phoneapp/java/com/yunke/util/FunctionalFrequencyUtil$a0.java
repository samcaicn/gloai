package com.yunke.util;
final class FunctionalFrequencyUtil$a0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$a0 a;

    static FunctionalFrequencyUtil$a0()
    {
        com.yunke.util.FunctionalFrequencyUtil$a0.a = new com.yunke.util.FunctionalFrequencyUtil$a0();
        return;
    }

    FunctionalFrequencyUtil$a0()
    {
        super(1);
        return;
    }

    public final Long a(com.yunke.repository.db.table.FunctionalFrequencyModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        return Long.valueOf(60);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.FunctionalFrequencyModel) p1));
    }
}
