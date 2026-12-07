package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskDetailsViewModel$getExecuteId$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel a;

    HomeTaskDetailsViewModel$getExecuteId$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        int v2_1;
        super.onError(p2);
        androidx.lifecycle.MutableLiveData v0_1 = this.a.h();
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getMessage();
        }
        v0_1.setValue(v2_1);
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        androidx.lifecycle.MutableLiveData v0_4 = com.yunke.util.LogUtils.a;
        v0_4.c("--111");
        if (p3.getData() == null) {
            v0_4.c("--333");
            this.a.h().setValue(p3.getMessage());
            return;
        } else {
            v0_4.c("--222");
            this.a.i().setValue(p3.getData());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
