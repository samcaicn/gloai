package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$upDateFile$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.request.AddMaterialBody a;
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity b;

    NewMaterialGroupActivity$upDateFile$1(com.yunke.common.net.request.AddMaterialBody p1, com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        String v1_2 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.Q(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v1_2.t();
        com.yunke.helper.util.f.a("上传失败，请稍后重试！");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        if ((p7 == null) || ((p7.getData() == null) || (p7.getData().size() <= 0))) {
            com.yunke.helper.ui.materialHome.NewMaterialGroupActivity v7_1 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.Q(this.b);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
            v7_1.t();
            com.yunke.helper.util.f.a("上传异常！");
            return;
        } else {
            com.yunke.common.net.request.AddMaterialBody v0_3 = this.a.getMsgs().iterator();
            while (v0_3.hasNext()) {
                com.yunke.common.net.request.AddMaterialBody v1_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_3.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getType(), "3"))) {
                    java.util.Iterator v2_5 = p7.getData().iterator();
                    while (v2_5.hasNext()) {
                        String v3_4 = ((com.yunke.common.net.entity.UploadProbeEntity) v2_5.next());
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getFileName(), v3_4.getOriginName())) {
                            v1_3.setContent(v3_4.getUrl());
                        }
                    }
                }
            }
            com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(this.a));
            com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.L(this.b, this.a);
            return;
        }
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
        String v2_3 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.Q(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
        v2_3.t();
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
