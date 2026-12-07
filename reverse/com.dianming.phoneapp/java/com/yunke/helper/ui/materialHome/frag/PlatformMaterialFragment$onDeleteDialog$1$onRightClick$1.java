package com.yunke.helper.ui.materialHome.frag;
public final class PlatformMaterialFragment$onDeleteDialog$1$onRightClick$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment a;
    final synthetic com.yunke.common.net.entity.MaterialPageListEntity b;

    PlatformMaterialFragment$onDeleteDialog$1$onRightClick$1(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1, com.yunke.common.net.entity.MaterialPageListEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        String v2_1;
        super.onError(p2);
        if ((p2 == null) || (p2.getMessage() == null)) {
            v2_1 = "删除失败";
        } else {
            v2_1 = p2.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "body.message");
        }
        com.yunke.common.util.a.b(this.a.requireContext(), v2_1);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        int v2_1 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        v2_1.remove(this.b);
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
        com.yunke.common.util.a.b(this.a.requireContext(), "网络异常！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
