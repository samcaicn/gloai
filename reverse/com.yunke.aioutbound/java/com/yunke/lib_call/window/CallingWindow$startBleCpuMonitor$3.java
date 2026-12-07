package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic pq $bridge;
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$3(pq p1, com.yunke.lib_call.window.CallingWindow p2, kotlin.coroutines.Continuation p3)
    {
        this.$bridge = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$3(this.$bridge, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$3$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlinx.coroutines.flow.StateFlow v5_2 = this.$bridge.d;
            com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$3$1 v1_0 = new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$3$1(this.this$0);
            this.label = 1;
            if (v5_2.collect(v1_0, this) != v0) {
                wq1.a();
            } else {
                return v0;
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
            } else {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return 0;
    }
}
