package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getAgentDetail$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$getAgentDetail$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        String v2_2 = new StringBuilder();
        v2_2.append("getAgentDetail--netFail===");
        v2_2.append(p3);
        com.yunke.util.j.a("LogInterceptor===", v2_2.toString());
        return;
    }

    public void onError(com.yunke.entity.DataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        super.onError(p6);
        StringBuilder v0_1 = com.yunke.util.GsonUtils.a;
        String v1_10 = v0_1.d(p6);
        String v2_1 = p6.getCode();
        Object v3_4 = new StringBuilder();
        v3_4.append("getAgentDetail失败===");
        v3_4.append(v1_10);
        v3_4.append(", code=");
        v3_4.append(v2_1);
        com.yunke.util.j.a("LogInterceptor===", v3_4.toString());
        if (((kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "200")) || (kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "10000"))) && (p6.getData() != null)) {
            this.a.i().setValue(p6.getData());
            String v6_2 = v0_1.d(p6.getData());
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("getAgentDetail成功(在onError中)===");
            v0_3.append(v6_2);
            com.yunke.util.j.a("LogInterceptor===", v0_3.toString());
        }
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
        v3_3.append("getAgentDetail异常===");
        v3_3.append(v2_2);
        com.yunke.util.j.a("LogInterceptor===", v3_3.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        StringBuilder v0_1 = com.yunke.util.GsonUtils.a;
        String v1_1 = v0_1.d(p6);
        Object v2_9 = p6.getCode();
        String v3_2 = new StringBuilder();
        v3_2.append("getAgentDetail响应===");
        v3_2.append(v1_1);
        v3_2.append(", code=");
        v3_2.append(v2_9);
        com.yunke.util.j.a("LogInterceptor===", v3_2.toString());
        if (((!kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "200")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "10000"))) || (p6.getData() == null)) {
            StringBuilder v0_2 = v0_1.d(p6);
            String v6_1 = p6.getCode();
            Object v2_7 = new StringBuilder();
            v2_7.append("getAgentDetail失败===");
            v2_7.append(v0_2);
            v2_7.append(", code=");
            v2_7.append(v6_1);
            com.yunke.util.j.a("LogInterceptor===", v2_7.toString());
            return;
        } else {
            this.a.i().setValue(p6.getData());
            String v6_4 = v0_1.d(p6.getData());
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("getAgentDetail成功===");
            v0_4.append(v6_4);
            com.yunke.util.j.a("LogInterceptor===", v0_4.toString());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
