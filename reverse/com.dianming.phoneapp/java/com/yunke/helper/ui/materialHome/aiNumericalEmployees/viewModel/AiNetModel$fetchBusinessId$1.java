package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$fetchBusinessId$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$fetchBusinessId$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        androidx.lifecycle.MutableLiveData v2_4 = new StringBuilder();
        v2_4.append("fetchBusinessId--netFail===");
        v2_4.append(p3);
        com.yunke.util.j.a("LogInterceptor===", v2_4.toString());
        this.a.n().setValue(Boolean.FALSE);
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        super.onError(p3);
        androidx.lifecycle.MutableLiveData v3_4 = com.yunke.util.GsonUtils.a.d(p3);
        Boolean v0_5 = new StringBuilder();
        v0_5.append("fetchBusinessId失败===");
        v0_5.append(v3_4);
        com.yunke.util.j.a("LogInterceptor===", v0_5.toString());
        this.a.n().setValue(Boolean.FALSE);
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
        androidx.lifecycle.MutableLiveData v2_4 = p3.getMessage();
        Boolean v3_4 = new StringBuilder();
        v3_4.append("fetchBusinessId异常===");
        v3_4.append(v2_4);
        com.yunke.util.j.a("LogInterceptor===", v3_4.toString());
        this.a.n().setValue(Boolean.FALSE);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        Boolean v0_1 = com.yunke.util.GsonUtils.a;
        String v1_5 = v0_1.d(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("fetchBusinessId成功===");
        v2_2.append(v1_5);
        com.yunke.util.j.a("LogInterceptor===", v2_2.toString());
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "10000")) || (p5.getData() == null)) {
            androidx.lifecycle.MutableLiveData v5_1 = v0_1.d(p5);
            Boolean v0_3 = new StringBuilder();
            v0_3.append("fetchBusinessId失败===");
            v0_3.append(v5_1);
            com.yunke.util.j.a("LogInterceptor===", v0_3.toString());
            this.a.n().setValue(Boolean.FALSE);
            return;
        } else {
            androidx.lifecycle.MutableLiveData v5_5 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "body.data");
            androidx.lifecycle.MutableLiveData v5_7 = ((Iterable) v5_5).iterator();
            while (v5_7.hasNext()) {
                Boolean v0_7 = v5_7.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.BusinessEntity) v0_7).getName(), "微小助")) {
                }
                Boolean v0_8 = ((com.yunke.repository.model.BusinessEntity) v0_7);
                if ((v0_8 == null) || (android.text.TextUtils.isEmpty(v0_8.getId()))) {
                    com.yunke.util.j.a("LogInterceptor===", "未找到名称为\'微小助\'的业务");
                    this.a.n().setValue(Boolean.FALSE);
                    return;
                } else {
                    com.yunke.common.utils.b0.s("key_szyg_2_0_business_id", v0_8.getId());
                    androidx.lifecycle.MutableLiveData v5_14 = v0_8.getId();
                    Boolean v0_11 = new StringBuilder();
                    v0_11.append("保存业务ID成功: ");
                    v0_11.append(v5_14);
                    com.yunke.util.j.a("LogInterceptor===", v0_11.toString());
                    this.a.n().setValue(Boolean.TRUE);
                    return;
                }
            }
            v0_7 = 0;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
