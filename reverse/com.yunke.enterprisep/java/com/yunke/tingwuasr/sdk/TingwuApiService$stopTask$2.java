package com.yunke.tingwuasr.sdk;
final class TingwuApiService$stopTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $accessKeyId;
    final synthetic String $accessKeySecret;
    final synthetic String $taskId;
    int label;

    public TingwuApiService$stopTask$2(String p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.$taskId = p1;
        this.$accessKeyId = p2;
        this.$accessKeySecret = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.tingwuasr.sdk.TingwuApiService$stopTask$2(this.$taskId, this.$accessKeyId, this.$accessKeySecret, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.tingwuasr.sdk.TingwuApiService$stopTask$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p14);
            Boolean v14_1 = 0;
            try {
                StringBuilder v4_0 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
                String v5_0 = this.$taskId;
                com.yunke.tingwuasr.sdk.TingwuApiService v6_1 = new StringBuilder("Stopping task: taskId=");
                v6_1.append(v5_0);
                v4_0.i("TingwuApiService", v6_1.toString());
                String v3_1 = this.$taskId;
                String v5_2 = new StringBuilder("{\"Input\":{\"TaskId\":\"");
                v5_2.append(v3_1);
                v5_2.append("\"}}");
                com.yunke.tingwuasr.sdk.TingwuLog v2_2 = com.yunke.tingwuasr.sdk.TingwuApiService.INSTANCE.doSignedRequest$tingwu_sdk_release("PUT", "https://tingwu.cn-beijing.aliyuncs.com/openapi/tingwu/v2/tasks?operation=stop&type=realtime", v5_2.toString(), this.$accessKeyId, this.$accessKeySecret, "StopTask");
                String v3_3 = v2_2.getFirst();
                String v5_4 = new StringBuilder("StopTask response: code=");
                v5_4.append(v3_3);
                v4_0.i("TingwuApiService", v5_4.toString());
                int v0_1 = ((Number) v2_2.getFirst()).intValue();
            } catch (String v1_5) {
                String v3_4 = v1_5.getMessage();
                StringBuilder v4_3 = new StringBuilder("stopTask exception: ");
                v4_3.append(v3_4);
                v4_3.append(", exception=");
                v4_3.append(v1_5);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e(v0_1, v4_3.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_1);
            }
            if (v0_1 != 200) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_1);
            } else {
                v14_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_1);
            }
        }
    }
}
