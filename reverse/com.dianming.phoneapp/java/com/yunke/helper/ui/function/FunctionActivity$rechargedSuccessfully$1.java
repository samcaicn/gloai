package com.yunke.helper.ui.function;
public final class FunctionActivity$rechargedSuccessfully$1 extends com.yunke.net.a {

    FunctionActivity$rechargedSuccessfully$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("rechargedSuccessfully---onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("rechargedSuccessfully---onFailure--");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v0_0 = com.yunke.util.GsonUtils.a;
        x2.b v1_1 = v0_0.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("rechargedSuccessfully--");
        v2_1.append(v1_1);
        com.yunke.util.j.d(v2_1.toString());
        if ((p5 != null) && (p5.getData() != null)) {
            com.yunke.common.utils.b0.s("key_vip_info", v0_0.d(p5.getData()));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
