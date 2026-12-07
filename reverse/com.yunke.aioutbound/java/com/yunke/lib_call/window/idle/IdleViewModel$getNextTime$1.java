package com.yunke.lib_call.window.idle;
final class IdleViewModel$getNextTime$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $count;
    int label;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$getNextTime$1(long p1, com.yunke.lib_call.window.idle.IdleViewModel p3, kotlin.coroutines.Continuation p4)
    {
        this.$count = p1;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.lib_call.window.idle.IdleViewModel$getNextTime$1(this.$count, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.idle.IdleViewModel$getNextTime$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        long v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p5);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        this.this$0.getNextTimeLd().postValue(kotlin.coroutines.jvm.internal.Boxing.boxLong((this.$count - 1)));
        return kotlin.Unit.INSTANCE;
    }
}
