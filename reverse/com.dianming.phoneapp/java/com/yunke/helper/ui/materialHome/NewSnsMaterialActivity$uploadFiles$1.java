package com.yunke.helper.ui.materialHome;
public final class NewSnsMaterialActivity$uploadFiles$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.request.AddMaterialBody a;
    final synthetic com.yunke.helper.ui.materialHome.NewSnsMaterialActivity b;

    NewSnsMaterialActivity$uploadFiles$1(com.yunke.common.net.request.AddMaterialBody p1, com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("上传失败，请稍后重试！");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p6)
    {
        if ((p6 != null) && ((p6.getData() != null) && (p6.getData().size() > 0))) {
            com.yunke.common.net.request.AddMaterialBody v0_0 = new StringBuffer();
            com.yunke.helper.ui.materialHome.NewSnsMaterialActivity v6_2 = p6.getData().iterator();
            while (v6_2.hasNext()) {
                v0_0.append(((com.yunke.common.net.entity.UploadProbeEntity) v6_2.next()).getUrl());
                v0_0.append(",");
            }
            com.yunke.helper.ui.materialHome.NewSnsMaterialActivity v6_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) this.a.getMsgs().get(0));
            String v3 = v0_0.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "content.toString()");
            com.yunke.common.net.request.AddMaterialBody v0_3 = v3.substring(0, v0_0.lastIndexOf(","));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "this as java.lang.String…ing(startIndex, endIndex)");
            v6_6.setContent(v0_3);
            com.yunke.helper.ui.materialHome.NewSnsMaterialActivity v6_7 = v6_6.getContent();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("msgsEntity.content: ");
            v1_4.append(v6_7);
            com.yunke.util.LogUtils.a.c(v1_4.toString());
            com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.K(this.b, this.a);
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
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
