package com.yunke.helper.ui.inputAdd.frag;
final class InputAddedFragment$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.inputAdd.frag.InputAddedFragment a;

    InputAddedFragment$bindLiveData$1(com.yunke.helper.ui.inputAdd.frag.InputAddedFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.inputAdd.frag.InputAddedFragment p0)
    {
        com.yunke.helper.ui.inputAdd.frag.InputAddedFragment$bindLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.inputAdd.frag.InputAddedFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.o(p1).g(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p6)
    {
        if ((p6 == null) || (p6.isEmpty())) {
            if (com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.o(this.a).c() != 0) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v3_2 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v3_2.getLoadMoreModule(), 0, 1, 0);
            } else {
                StringBuilder v2_2 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                v2_2.setNewInstance(0);
                com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_9 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                v0_9.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.o(this.a).c() != 0) {
                if (p6.size() >= 20) {
                    com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_12 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_12);
                    v0_12.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_10 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_10);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v3_10.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p6.size() >= com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.o(this.a).getPageSize()) {
                    com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_16 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_16);
                    v0_16.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.inputAdd.frag.b(this.a));
                    com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_19 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_19);
                    v0_19.getLoadMoreModule().setAutoLoadMore(1);
                    com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_22 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_22);
                    v0_22.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        com.yunke.helper.ui.inputAdd.frag.InputAddedFragment v1_9 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.o(this.a).c();
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("-----pagenumber=");
        v2_4.append(v1_9);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        if (com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.o(this.a).c() != 0) {
            com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_5 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p6, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.InputAddPersonModel>");
            v0_5.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p6));
            return;
        } else {
            com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_7 = com.yunke.helper.ui.inputAdd.frag.InputAddedFragment.n(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p6, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.InputAddPersonModel>");
            v0_7.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p6));
            return;
        }
    }
}
