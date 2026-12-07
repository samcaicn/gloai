package com.yunke.helper.ui.inputAdd.frag;
final class InputNotAddedFragment$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment a;

    InputNotAddedFragment$bindLiveData$1(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p0)
    {
        com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment$bindLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.o(p1).i(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----notAddedData----");
        if ((p7 == null) || (p7.isEmpty())) {
            if (com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.o(this.a).getPageNum() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_4 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_4.getLoadMoreModule(), 0, 1, 0);
            } else {
                String v3_1 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                v3_1.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_5 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                v1_5.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.o(this.a).getPageNum() != 0) {
                if (p7.size() >= 20) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_8 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                    v1_8.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_11 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_11);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_11.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p7.size() >= com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.o(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_12 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_12);
                    v1_12.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.inputAdd.frag.d(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_15 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_15);
                    v1_15.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_18 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_18);
                    v1_18.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_22 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.o(this.a).getPageNum();
        com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment v2_6 = new StringBuilder();
        v2_6.append("-----pagenumber=");
        v2_6.append(v1_22);
        v0_0.c(v2_6.toString());
        if (com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.o(this.a).getPageNum() != 0) {
            com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_5 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.InputAddPersonModel>");
            v0_5.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_7 = com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.n(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.InputAddPersonModel>");
            v0_7.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
