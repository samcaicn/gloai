package com.yunke.rpa.ai;
final class ScreenTextDetectionUtil$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;

    ScreenTextDetectionUtil$f(boolean p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.rpa.ai.ScreenTextDetectionUtil$f(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.rpa.ai.ScreenTextDetectionUtil$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.a;
        try {
            if (v1_1 == 0) {
                kotlin.ResultKt.throwOnFailure(p4);
                com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.windowTaskExecuteLogVisibility(this.b);
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(800, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (Exception) {
            return kotlin.Unit.INSTANCE;
        }
        com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.windowTaskExecuteCancelVisibility(this.b);
        return kotlin.Unit.INSTANCE;
    }
}
