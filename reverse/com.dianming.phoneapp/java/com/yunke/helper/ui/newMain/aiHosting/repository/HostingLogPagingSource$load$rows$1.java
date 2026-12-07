package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingLogPagingSource$load$rows$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic int c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource d;

    HostingLogPagingSource$load$rows$1(java.util.List p1, int p2, com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$rows$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$rows$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p9);
            IllegalStateException v9_4 = new java.util.ArrayList();
            int v1 = this.c;
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource v2 = this.d;
            String v0_2 = this.b.iterator();
            int v3_0 = 0;
            while (v0_2.hasNext()) {
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v4_1 = v0_2.next();
                int v5 = (v3_0 + 1);
                if (v3_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v3_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.hostingLogRowsOf(((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) v4_1), ((v1 * 1000) + v3_0)).iterator();
                while (v3_2.hasNext()) {
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v4_5 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) v3_2.next());
                    if (com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource.a(v2).add(v4_5.Q())) {
                        v9_4.add(v4_5);
                    }
                }
                v3_0 = v5;
            }
            return v9_4;
        }
    }
}
