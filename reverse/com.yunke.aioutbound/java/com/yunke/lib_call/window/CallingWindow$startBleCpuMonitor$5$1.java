package com.yunke.lib_call.window;
final class CallingWindow$startBleCpuMonitor$5$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    synthetic Object L$0;
    synthetic Object L$1;
    int label;

    public CallingWindow$startBleCpuMonitor$5$1(kotlin.coroutines.Continuation p2)
    {
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((ud1) p1), ((mb1) p2), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invoke(ud1 p1, mb1 p2, kotlin.coroutines.Continuation p3)
    {
        Object v0_0 = new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5$1;
        v0_0(p3);
        v0_0.L$0 = p1;
        v0_0.L$1 = p2;
        return v0_0.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        ud1 v0_1 = ((ud1) this.L$0);
        mb1 v1_1 = ((mb1) this.L$1);
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.Pair v2_2;
            kotlin.ResultKt.throwOnFailure(p3);
            if (v1_1.m == null) {
                v2_2 = 0;
            } else {
                v2_2 = 1;
            }
            return kotlin.TuplesKt.to(v0_1, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_2));
        }
    }
}
