package com.yunke.helper.service;
final class BackgroundService$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.service.BackgroundService b;
    final synthetic com.yunke.common.net.entity.AutoReplyCountEntity c;

    BackgroundService$a(com.yunke.helper.service.BackgroundService p1, com.yunke.common.net.entity.AutoReplyCountEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.service.BackgroundService$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.BackgroundService$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.AutoReplyCountEntity v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                kotlin.Unit v5_9 = this.b;
                this.a = 1;
                if (v5_9.b(this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (kotlin.Unit v5_4) {
            com.yunke.helper.ui.notificationAuto.PendingReplySync.a.c();
            com.yunke.common.utils.b0.s("key_window_notification_reply", com.yunke.util.GsonUtils.a.d(this.c));
            throw v5_4;
        }
        com.yunke.helper.ui.notificationAuto.PendingReplySync.a.c();
        com.yunke.common.utils.b0.s("key_window_notification_reply", com.yunke.util.GsonUtils.a.d(this.c));
        return kotlin.Unit.INSTANCE;
    }
}
