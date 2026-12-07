package com.yunke.helper.script.growupnew;
final class WeChatGrowUpBaseScript$getTaskId$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic String c;

    WeChatGrowUpBaseScript$getTaskId$2(String p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getTaskId$2(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getTaskId$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        int v2_0 = 1;
        if (v1_1 == null) {
            IllegalStateException v3_2;
            kotlin.ResultKt.throwOnFailure(p12);
            Object v12_6 = this.c;
            this.a = v12_6;
            this.b = 1;
            Object v1_0 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v1_0.initCancellability();
            if ((v12_6 != null) && (!android.text.TextUtils.isEmpty(v12_6))) {
                v3_2 = v12_6;
            } else {
                v3_2 = 0;
            }
            if ((v12_6 != null) && (!android.text.TextUtils.isEmpty(v12_6))) {
                v2_0 = 2;
            }
            Object v12_2 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.repository.model.TiktokGrowUpPostIdModel v4_1 = new com.yunke.repository.model.TiktokGrowUpPostIdModel(0, 0, 0, 0, 15, 0);
            v4_1.setTaskKey(v3_2);
            v4_1.setSource(String.valueOf(v2_0));
            v4_1.setPlatform("wechat");
            Object v12_3 = v12_2.j0(v4_1);
            v12_3.enqueue(new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getTaskId$2$1$1(v1_0));
            v1_0.invokeOnCancellation(new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getTaskId$2$a(v12_3));
            Object v12_4 = v1_0.getResult();
            if (v12_4 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v12_4 != v0_0) {
                return v12_4;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p12);
                return p12;
            }
        }
    }
}
