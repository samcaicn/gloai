package com.yunke.helper.ui.home;
final class MainActivity$bindLiveData$6$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.home.MainActivity b;
    final synthetic java.util.List c;

    MainActivity$bindLiveData$6$1(com.yunke.helper.ui.home.MainActivity p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.home.MainActivity$bindLiveData$6$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.home.MainActivity$bindLiveData$6$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            IllegalStateException v3_2 = com.yunke.repository.db.AppDB.Companion.get(this.b).getRpaFunctionDao();
            String v0_1 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it");
            v3_2.rpaFunctionInsert(v0_1);
            return kotlin.Unit.INSTANCE;
        }
    }
}
