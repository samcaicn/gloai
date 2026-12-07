package com.yunke.helper.ui.newMain.repository;
final class CusListRepository$getTodayAccounts$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    CusListRepository$getTodayAccounts$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            java.util.List v6_1 = com.yunke.common.net.d.y().b(new com.yunke.common.net.request.TodayAccountsBody(0, 0, 3, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "witchQuarkus().todayAccounts(TodayAccountsBody())");
            this.a = 1;
            p6 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v6_1, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        java.util.List v6_5 = ((com.yunke.entity.YunkeDataListEntity) p6).getData();
        if (v6_5 == null) {
            v6_5 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v6_5;
    }
}
