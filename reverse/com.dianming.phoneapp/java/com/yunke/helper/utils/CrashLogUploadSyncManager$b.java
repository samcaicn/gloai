package com.yunke.helper.utils;
final class CrashLogUploadSyncManager$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic int c;

    CrashLogUploadSyncManager$b(android.content.Context p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.utils.CrashLogUploadSyncManager$b(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.CrashLogUploadSyncManager$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            IllegalStateException v3_2 = com.yunke.repository.db.AppDB.Companion.get(this.b).getCrashLogUploadDao();
            String v0_1 = com.yunke.common.utils.e.r();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getToday()");
            v3_2.upsertByDayKey(v0_1, this.c);
            return kotlin.Unit.INSTANCE;
        }
    }
}
