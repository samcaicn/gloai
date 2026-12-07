package com.yunke.util;
final class FunctionalFrequencyUtil$w extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$w a;

    static FunctionalFrequencyUtil$w()
    {
        com.yunke.util.FunctionalFrequencyUtil$w.a = new com.yunke.util.FunctionalFrequencyUtil$w();
        return;
    }

    FunctionalFrequencyUtil$w()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getAutoVerifyCountDay());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.FunctionalFrequencyModel) p1));
    }
}
