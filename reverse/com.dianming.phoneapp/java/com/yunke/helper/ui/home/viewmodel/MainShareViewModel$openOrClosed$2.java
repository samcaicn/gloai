package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$openOrClosed$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;

    MainShareViewModel$openOrClosed$2(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.T().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        if ((p2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p2.getCode(), "10000"))) {
            this.a.T().setValue(Boolean.FALSE);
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
