package com.yunke.helper.ui.home.viewmodel;
public final class MineViewModel$getEnterpriseState$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MineViewModel a;

    MineViewModel$getEnterpriseState$1(com.yunke.helper.ui.home.viewmodel.MineViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        androidx.lifecycle.MutableLiveData v0_2 = this.a.e();
        int v1 = 1;
        if (p3.getData().size() <= 1) {
            v1 = 0;
        }
        v0_2.setValue(Boolean.valueOf(v1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
