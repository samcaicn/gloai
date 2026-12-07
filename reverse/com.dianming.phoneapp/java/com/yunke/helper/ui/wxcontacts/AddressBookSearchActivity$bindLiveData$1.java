package com.yunke.helper.ui.wxcontacts;
final class AddressBookSearchActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity a;

    AddressBookSearchActivity$bindLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p0)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity$bindLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(p2).d(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.M(p2), 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p8)
    {
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v3 = 0;
        if ((p8 == null) || (p8.isEmpty())) {
            if (com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(this.a).getPageNum() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                if (v4_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_5 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_5.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_7 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                if (v1_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_7 = 0;
                }
                v1_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_9 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                if (v1_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_9 = 0;
                }
                v1_9.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "未搜索到相关通讯录好友"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_11 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                if (v1_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_11 = 0;
                }
                v1_11.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(this.a).getPageNum() != 0) {
                if (p8.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_15 = 0;
                    }
                    v0_15.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_15 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v4_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_15 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_15.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p8.size() >= com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_19 = 0;
                    }
                    v0_19.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxcontacts.n(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    v0_1.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    v0_4.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_3 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(this.a).getPageNum();
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_3 = new StringBuilder();
        v4_3.append("-----pagenumber=");
        v4_3.append(v1_3);
        com.yunke.util.LogUtils.a.c(v4_3.toString());
        if (com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(this.a).getPageNum() != 0) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
            if (v0_11 != null) {
                v3 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.WechatFriendInformationModel>");
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_13 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
            if (v0_13 != null) {
                v3 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.WechatFriendInformationModel>");
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        }
    }
}
