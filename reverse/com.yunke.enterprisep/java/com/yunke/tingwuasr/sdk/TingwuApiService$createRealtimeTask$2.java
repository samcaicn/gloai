package com.yunke.tingwuasr.sdk;
final class TingwuApiService$createRealtimeTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $accessKeyId;
    final synthetic String $accessKeySecret;
    final synthetic String $appKey;
    final synthetic String $phraseId;
    int label;

    public TingwuApiService$createRealtimeTask$2(String p1, String p2, String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        this.$appKey = p1;
        this.$phraseId = p2;
        this.$accessKeyId = p3;
        this.$accessKeySecret = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        p7 = new com.yunke.tingwuasr.sdk.TingwuApiService$createRealtimeTask$2;
        p7(this.$appKey, this.$phraseId, this.$accessKeyId, this.$accessKeySecret, p8);
        return p7;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.tingwuasr.sdk.TingwuApiService$createRealtimeTask$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p11);
            try {
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v11_1 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
                v11_1.i("TingwuApiService", "Creating realtime task...");
                String v2_1 = com.yunke.tingwuasr.sdk.TingwuApiService.INSTANCE;
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v3_2 = v2_1.doSignedRequest$tingwu_sdk_release("PUT", "https://tingwu.cn-beijing.aliyuncs.com/openapi/tingwu/v2/tasks?operation=start&type=realtime", com.yunke.tingwuasr.sdk.TingwuApiService.access$buildCreateTaskBody(v2_1, this.$appKey, this.$phraseId), this.$accessKeyId, this.$accessKeySecret, "CreateTask");
                int v4_2 = v3_2.getFirst();
                int v5_2 = new StringBuilder("CreateTask response: code=");
                v5_2.append(v4_2);
                v11_1.i("TingwuApiService", v5_2.toString());
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v11_4 = com.yunke.tingwuasr.sdk.TingwuApiService.access$parseCreateTaskResponse(v2_1, ((String) v3_2.getSecond()), ((Number) v3_2.getFirst()).intValue());
            } catch (com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v11_5) {
                String v2_3 = v11_5.getMessage();
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v3_4 = new StringBuilder("createRealtimeTask exception: ");
                v3_4.append(v2_3);
                v3_4.append(", exception=");
                v3_4.append(v11_5);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuApiService", v3_4.toString());
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v0_1 = new com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult;
                com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult v11_7 = v11_5.getMessage();
                if (v11_7 == null) {
                    v11_7 = "调用 API 异常";
                }
                v0_1(0, 0, 0, v11_7, 6, 0);
                v11_4 = v0_1;
            }
            return v11_4;
        }
    }
}
