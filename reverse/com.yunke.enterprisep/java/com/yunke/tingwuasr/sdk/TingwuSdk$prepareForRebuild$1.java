package com.yunke.tingwuasr.sdk;
final class TingwuSdk$prepareForRebuild$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $staleTaskId;
    int label;

    public TingwuSdk$prepareForRebuild$1(String p1, kotlin.coroutines.Continuation p2)
    {
        this.$staleTaskId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.tingwuasr.sdk.TingwuSdk$prepareForRebuild$1(this.$staleTaskId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.tingwuasr.sdk.TingwuSdk$prepareForRebuild$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.tingwuasr.sdk.TingwuLog v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                String v1_4 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getCachedAccessKeyId$p();
                String v3 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getCachedAccessKeySecret$p();
                String v4 = this.$staleTaskId;
                this.label = 1;
                if (com.yunke.tingwuasr.sdk.TingwuApiService.INSTANCE.stopTask(v1_4, v3, v4, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (String v6_4) {
            String v6_5 = v6_4.getMessage();
            String v1_2 = new StringBuilder("stale task stopTask failed: ");
            v1_2.append(v6_5);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuSdk", v1_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
