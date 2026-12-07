package com.yunke.helper.autoTask;
final class FailedTaskCacheManager$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    FailedTaskCacheManager$d(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.autoTask.FailedTaskCacheManager$d(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.FailedTaskCacheManager$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                this.a = 2;
                if (com.yunke.helper.autoTask.FailedTaskCacheManager.d(com.yunke.helper.autoTask.FailedTaskCacheManager.a, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                if (v1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
