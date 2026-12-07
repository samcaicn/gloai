package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$updateEnterpriseDetailsSetting$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$updateEnterpriseDetailsSetting$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        int v3_1;
        super.onError(p3);
        this.a.T().setValue(Boolean.FALSE);
        if (p3 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getMessage();
        }
        com.yunke.helper.util.f.a(v3_1);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        if ((p2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p2.getCode(), "10000"))) {
            this.a.T().setValue(Boolean.TRUE);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.T().setValue(Boolean.FALSE);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
