package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.autoTask.AiTaskAutoUtil$d a;

    static AiTaskAutoUtil$d()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil$d.a = new com.yunke.helper.autoTask.AiTaskAutoUtil$d();
        return;
    }

    AiTaskAutoUtil$d()
    {
        super(1);
        return;
    }

    public final Integer a(com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.getAddFriendCountDay());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.FunctionalFrequencyModel) p1));
    }
}
