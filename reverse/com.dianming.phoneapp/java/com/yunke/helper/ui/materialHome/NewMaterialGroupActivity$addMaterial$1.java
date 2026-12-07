package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$addMaterial$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity a;

    NewMaterialGroupActivity$addMaterial$1(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        String v1_2 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.Q(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v1_2.t();
        com.yunke.helper.util.f.a("新建任务失败!");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.helper.ui.materialHome.NewMaterialGroupActivity v1_1 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.Q(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        v1_1.t();
        this.a.finish();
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
        String v2_3 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.Q(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
        v2_3.t();
        com.yunke.helper.util.f.a("网络异常!");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
