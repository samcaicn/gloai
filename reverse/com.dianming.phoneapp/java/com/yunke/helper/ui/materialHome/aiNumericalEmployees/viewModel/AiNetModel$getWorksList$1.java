package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getWorksList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$getWorksList$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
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
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000")) && (p3.getData() != null))) {
            this.a.k0().setValue(p3.getData());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
