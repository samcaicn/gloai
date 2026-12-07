package com.yunke.mqtt.utils;
final class NetworkUtils$isNetworkAvailable$1$1$baiduResult$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        this = new com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1$baiduResult$1;
        super(2, p2);
        return super;
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1$baiduResult$1) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.mqtt.utils.NetworkUtils$checkHttpConnectivityWithLog$2 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.label = 1;
            com.yunke.mqtt.utils.NetworkUtils.a.getClass();
            int v5_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.mqtt.utils.NetworkUtils$checkHttpConnectivityWithLog$2("baidu.com", "https://www.baidu.com", 0), this);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                return p6;
            }
        }
    }
}
