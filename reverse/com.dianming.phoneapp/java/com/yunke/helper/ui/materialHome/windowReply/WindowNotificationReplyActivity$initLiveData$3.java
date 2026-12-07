package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationReplyActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity a;

    WindowNotificationReplyActivity$initLiveData$3(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p0)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initLiveData$3.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel.d(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.N(p3), 0, 0, 2, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        int v1_3 = com.yunke.util.GsonUtils.a.d(p9);
        String v2_2 = new StringBuilder();
        v2_2.append("-----it---");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter v3_0 = 0;
        if ((p9 == null) || (p9.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.N(this.a).getPageNum() != 1) {
                com.yunke.helper.widget.EmptyRvView v4_7 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_7 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_7.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.yunke.helper.widget.EmptyRvView v4_10 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                if (v4_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_10 = 0;
                }
                v4_10.setNewInstance(0);
                com.yunke.helper.widget.EmptyRvView v4_12 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                if (v4_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_12 = 0;
                }
                v4_12.getLoadMoreModule().setEnableLoadMore(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                if (v0_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_18 = 0;
                }
                v0_18.setEmptyView(new com.yunke.helper.widget.EmptyRvView(this.a, 2131233173, "暂无历史记录"));
            }
        } else {
            if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.N(this.a).getPageNum() != 1) {
                if (p9.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_20 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                    if (v0_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_20 = 0;
                    }
                    v0_20.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.yunke.helper.widget.EmptyRvView v4_21 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                    if (v4_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_21 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_21.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p9.size() >= com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.N(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    v0_1.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.windowReply.h(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    v0_4.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_8 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
                    if (v0_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_8 = 0;
                    }
                    v0_8.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.N(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_14 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
            if (v0_14 != null) {
                v3_0 = v0_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AutoReplyHistoryEntity>");
            v3_0.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_16 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.M(this.a);
            if (v0_16 != null) {
                v3_0 = v0_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AutoReplyHistoryEntity>");
            v3_0.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
