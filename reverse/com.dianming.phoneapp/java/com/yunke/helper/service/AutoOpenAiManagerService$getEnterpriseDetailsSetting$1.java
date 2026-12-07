package com.yunke.helper.service;
public final class AutoOpenAiManagerService$getEnterpriseDetailsSetting$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.AutoOpenAiManagerService a;
    final synthetic String b;

    AutoOpenAiManagerService$getEnterpriseDetailsSetting$1(com.yunke.helper.service.AutoOpenAiManagerService p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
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
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        if (!com.yunke.helper.service.AutoOpenAiManagerService$Companion.a(com.yunke.helper.service.AutoOpenAiManagerService.c)) {
            if ((p5 != null) && (p5.getData() != null)) {
                com.yunke.helper.service.AutoOpenAiManagerService v0_1 = com.yunke.util.GsonUtils.a.d(p5.getData());
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("--getEnterpriseDetailsSetting--");
                v2_2.append(v0_1);
                com.yunke.util.j.a("AutoOpenAiManagerService", v2_2.toString());
                com.yunke.helper.service.AutoOpenAiManagerService v0_4 = this.a;
                com.yunke.repository.model.GetEnterpriseBodyDetailsModel v5_1 = p5.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "body.data");
                com.yunke.helper.service.AutoOpenAiManagerService.a(v0_4, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v5_1), this.b);
            }
            return;
        } else {
            com.yunke.util.j.a("AutoOpenAiManagerService", "服务已停止，忽略getEnterpriseDetailsSetting回调");
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
