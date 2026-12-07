package com.yunke.helper.ui.wxWindows.scriptLibrary.fragment;
final class ScriptLibraryFragment$initLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment a;

    ScriptLibraryFragment$initLiveData$1(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.view.PTRefresh v5_11;
        if (p5 != null) {
            v5_11 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment$initLiveData$1$WhenMappings.a[p5.ordinal()];
        } else {
            v5_11 = -1;
        }
        com.yunke.util.LogUtils v1 = 0;
        if (v5_11 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            com.yunke.view.PTRefresh v5_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.o(this.a);
            if (v5_3 != null) {
                v1 = v5_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.srlRefresh.setRefreshing(1);
            return;
        } else {
            if (v5_11 == 2) {
                com.yunke.view.PTRefresh v5_6 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.o(this.a);
                if (v5_6 != null) {
                    v1 = v5_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1.srlRefresh.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v5_11 == 3) {
                    com.yunke.view.PTRefresh v5_12 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.o(this.a);
                    if (v5_12 != null) {
                        v1 = v5_12;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.srlRefresh.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v5_11 == 4) {
                        com.yunke.view.PTRefresh v5_16 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.o(this.a);
                        if (v5_16 != null) {
                            v1 = v5_16;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1.srlRefresh.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v5_11 == 5) {
                            com.yunke.view.PTRefresh v5_20 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.o(this.a);
                            if (v5_20 != null) {
                                v1 = v5_20;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1.srlRefresh.setRefreshing(0);
                            return;
                        } else {
                            com.yunke.view.PTRefresh v5_23 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.o(this.a);
                            if (v5_23 != null) {
                                v1 = v5_23;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1.srlRefresh.setRefreshing(0);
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
