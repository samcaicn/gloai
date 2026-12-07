package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getEnterprise$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel b;

    AiNetModel$getEnterprise$1(String p1, com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "1")) {
            this.b.P().setError("");
            return;
        } else {
            this.b.P().setError("");
            return;
        }
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (p4.getData() != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "1")) {
                this.b.O().setValueState(p4.getData());
            } else {
                this.b.P().setValueState(p4.getData());
            }
        }
        String v4_1 = p4.getData();
        java.util.List v1_3 = new StringBuilder();
        v1_3.append("getEnterprise===");
        v1_3.append(v4_1);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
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
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "1")) {
            this.b.P().setError("");
            return;
        } else {
            this.b.P().setError("");
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
