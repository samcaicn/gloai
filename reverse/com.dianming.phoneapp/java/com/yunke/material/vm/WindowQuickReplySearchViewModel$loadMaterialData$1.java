package com.yunke.material.vm;
public final class WindowQuickReplySearchViewModel$loadMaterialData$1 extends com.yunke.net.a {
    final synthetic com.yunke.material.vm.WindowQuickReplySearchViewModel a;

    WindowQuickReplySearchViewModel$loadMaterialData$1(com.yunke.material.vm.WindowQuickReplySearchViewModel p1)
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

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 == null) || ((p4.getData() == null) || (((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList() == null))) {
            this.a.c().setError("加载异常");
            return;
        } else {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(com.yunke.util.GsonUtils.a.d(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList()), new com.yunke.material.vm.WindowQuickReplySearchViewModel$loadMaterialData$1$onSuccess$1().getType())));
            this.a.c().setValueState(v0_2);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
