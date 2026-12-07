package com.yunke.helper.ui.newMain.material.match;
final class MatchResultController$load$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;

    MatchResultController$load$1(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.material.match.MatchResultController$load$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.match.MatchResultController$load$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            StringBuilder v1_4 = this.b;
            java.util.ArrayList v4_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_4, 10));
            StringBuilder v1_0 = v1_4.iterator();
            while (v1_0.hasNext()) {
                v4_0.add(((com.yunke.helper.ui.newMain.material.match.MatchResultController$MatchHit) v1_0.next()).a());
            }
            this.a = 1;
            p10 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.j(v4_0, this);
            if (p10 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        java.util.ArrayList v4_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(((Iterable) p10), 10));
        kotlin.Unit v10_4 = ((Iterable) p10).iterator();
        while (v10_4.hasNext()) {
            v4_2.add(com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toLibraryRow(((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v10_4.next())));
        }
        com.yunke.helper.ui.newMain.material.match.MatchResultController.a().setValue(new com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState(v4_2, 0, 1, 2, 0));
        kotlin.Unit v10_7 = this.b.size();
        String v0_4 = v4_2.size();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("命中浮层加载 hits=");
        v1_3.append(v10_7);
        v1_3.append(" 实际行=");
        v1_3.append(v0_4);
        com.yunke.util.j.c("MatchResult", v1_3.toString());
        return kotlin.Unit.INSTANCE;
    }
}
