package com.yunke.helper.ui.followersWork.tiktok;
final class TiktokFollowersHistoryActivity$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity a;

    TiktokFollowersHistoryActivity$bindLiveData$2(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM.g(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Q(p7), com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.P(p7), 0, 0, 4, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p13)
    {
        com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter v0_6 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
        com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter v1 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.srlTokerRecord.setRefreshing(0);
        com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter v0_1 = com.yunke.util.LogUtils.a;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_4 = p13.size();
        int v4_1 = new StringBuilder();
        v4_1.append("--viewModel.pageNum == 1--");
        v4_1.append(v3_4);
        v0_1.c(v4_1.toString());
        if (p13.isEmpty()) {
            if (com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Q(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_13 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                if (v3_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_13 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v3_13.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_16 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                if (v3_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_16 = 0;
                }
                v3_16.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_18 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                if (v3_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_18 = 0;
                }
                v3_18.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231227, "暂无记录", 350));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_20 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                if (v3_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_20 = 0;
                }
                v3_20.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Q(this.a).getPageNum() != 1) {
                if (p13.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_17 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                    if (v2_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_17 = 0;
                    }
                    v2_17.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_27 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                    if (v3_27 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_27 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v3_27.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p13.size() >= com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Q(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_2 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                    if (v2_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_2 = 0;
                    }
                    v2_2.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.followersWork.tiktok.f(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_5 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                    if (v2_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_5 = 0;
                    }
                    v2_5.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_8 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                    if (v2_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_8 = 0;
                    }
                    v2_8.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v2_11 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
                if (v2_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_11 = 0;
                }
                v2_11.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p13));
            }
        }
        if (com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Q(this.a).getPageNum() != 1) {
            v0_1.c("--viewModel.pageNum == ssssss");
            com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter v0_3 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
            if (v0_3 != null) {
                v1 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p13, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.model.TiktokFollowersPushTaskModel>");
            v1.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p13));
            return;
        } else {
            v0_1.c("--viewModel.pageNum == 1--");
            com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter v0_5 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.O(this.a);
            if (v0_5 != null) {
                v1 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p13, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.model.TiktokFollowersPushTaskModel>");
            v1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p13));
            return;
        }
    }
}
