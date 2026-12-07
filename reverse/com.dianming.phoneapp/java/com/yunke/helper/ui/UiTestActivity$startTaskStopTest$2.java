package com.yunke.helper.ui;
final class UiTestActivity$startTaskStopTest$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    UiTestActivity$startTaskStopTest$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.UiTestActivity$startTaskStopTest$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.UiTestActivity$startTaskStopTest$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(6000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        com.yunke.util.j.a("UiTestActivity", "任务被停止验证：调用 Script.interruptScript(\"任务被停止\")");
        com.yunke.helper.script.Script.a.r("任务被停止");
        return kotlin.Unit.INSTANCE;
    }
}
