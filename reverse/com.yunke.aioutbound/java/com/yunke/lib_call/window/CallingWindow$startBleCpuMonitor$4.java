package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$startBleCpuMonitor$4(com.yunke.lib_call.window.CallingWindow p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$4(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$4) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$4$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlinx.coroutines.flow.SharedFlow v6_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
            if (v6_1 == null) {
                v6_1 = this.this$0.getContext();
                v6_1.getClass();
            }
            kotlinx.coroutines.flow.SharedFlow v6_3 = v6_1.getApplicationContext();
            v6_3.getClass();
            kotlinx.coroutines.flow.SharedFlow v6_6 = pq.o.l(v6_3).a.Y;
            com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$4$1 v1_3 = new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$4$1(this.this$0);
            this.label = 1;
            if (v6_6.collect(v1_3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            }
        }
        wq1.a();
        return 0;
    }
}
