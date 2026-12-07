package com.yunke.helper.ui.materialHome.frag;
final class HomeTaskFragment$initliveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$initliveData$3(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$3.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v0_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(p2);
        String v2_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.q(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        v0_1.k(0, v2_1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p10)
    {
        com.yunke.util.LogUtils.a.c("-----数据恢复到------");
        java.util.List v3 = 0;
        if ((p10 == null) || (p10.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_24 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                if (v4_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_24 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_24.getLoadMoreModule(), 0, 1, 0);
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.s(this.a).N().getValue(), Boolean.FALSE)) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_32 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_32 = 0;
                    }
                    v4_32.getLoadMoreModule().setEnableLoadMore(0);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_35 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a);
                    com.yunke.helper.widget.EmptyTaskView v5_8 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.q(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8);
                    if (v4_35.j(v5_8)) {
                        java.util.List v10_4 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                        if (v10_4 != null) {
                            v3 = v10_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v3.setNewInstance(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).c());
                        return;
                    }
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_38 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                if (v4_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_38 = 0;
                }
                v4_38.setNewInstance(0);
                if (this.a.isAdded()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_42 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_42 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_42 = 0;
                    }
                    v4_42.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a.requireActivity(), 2131233173, "暂无任务"));
                }
            }
        } else {
            if (com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).getPageNum() != 1) {
                if (p10.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_2 = 0;
                    }
                    v4_2.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_6 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_6 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_6.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p10.size() >= com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_11 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_11 = 0;
                    }
                    v4_11.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.frag.j(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_14 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_14 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_14 = 0;
                    }
                    v4_14.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_18 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
                    if (v4_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_18 = 0;
                    }
                    v4_18.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).getPageNum() != 1) {
            int v1_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_2 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "it");
            v1_2.addData(com.yunke.helper.ui.materialHome.TaskTypeUtil.b(com.yunke.helper.ui.materialHome.TaskTypeUtil.a, p10, 0, 2, 0));
            return;
        } else {
            int v1_4 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(this.a);
            if (v1_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_4 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "it");
            v1_4.setNewInstance(com.yunke.helper.ui.materialHome.TaskTypeUtil.b(com.yunke.helper.ui.materialHome.TaskTypeUtil.a, p10, 0, 2, 0));
            return;
        }
    }
}
