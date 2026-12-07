package com.yunke.helper.ui.materialHome.frag;
final class HomeTaskFragment$initliveData$2 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$initliveData$2(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p6)
    {
        com.yunke.util.LogUtils v6_9;
        if (p6 != null) {
            v6_9 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$2$WhenMappings.a[p6.ordinal()];
        } else {
            v6_9 = -1;
        }
        String v0_3 = 1;
        if (v6_9 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            com.yunke.util.LogUtils v6_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a);
            StringBuilder v1_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.q(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            v6_2.k(1, v1_1);
            return;
        } else {
            String v2_0 = 0;
            if (v6_9 == 2) {
                com.yunke.util.LogUtils v6_4 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
                if (v6_4 != null) {
                    v2_0 = v6_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.srlTask.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v6_9 == 3) {
                    com.yunke.util.LogUtils v6_10 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
                    if (v6_10 != null) {
                        v2_0 = v6_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.srlTask.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v6_9 == 4) {
                        com.yunke.util.LogUtils v6_14 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
                        if (v6_14 != null) {
                            v2_0 = v6_14;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2_0.srlTask.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v6_9 == 5) {
                            com.yunke.util.LogUtils v6_18 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
                            if (v6_18 != null) {
                                v2_0 = v6_18;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2_0.srlTask.setRefreshing(0);
                            if (com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).h().getValue() == null) {
                                v0_3 = 0;
                            }
                            StringBuilder v1_11 = new StringBuilder();
                            v1_11.append("-----数据状态 task COMPLETE taskdata=");
                            v1_11.append(v0_3);
                            com.yunke.util.LogUtils.a.c(v1_11.toString());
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
