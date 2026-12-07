package com.yunke.helper.service;
public final class PushYunkeLogService$pushLogFile$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.PushYunkeLogService a;
    final synthetic java.io.File b;

    PushYunkeLogService$pushLogFile$1(com.yunke.helper.service.PushYunkeLogService p1, java.io.File p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        com.yunke.util.LogUtils.a.c("---------云客log 文件上传成功");
        com.yunke.helper.service.PushYunkeLogService v3_1 = this.a;
        String v0_2 = this.b.getPath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "yunKeLogZipFile.path");
        com.yunke.helper.service.PushYunkeLogService.a(v3_1, v0_2);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
