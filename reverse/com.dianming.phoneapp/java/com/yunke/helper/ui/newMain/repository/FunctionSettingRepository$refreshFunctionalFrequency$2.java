package com.yunke.helper.ui.newMain.repository;
final class FunctionSettingRepository$refreshFunctionalFrequency$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.FunctionalFrequencyModel b;

    FunctionSettingRepository$refreshFunctionalFrequency$2(com.yunke.repository.db.table.FunctionalFrequencyModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public static synthetic void a(com.yunke.repository.db.AppDB p0, com.yunke.repository.db.table.FunctionalFrequencyModel p1)
    {
        com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$2.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.repository.db.AppDB p1, com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        com.yunke.repository.db.dao.FunctionalFrequencyDao v1_1 = p1.getFunctionalFrequencyDao();
        p2.setKey(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
        v1_1.insertAll(p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            String v0_2 = com.yunke.common.i.c().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getInterface().provideContext()");
            IllegalStateException v3_1 = com.yunke.repository.db.AppDB.Companion.get(v0_2);
            v3_1.runInTransaction(new com.yunke.helper.ui.newMain.repository.a(v3_1, this.b));
            return kotlin.Unit.INSTANCE;
        }
    }
}
