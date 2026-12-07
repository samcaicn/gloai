package com.yunke.helper.ui.notificationAuto;
final class WindowReplyPeriodicTimer$start$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic long c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic long e;

    WindowReplyPeriodicTimer$start$1$1(long p1, kotlin.jvm.functions.Function1 p3, long p4, kotlin.coroutines.Continuation p6)
    {
        this.c = p1;
        this.d = p3;
        this.e = p4;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer$start$1$1 v0_1 = new com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer$start$1$1(this.c, this.d, this.e, p9);
        v0_1.b = p8;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer$start$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlinx.coroutines.CoroutineScope v1_0;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                v1_0 = ((kotlinx.coroutines.CoroutineScope) this.b);
                StringBuilder v5_0 = this.c;
                this.b = v1_0;
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(v5_0, this) != v0_0) {
                    if (!kotlinx.coroutines.CoroutineScopeKt.isActive(v1_0)) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        String v8_6 = this.d;
                        this.b = v1_0;
                        this.a = 2;
                        if (v8_6.invoke(this) != v0_0) {
                            com.yunke.util.LogUtils v4_2 = this.e;
                            this.b = v1_0;
                            this.a = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v4_2, this) == v0_0) {
                            }
                        }
                    }
                }
            } else {
                if (v1_2 != 1) {
                    if (v1_2 == 2) {
                        v1_0 = ((kotlinx.coroutines.CoroutineScope) this.b);
                        kotlin.ResultKt.throwOnFailure(p8);
                    } else {
                        if (v1_2 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
                v1_0 = ((kotlinx.coroutines.CoroutineScope) this.b);
                kotlin.ResultKt.throwOnFailure(p8);
            }
        } catch (String v8_8) {
            String v8_9 = v8_8.getMessage();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("WindowReplyPeriodicTimer task error: ");
            v5_2.append(v8_9);
            com.yunke.util.LogUtils.a.c(v5_2.toString());
        }
        return v0_0;
    }
}
