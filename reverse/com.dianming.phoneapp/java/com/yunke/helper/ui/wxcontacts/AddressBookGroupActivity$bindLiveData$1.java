package com.yunke.helper.ui.wxcontacts;
final class AddressBookGroupActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity a;

    AddressBookGroupActivity$bindLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$bindLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(p1).m(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v3 = 0;
        if ((com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).g() != 3) && (com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).g() != 0)) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v1_1 = com.yunke.util.GsonUtils.a.d(p7);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_6 = new StringBuilder();
            v4_6.append("--------数据=");
            v4_6.append(v1_1);
            com.yunke.util.LogUtils.a.c(v4_6.toString());
            String v0_24 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
            if (v0_24 != null) {
                v3 = v0_24;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            if ((p7 == null) || (p7.isEmpty())) {
                if (com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).getPageNum() != 0) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                    if (v4_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_12 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_12.getLoadMoreModule(), 0, 1, 0);
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_6 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                    if (v1_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_6 = 0;
                    }
                    v1_6.setNewInstance(0);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_8 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                    if (v1_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_8 = 0;
                    }
                    v1_8.getLoadMoreModule().setEnableLoadMore(0);
                }
            } else {
                if (com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).getPageNum() != 0) {
                    if (p7.size() >= 10) {
                        String v0_28 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                        if (v0_28 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_28 = 0;
                        }
                        v0_28.getLoadMoreModule().loadMoreComplete();
                    } else {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_19 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                        if (v4_19 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v4_19 = 0;
                        }
                        com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_19.getLoadMoreModule(), 0, 1, 0);
                    }
                } else {
                    if (p7.size() >= com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).getPageSize()) {
                        String v0_4 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                        if (v0_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_4 = 0;
                        }
                        v0_4.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxcontacts.f(this.a));
                        String v0_7 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                        if (v0_7 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_7 = 0;
                        }
                        v0_7.getLoadMoreModule().setAutoLoadMore(1);
                        String v0_11 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                        if (v0_11 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_11 = 0;
                        }
                        v0_11.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                    }
                }
            }
            if (com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).getPageNum() != 0) {
                String v0_17 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                if (v0_17 != null) {
                    v3 = v0_17;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "it");
                v3.addData(p7);
                return;
            } else {
                String v0_21 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
                if (v0_21 != null) {
                    v3 = v0_21;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
                return;
            }
        }
    }
}
