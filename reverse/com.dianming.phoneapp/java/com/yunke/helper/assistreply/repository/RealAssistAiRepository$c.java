package com.yunke.helper.assistreply.repository;
final class RealAssistAiRepository$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    long c;
    int d;
    private synthetic Object e;
    final synthetic com.yunke.helper.assistreply.repository.AiGenerateRequest f;

    RealAssistAiRepository$c(com.yunke.helper.assistreply.repository.AiGenerateRequest p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.assistreply.repository.RealAssistAiRepository$c v0_1 = new com.yunke.helper.assistreply.repository.RealAssistAiRepository$c(this.f, p4);
        v0_1.e = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        kotlinx.coroutines.flow.FlowCollector v11_1;
        long v9_0;
        int v3_1;
        long v6_2;
        long v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_17 = this.d;
        try {
            if (v3_17 == 0) {
                kotlin.ResultKt.throwOnFailure(p17);
                v11_1 = ((kotlinx.coroutines.flow.FlowCollector) this.e);
                int v3_4 = com.yunke.helper.assistreply.repository.RealAssistAiRepository.a;
                long v9_4 = com.yunke.helper.assistreply.repository.RealAssistAiRepository.f().toJson(com.yunke.helper.assistreply.repository.RealAssistAiRepository.h(v3_4, this.f));
                String v10_1 = com.yunke.common.net.d.i();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "getWxzNewBaseUrl()");
                long v12_4 = new char[1];
                v12_4[0] = 47;
                String v10_3 = kotlin.text.StringsKt.trimEnd(v10_1, v12_4);
                long v12_6 = new StringBuilder();
                v12_6.append(v10_3);
                v12_6.append("/app/ai/analysis/stream/typewriter");
                String v10_5 = v12_6.toString();
                long v12_9 = new okhttp3.Request$Builder().url(v10_5);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "bodyJson");
                long v12_2 = com.yunke.helper.assistreply.repository.RealAssistAiRepository.e(v3_4).newCall(v12_9.post(okhttp3.RequestBody.Companion.create(v9_4, com.yunke.helper.assistreply.repository.RealAssistAiRepository.g())).build());
                v12_2.timeout().timeout(90000, java.util.concurrent.TimeUnit.MILLISECONDS);
                long v13_0 = System.currentTimeMillis();
                int v5_13 = this.f.i().l().size();
                int v15_3 = this.f.i().n().size();
                long v6_12 = kotlin.text.StringsKt.take(this.f.l(), 8);
                StringBuilder v8_9 = new StringBuilder();
                v8_9.append("AssistReply [AI] → POST basis=");
                v8_9.append(v5_13);
                v8_9.append("条 turns=");
                v8_9.append(v15_3);
                v8_9.append(" req=");
                v8_9.append(v6_12);
                com.yunke.util.j.d(v8_9.toString());
                if (com.yunke.helper.assistreply.repository.RealAssistAiRepository.d(v3_4)) {
                    Exception v0_3 = new StringBuilder();
                    v0_3.append("AssistReply [AI] url=");
                    v0_3.append(v10_5);
                    v0_3.append("\n[AI] body=");
                    v0_3.append(v9_4);
                    com.yunke.util.j.d(v0_3.toString());
                }
                try {
                    int v5_2 = v12_2.execute();
                    Exception v0_5 = this.f;
                } catch (Exception v0_6) {
                    int v3_12 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v0_6.getClass()).getSimpleName();
                    int v5_5 = v0_6.getMessage();
                    StringBuilder v8_5 = (System.currentTimeMillis() - v13_0);
                    long v6_9 = new StringBuilder();
                    v6_9.append("AssistReply [AI] 流式异常 ");
                    v6_9.append(v3_12);
                    v6_9.append(": ");
                    v6_9.append(v5_5);
                    v6_9.append("（");
                    v6_9.append(v8_5);
                    v6_9.append("ms）");
                    com.yunke.util.j.d(v6_9.toString());
                    int v4_0 = v0_6.getMessage();
                    if (v4_0 == 0) {
                        v4_0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v0_6.getClass()).getSimpleName();
                    }
                    Exception v0_30 = new StringBuilder();
                    v0_30.append("网络异常: ");
                    v0_30.append(v4_0);
                    int v3_16 = new com.yunke.helper.assistreply.repository.AiGenerateChunk$Error(-3, v0_30.toString());
                    this.e = v12_2;
                    this.a = 0;
                    this.b = 0;
                    this.d = 3;
                    if (v11_1.emit(v3_16, this) != v2_3) {
                        long v2_0 = v12_2;
                        v2_0.cancel();
                    } else {
                        return v2_3;
                    }
                }
                if (v5_2.isSuccessful()) {
                    this.e = v11_1;
                    this.a = v12_2;
                    this.b = v5_2;
                    this.c = v13_0;
                    this.d = 2;
                    if (com.yunke.helper.assistreply.repository.RealAssistAiRepository.i(v3_4, v11_1, v5_2, v0_5, this) != v2_3) {
                        v3_1 = v5_2;
                        v6_2 = v12_2;
                        v9_0 = v13_0;
                        long v12_1 = (System.currentTimeMillis() - v9_0);
                        Exception v0_21 = new StringBuilder();
                        v0_21.append("AssistReply [AI] ← 流结束（");
                        v0_21.append(v12_1);
                        v0_21.append("ms）");
                        com.yunke.util.j.d(v0_21.toString());
                        try {
                            kotlin.io.CloseableKt.closeFinally(v3_1, 0);
                            v6_2.cancel();
                        } catch (Exception v0_25) {
                            v2_0 = v6_2;
                            throw v0_25;
                        } catch (Exception v0_6) {
                            v12_2 = v6_2;
                            v13_0 = v9_0;
                        } catch (Exception v0_26) {
                            v2_0 = v6_2;
                            v2_0.cancel();
                            throw v0_26;
                        }
                    }
                } else {
                    Exception v0_8 = v5_2.code();
                    StringBuilder v8_1 = (System.currentTimeMillis() - v13_0);
                    int v3_3 = new StringBuilder();
                    v3_3.append("AssistReply [AI] ← HTTP ");
                    v3_3.append(v0_8);
                    v3_3.append("（");
                    v3_3.append(v8_1);
                    v3_3.append("ms）");
                    com.yunke.util.j.d(v3_3.toString());
                    int v3_5 = v5_2.code();
                    long v6_4 = v5_2.code();
                    StringBuilder v8_3 = new StringBuilder();
                    v8_3.append("HTTP ");
                    v8_3.append(v6_4);
                    Exception v0_11 = new com.yunke.helper.assistreply.repository.AiGenerateChunk$Error(v3_5, v8_3.toString());
                    this.e = v11_1;
                    this.a = v12_2;
                    this.b = v5_2;
                    this.c = v13_0;
                    this.d = 1;
                    if (v11_1.emit(v0_11, this) != v2_3) {
                        v3_1 = v5_2;
                        v6_2 = v12_2;
                        v9_0 = v13_0;
                    } else {
                        return v2_3;
                    }
                }
            } else {
                if (v3_17 == 1) {
                    v9_0 = this.c;
                    v3_1 = ((java.io.Closeable) this.b);
                    v6_2 = ((okhttp3.Call) this.a);
                    v11_1 = ((kotlinx.coroutines.flow.FlowCollector) this.e);
                    kotlin.ResultKt.throwOnFailure(p17);
                } else {
                    if (v3_17 == 2) {
                        v9_0 = this.c;
                        v3_1 = ((java.io.Closeable) this.b);
                        v6_2 = ((okhttp3.Call) this.a);
                        v11_1 = ((kotlinx.coroutines.flow.FlowCollector) this.e);
                        kotlin.ResultKt.throwOnFailure(p17);
                    } else {
                        if (v3_17 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_0 = ((okhttp3.Call) this.e);
                            kotlin.ResultKt.throwOnFailure(p17);
                        }
                    }
                }
            }
        } catch (Exception v0_25) {
            v2_0 = v12_2;
        } catch (Exception v0_26) {
            v2_0 = v12_2;
        } catch (Exception v0_23) {
            v5_2 = v3_1;
            v12_2 = v6_2;
            int v3_7 = v0_23;
            try {
                throw v3_7;
            } catch (Exception v0_24) {
                try {
                    kotlin.io.CloseableKt.closeFinally(v5_2, v3_7);
                    throw v0_24;
                } catch (Exception v0_6) {
                }
            }
        } catch (Exception v0_26) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
