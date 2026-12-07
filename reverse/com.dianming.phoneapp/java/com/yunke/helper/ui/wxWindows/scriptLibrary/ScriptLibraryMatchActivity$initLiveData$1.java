package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryMatchActivity$initLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity a;

    ScriptLibraryMatchActivity$initLiveData$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p9)
    {
        String v0_2;
        if (p9 != null) {
            v0_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$initLiveData$1$WhenMappings.a[p9.ordinal()];
        } else {
            v0_2 = -1;
        }
        if (v0_2 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            return;
        } else {
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v4 = 0;
            if (v0_2 == 2) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v9_11 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.M(this.a);
                if (v9_11 != null) {
                    v4 = v9_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v4.srlRefresh.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v0_2 == 3) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v9_15 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.M(this.a);
                    if (v9_15 != null) {
                        v4 = v9_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.srlRefresh.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v0_2 == 4) {
                        String v0_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.M(this.a);
                        if (v0_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_5 = 0;
                        }
                        v0_5.srlRefresh.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        if (kotlin.jvm.internal.Intrinsics.areEqual("数据为空", p9.b())) {
                            if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).getPageNum() != 1) {
                                com.chad.library.adapter.base.module.BaseLoadMoreModule v9_24 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                                if (v9_24 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                    v9_24 = 0;
                                }
                                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v9_24.getLoadMoreModule(), 0, 1, 0);
                            } else {
                                com.chad.library.adapter.base.module.BaseLoadMoreModule v9_28 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                                if (v9_28 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                    v9_28 = 0;
                                }
                                v9_28.setNewInstance(0);
                                com.chad.library.adapter.base.module.BaseLoadMoreModule v9_30 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                                if (v9_30 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                    v9_30 = 0;
                                }
                                v9_30.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.a, 2131231554, "暂无数据", 350));
                                com.chad.library.adapter.base.module.BaseLoadMoreModule v9_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                                if (v9_1 != null) {
                                    v4 = v9_1;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                }
                                v4.getLoadMoreModule().setEnableLoadMore(0);
                                return;
                            }
                        }
                        return;
                    } else {
                        if (v0_2 == 5) {
                            com.chad.library.adapter.base.module.BaseLoadMoreModule v9_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.M(this.a);
                            if (v9_5 != null) {
                                v4 = v9_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v4.srlRefresh.setRefreshing(0);
                            return;
                        } else {
                            com.chad.library.adapter.base.module.BaseLoadMoreModule v9_8 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.M(this.a);
                            if (v9_8 != null) {
                                v4 = v9_8;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v4.srlRefresh.setRefreshing(0);
                            return;
                        }
                    }
                }
            }
        }
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.helper.utils.LiveDataStatus) p1));
        return;
    }
}
