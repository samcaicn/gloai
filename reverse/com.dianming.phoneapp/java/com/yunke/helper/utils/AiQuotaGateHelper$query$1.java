package com.yunke.helper.utils;
public final class AiQuotaGateHelper$query$1 extends com.yunke.net.a {
    final synthetic kotlin.jvm.functions.Function1 a;

    AiQuotaGateHelper$query$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p5)
    {
        String v1_2;
        super.onError(p5);
        com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error v0_0 = 0;
        if (p5 == null) {
            v1_2 = 0;
        } else {
            v1_2 = p5.getCode();
        }
        if (p5 != null) {
            v0_0 = p5.getMessage();
        }
        String v2_0 = new StringBuilder();
        v2_0.append("查询公司剩余点数失败：code=");
        v2_0.append(v1_2);
        v2_0.append("，message=");
        v2_0.append(v0_0);
        com.yunke.util.j.c("AiQuotaGateHelper", v2_0.toString());
        kotlin.jvm.functions.Function1 v5_1 = com.yunke.util.GsonUtils.a.d(p5);
        com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error v0_4 = new StringBuilder();
        v0_4.append("查询公司剩余点数失败详情===");
        v0_4.append(v5_1);
        com.yunke.util.j.c("AiQuotaGateHelper", v0_4.toString());
        this.a.invoke(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error.b);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        kotlin.jvm.functions.Function1 v2_3 = new StringBuilder();
        v2_3.append("查询公司剩余点数netFail===");
        v2_3.append(p3);
        com.yunke.util.j.c("AiQuotaGateHelper", v2_3.toString());
        this.a.invoke(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error.b);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        this.a.invoke(com.yunke.helper.utils.AiQuotaGateHelper.c(com.yunke.helper.utils.AiQuotaGateHelper.a, p3));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
