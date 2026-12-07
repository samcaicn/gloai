package com.yunke.helper.autoTask;
final class AutoTaskQueueService$z0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic long b;
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService c;

    AutoTaskQueueService$z0(long p1, com.yunke.helper.autoTask.AutoTaskQueueService p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AutoTaskQueueService$z0(this.b, this.c, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AutoTaskQueueService$z0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p6);
            try {
                com.yunke.util.j.a("AutoTaskQueueService", "开始异步保存截图");
                StringBuilder v1_1 = (System.currentTimeMillis() / ((long) 1000));
                kotlin.Unit v6_3 = new StringBuilder();
                v6_3.append("error_");
                v6_3.append(v1_1);
                v6_3.append(".png");
                kotlin.Unit v6_5 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).m(com.yunke.helper.UiApp.mContext, v6_3.toString());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "getInstance(UiApp.mConte…gUrl(UiApp.mContext,name)");
                com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v6_5);
                StringBuilder v1_9 = v6_5.getAbsolutePath();
                String v2_2 = new StringBuilder();
                v2_2.append("截图保存请求已发送: ");
                v2_2.append(v1_9);
                com.yunke.util.j.a("AutoTaskQueueService", v2_2.toString());
                com.yunke.common.utils.b0.r("key_last_screenshot_time", this.b);
                StringBuilder v1_12 = this.c;
                kotlin.Unit v6_7 = v6_5.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "imgFile.absolutePath");
                com.yunke.helper.autoTask.AutoTaskQueueService.z(v1_12, v6_7);
            } catch (kotlin.Unit v6_8) {
                kotlin.Unit v6_9 = v6_8.getMessage();
                StringBuilder v1_14 = new StringBuilder();
                v1_14.append("截图保存失败: ");
                v1_14.append(v6_9);
                com.yunke.util.j.c("AutoTaskQueueService", v1_14.toString());
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
