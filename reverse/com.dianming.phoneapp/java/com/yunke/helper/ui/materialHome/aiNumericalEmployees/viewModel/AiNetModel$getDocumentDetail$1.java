package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getDocumentDetail$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$getDocumentDetail$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        String v2_2 = new StringBuilder();
        v2_2.append("getDocumentDetail--netFail===");
        v2_2.append(p3);
        com.yunke.util.j.a("LogInterceptor===", v2_2.toString());
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_4 = new StringBuilder();
        v0_4.append("getDocumentDetail失败===");
        v0_4.append(v3_2);
        com.yunke.util.j.a("LogInterceptor===", v0_4.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_2 = p3.getMessage();
        String v3_3 = new StringBuilder();
        v3_3.append("getDocumentDetail异常===");
        v3_3.append(v2_2);
        com.yunke.util.j.a("LogInterceptor===", v3_3.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        androidx.lifecycle.MutableLiveData v0_1 = com.yunke.util.GsonUtils.a;
        String v1_5 = v0_1.d(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("getDocumentDetail成功===");
        v2_2.append(v1_5);
        com.yunke.util.j.a("LogInterceptor===", v2_2.toString());
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "200")) || (p5.getData() == null)) {
            Object v5_1 = v0_1.d(p5);
            androidx.lifecycle.MutableLiveData v0_3 = new StringBuilder();
            v0_3.append("getDocumentDetail失败===");
            v0_3.append(v5_1);
            com.yunke.util.j.a("LogInterceptor===", v0_3.toString());
            return;
        } else {
            this.a.z().setValue(p5.getData());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
