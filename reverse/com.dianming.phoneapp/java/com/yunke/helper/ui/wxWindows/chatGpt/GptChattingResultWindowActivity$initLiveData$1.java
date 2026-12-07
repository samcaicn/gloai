package com.yunke.helper.ui.wxWindows.chatGpt;
final class GptChattingResultWindowActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity a;

    GptChattingResultWindowActivity$initLiveData$1(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel.c(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.R(p7), com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.M(p7), 0, 0, 4, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p11)
    {
        int v1_3 = com.yunke.util.GsonUtils.a.d(p11);
        String v2_2 = new StringBuilder();
        v2_2.append("-----it---");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter v3_0 = 0;
        if ((p11 == null) || (p11.isEmpty())) {
            if (com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.R(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_7 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v4_7 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_7.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_10 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                if (v4_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v4_10 = 0;
                }
                v4_10.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                if (v4_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v4_12 = 0;
                }
                v4_12.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231227, "暂无记录", 350));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_14 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                if (v4_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v4_14 = 0;
                }
                v4_14.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.R(this.a).getPageNum() != 1) {
                if (p11.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                        v0_19 = 0;
                    }
                    v0_19.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_21 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                    if (v4_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                        v4_21 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_21.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p11.size() >= com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.R(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_2 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                    if (v0_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                        v0_2 = 0;
                    }
                    v0_2.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxWindows.chatGpt.m(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_5 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                    if (v0_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                        v0_5 = 0;
                    }
                    v0_5.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_9 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                        v0_9 = 0;
                    }
                    v0_9.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.R(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
            if (v0_15 != null) {
                v3_0 = v0_15;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p11, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.gpt.GptChattingResultEntity>");
            v3_0.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p11));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_17 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
            if (v0_17 != null) {
                v3_0 = v0_17;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p11, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.gpt.GptChattingResultEntity>");
            v3_0.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p11));
            return;
        }
    }
}
