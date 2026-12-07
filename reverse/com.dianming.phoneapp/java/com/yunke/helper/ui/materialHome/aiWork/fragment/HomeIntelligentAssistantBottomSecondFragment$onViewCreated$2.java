package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class HomeIntelligentAssistantBottomSecondFragment$onViewCreated$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment a;

    HomeIntelligentAssistantBottomSecondFragment$onViewCreated$2(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment$onViewCreated$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_1 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(p2);
        int v2_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(p2);
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        v0_1.G(0, v2_3.getData().size());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        try {
            com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter v0_6 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.n(this.a);
            com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter v1 = 0;
        } catch (Exception) {
            return;
        }
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.srlRefresh.setRefreshing(0);
        if ((p7 == null) || (p7.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_6 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_6 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_6.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v2_9 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                if (v2_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_9 = 0;
                }
                v2_9.setNewInstance(0);
            }
        } else {
            if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).getPageNum() != 1) {
                if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).getPageNum() <= com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).B()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_11 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                    if (v2_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_11 = 0;
                    }
                    v2_11.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_15 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                    if (v4_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_15 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_15.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).B() >= com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).getPageNum()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_17 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                    if (v2_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_17 = 0;
                    }
                    v2_17.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.t(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_0 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                    if (v2_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_0 = 0;
                    }
                    v2_0.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
                    if (v2_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_3 = 0;
                    }
                    v2_3.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.p(this.a).getPageNum() != 1) {
            com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter v0_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
            if (v0_3 != null) {
                v1 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.model.DailyWorkSummaryModel>");
            v1.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiWork.adapter.DailyWorkSummaryAdapter v0_5 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomSecondFragment.o(this.a);
            if (v0_5 != null) {
                v1 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.model.DailyWorkSummaryModel>");
            v1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
