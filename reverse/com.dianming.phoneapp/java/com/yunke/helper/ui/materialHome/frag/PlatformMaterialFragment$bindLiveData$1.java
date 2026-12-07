package com.yunke.helper.ui.materialHome.frag;
final class PlatformMaterialFragment$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment a;

    PlatformMaterialFragment$bindLiveData$1(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.util.LogUtils v5_10;
        if (p5 != null) {
            v5_10 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$bindLiveData$1$WhenMappings.a[p5.ordinal()];
        } else {
            v5_10 = -1;
        }
        if (v5_10 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            return;
        } else {
            com.yunke.util.LogUtils v2 = 0;
            if (v5_10 == 2) {
                com.yunke.util.LogUtils v5_2 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.o(this.a);
                if (v5_2 != null) {
                    v2 = v5_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlArticle.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v5_10 == 3) {
                    com.yunke.util.LogUtils v5_7 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.o(this.a);
                    if (v5_7 != null) {
                        v2 = v5_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlArticle.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v5_10 == 4) {
                        com.yunke.util.LogUtils v5_12 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.o(this.a);
                        if (v5_12 != null) {
                            v2 = v5_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlArticle.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v5_10 == 5) {
                            com.yunke.util.LogUtils v5_16 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.o(this.a);
                            if (v5_16 != null) {
                                v2 = v5_16;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.srlArticle.setRefreshing(0);
                            com.yunke.util.LogUtils.a.c("-----数据状态 COMPLETE");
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
