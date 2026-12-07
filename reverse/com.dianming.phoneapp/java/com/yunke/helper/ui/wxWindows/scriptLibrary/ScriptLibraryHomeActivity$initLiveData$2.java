package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryHomeActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity a;

    ScriptLibraryHomeActivity$initLiveData$2(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(p1).s(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p12)
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_20 = com.yunke.util.GsonUtils.a.d(p12);
        boolean v1_4 = new StringBuilder();
        v1_4.append("-----it---");
        v1_4.append(v0_20);
        com.yunke.util.j.c("ScriptLibrary", v1_4.toString());
        if ((p12 == null) || (p12.isEmpty())) {
            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_6 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                if (v5_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_6 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_6.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_9 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                if (v5_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_9 = 0;
                }
                v5_9.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_11 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                if (v5_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_11 = 0;
                }
                v5_11.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231554, "暂无数据", 350));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v5_13 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                if (v5_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v5_13 = 0;
                }
                v5_13.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).getPageNum() != 1) {
                if (p12.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_22 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                    if (v0_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_22 = 0;
                    }
                    v0_22.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v5_20 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                    if (v5_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_20 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v5_20.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p12.size() >= com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                    if (v0_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_2 = 0;
                    }
                    v0_2.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.f(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                    if (v0_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_5 = 0;
                    }
                    v0_5.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_9 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_9 = 0;
                    }
                    v0_9.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).getPageNum() != 1) {
            com.yunke.util.j.c("ScriptLibrary", "--viewModel.pageNum == ssssss");
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_16 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_16 = 0;
            }
            if (!kotlin.jvm.internal.TypeIntrinsics.isMutableList(p12)) {
                p12 = 0;
            }
            if (p12 == null) {
                p12 = new java.util.ArrayList();
            }
            v0_16.addData(p12);
            return;
        } else {
            com.yunke.util.j.c("ScriptLibrary", "--viewModel.pageNum == 1--");
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.M(this.a);
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_19 = 0;
            }
            if (!kotlin.jvm.internal.TypeIntrinsics.isMutableList(p12)) {
                p12 = 0;
            }
            if (p12 == null) {
                p12 = new java.util.ArrayList();
            }
            v0_19.setNewInstance(p12);
            return;
        }
    }
}
