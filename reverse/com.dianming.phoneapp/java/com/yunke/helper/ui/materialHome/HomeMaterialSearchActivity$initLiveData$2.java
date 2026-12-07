package com.yunke.helper.ui.materialHome;
final class HomeMaterialSearchActivity$initLiveData$2 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity a;

    HomeMaterialSearchActivity$initLiveData$2(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.view.PTRefresh v5_10;
        if (p5 != null) {
            v5_10 = com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$initLiveData$2$WhenMappings.a[p5.ordinal()];
        } else {
            v5_10 = -1;
        }
        com.yunke.view.PTRefresh v1 = 0;
        if (v5_10 == 2) {
            com.yunke.view.PTRefresh v5_2 = com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.M(this.a);
            if (v5_2 != null) {
                v1 = v5_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.srl.setRefreshing(1);
            return;
        } else {
            if (v5_10 == 3) {
                com.yunke.view.PTRefresh v5_5 = com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.M(this.a);
                if (v5_5 != null) {
                    v1 = v5_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1.srl.setRefreshing(0);
                return;
            } else {
                if (v5_10 == 4) {
                    com.yunke.view.PTRefresh v5_9 = com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.M(this.a);
                    if (v5_9 != null) {
                        v1 = v5_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.srl.setRefreshing(0);
                    return;
                } else {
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
