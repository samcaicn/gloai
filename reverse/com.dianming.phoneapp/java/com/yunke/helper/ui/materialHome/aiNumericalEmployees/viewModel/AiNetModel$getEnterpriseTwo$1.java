package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getEnterpriseTwo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;
    final synthetic String b;

    AiNetModel$getEnterpriseTwo$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        this.a.Q().setError("");
        String v2_4 = this.b;
        String v3_4 = new StringBuilder();
        v3_4.append("enterpriseTwoList--netFail");
        v3_4.append(v2_4);
        com.yunke.util.j.a("LogInterceptor===", v3_4.toString());
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        super.onError(p3);
        this.a.Q().setError("");
        String v3_4 = this.b;
        String v0_1 = new StringBuilder();
        v0_1.append("enterpriseTwoList22");
        v0_1.append(v3_4);
        com.yunke.util.j.a("LogInterceptor===", v0_1.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.Q().setError("");
        String v2_1 = this.b;
        String v3_2 = new StringBuilder();
        v3_2.append("enterpriseTwoList33");
        v3_2.append(v2_1);
        com.yunke.util.j.a("LogInterceptor===", v3_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        if (p2.getData() != null) {
            com.yunke.helper.utils.MutableLiveDataStatus v0_8 = ((com.yunke.common.net.entity.EnterpriseBaseEntity) p2.getData()).getAgents();
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                this.a.Q().setValueState(((com.yunke.common.net.entity.EnterpriseBaseEntity) p2.getData()).getAgents());
            }
        }
        com.yunke.util.j.a("LogInterceptor===", "getEnterpriseTwo00===");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
