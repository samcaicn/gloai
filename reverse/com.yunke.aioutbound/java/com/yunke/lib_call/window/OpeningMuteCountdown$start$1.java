package com.yunke.lib_call.window;
final class OpeningMuteCountdown$start$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 $onFinish;
    final synthetic kotlin.jvm.functions.Function1 $onTick;
    final synthetic int $totalSec;
    int I$0;
    int label;

    public OpeningMuteCountdown$start$1(int p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.coroutines.Continuation p4)
    {
        this.$totalSec = p1;
        this.$onTick = p2;
        this.$onFinish = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.lib_call.window.OpeningMuteCountdown$start$1(this.$totalSec, this.$onTick, this.$onFinish, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.OpeningMuteCountdown$start$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        int v1_0;
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            v1_0 = this.$totalSec;
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v1_0 = this.I$0;
                kotlin.ResultKt.throwOnFailure(p6);
                v1_0--;
            }
        }
        if (v1_0 <= 0) {
            this.$onFinish.invoke();
            return kotlin.Unit.INSTANCE;
        } else {
            this.$onTick.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_0));
            this.I$0 = v1_0;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
