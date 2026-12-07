package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class GrowUpModel$postGrowUpSettingNew$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel a;

    GrowUpModel$postGrowUpSettingNew$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.o().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        Boolean v3_1;
        androidx.lifecycle.MutableLiveData v0_1 = this.a.o();
        if ((p3 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000"))) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        v0_1.setValue(Boolean.valueOf(v3_1));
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
        this.a.o().setValue(Boolean.FALSE);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
