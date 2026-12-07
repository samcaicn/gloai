package com.yunke.material.frag;
public final class IndividualMaterialFragment$deleteMaterial$1 extends com.yunke.net.a {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;

    IndividualMaterialFragment$deleteMaterial$1(com.yunke.material.frag.IndividualMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.util.LogUtils.a.c("-----操作失败");
        com.yunke.material.f1.a(this.a.requireContext(), "删除失败，请稍后重试");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.util.LogUtils.a.c("-----操作成功");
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
        com.yunke.material.f1.a(this.a.requireContext(), "网络错误！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
