package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class HomeIntelligentAssistantBottomHistoryFragment$initRv$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment a;

    HomeIntelligentAssistantBottomHistoryFragment$initRv$2(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment$initRv$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_1 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(p2);
        int v2_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(p2);
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        v0_1.m(0, v2_3.getData().size());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_29 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).getPageNum();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionBottomHistoryAdapter v1_2 = p7.size();
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment v2_4 = new StringBuilder();
        v2_4.append(v0_29);
        v2_4.append("---");
        v2_4.append(v1_2);
        com.yunke.util.j.a("列表", v2_4.toString());
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_20 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.o(this.a);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionBottomHistoryAdapter v1_0 = 0;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.srlRefresh.setRefreshing(0);
        if (p7.isEmpty()) {
            if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_30 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                if (v0_30 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_30 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v0_30.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_33 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                if (v0_33 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_33 = 0;
                }
                v0_33.setNewInstance(0);
            }
        } else {
            if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).getPageNum() != 1) {
                if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).getPageNum() <= com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).B()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_41 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                    if (v0_41 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_41 = 0;
                    }
                    v0_41.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_44 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                    if (v0_44 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_44 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v0_44.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).B() >= com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).getPageNum()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                    if (v0_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_3 = 0;
                    }
                    v0_3.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.r(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_6 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                    if (v0_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_6 = 0;
                    }
                    v0_6.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_9 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_9 = 0;
                    }
                    v0_9.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.q(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_16 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
            if (v0_16 != null) {
                v1_0 = v0_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel>");
            v1_0.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.p(this.a);
            if (v0_18 != null) {
                v1_0 = v0_18;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel>");
            v1_0.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
