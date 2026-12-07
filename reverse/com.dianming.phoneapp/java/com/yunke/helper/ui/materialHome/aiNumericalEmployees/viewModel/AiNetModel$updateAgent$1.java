package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$updateAgent$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$updateAgent$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        this.a.g0().setValue(Boolean.FALSE);
        String v2_5 = new StringBuilder();
        v2_5.append("updateAgent--netFail===");
        v2_5.append(p3);
        com.yunke.util.j.a("LogInterceptor===", v2_5.toString());
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        super.onError(p4);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "200")) {
            this.a.g0().setValue(Boolean.FALSE);
            String v4_1 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v0_5 = new StringBuilder();
            v0_5.append("updateAgent失败===");
            v0_5.append(v4_1);
            com.yunke.util.j.a("LogInterceptor===", v0_5.toString());
            return;
        } else {
            this.a.g0().setValue(Boolean.TRUE);
            if (p4.getData() != null) {
                this.a.i().setValue(p4.getData());
            }
            String v4_3 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v0_14 = new StringBuilder();
            v0_14.append("updateAgent成功===");
            v0_14.append(v4_3);
            com.yunke.util.j.a("LogInterceptor===", v0_14.toString());
            return;
        }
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
        this.a.g0().setValue(Boolean.FALSE);
        String v2_1 = p3.getMessage();
        String v3_2 = new StringBuilder();
        v3_2.append("updateAgent异常===");
        v3_2.append(v2_1);
        com.yunke.util.j.a("LogInterceptor===", v3_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "200")) {
            this.a.g0().setValue(Boolean.FALSE);
            String v4_1 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("updateAgent失败===");
            v0_4.append(v4_1);
            com.yunke.util.j.a("LogInterceptor===", v0_4.toString());
            return;
        } else {
            this.a.g0().setValue(Boolean.TRUE);
            if (p4.getData() != null) {
                this.a.i().setValue(p4.getData());
            }
            String v4_3 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v0_13 = new StringBuilder();
            v0_13.append("updateAgent成功===");
            v0_13.append(v4_3);
            com.yunke.util.j.a("LogInterceptor===", v0_13.toString());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
