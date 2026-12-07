package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeWorkBenchesViewModel$getCount$1 implements retrofit2.Callback {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel a;

    HomeWorkBenchesViewModel$getCount$1(com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        return;
    }

    public void onResponse(retrofit2.Call p4, retrofit2.Response p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "response");
        if (!p5.isSuccessful()) {
            this.a.d().setValue(new java.util.HashMap());
            return;
        } else {
            int v4_3;
            int v4_2 = ((com.yunke.common.net.entity.StatsInfosEntity) p5.body());
            if (v4_2 == 0) {
                v4_3 = 0;
            } else {
                v4_3 = v4_2.getData();
            }
            if (v4_3 != 0) {
                String v0_2 = com.yunke.util.GsonUtils.a.d(v4_3);
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("-----data---");
                v1_1.append(v0_2);
                com.yunke.util.LogUtils.a.c(v1_1.toString());
                this.a.d().setValue(v4_3);
            }
            return;
        }
    }
}
