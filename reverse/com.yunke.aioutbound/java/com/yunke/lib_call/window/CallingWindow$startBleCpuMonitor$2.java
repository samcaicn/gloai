package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic pq $bridge;
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$2(pq p1, com.yunke.lib_call.window.CallingWindow p2, kotlin.coroutines.Continuation p3)
    {
        this.$bridge = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$2(this.$bridge, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_2 = this.label;
        if (!v1_2) {
            kotlin.ResultKt.throwOnFailure(p6);
            if (this.$bridge.a.Q()) {
                pq v6_1 = this.$bridge;
                if (v6_1.a.M) {
                    v6_1.b();
                }
            }
        } else {
            if (v1_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                if (this.$bridge.a.Q()) {
                    pq v6_5 = this.$bridge;
                    if (v6_5.a.M) {
                        v6_5.b();
                    }
                }
            }
        }
        long v3 = com.yunke.lib_call.window.CallingWindow.access$getBleSysPollIntervalMs$p(this.this$0);
        this.label = 1;
        if (kotlinx.coroutines.DelayKt.delay(v3, this) != v0) {
        } else {
            return v0;
        }
    }
}
