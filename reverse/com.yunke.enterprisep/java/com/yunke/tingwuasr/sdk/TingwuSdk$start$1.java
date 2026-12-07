package com.yunke.tingwuasr.sdk;
final class TingwuSdk$start$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.tingwuasr.sdk.TingwuConfig $cfg;
    final synthetic android.content.Context $ctx;
    int label;

    public TingwuSdk$start$1(com.yunke.tingwuasr.sdk.TingwuConfig p1, android.content.Context p2, kotlin.coroutines.Continuation p3)
    {
        this.$cfg = p1;
        this.$ctx = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.tingwuasr.sdk.TingwuSdk$start$1(this.$cfg, this.$ctx, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.tingwuasr.sdk.TingwuSdk$start$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.tingwuasr.TingwuAsrManager v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            String v8 = this.$cfg.getPhraseId();
            if (v8 == null) {
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuSdk", "No phrase list configured");
            } else {
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuSdk", "Using phrase list: phraseId=".concat(v8));
            }
            String v5 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getCachedAccessKeyId$p();
            String v6 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getCachedAccessKeySecret$p();
            String v7 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getCachedAppKey$p();
            this.label = 1;
            p11 = com.yunke.tingwuasr.sdk.TingwuApiService.INSTANCE.createRealtimeTask(v5, v6, v7, v8, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        if (((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p11).getSuccess()) {
            com.yunke.tingwuasr.sdk.TingwuSdk.access$setCurrentTaskId$p(((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p11).getTaskId());
            com.yunke.tingwuasr.sdk.TingwuSdk.access$setSuppressStaleComplete$p(0);
            android.content.Context v1_5 = ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p11).getTaskId();
            String v2_2 = new StringBuilder("Task created: taskId=");
            v2_2.append(v1_5);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuSdk", v2_2.toString());
            com.yunke.tingwuasr.TingwuAsrManager v0_5 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
            if (v0_5 != null) {
                v0_5.onTaskStarted(((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p11).getTaskId());
            }
            com.yunke.tingwuasr.TingwuAsrManager v0_7 = new com.yunke.tingwuasr.TingwuAsrManager();
            com.yunke.tingwuasr.sdk.TingwuSdk.access$setAsrManager$p(v0_7);
            v0_7.setListener(new com.yunke.tingwuasr.sdk.TingwuSdk$start$1$1());
            v0_7.init(this.$ctx, ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p11).getMeetingJoinUrl());
            v0_7.start();
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.tingwuasr.sdk.TingwuSdk.access$isStarted$p().set(0);
            com.yunke.tingwuasr.TingwuAsrManager v0_9 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
            if (v0_9 != null) {
                kotlin.Unit v11_9 = ((com.yunke.tingwuasr.sdk.TingwuApiService$CreateTaskResult) p11).getErrorMessage();
                android.content.Context v1_12 = new StringBuilder("创建任务失败: ");
                v1_12.append(v11_9);
                v0_9.onError("-3", v1_12.toString());
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
