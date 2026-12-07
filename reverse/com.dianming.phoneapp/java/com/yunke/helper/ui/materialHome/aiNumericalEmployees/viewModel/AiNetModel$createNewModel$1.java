package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$createNewModel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$createNewModel$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        androidx.lifecycle.MutableLiveData v2_4 = new StringBuilder();
        v2_4.append("createNewModel--netFail===");
        v2_4.append(p3);
        com.yunke.util.j.a("LogInterceptor===", v2_4.toString());
        this.a.x().setValue("");
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        super.onError(p4);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "201")) || (p4.getData() == null)) {
            this.a.x().setValue("");
            String v4_1 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v0_6 = new StringBuilder();
            v0_6.append("createNewModel失败===");
            v0_6.append(v4_1);
            com.yunke.util.j.a("LogInterceptor===", v0_6.toString());
            return;
        } else {
            this.a.x().setValue(((com.yunke.repository.model.AgentDetailEntity) p4.getData()).getModel_id());
            this.a.i().setValue(p4.getData());
            String v4_3 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v0_14 = new StringBuilder();
            v0_14.append("createNewModel成功===");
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
        androidx.lifecycle.MutableLiveData v2_4 = p3.getMessage();
        String v3_4 = new StringBuilder();
        v3_4.append("createNewModel异常===");
        v3_4.append(v2_4);
        com.yunke.util.j.a("LogInterceptor===", v3_4.toString());
        this.a.x().setValue("");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        androidx.lifecycle.MutableLiveData v0_10 = com.yunke.util.GsonUtils.a.d(p4);
        String v1_6 = new StringBuilder();
        v1_6.append("createNewModel成功===");
        v1_6.append(v0_10);
        com.yunke.util.j.a("LogInterceptor===", v1_6.toString());
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "201")) || (p4.getData() == null)) {
            this.a.x().setValue("");
            return;
        } else {
            this.a.x().setValue(((com.yunke.repository.model.AgentDetailEntity) p4.getData()).getModel_id());
            this.a.i().setValue(p4.getData());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
