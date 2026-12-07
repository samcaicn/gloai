package com.yunke.helper.ui.materialHome.aiWork;
final class AiCustomerProfileAnalysisActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity a;

    AiCustomerProfileAnalysisActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$initLiveData$3.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(p1).getHistoryList(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p12)
    {
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter v0_0 = com.yunke.util.LogUtils.a;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_17 = com.yunke.util.GsonUtils.a.d(p12);
        int v2_2 = new StringBuilder();
        v2_2.append("-----it---");
        v2_2.append(v1_17);
        v0_0.c(v2_2.toString());
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter v4 = 0;
        if ((p12 == null) || (p12.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_7 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                if (v5_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_7 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_7.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_10 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                if (v5_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_10 = 0;
                }
                v5_10.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_12 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                if (v5_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_12 = 0;
                }
                v5_12.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231227, "暂无记录", 350));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_14 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                if (v5_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_14 = 0;
                }
                v5_14.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).getPageNum() != 1) {
                if (p12.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_19 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                    if (v1_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_19 = 0;
                    }
                    v1_19.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_21 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                    if (v5_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_21 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_21.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p12.size() >= com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_3 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                    if (v1_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_3 = 0;
                    }
                    v1_3.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.aiWork.j(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_6 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                    if (v1_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_6 = 0;
                    }
                    v1_6.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_10 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
                    if (v1_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_10 = 0;
                    }
                    v1_10.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).getPageNum() != 1) {
            v0_0.c("--viewModel.pageNum == ssssss");
            com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
            if (v0_2 != null) {
                v4 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p12, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.CustomerProfileInfoEntity>");
            v4.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p12));
            return;
        } else {
            v0_0.c("--viewModel.pageNum == 1--");
            com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(this.a);
            if (v0_4 != null) {
                v4 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p12, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.CustomerProfileInfoEntity>");
            v4.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p12));
            return;
        }
    }
}
