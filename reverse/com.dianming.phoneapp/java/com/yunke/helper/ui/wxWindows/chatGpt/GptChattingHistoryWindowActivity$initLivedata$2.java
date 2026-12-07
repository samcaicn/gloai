package com.yunke.helper.ui.wxWindows.chatGpt;
final class GptChattingHistoryWindowActivity$initLivedata$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity a;

    GptChattingHistoryWindowActivity$initLivedata$2(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initLivedata$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.P(p2).a(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.Q(p2), 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter v1_3 = com.yunke.util.GsonUtils.a.d(p7);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v2_13 = new StringBuilder();
        v2_13.append("-----it---");
        v2_13.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_13.toString());
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter v0_6 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.N(this.a);
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter v1_2 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.srl.setRefreshing(0);
        if ((p7 == null) || (p7.isEmpty())) {
            if (com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.P(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_6 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_6 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_6.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v2_12 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                if (v2_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_12 = 0;
                }
                v2_12.setNewInstance(0);
                this.a.Y();
            }
        } else {
            if (com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.P(this.a).getPageNum() != 1) {
                if (p7.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_16 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                    if (v2_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_16 = 0;
                    }
                    v2_16.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_13 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                    if (v4_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_13 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_13.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p7.size() >= com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.P(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_20 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                    if (v2_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_20 = 0;
                    }
                    v2_20.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxWindows.chatGpt.j(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_1 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                    if (v2_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_1 = 0;
                    }
                    v2_1.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_4 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
                    if (v2_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_4 = 0;
                    }
                    v2_4.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.P(this.a).getPageNum() != 1) {
            com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter v0_3 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
            if (v0_3 != null) {
                v1_2 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.gpt.GptChattingHistoryEntity>");
            v1_2.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter v0_5 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.a);
            if (v0_5 != null) {
                v1_2 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.gpt.GptChattingHistoryEntity>");
            v1_2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
