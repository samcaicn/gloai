package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class GrowUpModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int k = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final androidx.lifecycle.MutableLiveData g;
    private int h;
    private int i;
    private int j;

    static GrowUpModel()
    {
        return;
    }

    public GrowUpModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = 1;
        this.i = 10;
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.e(p1, p2);
        return;
    }

    public final void a(int p3)
    {
        retrofit2.Call v3_3;
        if (p3 == 29) {
            v3_3 = "dy";
        } else {
            if (p3 == 31) {
                v3_3 = "xhs";
            } else {
                v3_3 = "wechat";
            }
        }
        com.yunke.common.net.d.witchNewWxz().k0(new com.yunke.common.net.request.AiCountTypeBody().setAnalysisPlatform(v3_3)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$getAiCount$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.f;
    }

    public final void e(boolean p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platform");
        if (p8 == null) {
            this.h = (this.h + 1);
        } else {
            this.h = 1;
        }
        retrofit2.Call v8_4 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.model.GrowUpPlatformLogsModel v0_2 = new com.yunke.repository.model.GrowUpPlatformLogsModel(0, 0, 0, 0, 15, 0);
        v0_2.setPageSize(this.i);
        v0_2.setPageNum(this.h);
        v0_2.setPlatform(p9);
        v8_4.Y0(v0_2).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$getGrowUpLogs$2(this));
        return;
    }

    public final void g(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$getGrowUpSetting$2 v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.model.GrowUpPlatformModel v1_1 = new com.yunke.repository.model.GrowUpPlatformModel(0, 1, 0);
        v1_1.setPlatform(p5);
        v0_3.o0(v1_1).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$getGrowUpSetting$2(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.c;
    }

    public final void i(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$getGrowUpSettingNew$2 v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.model.GrowUpPlatformModel v1_1 = new com.yunke.repository.model.GrowUpPlatformModel(0, 1, 0);
        v1_1.setPlatform(p5);
        v0_3.J0(v1_1).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$getGrowUpSettingNew$2(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.d;
    }

    public final int k()
    {
        return this.j;
    }

    public final int l()
    {
        return this.h;
    }

    public final int m()
    {
        return this.i;
    }

    public final androidx.lifecycle.MutableLiveData n()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData o()
    {
        return this.b;
    }

    public final void p(com.yunke.repository.model.TiktokGrowUpTaskModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        com.yunke.common.net.d.witchNewWxz().W2(p2).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$postGrowUpSetting$1(this));
        return;
    }

    public final void q(com.yunke.repository.model.TiktokGrowUpSettingEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        com.yunke.common.net.d.witchNewWxz().i(p2).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel$postGrowUpSettingNew$1(this));
        return;
    }

    public final void r(int p1)
    {
        this.j = p1;
        return;
    }

    public final void s(int p1)
    {
        this.h = p1;
        return;
    }

    public final void t(int p1)
    {
        this.i = p1;
        return;
    }
}
