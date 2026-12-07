package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeFloatWindowSettingViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int b = 8;
    private final androidx.lifecycle.MutableLiveData a;

    static HomeFloatWindowSettingViewModel()
    {
        return;
    }

    public HomeFloatWindowSettingViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity a()
    {
        com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity v0_3 = com.yunke.common.utils.b0.h("key_chatting_analysis", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "json");
        if (v0_3.length() != 0) {
            com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity v0_2 = ((com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity));
            if (v0_2 != null) {
                return v0_2;
            } else {
                return new com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity(0, 0, 0, 7, 0);
            }
        } else {
            return new com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity(0, 0, 0, 7, 0);
        }
    }

    public final String b()
    {
        String v1 = "";
        com.yunke.util.LogUtils v0_6 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_6 == null) {
            v0_6 = "";
        }
        if (v0_6.length() > 0) {
            com.yunke.util.LogUtils v0_1 = new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel$getConfig$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, type)");
            com.yunke.util.LogUtils v0_4 = ((String) ((java.util.HashMap) v0_1).get("config"));
            if (v0_4 != null) {
                v1 = v0_4;
            }
            String v2_5 = new StringBuilder();
            v2_5.append("--getConfig--");
            v2_5.append(v1);
            com.yunke.util.LogUtils.a.c(v2_5.toString());
        }
        return v1;
    }

    public final String c(int p2)
    {
        if (!this.f()) {
            return String.valueOf(p2);
        } else {
            return "X";
        }
    }

    public final void d()
    {
        com.yunke.common.net.d.witchNewWxz().f3().enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel$getFrequencyData$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.a;
    }

    public final boolean f()
    {
        int v0_5 = com.yunke.login.l0.C().companyCode;
        if (((v0_5 != 0) && (v0_5.length() != 0)) || ((!com.yunke.common.utils.b0.n()) || (com.yunke.common.utils.b0.f("key_frequency_switch", 0) <= 0))) {
            return 0;
        } else {
            return 1;
        }
    }
}
