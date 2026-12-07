package com.yunke.helper.ui.mine.invite;
final class InviteFriendActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.InviteFriendActivity a;

    InviteFriendActivity$initLiveData$1(com.yunke.helper.ui.mine.invite.InviteFriendActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.mine.invite.InviteFriendActivity p0)
    {
        com.yunke.helper.ui.mine.invite.InviteFriendActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.mine.invite.InviteFriendActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(p1).b(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "it");
        com.yunke.helper.ui.mine.adapter.InviteBoundAdapter v2 = 0;
        if (p7.isEmpty()) {
            if (com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(this.a).getPageNum() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                if (v0_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_15 = 0;
                }
                v0_15.getLoadMoreModule().loadMoreEnd(1);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                if (v0_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_18 = 0;
                }
                v0_18.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_21 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_21 = 0;
                }
                v0_21.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(this.a).getPageNum() != 0) {
                if (p7.size() >= com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_28 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                    if (v0_28 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_28 = 0;
                    }
                    v0_28.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_31 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                    if (v0_31 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_31 = 0;
                    }
                    v0_31.getLoadMoreModule().loadMoreEnd(1);
                }
            } else {
                if (p7.size() >= com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_36 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                    if (v0_36 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_36 = 0;
                    }
                    v0_36.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.mine.invite.e(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_39 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                    if (v0_39 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_39 = 0;
                    }
                    v0_39.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    v0_4.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
            if (v0_11 != null) {
                v2 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_13 = com.yunke.helper.ui.mine.invite.InviteFriendActivity.K(this.a);
            if (v0_13 != null) {
                v2 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
