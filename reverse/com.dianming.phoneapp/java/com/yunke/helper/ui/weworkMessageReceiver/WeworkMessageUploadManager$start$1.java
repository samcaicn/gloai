package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$start$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;

    WeworkMessageUploadManager$start$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$start$1 v0_1 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$start$1(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$start$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_3 = this.a;
        try {
            if (v1_3 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                if ((!kotlinx.coroutines.CoroutineScopeKt.isActive(v1_1)) || (!com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.d())) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    this.b = v1_1;
                    this.a = 1;
                    if (kotlinx.coroutines.DelayKt.delay(3000, this) != v0_0) {
                        this.b = v1_1;
                        this.a = 2;
                        if (com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.e(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.a, this) == v0_0) {
                        }
                    } else {
                    }
                }
            } else {
                if (v1_3 == 1) {
                    v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                    kotlin.ResultKt.throwOnFailure(p7);
                } else {
                    if (v1_3 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                        kotlin.ResultKt.throwOnFailure(p7);
                    }
                }
            }
        } catch (String v7_9) {
            String v7_10 = v7_9.getMessage();
            String v4_2 = new StringBuilder();
            v4_2.append("定时上传任务异常: ");
            v4_2.append(v7_10);
            com.yunke.util.j.c("WeworkMessageUploadManager", v4_2.toString());
        }
        return v0_0;
    }
}
