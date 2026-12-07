package com.yunke.helper.ui.contactAddress.fragment;
final class ContactAddressNotAddedFragment$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment a;

    ContactAddressNotAddedFragment$bindLiveData$1(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p0)
    {
        com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment$bindLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.q(p1).i(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----notAddedData----");
        com.yunke.common.utils.f.a();
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_4 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.o(this.a);
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        v1_4.srlRefresh.setRefreshing(0);
        if ((p7 == null) || (p7.isEmpty())) {
            if (com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.q(this.a).getPageNum() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_5.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_10 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
                v1_10.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_13 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_13);
                v1_13.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.q(this.a).getPageNum() != 0) {
                if (p7.size() >= 20) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_16 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_16);
                    v1_16.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_12);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_12.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p7.size() >= com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.q(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_5 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5);
                    v2_5.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.contactAddress.fragment.f(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_8 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_8);
                    v2_8.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v2_11 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11);
                    v2_11.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_3 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.q(this.a).getPageNum();
        com.chad.library.adapter.base.module.BaseLoadMoreModule v2_1 = new StringBuilder();
        v2_1.append("-----pagenumber=");
        v2_1.append(v1_3);
        v0_0.c(v2_1.toString());
        if (com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.q(this.a).getPageNum() != 0) {
            com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_5 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.PhoneAddressBookModel>");
            v0_5.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_7 = com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.p(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.PhoneAddressBookModel>");
            v0_7.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
