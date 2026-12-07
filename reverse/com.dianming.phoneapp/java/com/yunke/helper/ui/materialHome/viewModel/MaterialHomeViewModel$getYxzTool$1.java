package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeViewModel$getYxzTool$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel a;

    MaterialHomeViewModel$getYxzTool$1(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            androidx.lifecycle.MutableLiveData v0_2 = this.a.d();
            java.util.ArrayList v3_2 = p3.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.common.net.entity.YxzHomeToolEntity>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.common.net.entity.YxzHomeToolEntity> }");
            v0_2.setValue(((java.util.ArrayList) v3_2));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
