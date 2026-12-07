package com.yunke.helper.ui.home.viewmodel;
public final class HomeArticleViewModel$loadArticleTitleData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.HomeArticleViewModel a;

    HomeArticleViewModel$loadArticleTitleData$1(com.yunke.helper.ui.home.viewmodel.HomeArticleViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        v0_2.addAll(p5.getData());
        if (this.a.c().getValue() == null) {
            this.a.c().setValueState(v0_2);
            return;
        } else {
            com.yunke.helper.utils.MutableLiveDataStatus v5_6 = this.a.c().getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_6, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.common.net.entity.NameIdEntity>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.common.net.entity.NameIdEntity> }");
            com.yunke.helper.utils.MutableLiveDataStatus v5_7 = ((java.util.ArrayList) v5_6);
            if (v5_7.size() <= 0) {
                this.a.c().setValueState(v0_2);
                return;
            } else {
                com.yunke.helper.utils.MutableLiveDataStatus v5_10 = com.yunke.helper.ui.home.viewmodel.HomeArticleViewModel.a(this.a, v5_7, v0_2);
                String v2_1 = new StringBuilder();
                v2_1.append("-------首页标题是否刷新 ");
                v2_1.append(v5_10);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                if (v5_10 != null) {
                    this.a.c().setValueState(v0_2);
                }
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
