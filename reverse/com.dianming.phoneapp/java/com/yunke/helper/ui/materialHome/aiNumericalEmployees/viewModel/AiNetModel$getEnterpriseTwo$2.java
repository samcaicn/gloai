package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getEnterpriseTwo$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$getEnterpriseTwo$2(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.V().setError("");
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.V().setError("");
        com.yunke.util.j.a("LogInterceptor===", "getEnterpriseTwo000000001111===");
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
        this.a.V().setError("");
        com.yunke.util.j.a("LogInterceptor===", "getEnterpriseTwo0000000022222===");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        if (p2.getData() != null) {
            com.yunke.helper.utils.MutableLiveDataStatus v0_8 = ((com.yunke.common.net.entity.EnterpriseBaseEntity) p2.getData()).getAgents();
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                this.a.V().setValueState(((com.yunke.common.net.entity.EnterpriseBaseEntity) p2.getData()).getAgents());
            }
        }
        com.yunke.util.j.a("LogInterceptor===", "getEnterpriseTwo00000000===");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
