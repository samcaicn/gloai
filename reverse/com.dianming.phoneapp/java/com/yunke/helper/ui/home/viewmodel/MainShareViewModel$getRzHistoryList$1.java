package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$getRzHistoryList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;

    MainShareViewModel$getRzHistoryList$1(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.F().setValue(new java.util.ArrayList());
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
        this.a.F().setValue(new java.util.ArrayList());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000"))) {
            com.yunke.util.j.a("getBottomList---", String.valueOf(((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList().size()));
            this.a.f0(((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPages());
            this.a.F().setValue(((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
