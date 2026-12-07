package com.yunke.guitask.api;
final class StreamResponseParser$parseStreamResponse$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic okhttp3.ResponseBody $responseBody;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    public StreamResponseParser$parseStreamResponse$1(okhttp3.ResponseBody p1, kotlin.coroutines.c p2)
    {
        this.$responseBody = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.guitask.api.StreamResponseParser$parseStreamResponse$1 v0_1 = new com.yunke.guitask.api.StreamResponseParser$parseStreamResponse$1(this.$responseBody, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.guitask.api.StreamResponseParser$parseStreamResponse$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.google.gson.JsonObject v14_4;
        com.google.gson.JsonObject v1_1;
        kotlinx.coroutines.flow.d v10_6;
        String v7_1;
        kotlinx.coroutines.flow.d v9_0;
        kotlinx.coroutines.flow.d v8_1;
        Object v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.google.gson.JsonObject v1_4 = this.label;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p14);
                com.google.gson.JsonObject v14_5 = ((kotlinx.coroutines.flow.d) this.L$0);
                v8_1 = new java.io.BufferedReader(new java.io.InputStreamReader(this.$responseBody.byteStream(), "UTF-8"));
                v7_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                v1_1 = new StringBuilder();
                v9_0 = v14_5;
                while(true) {
                    com.google.gson.JsonObject v14_17 = v8_1.readLine();
                    v7_1.element = v14_17;
                    if (v14_17 != null) {
                        if (v14_17 != null) {
                            com.google.gson.JsonObject v14_19 = kotlin.text.StringsKt__StringsKt.T0(v14_17).toString();
                            if (v14_19 != null) {
                                if (v14_19.length() != 0) {
                                    if (kotlin.text.t.F(v14_19, "data: ", 0, 2, 0)) {
                                        com.google.gson.JsonObject v14_20 = v14_19.substring(6);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_20, "substring(...)");
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_20, "[DONE]")) {
                                            com.google.gson.JsonObject v14_2 = com.yunke.guitask.api.f.a().parse(v14_20).getAsJsonObject().getAsJsonArray("choices");
                                            if ((v14_2 != null) && (v14_2.size() > 0)) {
                                                v14_4 = v14_2.get(0).getAsJsonObject();
                                                kotlinx.coroutines.flow.d v10_2 = v14_4.getAsJsonObject("delta");
                                                if (v10_2 != null) {
                                                    kotlinx.coroutines.flow.d v10_4;
                                                    kotlinx.coroutines.flow.d v10_3 = v10_2.get("content");
                                                    if (v10_3 == null) {
                                                        v10_4 = 0;
                                                    } else {
                                                        v10_4 = v10_3.getAsString();
                                                    }
                                                    if ((v10_4 != null) && (v10_4.length() > 0)) {
                                                        v1_1.append(v10_4);
                                                        String v12 = v1_1.toString();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "toString(...)");
                                                        com.yunke.guitask.api.e$a v11_3 = new com.yunke.guitask.api.e$a(v10_4, v12);
                                                        this.L$0 = v9_0;
                                                        this.L$1 = v8_1;
                                                        this.L$2 = v7_1;
                                                        this.L$3 = v1_1;
                                                        this.L$4 = v14_4;
                                                        this.label = 2;
                                                        if (v9_0.emit(v11_3, this) != v0_0) {
                                                            v10_6 = v9_0;
                                                            v9_0 = v8_1;
                                                            v8_1 = v7_1;
                                                            v7_1 = v1_1;
                                                            v1_1 = v14_4;
                                                            v14_4 = v1_1;
                                                            v1_1 = v7_1;
                                                            v7_1 = v8_1;
                                                            v8_1 = v9_0;
                                                            v9_0 = v10_6;
                                                            com.google.gson.JsonObject v14_7;
                                                            com.google.gson.JsonObject v14_6 = v14_4.get("finish_reason");
                                                            if (v14_6 == null) {
                                                                v14_7 = 0;
                                                            } else {
                                                                v14_7 = v14_6.getAsString();
                                                            }
                                                            if ((v14_7 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v14_7, "null"))) {
                                                            } else {
                                                                kotlinx.coroutines.flow.d v10_9 = v1_1.toString();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_9, "toString(...)");
                                                                com.google.gson.JsonObject v14_10 = new com.yunke.guitask.api.e$b(v10_9);
                                                                this.L$0 = v9_0;
                                                                this.L$1 = v8_1;
                                                                this.L$2 = v7_1;
                                                                this.L$3 = v1_1;
                                                                this.L$4 = 0;
                                                                this.label = 3;
                                                                if (v9_0.emit(v14_10, this) == v0_0) {
                                                                    return v0_0;
                                                                }
                                                            }
                                                        } else {
                                                            return v0_0;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            com.google.gson.JsonObject v1_2 = v1_1.toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "toString(...)");
                                            com.google.gson.JsonObject v14_13 = new com.yunke.guitask.api.e$b(v1_2);
                                            this.L$0 = v8_1;
                                            this.L$1 = 0;
                                            this.L$2 = 0;
                                            this.L$3 = 0;
                                            this.L$4 = 0;
                                            this.label = 1;
                                            if (v9_0.emit(v14_13, this) == v0_0) {
                                                return v0_0;
                                            }
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                }
            } else {
                if (v1_4 == 1) {
                    v8_1 = ((java.io.BufferedReader) this.L$0);
                    kotlin.e.b(p14);
                } else {
                    if (v1_4 == 2) {
                        v1_1 = ((com.google.gson.JsonObject) this.L$4);
                        v7_1 = ((StringBuilder) this.L$3);
                        v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                        v9_0 = ((java.io.BufferedReader) this.L$1);
                        v10_6 = ((kotlinx.coroutines.flow.d) this.L$0);
                        try {
                            kotlin.e.b(p14);
                        } catch (Exception) {
                            v1_1 = v7_1;
                            v7_1 = v8_1;
                            v8_1 = v9_0;
                            v9_0 = v10_6;
                        } catch (com.google.gson.JsonObject v14_15) {
                            v8_1 = v9_0;
                            v8_1.close();
                            this.$responseBody.close();
                            throw v14_15;
                        }
                    } else {
                        if (v1_4 != 3) {
                            okhttp3.ResponseBody v13_4 = new IllegalStateException;
                            v13_4("call to \'resume\' before \'invoke\' with coroutine");
                            throw v13_4;
                        } else {
                            v1_1 = ((StringBuilder) this.L$3);
                            v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                            v8_1 = ((java.io.BufferedReader) this.L$1);
                            v9_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                            kotlin.e.b(p14);
                        }
                    }
                }
            }
        } catch (com.google.gson.JsonObject v14_15) {
        }
        v8_1.close();
        this.$responseBody.close();
        return kotlin.l.a;
    }
}
