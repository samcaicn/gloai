package com.yunke.lib_common.util;
final class NetworkQualityMonitor$registerNetworkCallback$callback$1$onCapabilitiesChanged$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;

    public NetworkQualityMonitor$registerNetworkCallback$callback$1$onCapabilitiesChanged$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        this = new com.yunke.lib_common.util.NetworkQualityMonitor$registerNetworkCallback$callback$1$onCapabilitiesChanged$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_common.util.NetworkQualityMonitor$registerNetworkCallback$callback$1$onCapabilitiesChanged$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p1);
            com.yunke.lib_common.util.NetworkQualityMonitor.access$updateNetworkQuality(com.yunke.lib_common.util.NetworkQualityMonitor.INSTANCE);
            return kotlin.Unit.INSTANCE;
        }
    }
}
