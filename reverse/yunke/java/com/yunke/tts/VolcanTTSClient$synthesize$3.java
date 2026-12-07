package com.yunke.tts;
final class VolcanTTSClient$synthesize$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.ITTSClient$TTSConfig $config;
    final synthetic String $text;
    int label;
    final synthetic com.yunke.tts.VolcanTTSClient this$0;

    public VolcanTTSClient$synthesize$3(com.yunke.tts.VolcanTTSClient p1, String p2, com.yunke.tts.ITTSClient$TTSConfig p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$text = p2;
        this.$config = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.VolcanTTSClient$synthesize$3(this.this$0, this.$text, this.$config, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.VolcanTTSClient$synthesize$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p29)
    {
        Object v1_0 = this;
        String v2_0 = "words";
        int v3_0 = "sentence";
        String v4 = ", message=";
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p29);
            Exception v0_9 = java.util.UUID.randomUUID().toString();
            String v6_0 = "toString(...)";
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "toString(...)");
            Exception v0_28 = new okhttp3.i$a().n("https://openspeech.bytedance.com/api/v3/tts/unidirectional").a("X-Api-App-Id", com.yunke.tts.VolcanTTSClient.e(this.this$0)).a("X-Api-Access-Key", com.yunke.tts.VolcanTTSClient.d(this.this$0)).a("X-Api-Resource-Id", com.yunke.tts.VolcanTTSClient.g(this.this$0)).a("X-Api-Request-Id", v0_9).a("Content-Type", "application/json").k(okhttp3.RequestBody.Companion.create(com.yunke.tts.VolcanTTSClient.b(this.this$0, this.$text, this.$config), okhttp3.MediaType.Companion.get("application/json"))).b();
            java.util.ArrayList v7_4 = new java.util.ArrayList();
            java.util.ArrayList v14_1 = new java.util.ArrayList();
            com.yunke.tts.ITTSClient$a v8_12 = new kotlin.jvm.internal.Ref$ObjectRef();
            int v9_10 = 0;
            try {
                long v10_7 = com.yunke.tts.VolcanTTSClient.f(this.this$0).a(v0_28).execute();
                try {
                    org.json.JSONObject v11_0;
                    String v12_1;
                    if (!v10_7.P()) {
                        Object v1_7 = v10_7.H();
                        v2_0 = v10_7.Q();
                        v3_0 = new StringBuilder();
                        v4 = "TTS request failed: ";
                        v3_0.append("TTS request failed: ");
                        v3_0.append(v1_7);
                        v3_0.append(" - ");
                        v3_0.append(v2_0);
                        throw new java.io.IOException(v3_0.toString());
                    } else {
                        Exception v0_34 = v10_7.h();
                        if (v0_34 != null) {
                            v11_0 = v0_34.source();
                            if (v11_0 != null) {
                                v12_1 = new StringBuilder();
                                while (!v11_0.t()) {
                                    Exception v0_4 = v11_0.d();
                                    if (v0_4 == null) {
                                        break;
                                    }
                                    v12_1.append(v0_4);
                                    try {
                                        unknownType v16;
                                        int v17;
                                        Exception v0_6 = new org.json.JSONObject(v12_1.toString());
                                        kotlin.text.p.i(v12_1);
                                        String v13_2 = v0_6.optInt("code", v9_10);
                                        String v15_1 = v0_6.optString("message", "");
                                    } catch (org.json.JSONException) {
                                        String v26 = v2_0;
                                        int v27 = v3_0;
                                        boolean v18 = v6_0;
                                        v16 = v11_0;
                                        v17 = v12_1;
                                        v11_0 = v16;
                                        v12_1 = v17;
                                        v6_0 = v18;
                                        v2_0 = v26;
                                        v3_0 = v27;
                                        v9_10 = 0;
                                    } catch (Exception v0_7) {
                                        v26 = v2_0;
                                        v27 = v3_0;
                                        v18 = v6_0;
                                        v16 = v11_0;
                                        v17 = v12_1;
                                        v2_0 = timber.log.Timber.a;
                                        v3_0 = "解析响应时出错，继续...";
                                        String v6_13 = new Object[0];
                                        v2_0.t(v0_7, "解析响应时出错，继续...", v6_13);
                                    }
                                    if ((v13_2 == null) || (v13_2 == 20000000)) {
                                        v18 = v6_0;
                                        v16 = v11_0;
                                        v17 = v12_1;
                                    } else {
                                        v16 = v11_0;
                                        org.json.JSONObject v11_2 = new StringBuilder();
                                        v17 = v12_1;
                                        v11_2.append("TTS错误: code=");
                                        v11_2.append(v13_2);
                                        v11_2.append(v4);
                                        v11_2.append(v15_1);
                                        v18 = v6_0;
                                        String v6_1 = new Object[0];
                                        timber.log.Timber.a.d(v11_2.toString(), v6_1);
                                        if (v13_2 >= 40000000) {
                                            String v6_4 = new StringBuilder();
                                            v6_4.append("TTS error: code=");
                                            v6_4.append(v13_2);
                                            v6_4.append(v4);
                                            v6_4.append(v15_1);
                                            throw new java.io.IOException(v6_4.toString());
                                        } else {
                                        }
                                    }
                                    String v6_7 = v0_6.optString("data", "");
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7);
                                    if (!kotlin.text.StringsKt__StringsKt.W(v6_7)) {
                                        String v6_8 = android.util.Base64.decode(v6_7, 0);
                                        if ((v6_8.length >= 100) && ((v6_8.length % 2) == 0)) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_8);
                                            v7_4.add(v6_8);
                                        }
                                    }
                                    if (v0_6.has(v3_0)) {
                                        Exception v0_12 = v0_6.getJSONObject(v3_0);
                                        v8_12.element = v0_12.toString();
                                        if (v0_12.has(v2_0)) {
                                            Exception v0_13 = v0_12.getJSONArray(v2_0);
                                            String v6_12 = v0_13.length();
                                            int v9_8 = 0;
                                            while (v9_8 < v6_12) {
                                                org.json.JSONObject v11_5 = v0_13.getJSONObject(v9_8);
                                                String v12_6 = v11_5.optString("word", "");
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_6, "optString(...)");
                                                v26 = v2_0;
                                                v27 = v3_0;
                                                try {
                                                    v14_1.add(new com.yunke.tts.TextSegmenter$d(v12_6, ((long) (v11_5.optDouble("startTime", 0) * ((double) 1000))), ((long) (v11_5.optDouble("endTime", 0) * ((double) 1000))), ((float) v11_5.optDouble("confidence", 4607182418800017408))));
                                                    v9_8++;
                                                    v2_0 = v26;
                                                    v3_0 = v27;
                                                } catch (Exception v0_7) {
                                                }
                                            }
                                        }
                                    }
                                    v26 = v2_0;
                                    v27 = v3_0;
                                    if (v13_2 != 20000000) {
                                    }
                                    kotlin.io.b.a(v10_7, 0);
                                    int v9_12 = com.yunke.tts.VolcanTTSClient.h(v1_0.this$0, v7_4);
                                    long v10_0 = com.yunke.tts.VolcanTTSClient.c(v1_0.this$0, v9_12, v1_0.$config.getFormat(), v1_0.$config.getSampleRate());
                                    Exception v0_21 = new org.json.JSONObject();
                                    Object v1_2 = v1_0.$config;
                                    v0_21.put("format", v1_2.getFormat());
                                    v0_21.put("sample_rate", v1_2.getSampleRate());
                                    v0_21.put("speech_rate", v1_2.getSpeechRate());
                                    v0_21.put("loudness_rate", v1_2.getLoudnessRate());
                                    String v12_8 = v0_21.toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_8, v18);
                                    return new com.yunke.tts.ITTSClient$a(v9_12, v10_0, v12_8, ((String) v8_12.element), v14_1);
                                }
                                v18 = v6_0;
                                kotlin.io.b.a(v10_7, 0);
                                v9_12 = com.yunke.tts.VolcanTTSClient.h(v1_0.this$0, v7_4);
                                v10_0 = com.yunke.tts.VolcanTTSClient.c(v1_0.this$0, v9_12, v1_0.$config.getFormat(), v1_0.$config.getSampleRate());
                                v0_21 = new org.json.JSONObject();
                                v1_2 = v1_0.$config;
                                v0_21.put("format", v1_2.getFormat());
                                v0_21.put("sample_rate", v1_2.getSampleRate());
                                v0_21.put("speech_rate", v1_2.getSpeechRate());
                                v0_21.put("loudness_rate", v1_2.getLoudnessRate());
                                v12_8 = v0_21.toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_8, v18);
                                return new com.yunke.tts.ITTSClient$a(v9_12, v10_0, v12_8, ((String) v8_12.element), v14_1);
                            }
                        }
                        throw new java.io.IOException("Empty response body");
                    }
                } catch (org.json.JSONException) {
                }
            } catch (Exception v0_23) {
                int v3_6 = new Object[0];
                timber.log.Timber.a.f(v0_23, "TTS合成失败", v3_6);
                throw v0_23;
            }
        }
    }
}
