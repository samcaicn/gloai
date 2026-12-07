package com.yunke.home.data;
final class BusinessChatStreamParser$parse$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic okhttp3.ResponseBody $responseBody;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    public BusinessChatStreamParser$parse$1(okhttp3.ResponseBody p1, kotlin.coroutines.c p2)
    {
        this.$responseBody = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.data.BusinessChatStreamParser$parse$1 v0_1 = new com.yunke.home.data.BusinessChatStreamParser$parse$1(this.$responseBody, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BusinessChatStreamParser$parse$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        com.google.gson.JsonObject v0_4;
        kotlin.jvm.internal.Ref$ObjectRef v11_3;
        kotlinx.coroutines.flow.d v13_1;
        StringBuilder v10_1;
        kotlinx.coroutines.flow.d v5_0;
        StringBuilder v12_0;
        com.google.gson.JsonObject v0_17;
        StringBuilder v2_2;
        Object v3 = kotlin.coroutines.intrinsics.a.e();
        com.google.gson.JsonObject v0_30 = this.label;
        Object v6_8 = 1;
        try {
            if (v0_30 == null) {
                kotlin.e.b(p18);
                com.google.gson.JsonObject v0_6 = ((kotlinx.coroutines.flow.d) this.L$0);
                v10_1 = new java.io.BufferedReader(new java.io.InputStreamReader(this.$responseBody.byteStream(), kotlin.text.c.b));
                v11_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                v12_0 = new StringBuilder();
                v13_1 = v0_6;
                com.google.gson.JsonObject v0_35 = v10_1.readLine();
                v11_3.element = v0_35;
                if (v0_35 == null) {
                    v2_2 = v10_1;
                    if (v12_0.length() > 0) {
                        kotlinx.coroutines.flow.d v5_1 = v12_0.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "toString(...)");
                        com.google.gson.JsonObject v0_21 = new com.yunke.home.data.b$c(v5_1);
                        this.L$0 = v2_2;
                        this.L$1 = 0;
                        this.L$2 = 0;
                        this.L$3 = 0;
                        this.L$4 = 0;
                        this.label = 4;
                        if (v13_1.emit(v0_21, this) == v3) {
                            return v3;
                        }
                    }
                } else {
                    if (v0_35 != null) {
                        com.google.gson.JsonObject v0_37 = kotlin.text.StringsKt__StringsKt.T0(v0_35).toString();
                        if (v0_37 != null) {
                            if (v0_37.length() != 0) {
                                if (kotlin.text.t.F(v0_37, "data: ", 0, 2, 0)) {
                                    com.google.gson.JsonObject v0_40 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.StringsKt__StringsKt.m0(v0_37, "data: ")).toString();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_40, "[DONE]")) {
                                        com.google.gson.JsonObject v0_2 = com.yunke.home.data.BusinessChatStreamParser.a().parse(v0_40).getAsJsonObject().getAsJsonArray("choices");
                                        if (v0_2 != null) {
                                            if (v0_2.size() != 0) {
                                                v0_4 = v0_2.get(0).getAsJsonObject();
                                                String v14_1 = v0_4.getAsJsonObject("delta");
                                                if (v14_1 == null) {
                                                    com.google.gson.JsonObject v0_8;
                                                    com.google.gson.JsonObject v0_7 = v0_4.get("finish_reason");
                                                    if ((v0_7 == null) || (v0_7.isJsonNull())) {
                                                        v0_8 = 0;
                                                    } else {
                                                        v0_8 = v0_7.getAsString();
                                                    }
                                                    if (v0_8 != null) {
                                                        if (v0_8.length() != 0) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, "null")) {
                                                                Object v6_6 = v12_0.toString();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "toString(...)");
                                                                com.google.gson.JsonObject v0_11 = new com.yunke.home.data.b$c(v6_6);
                                                                this.L$0 = v13_1;
                                                                this.L$1 = v10_1;
                                                                this.L$2 = v11_3;
                                                                this.L$3 = v12_0;
                                                                this.L$4 = 0;
                                                                this.label = 3;
                                                                if (v13_1.emit(v0_11, this) != v3) {
                                                                    StringBuilder v16_2 = v12_0;
                                                                    v12_0 = v10_1;
                                                                    v10_1 = v16_2;
                                                                    v2_2 = v12_0;
                                                                    v12_0 = v10_1;
                                                                }
                                                            } else {
                                                                v6_8 = 1;
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    String v14_3;
                                                    String v14_2 = v14_1.get("content");
                                                    if ((v14_2 == null) || (v14_2.isJsonNull())) {
                                                        v14_3 = 0;
                                                    } else {
                                                        v14_3 = v14_2.getAsString();
                                                    }
                                                    if (v14_3 == null) {
                                                    } else {
                                                        if (v14_3.length() != 0) {
                                                            v12_0.append(v14_3);
                                                            Object v6_0 = v12_0.toString();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "toString(...)");
                                                            com.yunke.home.data.b$a v15_7 = new com.yunke.home.data.b$a(v14_3, v6_0);
                                                            this.L$0 = v13_1;
                                                            this.L$1 = v10_1;
                                                            this.L$2 = v11_3;
                                                            this.L$3 = v12_0;
                                                            this.L$4 = v0_4;
                                                            this.label = 2;
                                                            if (v13_1.emit(v15_7, this) != v3) {
                                                                StringBuilder v16_0 = v12_0;
                                                                v12_0 = v10_1;
                                                                v10_1 = v16_0;
                                                                StringBuilder v16_1 = v12_0;
                                                                v12_0 = v10_1;
                                                                v10_1 = v16_1;
                                                            } else {
                                                                return v3;
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        StringBuilder v2_1 = v12_0.toString();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "toString(...)");
                                        com.google.gson.JsonObject v0_15 = new com.yunke.home.data.b$c(v2_1);
                                        this.L$0 = v13_1;
                                        this.L$1 = v10_1;
                                        this.L$2 = v12_0;
                                        this.L$3 = 0;
                                        this.L$4 = 0;
                                        this.label = v6_8;
                                        if (v13_1.emit(v0_15, this) != v3) {
                                            v2_2 = v10_1;
                                            v0_17 = v12_0;
                                            v5_0 = v13_1;
                                            v12_0 = v0_17;
                                            v13_1 = v5_0;
                                        }
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
            } else {
                if (v0_30 == 1) {
                    v0_17 = ((StringBuilder) this.L$2);
                    v2_2 = ((java.io.BufferedReader) this.L$1);
                    v5_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                } else {
                    try {
                        if (v0_30 == 2) {
                            v0_4 = ((com.google.gson.JsonObject) this.L$4);
                            v10_1 = ((StringBuilder) this.L$3);
                            v11_3 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                            v12_0 = ((java.io.BufferedReader) this.L$1);
                            v13_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                            kotlin.e.b(p18);
                        } else {
                            if (v0_30 == 3) {
                                v10_1 = ((StringBuilder) this.L$3);
                                v11_3 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                                v12_0 = ((java.io.BufferedReader) this.L$1);
                                v13_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                                kotlin.e.b(p18);
                            } else {
                                if (v0_30 != 4) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v2_2 = ((java.io.BufferedReader) this.L$0);
                                    kotlin.e.b(p18);
                                }
                            }
                        }
                    } catch (com.google.gson.JsonObject v0_13) {
                        StringBuilder v16_3 = v12_0;
                        v12_0 = v10_1;
                        v10_1 = v16_3;
                        timber.log.Timber.a.s(v0_13);
                    } catch (com.google.gson.JsonObject v0_18) {
                        v2_2 = v12_0;
                        v2_2.close();
                        this.$responseBody.close();
                        throw v0_18;
                    }
                }
            }
        } catch (com.google.gson.JsonObject v0_18) {
            v2_2 = v10_1;
        } catch (com.google.gson.JsonObject v0_18) {
        }
        v2_2.close();
        this.$responseBody.close();
        return kotlin.l.a;
    }
}
