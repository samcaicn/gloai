package com.yunke.material.vm;
public final class WindowQuickReplySearchViewModel$loadMaterialData$2 extends com.yunke.net.a {
    final synthetic com.yunke.material.vm.WindowQuickReplySearchViewModel a;

    WindowQuickReplySearchViewModel$loadMaterialData$2(com.yunke.material.vm.WindowQuickReplySearchViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.c().setError("加载异常");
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
        this.a.c().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if ((p3 == null) || ((p3.getData() == null) || (((com.yunke.common.net.entity.material.MaterialListEntity) p3.getData()).getDataDataList() == null))) {
            this.a.c().setError("加载异常");
            return;
        } else {
            com.yunke.material.MaterialMutableLiveDataStatus v0_2 = this.a.c();
            java.util.ArrayList v3_5 = ((com.yunke.common.net.entity.material.MaterialListEntity) p3.getData()).getDataDataList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "body.data.dataDataList");
            v0_2.setValueState(v3_5);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
