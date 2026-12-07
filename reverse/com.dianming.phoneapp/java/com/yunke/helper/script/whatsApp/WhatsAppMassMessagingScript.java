package com.yunke.helper.script.whatsApp;
public final class WhatsAppMassMessagingScript {
    public static final com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript a;
    public static final int b;

    static WhatsAppMassMessagingScript()
    {
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript.a = new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript();
        return;
    }

    private WhatsAppMassMessagingScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript p0, String p1, int p2, int p3, String p4, boolean p5, String p6, kotlin.coroutines.Continuation p7)
    {
        return p0.g(p1, p2, p3, p4, p5, p6, p7);
    }

    public static synthetic Object f(com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript p8, String p9, int p10, int p11, String p12, boolean p13, String p14, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if ((p16 & 32) != 0) {
            p14 = "";
        }
        return p8.e(p9, p10, p11, p12, p13, p14, p15);
    }

    private final Object g(String p10, int p11, int p12, String p13, boolean p14, String p15, kotlin.coroutines.Continuation p16)
    {
        String v1_1;
        if (!(p16 instanceof com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$e)) {
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$e(this, p16);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$e) p16);
            int v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$e) p16).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$e) p16).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$e v7 = v1_1;
        IllegalStateException v0_1 = v7.b;
        Object v8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = v7.d;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            IllegalStateException v0_3 = com.yunke.helper.script.Script.a.n();
            String v1_4 = new StringBuilder();
            v1_4.append("--resultMessage--");
            v1_4.append(p13);
            v1_4.append("---id:");
            v1_4.append(p11);
            v1_4.append("---status");
            v1_4.append(p12);
            com.yunke.util.j.c(v0_3, v1_4.toString());
            v7.a = p13;
            v7.d = 1;
            if (this.e(p10, p11, p12, p13, p14, p15, v7) != v8) {
                return p13;
            } else {
                return v8;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v1_11 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                return v1_11;
            }
        }
    }

    static synthetic Object h(com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript p8, String p9, int p10, int p11, String p12, boolean p13, String p14, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if ((p16 & 32) != 0) {
            p14 = "";
        }
        return p8.g(p9, p10, p11, p12, p13, p14, p15);
    }

    public final Object b(String p18, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p19, String p20, int p21, boolean p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$a)) {
            v2_1 = new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$a(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$a) p23);
            com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_15 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$a) p23).i;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$a) p23).i = (v3_15 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$a v10 = v2_1;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_9;
        int v7_1;
        int v6_6;
        int v6_7;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_11;
        int v7_4;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_1;
        int v6_10;
        int v11_1;
        int v5_1;
        int v7_7;
        int v6_12;
        Object v12_0;
        int v9_2;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_1;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_0;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v14_1;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_2;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_3;
        int v7_12;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_4;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_3;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_5;
        int v9_9;
        int v5_9;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_6;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_6;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v14_6;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_12;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_7;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_7;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_6;
        int v6_4;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_8;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_7;
        int v5_12;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_9;
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_3 = v10.g;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_2 = 4;
        switch (v10.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_4 = p19.getMobile();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "entity.mobile");
                int v5_4 = p19.getMobileCountryCode();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "entity.mobileCountryCode");
                v10.a = this;
                v6_4 = p18;
                v10.b = p18;
                v7_1 = p19;
                v10.c = p19;
                v8_5 = p20;
                v10.d = p20;
                v9_2 = p21;
                v10.e = p21;
                v14_1 = p22;
                v10.f = p22;
                v10.i = 1;
                v1_3 = com.yunke.helper.script.util.WhatsAppUtil.a.W(v3_4, "", v5_4, v10);
                if (v1_3 != v2_2) {
                    v3_3 = this;
                    com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_4 = ((String) v1_3);
                    if (v1_4 == null) {
                        v10.a = v3_3;
                        v10.b = v6_4;
                        v10.c = v7_1;
                        v10.d = v8_5;
                        v10.e = v9_2;
                        v10.f = v14_1;
                        v10.i = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v10) != v2_2) {
                            v1_1 = v6_4;
                            v5_1 = v8_5;
                            v8_2 = v3_3;
                            v3_0 = v14_1;
                            v6_6 = v7_1;
                            v10.a = v8_2;
                            v10.b = v1_1;
                            v10.c = v6_6;
                            v10.d = v5_1;
                            v10.e = v9_2;
                            v10.f = v3_0;
                            v10.i = 4;
                            com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_0 = com.yunke.helper.script.util.WhatsAppUtil.a.m(v10);
                            if (v4_0 != v2_2) {
                                v7_4 = v1_1;
                                v1_3 = v4_0;
                                v4_1 = v9_2;
                                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_6 = ((String) v1_3);
                                int v9_6 = com.yunke.helper.script.Script.a.n();
                                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v14_3 = new StringBuilder();
                                v14_3.append("----当前获取到的friendName--");
                                v14_3.append(v1_6);
                                com.yunke.util.j.c(v9_6, v14_3.toString());
                                v10.a = v8_2;
                                v10.b = v7_4;
                                v10.c = v6_6;
                                v10.d = v1_6;
                                v10.e = v4_1;
                                v10.f = v3_0;
                                v10.i = 5;
                                int v5_6 = com.yunke.helper.script.util.WhatsAppUtil.a.X(v5_1, v10);
                                if (v5_6 != v2_2) {
                                    v8_6 = v3_0;
                                    v3_6 = v8_2;
                                    v9_9 = v1_6;
                                    v1_3 = v5_6;
                                    v14_6 = v4_1;
                                    int v15_4 = v6_6;
                                    v4_3 = v7_4;
                                    int v7_6 = ((String) v1_3);
                                    if (v7_6 == 0) {
                                        v3_7 = v8_6;
                                        v6_7 = v15_4;
                                        v8_7 = v3_6;
                                        v10.a = v8_7;
                                        v10.b = v4_3;
                                        v10.c = v6_7;
                                        v10.d = v9_9;
                                        v10.e = v14_6;
                                        v10.f = v3_7;
                                        v10.i = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v10) != v2_2) {
                                            v1_12 = v6_7;
                                            v6_10 = v4_3;
                                            v4_7 = v14_6;
                                            if (v4_7 <= null) {
                                                v8_8 = v3_7;
                                                v3_11 = v8_7;
                                                v4_9 = v6_10;
                                                int v5_14 = v1_12.getId();
                                                v10.a = 0;
                                                v10.b = 0;
                                                v10.c = 0;
                                                v10.d = 0;
                                                v10.i = 10;
                                                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_15 = v3_11.g(v4_9, v5_14, 2, "", v8_8, v9_9, v10);
                                                if (v1_15 != v2_2) {
                                                    return v1_15;
                                                } else {
                                                }
                                            } else {
                                                v10.a = v8_7;
                                                v10.b = v6_10;
                                                v10.c = v1_12;
                                                v10.d = v9_9;
                                                v10.f = v3_7;
                                                v10.i = 8;
                                                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_10 = com.yunke.helper.script.util.WhatsAppUtil.a.Y(v4_7, v10);
                                                if (v4_10 != v2_2) {
                                                    v11_1 = v1_12;
                                                    v1_3 = v4_10;
                                                    v12_0 = v8_7;
                                                    v4_9 = v6_10;
                                                    v8_8 = v3_7;
                                                    int v7_10 = ((String) v1_3);
                                                    if (v7_10 == 0) {
                                                        v1_12 = v11_1;
                                                        v3_11 = v12_0;
                                                    } else {
                                                        int v5_13 = v11_1.getId();
                                                        v10.a = v12_0;
                                                        v10.b = v4_9;
                                                        v10.c = v11_1;
                                                        v10.d = v9_9;
                                                        v10.f = v8_8;
                                                        v10.i = 9;
                                                        if (com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript.a.g(v4_9, v5_13, 4, v7_10, v8_8, v9_9, v10) != v2_2) {
                                                            v6_12 = v4_9;
                                                            v3_9 = v8_8;
                                                            v4_6 = v9_9;
                                                            v5_12 = v11_1;
                                                            v7_12 = v12_0;
                                                            v8_8 = v3_9;
                                                            v9_9 = v4_6;
                                                            v1_12 = v5_12;
                                                            v4_9 = v6_12;
                                                            v3_11 = v7_12;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        int v5_7 = v15_4.getId();
                                        v10.a = v3_6;
                                        v10.b = v4_3;
                                        v10.c = v15_4;
                                        v10.d = v9_9;
                                        v10.e = v14_6;
                                        v10.f = v8_6;
                                        v10.i = 6;
                                        if (com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript.a.g(v4_3, v5_7, 4, v7_6, v8_6, v9_9, v10) != v2_2) {
                                            v8_7 = v3_6;
                                            v3_7 = v8_6;
                                            v7_7 = v4_3;
                                            v5_9 = v9_9;
                                            v4_4 = v14_6;
                                            v6_7 = v15_4;
                                            v14_6 = v4_4;
                                            v9_9 = v5_9;
                                            v4_3 = v7_7;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        int v5_15 = v7_1.getId();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_4, com.yunke.helper.script.util.WhatsAppUtil.a.B())) {
                            v4_2 = 3;
                        }
                        v10.a = 0;
                        v10.b = 0;
                        v10.c = 0;
                        v10.d = 0;
                        v10.i = 2;
                        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v1_16 = com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript.h(com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript.a, v6_4, v5_15, v4_2, v1_4, v14_1, 0, v10, 32, 0);
                        if (v1_16 != v2_2) {
                            return v1_16;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_1 = v10.f;
                int v5_2 = v10.e;
                int v6_3 = ((String) v10.d);
                v7_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_4 = ((String) v10.b);
                int v9_4 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v8_5 = v6_3;
                v6_4 = v8_4;
                v14_1 = v3_1;
                v3_3 = v9_4;
                v9_2 = v5_2;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v1_3;
            case 3:
                v3_0 = v10.f;
                int v5_0 = v10.e;
                int v6_1 = ((String) v10.d);
                v7_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_1 = ((String) v10.b);
                int v9_1 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = v8_1;
                v8_2 = v9_1;
                v9_2 = v5_0;
                v5_1 = v6_1;
                break;
            case 4:
                v3_0 = v10.f;
                v4_1 = v10.e;
                v5_1 = ((String) v10.d);
                v6_6 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                v7_4 = ((String) v10.b);
                v8_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_16 = v10.f;
                v4_1 = v10.e;
                int v5_22 = ((String) v10.d);
                v6_6 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                v7_4 = ((String) v10.b);
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v8_13 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v8_6 = v3_16;
                v3_6 = v8_13;
                v9_9 = v5_22;
                break;
            case 6:
                v3_7 = v10.f;
                v4_4 = v10.e;
                v5_9 = ((String) v10.d);
                v6_7 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                v7_7 = ((String) v10.b);
                v8_7 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                v3_7 = v10.f;
                v4_7 = v10.e;
                int v5_19 = ((String) v10.d);
                int v6_19 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                int v7_23 = ((String) v10.b);
                v8_7 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_9 = v5_19;
                v1_12 = v6_19;
                v6_10 = v7_23;
                break;
            case 8:
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v3_14 = v10.f;
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v4_13 = ((String) v10.d);
                int v5_17 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                int v6_17 = ((String) v10.b);
                int v7_21 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_9 = v4_13;
                v11_1 = v5_17;
                v12_0 = v7_21;
                v8_8 = v3_14;
                v4_9 = v6_17;
                break;
            case 9:
                v3_9 = v10.f;
                v4_6 = ((String) v10.d);
                v5_12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                v6_12 = ((String) v10.b);
                v7_12 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v1_3;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object c(com.yunke.common.net.entity.TaskEntity p18, kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v2_0;
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$b)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$b(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$b) p19);
            com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$b) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$b) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        boolean v4_0;
        com.yunke.common.net.entity.TaskEntity v12_0;
        String v10_0;
        String v11_3;
        Object v0_18;
        Object v0_1 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_1 = v1_1.f;
        if (!v4_1) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            if (!p18.getConditionContents().isEmpty()) {
                v0_18 = p18;
                v11_3 = v2_0;
                boolean v4_13 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_18.getConditionContents().remove(0));
                String v10_7 = com.yunke.helper.script.Script.a.n();
                com.yunke.common.net.entity.TaskEntity v12_4 = com.yunke.util.GsonUtils.a.d(v4_13);
                String v13_3 = new StringBuilder();
                v13_3.append("---准备搜索的数据---");
                v13_3.append(v12_4);
                com.yunke.util.j.c(v10_7, v13_3.toString());
                v1_1.a = v11_3;
                v1_1.b = v0_18;
                v1_1.c = v4_13;
                v1_1.f = 1;
                String v10_9 = com.yunke.helper.script.util.WhatsAppUtil.a.a(v1_1);
                if (v10_9 != v3_0) {
                    v12_0 = v4_13;
                    v4_0 = v0_18;
                    v0_1 = v10_9;
                    v10_0 = v11_3;
                    if (!((Boolean) v0_1).booleanValue()) {
                        String v16_0 = v1_1;
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----进入搜索界面失败---");
                        v1_1 = v16_0;
                        v1_1.a = v10_0;
                        v1_1.b = v4_0;
                        v1_1.c = 0;
                        v1_1.f = 3;
                        if (com.yunke.helper.script.util.WhatsAppUtil.a.T(0, v1_1) == v3_0) {
                        }
                    } else {
                        int v15;
                        String v11_0 = v4_0.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_0, "taskEntity.taskKey");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_0, "removeAt");
                        String v13_0 = v4_0.getContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_0, "taskEntity.content");
                        int v14_0 = v4_0.getPicCount();
                        Object v0_9 = v4_0.getConditionContents();
                        if ((v0_9 != null) && (!v0_9.isEmpty())) {
                            v15 = 0;
                        } else {
                            v15 = 1;
                        }
                        v1_1.a = v10_0;
                        v1_1.b = v4_0;
                        v1_1.c = 0;
                        v1_1.f = 2;
                        String v16_1 = v1_1;
                        v0_1 = v10_0.b(v11_0, v12_0, v13_0, v14_0, v15, v16_1);
                        if (v0_1 != v3_0) {
                            v1_1 = v16_1;
                            Object v0_11 = ((String) v0_1);
                            String v11_2 = com.yunke.helper.script.Script.a.n();
                            com.yunke.common.net.entity.TaskEntity v12_2 = new StringBuilder();
                            v12_2.append("----当前发消息最终状态---");
                            v12_2.append(v0_11);
                            com.yunke.util.j.c(v11_2, v12_2.toString());
                        }
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_1 == 1) {
                boolean v4_3 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                String v10_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v11_3 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v12_0 = v4_3;
                v4_0 = v10_2;
            } else {
                if (v4_1 == 2) {
                    v4_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                    v10_0 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                        v10_0 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                        v0_18 = v4_0;
                        v11_3 = v10_0;
                        boolean v4_6 = v0_18.getConditionContents();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "taskEntity.conditionContents");
                        if ((!v4_6.isEmpty()) && (com.yunke.helper.script.Script.a.v())) {
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object d(com.yunke.common.net.entity.TaskEntity p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$c v0_2;
        if (!(p13 instanceof com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$c)) {
            v0_2 = new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$c(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$c) p13);
            Object v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$c) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$c) p13).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v2_2;
        String v13_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----准备开始回复私信---");
            v0_2.a = this;
            v0_2.b = p12;
            v0_2.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                v2_2 = this;
                String v13_7 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$d v9_2 = new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$d(0);
                v0_2.a = v2_2;
                v0_2.b = p12;
                v0_2.e = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v13_7, v9_2, v0_2) != v1_1) {
                    v0_2.a = v2_2;
                    v0_2.b = p12;
                    v0_2.e = 3;
                    if (com.yunke.helper.script.util.WhatsAppUtil.a.R(v0_2) != v1_1) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----当前已经到达WhatsApp，准备返回首页---");
                        v0_2.a = v2_2;
                        v0_2.b = p12;
                        v0_2.e = 4;
                        v13_2 = com.yunke.helper.script.util.WhatsAppUtil.a.T(1, v0_2);
                        if (v13_2 != v1_1) {
                            if (((Boolean) v13_2).booleanValue()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索好友，请勿操作");
                                String v13_1 = com.yunke.helper.script.Script.a.n();
                                String v4_1 = com.yunke.util.GsonUtils.a.d(p12);
                                StringBuilder v5_1 = new StringBuilder();
                                v5_1.append("---准备发送的数据---");
                                v5_1.append(v4_1);
                                com.yunke.util.j.c(v13_1, v5_1.toString());
                                v0_2.a = 0;
                                v0_2.b = 0;
                                v0_2.e = 5;
                                if (v2_2.c(p12, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return "返回首页失败";
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p12 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    p12 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                    v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 == 3) {
                        p12 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                        v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v2_0 == 4) {
                            p12 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                            v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_2);
                            }
                        }
                    }
                }
            }
        }
        return "";
    }

    public final Object e(String p2, int p3, int p4, String p5, boolean p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$updateAddStatus$2 v3_2;
        p8 = com.yunke.common.net.d.with();
        kotlin.Unit v2_1 = new com.yunke.common.net.request.TaskCompleteBody().setId(p3).newStatus(p4).userId(com.yunke.common.i.d().getUserId()).taskKey(p2);
        if (!p6) {
            v3_2 = 2;
        } else {
            v3_2 = 3;
        }
        p8.O0(v2_1.doStatus(v3_2).num(1).friendNickname(p7).remark(p5)).enqueue(new com.yunke.helper.script.whatsApp.WhatsAppMassMessagingScript$updateAddStatus$2());
        return kotlin.Unit.INSTANCE;
    }
}
