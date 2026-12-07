package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatAutoFriendVerificationActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity a;

    AiWeChatAutoFriendVerificationActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$initLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.N(p1).getHistoryList(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p13)
    {
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter v0_0 = com.yunke.util.LogUtils.a;
        String v1_0 = com.yunke.util.GsonUtils.a;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v2_19 = v1_0.d(p13);
        String v3_6 = new StringBuilder();
        v3_6.append("-----it---");
        v3_6.append(v2_19);
        v0_0.c(v3_6.toString());
        com.chad.library.adapter.base.module.BaseLoadMoreModule v2_7 = v1_0.d(p13);
        String v3_1 = new StringBuilder();
        v3_1.append("获取数据2");
        v3_1.append(v2_7);
        com.yunke.util.j.a("getWechatVideoCommentHistoryList", v3_1.toString());
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter v5 = 0;
        if ((p13 == null) || (p13.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.N(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_11 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                if (v6_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_11 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v6_11.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_14 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                if (v6_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_14 = 0;
                }
                v6_14.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_16 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                if (v6_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_16 = 0;
                }
                v6_16.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231227, "暂无记录", 350));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v6_18 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                if (v6_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_18 = 0;
                }
                v6_18.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.N(this.a).getPageNum() != 1) {
                if (p13.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_21 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                    if (v2_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_21 = 0;
                    }
                    v2_21.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v6_25 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                    if (v6_25 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v6_25 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v6_25.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p13.size() >= com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.N(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_3 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                    if (v2_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_3 = 0;
                    }
                    v2_3.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.aiWork.p1(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_6 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                    if (v2_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_6 = 0;
                    }
                    v2_6.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_10 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
                    if (v2_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_10 = 0;
                    }
                    v2_10.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.N(this.a).getPageNum() != 1) {
            String v1_1 = v1_0.d(p13);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v2_16 = new StringBuilder();
            v2_16.append("getWechatVideoCommentHistoryList--viewModel.pageNum historyWechatVideoCommentLiveData== ");
            v2_16.append(v1_1);
            v0_0.c(v2_16.toString());
            com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
            if (v0_2 != null) {
                v5 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p13, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.FriendVerificationTemplateModel>");
            v5.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p13));
            return;
        } else {
            v0_0.c("getWechatVideoCommentHistoryList--viewModel.pageNum == 1--");
            com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.M(this.a);
            if (v0_4 != null) {
                v5 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p13, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.FriendVerificationTemplateModel>");
            v5.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p13));
            return;
        }
    }
}
