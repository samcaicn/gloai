package com.yunke.helper.ui.task;
final class TaskDataUtils$downResourcesWithResult$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic java.util.ArrayList c;

    TaskDataUtils$downResourcesWithResult$2(java.util.ArrayList p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.task.TaskDataUtils$downResourcesWithResult$2(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.task.TaskDataUtils$downResourcesWithResult$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            IllegalStateException v7_4 = this.c;
            this.a = v7_4;
            this.b = 1;
            Object v1_0 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v1_0.initCancellability();
            com.yunke.helper.ui.task.TaskDataUtils.a.P(0, v7_4, new com.yunke.helper.ui.task.TaskDataUtils$downResourcesWithResult$2$1$1(v1_0), new com.yunke.helper.ui.task.TaskDataUtils$downResourcesWithResult$2$1$2(v1_0));
            IllegalStateException v7_1 = v1_0.getResult();
            if (v7_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v7_1 != v0_0) {
                return v7_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
                return p7;
            }
        }
    }
}
