package com.yunke.tingwuasr.sdk;
final class TingwuPhraseManager$executeRequest$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $action;
    final synthetic String $body;
    final synthetic String $method;
    final synthetic kotlin.jvm.functions.Function1 $parser;
    final synthetic String $urlPath;
    int label;
    final synthetic com.yunke.tingwuasr.sdk.TingwuPhraseManager this$0;

    public TingwuPhraseManager$executeRequest$2(String p1, String p2, String p3, String p4, com.yunke.tingwuasr.sdk.TingwuPhraseManager p5, kotlin.jvm.functions.Function1 p6, kotlin.coroutines.Continuation p7)
    {
        this.$action = p1;
        this.$method = p2;
        this.$urlPath = p3;
        this.$body = p4;
        this.this$0 = p5;
        this.$parser = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        p9 = new com.yunke.tingwuasr.sdk.TingwuPhraseManager$executeRequest$2;
        p9(this.$action, this.$method, this.$urlPath, this.$body, this.this$0, this.$parser, p10);
        return p9;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.tingwuasr.sdk.TingwuPhraseManager$executeRequest$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p14);
            try {
                com.yunke.tingwuasr.sdk.PhraseResult v14_4 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
                StringBuilder v4_2 = this.$action;
                StringBuilder v5_0 = this.$method;
                int v6_0 = this.$urlPath;
                String v7_1 = new StringBuilder();
                v7_1.append(v4_2);
                v7_1.append(" request: method=");
                v7_1.append(v5_0);
                v7_1.append(", path=");
                v7_1.append(v6_0);
                v14_4.i("TingwuPhraseManager", v7_1.toString());
                StringBuilder v4_9 = this.$urlPath;
                StringBuilder v5_4 = new StringBuilder("https://tingwu.cn-beijing.aliyuncs.com");
                v5_4.append(v4_9);
                String v3_5 = com.yunke.tingwuasr.sdk.TingwuApiService.INSTANCE.doSignedRequest$tingwu_sdk_release(this.$method, v5_4.toString(), this.$body, com.yunke.tingwuasr.sdk.TingwuPhraseManager.access$getAccessKeyId$p(this.this$0), com.yunke.tingwuasr.sdk.TingwuPhraseManager.access$getAccessKeySecret$p(this.this$0), this.$action);
                StringBuilder v4_10 = this.$action;
                StringBuilder v5_5 = v3_5.getFirst();
                int v6_3 = new StringBuilder();
                v6_3.append(v4_10);
                v6_3.append(" response: code=");
                v6_3.append(v5_5);
                v14_4.i("TingwuPhraseManager", v6_3.toString());
                StringBuilder v4_16 = ((Number) v3_5.getFirst()).intValue();
                int v6_4 = 0;
            } catch (com.yunke.tingwuasr.sdk.PhraseResult v14_3) {
                String v2_2 = this.$action;
                String v3_0 = v14_3.getMessage();
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append(v2_2);
                v4_1.append(" exception: ");
                v4_1.append(v3_0);
                v4_1.append(", exception=");
                v4_1.append(v14_3);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuPhraseManager", v4_1.toString());
                com.yunke.tingwuasr.sdk.PhraseResult v14_5 = v14_3.getMessage();
                if (v14_5 == null) {
                    v14_5 = "Unknown error";
                }
                com.yunke.tingwuasr.sdk.PhraseResult v14_6 = new com.yunke.tingwuasr.sdk.PhraseResult$Error("NetworkError", v14_5);
                return v14_6;
            }
            if ((200 <= v4_16) && (v4_16 < 300)) {
                v6_4 = 1;
            }
            if (v6_4 != 0) {
                if (!kotlin.text.StringsKt.isBlank(((CharSequence) v3_5.getSecond()))) {
                    String v2_9 = new org.json.JSONObject(((String) v3_5.getSecond()));
                    String v3_9 = v2_9.optString("Code", "");
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_9, "0")) {
                        v14_6 = ((com.yunke.tingwuasr.sdk.PhraseResult) this.$parser.invoke(v2_9));
                        return v14_6;
                    } else {
                        String v0_9 = v2_9.optString("Message", "");
                        String v2_10 = this.$action;
                        StringBuilder v4_24 = new StringBuilder();
                        v4_24.append(v2_10);
                        v4_24.append(" API error: code=");
                        v4_24.append(v3_9);
                        v4_24.append(", message=");
                        v4_24.append(v0_9);
                        v14_4.e("TingwuPhraseManager", v4_24.toString());
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                        return new com.yunke.tingwuasr.sdk.PhraseResult$Error(v3_9, v0_9);
                    }
                } else {
                }
            }
            String v0_4 = this.$action;
            StringBuilder v4_3 = v3_5.getFirst();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append(v0_4);
            v5_2.append(" HTTP error: code=");
            v5_2.append(v4_3);
            v14_4.e("TingwuPhraseManager", v5_2.toString());
            String v3_1 = v3_5.getFirst();
            StringBuilder v4_5 = new StringBuilder("HTTP error: ");
            v4_5.append(v3_1);
            return new com.yunke.tingwuasr.sdk.PhraseResult$Error("ServerError", v4_5.toString());
        }
    }
}
