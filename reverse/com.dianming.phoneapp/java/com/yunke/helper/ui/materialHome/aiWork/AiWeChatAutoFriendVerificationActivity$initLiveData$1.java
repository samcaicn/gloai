package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatAutoFriendVerificationActivity$initLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity a;

    AiWeChatAutoFriendVerificationActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.view.PTRefresh v5_19;
        com.yunke.util.j.a("historyLiveData", "获取数据1");
        if (p5 != null) {
            v5_19 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$initLiveData$1$WhenMappings.a[p5.ordinal()];
        } else {
            v5_19 = -1;
        }
        if (v5_19 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.N(this.a).getHistoryList(1);
            return;
        } else {
            com.yunke.util.LogUtils v2 = 0;
            if (v5_19 == 2) {
                com.yunke.view.PTRefresh v5_5 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.L(this.a);
                if (v5_5 != null) {
                    v2 = v5_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlRefresh.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v5_19 == 3) {
                    com.yunke.view.PTRefresh v5_9 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.L(this.a);
                    if (v5_9 != null) {
                        v2 = v5_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlRefresh.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v5_19 == 4) {
                        com.yunke.view.PTRefresh v5_13 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.L(this.a);
                        if (v5_13 != null) {
                            v2 = v5_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlRefresh.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v5_19 == 5) {
                            com.yunke.view.PTRefresh v5_18 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.L(this.a);
                            if (v5_18 != null) {
                                v2 = v5_18;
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
