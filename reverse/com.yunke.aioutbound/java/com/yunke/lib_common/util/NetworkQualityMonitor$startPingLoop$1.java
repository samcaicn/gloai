package com.yunke.lib_common.util;
final class NetworkQualityMonitor$startPingLoop$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    private synthetic Object L$0;
    int label;

    public NetworkQualityMonitor$startPingLoop$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        this = new com.yunke.lib_common.util.NetworkQualityMonitor$startPingLoop$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_common.util.NetworkQualityMonitor$startPingLoop$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlinx.coroutines.CoroutineScope v0_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2 = this.label;
        if (v2 == 0) {
            kotlin.ResultKt.throwOnFailure(p7);
        } else {
            if (v2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
                com.yunke.lib_common.util.NetworkQualityMonitor.access$updateNetworkQuality(com.yunke.lib_common.util.NetworkQualityMonitor.INSTANCE);
            }
        }
        if (!kotlinx.coroutines.CoroutineScopeKt.isActive(v0_1)) {
            return kotlin.Unit.INSTANCE;
        } else {
            this.L$0 = v0_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(5000, this) != v1) {
            } else {
                return v1;
            }
        }
    }
}
