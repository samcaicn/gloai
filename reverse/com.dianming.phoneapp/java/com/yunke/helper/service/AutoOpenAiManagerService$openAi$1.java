package com.yunke.helper.service;
public final class AutoOpenAiManagerService$openAi$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.AutoOpenAiManagerService a;
    final synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel b;
    final synthetic String c;

    AutoOpenAiManagerService$openAi$1(com.yunke.helper.service.AutoOpenAiManagerService p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        int v1_1;
        super.onError(p1);
        if (p1 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = p1.getMessage();
        }
        com.yunke.helper.util.f.a(v1_1);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        if (!com.yunke.helper.service.AutoOpenAiManagerService$Companion.a(com.yunke.helper.service.AutoOpenAiManagerService.c)) {
            if ((p4 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "10000"))) {
                com.yunke.helper.service.AutoOpenAiManagerService.f(this.a, 1, this.b, this.c);
            }
            return;
        } else {
            com.yunke.util.j.a("AutoOpenAiManagerService", "服务已停止，忽略开启回调");
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
