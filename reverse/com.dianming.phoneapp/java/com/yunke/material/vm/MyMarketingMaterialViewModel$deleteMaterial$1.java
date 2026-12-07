package com.yunke.material.vm;
public final class MyMarketingMaterialViewModel$deleteMaterial$1 extends com.yunke.net.a {
    final synthetic com.yunke.material.vm.MyMarketingMaterialViewModel a;

    MyMarketingMaterialViewModel$deleteMaterial$1(com.yunke.material.vm.MyMarketingMaterialViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.material.f1.b("删除失败，请稍后重试！");
        this.a.c().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.c().setValue(Boolean.TRUE);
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
        com.yunke.material.f1.b("网络异常！");
        this.a.c().setValue(Boolean.FALSE);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
