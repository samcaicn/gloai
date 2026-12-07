package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$selectAllValidAccounts$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    HostingSettingsRepository$selectAllValidAccounts$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$selectAllValidAccounts$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$selectAllValidAccounts$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            String v0_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "mContext");
            kotlin.Unit v5_2 = com.yunke.repository.db.AppDB.Companion.get(v0_4).getAppInstanceDao();
            String v0_2 = com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.c().iterator();
            while (v0_2.hasNext()) {
                java.util.Iterator v1_6 = v5_2.getAccountsByCategory(((String) ((kotlin.Pair) v0_2.next()).component1()));
                if (v1_6 == null) {
                    v1_6 = kotlin.collections.CollectionsKt.emptyList();
                }
                java.util.Iterator v1_7 = v1_6.iterator();
                while (v1_7.hasNext()) {
                    int v2_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_7.next());
                    if (v2_2.getErrorType() <= 0) {
                        v5_2.updateSelectById(v2_2.getId(), 1);
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
