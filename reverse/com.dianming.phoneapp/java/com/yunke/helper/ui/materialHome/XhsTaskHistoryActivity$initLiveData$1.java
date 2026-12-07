package com.yunke.helper.ui.materialHome;
final class XhsTaskHistoryActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity a;

    XhsTaskHistoryActivity$initLiveData$1(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p0)
    {
        com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$initLiveData$1.c(p0);
        return;
    }

    private static final void c(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel v0_1 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(p2);
        String v2_1 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.M(p2);
        if (v2_1 == null) {
            v2_1 = "";
        }
        v0_1.a(v2_1, 0);
        return;
    }

    public final void b(java.util.ArrayList p9)
    {
        String v0_7 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.K(this.a);
        com.yunke.helper.ui.materialHome.adapter.XhsTaskHistoryAdapter v1 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.rvSrl.setRefreshing(0);
        if ((p9 == null) || (p9.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                if (v4_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_9 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_9.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v2_15 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                if (v2_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_15 = 0;
                }
                v2_15.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v2_17 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                if (v2_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_17 = 0;
                }
                v2_17.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131233173, "暂无记录"));
            }
        } else {
            if (com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(this.a).getPageNum() != 1) {
                if (p9.size() >= com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_19 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                    if (v2_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_19 = 0;
                    }
                    v2_19.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_18 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                    if (v4_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_18 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_18.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p9.size() < com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(this.a).getPageSize()) {
                    if (p9.size() >= com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(this.a).getPageSize()) {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v2_0 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                        if (v2_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v2_0 = 0;
                        }
                        v2_0.getLoadMoreModule().loadMoreComplete();
                    } else {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_1 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                        if (v4_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v4_1 = 0;
                        }
                        com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_1.getLoadMoreModule(), 0, 1, 0);
                    }
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_3 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                    if (v2_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_3 = 0;
                    }
                    v2_3.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.d0(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_6 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                    if (v2_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_6 = 0;
                    }
                    v2_6.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_9 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
                    if (v2_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_9 = 0;
                    }
                    v2_9.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.N(this.a).getPageNum() != 1) {
            String v0_3 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
            if (v0_3 != null) {
                v1 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p9, "it");
            v1.addData(p9);
            return;
        } else {
            String v0_6 = com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.L(this.a);
            if (v0_6 != null) {
                v1 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setNewInstance(p9);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
