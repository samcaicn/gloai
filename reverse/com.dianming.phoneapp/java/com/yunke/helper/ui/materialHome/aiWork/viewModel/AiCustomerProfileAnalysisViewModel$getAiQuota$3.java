package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiCustomerProfileAnalysisViewModel$getAiQuota$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel a;

    AiCustomerProfileAnalysisViewModel$getAiQuota$3(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeBooleanDataEntity p2)
    {
        super.onError(p2);
        this.a.a().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeBooleanDataEntity p2)
    {
        if ((p2 == null) || (p2.getData() == null)) {
            this.a.a().setValue(Boolean.FALSE);
            return;
        } else {
            this.a.a().setValue(Boolean.valueOf((p2.getData().booleanValue() ^ 1)));
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeBooleanDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.a().setValue(Boolean.FALSE);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeBooleanDataEntity) p1));
        return;
    }
}
