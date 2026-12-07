package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationReplyActivity$initLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity a;

    WindowNotificationReplyActivity$initLiveData$1(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.view.PTRefresh v5_10;
        if (p5 != null) {
            v5_10 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initLiveData$1$WhenMappings.a[p5.ordinal()];
        } else {
            v5_10 = -1;
        }
        if (v5_10 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            return;
        } else {
            com.yunke.util.LogUtils v2 = 0;
            if (v5_10 == 2) {
                com.yunke.view.PTRefresh v5_2 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(this.a);
                if (v5_2 != null) {
                    v2 = v5_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlRefresh.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v5_10 == 3) {
                    com.yunke.view.PTRefresh v5_7 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(this.a);
                    if (v5_7 != null) {
                        v2 = v5_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlRefresh.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v5_10 == 4) {
                        com.yunke.view.PTRefresh v5_12 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(this.a);
                        if (v5_12 != null) {
                            v2 = v5_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlRefresh.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v5_10 == 5) {
                            com.yunke.view.PTRefresh v5_16 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(this.a);
                            if (v5_16 != null) {
                                v2 = v5_16;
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
