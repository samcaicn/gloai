package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeAiHistoryViewModel$getData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel a;

    HomeAiHistoryViewModel$getData$1(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.d().setValue(new java.util.ArrayList());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if ((p5 != null) && ((p5.getData() != null) && (((com.yunke.common.net.entity.AiHistoryTwoDataEntity) p5.getData()).getItems() != null))) {
            com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel v0_2 = ((com.yunke.common.net.entity.AiHistoryTwoDataEntity) p5.getData()).getItems();
            if ((v0_2 != null) && (!v0_2.isEmpty())) {
                androidx.lifecycle.MutableLiveData v5_3 = ((com.yunke.common.net.entity.AiHistoryTwoDataEntity) p5.getData()).getItems();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "body.data.items");
                com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel v0_6 = this.a;
                java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_3, 10));
                androidx.lifecycle.MutableLiveData v5_4 = v5_3.iterator();
                while (v5_4.hasNext()) {
                    com.yunke.common.net.entity.AiHistoryEntity v2_4 = ((com.yunke.common.net.entity.AiHistoryTwoEntity) v5_4.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "it");
                    v1_1.add(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel.a(v0_6, v2_4));
                }
                this.a.d().setValue(v1_1);
                return;
            }
        }
        this.a.d().setValue(new java.util.ArrayList());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
