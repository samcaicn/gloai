package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$5 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object L$0;
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$5(com.yunke.lib_call.window.CallingWindow p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.Flow v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            Object v7_2 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
            if (v7_2 == null) {
                v7_2 = this.this$0.getContext();
                v7_2.getClass();
            }
            Object v7_3 = fc1.O.o(v7_2);
            kotlinx.coroutines.flow.Flow v1_3 = kotlinx.coroutines.flow.FlowKt.combine(qd1.e, v7_3.j, new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5$1(0));
            com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5$2 v2_1 = new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5$2(this.this$0);
            this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_3);
            this.label = 1;
            if (v1_3.collect(v2_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
