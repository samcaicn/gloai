package com.yunke.helper.service;
final class VideoSendLocalityTaskQueueService$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.helper.service.VideoSendLocalityTaskQueueService c;

    VideoSendLocalityTaskQueueService$a(String p1, com.yunke.helper.service.VideoSendLocalityTaskQueueService p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.service.VideoSendLocalityTaskQueueService$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.VideoSendLocalityTaskQueueService$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.service.VideoSendLocalityTaskQueueService v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p14);
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, "startTask")) {
                if (!com.yunke.util.TaskGlobalTimesManager.p(com.yunke.util.TaskGlobalTimesManager.a, "key_wakeup_time", 25, 0, 4, 0)) {
                    com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "解锁时间过近----");
                } else {
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(this.c);
                    com.yunke.helper.service.VideoSendLocalityTaskQueueService v1_2 = this.c;
                    this.a = 1;
                    if (com.yunke.helper.autoTask.AiOpenUtil.a.l(v1_2, this) != v0_0) {
                        this.a = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p14);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p14);
                }
            }
        }
        String v0_4;
        com.yunke.helper.service.VideoSendLocalityTaskQueueService v14_10 = this.b;
        switch (v14_10.hashCode()) {
            case -2129302265:
                if (v14_10.equals("startTask")) {
                    com.yunke.helper.service.VideoSendLocalityTaskQueueService.a(this.c);
                } else {
                }
            case -1367724422:
                v0_4 = "cancel";
                v14_10.equals(v0_4);
                break;
            case -1335458389:
                v0_4 = "delete";
                break;
            case -934610812:
                v0_4 = "remove";
                break;
            case 96784904:
                v0_4 = "error";
                break;
            default:
        }
        return kotlin.Unit.INSTANCE;
    }
}
