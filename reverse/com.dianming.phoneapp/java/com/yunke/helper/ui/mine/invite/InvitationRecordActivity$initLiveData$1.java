package com.yunke.helper.ui.mine.invite;
final class InvitationRecordActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.InvitationRecordActivity a;

    InvitationRecordActivity$initLiveData$1(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0)
    {
        com.yunke.helper.ui.mine.invite.InvitationRecordActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel v0_1 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.O(p4);
        boolean v4_1 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.L(p4);
        if (!v4_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel.e(v0_1, v4_1.tvInvitationLeft.isSelected(), 0, 2, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        com.yunke.util.LogUtils.a.c("---viewModel.gptModelData");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p9, "it");
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3 = 0;
        if (p9.isEmpty()) {
            if (com.yunke.helper.ui.mine.invite.InvitationRecordActivity.O(this.a).getPageNum() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                if (v0_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                    v0_18 = 0;
                }
                v0_18.getLoadMoreModule().loadMoreEnd(1);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_21 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                    v0_21 = 0;
                }
                v0_21.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_24 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                if (v0_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                    v0_24 = 0;
                }
                v0_24.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_26 = p9.size();
            com.yunke.helper.ui.mine.invite.c v5_2 = 0;
            while (v5_2 < v0_26) {
                int v7_1;
                int v6 = (v5_2 + 1);
                com.yunke.helper.ui.mine.invite.c v5_0 = p9.get(v5_2);
                if ((v6 % 2) != 0) {
                    v7_1 = 0;
                } else {
                    v7_1 = 1;
                }
                ((com.yunke.common.net.entity.InvitationInfoEntity) v5_0).setEvenNumber(v7_1);
                v5_2 = v6;
            }
            if (com.yunke.helper.ui.mine.invite.InvitationRecordActivity.O(this.a).getPageNum() != 0) {
                if (p9.size() >= com.yunke.helper.ui.mine.invite.InvitationRecordActivity.O(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_33 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                    if (v0_33 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                        v0_33 = 0;
                    }
                    v0_33.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_36 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                    if (v0_36 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                        v0_36 = 0;
                    }
                    v0_36.getLoadMoreModule().loadMoreEnd(1);
                }
            } else {
                if (p9.size() >= com.yunke.helper.ui.mine.invite.InvitationRecordActivity.O(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_40 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                    if (v0_40 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                        v0_40 = 0;
                    }
                    v0_40.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.mine.invite.c(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_2 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                    if (v0_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                        v0_2 = 0;
                    }
                    v0_2.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_5 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
                    if (v0_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                        v0_5 = 0;
                    }
                    v0_5.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.mine.invite.InvitationRecordActivity.O(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_12 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
            if (v0_12 != null) {
                v3 = v0_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
            }
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_14 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.M(this.a);
            if (v0_14 != null) {
                v3 = v0_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
            }
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
