package com.yunke.helper.ui.associated;
final class AssociatedWechatFriends$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.associated.AssociatedWechatFriends a;

    AssociatedWechatFriends$bindLiveData$2(com.yunke.helper.ui.associated.AssociatedWechatFriends p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.associated.AssociatedWechatFriends p0)
    {
        com.yunke.helper.ui.associated.AssociatedWechatFriends$bindLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.associated.AssociatedWechatFriends p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.associated.AssociatedWechatFriends.P(p1).b(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p8)
    {
        androidx.constraintlayout.widget.ConstraintLayout v5 = 0;
        if ((p8 == null) || (p8.isEmpty())) {
            if (com.yunke.helper.ui.associated.AssociatedWechatFriends.P(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_19 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v0_19.getLoadMoreModule(), 0, 1, 0);
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v6_4 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                if (v6_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_4 = 0;
                }
                v6_4.setNewInstance(0);
                androidx.constraintlayout.widget.ConstraintLayout v6_6 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                if (v6_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_6 = 0;
                }
                v6_6.getLoadMoreModule().setEnableLoadMore(0);
                androidx.constraintlayout.widget.ConstraintLayout v6_9 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
                if (v6_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_9 = 0;
                }
                v6_9.clFriends.setVisibility(8);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_22 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
                if (v0_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_22 = 0;
                }
                v0_22.clNoting.setVisibility(0);
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v6_12 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
            if (v6_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_12 = 0;
            }
            v6_12.clFriends.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v6_15 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
            if (v6_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_15 = 0;
            }
            v6_15.clNoting.setVisibility(8);
            if (com.yunke.helper.ui.associated.AssociatedWechatFriends.P(this.a).getPageNum() != 1) {
                if (p8.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_29 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                    if (v0_29 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_29 = 0;
                    }
                    v0_29.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_32 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                    if (v0_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_32 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v0_32.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p8.size() >= com.yunke.helper.ui.associated.AssociatedWechatFriends.P(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_3 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                    if (v0_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_3 = 0;
                    }
                    v0_3.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.associated.d(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_6 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                    if (v0_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_6 = 0;
                    }
                    v0_6.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_9 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_9 = 0;
                    }
                    v0_9.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.associated.AssociatedWechatFriends.P(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
            if (v0_15 != null) {
                v5 = v0_15;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.helper.entity.AssociatedMultiEntity>");
            v5.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_17 = com.yunke.helper.ui.associated.AssociatedWechatFriends.N(this.a);
            if (v0_17 != null) {
                v5 = v0_17;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.helper.entity.AssociatedMultiEntity>");
            v5.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        }
    }
}
