package com.yunke.helper.ui.materialHome;
final class HomeTaskListActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskListActivity a;

    HomeTaskListActivity$initLiveData$1(com.yunke.helper.ui.materialHome.HomeTaskListActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.HomeTaskListActivity p0)
    {
        com.yunke.helper.ui.materialHome.HomeTaskListActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.HomeTaskListActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.util.LogUtils.a.c("---fff----kkk----");
        com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(p2).d(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p11)
    {
        com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----数据恢复到------");
        String v1_1 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.K(this.a);
        com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter v2 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.rvSrl.setRefreshing(0);
        if ((p11 == null) || (p11.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_20 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                if (v5_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_20 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_20.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_23 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                if (v5_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_23 = 0;
                }
                v5_23.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_25 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                if (v5_25 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_25 = 0;
                }
                v5_25.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131233173, "暂无任务"));
            }
        } else {
            if (com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(this.a).getPageNum() != 1) {
                if (p11.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_31 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                    if (v5_31 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_31 = 0;
                    }
                    v5_31.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_34 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                    if (v5_34 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_34 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_34.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_36 = p11.size();
                com.yunke.helper.ui.materialHome.HomeTaskListActivity v6_11 = new StringBuilder();
                v6_11.append("--it.size--");
                v6_11.append(v5_36);
                v0_0.c(v6_11.toString());
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_40 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(this.a).getPageSize();
                com.yunke.helper.ui.materialHome.HomeTaskListActivity v6_13 = new StringBuilder();
                v6_13.append("--viewModel.pageSiz--");
                v6_13.append(v5_40);
                v0_0.c(v6_13.toString());
                if (p11.size() >= com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(this.a).getPageSize()) {
                    v0_0.c("---?????");
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_4 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                    if (v5_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_4 = 0;
                    }
                    v5_4.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.v(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_7 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                    if (v5_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_7 = 0;
                    }
                    v5_7.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_10 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
                    if (v5_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_10 = 0;
                    }
                    v5_10.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p11, "it");
        java.util.List v11_1 = com.yunke.helper.ui.materialHome.TaskTypeUtil.b(com.yunke.helper.ui.materialHome.TaskTypeUtil.a, p11, 0, 2, 0);
        v0_0.c(com.yunke.util.GsonUtils.a.d(v11_1));
        int v3_5 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(this.a).getPageNum();
        com.chad.library.adapter.base.module.BaseLoadMoreModule v5_14 = new StringBuilder();
        v5_14.append("--viewModel.pageNum-");
        v5_14.append(v3_5);
        v0_0.c(v5_14.toString());
        if (com.yunke.helper.ui.materialHome.HomeTaskListActivity.M(this.a).getPageNum() != 1) {
            v0_0.c("-----bbbbb---");
            com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter v0_2 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
            if (v0_2 != null) {
                v2 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.addData(v11_1);
            return;
        } else {
            v0_0.c("-----aaaaa---");
            com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter v0_4 = com.yunke.helper.ui.materialHome.HomeTaskListActivity.L(this.a);
            if (v0_4 != null) {
                v2 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setNewInstance(v11_1);
            return;
        }
    }
}
