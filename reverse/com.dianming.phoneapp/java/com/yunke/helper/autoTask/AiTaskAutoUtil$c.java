package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.autoTask.AiTaskAutoUtil$c a;

    static AiTaskAutoUtil$c()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil$c.a = new com.yunke.helper.autoTask.AiTaskAutoUtil$c();
        return;
    }

    AiTaskAutoUtil$c()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getAddFriendCountBatch());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.FunctionalFrequencyModel) p1));
    }
}
