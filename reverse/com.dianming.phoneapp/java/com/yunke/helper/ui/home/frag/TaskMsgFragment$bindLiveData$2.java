package com.yunke.helper.ui.home.frag;
final class TaskMsgFragment$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.TaskMsgFragment a;

    TaskMsgFragment$bindLiveData$2(com.yunke.helper.ui.home.frag.TaskMsgFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.home.frag.TaskMsgFragment p0)
    {
        com.yunke.helper.ui.home.frag.TaskMsgFragment$bindLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.home.frag.TaskMsgFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.home.frag.TaskMsgFragment.q(p1).b(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        com.yunke.helper.ui.home.frag.TaskMsgFragment v1_7 = p9.size();
        int v2_3 = com.yunke.helper.ui.home.frag.TaskMsgFragment.q(this.a).getPageNum();
        String v3_2 = new StringBuilder();
        v3_2.append("-----数据状态 data=");
        v3_2.append(v1_7);
        v3_2.append(" pageNum=");
        v3_2.append(v2_3);
        com.yunke.util.LogUtils.a.c(v3_2.toString());
        com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter v4_1 = 0;
        if (p9.isEmpty()) {
            if (com.yunke.helper.ui.home.frag.TaskMsgFragment.q(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_24 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                if (v0_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_24 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v0_24.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_27 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                if (v0_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_27 = 0;
                }
                v0_27.setNewInstance(0);
                if (this.a.isAdded()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_31 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                    if (v0_31 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_31 = 0;
                    }
                    v0_31.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireActivity(), "暂无任务通知"));
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_33 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                if (v0_33 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_33 = 0;
                }
                v0_33.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.home.frag.TaskMsgFragment.q(this.a).getPageNum() != 1) {
                if (p9.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_40 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                    if (v0_40 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_40 = 0;
                    }
                    v0_40.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_43 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                    if (v0_43 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_43 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v0_43.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p9.size() >= com.yunke.helper.ui.home.frag.TaskMsgFragment.q(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    v0_4.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.home.frag.y(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_7 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                    if (v0_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_7 = 0;
                    }
                    v0_7.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_10 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
                    if (v0_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_10 = 0;
                    }
                    v0_10.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.home.frag.TaskMsgFragment.q(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_16 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
            if (v0_16 != null) {
                v4_1 = v0_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.TaskSystemMsgEntity>");
            v4_1.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.home.frag.TaskMsgFragment.p(this.a);
            if (v0_18 != null) {
                v4_1 = v0_18;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.TaskSystemMsgEntity>");
            v4_1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
