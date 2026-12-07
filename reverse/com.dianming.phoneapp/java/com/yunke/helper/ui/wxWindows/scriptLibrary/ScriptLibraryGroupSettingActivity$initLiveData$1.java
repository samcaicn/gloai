package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryGroupSettingActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity a;

    ScriptLibraryGroupSettingActivity$initLiveData$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p0)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(p1).c(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v3 = 0;
        if ((p7 == null) || (p7.isEmpty())) {
            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                if (v4_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_4 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_4.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_7 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_7 = 0;
                }
                v4_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                if (v4_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_9 = 0;
                }
                v4_9.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(this.a).getPageNum() != 1) {
                if (p7.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                    if (v0_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_11 = 0;
                    }
                    v0_11.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_17 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                    if (v4_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_17 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_17.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p7.size() >= com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_15 = 0;
                    }
                    v0_15.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.b(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_18 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                    if (v0_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_18 = 0;
                    }
                    v0_18.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    v0_1.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_7 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            if (v0_7 != null) {
                v3 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.ScriptGroupNameEntity>");
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_9 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            if (v0_9 != null) {
                v3 = v0_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.ScriptGroupNameEntity>");
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
