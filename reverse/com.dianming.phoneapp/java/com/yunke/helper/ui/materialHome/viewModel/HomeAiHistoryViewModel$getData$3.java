package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeAiHistoryViewModel$getData$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel a;

    HomeAiHistoryViewModel$getData$3(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.d().setValue(new java.util.ArrayList());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2 != null) && (p2.getData() != null)) {
            androidx.lifecycle.MutableLiveData v0_8 = ((com.yunke.common.net.entity.AiHistoryDataEntity) p2.getData()).getList();
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                this.a.d().setValue(((com.yunke.common.net.entity.AiHistoryDataEntity) p2.getData()).getList());
                return;
            }
        }
        this.a.d().setValue(new java.util.ArrayList());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
