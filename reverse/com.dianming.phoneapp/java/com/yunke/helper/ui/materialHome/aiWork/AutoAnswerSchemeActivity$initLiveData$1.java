package com.yunke.helper.ui.materialHome.aiWork;
final class AutoAnswerSchemeActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity a;

    AutoAnswerSchemeActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.M(p1).c(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p10)
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_9 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.K(this.a);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1 = 0;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.srlRefresh.setRefreshing(0);
        if ((p10 == null) || (p10.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.M(this.a).getPageNum() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_6 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_6 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_6.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                if (v0_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_11 = 0;
                }
                v0_11.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_13 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                if (v0_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_13 = 0;
                }
                v0_13.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231227, "暂无方案", 500));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_16 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                if (v0_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_16 = 0;
                }
                v0_16.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.M(this.a).getPageNum() != 0) {
                if (p10.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_19 = 0;
                    }
                    v0_19.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_15 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                    if (v4_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_15 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_15.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p10.size() >= com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.M(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_0 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                    if (v2_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_0 = 0;
                    }
                    v2_0.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.aiWork.c5(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_3 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                    if (v2_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_3 = 0;
                    }
                    v2_3.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_6 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
                    if (v2_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_6 = 0;
                    }
                    v2_6.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.M(this.a).getPageNum() != 0) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_6 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
            if (v0_6 != null) {
                v1 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            if (p10 == null) {
                p10 = new java.util.ArrayList();
            }
            v1.addData(p10);
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_8 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(this.a);
            if (v0_8 != null) {
                v1 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setNewInstance(p10);
            return;
        }
    }
}
