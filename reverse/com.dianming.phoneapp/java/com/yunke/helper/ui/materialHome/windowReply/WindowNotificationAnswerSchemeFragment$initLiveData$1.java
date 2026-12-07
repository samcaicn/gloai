package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment a;

    WindowNotificationAnswerSchemeFragment$initLiveData$1(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.util.LogUtils.a.c("---fff----kkk----");
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(p2).d(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p10)
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----数据恢复到------");
        String v1_1 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.p(this.a);
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter v2 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.srlRefresh.setRefreshing(0);
        if ((p10 == null) || (p10.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_10 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                if (v5_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_10 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_10.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_17 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                if (v3_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_17 = 0;
                }
                v3_17.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_19 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                if (v3_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_19 = 0;
                }
                v3_19.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a.requireActivity(), 2131233173, "暂无任务"));
            }
        } else {
            if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).getPageNum() != 1) {
                if (p10.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_21 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                    if (v3_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_21 = 0;
                    }
                    v3_21.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_19 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                    if (v5_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_19 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_19.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_23 = p10.size();
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_22 = new StringBuilder();
                v5_22.append("--it.size--");
                v5_22.append(v3_23);
                v0_0.c(v5_22.toString());
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_27 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).getPageSize();
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_0 = new StringBuilder();
                v5_0.append("--viewModel.pageSiz--");
                v5_0.append(v3_27);
                v0_0.c(v5_0.toString());
                if (p10.size() >= com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).getPageSize()) {
                    v0_0.c("---?????");
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_4 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                    if (v3_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_4 = 0;
                    }
                    v3_4.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.windowReply.e(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                    if (v3_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_8 = 0;
                    }
                    v3_8.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_11 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
                    if (v3_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_11 = 0;
                    }
                    v3_11.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).getPageNum() != 1) {
            v0_0.c("-----bbbbb---");
            String v0_2 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
            if (v0_2 != null) {
                v2 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "it");
            v2.addData(p10);
            return;
        } else {
            v0_0.c("-----aaaaa---");
            String v0_5 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
            if (v0_5 != null) {
                v2 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p10, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AutoReplyEntity>");
            v2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p10));
            return;
        }
    }
}
