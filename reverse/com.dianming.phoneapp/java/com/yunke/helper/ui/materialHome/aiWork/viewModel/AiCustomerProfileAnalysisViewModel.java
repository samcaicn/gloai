package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiCustomerProfileAnalysisViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int h = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private int f;
    private int g;

    static AiCustomerProfileAnalysisViewModel()
    {
        return;
    }

    public AiCustomerProfileAnalysisViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.yunke.helper.utils.MutableLiveDataStatus();
        Boolean v0_10 = new androidx.lifecycle.MutableLiveData();
        this.c = v0_10;
        androidx.lifecycle.MutableLiveData v1_1 = new androidx.lifecycle.MutableLiveData();
        this.d = v1_1;
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = 1;
        this.g = 10;
        v0_10.setValue(Boolean.FALSE);
        v1_1.setValue(Boolean.valueOf((android.text.TextUtils.isEmpty(com.yunke.login.l0.C().getCompanyCode()) ^ 1)));
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.getHistoryList(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.c;
    }

    public final void b()
    {
        if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            com.yunke.common.net.d.F().a().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel$getAiQuota$2(this));
        } else {
            com.yunke.common.net.d.A().f("WXZ").enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel$getAiQuota$1(this));
        }
        com.yunke.common.net.d.witchNewWxz().L().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel$getAiQuota$3(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.d;
    }

    public final void e()
    {
        com.yunke.common.net.d.witchNewWxz().s2().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel$getCount$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity g()
    {
        com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity v0_3 = com.yunke.common.utils.b0.h("key_ai_customer_profile_setting", "");
        reflect.Type v2_4 = new com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity("", 1);
        if (android.text.TextUtils.isEmpty(v0_3)) {
            return v2_4;
        } else {
            com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity v0_1 = new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel$getEntity$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson<AiCustom…>() {}.type\n            )");
            return ((com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity) v0_1);
        }
    }

    public final void getHistoryList(boolean p3)
    {
        if (p3 == null) {
            this.f = (this.f + 1);
        } else {
            this.f = 1;
        }
        com.yunke.common.net.d.witchNewWxz().u0(new com.yunke.common.net.request.PagingBody().pageSize(this.g).pageNum(this.f)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel$getHistoryList$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getHistoryLiveData()
    {
        return this.b;
    }

    public final int getPageNum()
    {
        return this.f;
    }

    public final int getPageSize()
    {
        return this.g;
    }

    public final void setPageNum(int p1)
    {
        this.f = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.g = p1;
        return;
    }
}
