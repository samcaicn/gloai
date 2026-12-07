package com.yunke.helper.ui.home.frag;
final class BrowseMsgFragment$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.BrowseMsgFragment a;

    BrowseMsgFragment$bindLiveData$2(com.yunke.helper.ui.home.frag.BrowseMsgFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.home.frag.BrowseMsgFragment p0)
    {
        com.yunke.helper.ui.home.frag.BrowseMsgFragment$bindLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.home.frag.BrowseMsgFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.home.frag.BrowseMsgFragment.q(p1).b(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        com.yunke.helper.ui.home.adapter.BrowseMsgAdapter v3 = 0;
        if ((p9 == null) || (p9.isEmpty())) {
            if (com.yunke.helper.ui.home.frag.BrowseMsgFragment.q(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                if (v4_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_5 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_5.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_8 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                if (v4_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_8 = 0;
                }
                v4_8.setNewInstance(0);
                if (this.a.isAdded()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                    if (v4_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_12 = 0;
                    }
                    v4_12.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireActivity(), "暂无系统消息"));
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_14 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                if (v4_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_14 = 0;
                }
                v4_14.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.home.frag.BrowseMsgFragment.q(this.a).getPageNum() != 1) {
                if (p9.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_15 = 0;
                    }
                    v0_15.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_22 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                    if (v4_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_22 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_22.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p9.size() >= com.yunke.helper.ui.home.frag.BrowseMsgFragment.q(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_19 = 0;
                    }
                    v0_19.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.home.frag.c(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_2 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                    if (v0_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_2 = 0;
                    }
                    v0_2.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_5 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
                    if (v0_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_5 = 0;
                    }
                    v0_5.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.home.frag.BrowseMsgFragment.q(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
            if (v0_11 != null) {
                v3 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MsgEntity.MsgDetailsEntity>");
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_13 = com.yunke.helper.ui.home.frag.BrowseMsgFragment.p(this.a);
            if (v0_13 != null) {
                v3 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MsgEntity.MsgDetailsEntity>");
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
