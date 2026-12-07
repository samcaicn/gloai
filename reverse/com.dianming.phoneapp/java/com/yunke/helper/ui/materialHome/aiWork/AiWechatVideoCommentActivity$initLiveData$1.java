package com.yunke.helper.ui.materialHome.aiWork;
final class AiWechatVideoCommentActivity$initLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity a;

    AiWechatVideoCommentActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p6)
    {
        com.yunke.view.PTRefresh v6_19;
        com.yunke.util.j.a("getWechatVideoCommentHistoryList", "获取数据1");
        if (p6 != null) {
            v6_19 = com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$initLiveData$1$WhenMappings.a[p6.ordinal()];
        } else {
            v6_19 = -1;
        }
        if (v6_19 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity.N(this.a).n(1, 0);
            return;
        } else {
            com.yunke.util.LogUtils v3 = 0;
            if (v6_19 == 2) {
                com.yunke.view.PTRefresh v6_5 = com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity.L(this.a);
                if (v6_5 != null) {
                    v3 = v6_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v3.srlRefresh.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v6_19 == 3) {
                    com.yunke.view.PTRefresh v6_9 = com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity.L(this.a);
                    if (v6_9 != null) {
                        v3 = v6_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v3.srlRefresh.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v6_19 == 4) {
                        com.yunke.view.PTRefresh v6_13 = com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity.L(this.a);
                        if (v6_13 != null) {
                            v3 = v6_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v3.srlRefresh.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v6_19 == 5) {
                            com.yunke.view.PTRefresh v6_18 = com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity.L(this.a);
                            if (v6_18 != null) {
                                v3 = v6_18;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v3.srlRefresh.setRefreshing(0);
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
