package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryMatchActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity a;

    ScriptLibraryMatchActivity$initLiveData$2(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$initLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(p1).g(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p12)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v0_0 = com.yunke.util.LogUtils.a;
        String v1_9 = com.yunke.util.GsonUtils.a.d(p12);
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v2_2 = new StringBuilder();
        v2_2.append("-----it---");
        v2_2.append(v1_9);
        v0_0.c(v2_2.toString());
        String v1_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.M(this.a);
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v2_0 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.srlRefresh.setRefreshing(0);
        if ((p12 == null) || (p12.isEmpty())) {
            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_10 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                if (v5_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_10 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_10.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_13 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                if (v5_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_13 = 0;
                }
                v5_13.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_15 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                if (v5_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_15 = 0;
                }
                v5_15.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231554, "暂无数据", 350));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_17 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                if (v5_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_17 = 0;
                }
                v5_17.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).getPageNum() != 1) {
                if (p12.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_16 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                    if (v3_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_16 = 0;
                    }
                    v3_16.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_24 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                    if (v5_24 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_24 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_24.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p12.size() >= com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                    if (v3_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_2 = 0;
                    }
                    v3_2.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.j(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                    if (v3_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_5 = 0;
                    }
                    v3_5.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                    if (v3_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_8 = 0;
                    }
                    v3_8.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).getPageNum() != 1) {
            v0_0.c("--viewModel.pageNum == ssssss");
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v0_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
            if (v0_2 != null) {
                v2_0 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p12, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.ScriptLibraryEntity>");
            v2_0.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p12));
            return;
        } else {
            v0_0.c("--viewModel.pageNum == 1--");
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v0_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
            if (v0_4 != null) {
                v2_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p12, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.ScriptLibraryEntity>");
            v2_0.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p12));
            return;
        }
    }
}
