package com.yunke.helper.ui.function.viewModel;
public final class FunctionSendMessageViewModel$getCount$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel a;

    FunctionSendMessageViewModel$getCount$2(com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataMapEntity p2)
    {
        super.onError(p2);
        this.a.e().setValue(new java.util.HashMap());
        return;
    }

    public void b(com.yunke.common.net.entity.DataMapEntity p5)
    {
        if ((p5 == null) || (p5.getData() == null)) {
            this.a.e().setValue(new java.util.HashMap());
            return;
        } else {
            String v1_0 = p5.getData();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("--- body.data--");
            v2_1.append(v1_0);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            androidx.lifecycle.MutableLiveData v0_3 = this.a.e();
            java.util.Map v5_1 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_1, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Int>");
            v0_3.setValue(v5_1);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataMapEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.e().setValue(new java.util.HashMap());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.DataMapEntity) p1));
        return;
    }
}
