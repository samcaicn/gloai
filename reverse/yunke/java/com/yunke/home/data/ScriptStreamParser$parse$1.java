package com.yunke.home.data;
final class ScriptStreamParser$parse$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic okhttp3.ResponseBody $responseBody;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public ScriptStreamParser$parse$1(okhttp3.ResponseBody p1, kotlin.coroutines.c p2)
    {
        this.$responseBody = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.data.ScriptStreamParser$parse$1 v0_1 = new com.yunke.home.data.ScriptStreamParser$parse$1(this.$responseBody, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ScriptStreamParser$parse$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        java.io.BufferedReader v8_1;
        java.io.BufferedReader v2_0;
        kotlinx.coroutines.flow.d v10_4;
        String v3_3;
        kotlin.jvm.internal.Ref$ObjectRef v9_3;
        String v1_0 = this;
        java.io.BufferedReader v2_2 = kotlin.coroutines.intrinsics.a.e();
        String v3_5 = this.label;
        try {
            if (v3_5 == null) {
                kotlin.e.b(p18);
                String v3_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                v8_1 = new java.io.BufferedReader(new java.io.InputStreamReader(this.$responseBody.byteStream(), kotlin.text.c.b));
                v9_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                v10_4 = v3_1;
                v3_3 = new StringBuilder();
                do {
                    Object v11_9 = v8_1.readLine();
                    v9_3.element = v11_9;
                    if (v11_9 == null) {
                        if (v3_3.length() <= 0) {
                        } else {
                            String v3_7 = v3_3.toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "toString(...)");
                            Object v0_14 = new com.yunke.home.data.b$c(v3_7);
                            this.L$0 = v8_1;
                            this.L$1 = 0;
                            this.L$2 = 0;
                            this.L$3 = 0;
                            this.label = 4;
                            if (v10_4.emit(v0_14, this) != v2_2) {
                                v2_0 = v8_1;
                                v8_1 = v2_0;
                            }
                        }
                    } else {
                        if (v11_9 != null) {
                            Object v11_2 = kotlin.text.StringsKt__StringsKt.T0(v11_9).toString();
                            if (v11_2 != null) {
                                if (v11_2.length() != 0) {
                                    if ((!kotlin.text.t.F(v11_2, "event:", 0, 2, 0)) && ((!kotlin.text.t.F(v11_2, "id:", 0, 2, 0)) && (!kotlin.text.t.F(v11_2, "retry:", 0, 2, 0)))) {
                                        if (kotlin.text.t.F(v11_2, "data:", 0, 2, 0)) {
                                            v11_2 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.StringsKt__StringsKt.m0(v11_2, "data:")).toString();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v11_2, "[DONE]")) {
                                                String v3_2 = v3_3.toString();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "toString(...)");
                                                Object v0_2 = new com.yunke.home.data.b$c(v3_2);
                                                this.L$0 = v8_1;
                                                this.L$1 = 0;
                                                this.L$2 = 0;
                                                this.L$3 = 0;
                                                this.label = 1;
                                                if (v10_4.emit(v0_2, this) != v2_2) {
                                                    v2_0 = v8_1;
                                                    v2_0.close();
                                                    v1_0 = this.$responseBody;
                                                    v1_0.close();
                                                    return kotlin.l.a;
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        }
                                        if (v11_2.length() != 0) {
                                            com.yunke.home.data.b$a v13_2 = com.yunke.home.data.ScriptStreamParser.a(com.yunke.home.data.ScriptStreamParser.a, v11_2);
                                            if (v13_2 == null) {
                                                v3_3.append(v11_2);
                                                String v14_4 = v3_3.toString();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_4, "toString(...)");
                                                com.yunke.home.data.b$a v13_4 = new com.yunke.home.data.b$a(v11_2, v14_4);
                                                this.L$0 = v10_4;
                                                this.L$1 = v8_1;
                                                this.L$2 = v9_3;
                                                this.L$3 = v3_3;
                                                this.label = 3;
                                                if (v10_4.emit(v13_4, this) == v2_2) {
                                                }
                                            } else {
                                                if (v13_2.length() > 0) {
                                                    v3_3.append(v13_2);
                                                    String v14_5 = v3_3.toString();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_5, "toString(...)");
                                                    Object v11_6 = new com.yunke.home.data.b$a(v13_2, v14_5);
                                                    this.L$0 = v10_4;
                                                    this.L$1 = v8_1;
                                                    this.L$2 = v9_3;
                                                    this.L$3 = v3_3;
                                                    this.label = 2;
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                    return v2_2;
                } while(v10_4.emit(v11_6, this) != v2_2);
                return v2_2;
            } else {
                if (v3_5 == 1) {
                    v2_0 = ((java.io.BufferedReader) this.L$0);
                    kotlin.e.b(p18);
                    v2_0.close();
                    v1_0 = this.$responseBody;
                    v1_0.close();
                    return kotlin.l.a;
                } else {
                    kotlin.jvm.internal.Ref$ObjectRef v9_5;
                    java.io.BufferedReader v8_3;
                    if (v3_5 == 2) {
                        v3_3 = ((StringBuilder) this.L$3);
                        v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                        v9_5 = ((java.io.BufferedReader) this.L$1);
                        v10_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                    } else {
                        if (v3_5 == 3) {
                            v3_3 = ((StringBuilder) this.L$3);
                            v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                            v9_5 = ((java.io.BufferedReader) this.L$1);
                            v10_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                        } else {
                            if (v3_5 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v2_0 = ((java.io.BufferedReader) this.L$0);
                                kotlin.e.b(p18);
                            }
                        }
                    }
                    try {
                        kotlin.e.b(p18);
                    } catch (Object v0_5) {
                        v2_0 = v9_5;
                        v2_0.close();
                        v1_0.$responseBody.close();
                        throw v0_5;
                    }
                    v9_3 = v8_3;
                    v8_1 = v9_5;
                }
            }
        } catch (Object v0_5) {
            v2_0 = v8_1;
        } catch (Object v0_5) {
        }
        v8_1.close();
        this.$responseBody.close();
        return kotlin.l.a;
    }
}
