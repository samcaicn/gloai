package com.yunke.helper.ui.materialHome;
final class HomeAiHistoryActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeAiHistoryActivity a;

    HomeAiHistoryActivity$initLiveData$2(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p0)
    {
        com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$initLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.util.LogUtils.a.c("---fff----kkk----");
        com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.M(p2).g(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p11)
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----数据恢复到------");
        String v1_1 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.K(this.a);
        com.yunke.helper.ui.materialHome.adapter.HomeAiHistoryAdapter v2 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.rvSrl.setRefreshing(0);
        String v1_7 = (com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a() ^ 1);
        if ((p11 == null) || (p11.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.M(this.a).getPageNum() != v1_7) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_11 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                if (v6_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_11 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v6_11.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_18 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                if (v3_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_18 = 0;
                }
                v3_18.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_20 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                if (v3_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_20 = 0;
                }
                v3_20.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131230838, "暂无记录", 400));
            }
        } else {
            if (com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.M(this.a).getPageNum() != v1_7) {
                if (p11.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_22 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                    if (v3_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_22 = 0;
                    }
                    v3_22.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v6_19 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                    if (v6_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v6_19 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v6_19.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_24 = p11.size();
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_22 = new StringBuilder();
                v6_22.append("--it.size--");
                v6_22.append(v3_24);
                v0_0.c(v6_22.toString());
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_0 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.M(this.a).getPageSize();
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_1 = new StringBuilder();
                v6_1.append("--viewModel.pageSiz--");
                v6_1.append(v3_0);
                v0_0.c(v6_1.toString());
                if (p11.size() >= com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.M(this.a).getPageSize()) {
                    v0_0.c("---?????");
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_6 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                    if (v3_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_6 = 0;
                    }
                    v3_6.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.d(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_9 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                    if (v3_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_9 = 0;
                    }
                    v3_9.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_12 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
                    if (v3_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_12 = 0;
                    }
                    v3_12.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.M(this.a).getPageNum() != v1_7) {
            v0_0.c("-----bbbbb---");
            String v0_2 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
            if (v0_2 != null) {
                v2 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p11, "it");
            v2.addData(p11);
            return;
        } else {
            v0_0.c("-----aaaaa---");
            String v0_5 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.L(this.a);
            if (v0_5 != null) {
                v2 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p11));
            return;
        }
    }
}
