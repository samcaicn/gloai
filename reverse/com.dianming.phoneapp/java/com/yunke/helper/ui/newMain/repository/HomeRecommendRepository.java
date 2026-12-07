package com.yunke.helper.ui.newMain.repository;
public final class HomeRecommendRepository {
    public static final com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$Companion a = None;
    public static final int b = 0;
    public static final int c = 10;

    static HomeRecommendRepository()
    {
        com.yunke.helper.ui.newMain.repository.HomeRecommendRepository.a = new com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$Companion(0);
        return;
    }

    public HomeRecommendRepository()
    {
        return;
    }

    public final Object a(int p15, int p16, Integer p17, kotlin.coroutines.Continuation p18)
    {
        java.util.Iterator v1_1;
        if (!(p18 instanceof com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$getRecommendPage$1)) {
            v1_1 = new com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$getRecommendPage$1(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$getRecommendPage$1) p18);
            Object v2_2 = ((com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$getRecommendPage$1) p18).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.HomeRecommendRepository$getRecommendPage$1) p18).c = (v2_2 - -2147483648);
            }
        }
        java.util.ArrayList v0_1 = v1_1.a;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v3_0 = v1_1.c;
        if (!v3_0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            java.util.ArrayList v0_2 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.common.net.request.phrasery.ListBody v5_1 = new com.yunke.common.net.request.phrasery.ListBody(0, 0, 0, 0, 0, 0, 63, 0);
            v5_1.setPageNum(p15);
            v5_1.setPageSize(p16);
            v5_1.setPage(1);
            v5_1.setGroupId(p17);
            java.util.ArrayList v0_3 = v0_2.R0(v5_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "witchNewWxz()\n          …         },\n            )");
            v1_1.c = 1;
            v0_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v0_3, v1_1);
            if (v0_1 == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
        java.util.ArrayList v0_9;
        java.util.ArrayList v0_8 = ((com.yunke.entity.YunkePageListCountEntity) ((com.yunke.entity.YunkeDataEntity) v0_1).getData());
        if (v0_8 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_8.getPageList();
        }
        if (v0_9 == null) {
            v0_9 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.Iterator v1_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_9, 10));
        java.util.ArrayList v0_10 = v0_9.iterator();
        while (v0_10.hasNext()) {
            Object v2_9 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v0_10.next());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "it");
            v1_5.add(com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toRecommendRow(v2_9));
        }
        java.util.ArrayList v0_12 = new java.util.ArrayList();
        java.util.Iterator v1_6 = v1_5.iterator();
        while (v1_6.hasNext()) {
            Object v2_7 = v1_6.next();
            if (!kotlin.text.StringsKt.isBlank(((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) v2_7).j())) {
                v0_12.add(v2_7);
            }
        }
        return v0_12;
    }
}
