package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$getBottomList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;

    MainShareViewModel$getBottomList$1(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.l().setValue(new java.util.ArrayList());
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
        this.a.l().setValue(new java.util.ArrayList());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "10000"))) {
            com.yunke.util.j.a("getBottomList---", String.valueOf(((com.yunke.entity.YunkePageListCountEntity) p4.getData()).getPageList().size()));
            this.a.g0(((com.yunke.entity.YunkePageListCountEntity) p4.getData()).getPages());
            androidx.lifecycle.MutableLiveData v0_6 = this.a.l();
            com.yunke.helper.ui.home.viewmodel.MainShareViewModel v1_4 = this.a;
            java.util.List v4_3 = ((com.yunke.entity.YunkePageListCountEntity) p4.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "body.data.pageList");
            v0_6.setValue(com.yunke.helper.ui.home.viewmodel.MainShareViewModel.a(v1_4, v4_3));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
