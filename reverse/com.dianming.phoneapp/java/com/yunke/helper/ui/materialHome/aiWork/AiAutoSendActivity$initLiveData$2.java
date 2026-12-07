package com.yunke.helper.ui.materialHome.aiWork;
final class AiAutoSendActivity$initLiveData$2 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity a;

    AiAutoSendActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.view.PTRefresh v5_11;
        if (p5 != null) {
            v5_11 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$2$WhenMappings.a[p5.ordinal()];
        } else {
            v5_11 = -1;
        }
        com.yunke.util.LogUtils v2 = 0;
        if (v5_11 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel.d(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.N(this.a), 1, 0, 2, 0);
            return;
        } else {
            if (v5_11 == 2) {
                com.yunke.view.PTRefresh v5_5 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(this.a);
                if (v5_5 != null) {
                    v2 = v5_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlRefresh.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v5_11 == 3) {
                    com.yunke.view.PTRefresh v5_10 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(this.a);
                    if (v5_10 != null) {
                        v2 = v5_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlRefresh.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v5_11 == 4) {
                        com.yunke.view.PTRefresh v5_15 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(this.a);
                        if (v5_15 != null) {
                            v2 = v5_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlRefresh.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v5_11 == 5) {
                            com.yunke.view.PTRefresh v5_19 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(this.a);
                            if (v5_19 != null) {
                                v2 = v5_19;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.srlRefresh.setRefreshing(0);
                            return;
                        } else {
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
