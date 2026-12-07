package com.yunke.helper.ui.workmanager;
final class FunctionClickStatisticsUploadWorker$uploadToServer$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic java.util.List c;

    FunctionClickStatisticsUploadWorker$uploadToServer$2(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadToServer$2(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadToServer$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_5 = this.c;
            this.a = v5_5;
            this.b = 1;
            Object v1_0 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v1_0.initCancellability();
            IllegalStateException v5_1 = com.yunke.common.net.d.witchNewWxz().n(v5_5);
            v5_1.enqueue(new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadToServer$2$1$1(v1_0));
            v1_0.invokeOnCancellation(new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadToServer$2$1$2(v5_1));
            IllegalStateException v5_2 = v1_0.getResult();
            if (v5_2 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v5_2 != v0_0) {
                return v5_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
