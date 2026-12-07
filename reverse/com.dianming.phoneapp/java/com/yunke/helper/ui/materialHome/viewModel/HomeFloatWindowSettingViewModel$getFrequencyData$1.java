package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeFloatWindowSettingViewModel$getFrequencyData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel a;

    HomeFloatWindowSettingViewModel$getFrequencyData$1(com.yunke.helper.ui.materialHome.viewModel.HomeFloatWindowSettingViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.e().setValue(0);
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
        this.a.e().setValue(0);
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "response");
        super.onResponse(p2, p3);
        if ((p3.code() == 404) && (!com.yunke.common.net.PrivateDomainAddress.a.a())) {
            this.a.e().setValue(0);
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        if ((p2 == null) || (p2.getData() == null)) {
            this.a.e().setValue(0);
            return;
        } else {
            this.a.e().setValue(p2.getData());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
