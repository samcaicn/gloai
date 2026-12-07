package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskDetailsViewModel$taskConfigInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel a;

    HomeTaskDetailsViewModel$taskConfigInfo$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel p1)
    {
        this.a = p1;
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
        if (p3.getData() != null) {
            androidx.lifecycle.MutableLiveData v0_6 = new StringBuilder();
            v0_6.append("body=");
            v0_6.append(p3);
            com.yunke.util.j.a("xxxx", v0_6.toString());
            this.a.r().setValue(p3.getData());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
