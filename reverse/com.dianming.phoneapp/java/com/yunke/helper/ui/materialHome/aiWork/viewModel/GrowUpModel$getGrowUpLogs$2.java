package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class GrowUpModel$getGrowUpLogs$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel a;

    GrowUpModel$getGrowUpLogs$2(com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.d().setValue(new java.util.ArrayList());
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
        this.a.d().setValue(new java.util.ArrayList());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        androidx.lifecycle.MutableLiveData v0_1;
        if (p3 == null) {
            v0_1 = 0;
        } else {
            androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.entity.YunkePageListCountEntity) p3.getData());
            if (v0_7 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v0_8 = v0_7.getPageList();
                if (v0_8 == null) {
                } else {
                    v0_1 = Integer.valueOf(v0_8.size());
                }
            }
        }
        com.yunke.util.j.a("getBottomList---", String.valueOf(v0_1));
        if (p3 != null) {
            this.a.r(((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPages());
            this.a.d().setValue(((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
