package com.yunke.helper.ui.newMain.material.repository;
final class MaterialRepository$getMaterialPage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;
    final synthetic int d;
    final synthetic Integer e;
    final synthetic boolean f;
    final synthetic String g;

    MaterialRepository$getMaterialPage$2(kotlin.jvm.functions.Function1 p1, int p2, int p3, Integer p4, boolean p5, String p6, kotlin.coroutines.Continuation p7)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$2(this.b, this.c, this.d, this.e, this.f, this.g, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlin.jvm.functions.Function1 v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Integer v1_1 = this.a;
        java.util.ArrayList v2 = 0;
        if (v1_1 == null) {
            Integer v1_2;
            kotlin.ResultKt.throwOnFailure(p14);
            java.util.List v14_8 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.common.net.request.phrasery.ListBody v4_0 = new com.yunke.common.net.request.phrasery.ListBody(0, 0, 0, 0, 0, 0, 63, 0);
            int v5_1 = this.d;
            Integer v6_1 = this.e;
            boolean v7_1 = this.f;
            String v8_1 = this.g;
            v4_0.setPageNum(this.c);
            v4_0.setPageSize(v5_1);
            v4_0.setPage(1);
            v4_0.setGroupId(v6_1);
            if (!v7_1) {
                v1_2 = 0;
            } else {
                v1_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
            }
            v4_0.setSupportMoments(v1_2);
            v4_0.setSearchValue(v8_1);
            java.util.List v14_1 = v14_8.r1(v4_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "witchNewWxz()\n          …     },\n                )");
            this.a = 1;
            p14 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v14_1, this);
            if (p14 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p14);
            }
        }
        java.util.List v14_6 = ((com.yunke.entity.YunkePageListCountEntity) ((com.yunke.entity.YunkeDataEntity) p14).getData());
        kotlin.jvm.functions.Function1 v0_2 = this.b;
        if (v0_2 != null) {
            Integer v1_4;
            if (v14_6 == null) {
                v1_4 = 0;
            } else {
                v1_4 = v14_6.getCount();
            }
            v0_2.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_4));
        }
        if (v14_6 != null) {
            v2 = v14_6.getPageList();
        }
        if (v2 != null) {
            return v2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }
}
