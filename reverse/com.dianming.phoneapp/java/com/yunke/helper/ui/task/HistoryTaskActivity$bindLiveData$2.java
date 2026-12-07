package com.yunke.helper.ui.task;
final class HistoryTaskActivity$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.task.HistoryTaskActivity a;

    HistoryTaskActivity$bindLiveData$2(com.yunke.helper.ui.task.HistoryTaskActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.task.HistoryTaskActivity p0)
    {
        com.yunke.helper.ui.task.HistoryTaskActivity$bindLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.task.HistoryTaskActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.R().d(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        com.yunke.helper.ui.home.adapter.TaskAdapter v3 = 0;
        if ((p9 == null) || (p9.isEmpty())) {
            if (this.a.R().getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_4 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                if (v4_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_4 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_4.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_7 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_7 = 0;
                }
                v4_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                if (v4_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_9 = 0;
                }
                v4_9.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "没有历史任务"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_11 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                if (v4_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_11 = 0;
                }
                v4_11.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (this.a.R().getPageNum() != 1) {
                if (p9.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_14 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                    if (v0_14 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_14 = 0;
                    }
                    v0_14.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_19 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                    if (v4_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_19 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_19.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p9.size() >= this.a.R().getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                    if (v0_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_18 = 0;
                    }
                    v0_18.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.task.d(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    v0_1.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    v0_4.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (this.a.R().getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_10 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
            if (v0_10 != null) {
                v3 = v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.helper.entity.TaskMultiEntity>");
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_12 = com.yunke.helper.ui.task.HistoryTaskActivity.N(this.a);
            if (v0_12 != null) {
                v3 = v0_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.helper.entity.TaskMultiEntity>");
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
