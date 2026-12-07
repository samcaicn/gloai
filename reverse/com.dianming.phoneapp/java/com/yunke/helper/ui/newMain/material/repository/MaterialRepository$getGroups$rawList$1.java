package com.yunke.helper.ui.newMain.material.repository;
final class MaterialRepository$getGroups$rawList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.internal.Ref$IntRef b;
    final synthetic Integer c;

    MaterialRepository$getGroups$rawList$1(kotlin.jvm.internal.Ref$IntRef p1, Integer p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$rawList$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$rawList$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            java.util.List v11_8 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.common.net.request.phrasery.GroupListBody v3_0 = new com.yunke.common.net.request.phrasery.GroupListBody(0, 0, 0, 0, 15, 0);
            Integer v4_1 = this.c;
            v3_0.setPageNum(this.b.element);
            v3_0.setPageSize(20);
            v3_0.setPage(1);
            v3_0.setGroupId(v4_1);
            java.util.List v11_1 = v11_8.q1(v3_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "witchNewWxz()\n          …                        )");
            this.a = 1;
            p11 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v11_1, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        java.util.List v11_7;
        java.util.List v11_6 = ((com.yunke.entity.YunkePageListCountEntity) ((com.yunke.entity.YunkeDataEntity) p11).getData());
        if (v11_6 == null) {
            v11_7 = 0;
        } else {
            v11_7 = v11_6.getPageList();
        }
        if (v11_7 == null) {
            v11_7 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v11_7;
    }
}
