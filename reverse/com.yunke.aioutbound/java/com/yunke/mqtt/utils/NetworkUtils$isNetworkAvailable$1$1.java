package com.yunke.mqtt.utils;
final class NetworkUtils$isNetworkAvailable$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        this = new com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1;
        super(2, p3);
        super.L$0 = p2;
        return super;
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_2;
        kotlinx.coroutines.Deferred v2_1;
        kotlinx.coroutines.Deferred v3_4;
        Object v1_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.Deferred v2_3 = this.label;
        boolean v8 = 1;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            boolean v12_1 = kotlinx.coroutines.BuildersKt.async$default(v1_1, 0, 0, new com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1$qqResult$1(2, 0), 3, 0);
            v2_1 = kotlinx.coroutines.BuildersKt.async$default(v1_1, 0, 0, new com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1$baiduResult$1(2, 0), 3, 0);
            this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_1);
            this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_1);
            this.L$2 = v2_1;
            this.label = 1;
            kotlinx.coroutines.Deferred v3_3 = v12_1.await(this);
            if (v3_3 != v0_1) {
                v3_4 = v12_1;
                p12 = v3_3;
                boolean v12_3 = ((Boolean) p12).booleanValue();
                this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_1);
                this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_4);
                this.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_1);
                this.Z$0 = v12_3;
                this.label = 2;
                Boolean v11_1 = v2_1.await(this);
                if (v11_1 != v0_1) {
                    v0_2 = v12_3;
                    p12 = v11_1;
                } else {
                    return v0_1;
                }
            }
        } else {
            if (v2_3 == 1) {
                v2_1 = ((kotlinx.coroutines.Deferred) this.L$2);
                v3_4 = ((kotlinx.coroutines.Deferred) this.L$1);
                kotlin.ResultKt.throwOnFailure(p12);
            } else {
                if (v2_3 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v0_2 = this.Z$0;
                    this = ((kotlinx.coroutines.Deferred) this.L$1);
                    kotlin.ResultKt.throwOnFailure(p12);
                }
            }
        }
        boolean vtmp12 = ((Boolean) p12).booleanValue();
        if ((v0_2 == null) && (!vtmp12)) {
            v8 = 0;
        }
        Boolean v11_6;
        wk4.a.g("NetworkUtils");
        if (!v8) {
            v11_6 = "网络不可用";
        } else {
            v11_6 = "网络可用";
        }
        "网络连通性检测完成 - 最终结果: ".concat(v11_6);
        Boolean v11_7 = new Object[0];
        mi4.d(v11_7);
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }
}
