package com.yunke.util;
final class FunctionalFrequencyUtil$d0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.util.FunctionalFrequencyUtil$d0 a;

    static FunctionalFrequencyUtil$d0()
    {
        com.yunke.util.FunctionalFrequencyUtil$d0.a = new com.yunke.util.FunctionalFrequencyUtil$d0();
        return;
    }

    FunctionalFrequencyUtil$d0()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getFriendCircleLikeMaxDay());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.FunctionalFrequencyModel) p1));
    }
}
