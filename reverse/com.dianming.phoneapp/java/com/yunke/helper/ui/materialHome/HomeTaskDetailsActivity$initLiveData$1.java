package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p4)
    {
        androidx.constraintlayout.widget.Group v4_10;
        if (p4 != null) {
            v4_10 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$1$WhenMappings.a[p4.ordinal()];
        } else {
            v4_10 = -1;
        }
        if (v4_10 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            return;
        } else {
            if (v4_10 == 2) {
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v4_10 == 3) {
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v4_10 == 4) {
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.utils.LiveDataStatus.d.b(), "任务已删除")) {
                            androidx.constraintlayout.widget.Group v4_9 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
                            int v0_8 = 0;
                            if (v4_9 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v4_9 = 0;
                            }
                            v4_9.clEmpty.setVisibility(0);
                            androidx.constraintlayout.widget.Group v4_13 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
                            if (v4_13 != null) {
                                v0_8 = v4_13;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_8.groupSl.setVisibility(8);
                        }
                    }
                    return;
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
