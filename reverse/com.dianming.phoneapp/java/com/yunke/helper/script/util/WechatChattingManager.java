package com.yunke.helper.script.util;
public final class WechatChattingManager {
    public static final com.yunke.helper.script.util.WechatChattingManager a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    public static final int c;

    static WechatChattingManager()
    {
        com.yunke.helper.script.util.WechatChattingManager.a = new com.yunke.helper.script.util.WechatChattingManager();
        com.yunke.helper.script.util.WechatChattingManager.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.util.WechatChattingManager.c = 8;
        return;
    }

    private WechatChattingManager()
    {
        return;
    }

    public static synthetic Object E(com.yunke.helper.script.util.WechatChattingManager p0, String p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.C(p1, p2, p3, p4);
    }

    public static synthetic Object G(com.yunke.helper.script.util.WechatChattingManager p6, String p7, String p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.F(p7, p8, p9, p10, p11);
    }

    public static synthetic Object J(com.yunke.helper.script.util.WechatChattingManager p6, com.yunke.repository.model.WeWorkSendChooseModel p7, int p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 2;
        }
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.I(p7, p8, p9, p10, p11);
    }

    public static synthetic Object L(com.yunke.helper.script.util.WechatChattingManager p6, com.yunke.repository.model.WeWorkSendChooseModel p7, int p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 2;
        }
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.K(p7, p8, p9, p10, p11);
    }

    private final Object M(String p21, String p22, boolean p23, int p24, kotlin.coroutines.Continuation p25)
    {
        String v1_1;
        if (!(p25 instanceof com.yunke.helper.script.util.WechatChattingManager$s)) {
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$s(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$s) p25);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$s) p25).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$s) p25).h = (v2_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v6_0 = v1_1;
        boolean v4_0;
        int v7_22;
        long v3_2;
        int v7_0;
        int v5_9;
        long v9_2;
        String v15_1;
        boolean v4_5;
        String v15_2;
        boolean v4_6;
        int v0_23;
        long v3_9;
        long v3_11;
        int v18_0;
        int v18_1;
        int v13_12;
        long v3_15;
        com.yunke.rpa.uni.UiObject v12_1;
        int v5_2;
        int v10_0;
        long v3_16;
        int v13_14;
        com.yunke.rpa.uni.UiObject v12_2;
        int v5_3;
        int v10_1;
        int v0_14;
        int v0_33;
        int v0_4 = v6_0.f;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                int v0_1 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.c(v0_1.n(), "--findRecyclerViewChild2----");
                v10_0 = v0_1.n();
                int v0_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                v6_0.a = p21;
                v6_0.b = p22;
                v6_0.c = v10_0;
                v6_0.d = p23;
                v6_0.e = p24;
                v6_0.h = 1;
                v0_4 = v0_3.l0(50, v6_0);
                if (v0_4 != v1_2) {
                    v15_1 = p21;
                    v3_2 = p24;
                    v12_1 = p22;
                    v9_2 = p23;
                    int v0_5;
                    if (v0_4 == 0) {
                        v0_5 = 0;
                    } else {
                        v0_5 = 1;
                    }
                    int v13_1 = new StringBuilder();
                    v13_1.append("--findRecyclerViewChild2----111--");
                    v13_1.append(v0_5);
                    com.yunke.util.j.c(v10_0, v13_1.toString());
                    v10_1 = com.yunke.helper.script.Script.a.n();
                    int v0_9 = com.yunke.rpa.api.By.a.q("android.widget.GridView");
                    v6_0.a = v15_1;
                    v6_0.b = v12_1;
                    v6_0.c = v10_1;
                    v6_0.d = v9_2;
                    v6_0.e = v3_2;
                    v6_0.h = 2;
                    v0_4 = v0_9.l0(50, v6_0);
                    if (v0_4 != v1_2) {
                        v15_2 = v12_1;
                        v12_2 = v15_1;
                        int v0_10;
                        if (v0_4 == 0) {
                            v0_10 = 0;
                        } else {
                            v0_10 = 1;
                        }
                        int v13_3 = new StringBuilder();
                        v13_3.append("--findRecyclerViewChild2----222--");
                        v13_3.append(v0_10);
                        com.yunke.util.j.c(v10_1, v13_3.toString());
                        int v0_13 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                        v6_0.a = v12_2;
                        v6_0.b = v15_2;
                        v6_0.c = 0;
                        v6_0.d = v9_2;
                        v6_0.e = v3_2;
                        v6_0.h = 3;
                        v0_4 = v0_13.l0(50, v6_0);
                        if (v0_4 != v1_2) {
                            v5_2 = v9_2;
                            v0_14 = ((com.yunke.rpa.uni.UiObject) v0_4);
                            if ((v0_14 != 0) && (v0_14.p() != 0)) {
                                v4_0 = v5_2;
                                long v9_7 = v3_2;
                                if (v0_14 == 0) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    long v3_5 = com.yunke.helper.script.Script.a.n();
                                    int v5_5 = v0_14.getChildCount();
                                    int v7_3 = new StringBuilder();
                                    v7_3.append("--recyclerView!=null----");
                                    v7_3.append(v5_5);
                                    com.yunke.util.j.c(v3_5, v7_3.toString());
                                    long v3_6 = v0_14.p();
                                    int v5_7 = 0;
                                    while (v5_7 < v3_6) {
                                        int v7_4 = com.yunke.helper.script.Script.a;
                                        int v8_3 = v7_4.n();
                                        int v10_7 = new StringBuilder();
                                        v10_7.append("--index----");
                                        v10_7.append(v5_7);
                                        com.yunke.util.j.c(v8_3, v10_7.toString());
                                        int v8_4 = v0_14.o(v5_7);
                                        if (v8_4 != 0) {
                                            int v8_5 = v8_4.N(com.yunke.rpa.api.By.a.q("TextView"));
                                            if (v8_5 != 0) {
                                                int v7_5 = v7_4.n();
                                                int v10_11 = v8_5.Q0();
                                                int v13_9 = new StringBuilder();
                                                v13_9.append("---findRecyclerViewChild---");
                                                v13_9.append(v10_11);
                                                com.yunke.util.j.c(v7_5, v13_9.toString());
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v12_2, v8_5.Q0())) && (!kotlin.text.StringsKt.startsWith$default(v12_2, v8_5.Q0(), 0, 2, 0))) {
                                                    if (((!android.text.TextUtils.isEmpty(v15_2)) && (kotlin.jvm.internal.Intrinsics.areEqual(v15_2, v8_5.Q0()))) || (kotlin.text.StringsKt.startsWith$default(v15_2, v8_5.Q0(), 0, 2, 0))) {
                                                        v6_0.a = v12_2;
                                                        v6_0.b = v8_5;
                                                        v6_0.d = v4_0;
                                                        v6_0.e = v9_7;
                                                        v6_0.h = 9;
                                                        long v3_10 = v8_5;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_10, v4_0, 0, v6_0, 2, 0) != v1_2) {
                                                            v5_9 = v3_10;
                                                            v3_11 = v9_7;
                                                            v0_23 = 1;
                                                            int v7_17 = v4_0;
                                                            if ((v3_11 == v0_23) || (v3_11 == 2)) {
                                                                v6_0.a = v5_9;
                                                                v13_12 = 0;
                                                                v6_0.b = 0;
                                                                v6_0.h = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                                                                    v3_9 = v5_9;
                                                                    v6_0.a = v13_12;
                                                                    v6_0.h = 11;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6_0, 3, 0) != v1_2) {
                                                                        v18_0 = 1;
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_0);
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                }
                                                            } else {
                                                                v6_0.a = 0;
                                                                v6_0.b = 0;
                                                                v6_0.h = 12;
                                                                int v0_30 = com.yunke.helper.script.util.WechatChattingManager.a.i0(0, 0, v12_2, v7_17, v6_0);
                                                                if (v0_30 != v1_2) {
                                                                    return v0_30;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    int v7_19 = v8_5;
                                                    v6_0.a = v12_2;
                                                    v6_0.b = v7_19;
                                                    v6_0.d = v4_0;
                                                    v6_0.e = v9_7;
                                                    v6_0.h = 5;
                                                    long v3_14 = v7_19;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_14, v4_0, 0, v6_0, 2, 0) != v1_2) {
                                                        v7_22 = v4_0;
                                                        v0_33 = 1;
                                                        v4_5 = v3_14;
                                                        v3_15 = v9_7;
                                                        if ((v3_15 == v0_33) || (v3_15 == 2)) {
                                                            v6_0.a = v4_5;
                                                            v13_14 = 0;
                                                            v6_0.b = 0;
                                                            v6_0.d = v7_22;
                                                            v6_0.h = 6;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                                                                v3_16 = v4_5;
                                                                v4_6 = v7_22;
                                                                v6_0.a = v13_14;
                                                                v6_0.h = 7;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_16, v4_6, 0, v6_0, 2, 0) != v1_2) {
                                                                    v18_1 = 1;
                                                                }
                                                            }
                                                        } else {
                                                            v6_0.a = 0;
                                                            v6_0.b = 0;
                                                            v6_0.h = 8;
                                                            int v0_40 = com.yunke.helper.script.util.WechatChattingManager.a.i0(0, 0, v12_2, v7_22, v6_0);
                                                            if (v0_40 != v1_2) {
                                                                return v0_40;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        int v18 = 1;
                                        v5_7++;
                                    }
                                    v6_0.a = 0;
                                    v6_0.b = 0;
                                    v6_0.h = 13;
                                    if (com.yunke.helper.script.util.WechatChattingManager.a.i(v4_0, v6_0) != v1_2) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        return v1_2;
                                    }
                                }
                            } else {
                                int v0_16 = com.yunke.rpa.api.By.a.q("android.widget.GridView");
                                v6_0.a = v12_2;
                                v6_0.b = v15_2;
                                v6_0.d = v5_2;
                                v6_0.e = v3_2;
                                v6_0.h = 4;
                                v0_4 = v0_16.l0(50, v6_0);
                                if (v0_4 != v1_2) {
                                    v4_0 = v5_2;
                                    v7_0 = v12_2;
                                    v5_3 = v15_2;
                                    long v9_4;
                                    v0_14 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                    int v8_1 = com.yunke.helper.script.Script.a.n();
                                    if (v0_14 == 0) {
                                        v9_4 = 0;
                                    } else {
                                        v9_4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_14.getChildCount());
                                    }
                                    int v10_3 = new StringBuilder();
                                    v10_3.append("--findRecyclerViewChild2----333--");
                                    v10_3.append(v9_4);
                                    com.yunke.util.j.c(v8_1, v10_3.toString());
                                    v15_2 = v5_3;
                                    v12_2 = v7_0;
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                v3_2 = v6_0.e;
                v9_2 = v6_0.d;
                v10_0 = ((String) v6_0.c);
                v12_1 = ((String) v6_0.b);
                v15_1 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v3_2 = v6_0.e;
                v9_2 = v6_0.d;
                v10_1 = ((String) v6_0.c);
                v15_2 = ((String) v6_0.b);
                v12_2 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v3_2 = v6_0.e;
                v5_2 = v6_0.d;
                v15_2 = ((String) v6_0.b);
                long v9_9 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v12_2 = v9_9;
                break;
            case 4:
                v3_2 = v6_0.e;
                v4_0 = v6_0.d;
                v5_3 = ((String) v6_0.b);
                v7_0 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v3_15 = v6_0.e;
                boolean v4_10 = v6_0.d;
                int v5_17 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v7_26 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v12_2 = v7_26;
                v0_33 = 1;
                v7_22 = v4_10;
                v4_5 = v5_17;
                break;
            case 6:
                long v3_18 = v6_0.d;
                boolean v4_9 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v4_6 = v3_18;
                v3_16 = v4_9;
                v13_14 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v18_1 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_4);
                return v0_4;
            case 9:
                v3_11 = v6_0.e;
                v4_0 = v6_0.d;
                v5_9 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v7_23 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v12_2 = v7_23;
                v0_23 = 1;
                break;
            case 10:
                v3_9 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v13_12 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v18_0 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_0);
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_4);
                return v0_4;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
    }

    static synthetic Object N(com.yunke.helper.script.util.WechatChattingManager p6, String p7, String p8, boolean p9, int p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.M(p7, p8, p9, p10, p11);
    }

    public static synthetic Object P(com.yunke.helper.script.util.WechatChattingManager p6, com.yunke.repository.model.WeWorkSendChooseModel p7, int p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 2;
        }
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.O(p7, p8, p9, p10, p11);
    }

    private final Object R(boolean p17, kotlin.coroutines.Continuation p18)
    {
        String v1_2;
        if (!(p18 instanceof com.yunke.helper.script.util.WechatChattingManager$u)) {
            v1_2 = new com.yunke.helper.script.util.WechatChattingManager$u(this, p18);
        } else {
            v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$u) p18);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$u) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$u) p18).d = (v2_2 - -2147483648);
            }
        }
        int v4_2;
        com.yunke.rpa.uni.UiObject v0_4;
        com.yunke.rpa.uni.UiObject v0_1 = v1_2.b;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_2.d;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.rpa.uni.UiObject v0_8 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1);
            v4_2 = p17;
            v1_2.a = p17;
            v1_2.d = 1;
            v0_1 = v0_8.l0(1500, v1_2);
            if (v0_1 != v3_0) {
                v0_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                if (v0_4 != null) {
                    if ((v0_4 == null) && (v4_2 != 0)) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "button == null----222");
                        v1_2.d = 4;
                        if (kotlinx.coroutines.DelayKt.delay(500, v1_2) != v3_0) {
                            com.yunke.rpa.uni.UiObject v0_21 = com.yunke.rpa.api.By.a.q("Button");
                            int v4_5 = com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "ID_INPUT_TEXT_SEND_KEYS");
                            com.yunke.rpa.uni.UiObject v0_22 = v0_21.V(v4_5);
                            v1_2.d = 5;
                            v0_1 = v0_22.l0(50, v1_2);
                            if (v0_1 != v3_0) {
                                v0_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            } else {
                                return v3_0;
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "button == null----111");
                    v1_2.a = v4_2;
                    v1_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(500, v1_2) != v3_0) {
                        com.yunke.rpa.uni.UiObject v0_15 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1);
                        v1_2.a = v4_2;
                        v1_2.d = 3;
                        v0_1 = v0_15.l0(50, v1_2);
                        if (v0_1 != v3_0) {
                            v0_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_2 = v1_2.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_1 == 2) {
                    v4_2 = v1_2.a;
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_1 == 3) {
                        v4_2 = v1_2.a;
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    } else {
                        if (v4_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v0_1);
                        } else {
                            if (v4_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_1);
                            }
                        }
                    }
                }
            }
        }
        return v0_4;
    }

    static synthetic Object S(com.yunke.helper.script.util.WechatChattingManager p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.R(p1, p2);
    }

    public static synthetic Object X(com.yunke.helper.script.util.WechatChattingManager p0, com.yunke.rpa.uni.UiObject p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.W(p1, p2, p3, p4);
    }

    private final Object Z(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.util.WechatChattingManager$y)) {
            v0_2 = new com.yunke.helper.script.util.WechatChattingManager$y(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatChattingManager$y) p11);
            Object v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$y) p11).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$y) p11).c = (v1_2 - -2147483648);
            }
        }
        String v11_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            String v11_3 = com.yunke.rpa.api.By.a.q("EditText");
            v0_2.c = 1;
            v11_1 = v11_3.l0(1000, v0_2);
            if (v11_1 != v1_1) {
                String v11_4 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v11_4 != null) {
                    long v2_2 = com.blankj.utilcode.util.g1.g();
                    String v11_6 = v11_4.l().bottom;
                    int v5_2 = ((v2_2 * 80) / 100);
                    if (v11_6 >= v5_2) {
                        v4 = 0;
                    }
                    com.yunke.helper.script.Script v6 = com.yunke.helper.script.Script.a;
                    String v7 = v6.n();
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append("键盘显示检查 - 屏幕高度: ");
                    v8_1.append(v2_2);
                    v8_1.append(", EditText底部: ");
                    v8_1.append(v11_6);
                    v8_1.append(", 阈值: ");
                    v8_1.append(v5_2);
                    v8_1.append(", 键盘显示: ");
                    v8_1.append(v4);
                    com.yunke.util.j.a(v7, v8_1.toString());
                    if (v4 == 0) {
                        com.yunke.util.j.a(v6.n(), "键盘未显示，无需关闭");
                    } else {
                        com.yunke.util.j.a(v6.n(), "检测到键盘显示，执行返回操作关闭键盘");
                        com.yunke.rpa.api.By.a.f();
                        v0_2.c = 2;
                        if (kotlinx.coroutines.DelayKt.delay(300, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object a(com.yunke.helper.script.util.WechatChattingManager p0, String p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.q(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.helper.script.util.WechatChattingManager p0, String p1, String p2, boolean p3, int p4, kotlin.coroutines.Continuation p5)
    {
        return p0.M(p1, p2, p3, p4, p5);
    }

    public static synthetic Object b0(com.yunke.helper.script.util.WechatChattingManager p0, String p1, Boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Boolean.FALSE;
        }
        return p0.a0(p1, p2, p3);
    }

    public static final synthetic Object c(com.yunke.helper.script.util.WechatChattingManager p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.R(p1, p2);
    }

    public static final synthetic Object d(com.yunke.helper.script.util.WechatChattingManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z(p1);
    }

    private final Object d0(boolean p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.util.WechatChattingManager$a0 v0_2;
        if (!(p10 instanceof com.yunke.helper.script.util.WechatChattingManager$a0)) {
            v0_2 = new com.yunke.helper.script.util.WechatChattingManager$a0(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatChattingManager$a0) p10);
            Object v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$a0) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$a0) p10).d = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v9_1;
        kotlin.Unit v9_9;
        String v10_2 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_2);
            if (p9 != null) {
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.util.WechatChattingManager.b);
            }
            kotlin.Unit v9_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            String v10_5 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "ID_CHAT_LIST");
            kotlin.Unit v9_8 = v9_7.V(v10_5);
            v0_2.a = this;
            v0_2.d = 1;
            v10_2 = v9_8.l0(100, v0_2);
            if (v10_2 != v1_1) {
                v9_9 = this;
                String v10_6 = ((com.yunke.rpa.uni.UiObject) v10_2);
                if (v10_6 == null) {
                    v9_1 = 0;
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--scrollButton--111");
                    v0_2.a = v9_9;
                    v0_2.d = 2;
                    v10_2 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(v10_6, com.yunke.helper.script.util.WechatChattingManager.b, v0_2);
                    if (v10_2 != v1_1) {
                        if (!((Boolean) v10_2).booleanValue()) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---已经到底部");
                            v9_1 = kotlin.Unit.INSTANCE;
                        } else {
                            v0_2.a = v9_9;
                            v0_2.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                                v0_2.a = v9_9;
                                v0_2.d = 4;
                                if (com.yunke.helper.script.util.WechatChattingManager.a.d0(0, v0_2) != v1_1) {
                                } else {
                                    return v1_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v9_9 = ((com.yunke.helper.script.util.WechatChattingManager) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_2);
            } else {
                if (v2_0 == 2) {
                    v9_9 = ((com.yunke.helper.script.util.WechatChattingManager) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_2);
                } else {
                    if (v2_0 == 3) {
                        v9_9 = ((com.yunke.helper.script.util.WechatChattingManager) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v10_2);
                        }
                    }
                }
            }
        }
        if (v9_1 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---没有找到聊天界面的列表--");
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object e(com.yunke.helper.script.util.WechatChattingManager p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.d0(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.script.util.WechatChattingManager p0, int p1, boolean p2, String p3, boolean p4, kotlin.coroutines.Continuation p5)
    {
        return p0.i0(p1, p2, p3, p4, p5);
    }

    public static synthetic Object f0(com.yunke.helper.script.util.WechatChattingManager p2, String p3, String p4, String p5, String p6, String p7, boolean p8, boolean p9, int p10, String p11, boolean p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p7 = "";
        }
        if ((p14 & 32) != 0) {
            p8 = 1;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = "";
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        return p2.e0(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public static final synthetic Object g(com.yunke.helper.script.util.WechatChattingManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static synthetic Object h0(com.yunke.helper.script.util.WechatChattingManager p6, com.yunke.repository.model.WeWorkSendChooseModel p7, int p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 2;
        }
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.g0(p7, p8, p9, p10, p11);
    }

    private final Object i0(int p18, boolean p19, String p20, boolean p21, kotlin.coroutines.Continuation p22)
    {
        Object v6_1;
        Object v1_0 = p18;
        int v2_3 = p19;
        boolean v3_1 = p20;
        boolean v4_2 = p21;
        if (!(p22 instanceof com.yunke.helper.script.util.WechatChattingManager$d0)) {
            v6_1 = new com.yunke.helper.script.util.WechatChattingManager$d0(this, p22);
        } else {
            v6_1 = ((com.yunke.helper.script.util.WechatChattingManager$d0) p22);
            com.yunke.rpa.uni.UiObject v7_0 = ((com.yunke.helper.script.util.WechatChattingManager$d0) p22).h;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$d0) p22).h = (v7_0 - -2147483648);
            }
        }
        boolean v10_1 = v6_1;
        boolean v3_0;
        int v2_0;
        com.yunke.rpa.uni.UiObject v7_1;
        boolean v4_0;
        com.yunke.rpa.uni.UiObject v5_4 = v10_1.f;
        Object v6_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v10_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v5_4);
                com.yunke.rpa.uni.UiObject v5_12 = com.yunke.helper.script.Script.a.n();
                com.yunke.rpa.uni.UiObject v7_10 = new StringBuilder();
                v7_10.append("当前重试次数：");
                v7_10.append(p18);
                com.yunke.util.j.c(v5_12, v7_10.toString());
                if (p18 >= 3) {
                    if (!p19) {
                        v10_1.h = 8;
                        Object v1_11 = this.q(p20, p21, v10_1);
                        if (v1_11 != v6_2) {
                            return v1_11;
                        } else {
                            return v6_2;
                        }
                    } else {
                        v10_1.h = 7;
                        if (this.i(p21, v10_1) != v6_2) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            return v6_2;
                        }
                    }
                } else {
                    v10_1.a = this;
                    v10_1.b = p20;
                    v10_1.c = p19;
                    v10_1.d = p21;
                    v10_1.e = p18;
                    v10_1.h = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v10_1) != v6_2) {
                        v7_1 = this;
                        com.yunke.rpa.uni.UiObject v5_3 = com.yunke.rpa.api.By.a.q("Button").n0("发送");
                        v10_1.a = v7_1;
                        v10_1.b = v3_1;
                        v10_1.c = v2_3;
                        v10_1.d = v4_2;
                        v10_1.e = v1_0;
                        v10_1.h = 2;
                        v5_4 = v5_3.l0(3000, v10_1);
                        if (v5_4 != v6_2) {
                            v3_0 = v2_3;
                            v2_0 = v4_2;
                            v4_0 = v3_1;
                            com.yunke.rpa.uni.UiObject v5_5 = ((com.yunke.rpa.uni.UiObject) v5_4);
                            if (v5_5 == null) {
                                com.yunke.rpa.uni.UiObject v5_8 = com.yunke.rpa.api.By.a.q("TextView").n0("发送");
                                v10_1.a = v7_1;
                                v10_1.b = v4_0;
                                v10_1.c = v3_0;
                                v10_1.d = v2_0;
                                v10_1.e = v1_0;
                                v10_1.h = 4;
                                v5_4 = v5_8.l0(50, v10_1);
                                if (v5_4 != v6_2) {
                                    int v8_3 = v2_0;
                                    int v9_2 = v3_0;
                                    com.yunke.rpa.uni.UiObject v5_9 = ((com.yunke.rpa.uni.UiObject) v5_4);
                                    if (v5_9 == null) {
                                        Object v1_1 = (v1_0 + 1);
                                        v10_1.a = 0;
                                        v10_1.b = 0;
                                        v10_1.h = 6;
                                        Object v1_2 = v7_1.i0(v1_1, v9_2, v4_0, v8_3, v10_1);
                                        if (v1_2 != v6_2) {
                                            return v1_2;
                                        } else {
                                            return v6_2;
                                        }
                                    } else {
                                        v10_1.a = 0;
                                        v10_1.b = 0;
                                        v10_1.h = 5;
                                        if (com.yunke.rpa.uni.UiObject.w(v5_9, v8_3, 0, v10_1, 2, 0) != v6_2) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                            return v6_2;
                                        }
                                    }
                                } else {
                                    return v6_2;
                                }
                            } else {
                                v10_1.a = 0;
                                v10_1.b = 0;
                                v10_1.h = 3;
                                if (com.yunke.rpa.uni.UiObject.w(v5_5, v2_0, 0, v10_1, 2, 0) != v6_2) {
                                } else {
                                    return v6_2;
                                }
                            }
                        } else {
                            return v6_2;
                        }
                    } else {
                        return v6_2;
                    }
                }
            case 1:
                v1_0 = v10_1.e;
                int v2_4 = v10_1.d;
                boolean v3_2 = v10_1.c;
                boolean v4_5 = ((String) v10_1.b);
                v7_1 = ((com.yunke.helper.script.util.WechatChattingManager) v10_1.a);
                kotlin.ResultKt.throwOnFailure(v5_4);
                v4_2 = v2_4;
                v2_3 = v3_2;
                v3_1 = v4_5;
                break;
            case 2:
                v1_0 = v10_1.e;
                v2_0 = v10_1.d;
                v3_0 = v10_1.c;
                v4_0 = ((String) v10_1.b);
                v7_1 = ((com.yunke.helper.script.util.WechatChattingManager) v10_1.a);
                kotlin.ResultKt.throwOnFailure(v5_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v5_4);
                break;
            case 4:
                v1_0 = v10_1.e;
                v2_0 = v10_1.d;
                v3_0 = v10_1.c;
                v4_0 = ((String) v10_1.b);
                v7_1 = ((com.yunke.helper.script.util.WechatChattingManager) v10_1.a);
                kotlin.ResultKt.throwOnFailure(v5_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v5_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 6:
                kotlin.ResultKt.throwOnFailure(v5_4);
                return v5_4;
            case 7:
                kotlin.ResultKt.throwOnFailure(v5_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 8:
                kotlin.ResultKt.throwOnFailure(v5_4);
                return v5_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static synthetic Object j(com.yunke.helper.script.util.WechatChattingManager p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        return p0.i(p1, p2);
    }

    static synthetic Object j0(com.yunke.helper.script.util.WechatChattingManager p6, int p7, boolean p8, String p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 1;
        }
        return p6.i0(p7, p8, p9, p10, p11);
    }

    public static synthetic Object l0(com.yunke.helper.script.util.WechatChattingManager p7, String p8, Boolean p9, boolean p10, boolean p11, com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 2) != 0) {
            p9 = Boolean.TRUE;
        }
        if ((p14 & 4) != 0) {
            p10 = 1;
        }
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        return p7.k0(p8, p9, p10, p11, p12, p13);
    }

    public static synthetic Object m(com.yunke.helper.script.util.WechatChattingManager p1, String p2, boolean p3, String p4, boolean p5, int p6, kotlin.coroutines.Continuation p7, int p8, Object p9)
    {
        if ((p8 & 2) != 0) {
            p3 = 1;
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = 1;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        return p1.l(p2, p3, p4, p5, p6, p7);
    }

    public static synthetic Object n0(com.yunke.helper.script.util.WechatChattingManager p6, String p7, com.yunke.repository.db.table.AggregateChatModel p8, Boolean p9, int p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = Boolean.TRUE;
        }
        if ((p12 & 8) != 0) {
            p10 = 2;
        }
        return p6.m0(p7, p8, p9, p10, p11);
    }

    public static synthetic Object p(com.yunke.helper.script.util.WechatChattingManager p6, int p7, int p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.o(p7, p8, p9, p10, p11);
    }

    private final Object p0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.util.WechatChattingManager$h0)) {
            v0_3 = new com.yunke.helper.script.util.WechatChattingManager$h0(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatChattingManager$h0) p8);
            Object v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$h0) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$h0) p8).e = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        int v4;
        kotlin.Unit v8_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v2_1 = 0;
            v4 = 4;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = v0_3.b;
                v4 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v8_1);
                v2_1++;
            }
        }
        if (v2_1 >= v4) {
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.rpa.api.By.a.N0();
            v0_3.a = v4;
            v0_3.b = v2_1;
            v0_3.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(1300, v0_3) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    private final Object q(String p17, boolean p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.util.WechatChattingManager$g)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$g(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$g) p19);
            Object v3_8 = ((com.yunke.helper.script.util.WechatChattingManager$g) p19).f;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$g) p19).f = (v3_8 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager v12_1;
        Boolean v4_0;
        int v7_0;
        Boolean v1_6;
        Boolean v4_4;
        String v6_1 = v2_1;
        Boolean v1_5 = v6_1.d;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_5 = v6_1.f;
        if (v3_5 == null) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            v6_1.a = this;
            v1_6 = p17;
            v6_1.b = p17;
            v6_1.c = p18;
            v6_1.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v6_1) != v2_3) {
                v4_4 = p18;
                v12_1 = this;
                int v8_2 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.TextView"), 0, 1, 0);
                if (v8_2 != 0) {
                    int v8_3 = v8_2.iterator();
                    while (v8_3.hasNext()) {
                        com.yunke.rpa.uni.UiObject v11_8 = ((com.yunke.rpa.uni.UiObject) v8_3.next());
                        String v13_1 = v11_8.Q0();
                        if (v13_1 != null) {
                            StringBuilder v15_1 = new StringBuilder();
                            v15_1.append("--clickFileText---");
                            v15_1.append(v13_1);
                            com.yunke.util.LogUtils.a.c(v15_1.toString());
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_6, v13_1)) || (kotlin.text.StringsKt.startsWith$default(v1_6, v13_1, 0, 2, 0))) {
                                v6_1.a = v1_6;
                                v6_1.b = 0;
                                v6_1.c = v4_4;
                                v6_1.f = 2;
                                if (com.yunke.rpa.uni.UiObject.w(v11_8, v4_4, 0, v6_1, 2, 0) != v2_3) {
                                    v7_0 = v4_4;
                                    v4_0 = v1_6;
                                    v6_1.a = 0;
                                    v6_1.f = 3;
                                    Boolean v1_1 = com.yunke.helper.script.util.WechatChattingManager.a.i0(0, 1, v4_0, v7_0, v6_1);
                                    if (v1_1 != v2_3) {
                                        return v1_1;
                                    } else {
                                        return v2_3;
                                    }
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            }
                        }
                    }
                }
                v6_1.a = 0;
                v6_1.b = 0;
                v6_1.f = 4;
                if (v12_1.i(v4_4, v6_1) == v2_3) {
                    return v2_3;
                }
            }
        } else {
            if (v3_5 == 1) {
                Object v3_7 = v6_1.c;
                com.yunke.rpa.uni.UiObject v11_3 = ((String) v6_1.b);
                v12_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_4 = v3_7;
                v1_6 = v11_3;
            } else {
                if (v3_5 == 2) {
                    Object v3_2 = v6_1.c;
                    v4_0 = ((String) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_5);
                    v7_0 = v3_2;
                } else {
                    if (v3_5 == 3) {
                        kotlin.ResultKt.throwOnFailure(v1_5);
                        return v1_5;
                    } else {
                        if (v3_5 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_5);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    static synthetic Object r(com.yunke.helper.script.util.WechatChattingManager p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.q(p1, p2, p3);
    }

    public static synthetic Object r0(com.yunke.helper.script.util.WechatChattingManager p0, String p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.q0(p1, p2, p3, p4);
    }

    public static synthetic Object t(com.yunke.helper.script.util.WechatChattingManager p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.s(p1, p2, p3);
    }

    public static synthetic Object x(com.yunke.helper.script.util.WechatChattingManager p0, String p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.w(p1, p2, p3, p4);
    }

    public final Object A(kotlin.coroutines.Continuation p5)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2;
        if (!(p5 instanceof com.yunke.helper.script.util.WechatChattingManager$l)) {
            v0_2 = new com.yunke.helper.script.util.WechatChattingManager$l(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatChattingManager$l) p5);
            Object v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$l) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$l) p5).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            com.yunke.rpa.uni.UiObject v5_4 = com.yunke.rpa.api.By.a.q("TextView").n0("图片和视频");
            v0_2.c = 1;
            v5_1 = v5_4.l0(2000, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.rpa.uni.UiObject v5_7 = ((com.yunke.rpa.uni.UiObject) v5_1);
        if (v5_7 != null) {
            return v5_7;
        } else {
            com.yunke.rpa.uni.UiObject v5_8 = com.yunke.rpa.api.By.a;
            android.view.accessibility.AccessibilityNodeInfo v0_6 = v5_8.y(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TITLE));
            if (v0_6 != null) {
                return v0_6;
            } else {
                return v5_8.y(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT));
            }
        }
    }

    public final com.yunke.rpa.uni.UiObject B()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        android.view.accessibility.AccessibilityNodeInfo v1_3 = v0_0.q("TextView").n0("图片和视频").P(2000);
        if (v1_3 == null) {
            v1_3 = v0_0.y(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TITLE));
            if (v1_3 == null) {
                return v0_0.y(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT));
            }
        }
        return v1_3;
    }

    public final Object C(String p23, boolean p24, boolean p25, kotlin.coroutines.Continuation p26)
    {
        Object v2_1;
        if (!(p26 instanceof com.yunke.helper.script.util.WechatChattingManager$n)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$n(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$n) p26);
            com.yunke.helper.script.util.WechatChattingManager v3_2 = ((com.yunke.helper.script.util.WechatChattingManager$n) p26).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$n) p26).f = (v3_2 - -2147483648);
            }
        }
        int v7_0 = v2_1;
        int v8_3;
        int v0_1;
        Object v1_1;
        int v6_6;
        int v5_0;
        int v4_14;
        int v0_8;
        int v5_20;
        int v20;
        int v5_21;
        Object v13_0;
        int v4_1;
        int v7_3;
        String v15_1;
        int v5_26;
        int v8_0;
        int v4_6;
        Object v1_19;
        int v0_3;
        int v6_0;
        int v0_5;
        Object v1_6 = v7_0.d;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                if ((p23 != null) && (p23.length() != 0)) {
                    int v4_8 = new kotlin.jvm.internal.Ref$ObjectRef();
                    Object v1_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v7_0.a = p23;
                    v7_0.b = v4_8;
                    v7_0.c = p24;
                    v7_0.f = 1;
                    v1_6 = v1_5.l0(1000, v7_0);
                    if (v1_6 != v2_2) {
                        v15_1 = p23;
                        v0_3 = v4_8;
                        v4_6 = 10;
                        v6_0 = p24;
                        Object v1_7 = ((com.yunke.rpa.uni.UiObject) v1_6);
                        if (v1_7 == null) {
                            v13_0 = v4_6;
                            v1_1 = "android.widget.EditText";
                            v20 = "android.widget.TextView";
                            v8_0 = v7_0;
                            v4_1 = v0_3;
                            v0_1 = v6_0;
                            int v5_7 = com.yunke.rpa.api.By.a.q(v1_1).w0(1);
                            v8_0.a = v15_1;
                            v8_0.b = v4_1;
                            v8_0.c = v0_1;
                            v8_0.f = 4;
                            v5_0 = v5_7.l0(1000, v8_0);
                            if (v5_0 != v2_2) {
                                int v6_2 = v0_1;
                                int v0_4 = v4_1;
                                int v4_13 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                if (v4_13 == 0) {
                                    v4_14 = v0_4;
                                    v0_5 = v6_2;
                                    int v5_15;
                                    if (v15_1.length() <= v13_0) {
                                        v5_15 = 0;
                                    } else {
                                        v5_15 = 1;
                                    }
                                    if (v5_15 != 0) {
                                        v15_1 = v15_1.substring(0, v13_0);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "this as java.lang.String…ing(startIndex, endIndex)");
                                    }
                                    if (v5_15 == 0) {
                                        v6_6 = v20;
                                        v7_3 = 0;
                                        int v5_19 = com.yunke.rpa.api.By.a.q(v6_6).n0(v15_1).w0(1);
                                        v8_0.a = v4_14;
                                        v8_0.b = 0;
                                        v8_0.c = v0_5;
                                        v8_0.f = 8;
                                        v5_20 = v5_19.l0(2000, v8_0);
                                        if (v5_20 != v2_2) {
                                            v5_21 = ((com.yunke.rpa.uni.UiObject) v5_20);
                                            int v10_3 = v4_14;
                                            int v4_16 = v5_21;
                                            if (v4_16 != 0) {
                                                if (v0_5 == 0) {
                                                    v8_0.a = v10_3;
                                                    v8_0.f = 13;
                                                    int v7_4 = v8_0;
                                                    v8_3 = v7_4;
                                                    if (com.yunke.rpa.uni.UiObject.B(v4_16, 0, 0, v7_4, 2, 0) == v2_2) {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    v8_0.a = v10_3;
                                                    v8_0.f = 12;
                                                    int v7_5 = v8_0;
                                                    v8_3 = v7_5;
                                                    if (com.yunke.rpa.uni.UiObject.w(v4_16, 0, 0, v7_5, 3, 0) == v2_2) {
                                                        return v2_2;
                                                    }
                                                }
                                                v0_8 = v10_3;
                                                v8_3.a = v0_8;
                                                v8_3.f = 14;
                                                if (kotlinx.coroutines.DelayKt.delay(3000, v8_3) != v2_2) {
                                                    Object v1_9 = com.yunke.rpa.api.By.a.q(v1_1).w0(1);
                                                    v8_3.a = v0_8;
                                                    v8_3.f = 15;
                                                    v1_6 = v1_9.l0(1000, v8_3);
                                                    if (v1_6 != v2_2) {
                                                        Object v1_10 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                        if (v1_10 == null) {
                                                        } else {
                                                            v0_8.element = String.valueOf(v1_10.getText());
                                                            v8_3.a = v0_8;
                                                            v8_3.f = 16;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v8_3) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                Object v1_18 = com.yunke.rpa.api.By.a.q(v6_6).n0("选择提醒的人").w0(1);
                                                v8_0.a = v7_3;
                                                v8_0.c = v0_5;
                                                v8_0.f = 9;
                                                v1_6 = v1_18.l0(1000, v8_0);
                                                if (v1_6 != v2_2) {
                                                    v1_19 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                    if (v1_19 != null) {
                                                        if (v1_19 == null) {
                                                            return v7_3;
                                                        } else {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v0_5, 0, 2, v7_3);
                                                            v8_0.f = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(3000, v8_0) != v2_2) {
                                                                return v7_3;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        Object v1_23 = com.yunke.rpa.api.By.a.q(v6_6).n0("多选").w0(1);
                                                        v8_0.c = v0_5;
                                                        v8_0.f = v13_0;
                                                        v1_6 = v1_23.l0(500, v8_0);
                                                        if (v1_6 != v2_2) {
                                                            v1_19 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        v6_6 = v20;
                                        int v5_25 = com.yunke.rpa.api.By.a.q(v6_6).r0(v15_1).w0(1);
                                        v8_0.a = v4_14;
                                        v7_3 = 0;
                                        v8_0.b = 0;
                                        v8_0.c = v0_5;
                                        v8_0.f = 7;
                                        v5_26 = v5_25.l0(2000, v8_0);
                                        if (v5_26 != v2_2) {
                                            v5_21 = ((com.yunke.rpa.uni.UiObject) v5_26);
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    v8_0.a = v15_1;
                                    v8_0.b = v0_4;
                                    v8_0.c = v6_2;
                                    v8_0.f = 5;
                                    int v5_10 = v15_1;
                                    if (com.yunke.rpa.uni.UiObject.P0(v4_13, v5_10, v6_2, 0, v8_0, 4, 0) != v2_2) {
                                        v4_14 = v0_4;
                                        v15_1 = v5_10;
                                        v0_5 = v6_2;
                                        v8_0.a = v15_1;
                                        v8_0.b = v4_14;
                                        v8_0.c = v0_5;
                                        v8_0.f = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(3500, v8_0) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            v7_0.a = v15_1;
                            v7_0.b = v0_3;
                            v7_0.c = v6_0;
                            v7_0.f = 2;
                            v8_0 = v7_0;
                            v13_0 = v4_6;
                            v20 = "android.widget.TextView";
                            v1_1 = "android.widget.EditText";
                            if (com.yunke.rpa.uni.UiObject.P0(v1_7, "@", v6_0, 0, v8_0, 4, 0) != v2_2) {
                                v4_1 = v0_3;
                                v0_1 = v6_0;
                                v8_0.a = v15_1;
                                v8_0.b = v4_1;
                                v8_0.c = v0_1;
                                v8_0.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(5000, v8_0) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return 0;
                }
            case 1:
                int v0_2 = v7_0.c;
                int v4_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v15_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v6_0 = v0_2;
                v0_3 = v4_5;
                v4_6 = 10;
                break;
            case 2:
                v0_1 = v7_0.c;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v15_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v20 = "android.widget.TextView";
                v8_0 = v7_0;
                break;
            case 3:
                v0_1 = v7_0.c;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v15_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v20 = "android.widget.TextView";
                v8_0 = v7_0;
                break;
            case 4:
                v0_1 = v7_0.c;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v15_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_0 = v1_6;
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v20 = "android.widget.TextView";
                v8_0 = v7_0;
                break;
            case 5:
                v0_5 = v7_0.c;
                v4_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v15_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v20 = "android.widget.TextView";
                v8_0 = v7_0;
                break;
            case 6:
                v0_5 = v7_0.c;
                v4_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v15_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v20 = "android.widget.TextView";
                v8_0 = v7_0;
                break;
            case 7:
                v0_5 = v7_0.c;
                v4_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_26 = v1_6;
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v6_6 = "android.widget.TextView";
                v8_0 = v7_0;
                v7_3 = 0;
                break;
            case 8:
                v0_5 = v7_0.c;
                v4_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_20 = v1_6;
                v13_0 = 10;
                v1_1 = "android.widget.EditText";
                v6_6 = "android.widget.TextView";
                v8_0 = v7_0;
                v7_3 = 0;
                break;
            case 9:
                v0_5 = v7_0.c;
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = 10;
                v8_0 = v7_0;
                v6_6 = "android.widget.TextView";
                v7_3 = 0;
                break;
            case 10:
                v0_5 = v7_0.c;
                kotlin.ResultKt.throwOnFailure(v1_6);
                v8_0 = v7_0;
                v7_3 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v7_3 = 0;
                return v7_3;
            case 12:
            case 13:
                v0_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = "android.widget.EditText";
                v8_3 = v7_0;
                break;
            case 14:
                v0_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = "android.widget.EditText";
                v8_3 = v7_0;
                break;
            case 15:
                v0_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v8_3 = v7_0;
                break;
            case 16:
                v0_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_8.element;
    }

    public final Object D(java.util.List p24, kotlin.coroutines.Continuation p25)
    {
        com.yunke.helper.script.util.WechatChattingManager v2_0;
        kotlin.jvm.internal.Ref$ObjectRef v1_1;
        if (!(p25 instanceof com.yunke.helper.script.util.WechatChattingManager$m)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$m(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$m) p25);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$m) p25).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$m) p25).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v12_2;
        Object v0_4;
        Object v14_2;
        com.yunke.helper.script.util.WechatChattingManager v15_1;
        long v5_9;
        kotlin.jvm.internal.Ref$ObjectRef v13_1;
        long v4_3;
        kotlin.jvm.internal.Ref$ObjectRef v13_2;
        kotlin.jvm.internal.Ref$ObjectRef v1_2;
        long v4_4;
        int v12_1;
        Object v14_1;
        Object v0_6 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v8_5 = 1000;
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_6);
                if ((p24 != null) && (!p24.isEmpty())) {
                    Object v0_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v0_3.element = new java.util.ArrayList();
                    v14_2 = v2_0;
                    v13_2 = 0;
                    v12_1 = p24.size();
                    v4_3 = v1_1;
                    v1_2 = v0_3;
                    v0_4 = p24;
                    if (v13_2 >= v12_1) {
                        return v1_2.element;
                    } else {
                        com.yunke.helper.script.util.WechatChattingManager v15_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v4_3.a = v14_2;
                        v4_3.b = v0_4;
                        v4_3.c = v1_2;
                        v4_3.d = v13_2;
                        v4_3.e = v12_1;
                        v4_3.h = 1;
                        com.yunke.helper.script.util.WechatChattingManager v15_5 = v15_4.l0(v8_5, v4_3);
                        if (v15_5 != v3_0) {
                            v14_1 = v0_4;
                            v0_6 = v15_5;
                            v15_1 = v14_2;
                            v13_1 = v1_2;
                            v1_1 = v4_3;
                            v4_4 = v12_1;
                            v12_2 = v13_2;
                            Object v0_7 = ((com.yunke.rpa.uni.UiObject) v0_6);
                            if (v0_7 == null) {
                                Object v0_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                                long v8_4 = ((com.yunke.repository.model.WeWorkSendFriendModel) v14_1.get(v12_2)).getSendName();
                                String v9_2 = ((com.yunke.repository.model.WeWorkSendFriendModel) v14_1.get(v12_2)).getSendGrow();
                                long v5_1 = new StringBuilder();
                                v5_1.append(v8_4);
                                v5_1.append("@");
                                v5_1.append(v9_2);
                                Object v0_13 = v0_11.n0(v5_1.toString()).w0(1);
                                v1_1.a = v15_1;
                                v1_1.b = v14_1;
                                v1_1.c = v13_1;
                                v1_1.d = v12_2;
                                v1_1.e = v4_4;
                                v1_1.h = 3;
                                v0_6 = v0_13.l0(2000, v1_1);
                                if (v0_6 != v3_0) {
                                    com.yunke.rpa.uni.UiObject v16_1 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                    if (v16_1 != null) {
                                        v1_1.a = v15_1;
                                        v1_1.b = v14_1;
                                        v1_1.c = v13_1;
                                        v1_1.d = v12_2;
                                        v1_1.e = v4_4;
                                        v1_1.h = 6;
                                        kotlin.jvm.internal.Ref$ObjectRef v19 = v1_1;
                                        if (com.yunke.rpa.uni.UiObject.w(v16_1, 0, 0, v19, 3, 0) != v3_0) {
                                            v1_1 = v19;
                                            v1_1.a = v15_1;
                                            v1_1.b = v14_1;
                                            v1_1.c = v13_1;
                                            v1_1.d = v12_2;
                                            v1_1.e = v4_4;
                                            v1_1.h = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                Object v0_20 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                v1_1.a = v15_1;
                                                v1_1.b = v14_1;
                                                v1_1.c = v13_1;
                                                v1_1.d = v12_2;
                                                v1_1.e = v4_4;
                                                v1_1.h = 8;
                                                v8_5 = 1000;
                                                v0_6 = v0_20.l0(1000, v1_1);
                                                if (v0_6 != v3_0) {
                                                    Object v0_21 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                                    if (v0_21 == null) {
                                                        v5_9 = v4_4;
                                                        v0_4 = v14_1;
                                                        v14_2 = v15_1;
                                                        v4_3 = v1_1;
                                                        v1_2 = v13_1;
                                                        v13_2 = (v12_2 + 1);
                                                        v12_1 = v5_9;
                                                    } else {
                                                        ((java.util.List) v13_1.element).add(String.valueOf(v0_21.getText()));
                                                        v1_1.a = v15_1;
                                                        v1_1.b = v14_1;
                                                        v1_1.c = v13_1;
                                                        v1_1.d = v12_2;
                                                        v1_1.e = v4_4;
                                                        v1_1.h = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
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
                                        Object v0_29 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("@").w0(1);
                                        v1_1.a = v15_1;
                                        v1_1.b = v14_1;
                                        v1_1.c = v13_1;
                                        v1_1.d = v12_2;
                                        v1_1.e = v4_4;
                                        v1_1.h = 4;
                                        v0_6 = v0_29.l0(1000, v1_1);
                                        if (v0_6 != v3_0) {
                                            if (((com.yunke.rpa.uni.UiObject) v0_6) != null) {
                                                v5_9 = v4_4;
                                                v0_4 = v14_1;
                                                v14_2 = v15_1;
                                                v8_5 = 1000;
                                            } else {
                                                com.yunke.rpa.api.By.a.f();
                                                v1_1.a = v15_1;
                                                v1_1.b = v14_1;
                                                v1_1.c = v13_1;
                                                v1_1.d = v12_2;
                                                v1_1.e = v4_4;
                                                v1_1.h = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                v0_7.J0("@");
                                v1_1.a = v15_1;
                                v1_1.b = v14_1;
                                v1_1.c = v13_1;
                                v1_1.d = v12_2;
                                v1_1.e = v4_4;
                                v1_1.h = 2;
                                if (kotlinx.coroutines.DelayKt.delay(4000, v1_1) != v3_0) {
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                    return 0;
                }
            case 1:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 2:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 3:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 4:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 5:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 6:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 7:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 8:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 9:
                v4_4 = v1_1.e;
                v12_2 = v1_1.d;
                v13_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object F(String p22, String p23, boolean p24, boolean p25, kotlin.coroutines.Continuation p26)
    {
        Object v2_1;
        if (!(p26 instanceof com.yunke.helper.script.util.WechatChattingManager$o)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$o(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$o) p26);
            com.yunke.helper.script.util.WechatChattingManager v3_2 = ((com.yunke.helper.script.util.WechatChattingManager$o) p26).g;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$o) p26).g = (v3_2 - -2147483648);
            }
        }
        int v7_0 = v2_1;
        int v8_3;
        int v0_1;
        int v10_10;
        int v15_0;
        int v6_3;
        String v4_8;
        int v0_3;
        int v0_4;
        com.yunke.rpa.api.By v1_1;
        String v4_11;
        int v0_5;
        int v0_7;
        String v12_1;
        int v0_8;
        String v4_15;
        int v10_0;
        StringBuilder v5_0;
        String v12_6;
        StringBuilder v5_19;
        String v4_1;
        int v10_5;
        int v8_0;
        String v4_23;
        com.yunke.helper.script.util.WechatChattingManager$o v13_1;
        int v6_0;
        String v4_24;
        int v10_9;
        com.yunke.rpa.api.By v1_6 = v7_0.e;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                if ((p22 != null) && (p22.length() != 0)) {
                    v4_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                    com.yunke.rpa.api.By v1_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v7_0.a = p22;
                    v7_0.b = p23;
                    v7_0.c = v4_1;
                    v7_0.d = p24;
                    v7_0.g = 1;
                    v1_6 = v1_5.l0(1000, v7_0);
                    if (v1_6 != v2_2) {
                        v12_1 = p22;
                        v0_3 = p23;
                        v10_5 = "android.widget.EditText";
                        v6_0 = p24;
                        com.yunke.rpa.api.By v1_7 = ((com.yunke.rpa.uni.UiObject) v1_6);
                        if (v1_7 == null) {
                            v1_1 = "android.widget.TextView";
                            v13_1 = 1000;
                            v15_0 = v10_5;
                            v8_0 = v7_0;
                            v10_0 = v0_3;
                            v0_1 = v6_0;
                            StringBuilder v5_8 = com.yunke.rpa.api.By.a.q(v15_0).w0(1);
                            v8_0.a = v12_1;
                            v8_0.b = v10_0;
                            v8_0.c = v4_1;
                            v8_0.d = v0_1;
                            v8_0.g = 4;
                            v5_0 = v5_8.l0(v13_1, v8_0);
                            if (v5_0 != v2_2) {
                                v6_3 = v0_1;
                                v0_4 = v4_1;
                                v4_8 = v12_1;
                                v12_6 = v10_0;
                                StringBuilder v5_9 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                if (v5_9 == null) {
                                    if ((v12_6 != null) && (v12_6.length() != 0)) {
                                        StringBuilder v5_16 = new StringBuilder();
                                        v5_16.append(v4_8);
                                        v5_16.append("@");
                                        v5_16.append(v12_6);
                                        v4_8 = v5_16.toString();
                                    }
                                    String v4_14 = com.yunke.rpa.api.By.a.q(v1_1).n0(v4_8).w0(1);
                                    v8_0.a = v0_4;
                                    v5_19 = 0;
                                    v8_0.b = 0;
                                    v8_0.c = 0;
                                    v8_0.d = v6_3;
                                    v8_0.g = 7;
                                    v4_15 = v4_14.l0(2000, v8_0);
                                    if (v4_15 != v2_2) {
                                        v10_10 = v0_4;
                                        v0_8 = v6_3;
                                        String v4_16 = ((com.yunke.rpa.uni.UiObject) v4_15);
                                        if (v4_16 != null) {
                                            if (v0_8 == 0) {
                                                v8_0.a = v10_10;
                                                v8_0.g = 12;
                                                int v7_5 = v8_0;
                                                v8_3 = v7_5;
                                                if (com.yunke.rpa.uni.UiObject.B(v4_16, 0, 0, v7_5, 2, 0) == v2_2) {
                                                    return v2_2;
                                                }
                                            } else {
                                                v8_0.a = v10_10;
                                                v8_0.g = 11;
                                                int v7_6 = v8_0;
                                                v8_3 = v7_6;
                                                if (com.yunke.rpa.uni.UiObject.w(v4_16, 0, 0, v7_6, 3, 0) == v2_2) {
                                                    return v2_2;
                                                }
                                            }
                                            v0_7 = v10_10;
                                            v8_3.a = v0_7;
                                            v8_3.g = 13;
                                            if (kotlinx.coroutines.DelayKt.delay(3000, v8_3) != v2_2) {
                                                com.yunke.rpa.api.By v1_12 = com.yunke.rpa.api.By.a.q(v15_0).w0(1);
                                                v8_3.a = v0_7;
                                                v8_3.g = 14;
                                                v1_6 = v1_12.l0(v13_1, v8_3);
                                                if (v1_6 != v2_2) {
                                                    com.yunke.rpa.api.By v1_13 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                    if (v1_13 == null) {
                                                    } else {
                                                        v0_7.element = String.valueOf(v1_13.getText());
                                                        v8_3.a = v0_7;
                                                        v8_3.g = 15;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v8_3) != v2_2) {
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            String v4_22 = com.yunke.rpa.api.By.a.q(v1_1).n0("选择提醒的人").w0(1);
                                            v8_0.a = v5_19;
                                            v8_0.d = v0_8;
                                            v8_0.g = 8;
                                            v4_23 = v4_22.l0(v13_1, v8_0);
                                            if (v4_23 != v2_2) {
                                                v4_24 = ((com.yunke.rpa.uni.UiObject) v4_23);
                                                if (v4_24 != null) {
                                                    if (v4_24 == null) {
                                                        return v5_19;
                                                    } else {
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v0_8, 0, 2, v5_19);
                                                        v8_0.g = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v8_0) != v2_2) {
                                                            return v5_19;
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By v1_20 = com.yunke.rpa.api.By.a.q(v1_1).n0("多选").w0(1);
                                                    v8_0.d = v0_8;
                                                    v8_0.g = 9;
                                                    v1_6 = v1_20.l0(500, v8_0);
                                                    if (v1_6 != v2_2) {
                                                        v4_24 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v8_0.a = v4_8;
                                    v8_0.b = v12_6;
                                    v8_0.c = v0_4;
                                    v8_0.d = v6_3;
                                    v8_0.g = 5;
                                    StringBuilder v5_10 = v4_8;
                                    if (com.yunke.rpa.uni.UiObject.P0(v5_9, v5_10, v6_3, 0, v8_0, 4, 0) != v2_2) {
                                        v4_11 = v0_4;
                                        v10_9 = v5_10;
                                        v0_5 = v6_3;
                                        v8_0.a = v10_9;
                                        v8_0.b = v12_6;
                                        v8_0.c = v4_11;
                                        v8_0.d = v0_5;
                                        v8_0.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(3500, v8_0) != v2_2) {
                                            v6_3 = v0_5;
                                            v0_4 = v4_11;
                                            v4_8 = v10_9;
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            v7_0.a = v12_1;
                            v7_0.b = v0_3;
                            v7_0.c = v4_1;
                            v7_0.d = v6_0;
                            v7_0.g = 2;
                            v8_0 = v7_0;
                            v13_1 = 1000;
                            v15_0 = v10_5;
                            v1_1 = "android.widget.TextView";
                            if (com.yunke.rpa.uni.UiObject.P0(v1_7, "@", v6_0, 0, v8_0, 4, 0) != v2_2) {
                                v10_0 = v0_3;
                                v0_1 = v6_0;
                                v8_0.a = v12_1;
                                v8_0.b = v10_0;
                                v8_0.c = v4_1;
                                v8_0.d = v0_1;
                                v8_0.g = 3;
                                if (kotlinx.coroutines.DelayKt.delay(5000, v8_0) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return 0;
                }
            case 1:
                int v0_2 = v7_0.d;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                int v10_4 = ((String) v7_0.b);
                v12_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v6_0 = v0_2;
                v0_3 = v10_4;
                v10_5 = "android.widget.EditText";
                break;
            case 2:
                v0_1 = v7_0.d;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                v10_0 = ((String) v7_0.b);
                v12_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = "android.widget.TextView";
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_0 = v7_0;
                break;
            case 3:
                v0_1 = v7_0.d;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                v10_0 = ((String) v7_0.b);
                v12_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = "android.widget.TextView";
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_0 = v7_0;
                break;
            case 4:
                v0_1 = v7_0.d;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                v10_0 = ((String) v7_0.b);
                v12_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_0 = v1_6;
                v1_1 = "android.widget.TextView";
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_0 = v7_0;
                break;
            case 5:
                v0_5 = v7_0.d;
                v4_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                int v10_13 = ((String) v7_0.b);
                String v12_9 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v12_6 = v10_13;
                v10_9 = v12_9;
                v1_1 = "android.widget.TextView";
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_0 = v7_0;
                break;
            case 6:
                v0_5 = v7_0.d;
                v4_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                v12_6 = ((String) v7_0.b);
                v10_9 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = "android.widget.TextView";
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_0 = v7_0;
                break;
            case 7:
                v0_8 = v7_0.d;
                String v4_31 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v10_10 = v4_31;
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v4_15 = v1_6;
                v1_1 = "android.widget.TextView";
                v8_0 = v7_0;
                v5_19 = 0;
                break;
            case 8:
                v0_8 = v7_0.d;
                kotlin.ResultKt.throwOnFailure(v1_6);
                v4_23 = v1_6;
                v1_1 = "android.widget.TextView";
                v8_0 = v7_0;
                v5_19 = 0;
                break;
            case 9:
                v0_8 = v7_0.d;
                kotlin.ResultKt.throwOnFailure(v1_6);
                v8_0 = v7_0;
                v5_19 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_19 = 0;
                return v5_19;
            case 11:
            case 12:
                v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_3 = v7_0;
                break;
            case 13:
                v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                v13_1 = 1000;
                v8_3 = v7_0;
                break;
            case 14:
                v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v8_3 = v7_0;
                break;
            case 15:
                v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_7.element;
    }

    public final Object H(String p19, String p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.util.WechatChattingManager$p)) {
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$p(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$p) p21);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$p) p21).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$p) p21).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$p v6 = v1_1;
        int v4_15;
        int v3_7;
        int v5_4;
        int v4_20;
        int v5_0;
        int v7_2;
        int v3_4;
        int v4_13;
        int v4_4;
        int v3_10;
        Object v0_3;
        int v5_12;
        Object v0_4 = v6.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                Object v0_14 = com.yunke.rpa.api.By.a;
                int v3_23 = v0_14.q("android.widget.ListView").w0(1).P(1000);
                if ((v3_23 == 0) || (com.yunke.rpa.uni.BySelector.G(v0_14.n(0, 0, com.blankj.utilcode.util.g1.d(), v3_23.l().top).m("TextView").w0(1), 0, 1, 0) == null)) {
                } else {
                    Object v0_2 = v0_14.X("com.tencent.wework:id/n8v").w0(1).P(1000);
                    if (v0_2 == null) {
                        v5_0 = v0_2;
                        v0_3 = 1;
                        com.yunke.helper.accessibility.n.S0(((float) (v3_23.l().right - 5)), ((float) (v3_23.l().top - 5)));
                        v3_4 = p19;
                        v4_4 = p20;
                        int v5_5;
                        int v7_4 = com.yunke.helper.script.Script.a.n();
                        if (v5_0 == 0) {
                            v5_5 = 0;
                        } else {
                            v5_5 = v0_3;
                        }
                        int v8_3 = new StringBuilder();
                        v8_3.append("点击更多按钮");
                        v8_3.append(v5_5);
                        com.yunke.util.j.a(v7_4, v8_3.toString());
                        int v5_7 = com.yunke.rpa.api.By.a;
                        v5_7.P0(1000);
                        int v5_10 = v5_7.R0("查找聊天记录").w0(v0_3).P(1000);
                        if (v5_10 == 0) {
                        } else {
                            v6.a = v3_4;
                            v6.b = v4_4;
                            v6.c = 0;
                            v6.f = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v5_10, 0, 0, v6, 3, 0) != v1_2) {
                                v3_10 = v4_4;
                                v5_12 = v3_4;
                                v6.a = v5_12;
                                v6.b = v3_10;
                                v6.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                    int v4_12 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v0_3);
                                    v6.a = v5_12;
                                    v6.b = v3_10;
                                    v6.f = 4;
                                    v4_13 = v4_12.l0(1000, v6);
                                    if (v4_13 != v1_2) {
                                        int v4_14 = ((com.yunke.rpa.uni.UiObject) v4_13);
                                        if (v4_14 == 0) {
                                            v4_15 = 0;
                                            if (v4_15 != 0) {
                                                int v4_19 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v0_3);
                                                v6.a = v5_12;
                                                v6.b = v3_10;
                                                v6.f = 6;
                                                v4_20 = v4_19.l0(1000, v6);
                                                if (v4_20 != v1_2) {
                                                    int v4_21 = ((com.yunke.rpa.uni.UiObject) v4_20);
                                                    if (v4_21 != 0) {
                                                        int v7_14 = v4_21.p();
                                                        int v12_3 = 0;
                                                        while (v12_3 < v7_14) {
                                                            int v8_6 = v4_21.o(v12_3);
                                                            if (v8_6 != 0) {
                                                                com.yunke.rpa.uni.UiObject v11_1 = com.yunke.rpa.api.By.a;
                                                                com.yunke.rpa.uni.UiObject v14_3 = v8_6.N(v11_1.q("android.widget.TextView").n0(v3_10).w0(v0_3));
                                                                com.yunke.rpa.uni.UiObject v11_5 = v8_6.N(v11_1.q("android.widget.TextView").r0(v5_12).w0(v0_3));
                                                                if ((v14_3 != null) && (v11_5 != null)) {
                                                                    v6.a = 0;
                                                                    v6.b = 0;
                                                                    v6.f = 7;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v8_6, 0, 0, v6, 3, 0) != v1_2) {
                                                                        v6.f = 8;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了引用内容");
                                                                            return "";
                                                                        } else {
                                                                            return v1_2;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (v12_3 == (v7_14 - 1)) {
                                                                    v4_21.C0();
                                                                    return 0;
                                                                }
                                                            }
                                                            v12_3++;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            v4_14.J0(v5_12);
                                            v6.a = v5_12;
                                            v6.b = v3_10;
                                            v6.f = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                v4_15 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        }
                    } else {
                        v6.a = p19;
                        v6.b = p20;
                        v6.c = v0_2;
                        v6.f = 1;
                        int v3_6 = v0_2;
                        v0_3 = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v3_6, 0, 0, v6, 3, 0) != v1_2) {
                            v7_2 = p19;
                            v3_7 = v3_6;
                            v5_4 = p20;
                            v4_4 = v5_4;
                            v5_0 = v3_7;
                            v3_4 = v7_2;
                        } else {
                            return v1_2;
                        }
                    }
                }
            case 1:
                v3_7 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v5_4 = ((String) v6.b);
                v7_2 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_3 = 1;
                break;
            case 2:
                v3_10 = ((String) v6.b);
                v5_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_3 = 1;
                break;
            case 3:
                v3_10 = ((String) v6.b);
                v5_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_3 = 1;
                break;
            case 4:
                v3_10 = ((String) v6.b);
                v5_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v4_13 = v0_4;
                v0_3 = 1;
                break;
            case 5:
                v3_10 = ((String) v6.b);
                v5_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_3 = 1;
                break;
            case 6:
                v3_10 = ((String) v6.b);
                v5_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v4_20 = v0_4;
                v0_3 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_4);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了引用内容");
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final Object I(com.yunke.repository.model.WeWorkSendChooseModel p24, int p25, boolean p26, boolean p27, kotlin.coroutines.Continuation p28)
    {
        String v1_1;
        boolean v2_0;
        if (!(p28 instanceof com.yunke.helper.script.util.WechatChattingManager$q)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$q(this, p28);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$q) p28);
            boolean v2_24 = ((com.yunke.helper.script.util.WechatChattingManager$q) p28).i;
            if ((v2_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$q) p28).i = (v2_24 - -2147483648);
                v2_0 = this;
            }
        }
        int v14_2;
        Object v0_6;
        Object v13_2;
        String v15_2;
        String v12_1;
        int v10_0;
        int v4_3;
        Object v13_3;
        int v17_0;
        boolean v2_2;
        String v12_2;
        int v4_4;
        int v6_0;
        int v14_1;
        boolean v11_1;
        Object v0_1;
        int v4_6;
        String v1_2;
        Object v0_3 = v1_1.g;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_0 = 1000;
        int v7_0 = 2;
        int v9_0 = 0;
        int v10_1 = 1;
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                if (p24) {
                    if (p26 != 0) {
                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.util.WechatChattingManager.b);
                    }
                    Object v0_26 = com.yunke.helper.script.Script.a.n();
                    int v4_0 = p24.getSendName();
                    boolean v11_0 = p24.getSendGrow();
                    String v12_0 = p24.getContent();
                    Object v13_1 = new StringBuilder();
                    v13_1.append("history===");
                    v13_1.append(v4_0);
                    v13_1.append("===");
                    v13_1.append(v11_0);
                    v13_1.append("===");
                    v13_1.append(v12_0);
                    com.yunke.util.j.a(v0_26, v13_1.toString());
                    v0_1 = p24;
                    v4_3 = p26;
                    v11_1 = p27;
                    v12_1 = v1_1;
                    v13_2 = v2_0;
                    v14_1 = 0;
                    v1_2 = p25;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始循环查询");
                    v12_1.a = v13_2;
                    v12_1.b = v0_1;
                    v12_1.c = v1_2;
                    v12_1.e = v4_3;
                    v12_1.f = v11_1;
                    v12_1.d = v14_1;
                    v12_1.i = v10_1;
                    if (kotlinx.coroutines.DelayKt.delay(v5_0, v12_1) != v3_0) {
                        v15_2 = v13_2;
                        v13_3 = v1_2;
                        v1_1 = v12_1;
                        v12_2 = v4_3;
                        v4_4 = v14_1;
                        v14_2 = v0_1;
                        if (v12_2 == null) {
                            Object v0_5 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(v10_1);
                            v1_1.a = v15_2;
                            v1_1.b = v14_2;
                            v1_1.c = v13_3;
                            v1_1.e = v12_2;
                            v1_1.f = v11_1;
                            v1_1.d = v4_4;
                            v1_1.i = 3;
                            v0_3 = v0_5.l0(v5_0, v1_1);
                            if (v0_3 != v3_0) {
                                v0_6 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                if (v0_6 != null) {
                                    v4_6 = (v4_4 + v10_1);
                                    int v8_6 = (v0_6.p() - v10_1);
                                    while (-1 < v8_6) {
                                        boolean v2_9;
                                        int v21_0;
                                        int v17_1;
                                        int v5_2 = v0_6.o(v8_6);
                                        if (v5_2 != 0) {
                                            if (v5_2.isVisibleToUser()) {
                                                int v6_5 = v5_2.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v10_1));
                                                if (!v6_5.isEmpty()) {
                                                    int v7_4 = android.text.TextUtils.isEmpty(v14_2.getSendName());
                                                    int v16_1 = android.text.TextUtils.isEmpty(v14_2.getSendGrow());
                                                    int v10_2 = v6_5.size();
                                                    com.yunke.rpa.uni.UiObject v20_0 = v9_0;
                                                    int v9_1 = 0;
                                                    int v18 = 0;
                                                    int v19 = 0;
                                                    while (v9_1 < v10_2) {
                                                        int v26_2;
                                                        int v21_5;
                                                        int v25_1;
                                                        int v22_1;
                                                        boolean v2_13 = ((com.yunke.rpa.uni.UiObject) v6_5.get(v9_1)).getText();
                                                        if ((v2_13) && (v2_13.length() != 0)) {
                                                            int v26_1;
                                                            boolean v24_2 = v7_4;
                                                            int v7_6 = com.yunke.helper.script.Script.a.n();
                                                            v21_5 = v8_6;
                                                            int v8_9 = new StringBuilder();
                                                            v25_1 = v10_2;
                                                            v8_9.append("itemText===");
                                                            v8_9.append(v2_13);
                                                            com.yunke.util.j.a(v7_6, v8_9.toString());
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_13.toString(), v14_2.getContent())) {
                                                                if (v18 != 0) {
                                                                    v26_1 = v2_13;
                                                                    v22_1 = v3_0;
                                                                } else {
                                                                    v26_1 = v2_13;
                                                                    v22_1 = v3_0;
                                                                    if (kotlin.text.StringsKt.contains$default(v2_13.toString(), v14_2.getContent(), 0, 2, 0)) {
                                                                        v20_0 = ((com.yunke.rpa.uni.UiObject) v6_5.get(v9_1));
                                                                        v19 = 1;
                                                                    }
                                                                }
                                                            } else {
                                                                v20_0 = ((com.yunke.rpa.uni.UiObject) v6_5.get(v9_1));
                                                                v26_1 = v2_13;
                                                                v22_1 = v3_0;
                                                                v18 = 1;
                                                            }
                                                            if ((android.text.TextUtils.isEmpty(v14_2.getSendName())) || (!kotlin.jvm.internal.Intrinsics.areEqual(v26_1.toString(), v14_2.getSendName()))) {
                                                                v7_4 = v24_2;
                                                            } else {
                                                                v7_4 = 1;
                                                            }
                                                            if (android.text.TextUtils.isEmpty(v14_2.getSendGrow())) {
                                                                v26_2 = v6_5;
                                                            } else {
                                                                v26_2 = v6_5;
                                                                if (kotlin.text.StringsKt.endsWith$default(v26_1.toString(), v14_2.getSendGrow(), 0, 2, 0)) {
                                                                    v16_1 = 1;
                                                                }
                                                            }
                                                        } else {
                                                            v22_1 = v3_0;
                                                            v26_2 = v6_5;
                                                            v21_5 = v8_6;
                                                            v25_1 = v10_2;
                                                        }
                                                        v9_1++;
                                                        v10_2 = v25_1;
                                                        v6_5 = v26_2;
                                                        v8_6 = v21_5;
                                                        v3_0 = v22_1;
                                                    }
                                                    int v22_0 = v3_0;
                                                    boolean v24_1 = v7_4;
                                                    v21_0 = v8_6;
                                                    boolean v2_3 = com.yunke.rpa.api.By.a;
                                                    v6_0 = 1;
                                                    String v3_4 = v5_2.N(v2_3.X("com.tencent.mm:id/lgx").w0(1));
                                                    if (v3_4 == null) {
                                                        v3_4 = v5_2.N(v2_3.X("com.tencent.mm:id/bjp").w0(1));
                                                    }
                                                    if (v3_4 == null) {
                                                        v3_4 = v5_2.N(v2_3.q("android.widget.ImageView").w("：").w0(1));
                                                    }
                                                    int v7_5;
                                                    if (v3_4 == null) {
                                                        v10_0 = 2;
                                                        v7_5 = v24_1;
                                                    } else {
                                                        boolean v2_7 = v3_4.Q0();
                                                        if (android.text.TextUtils.isEmpty(v2_7)) {
                                                            v2_7 = v3_4.F();
                                                        }
                                                        if ((android.text.TextUtils.isEmpty(v2_7)) || (!v2_7)) {
                                                        } else {
                                                            int v5_4;
                                                            int v8_7;
                                                            if (android.text.TextUtils.isEmpty(v14_2.getContent())) {
                                                                v5_4 = 0;
                                                                v8_7 = 0;
                                                                v10_0 = 2;
                                                            } else {
                                                                v5_4 = 0;
                                                                v8_7 = 0;
                                                                v10_0 = 2;
                                                                if (kotlin.text.StringsKt.contains$default(v2_7, v14_2.getContent(), 0, 2, 0)) {
                                                                    v19 = 0;
                                                                }
                                                            }
                                                            if ((android.text.TextUtils.isEmpty(v14_2.getSendName())) || (!kotlin.text.StringsKt.contains$default(v2_7, v14_2.getSendName(), v8_7, v10_0, v5_4))) {
                                                                v7_5 = v24_1;
                                                            } else {
                                                                v7_5 = v8_7;
                                                            }
                                                            if ((!android.text.TextUtils.isEmpty(v14_2.getSendGrow())) && (kotlin.text.StringsKt.contains$default(v2_7, v14_2.getSendGrow(), v8_7, v10_0, v5_4))) {
                                                                v16_1 = v8_7;
                                                            }
                                                        }
                                                    }
                                                    if (v13_3 != v10_0) {
                                                        if ((v19 != 0) && ((v7_5 != 0) && (v20_0 != null))) {
                                                            return v20_0;
                                                        }
                                                    } else {
                                                        if ((v19 != 0) && ((v7_5 != 0) && ((v16_1 != 0) && (v20_0 != null)))) {
                                                            return v20_0;
                                                        }
                                                    }
                                                    if (v21_0 != 0) {
                                                        v2_9 = v22_0;
                                                        v17_1 = 0;
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---ss--22");
                                                        v1_1.a = v15_2;
                                                        v1_1.b = v14_2;
                                                        v1_1.c = v13_3;
                                                        v1_1.e = v12_2;
                                                        v1_1.f = v11_1;
                                                        v1_1.d = v4_6;
                                                        v1_1.i = 7;
                                                        v0_3 = v15_2.W(v0_6, v12_2, v11_1, v1_1);
                                                        v2_2 = v22_0;
                                                        if (v0_3 != v2_2) {
                                                            if (((Boolean) v0_3).booleanValue()) {
                                                                v17_0 = 0;
                                                                v0_1 = v14_2;
                                                                v14_1 = v4_6;
                                                                v4_3 = v12_2;
                                                                v12_1 = v1_1;
                                                                v1_2 = v13_3;
                                                                v13_2 = v15_2;
                                                                if (v14_1 < 15) {
                                                                    v3_0 = v2_2;
                                                                    v7_0 = v10_0;
                                                                    v9_0 = v17_0;
                                                                    v10_1 = v6_0;
                                                                    v5_0 = 1000;
                                                                } else {
                                                                    return v17_0;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---ss--33");
                                                                return 0;
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    int v5_6 = com.yunke.helper.script.Script.a.n();
                                                    int v6_8 = new StringBuilder();
                                                    v6_8.append("getPrivateMsgAll---555--index--");
                                                    v6_8.append(v8_6);
                                                    com.yunke.util.j.a(v5_6, v6_8.toString());
                                                    if (v8_6 != 0) {
                                                        v2_9 = v3_0;
                                                        v21_0 = v8_6;
                                                        v17_1 = v9_0;
                                                        v6_0 = v10_1;
                                                        v10_0 = 2;
                                                    } else {
                                                        v1_1.a = v15_2;
                                                        v1_1.b = v14_2;
                                                        v1_1.c = v13_3;
                                                        v1_1.e = v12_2;
                                                        v1_1.f = v11_1;
                                                        v1_1.d = v4_6;
                                                        v1_1.i = 6;
                                                        v0_3 = v15_2.W(v0_6, v12_2, v11_1, v1_1);
                                                        if (v0_3 != v3_0) {
                                                            if (((Boolean) v0_3).booleanValue()) {
                                                                v2_2 = v3_0;
                                                                v17_0 = v9_0;
                                                                v6_0 = v10_1;
                                                                v0_1 = v14_2;
                                                                v10_0 = 2;
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不能滚动");
                                                                return v9_0;
                                                            }
                                                        } else {
                                                            v2_2 = v3_0;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int v5_9 = com.yunke.helper.script.Script.a.n();
                                                int v6_11 = new StringBuilder();
                                                v6_11.append("getPrivateMsgAll---333--index--");
                                                v6_11.append(v8_6);
                                                com.yunke.util.j.a(v5_9, v6_11.toString());
                                                if (v8_6 != 0) {
                                                } else {
                                                    v1_1.a = v15_2;
                                                    v1_1.b = v14_2;
                                                    v1_1.c = v13_3;
                                                    v1_1.e = v12_2;
                                                    v1_1.f = v11_1;
                                                    v1_1.d = v4_6;
                                                    v1_1.i = 5;
                                                    v0_3 = v15_2.W(v0_6, v12_2, v11_1, v1_1);
                                                    if (v0_3 != v3_0) {
                                                        if (((Boolean) v0_3).booleanValue()) {
                                                        } else {
                                                            return v9_0;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            int v5_12 = com.yunke.helper.script.Script.a.n();
                                            int v6_14 = new StringBuilder();
                                            v6_14.append("getPrivateMsgAll---222--index--");
                                            v6_14.append(v8_6);
                                            com.yunke.util.j.a(v5_12, v6_14.toString());
                                            if (v8_6 != 0) {
                                            } else {
                                                v1_1.a = v15_2;
                                                v1_1.b = v14_2;
                                                v1_1.c = v13_3;
                                                v1_1.e = v12_2;
                                                v1_1.f = v11_1;
                                                v1_1.d = v4_6;
                                                v1_1.i = 4;
                                                v0_3 = v15_2.W(v0_6, v12_2, v11_1, v1_1);
                                                if (v0_3 != v3_0) {
                                                    if (((Boolean) v0_3).booleanValue()) {
                                                    } else {
                                                        return v9_0;
                                                    }
                                                }
                                            }
                                        }
                                        v8_6 = (v21_0 - 1);
                                        v7_0 = v10_0;
                                        v9_0 = v17_1;
                                        v3_0 = v2_9;
                                        v10_1 = v6_0;
                                    }
                                    v2_2 = v3_0;
                                    v17_0 = v9_0;
                                    v6_0 = v10_1;
                                    v10_0 = v7_0;
                                } else {
                                    return v9_0;
                                }
                            } else {
                            }
                        } else {
                            Object v0_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v10_1);
                            v1_1.a = v15_2;
                            v1_1.b = v14_2;
                            v1_1.c = v13_3;
                            v1_1.e = v12_2;
                            v1_1.f = v11_1;
                            v1_1.d = v4_4;
                            v1_1.i = v7_0;
                            v0_3 = v0_9.l0(v5_0, v1_1);
                            if (v0_3 != v3_0) {
                                v0_6 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                if (v0_6 != null) {
                                } else {
                                    return v9_0;
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    return 0;
                }
            case 1:
                v4_4 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v4_4 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v4_4 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v4_6 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v4_6 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                v4_6 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 7:
                v4_6 = v1_1.d;
                v11_1 = v1_1.f;
                v12_2 = v1_1.e;
                v13_3 = v1_1.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v2_2 = v3_0;
                v6_0 = 1;
                v10_0 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object K(com.yunke.repository.model.WeWorkSendChooseModel p11, int p12, boolean p13, boolean p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.util.WechatChattingManager$r)) {
            v0_3 = new com.yunke.helper.script.util.WechatChattingManager$r(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatChattingManager$r) p15);
            com.yunke.helper.script.util.WechatChattingManager v1_10 = ((com.yunke.helper.script.util.WechatChattingManager$r) p15).h;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$r) p15).h = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$r v6_0 = v0_3;
        int v14_2;
        com.yunke.helper.script.util.WechatChattingManager$r v12_2;
        int v11_18;
        com.yunke.helper.script.util.WechatChattingManager v1_1;
        int v11_9;
        int v13_2;
        int v14_1;
        com.yunke.helper.script.util.WechatChattingManager$r v12_3;
        int v13_3;
        int v14_4;
        Object v15_3;
        int v11_3;
        com.yunke.helper.script.util.WechatChattingManager$r v12_1;
        int v13_1;
        Object v15_2 = v6_0.f;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_2);
                if ((p11 != 0) && (!android.text.TextUtils.isEmpty(p11.getContent()))) {
                    v6_0.a = this;
                    v6_0.b = p11;
                    v6_0.c = p12;
                    v6_0.d = p13;
                    v6_0.e = p14;
                    if (p13 == 0) {
                        v6_0.h = 2;
                        v15_2 = this.V(v6_0);
                        if (v15_2 != v0_1) {
                            v1_1 = this;
                            v15_3 = ((String) v15_2);
                            if (android.text.TextUtils.isEmpty(v15_3)) {
                                if (p13 == 0) {
                                    v6_0.a = v1_1;
                                    v6_0.b = p11;
                                    v6_0.c = p12;
                                    v6_0.d = p13;
                                    v6_0.e = p14;
                                    v6_0.h = 11;
                                    v15_2 = v1_1.g0(p11, p12, p13, p14, v6_0);
                                    if (v15_2 != v0_1) {
                                        v14_1 = p11;
                                        v13_1 = p12;
                                        v12_1 = p13;
                                        v11_3 = p14;
                                        Object v15_5 = ((com.yunke.rpa.uni.UiObject) v15_2);
                                        if (v15_5 == null) {
                                            v6_0.a = 0;
                                            v6_0.b = 0;
                                            v6_0.h = 15;
                                            if (v1_1.h(v6_0) != v0_1) {
                                                return 0;
                                            } else {
                                            }
                                        } else {
                                            v6_0.a = v14_1;
                                            v6_0.b = 0;
                                            v6_0.c = v13_1;
                                            v6_0.d = v12_1;
                                            v6_0.e = v11_3;
                                            v6_0.h = 12;
                                            com.yunke.helper.script.util.WechatChattingManager$r v4_1 = v6_0;
                                            v6_0 = v4_1;
                                            if (com.yunke.rpa.uni.UiObject.w(v15_5, 0, 0, v4_1, 3, 0) != v0_1) {
                                                v6_0.a = v14_1;
                                                v6_0.c = v13_1;
                                                v6_0.d = v12_1;
                                                v6_0.e = v11_3;
                                                v6_0.h = 13;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v0_1) {
                                                    int v5_2 = v11_3;
                                                    com.yunke.helper.script.util.WechatChattingManager$r v4_2 = v12_1;
                                                    int v3_2 = v13_1;
                                                    int v2_2 = v14_1;
                                                    v6_0.a = 0;
                                                    v6_0.h = 14;
                                                    int v11_7 = com.yunke.helper.script.util.WechatChattingManager.a.I(v2_2, v3_2, v4_2, v5_2, v6_0);
                                                    if (v11_7 != v0_1) {
                                                        return v11_7;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    v6_0.a = v1_1;
                                    v6_0.b = p11;
                                    v6_0.c = p12;
                                    v6_0.d = p13;
                                    v6_0.e = p14;
                                    v6_0.h = 6;
                                    v15_2 = v1_1.g0(p11, p12, p13, p14, v6_0);
                                    if (v15_2 != v0_1) {
                                        v14_2 = p11;
                                        v13_2 = p12;
                                        v12_2 = p13;
                                        v11_9 = p14;
                                        Object v15_9 = ((com.yunke.rpa.uni.UiObject) v15_2);
                                        if (v15_9 == null) {
                                            v6_0.a = 0;
                                            v6_0.b = 0;
                                            v6_0.h = 10;
                                            if (v1_1.k(v6_0) != v0_1) {
                                                return 0;
                                            } else {
                                            }
                                        } else {
                                            v6_0.a = v14_2;
                                            v6_0.b = 0;
                                            v6_0.c = v13_2;
                                            v6_0.d = v12_2;
                                            v6_0.e = v11_9;
                                            v6_0.h = 7;
                                            com.yunke.helper.script.util.WechatChattingManager$r v4_3 = v6_0;
                                            v6_0 = v4_3;
                                            if (com.yunke.rpa.uni.UiObject.w(v15_9, 0, 0, v4_3, 3, 0) != v0_1) {
                                                v6_0.a = v14_2;
                                                v6_0.c = v13_2;
                                                v6_0.d = v12_2;
                                                v6_0.e = v11_9;
                                                v6_0.h = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v0_1) {
                                                    int v5_4 = v11_9;
                                                    com.yunke.helper.script.util.WechatChattingManager$r v4_4 = v12_2;
                                                    int v3_4 = v13_2;
                                                    int v2_4 = v14_2;
                                                    v6_0.a = 0;
                                                    v6_0.h = 9;
                                                    int v11_13 = com.yunke.helper.script.util.WechatChattingManager.a.I(v2_4, v3_4, v4_4, v5_4, v6_0);
                                                    if (v11_13 != v0_1) {
                                                        return v11_13;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                if (p13 == 0) {
                                    v6_0.a = v1_1;
                                    v6_0.b = p11;
                                    v6_0.c = p12;
                                    v6_0.d = p13;
                                    v6_0.e = p14;
                                    v6_0.h = 4;
                                    if (v1_1.h(v6_0) == v0_1) {
                                    }
                                } else {
                                    v6_0.a = v1_1;
                                    v6_0.b = p11;
                                    v6_0.c = p12;
                                    v6_0.d = p13;
                                    v6_0.e = p14;
                                    v6_0.h = 3;
                                    if (v1_1.k(v6_0) == v0_1) {
                                    }
                                }
                                v14_4 = p11;
                                v13_3 = p12;
                                v12_3 = p13;
                                v11_18 = p14;
                                int v5_5 = v11_18;
                                com.yunke.helper.script.util.WechatChattingManager$r v4_5 = v12_3;
                                int v3_5 = v13_3;
                                int v2_5 = v14_4;
                                v6_0.a = 0;
                                v6_0.b = 0;
                                v6_0.h = 5;
                                int v11_20 = v1_1.I(v2_5, v3_5, v4_5, v5_5, v6_0);
                                if (v11_20 != v0_1) {
                                    return v11_20;
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        v6_0.h = 1;
                        v15_2 = this.Y(v6_0);
                        if (v15_2 != v0_1) {
                            v1_1 = this;
                            v15_3 = ((String) v15_2);
                        } else {
                        }
                    }
                } else {
                    return 0;
                }
            case 1:
                p14 = v6_0.e;
                p13 = v6_0.d;
                p12 = v6_0.c;
                p11 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.b);
                v1_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 2:
                p14 = v6_0.e;
                p13 = v6_0.d;
                p12 = v6_0.c;
                p11 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.b);
                v1_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 3:
            case 4:
                v11_18 = v6_0.e;
                v12_3 = v6_0.d;
                v13_3 = v6_0.c;
                v14_4 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.b);
                v1_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 6:
                v11_9 = v6_0.e;
                v12_2 = v6_0.d;
                v13_2 = v6_0.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.b);
                v1_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 7:
                v11_9 = v6_0.e;
                v12_2 = v6_0.d;
                v13_2 = v6_0.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 8:
                v11_9 = v6_0.e;
                v12_2 = v6_0.d;
                v13_2 = v6_0.c;
                v14_2 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 10:
            case 15:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return 0;
            case 11:
                v11_3 = v6_0.e;
                v12_1 = v6_0.d;
                v13_1 = v6_0.c;
                v14_1 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.b);
                v1_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 12:
                v11_3 = v6_0.e;
                v12_1 = v6_0.d;
                v13_1 = v6_0.c;
                v14_1 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 13:
                v11_3 = v6_0.e;
                v12_1 = v6_0.d;
                v13_1 = v6_0.c;
                v14_1 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object O(com.yunke.repository.model.WeWorkSendChooseModel p25, int p26, boolean p27, boolean p28, kotlin.coroutines.Continuation p29)
    {
        Object v4_1;
        String v1_0 = p25;
        String v2_2 = p27;
        if (!(p29 instanceof com.yunke.helper.script.util.WechatChattingManager$t)) {
            v4_1 = new com.yunke.helper.script.util.WechatChattingManager$t(this, p29);
        } else {
            v4_1 = ((com.yunke.helper.script.util.WechatChattingManager$t) p29);
            int v5_15 = ((com.yunke.helper.script.util.WechatChattingManager$t) p29).k;
            if ((v5_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$t) p29).k = (v5_15 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$t v8 = v4_1;
        int v6_2;
        int v5_0;
        int v9_4;
        int v15_0;
        int v6_4;
        int v5_2;
        int v22_0;
        Object v11_1;
        int v5_5;
        String v1_1;
        Object v11_4;
        Object v7_12;
        Object v11_6;
        Object v7_14;
        com.yunke.rpa.uni.UiObject v18_0;
        int v6_12;
        com.yunke.helper.script.util.WechatChattingManager v3_0;
        com.yunke.helper.script.util.WechatChattingManager v3_1;
        boolean v10_17;
        String v12_2;
        int v9_16;
        int v25_1;
        int v9_17;
        boolean v10_19;
        Object v7_1;
        boolean v10_1;
        int v9_1;
        Object v7_2;
        String v2_0;
        int v6_0;
        com.yunke.helper.script.util.WechatChattingManager v3_5 = v8.i;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v14_0 = "android.widget.TextView";
        switch (v8.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_5);
                if (p25 != 0) {
                    if (p27 != null) {
                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.util.WechatChattingManager.b);
                    }
                    int v5_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("没有找到").w0(1);
                    v8.a = this;
                    v8.b = p25;
                    v3_1 = p26;
                    v8.e = p26;
                    v8.g = p27;
                    v11_6 = p28;
                    v8.h = p28;
                    v8.f = 0;
                    v8.k = 1;
                    v15_0 = 1;
                    v12_2 = 0;
                    int v5_9 = com.yunke.rpa.uni.BySelector.m0(v5_8, 0, v8, 1, 0);
                    if (v5_9 != v4_2) {
                        v7_2 = this;
                        v6_4 = v5_9;
                        v5_5 = 0;
                        int v6_6 = ((com.yunke.rpa.uni.UiObject) v6_4);
                        int v9_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").p0("相关的结果").w0(v15_0);
                        v8.a = v7_2;
                        v8.b = v1_0;
                        v8.c = v6_6;
                        v8.e = v3_1;
                        v8.g = v2_2;
                        v8.h = v11_6;
                        v8.f = v5_5;
                        v8.k = 2;
                        int v16_0 = v6_6;
                        int v17_0 = v5_5;
                        com.yunke.rpa.uni.UiObject v18_1 = v7_2;
                        int v5_12 = com.yunke.rpa.uni.BySelector.m0(v9_12, 0, v8, 1, 0);
                        if (v5_12 != v4_2) {
                            v11_4 = v2_2;
                            v2_0 = v11_6;
                            v5_2 = v3_1;
                            v3_5 = v5_12;
                            v7_1 = v1_0;
                            v6_2 = v16_0;
                            v1_1 = v17_0;
                            v9_4 = v18_1;
                            com.yunke.helper.script.util.WechatChattingManager v3_7 = ((com.yunke.rpa.uni.UiObject) v3_5);
                            boolean v10_14 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("暂无搜索结果").w0(v15_0);
                            v8.a = v9_4;
                            v8.b = v7_1;
                            v8.c = v6_2;
                            v8.d = v3_7;
                            v8.e = v5_2;
                            v8.g = v11_4;
                            v8.h = v2_0;
                            v8.f = v1_1;
                            v8.k = 3;
                            int v17_1 = v6_2;
                            com.yunke.helper.script.util.WechatChattingManager v13_3 = v7_1;
                            v18_0 = v9_4;
                            int v19_0 = v5_2;
                            int v5_14 = com.yunke.rpa.uni.BySelector.m0(v10_14, 0, v8, 1, 0);
                            if (v5_14 != v4_2) {
                                v9_1 = v3_7;
                                v3_5 = v5_14;
                                v5_0 = v11_4;
                                v11_1 = v13_3;
                                v10_1 = v17_1;
                                v6_0 = v19_0;
                                if ((!v10_1) || (v9_1 == 0)) {
                                    if (((com.yunke.rpa.uni.UiObject) v3_5) == null) {
                                        com.yunke.helper.script.util.WechatChattingManager v3_10 = com.yunke.helper.script.Script.a.n();
                                        Object v7_4 = v11_1.getSendName();
                                        int v9_15 = v11_1.getSendGrow();
                                        boolean v10_16 = v11_1.getContent();
                                        com.yunke.helper.script.util.WechatChattingManager v13_5 = new StringBuilder();
                                        v13_5.append("history===");
                                        v13_5.append(v7_4);
                                        v13_5.append("===");
                                        v13_5.append(v9_15);
                                        v13_5.append("===");
                                        v13_5.append(v10_16);
                                        com.yunke.util.j.a(v3_10, v13_5.toString());
                                        v9_17 = v11_1;
                                        v10_17 = v18_0;
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始循环查询");
                                        v8.a = v10_17;
                                        v8.b = v9_17;
                                        v8.c = v12_2;
                                        v8.d = v12_2;
                                        v8.e = v6_0;
                                        v8.g = v5_0;
                                        v8.h = v2_0;
                                        v8.f = v1_1;
                                        v8.k = 4;
                                        v3_0 = v12_2;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                            Object v7_11 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                                            v8.a = v10_17;
                                            v8.b = v9_17;
                                            v8.e = v6_0;
                                            v8.g = v5_0;
                                            v8.h = v2_0;
                                            v8.f = v1_1;
                                            v8.k = 5;
                                            v7_12 = v7_11.l0(1000, v8);
                                            if (v7_12 != v4_2) {
                                                v9_16 = v6_0;
                                                v6_12 = v10_17;
                                                v10_19 = v9_17;
                                                Object v7_13 = ((com.yunke.rpa.uni.UiObject) v7_12);
                                                if (v7_13 != null) {
                                                    Object v11_9 = v7_13.p();
                                                    v1_1++;
                                                    int v15_3 = 0;
                                                    while (v15_3 < v11_9) {
                                                        int v26_1;
                                                        v25_1 = v3_0;
                                                        com.yunke.helper.script.util.WechatChattingManager v3_15 = v7_13.o(v15_3);
                                                        if (v3_15 != null) {
                                                            if (v3_15.isVisibleToUser()) {
                                                                String v12_12 = v3_15.I(com.yunke.rpa.api.By.a.q(v14_0).w0(1));
                                                                if (!v12_12.isEmpty()) {
                                                                    com.yunke.helper.script.util.WechatChattingManager v3_18 = android.text.TextUtils.isEmpty(v10_19.getSendName());
                                                                    com.yunke.helper.script.util.WechatChattingManager v13_7 = v12_12.size();
                                                                    com.yunke.rpa.uni.UiObject v18_2 = v25_1;
                                                                    int v20 = v3_18;
                                                                    com.yunke.helper.script.util.WechatChattingManager v3_19 = 0;
                                                                    int v19_1 = 0;
                                                                    int v21 = 0;
                                                                    while (v3_19 < v13_7) {
                                                                        Object v27_1;
                                                                        int v26_2;
                                                                        int v22_5;
                                                                        com.yunke.helper.script.util.WechatChattingManager v13_12;
                                                                        int v0_3 = ((com.yunke.rpa.uni.UiObject) v12_12.get(v3_19)).getText();
                                                                        if ((v0_3 != 0) && (v0_3.length() != 0)) {
                                                                            int v25_2;
                                                                            v26_2 = v11_9;
                                                                            Object v11_14 = com.yunke.helper.script.Script.a.n();
                                                                            v27_1 = v13_7;
                                                                            com.yunke.helper.script.util.WechatChattingManager v13_9 = new StringBuilder();
                                                                            v22_5 = v14_0;
                                                                            v13_9.append("itemText===");
                                                                            v13_9.append(v0_3);
                                                                            com.yunke.util.j.a(v11_14, v13_9.toString());
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3.toString(), v10_19.getContent())) {
                                                                                if (v21 != 0) {
                                                                                    v25_2 = v0_3;
                                                                                    v13_12 = v3_19;
                                                                                } else {
                                                                                    v25_2 = v0_3;
                                                                                    v13_12 = v3_19;
                                                                                    if (kotlin.text.StringsKt.contains$default(v0_3.toString(), v10_19.getContent(), 0, 2, v25_1)) {
                                                                                        v18_2 = ((com.yunke.rpa.uni.UiObject) v12_12.get(v13_12));
                                                                                        v19_1 = 1;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v18_2 = ((com.yunke.rpa.uni.UiObject) v12_12.get(v3_19));
                                                                                v25_2 = v0_3;
                                                                                v13_12 = v3_19;
                                                                                v19_1 = 1;
                                                                                v21 = 1;
                                                                            }
                                                                            if ((!android.text.TextUtils.isEmpty(v10_19.getSendName())) && (kotlin.jvm.internal.Intrinsics.areEqual(v25_2.toString(), v10_19.getSendName()))) {
                                                                                v20 = 1;
                                                                            }
                                                                        } else {
                                                                            v26_2 = v11_9;
                                                                            v27_1 = v13_7;
                                                                            v22_5 = v14_0;
                                                                            v13_12 = v3_19;
                                                                        }
                                                                        v13_7 = v27_1;
                                                                        v3_19 = (v13_12 + 1);
                                                                        v14_0 = v22_5;
                                                                        v25_1 = 0;
                                                                        v11_9 = v26_2;
                                                                    }
                                                                    v26_1 = v11_9;
                                                                    v22_0 = v14_0;
                                                                    if (v9_16 != 2) {
                                                                        if ((v19_1 != 0) && ((v20 != 0) && (v18_2 != null))) {
                                                                            return v18_2;
                                                                        }
                                                                    } else {
                                                                        if ((v19_1 != 0) && ((v20 != 0) && (v18_2 != null))) {
                                                                            return v18_2;
                                                                        }
                                                                    }
                                                                    if (v15_3 != (v26_1 - 1)) {
                                                                        v3_0 = 0;
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---ss--22");
                                                                        v8.a = v6_12;
                                                                        v8.b = v10_19;
                                                                        v8.e = v9_16;
                                                                        v8.g = v5_0;
                                                                        v8.h = v2_0;
                                                                        v8.f = v1_1;
                                                                        v8.k = 9;
                                                                        v7_14 = v6_12.W(v7_13, v5_0, v2_0, v8);
                                                                        if (v7_14 != v4_2) {
                                                                            if (((Boolean) v7_14).booleanValue()) {
                                                                                v3_0 = 0;
                                                                                v10_17 = v6_12;
                                                                                v6_0 = v9_16;
                                                                                v9_17 = v10_19;
                                                                            } else {
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---ss--33");
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return v4_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.script.util.WechatChattingManager v3_23 = com.yunke.helper.script.Script.a.n();
                                                                    String v12_15 = new StringBuilder();
                                                                    v12_15.append("getPrivateMsgAll---555--index--");
                                                                    v12_15.append(v15_3);
                                                                    com.yunke.util.j.a(v3_23, v12_15.toString());
                                                                    if (v15_3 != (v11_9 - 1)) {
                                                                        v3_0 = v25_1;
                                                                        v26_1 = v11_9;
                                                                        v22_0 = v14_0;
                                                                        String v14 = 2;
                                                                    } else {
                                                                        v8.a = v6_12;
                                                                        v8.b = v10_19;
                                                                        v8.e = v9_16;
                                                                        v8.g = v5_0;
                                                                        v8.h = v2_0;
                                                                        v8.f = v1_1;
                                                                        v8.k = 8;
                                                                        v3_5 = v6_12.W(v7_13, v5_0, v2_0, v8);
                                                                        if (v3_5 != v4_2) {
                                                                            v10_17 = v6_12;
                                                                            v6_0 = v9_16;
                                                                            v9_17 = v10_19;
                                                                            if (((Boolean) v3_5).booleanValue()) {
                                                                                v3_0 = v25_1;
                                                                                v22_0 = v14_0;
                                                                                v14 = 2;
                                                                            } else {
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不能滚动");
                                                                                return v25_1;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.helper.script.util.WechatChattingManager v3_29 = com.yunke.helper.script.Script.a.n();
                                                                String v12_18 = new StringBuilder();
                                                                v12_18.append("getPrivateMsgAll---333--index--");
                                                                v12_18.append(v15_3);
                                                                com.yunke.util.j.a(v3_29, v12_18.toString());
                                                                if (v15_3 != (v11_9 - 1)) {
                                                                } else {
                                                                    v8.a = v6_12;
                                                                    v8.b = v10_19;
                                                                    v8.e = v9_16;
                                                                    v8.g = v5_0;
                                                                    v8.h = v2_0;
                                                                    v8.f = v1_1;
                                                                    v8.k = 7;
                                                                    v3_5 = v6_12.W(v7_13, v5_0, v2_0, v8);
                                                                    if (v3_5 != v4_2) {
                                                                        v10_17 = v6_12;
                                                                        v6_0 = v9_16;
                                                                        v9_17 = v10_19;
                                                                        if (((Boolean) v3_5).booleanValue()) {
                                                                        } else {
                                                                            return v25_1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.script.util.WechatChattingManager v3_35 = com.yunke.helper.script.Script.a.n();
                                                            String v12_21 = new StringBuilder();
                                                            v12_21.append("getPrivateMsgAll---222--index--");
                                                            v12_21.append(v15_3);
                                                            com.yunke.util.j.a(v3_35, v12_21.toString());
                                                            if (v15_3 != (v11_9 - 1)) {
                                                            } else {
                                                                v8.a = v6_12;
                                                                v8.b = v10_19;
                                                                v8.e = v9_16;
                                                                v8.g = v5_0;
                                                                v8.h = v2_0;
                                                                v8.f = v1_1;
                                                                v8.k = 6;
                                                                v3_5 = v6_12.W(v7_13, v5_0, v2_0, v8);
                                                                if (v3_5 != v4_2) {
                                                                    v10_17 = v6_12;
                                                                    v6_0 = v9_16;
                                                                    v9_17 = v10_19;
                                                                    if (((Boolean) v3_5).booleanValue()) {
                                                                    } else {
                                                                        return v25_1;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        v15_3++;
                                                        v11_9 = v26_1;
                                                        v14_0 = v22_0;
                                                    }
                                                    v22_0 = v14_0;
                                                    v14 = 2;
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v4_2;
                                            }
                                        } else {
                                            return v4_2;
                                        }
                                    } else {
                                        return v12_2;
                                    }
                                } else {
                                    return v12_2;
                                }
                            } else {
                                return v4_2;
                            }
                        } else {
                            return v4_2;
                        }
                    } else {
                        return v4_2;
                    }
                } else {
                    return 0;
                }
            case 1:
                String v1_2 = v8.f;
                String v2_1 = v8.h;
                int v5_4 = v8.g;
                int v6_3 = v8.e;
                int v9_6 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                boolean v10_5 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v6_4 = v3_5;
                v3_1 = v6_3;
                v12_2 = 0;
                v11_6 = v2_1;
                v2_2 = v5_4;
                v15_0 = 1;
                v7_2 = v10_5;
                v5_5 = v1_2;
                v1_0 = v9_6;
                break;
            case 2:
                v1_1 = v8.f;
                v2_0 = v8.h;
                int v5_1 = v8.g;
                int v6_1 = v8.e;
                int v9_3 = ((com.yunke.rpa.uni.UiObject) v8.c);
                boolean v10_3 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                Object v11_3 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v11_4 = v5_1;
                v5_2 = v6_1;
                v6_2 = v9_3;
                v9_4 = v11_3;
                v12_2 = 0;
                v15_0 = 1;
                v7_1 = v10_3;
                break;
            case 3:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                v6_0 = v8.e;
                v9_1 = ((com.yunke.rpa.uni.UiObject) v8.d);
                v10_1 = ((com.yunke.rpa.uni.UiObject) v8.c);
                v11_1 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                String v12_1 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v18_0 = v12_1;
                v12_2 = 0;
                break;
            case 4:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                v6_0 = v8.e;
                v9_17 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                v10_17 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v3_0 = 0;
                break;
            case 5:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                int v6_13 = v8.e;
                int v9_22 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                boolean v10_24 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v9_16 = v6_13;
                v6_12 = v10_24;
                v10_19 = v9_22;
                v7_12 = v3_5;
                v3_0 = 0;
                break;
            case 6:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                v6_0 = v8.e;
                v9_17 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                v10_17 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v25_1 = 0;
                break;
            case 7:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                v6_0 = v8.e;
                v9_17 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                v10_17 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v25_1 = 0;
                break;
            case 8:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                v6_0 = v8.e;
                v9_17 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                v10_17 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v25_1 = 0;
                break;
            case 9:
                v1_1 = v8.f;
                v2_0 = v8.h;
                v5_0 = v8.g;
                v9_16 = v8.e;
                v10_19 = ((com.yunke.repository.model.WeWorkSendChooseModel) v8.b);
                v6_12 = ((com.yunke.helper.script.util.WechatChattingManager) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_5);
                v7_14 = v3_5;
                v22_0 = "android.widget.TextView";
                v14 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v1_1 < 15) {
            v12_2 = v3_0;
            v14_0 = v22_0;
        } else {
            return v3_0;
        }
    }

    public final String Q()
    {
        if (com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.chatting.ChattingUI")) {
            String v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
            if ((v0_6 != null) && (v0_6.getText() != null)) {
                return v0_6.getText().toString();
            }
        }
        return "";
    }

    public final Object T(kotlin.coroutines.Continuation p11)
    {
        com.yunke.repository.model.WeWorkSendModel v0_1 = new com.yunke.repository.model.WeWorkSendModel(0, 0, 0, 0, 15, 0);
        String v11_3 = new java.util.ArrayList();
        com.yunke.repository.model.WeWorkSendFriendModel v1_1 = new com.yunke.repository.model.WeWorkSendFriendModel(0, 0, 3, 0);
        v1_1.setSendName("韩涛");
        v1_1.setSendGrow("云客yunke");
        v11_3.add(v1_1);
        com.yunke.repository.model.WeWorkSendFriendModel v1_3 = new com.yunke.repository.model.WeWorkSendFriendModel(0, 0, 3, 0);
        v1_3.setSendName("涛");
        v1_3.setSendGrow("微信");
        v11_3.add(v1_3);
        v0_1.setChooseFriends(v11_3);
        com.yunke.repository.model.WeWorkSendChooseModel v4_3 = new com.yunke.repository.model.WeWorkSendChooseModel(0, 0, 0, 7, 0);
        v4_3.setSendName("涛");
        v4_3.setContent("申诉书");
        v4_3.setSendGrow("微信");
        v0_1.setChooseItem(v4_3);
        v0_1.setSendContent("测试一下");
        return v0_1;
    }

    public final Object U(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.util.WechatChattingManager$v)) {
            v0_3 = new com.yunke.helper.script.util.WechatChattingManager$v(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatChattingManager$v) p9);
            long v1_5 = ((com.yunke.helper.script.util.WechatChattingManager$v) p9).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$v) p9).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$v v4 = v0_3;
        int v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            long v1_4 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK, 0));
            if (v1_4 == 0) {
                v4.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, v4) == v0_1) {
                    return v0_1;
                }
            } else {
                v4.c = 1;
                if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_1) {
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        if (b3.h.d()) {
            return 0;
        } else {
            return "搜索页进入失败";
        }
    }

    public final Object V(kotlin.coroutines.Continuation p25)
    {
        String v1_1;
        if (!(p25 instanceof com.yunke.helper.script.util.WechatChattingManager$w)) {
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$w(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$w) p25);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$w) p25).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$w) p25).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$w v6 = v1_1;
        int v3_13;
        int v12_1;
        int v3_14;
        int v3_10;
        int v3_1;
        com.yunke.rpa.uni.UiObject v4_8;
        String v0_8;
        String v0_1 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v14_1 = 2;
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                int v3_17 = com.yunke.rpa.api.By.a.X("com.tencent.wework:id/nll").w0(1);
                v6.d = 1;
                v0_8 = 1;
                v3_14 = com.yunke.rpa.uni.BySelector.m0(v3_17, 0, v6, 1, 0);
                if (v3_14 != v1_2) {
                    v3_1 = ((com.yunke.rpa.uni.UiObject) v3_14);
                    if (v3_1 != 0) {
                        if (v3_1 == 0) {
                            com.yunke.rpa.uni.UiObject v4_24 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v0_8), 0, v0_8, 0);
                            if ((v4_24 != null) && (!v4_24.isEmpty())) {
                                int v3_0 = v4_24.iterator();
                                com.yunke.rpa.uni.UiObject v4_0 = 0;
                                while (v3_0.hasNext()) {
                                    int v16_0;
                                    com.yunke.rpa.uni.UiObject v5_2 = ((com.yunke.rpa.uni.UiObject) v3_0.next());
                                    int v7_0 = v5_2.l();
                                    if (v4_0 != null) {
                                        int v8_0 = v4_0.l();
                                        int v12_0 = v7_0.top;
                                        v16_0 = v14_1;
                                        int v14_0 = v8_0.top;
                                        if ((v12_0 < v14_0) || ((v12_0 == v14_0) && (v7_0.right > v8_0.right))) {
                                            v4_0 = v5_2;
                                        }
                                    } else {
                                        v16_0 = v14_1;
                                    }
                                    v14_1 = v16_0;
                                }
                                v3_1 = v4_0;
                            }
                        }
                        if (v3_1 != 0) {
                            v6.d = 3;
                            if (com.yunke.rpa.uni.UiObject.w(v3_1, 0, 0, v6, 3, 0) != v1_2) {
                                v6.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询群历史按钮");
                                    v12_1 = 0;
                                    v6.a = v12_1;
                                    v6.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                        v3_10 = v12_1;
                                        com.yunke.rpa.uni.UiObject v4_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("查找聊天记录").w0(v0_8);
                                        v6.a = v3_10;
                                        v6.d = 6;
                                        v4_8 = v4_7.l0(1000, v6);
                                        if (v4_8 != v1_2) {
                                            com.yunke.rpa.api.By v17_1 = ((com.yunke.rpa.uni.UiObject) v4_8);
                                            if (v17_1 != null) {
                                                v6.d = 8;
                                                com.yunke.helper.script.util.WechatChattingManager$w v20_0 = v6;
                                                if (com.yunke.rpa.uni.UiObject.w(v17_1, 0, 0, v20_0, 3, 0) != v1_2) {
                                                    v6 = v20_0;
                                                    v6.d = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                        return 0;
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4603579539098121011)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), 1500);
                                                v6.a = v3_10;
                                                v6.d = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v1_2) {
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        int v3_20 = com.yunke.rpa.api.By.a.X("com.tencent.wework:id/nd7").w0(v0_8);
                        v6.d = 2;
                        v3_13 = com.yunke.rpa.uni.BySelector.m0(v3_20, 0, v6, 1, 0);
                        if (v3_13 != v1_2) {
                            v3_1 = ((com.yunke.rpa.uni.UiObject) v3_13);
                        } else {
                            return v1_2;
                        }
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_14 = v0_1;
                v0_8 = 1;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_13 = v0_1;
                v0_8 = 1;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 1;
                break;
            case 5:
                v3_10 = v6.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 1;
                break;
            case 6:
                v3_10 = v6.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_8 = v0_1;
                v0_8 = 1;
                break;
            case 7:
                v3_10 = v6.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v12_1 = (v3_10 + 1);
        if (v12_1 < 8) {
        } else {
            return "没找到";
        }
    }

    public final Object W(com.yunke.rpa.uni.UiObject p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        if (p2 == null) {
            return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(p1, com.yunke.helper.script.util.WechatChattingManager.b, p4);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p1));
        }
    }

    public final Object Y(kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.util.WechatChattingManager$x)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$x(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$x) p23);
            int v3_10 = ((com.yunke.helper.script.util.WechatChattingManager$x) p23).e;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$x) p23).e = (v3_10 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$x v6 = v2_1;
        int v3_8;
        Object v1_28;
        int v3_3;
        Object v1_14 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_14);
                Object v1_27 = com.yunke.rpa.api.By.a.z("更多信息").m("ImageView");
                v6.a = this;
                v6.e = 1;
                v1_14 = v1_27.l0(-1, v6);
                if (v1_14 != v2_2) {
                    v3_8 = this;
                    v1_28 = ((com.yunke.rpa.uni.UiObject) v1_14);
                    if (v1_28 != null) {
                        int v3_14 = v1_28;
                        if (v3_14 != 0) {
                            v6.a = 0;
                            v6.e = 4;
                            if (com.yunke.rpa.uni.UiObject.w(v3_14, 0, 0, v6, 3, 0) != v2_2) {
                                v6.e = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询群历史按钮");
                                    v3_3 = 0;
                                    v6.b = v3_3;
                                    v6.e = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                        Object v1_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("查找聊天记录").w0(1);
                                        v6.b = v3_3;
                                        v6.e = 7;
                                        v1_14 = v1_13.l0(1000, v6);
                                        if (v1_14 != v2_2) {
                                            com.yunke.rpa.api.By v15_1 = ((com.yunke.rpa.uni.UiObject) v1_14);
                                            if (v15_1 != null) {
                                                v6.e = 9;
                                                com.yunke.helper.script.util.WechatChattingManager$x v18_0 = v6;
                                                if (com.yunke.rpa.uni.UiObject.w(v15_1, 0, 0, v18_0, 3, 0) != v2_2) {
                                                    v6 = v18_0;
                                                    v6.e = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                        return 0;
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4603579539098121011)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), 1500);
                                                v6.b = v3_3;
                                                v6.e = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v2_2) {
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000");
                        Object v1_33 = com.yunke.rpa.api.By.a.z("聊天信息").m("ImageView");
                        v6.a = v3_8;
                        v6.e = 2;
                        v1_14 = v1_33.l0(-1, v6);
                        if (v1_14 != v2_2) {
                            v1_28 = ((com.yunke.rpa.uni.UiObject) v1_14);
                            if (v1_28 != null) {
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000---111");
                                int v3_12 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "ID_CHATTING_MORE");
                                Object v1_38 = com.yunke.rpa.api.By.a.X(v3_12).m("ImageView");
                                v6.a = 0;
                                v6.e = 3;
                                v1_14 = v1_38.l0(-1, v6);
                                if (v1_14 != v2_2) {
                                    v1_28 = ((com.yunke.rpa.uni.UiObject) v1_14);
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_8 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 6:
                v3_3 = v6.b;
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 7:
                v3_3 = v6.b;
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 8:
                v3_3 = v6.b;
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_14);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v3_3++;
        if (v3_3 < 8) {
        } else {
            return "没找到";
        }
    }

    public final Object a0(String p13, Boolean p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.util.WechatChattingManager$z)) {
            v0_3 = new com.yunke.helper.script.util.WechatChattingManager$z(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatChattingManager$z) p15);
            int v1_7 = ((com.yunke.helper.script.util.WechatChattingManager$z) p15).e;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$z) p15).e = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$z v4 = v0_3;
        Object v13_11;
        long v14_9;
        Object v15_4 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                if (p13.length() != 0) {
                    v4.a = p13;
                    v4.b = p14;
                    v4.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                        Object v15_9 = com.yunke.rpa.api.By.a.q("EditText");
                        v4.a = p13;
                        v4.b = p14;
                        v4.e = 2;
                        v15_4 = v15_9.l0(100, v4);
                        if (v15_4 != v0_1) {
                            v14_9 = p13;
                            v13_11 = p14;
                            if (v15_4 != null) {
                                Object v15_3 = com.yunke.rpa.api.By.a.q("EditText");
                                v4.a = v14_9;
                                v4.b = v13_11;
                                v4.e = 5;
                                v15_4 = v15_3.l0(1000, v4);
                                if (v15_4 != v0_1) {
                                    Object v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                    if (v15_5 == null) {
                                    } else {
                                        v4.a = v13_11;
                                        v4.b = 0;
                                        v4.e = 6;
                                        if (v15_5.N0(v14_9, v4) != v0_1) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_11, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                                            } else {
                                                Object v13_5 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1);
                                                v4.a = 0;
                                                v4.e = 7;
                                                v15_4 = v13_5.l0(3000, v4);
                                                if (v15_4 != v0_1) {
                                                    int v1_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                                    if (v1_5 == 0) {
                                                    } else {
                                                        v4.e = 8;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                Object v15_11 = com.yunke.rpa.api.By.a.z("切换到键盘");
                                v4.a = v14_9;
                                v4.b = v13_11;
                                v4.e = 3;
                                v15_4 = v15_11.l0(500, v4);
                                if (v15_4 != v0_1) {
                                    int v1_12 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                    if (v1_12 == 0) {
                                    } else {
                                        v4.a = v14_9;
                                        v4.b = v13_11;
                                        v4.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_12, 0, 0, v4, 3, 0) != v0_1) {
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return v0_1;
                    }
                } else {
                    return "";
                }
            case 1:
                p14 = ((Boolean) v4.b);
                p13 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v13_11 = ((Boolean) v4.b);
                v14_9 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                v13_11 = ((Boolean) v4.b);
                v14_9 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                v13_11 = ((Boolean) v4.b);
                v14_9 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                v13_11 = ((Boolean) v4.b);
                v14_9 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v13_11 = ((Boolean) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final Object c0(kotlin.coroutines.Continuation p3)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--scrollButton--");
        kotlin.Unit v3_2 = this.d0(1, p3);
        if (v3_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_2;
        }
    }

    public final Object e0(String p22, String p23, String p24, String p25, String p26, boolean p27, boolean p28, int p29, String p30, boolean p31, kotlin.coroutines.Continuation p32)
    {
        String v2_3;
        if (!(p32 instanceof com.yunke.helper.script.util.WechatChattingManager$b0)) {
            v2_3 = new com.yunke.helper.script.util.WechatChattingManager$b0(this, p32);
        } else {
            v2_3 = ((com.yunke.helper.script.util.WechatChattingManager$b0) p32);
            Object v3_8 = ((com.yunke.helper.script.util.WechatChattingManager$b0) p32).p;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$b0) p32).p = (v3_8 - -2147483648);
            }
        }
        int v4_7;
        int v11_11;
        Object v12_11;
        com.yunke.helper.script.util.WechatChattingManager v14_1;
        Object v15_10;
        Object v0_18;
        Object v13_7;
        com.yunke.helper.script.util.WechatChattingManager v14_3;
        String v7_1;
        Object v10_8;
        com.yunke.helper.script.util.WechatChattingManager v14_22;
        int v11_15;
        Object v10_9;
        com.yunke.helper.script.util.WechatChattingManager v14_23;
        com.yunke.helper.script.util.WechatChattingManager v14_5;
        Object v12_16;
        int v11_17;
        Object v10_11;
        Object v13_11;
        com.yunke.helper.script.util.WechatChattingManager v14_25;
        int v11_18;
        com.yunke.helper.script.util.WechatChattingManager v8_0;
        Object v12_18;
        com.yunke.helper.script.util.WechatChattingManager v14_8;
        int v11_1;
        Object v0_7;
        String v6_2;
        Object v12_1;
        Object v12_20;
        com.yunke.helper.script.util.WechatChattingManager v8_3;
        Object v12_21;
        int v1_6;
        int v11_4;
        Object v13_16;
        Object v3_0;
        int v4_1;
        Object v12_4;
        com.yunke.helper.script.util.WechatChattingManager v14_12;
        Object v10_0;
        Object v9_0;
        Object v15_3;
        Object v13_18;
        int v4_3;
        Object v9_2;
        int v11_7;
        int v5_0;
        Object v13_1;
        int v4_4;
        Object v12_7;
        Object v13_20;
        Object v15_6;
        Object v9_4;
        Object v10_4;
        Object v13_3;
        int v5_3;
        int v1_3 = v2_3.n;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_3.p) {
            case 0:
                String v6_4;
                kotlin.ResultKt.throwOnFailure(v1_3);
                int v1_8 = kotlin.text.StringsKt.trim(p22).toString();
                int v4_6 = kotlin.text.StringsKt.trim(p23).toString();
                int v5_5 = kotlin.text.StringsKt.trim(p24).toString();
                if (p26 == 0) {
                    v6_4 = "";
                } else {
                    v6_4 = kotlin.text.StringsKt.trim(p26).toString();
                    if (v6_4 == null) {
                    }
                }
                v2_3.a = this;
                v2_3.b = p22;
                v2_3.c = p23;
                v2_3.d = p24;
                v10_8 = p25;
                v2_3.e = p25;
                v11_15 = p30;
                v2_3.f = p30;
                v2_3.g = v1_8;
                v2_3.h = v4_6;
                v2_3.i = v5_5;
                v2_3.j = v6_4;
                v2_3.k = p27;
                v2_3.l = p28;
                v2_3.m = p31;
                v2_3.p = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v2_3) != v3_2) {
                    v15_10 = this;
                    v1_6 = v5_5;
                    v0_7 = v6_4;
                    v5_3 = p22;
                    v7_1 = p23;
                    v6_2 = p24;
                    v9_2 = p27;
                    v8_3 = p28;
                    v13_11 = v1_8;
                    v12_11 = v4_6;
                    v4_4 = p31;
                    int v18_0 = v3_2;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索好友---");
                    Object v3_5 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.util.WechatChattingManager v14_20 = new StringBuilder();
                    Object v28_1 = v4_4;
                    v14_20.append("---search---searchRemark---cusWxAlias");
                    v14_20.append(v5_3);
                    v14_20.append("---cusWxRemark");
                    v14_20.append(v7_1);
                    v14_20.append("------cusWxNickName");
                    v14_20.append(v6_2);
                    v14_20.append("---cusWxId");
                    v14_20.append(v10_8);
                    com.yunke.util.j.c(v3_5, v14_20.toString());
                    Object v3_7 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK, 0));
                    if (v3_7 == null) {
                        v4_1 = v28_1;
                        v3_0 = v2_3;
                        v5_0 = v18_0;
                        v10_4 = v0_7;
                        v14_12 = v11_15;
                        v11_11 = v1_6;
                        v3_0.a = v15_10;
                        v3_0.b = v14_12;
                        v3_0.c = v13_11;
                        v3_0.d = v12_11;
                        v3_0.e = v11_11;
                        v3_0.f = v10_4;
                        v3_0.g = 0;
                        v3_0.h = 0;
                        v3_0.i = 0;
                        v3_0.j = 0;
                        v3_0.k = v9_2;
                        v3_0.l = v8_3;
                        v3_0.m = v4_1;
                        v3_0.p = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_0) != v5_0) {
                            Object v0_12 = com.yunke.helper.script.Script.a;
                            if (v0_12.v()) {
                                if (!b3.h.d()) {
                                    com.yunke.util.j.c(v0_12.n(), "-----搜索失败---");
                                } else {
                                    com.yunke.util.j.c(v0_12.n(), "--clickTopSearch--000");
                                    v3_0.a = v15_10;
                                    v3_0.b = v14_12;
                                    v3_0.c = v13_11;
                                    v3_0.d = v12_11;
                                    v3_0.e = v11_11;
                                    v3_0.f = v10_4;
                                    v3_0.k = v9_2;
                                    v3_0.l = v8_3;
                                    v3_0.m = v4_1;
                                    v3_0.p = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_0) != v5_0) {
                                        v9_0 = v8_3;
                                        v8_0 = v15_10;
                                        v15_6 = v14_12;
                                        v14_8 = v13_11;
                                        v13_7 = v12_11;
                                        v12_7 = v11_11;
                                        v11_7 = v10_4;
                                        v10_0 = v9_2;
                                        Object v0_17 = com.yunke.helper.script.Script.a;
                                        if (v0_17.v()) {
                                            if (v11_7.length() <= 0) {
                                                v0_18 = v13_7;
                                                v13_3 = v14_8;
                                                if (v13_3.length() <= 0) {
                                                    v14_23 = v0_18;
                                                    v11_18 = v10_0;
                                                    v13_18 = v12_7;
                                                    v10_11 = v9_0;
                                                    v9_4 = v8_0;
                                                    if (v14_23.length() <= 0) {
                                                        v14_22 = v15_6;
                                                        Object v0_51 = com.yunke.helper.script.Script.a;
                                                        if (v0_51.v()) {
                                                            if (v13_18.length() <= 0) {
                                                                v4_3 = v11_18;
                                                                if (com.yunke.helper.script.Script.a.v()) {
                                                                    if (v4_3 == 0) {
                                                                        v9_2 = v4_3;
                                                                    } else {
                                                                        Object v0_65 = com.yunke.rpa.api.By.a.z("取消按钮").m("TextView");
                                                                        v3_0.a = 0;
                                                                        v3_0.b = 0;
                                                                        v3_0.c = 0;
                                                                        v3_0.d = 0;
                                                                        v3_0.e = 0;
                                                                        v3_0.f = 0;
                                                                        v3_0.k = v4_3;
                                                                        v3_0.p = 22;
                                                                        v1_3 = v0_65.l0(1000, v3_0);
                                                                        if (v1_3 != v5_0) {
                                                                            int v1_58 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                            if (v1_58 == 0) {
                                                                            } else {
                                                                                v3_0.p = 23;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v1_58, 0, 0, v3_0, 3, 0) != v5_0) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                } else {
                                                                                    return v5_0;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v5_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                int v1_39 = v0_51.n();
                                                                String v2_18 = new StringBuilder();
                                                                v2_18.append("--clickTopSearch--cusWxNickName--");
                                                                v2_18.append(v13_18);
                                                                com.yunke.util.j.c(v1_39, v2_18.toString());
                                                                if (v10_11 == null) {
                                                                    v12_18 = v13_18;
                                                                } else {
                                                                    v12_18 = v9_4.z(v13_18);
                                                                }
                                                                Object v0_52 = v0_51.n();
                                                                int v1_42 = new StringBuilder();
                                                                v1_42.append("昵称搜索处理: 原始=\"");
                                                                v1_42.append(v13_18);
                                                                v1_42.append("\", 搜索用=\"");
                                                                v1_42.append(v12_18);
                                                                v1_42.append("\", 来自通知=");
                                                                v1_42.append(v10_11);
                                                                com.yunke.util.j.a(v0_52, v1_42.toString());
                                                                v3_0.a = v14_22;
                                                                v3_0.b = v13_18;
                                                                v3_0.c = v12_18;
                                                                v3_0.d = 0;
                                                                v3_0.e = 0;
                                                                v3_0.f = 0;
                                                                v3_0.k = v11_18;
                                                                v3_0.l = v10_11;
                                                                v3_0.m = v4_1;
                                                                v3_0.p = 16;
                                                                if (com.yunke.helper.script.WechatGetCustomerInfoScript.a.c(v12_18, v3_0) != v5_0) {
                                                                    v3_0.a = v14_22;
                                                                    v3_0.b = v13_18;
                                                                    v3_0.c = v12_18;
                                                                    v3_0.k = v11_18;
                                                                    v3_0.l = v10_11;
                                                                    v3_0.p = 17;
                                                                    int v24_5 = v10_11;
                                                                    v1_3 = com.yunke.helper.script.util.WechatScriptUtil.a.p0(v12_18, v24_5, v13_18, v14_22, v4_1, v3_0);
                                                                    v4_7 = v24_5;
                                                                    if (v1_3 != v5_0) {
                                                                        v10_9 = v11_18;
                                                                        v11_17 = v12_18;
                                                                        v12_16 = v13_18;
                                                                        v13_16 = v14_22;
                                                                        int v1_47 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                        if (v1_47 == 0) {
                                                                            v3_0.a = 0;
                                                                            v3_0.b = 0;
                                                                            v3_0.c = 0;
                                                                            v3_0.k = v10_9;
                                                                            v3_0.p = 19;
                                                                            v1_3 = com.yunke.helper.script.util.WechatScriptUtil.a.s0("昵称", v11_17, v4_7, v12_16, v13_16, v3_0);
                                                                            if (v1_3 != v5_0) {
                                                                                v4_3 = v10_9;
                                                                                int v1_51 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                                if (v1_51 == 0) {
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("昵称搜索异常，准备查找中");
                                                                                    v3_0.k = v4_3;
                                                                                    v3_0.p = 21;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_0) != v5_0) {
                                                                                    } else {
                                                                                        return v5_0;
                                                                                    }
                                                                                } else {
                                                                                    v3_0.p = 20;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v1_51, 0, 0, v3_0, 3, 0) != v5_0) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    } else {
                                                                                        return v5_0;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v5_0;
                                                                            }
                                                                        } else {
                                                                            v3_0.a = 0;
                                                                            v3_0.b = 0;
                                                                            v3_0.c = 0;
                                                                            v3_0.p = 18;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v1_47, 0, 0, v3_0, 3, 0) != v5_0) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                                return v5_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v5_0;
                                                                    }
                                                                } else {
                                                                    return v5_0;
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        Object v0_40 = com.yunke.helper.script.Script.a.n();
                                                        int v1_29 = new StringBuilder();
                                                        v1_29.append("--clickTopSearch--cusWxRemark--");
                                                        v1_29.append(v14_23);
                                                        com.yunke.util.j.c(v0_40, v1_29.toString());
                                                        if (v10_11 == null) {
                                                            v12_21 = v14_23;
                                                        } else {
                                                            v12_21 = v9_4.z(v14_23);
                                                        }
                                                        v3_0.a = v9_4;
                                                        v3_0.b = v15_6;
                                                        v3_0.c = v14_23;
                                                        v3_0.d = v13_18;
                                                        v3_0.e = v12_21;
                                                        v3_0.f = 0;
                                                        v3_0.k = v11_18;
                                                        v3_0.l = v10_11;
                                                        v3_0.m = v4_1;
                                                        v3_0.p = 12;
                                                        if (com.yunke.helper.script.WechatGetCustomerInfoScript.a.c(v12_21, v3_0) != v5_0) {
                                                            if (com.yunke.helper.script.Script.a.v()) {
                                                                v3_0.a = v9_4;
                                                                v3_0.b = v15_6;
                                                                v3_0.c = v13_18;
                                                                v3_0.d = 0;
                                                                v3_0.e = 0;
                                                                v3_0.k = v11_18;
                                                                v3_0.l = v10_11;
                                                                v3_0.m = v4_1;
                                                                v3_0.p = 13;
                                                                v1_3 = com.yunke.helper.script.util.WechatScriptUtil.a.p0(v12_21, v10_11, v14_23, v15_6, v4_1, v3_0);
                                                                if (v1_3 != v5_0) {
                                                                    v14_25 = v9_4;
                                                                    v12_20 = v13_18;
                                                                    v13_20 = v15_6;
                                                                    int v1_35 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                    if (v1_35 == 0) {
                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("备注搜索异常，准备搜索昵称");
                                                                        v3_0.a = v14_25;
                                                                        v3_0.b = v13_20;
                                                                        v3_0.c = v12_20;
                                                                        v3_0.k = v11_18;
                                                                        v3_0.l = v10_11;
                                                                        v3_0.m = v4_1;
                                                                        v3_0.p = 15;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_0) != v5_0) {
                                                                            v9_4 = v14_25;
                                                                            v14_22 = v13_20;
                                                                            v13_18 = v12_20;
                                                                        } else {
                                                                            return v5_0;
                                                                        }
                                                                    } else {
                                                                        v3_0.a = 0;
                                                                        v3_0.b = 0;
                                                                        v3_0.c = 0;
                                                                        v3_0.p = 14;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v1_35, 0, 0, v3_0, 3, 0) != v5_0) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        } else {
                                                                            return v5_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v5_0;
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            return v5_0;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--clickTopSearch--111");
                                                    v3_0.a = v8_0;
                                                    v3_0.b = v15_6;
                                                    v3_0.c = v13_3;
                                                    v3_0.d = v0_18;
                                                    v3_0.e = v12_7;
                                                    v3_0.f = 0;
                                                    v3_0.k = v10_0;
                                                    v3_0.l = v9_0;
                                                    v3_0.m = v4_1;
                                                    v3_0.p = 9;
                                                    if (com.yunke.helper.script.WechatGetCustomerInfoScript.a.c(v13_3, v3_0) != v5_0) {
                                                        v11_1 = v12_7;
                                                        v14_3 = v15_6;
                                                        v12_1 = v0_18;
                                                        Object v0_30 = com.yunke.helper.script.util.WechatScriptUtil.a.w0(v13_3, v14_3);
                                                        if (v0_30 == null) {
                                                            if (com.yunke.helper.script.Script.a.v()) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("微信号搜索异常，准备搜索昵称/备注");
                                                                v3_0.a = v8_0;
                                                                v3_0.b = v14_3;
                                                                v3_0.c = v12_1;
                                                                v3_0.d = v11_1;
                                                                v3_0.e = 0;
                                                                v3_0.k = v10_0;
                                                                v3_0.l = v9_0;
                                                                v3_0.m = v4_1;
                                                                v3_0.p = 11;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v3_0) != v5_0) {
                                                                    v13_1 = v14_3;
                                                                    v14_1 = v8_0;
                                                                    v15_6 = v13_1;
                                                                    v13_18 = v11_1;
                                                                    v11_18 = v10_0;
                                                                    v10_11 = v9_0;
                                                                    v9_4 = v14_1;
                                                                    v14_23 = v12_1;
                                                                } else {
                                                                    return v5_0;
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            v3_0.a = 0;
                                                            v3_0.b = 0;
                                                            v3_0.c = 0;
                                                            v3_0.d = 0;
                                                            v3_0.e = 0;
                                                            v3_0.p = 10;
                                                            if (com.yunke.rpa.uni.UiObject.B(v0_30, 0, 0, v3_0, 3, 0) != v5_0) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            } else {
                                                                return v5_0;
                                                            }
                                                        }
                                                    } else {
                                                        return v5_0;
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.c(v0_17.n(), "--clickTopSearch--cusPhone");
                                                v3_0.a = v8_0;
                                                v3_0.b = v15_6;
                                                v3_0.c = v14_8;
                                                v3_0.d = v13_7;
                                                v3_0.e = v12_7;
                                                v3_0.f = v11_7;
                                                v3_0.k = v10_0;
                                                v3_0.l = v9_0;
                                                v3_0.m = v4_1;
                                                v3_0.p = 5;
                                                if (com.yunke.helper.script.WechatGetCustomerInfoScript.a.c(v11_7, v3_0) != v5_0) {
                                                    v3_0.a = v8_0;
                                                    v3_0.b = v15_6;
                                                    v3_0.c = v14_8;
                                                    v3_0.d = v13_7;
                                                    v3_0.e = v12_7;
                                                    v3_0.f = 0;
                                                    v3_0.k = v10_0;
                                                    v3_0.l = v9_0;
                                                    v3_0.m = v4_1;
                                                    v3_0.p = 6;
                                                    v1_3 = com.yunke.helper.script.util.WechatScriptUtil.t0(com.yunke.helper.script.util.WechatScriptUtil.a, "手机号", v11_7, 0, 0, 0, v3_0, 28, 0);
                                                    if (v1_3 != v5_0) {
                                                        v11_4 = v12_7;
                                                        v12_4 = v13_7;
                                                        v13_3 = v14_8;
                                                        v14_5 = v15_6;
                                                        v15_3 = v8_0;
                                                        int v1_20 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                        if (v1_20 == 0) {
                                                            if (com.yunke.helper.script.Script.a.v()) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("手机号搜索异常，准备搜索微信号");
                                                                v3_0.a = v15_3;
                                                                v3_0.b = v14_5;
                                                                v3_0.c = v13_3;
                                                                v3_0.d = v12_4;
                                                                v3_0.e = v11_4;
                                                                v3_0.k = v10_0;
                                                                v3_0.l = v9_0;
                                                                v3_0.m = v4_1;
                                                                v3_0.p = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v3_0) != v5_0) {
                                                                    v0_18 = v12_4;
                                                                    v8_0 = v15_3;
                                                                    v12_7 = v11_4;
                                                                    v15_6 = v14_5;
                                                                } else {
                                                                    return v5_0;
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            v3_0.a = 0;
                                                            v3_0.b = 0;
                                                            v3_0.c = 0;
                                                            v3_0.d = 0;
                                                            v3_0.e = 0;
                                                            v3_0.p = 7;
                                                            if (com.yunke.rpa.uni.UiObject.B(v1_20, 0, 0, v3_0, 3, 0) != v5_0) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            } else {
                                                                return v5_0;
                                                            }
                                                        }
                                                    } else {
                                                        return v5_0;
                                                    }
                                                } else {
                                                    return v5_0;
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v5_0;
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return v5_0;
                        }
                    } else {
                        v2_3.a = v15_10;
                        v2_3.b = v11_15;
                        v2_3.c = v13_11;
                        v2_3.d = v12_11;
                        v2_3.e = v1_6;
                        v2_3.f = v0_7;
                        v2_3.g = 0;
                        v2_3.h = 0;
                        v2_3.i = 0;
                        v2_3.j = 0;
                        v2_3.k = v9_2;
                        v2_3.l = v8_3;
                        v4_1 = v28_1;
                        v2_3.m = v4_1;
                        v2_3.p = 2;
                        Object v25_2 = v2_3;
                        v3_0 = v25_2;
                        v5_0 = v18_0;
                        if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v25_2, 3, 0) != v5_0) {
                            v10_4 = v0_7;
                            v14_12 = v11_15;
                            v11_11 = v1_6;
                        } else {
                            return v5_0;
                        }
                    }
                } else {
                    v5_0 = v3_2;
                    return v5_0;
                }
            case 1:
                v4_4 = v2_3.m;
                v8_3 = v2_3.l;
                v9_2 = v2_3.k;
                Object v10_7 = ((String) v2_3.j);
                int v11_14 = ((String) v2_3.i);
                v12_11 = ((String) v2_3.h);
                v13_11 = ((String) v2_3.g);
                com.yunke.helper.script.util.WechatChattingManager v14_15 = ((String) v2_3.f);
                Object v15_13 = ((String) v2_3.e);
                v6_2 = ((String) v2_3.d);
                v7_1 = ((String) v2_3.c);
                v5_3 = ((String) v2_3.b);
                int v1_5 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v0_7 = v10_7;
                v10_8 = v15_13;
                v15_10 = v1_5;
                v1_6 = v11_14;
                v11_15 = v14_15;
                break;
            case 2:
                v4_1 = v2_3.m;
                v8_3 = v2_3.l;
                v9_2 = v2_3.k;
                v10_4 = ((String) v2_3.f);
                v11_11 = ((String) v2_3.e);
                v12_11 = ((String) v2_3.d);
                v13_11 = ((String) v2_3.c);
                v14_12 = ((String) v2_3.b);
                v15_10 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 3:
                v4_1 = v2_3.m;
                v8_3 = v2_3.l;
                v9_2 = v2_3.k;
                v10_4 = ((String) v2_3.f);
                v11_11 = ((String) v2_3.e);
                v12_11 = ((String) v2_3.d);
                v13_11 = ((String) v2_3.c);
                v14_12 = ((String) v2_3.b);
                v15_10 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 4:
                v4_1 = v2_3.m;
                com.yunke.helper.script.util.WechatChattingManager v8_2 = v2_3.l;
                Object v9_1 = v2_3.k;
                Object v10_2 = ((String) v2_3.f);
                int v11_9 = ((String) v2_3.e);
                Object v12_9 = ((String) v2_3.d);
                Object v13_9 = ((String) v2_3.c);
                com.yunke.helper.script.util.WechatChattingManager v14_10 = ((String) v2_3.b);
                Object v15_8 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_0 = v8_2;
                v8_0 = v15_8;
                v15_6 = v14_10;
                v14_8 = v13_9;
                v13_7 = v12_9;
                v12_7 = v11_9;
                v11_7 = v10_2;
                v10_0 = v9_1;
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 5:
                v4_1 = v2_3.m;
                v9_0 = v2_3.l;
                v10_0 = v2_3.k;
                v11_7 = ((String) v2_3.f);
                v12_7 = ((String) v2_3.e);
                v13_7 = ((String) v2_3.d);
                v14_8 = ((String) v2_3.c);
                v15_6 = ((String) v2_3.b);
                v8_0 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 6:
                v4_1 = v2_3.m;
                v9_0 = v2_3.l;
                v10_0 = v2_3.k;
                v11_4 = ((String) v2_3.e);
                v12_4 = ((String) v2_3.d);
                v13_3 = ((String) v2_3.c);
                v14_5 = ((String) v2_3.b);
                v15_3 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 8:
                v4_1 = v2_3.m;
                v9_0 = v2_3.l;
                v10_0 = v2_3.k;
                v11_4 = ((String) v2_3.e);
                v12_4 = ((String) v2_3.d);
                v13_3 = ((String) v2_3.c);
                v14_5 = ((String) v2_3.b);
                v15_3 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 9:
                v4_1 = v2_3.m;
                v9_0 = v2_3.l;
                v10_0 = v2_3.k;
                v11_1 = ((String) v2_3.e);
                v12_1 = ((String) v2_3.d);
                v13_3 = ((String) v2_3.c);
                v14_3 = ((String) v2_3.b);
                Object v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v8_0 = v15_1;
                v3_0 = v2_3;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 11:
                v4_1 = v2_3.m;
                v9_0 = v2_3.l;
                v10_0 = v2_3.k;
                v11_1 = ((String) v2_3.d);
                v12_1 = ((String) v2_3.c);
                v13_1 = ((String) v2_3.b);
                v14_1 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 12:
                v4_1 = v2_3.m;
                v10_11 = v2_3.l;
                v11_18 = v2_3.k;
                v12_21 = ((String) v2_3.e);
                v13_18 = ((String) v2_3.d);
                v14_23 = ((String) v2_3.c);
                v15_6 = ((String) v2_3.b);
                v9_4 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 13:
                v4_1 = v2_3.m;
                v10_11 = v2_3.l;
                v11_18 = v2_3.k;
                v12_20 = ((String) v2_3.c);
                v13_20 = ((String) v2_3.b);
                v14_25 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 15:
                v4_1 = v2_3.m;
                v10_11 = v2_3.l;
                v11_18 = v2_3.k;
                v12_20 = ((String) v2_3.c);
                v13_20 = ((String) v2_3.b);
                v14_25 = ((com.yunke.helper.script.util.WechatChattingManager) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 16:
                v4_1 = v2_3.m;
                v10_11 = v2_3.l;
                v11_18 = v2_3.k;
                v12_18 = ((String) v2_3.c);
                v13_18 = ((String) v2_3.b);
                v14_22 = ((String) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 17:
                v4_7 = v2_3.l;
                v10_9 = v2_3.k;
                v11_17 = ((String) v2_3.c);
                v12_16 = ((String) v2_3.b);
                v13_16 = ((String) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 19:
                v4_3 = v2_3.k;
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 21:
                v4_3 = v2_3.k;
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 22:
                v4_3 = v2_3.k;
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_0 = v3_2;
                v3_0 = v2_3;
                break;
            case 23:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v9_2 != null) {
            com.yunke.rpa.api.By.a.f();
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object g0(com.yunke.repository.model.WeWorkSendChooseModel p17, int p18, boolean p19, boolean p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.util.WechatChattingManager$c0)) {
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$c0(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$c0) p21);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$c0) p21).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$c0) p21).h = (v2_2 - -2147483648);
            }
        }
        boolean v6_0 = v1_1;
        int v3_8;
        com.yunke.rpa.uni.UiObject v5_1;
        com.yunke.rpa.uni.UiObject v8_1;
        String v4_1;
        long v13_0;
        com.yunke.rpa.uni.UiObject v7_2;
        com.yunke.rpa.uni.UiObject v14;
        int v3_2;
        com.yunke.rpa.uni.UiObject v5_4;
        com.yunke.rpa.uni.UiObject v7_3;
        com.yunke.rpa.uni.UiObject v15;
        Object v0_20;
        Object v0_1 = v6_0.f;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_20 = p17;
                v6_0.a = p17;
                v3_8 = p18;
                v6_0.c = p18;
                v4_1 = p19;
                v6_0.d = p19;
                v5_4 = p20;
                v6_0.e = p20;
                v6_0.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                    com.yunke.rpa.uni.UiObject v7_17 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                    v6_0.a = v0_20;
                    v6_0.c = v3_8;
                    v6_0.d = v4_1;
                    v6_0.e = v5_4;
                    v6_0.h = 2;
                    com.yunke.rpa.uni.UiObject v7_0 = v7_17.l0(50, v6_0);
                    if (v7_0 != v1_2) {
                        v15 = v0_20;
                        v14 = v3_8;
                        v13_0 = v5_4;
                        v0_1 = v7_0;
                        int v3_1 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v3_1 == 0) {
                            return 0;
                        } else {
                            v6_0.a = v15;
                            v6_0.b = v3_1;
                            v6_0.c = v14;
                            v6_0.d = v4_1;
                            v6_0.e = v13_0;
                            v6_0.h = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v3_1, v4_1, 0, v6_0, 2, 0) != v1_2) {
                                v7_2 = v3_1;
                                v3_2 = v13_0;
                                v5_1 = v14;
                                v8_1 = v15;
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了输入框");
                                v6_0.a = v8_1;
                                v6_0.b = v7_2;
                                v6_0.c = v5_1;
                                v6_0.d = v4_1;
                                v6_0.e = v3_2;
                                v6_0.h = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v1_2) {
                                    if (v4_1 == null) {
                                        v7_2.L0(v8_1.getContent(), 0, 1);
                                    } else {
                                        v7_2.H0(v8_1.getContent());
                                    }
                                    v6_0.a = v8_1;
                                    v6_0.b = 0;
                                    v6_0.c = v5_1;
                                    v6_0.d = v4_1;
                                    v6_0.e = v3_2;
                                    v6_0.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v1_2) {
                                        v7_3 = v8_1;
                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v4_1, 0, 2, 0);
                                        v6_0.a = v7_3;
                                        v6_0.c = v5_1;
                                        v6_0.d = v4_1;
                                        v6_0.e = v3_2;
                                        v6_0.h = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v1_2) {
                                            Object v0_15 = v7_3;
                                            com.yunke.rpa.uni.UiObject v7_4 = v3_2;
                                            v6_0.a = 0;
                                            v6_0.h = 7;
                                            v0_1 = com.yunke.helper.script.util.WechatChattingManager.a.O(v0_15, v5_1, v4_1, v7_4, v6_0);
                                            if (v0_1 != v1_2) {
                                                return ((com.yunke.rpa.uni.UiObject) v0_1);
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                int v3_7 = v6_0.e;
                v4_1 = v6_0.d;
                com.yunke.rpa.uni.UiObject v5_3 = v6_0.c;
                com.yunke.rpa.uni.UiObject v7_12 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_4 = v3_7;
                v3_8 = v5_3;
                v0_20 = v7_12;
                break;
            case 2:
                int v3_5 = v6_0.e;
                v4_1 = v6_0.d;
                com.yunke.rpa.uni.UiObject v5_2 = v6_0.c;
                com.yunke.rpa.uni.UiObject v7_10 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_0 = v3_5;
                v14 = v5_2;
                v15 = v7_10;
                break;
            case 3:
                v3_2 = v6_0.e;
                v4_1 = v6_0.d;
                v5_1 = v6_0.c;
                v7_2 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_1 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v3_2 = v6_0.e;
                v4_1 = v6_0.d;
                v5_1 = v6_0.c;
                v7_2 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_1 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v3_2 = v6_0.e;
                v4_1 = v6_0.d;
                v5_1 = v6_0.c;
                v7_3 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v3_2 = v6_0.e;
                v4_1 = v6_0.d;
                v5_1 = v6_0.c;
                v7_3 = ((com.yunke.repository.model.WeWorkSendChooseModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return ((com.yunke.rpa.uni.UiObject) v0_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object h(kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.util.WechatChattingManager$a v0_2;
        if (!(p13 instanceof com.yunke.helper.script.util.WechatChattingManager$a)) {
            v0_2 = new com.yunke.helper.script.util.WechatChattingManager$a(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatChattingManager$a) p13);
            Object v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$a) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$a) p13).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        kotlin.Unit v13_2;
        kotlin.Unit v13_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v13_2 = 0;
            v2_1 = (v13_2 + 1);
            v0_2.a = v2_1;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                com.yunke.helper.script.util.WechatChattingManager$a v9 = v0_2;
                long v6_1 = com.yunke.rpa.api.By.a.X("com.tencent.wework:id/nll").w0(1);
                v9.a = v2_1;
                v9.d = 2;
                v13_1 = com.yunke.rpa.uni.BySelector.m0(v6_1, 0, v9, 1, 0);
                if (v13_1 != v1_1) {
                    v0_2 = v9;
                    if (((com.yunke.rpa.uni.UiObject) v13_1) == null) {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v2_1;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = v0_2.a;
                        kotlin.ResultKt.throwOnFailure(v13_1);
                        v13_2 = v2_1;
                        if (v13_2 < 5) {
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object i(boolean p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.util.WechatChattingManager$b v0_2;
        if (!(p10 instanceof com.yunke.helper.script.util.WechatChattingManager$b)) {
            v0_2 = new com.yunke.helper.script.util.WechatChattingManager$b(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatChattingManager$b) p10);
            Object v1_2 = ((com.yunke.helper.script.util.WechatChattingManager$b) p10).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$b) p10).f = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v9_1;
        String v10_2;
        int v2_1;
        String v10_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v10_2 = p9;
            v9_1 = 0;
            v2_1 = 2;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v9_1 = v0_2.c;
                v2_1 = v0_2.b;
                Object v6_0 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v10_1);
                v10_2 = v6_0;
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v10_2, 0, 2, 0);
                v9_1++;
            }
        }
        if (v9_1 >= v2_1) {
            return kotlin.Unit.INSTANCE;
        } else {
            v0_2.a = v10_2;
            v0_2.b = v2_1;
            v0_2.c = v9_1;
            v0_2.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    public final Object k(kotlin.coroutines.Continuation p17)
    {
        com.yunke.helper.script.util.WechatChattingManager v2_0;
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.util.WechatChattingManager$c)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$c(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$c) p17);
            com.yunke.helper.script.util.WechatChattingManager v2_2 = ((com.yunke.helper.script.util.WechatChattingManager$c) p17).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$c) p17).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.util.WechatChattingManager v14_1;
        com.yunke.helper.script.util.WechatChattingManager v4_1;
        com.yunke.helper.script.util.WechatChattingManager v4_2;
        int v0_13;
        int v0_4;
        int v0_3 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatChattingManager v4_0 = v1_1.f;
        int v5_2 = 0;
        int v6 = 4;
        int v7_1 = 3;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v0_13 = 0;
            v4_1 = v2_0;
            int v0_16 = (v0_13 + 1);
            v1_1.a = v4_1;
            v1_1.c = v0_16;
            v1_1.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                v14_1 = v4_1;
                v4_2 = v0_16;
                int v0_19 = com.yunke.rpa.api.By.a.z("更多信息").m("ImageView");
                v1_1.a = v14_1;
                v1_1.c = v4_2;
                v1_1.f = 2;
                v0_3 = v0_19.l0(-1, v1_1);
                if (v0_3 != v3_0) {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_4 != 0) {
                        if (v0_4 == 0) {
                            com.yunke.rpa.api.By.a.f();
                            v1_1.a = v14_1;
                            v1_1.b = v5_2;
                            v1_1.c = v4_2;
                            v1_1.f = 5;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) == v3_0) {
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000");
                        int v0_2 = com.yunke.rpa.api.By.a.z("聊天信息").m("ImageView");
                        v1_1.a = v14_1;
                        v1_1.b = v14_1;
                        v1_1.c = v4_2;
                        v1_1.f = v7_1;
                        v0_3 = v0_2.l0(-1, v1_1);
                        if (v0_3 != v3_0) {
                            v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                            if (v0_4 != 0) {
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000---111");
                                String v15_1 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "ID_CHATTING_MORE");
                                int v0_9 = com.yunke.rpa.api.By.a.X(v15_1).m("ImageView");
                                v1_1.a = v14_1;
                                v1_1.b = v5_2;
                                v1_1.c = v4_2;
                                v1_1.f = v6;
                                v0_3 = v0_9.l0(-1, v1_1);
                                if (v0_3 != v3_0) {
                                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_1.c;
                v14_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_1.c;
                    v14_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                } else {
                    if (v4_0 == 3) {
                        v4_2 = v1_1.c;
                        v14_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } else {
                        if (v4_0 == 4) {
                            v4_2 = v1_1.c;
                            v14_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_3);
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v4_2 = v1_1.c;
                                v14_1 = ((com.yunke.helper.script.util.WechatChattingManager) v1_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_3);
                                if (v4_2 < 5) {
                                    v0_13 = v4_2;
                                    v4_1 = v14_1;
                                    v5_2 = 0;
                                    v6 = 4;
                                    v7_1 = 3;
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object k0(String p22, Boolean p23, boolean p24, boolean p25, com.yunke.repository.db.table.AggregateChatModel p26, kotlin.coroutines.Continuation p27)
    {
        String v2_1;
        if (!(p27 instanceof com.yunke.helper.script.util.WechatChattingManager$e0)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$e0(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$e0) p27);
            com.yunke.helper.script.util.WechatChattingManager v3_2 = ((com.yunke.helper.script.util.WechatChattingManager$e0) p27).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$e0) p27).h = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$e0 v8 = v2_1;
        Object v1_30;
        int v4_4;
        int v4_23;
        int v5_18;
        int v5_1;
        int v4_26;
        com.yunke.helper.script.util.WechatChattingManager v6_12;
        int v10_3;
        int v11_2;
        int v10_21;
        int v5_3;
        int v4_10;
        int v10_6;
        int v11_5;
        int v5_6;
        String v0_1;
        int v11_25;
        int v4_14;
        String v14_14;
        int v11_7;
        String v0_3;
        int v11_26;
        Object v1_42;
        Boolean v13_0;
        int v12_0;
        int v10_30;
        int v4_0;
        String v0_7;
        int v15_1;
        int v10_31;
        int v4_1;
        int v12_2;
        int v4_20;
        int v10_15;
        int v5_15;
        Object v1_1 = v8.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_12 = 2;
        switch (v8.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                Object v1_3 = com.yunke.helper.script.Script.a.n();
                int v4_6 = new StringBuilder();
                v4_6.append("sendText------");
                v4_6.append(p23);
                v4_6.append("---");
                com.yunke.util.j.c(v1_3, v4_6.toString());
                com.yunke.helper.ui.windows.Windows.a.d0(0);
                v8.a = p22;
                v8.b = p23;
                v4_4 = p26;
                v8.c = p26;
                v10_21 = p24;
                v8.d = p24;
                v8.e = p25;
                v8.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v8) != v2_2) {
                    v11_7 = p23;
                    v0_1 = p25;
                    v12_2 = p22;
                    Object v1_8 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                    v8.a = v12_2;
                    v8.b = v11_7;
                    v8.c = v4_4;
                    v8.d = v10_21;
                    v8.e = v0_1;
                    v8.h = 2;
                    v1_1 = v1_8.l0(100, v8);
                    if (v1_1 != v2_2) {
                        v10_15 = v4_4;
                        v4_1 = v10_21;
                        if (v1_1 != null) {
                            Object v1_17 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                            v8.a = v12_2;
                            v8.b = v11_7;
                            v8.c = v10_15;
                            v8.d = v4_1;
                            v8.e = v0_1;
                            v8.h = 6;
                            v1_1 = v1_17.l0(50, v8);
                            if (v1_1 != v2_2) {
                                v11_5 = v10_15;
                                v10_6 = v11_7;
                                v15_1 = v12_2;
                                if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                    v5_6 = v11_5;
                                    Object v1_34 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                    v8.a = v15_1;
                                    v8.b = v10_6;
                                    v8.c = v5_6;
                                    v8.d = v4_1;
                                    v8.e = v0_1;
                                    v8.h = 10;
                                    v1_1 = v1_34.l0(50, v8);
                                    if (v1_1 != v2_2) {
                                        Object v1_35 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                        if (v1_35 == null) {
                                            v12_0 = 1;
                                            v14_14 = 0;
                                        } else {
                                            v8.a = v15_1;
                                            v8.b = v10_6;
                                            v8.c = v5_6;
                                            v8.d = v4_1;
                                            v8.e = v0_1;
                                            v8.h = 11;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_35, v4_1, 0, v8, 2, 0) != v2_2) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了输入框");
                                                v8.a = v15_1;
                                                v8.b = v10_6;
                                                v8.c = v5_6;
                                                v8.d = v4_1;
                                                v8.e = v0_1;
                                                v8.h = 12;
                                                if (kotlinx.coroutines.DelayKt.delay(2500, v8) != v2_2) {
                                                    Object v1_41 = v4_1;
                                                    int v11_24 = v10_6;
                                                    int v4_12;
                                                    int v5_16;
                                                    if (v5_6 == 0) {
                                                        v4_12 = v5_6;
                                                        v5_16 = 0;
                                                    } else {
                                                        v5_16 = v5_6.getSendName();
                                                        v4_12 = v5_6;
                                                    }
                                                    int v4_15;
                                                    if (v4_12 == 0) {
                                                        v4_15 = 0;
                                                    } else {
                                                        v4_15 = v4_12.getSendCompanyName();
                                                    }
                                                    if (v1_41 == null) {
                                                        v12_0 = 1;
                                                        v8.a = v15_1;
                                                        v8.b = v11_24;
                                                        v8.c = 0;
                                                        v8.d = v1_41;
                                                        v8.e = v0_1;
                                                        v8.h = 14;
                                                        int v26_5 = v0_1;
                                                        String v0_8 = com.yunke.helper.script.util.WechatChattingManager.a.F(v5_16, v4_15, 0, v26_5, v8);
                                                        if (v0_8 != v2_2) {
                                                            v1_1 = v0_8;
                                                            v0_1 = v26_5;
                                                            v4_0 = v1_41;
                                                            v5_3 = v11_24;
                                                            v10_3 = v15_1;
                                                            v1_42 = ((String) v1_1);
                                                            if ((v1_42 != null) && (v1_42.length() != 0)) {
                                                                com.yunke.helper.script.util.WechatChattingManager v6_6 = new StringBuilder();
                                                                v6_6.append(v1_42);
                                                                v6_6.append(v10_3);
                                                                Object v1_43 = v6_6.toString();
                                                            } else {
                                                                v1_43 = v10_3;
                                                            }
                                                            com.yunke.helper.script.util.WechatChattingManager v6_9 = com.yunke.rpa.api.By.a.q("EditText").w0(v12_0);
                                                            v8.a = v10_3;
                                                            v8.b = v5_3;
                                                            v8.c = v1_43;
                                                            v8.d = v4_0;
                                                            v8.e = v0_1;
                                                            v8.h = 15;
                                                            com.yunke.helper.script.util.WechatChattingManager v6_10 = v6_9.l0(50, v8);
                                                            if (v6_10 != v2_2) {
                                                                v11_2 = v5_3;
                                                                v13_0 = v10_3;
                                                                v5_1 = v1_43;
                                                                v1_1 = v6_10;
                                                                com.yunke.helper.script.util.WechatChattingManager v6_11 = v4_0;
                                                                int v4_22 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                if (v4_22 == 0) {
                                                                    v4_23 = v6_11;
                                                                    v6_12 = 0;
                                                                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                    v8.a = v13_0;
                                                                    v8.b = v11_2;
                                                                    v8.c = v5_1;
                                                                    v8.d = v4_23;
                                                                    v8.e = v0_1;
                                                                    v8.h = 17;
                                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v8) != v2_2) {
                                                                        v10_31 = v11_2;
                                                                        v11_26 = v13_0;
                                                                        v8.a = v11_26;
                                                                        v8.b = v10_31;
                                                                        v8.c = 0;
                                                                        v8.d = v4_23;
                                                                        v8.h = 18;
                                                                        if (com.yunke.helper.script.util.WechatChattingManager.a.q0(v5_1, v4_23, v0_1, v8) != v2_2) {
                                                                            v0_7 = v4_23;
                                                                            v4_26 = v10_31;
                                                                            v5_18 = v11_26;
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_26, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0))) {
                                                                                v15_1 = v5_18;
                                                                                v14_14 = v12_0;
                                                                            } else {
                                                                                v8.a = v5_18;
                                                                                v8.b = 0;
                                                                                v8.d = v0_7;
                                                                                v8.h = 19;
                                                                                v1_1 = com.yunke.helper.script.util.WechatChattingManager.a.R(v0_7, v8);
                                                                                if (v1_1 != v2_2) {
                                                                                    String v14_17;
                                                                                    Object v1_52 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                    int v4_29 = com.yunke.helper.script.Script.a.n();
                                                                                    if (v1_52 == null) {
                                                                                        v14_17 = v6_12;
                                                                                    } else {
                                                                                        v14_17 = v12_0;
                                                                                    }
                                                                                    com.yunke.helper.script.util.WechatChattingManager v6_14 = new StringBuilder();
                                                                                    v6_14.append("button------");
                                                                                    v6_14.append(v14_17);
                                                                                    com.yunke.util.j.c(v4_29, v6_14.toString());
                                                                                    if (v1_52 == null) {
                                                                                        v4_20 = v1_52;
                                                                                        Object v1_54 = v4_20;
                                                                                        v8.a = v5_18;
                                                                                        v8.b = v1_54;
                                                                                        v8.d = v0_7;
                                                                                        v8.h = 21;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v2_2) {
                                                                                            v4_14 = v1_54;
                                                                                            v8.a = v5_18;
                                                                                            v8.b = v4_14;
                                                                                            v8.d = v0_7;
                                                                                            v8.h = 22;
                                                                                            Object v1_56 = com.yunke.helper.script.util.WechatChattingManager.a.R(v0_7, v8);
                                                                                            if (v1_56 != v2_2) {
                                                                                                v1_30 = v0_7;
                                                                                                v0_3 = v5_18;
                                                                                                v5_15 = v4_14;
                                                                                                v4_10 = v1_56;
                                                                                                if (v4_10 == 0) {
                                                                                                    v8.a = v0_3;
                                                                                                    v8.b = 0;
                                                                                                    v8.h = 24;
                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v8) != v2_2) {
                                                                                                        v8.a = v0_3;
                                                                                                        v8.h = 25;
                                                                                                        if (com.yunke.helper.script.util.WechatChattingManager.a.Z(v8) != v2_2) {
                                                                                                            Object v1_63 = com.yunke.helper.script.Script.a.n();
                                                                                                            String v2_6 = new StringBuilder();
                                                                                                            v2_6.append("sendText------成功--内容");
                                                                                                            v2_6.append(v0_3);
                                                                                                            com.yunke.util.j.c(v1_63, v2_6.toString());
                                                                                                            v15_1 = v0_3;
                                                                                                        } else {
                                                                                                            return v2_2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "button------再次点击下");
                                                                                                    if (v5_15 == 0) {
                                                                                                    } else {
                                                                                                        v8.a = v0_3;
                                                                                                        v8.b = 0;
                                                                                                        v8.h = 23;
                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v5_15, v1_30, 0, v8, 2, 0) != v2_2) {
                                                                                                        } else {
                                                                                                            return v2_2;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        v8.a = v5_18;
                                                                                        v8.b = v1_52;
                                                                                        v8.d = v0_7;
                                                                                        v8.h = 20;
                                                                                        int v23_6 = v0_7;
                                                                                        com.yunke.helper.script.util.WechatChattingManager v22_6 = v1_52;
                                                                                        v4_20 = v22_6;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v22_6, v23_6, 0, v8, 2, 0) != v2_2) {
                                                                                            v0_7 = v23_6;
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    v8.a = v13_0;
                                                                    v8.b = v11_2;
                                                                    v8.c = v5_1;
                                                                    v8.d = v6_11;
                                                                    v8.e = v0_1;
                                                                    v8.h = 16;
                                                                    if (com.yunke.rpa.uni.UiObject.P0(v4_22, v5_1, v6_11, 0, v8, 4, 0) != v2_2) {
                                                                        v4_23 = v6_11;
                                                                        v10_30 = v11_2;
                                                                        v11_25 = v13_0;
                                                                        v13_0 = v11_25;
                                                                        v11_2 = v10_30;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        v8.a = v15_1;
                                                        v8.b = v11_24;
                                                        v8.c = 0;
                                                        v8.d = v1_41;
                                                        v8.e = v0_1;
                                                        v8.h = 13;
                                                        v12_0 = 1;
                                                        int v4_18 = com.yunke.helper.script.util.WechatChattingManager.E(com.yunke.helper.script.util.WechatChattingManager.a, v5_16, 0, 0, v8, 6, 0);
                                                        if (v4_18 != v2_2) {
                                                            v4_0 = v1_41;
                                                            v1_1 = v4_18;
                                                            v5_3 = v11_24;
                                                            v10_3 = v15_1;
                                                            v1_42 = ((String) v1_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    int v12_10;
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "找到了输入框1");
                                    if (v11_5 == 0) {
                                        v12_10 = 0;
                                    } else {
                                        Object v1_23;
                                        if (android.text.TextUtils.isEmpty(v11_5.getQuoteInfo())) {
                                            v1_23 = 0;
                                        } else {
                                            v1_23 = v11_5;
                                        }
                                        if (v1_23 == null) {
                                        } else {
                                            v12_10 = new com.yunke.repository.model.WeWorkSendChooseModel;
                                            v12_10(0, 0, 0, 7, 0);
                                            v12_10.setSendName(v1_23.getQuoteMessageNickName());
                                            v12_10.setSendGrow(v1_23.getQuoteMessageCompanyNickName());
                                            v12_10.setContent(v1_23.getQuoteInfo());
                                        }
                                    }
                                    if (v4_1 != 0) {
                                        v5_12 = 1;
                                    }
                                    v8.a = v15_1;
                                    v8.b = v10_6;
                                    v8.c = v11_5;
                                    v8.d = v4_1;
                                    v8.e = v0_1;
                                    v8.h = 7;
                                    v1_1 = com.yunke.helper.script.util.WechatChattingManager.a.K(v12_10, v5_12, v4_1, v0_1, v8);
                                    if (v1_1 != v2_2) {
                                        v5_6 = v11_5;
                                        Object v1_26 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                        if (v1_26 == null) {
                                        } else {
                                            int v11_14 = com.yunke.helper.script.Script.a.n();
                                            int v12_12 = new StringBuilder();
                                            v12_12.append("找到");
                                            v12_12.append(v1_26);
                                            com.yunke.util.j.a(v11_14, v12_12.toString());
                                            com.yunke.helper.accessibility.n.c1(v1_26, 1500, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_1), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_1));
                                            v8.a = v15_1;
                                            v8.b = v10_6;
                                            v8.c = v5_6;
                                            v8.d = v4_1;
                                            v8.e = v0_1;
                                            v8.h = 8;
                                            if (com.yunke.helper.script.util.WechatChattingManager.a.w("引用", v4_1, v0_1, v8) != v2_2) {
                                                v8.a = v15_1;
                                                v8.b = v10_6;
                                                v8.c = v5_6;
                                                v8.d = v4_1;
                                                v8.e = v0_1;
                                                v8.h = 9;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v8) != v2_2) {
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            Object v1_10 = com.yunke.rpa.api.By.a.z("切换到键盘");
                            v8.a = v12_2;
                            v8.b = v11_7;
                            v8.c = v10_15;
                            v8.d = v4_1;
                            v8.e = v0_1;
                            v8.h = 3;
                            v1_1 = v1_10.l0(500, v8);
                            if (v1_1 != v2_2) {
                                Object v1_11 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if (v1_11 == null) {
                                    v8.a = v12_2;
                                    v8.b = v11_7;
                                    v8.c = v10_15;
                                    v8.d = v4_1;
                                    v8.e = v0_1;
                                    v8.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v8) != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v8.a = v12_2;
                                    v8.b = v11_7;
                                    v8.c = v10_15;
                                    v8.d = v4_1;
                                    v8.e = v0_1;
                                    v8.h = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_11, v4_1, 0, v8, 2, 0) != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v0_1 = v8.e;
                int v4_3 = v8.d;
                int v10_20 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v11_7 = ((Boolean) v8.b);
                v12_2 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_21 = v4_3;
                v4_4 = v10_20;
                break;
            case 2:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v10_15 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v11_7 = ((Boolean) v8.b);
                v12_2 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v10_15 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v11_7 = ((Boolean) v8.b);
                v12_2 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v10_15 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v11_7 = ((Boolean) v8.b);
                v12_2 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v10_15 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v11_7 = ((Boolean) v8.b);
                v12_2 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v0_1 = v8.e;
                v4_1 = v8.d;
                int v10_13 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                int v15_8 = ((Boolean) v8.b);
                int v11_4 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_5 = v10_13;
                v10_6 = v15_8;
                v15_1 = v11_4;
                break;
            case 7:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v5_6 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v10_6 = ((Boolean) v8.b);
                v15_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v5_6 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v10_6 = ((Boolean) v8.b);
                v15_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v5_6 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v10_6 = ((Boolean) v8.b);
                v15_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v5_6 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v10_6 = ((Boolean) v8.b);
                v15_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v5_6 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v10_6 = ((Boolean) v8.b);
                v15_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v0_1 = v8.e;
                v4_1 = v8.d;
                v5_6 = ((com.yunke.repository.db.table.AggregateChatModel) v8.c);
                v10_6 = ((Boolean) v8.b);
                v15_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v0_1 = v8.e;
                v4_0 = v8.d;
                v5_3 = ((Boolean) v8.b);
                v10_3 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 14:
                v0_1 = v8.e;
                v4_0 = v8.d;
                v5_3 = ((Boolean) v8.b);
                v10_3 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 15:
                v0_1 = v8.e;
                v4_0 = v8.d;
                v5_1 = ((String) v8.c);
                int v10_1 = ((Boolean) v8.b);
                int v11_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                v13_0 = v11_1;
                v11_2 = v10_1;
                break;
            case 16:
                v0_1 = v8.e;
                v4_23 = v8.d;
                v5_1 = ((String) v8.c);
                v10_30 = ((Boolean) v8.b);
                v11_25 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 17:
                v0_1 = v8.e;
                v4_23 = v8.d;
                v5_1 = ((String) v8.c);
                v10_31 = ((Boolean) v8.b);
                v11_26 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                v6_12 = 0;
                break;
            case 18:
                v0_7 = v8.d;
                v4_26 = ((Boolean) v8.b);
                v5_18 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                v6_12 = 0;
                break;
            case 19:
                v0_7 = v8.d;
                int v4_25 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_18 = v4_25;
                v12_0 = 1;
                v6_12 = 0;
                break;
            case 20:
                v0_7 = v8.d;
                v4_20 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v5_18 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 21:
                v0_7 = v8.d;
                v4_14 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v5_18 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 22:
                String v0_6 = v8.d;
                int v4_9 = ((com.yunke.rpa.uni.UiObject) v8.b);
                int v5_14 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_30 = v0_6;
                v0_3 = v5_14;
                v5_15 = v4_9;
                v4_10 = v1_1;
                v12_0 = 1;
                break;
            case 23:
                v0_3 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 24:
                v0_3 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            case 25:
                v0_3 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.helper.ui.windows.Windows.a.d0(v12_0);
        if (v14_14 == null) {
            String v0_13 = com.yunke.helper.script.Script.a.n();
            Object v1_65 = new StringBuilder();
            v1_65.append("sendText------失败--发送内容");
            v1_65.append(v15_1);
            com.yunke.util.j.c(v0_13, v1_65.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_14);
    }

    public final Object l(String p17, boolean p18, String p19, boolean p20, int p21, kotlin.coroutines.Continuation p22)
    {
        com.yunke.helper.script.util.WechatChattingManager$d v4_1;
        if (!(p22 instanceof com.yunke.helper.script.util.WechatChattingManager$d)) {
            v4_1 = new com.yunke.helper.script.util.WechatChattingManager$d(this, p22);
        } else {
            v4_1 = ((com.yunke.helper.script.util.WechatChattingManager$d) p22);
            Object v5_2 = ((com.yunke.helper.script.util.WechatChattingManager$d) p22).j;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$d) p22).j = (v5_2 - -2147483648);
            }
        }
        long v7_14;
        int v8_6;
        Object v6_6;
        Object v2_1;
        Object v3_8;
        Object v2_2;
        int v11_3;
        int v8_10;
        Object v6_10;
        Object v2_4;
        long v7_2;
        Boolean v1_1;
        int v8_13;
        Object v6_13;
        int v13_1;
        Object v2_0;
        int v13_2;
        long v7_7;
        Object v3_35;
        int v8_1;
        Object v6_1;
        Object v3_1;
        Object v3_55;
        long v7_11;
        int v15_1;
        int v12_3;
        Object v3_0 = v4_1.h;
        Object v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_0);
                Object v3_3 = com.yunke.helper.script.Script.a.n();
                Object v6_18 = new StringBuilder();
                v6_18.append("filername： ");
                v6_18.append(p17);
                v6_18.append("---");
                v6_18.append(p19);
                com.yunke.util.j.c(v3_3, v6_18.toString());
                v4_1.a = this;
                v4_1.b = p17;
                v4_1.c = p19;
                v3_1 = p18;
                v4_1.e = p18;
                v4_1.f = p20;
                v4_1.g = p21;
                v4_1.j = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v4_1) != v5_1) {
                    v13_1 = this;
                    v12_3 = p17;
                    v1_1 = p21;
                    v11_3 = p19;
                    v2_1 = p20;
                    Object v6_21 = com.yunke.helper.script.Script.a;
                    int v15_4 = v6_21.n();
                    long v7_17 = new StringBuilder();
                    v7_17.append("wechat： ");
                    v7_17.append(v3_1);
                    com.yunke.util.j.c(v15_4, v7_17.toString());
                    if (v3_1 == null) {
                        Object v3_34 = com.yunke.rpa.api.By.a.q("ImageButton").v("显示根目录");
                        v4_1.a = v13_1;
                        v4_1.b = v12_3;
                        v4_1.c = v11_3;
                        v4_1.e = v2_1;
                        v4_1.g = v1_1;
                        v4_1.j = 9;
                        v3_0 = v3_34.l0(2000, v4_1);
                        if (v3_0 != v5_1) {
                            v6_1 = v11_3;
                            v7_2 = v12_3;
                            v8_1 = v13_1;
                            v3_35 = ((com.yunke.rpa.uni.UiObject) v3_0);
                            if (v3_35 != null) {
                                if (v3_35 != null) {
                                    v4_1.a = v8_1;
                                    v4_1.b = v7_2;
                                    v4_1.c = v6_1;
                                    v4_1.e = v2_1;
                                    v4_1.g = v1_1;
                                    v4_1.j = 11;
                                    Object v18_3 = v2_1;
                                    if (com.yunke.rpa.uni.UiObject.w(v3_35, v18_3, 0, v4_1, 2, 0) != v5_1) {
                                        v2_0 = v18_3;
                                        v4_1.a = v8_1;
                                        v4_1.b = v7_2;
                                        v4_1.c = v6_1;
                                        v4_1.e = v2_0;
                                        v4_1.g = v1_1;
                                        v4_1.j = 12;
                                        if (kotlinx.coroutines.DelayKt.delay(1200, v4_1) != v5_1) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---chooseFile---33");
                                            Object v3_45 = com.yunke.rpa.api.By.a.q("TextView").n0("最近");
                                            v4_1.a = v8_1;
                                            v4_1.b = v7_2;
                                            v4_1.c = v6_1;
                                            v4_1.e = v2_0;
                                            v4_1.g = v1_1;
                                            v4_1.j = 13;
                                            v3_0 = v3_45.l0(2000, v4_1);
                                            if (v3_0 != v5_1) {
                                                Object v3_46 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                                if (v3_46 != null) {
                                                    v4_1.a = v8_1;
                                                    v4_1.b = v7_2;
                                                    v4_1.c = v6_1;
                                                    v4_1.e = v2_0;
                                                    v4_1.g = v1_1;
                                                    v4_1.j = 14;
                                                    Object v18_4 = v2_0;
                                                    if (com.yunke.rpa.uni.UiObject.w(v3_46, v18_4, 0, v4_1, 2, 0) != v5_1) {
                                                        v2_4 = v18_4;
                                                        v4_1.a = v8_1;
                                                        v4_1.b = v7_2;
                                                        v4_1.c = v6_1;
                                                        v4_1.e = v2_4;
                                                        v4_1.g = v1_1;
                                                        v4_1.j = 15;
                                                        if (kotlinx.coroutines.DelayKt.delay(1200, v4_1) != v5_1) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---chooseFile---444");
                                                            Object v3_54 = com.yunke.rpa.api.By.a.q("android.widget.CompoundButton").n0("文档");
                                                            v4_1.a = v8_1;
                                                            v4_1.b = v7_2;
                                                            v4_1.c = v6_1;
                                                            v4_1.e = v2_4;
                                                            v4_1.g = v1_1;
                                                            v4_1.j = 16;
                                                            v3_0 = v3_54.l0(2000, v4_1);
                                                            if (v3_0 != v5_1) {
                                                                v3_55 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                                                if (v3_55 != null) {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---chooseFile---555");
                                                                    if (v3_55 == null) {
                                                                        v4_1.a = v8_1;
                                                                        v4_1.b = v7_2;
                                                                        v4_1.c = v6_1;
                                                                        v4_1.e = v2_4;
                                                                        v4_1.g = v1_1;
                                                                        v4_1.j = 20;
                                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v4_1) != v5_1) {
                                                                            v4_1.a = 0;
                                                                            v4_1.b = 0;
                                                                            v4_1.c = 0;
                                                                            v4_1.j = 21;
                                                                            Boolean v1_2 = v8_1.M(v7_2, v6_1, v2_4, v1_1, v4_1);
                                                                            if (v1_2 != v5_1) {
                                                                                return v1_2;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v4_1.a = v8_1;
                                                                        v4_1.b = v7_2;
                                                                        v4_1.c = v6_1;
                                                                        v4_1.e = v2_4;
                                                                        v4_1.g = v1_1;
                                                                        v4_1.j = 19;
                                                                        Object v18_5 = v2_4;
                                                                        if (com.yunke.rpa.uni.UiObject.w(v3_55, v18_5, 0, v4_1, 2, 0) != v5_1) {
                                                                            v2_4 = v18_5;
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                    Object v3_58 = com.yunke.rpa.api.By.a.q("com.google.android.material.chip.Chip").n0("文档");
                                                                    v4_1.a = v8_1;
                                                                    v4_1.b = v7_2;
                                                                    v4_1.c = v6_1;
                                                                    v4_1.e = v2_4;
                                                                    v4_1.g = v1_1;
                                                                    v4_1.j = 17;
                                                                    v3_0 = v3_58.l0(2000, v4_1);
                                                                    if (v3_0 != v5_1) {
                                                                        v3_55 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                                                        if (v3_55 != null) {
                                                                        } else {
                                                                            Object v3_60 = com.yunke.rpa.api.By.a.R0("文档");
                                                                            v4_1.a = v8_1;
                                                                            v4_1.b = v7_2;
                                                                            v4_1.c = v6_1;
                                                                            v4_1.e = v2_4;
                                                                            v4_1.g = v1_1;
                                                                            v4_1.j = 18;
                                                                            v3_0 = v3_60.l0(50, v4_1);
                                                                            if (v3_0 != v5_1) {
                                                                                v3_55 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                                                            } else {
                                                                            }
                                                                        }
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
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---chooseFile---找不到显示根目录--");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                Object v3_37 = com.yunke.rpa.api.By.a.z("显示根目录");
                                v4_1.a = v8_1;
                                v4_1.b = v7_2;
                                v4_1.c = v6_1;
                                v4_1.e = v2_1;
                                v4_1.g = v1_1;
                                v4_1.j = 10;
                                v3_0 = v3_37.l0(2000, v4_1);
                                if (v3_0 != v5_1) {
                                    v3_35 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.c(v6_21.n(), "chooseFile--111");
                        Object v3_7 = com.yunke.rpa.api.By.a.q("TextView").n0("手机文件");
                        v4_1.a = v13_1;
                        v4_1.b = v12_3;
                        v4_1.c = v11_3;
                        v4_1.e = v2_1;
                        v4_1.g = v1_1;
                        v4_1.j = 2;
                        v3_0 = v3_7.l0(3000, v4_1);
                        if (v3_0 != v5_1) {
                            v6_13 = v11_3;
                            v7_14 = v12_3;
                            v8_13 = v13_1;
                            v3_8 = ((com.yunke.rpa.uni.UiObject) v3_0);
                            if (v3_8 != null) {
                                v13_2 = 0;
                                v15_1 = v8_13;
                                v8_10 = v7_14;
                                v7_11 = v6_13;
                                if (v3_8 != null) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "chooseFile--222");
                                    v4_1.a = v15_1;
                                    v4_1.b = v8_10;
                                    v4_1.c = v7_11;
                                    v4_1.d = v3_8;
                                    v4_1.e = v2_1;
                                    v4_1.g = v1_1;
                                    v4_1.j = 4;
                                    Object v18_1 = v2_1;
                                    Object v17_1 = v3_8;
                                    v6_10 = v17_1;
                                    if (com.yunke.rpa.uni.UiObject.w(v17_1, v18_1, 0, v4_1, 2, 0) != v5_1) {
                                        v2_2 = v18_1;
                                        v4_1.a = v15_1;
                                        v4_1.b = v8_10;
                                        v4_1.c = v7_11;
                                        v4_1.d = v6_10;
                                        v4_1.e = v2_2;
                                        v4_1.g = v1_1;
                                        v4_1.j = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_1) != v5_1) {
                                            Object v3_22 = com.yunke.helper.script.Script.a.n();
                                            int v11_15 = new StringBuilder();
                                            v11_15.append("---chooseFile---111");
                                            v11_15.append(v6_10);
                                            com.yunke.util.j.c(v3_22, v11_15.toString());
                                            Object v3_25 = com.yunke.rpa.api.By.a.q("Button").n0("选取");
                                            v4_1.a = v15_1;
                                            v4_1.b = v8_10;
                                            v4_1.c = v7_11;
                                            v4_1.d = 0;
                                            v4_1.e = v2_2;
                                            v4_1.g = v1_1;
                                            v4_1.j = 6;
                                            v3_0 = v3_25.l0(2000, v4_1);
                                            if (v3_0 != v5_1) {
                                                v6_6 = v7_11;
                                                v7_7 = v8_10;
                                                v8_6 = v15_1;
                                                Object v3_26 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                                if (v3_26 != null) {
                                                    v4_1.a = v8_6;
                                                    v4_1.b = v7_7;
                                                    v4_1.c = v6_6;
                                                    v4_1.e = v2_2;
                                                    v4_1.g = v1_1;
                                                    v4_1.j = 7;
                                                    Object v18_2 = v2_2;
                                                    if (com.yunke.rpa.uni.UiObject.w(v3_26, v18_2, 0, v4_1, 2, 0) != v5_1) {
                                                        v2_1 = v18_2;
                                                        v4_1.a = v8_6;
                                                        v4_1.b = v7_7;
                                                        v4_1.c = v6_6;
                                                        v4_1.e = v2_1;
                                                        v4_1.g = v1_1;
                                                        v4_1.j = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_1) != v5_1) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---chooseFile---222");
                                                            v11_3 = v6_6;
                                                            v12_3 = v7_7;
                                                            v13_1 = v8_6;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_2);
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "chooseFile--uiObject == null");
                                v4_1.a = v8_13;
                                v4_1.b = v7_14;
                                v4_1.c = v6_13;
                                v4_1.e = v2_1;
                                v4_1.g = v1_1;
                                v4_1.j = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v4_1) != v5_1) {
                                    v13_2 = 0;
                                    Object v3_16 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.appcompat.app.a"), 0, 1, 0);
                                    if (v3_16 == null) {
                                        v3_8 = 0;
                                    } else {
                                        v3_8 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v3_16));
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v1_1 = v4_1.g;
                v2_1 = v4_1.f;
                Object v6_16 = v4_1.e;
                v11_3 = ((String) v4_1.c);
                v12_3 = ((String) v4_1.b);
                v13_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v3_1 = v6_16;
                break;
            case 2:
                v1_1 = v4_1.g;
                v2_1 = v4_1.e;
                v6_13 = ((String) v4_1.c);
                int v11_1 = ((String) v4_1.b);
                int v12_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v7_14 = v11_1;
                v8_13 = v12_1;
                break;
            case 3:
                v1_1 = v4_1.g;
                v2_1 = v4_1.e;
                v6_13 = ((String) v4_1.c);
                v7_14 = ((String) v4_1.b);
                v8_13 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 4:
                v1_1 = v4_1.g;
                v2_2 = v4_1.e;
                v6_10 = ((com.yunke.rpa.uni.UiObject) v4_1.d);
                v7_11 = ((String) v4_1.c);
                v8_10 = ((String) v4_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 5:
                v1_1 = v4_1.g;
                v2_2 = v4_1.e;
                v6_10 = ((com.yunke.rpa.uni.UiObject) v4_1.d);
                v7_11 = ((String) v4_1.c);
                v8_10 = ((String) v4_1.b);
                v15_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 6:
                v1_1 = v4_1.g;
                v2_2 = v4_1.e;
                v6_6 = ((String) v4_1.c);
                v7_7 = ((String) v4_1.b);
                v8_6 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 7:
                v1_1 = v4_1.g;
                v2_1 = v4_1.e;
                v6_6 = ((String) v4_1.c);
                v7_7 = ((String) v4_1.b);
                v8_6 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 8:
                v1_1 = v4_1.g;
                v2_1 = v4_1.e;
                v6_6 = ((String) v4_1.c);
                v7_7 = ((String) v4_1.b);
                v8_6 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 9:
                v1_1 = v4_1.g;
                v2_1 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 10:
                v1_1 = v4_1.g;
                v2_1 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 11:
                v1_1 = v4_1.g;
                v2_0 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 12:
                v1_1 = v4_1.g;
                v2_0 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 13:
                v1_1 = v4_1.g;
                v2_0 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 14:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 15:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 16:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 17:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 18:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 19:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 20:
                v1_1 = v4_1.g;
                v2_4 = v4_1.e;
                v6_1 = ((String) v4_1.c);
                v7_2 = ((String) v4_1.b);
                v8_1 = ((com.yunke.helper.script.util.WechatChattingManager) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v3_0);
                return v3_0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public final Object m0(String p20, com.yunke.repository.db.table.AggregateChatModel p21, Boolean p22, int p23, kotlin.coroutines.Continuation p24)
    {
        com.yunke.rpa.uni.UiObject v2_1;
        if (!(p24 instanceof com.yunke.helper.script.util.WechatChattingManager$f0)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$f0(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$f0) p24);
            Object v3_38 = ((com.yunke.helper.script.util.WechatChattingManager$f0) p24).f;
            if ((v3_38 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$f0) p24).f = (v3_38 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$f0 v6 = v2_1;
        int v15_1;
        com.yunke.rpa.uni.UiObject v2_5;
        int v4_15;
        Object v12;
        Object v3_23;
        Object v1_1;
        Object v1_34;
        int v4_3;
        Object v3_20;
        long v10_0;
        long v14_4;
        Object v3_25;
        long v14_0;
        Object v1_31;
        Object v3_3;
        int v15_0;
        int v11_1;
        int v4_1;
        Object v1_5 = v6.d;
        com.yunke.rpa.uni.UiObject v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "sendText------");
                com.yunke.helper.ui.windows.Windows.a.d0(0);
                v6.a = this;
                v1_1 = p22;
                v6.b = p22;
                v6.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                    v4_3 = this;
                    Object v3_14 = com.yunke.rpa.api.By.a.q("EditText");
                    v6.a = v4_3;
                    v6.b = v1_1;
                    v6.f = 2;
                    Object v3_15 = v3_14.l0(100, v6);
                    if (v3_15 != v2_2) {
                        v3_3 = v1_1;
                        v1_5 = v3_15;
                        if (v1_5 != null) {
                            v6.a = v3_3;
                            v6.b = 0;
                            v6.f = 6;
                            v1_5 = v4_3.T(v6);
                            if (v1_5 != v2_2) {
                                Object v1_14 = ((com.yunke.repository.model.WeWorkSendModel) v1_5);
                                int v4_8 = com.yunke.rpa.api.By.a.q("EditText");
                                v6.a = v3_3;
                                v6.b = v1_14;
                                v6.f = 7;
                                v10_0 = 50;
                                int v4_9 = v4_8.l0(50, v6);
                                if (v4_9 != v2_2) {
                                    v12 = v1_14;
                                    v14_0 = v3_3;
                                    v1_5 = v4_9;
                                    v3_20 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                    if (v3_20 == null) {
                                        v15_1 = 0;
                                    } else {
                                        v6.a = v14_0;
                                        v6.b = v12;
                                        v6.c = v3_20;
                                        v6.f = 8;
                                        if (com.yunke.rpa.uni.UiObject.w(v3_20, 0, 0, v6, 3, 0) != v2_2) {
                                            v6.a = v14_0;
                                            v6.b = v12;
                                            v6.c = v3_20;
                                            v6.f = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v2_2) {
                                                int v4_13 = v12.getChooseFriends();
                                                v6.a = v14_0;
                                                v6.b = v12;
                                                v6.c = v3_20;
                                                v6.f = 10;
                                                v1_5 = com.yunke.helper.script.util.WechatChattingManager.a.D(v4_13, v6);
                                                if (v1_5 != v2_2) {
                                                    Object v1_22;
                                                    Object v1_20 = ((java.util.List) v1_5);
                                                    if ((v1_20 != null) && (!v1_20.isEmpty())) {
                                                        v4_15 = 0;
                                                        int v5_7 = v1_20.get(0);
                                                        long v7_3 = v12.getSendContent();
                                                        Object v1_21 = v1_20.get(1);
                                                        int v8_4 = new StringBuilder();
                                                        v8_4.append(v5_7);
                                                        v8_4.append(v7_3);
                                                        v8_4.append(v1_21);
                                                        v1_22 = v8_4.toString();
                                                    } else {
                                                        v4_15 = 0;
                                                        v1_22 = v12.getSendContent();
                                                    }
                                                    v3_20.J0(v1_22);
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                                                        v15_1 = 1;
                                                    } else {
                                                        v6.a = v12;
                                                        v6.b = 0;
                                                        v6.c = 0;
                                                        v6.f = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                            v3_23 = v12;
                                                            Object v1_30 = com.yunke.rpa.api.By.a.q("Button").n0("发送");
                                                            v6.a = v3_23;
                                                            v6.f = 12;
                                                            v1_5 = v1_30.l0(v10_0, v6);
                                                            if (v1_5 != v2_2) {
                                                                v1_31 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                if (v1_31 != null) {
                                                                    v14_4 = 500;
                                                                    if (v1_31 != null) {
                                                                        Object v3_26 = v1_31;
                                                                        v1_34 = v3_23;
                                                                        int v5_15 = com.yunke.helper.script.Script.a.n();
                                                                        if (v3_26 != null) {
                                                                            v4_15 = 1;
                                                                        }
                                                                        long v7_7 = new StringBuilder();
                                                                        v7_7.append("button------");
                                                                        v7_7.append(v4_15);
                                                                        com.yunke.util.j.c(v5_15, v7_7.toString());
                                                                        if (v3_26 == null) {
                                                                            v6.a = v1_34;
                                                                            v6.f = 18;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v14_4, v6) != v2_2) {
                                                                                v6.a = v1_34;
                                                                                v6.f = 19;
                                                                                if (com.yunke.helper.script.util.WechatChattingManager.a.Z(v6) != v2_2) {
                                                                                    v2_5 = v1_34;
                                                                                    Object v1_48 = com.yunke.helper.script.Script.a.n();
                                                                                    com.yunke.rpa.uni.UiObject v2_7 = v2_5.getSendContent();
                                                                                    Object v3_34 = new StringBuilder();
                                                                                    v3_34.append("sendText------成功--内容");
                                                                                    v3_34.append(v2_7);
                                                                                    com.yunke.util.j.c(v1_48, v3_34.toString());
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            v6.a = v1_34;
                                                                            v6.f = 17;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_26, 0, 0, v6, 3, 0) != v2_2) {
                                                                                v3_25 = v1_34;
                                                                                v1_34 = v3_25;
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "button == null----222");
                                                                        v6.a = v3_23;
                                                                        v6.f = 15;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v14_4, v6) != v2_2) {
                                                                            Object v1_45 = com.yunke.rpa.api.By.a.q("Button");
                                                                            int v5_12 = com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_12, "ID_INPUT_TEXT_SEND_KEYS");
                                                                            Object v1_46 = v1_45.V(v5_12);
                                                                            v6.a = v3_23;
                                                                            v6.f = 16;
                                                                            v1_5 = v1_46.l0(v10_0, v6);
                                                                            if (v1_5 != v2_2) {
                                                                                v1_31 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "button == null----111");
                                                                    v6.a = v3_23;
                                                                    v6.f = 13;
                                                                    v14_4 = 500;
                                                                    if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                        Object v1_39 = com.yunke.rpa.api.By.a.q("Button").n0("发送");
                                                                        v6.a = v3_23;
                                                                        v6.f = 14;
                                                                        v1_5 = v1_39.l0(v10_0, v6);
                                                                        if (v1_5 != v2_2) {
                                                                            v1_31 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            Object v1_7 = com.yunke.rpa.api.By.a.z("切换到键盘");
                            v6.a = v4_3;
                            v6.b = v3_3;
                            v6.f = 3;
                            v1_5 = v1_7.l0(500, v6);
                            if (v1_5 != v2_2) {
                                long v14_2 = v3_3;
                                v15_0 = v4_3;
                                Object v3_18 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                if (v3_18 == null) {
                                    v3_3 = v14_2;
                                    v6.a = v15_0;
                                    v6.b = v3_3;
                                    v6.f = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                        v11_1 = v15_0;
                                        v4_3 = v11_1;
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v6.a = v15_0;
                                    v6.b = v14_2;
                                    v6.f = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_18, 0, 0, v6, 3, 0) != v2_2) {
                                        v3_3 = v14_2;
                                        v4_1 = v15_0;
                                        v15_0 = v4_1;
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                Object v3_10 = ((Boolean) v6.b);
                v4_3 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v1_1 = v3_10;
                break;
            case 2:
                v3_3 = ((Boolean) v6.b);
                v4_3 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_3 = ((Boolean) v6.b);
                v4_3 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_3 = ((Boolean) v6.b);
                v4_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_3 = ((Boolean) v6.b);
                v11_1 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v3_3 = ((Boolean) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                Object v3_1 = ((com.yunke.repository.model.WeWorkSendModel) v6.b);
                long v10_2 = ((Boolean) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = v3_1;
                v14_0 = v10_2;
                v10_0 = 50;
                break;
            case 8:
                v3_20 = ((com.yunke.rpa.uni.UiObject) v6.c);
                long v10_9 = ((com.yunke.repository.model.WeWorkSendModel) v6.b);
                int v11_8 = ((Boolean) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = v10_9;
                v14_0 = v11_8;
                v10_0 = 50;
                break;
            case 9:
                v3_20 = ((com.yunke.rpa.uni.UiObject) v6.c);
                long v10_7 = ((com.yunke.repository.model.WeWorkSendModel) v6.b);
                int v11_6 = ((Boolean) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = v10_7;
                v14_0 = v11_6;
                v10_0 = 50;
                break;
            case 10:
                v3_20 = ((com.yunke.rpa.uni.UiObject) v6.c);
                long v10_5 = ((com.yunke.repository.model.WeWorkSendModel) v6.b);
                int v11_4 = ((Boolean) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = v10_5;
                v14_0 = v11_4;
                v10_0 = 50;
                break;
            case 11:
                v3_23 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_15 = 0;
                v10_0 = 50;
                break;
            case 12:
                v3_23 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_15 = 0;
                v10_0 = 50;
                break;
            case 13:
                v3_23 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_15 = 0;
                v10_0 = 50;
                v14_4 = 500;
                break;
            case 14:
                v3_23 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_15 = 0;
                v10_0 = 50;
                v14_4 = 500;
                break;
            case 15:
                v3_23 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_15 = 0;
                v10_0 = 50;
                v14_4 = 500;
                break;
            case 16:
                v3_23 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_15 = 0;
                v14_4 = 500;
                break;
            case 17:
                v3_25 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v14_4 = 500;
                break;
            case 18:
                Object v3_22 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v1_34 = v3_22;
                break;
            case 19:
                v2_5 = ((com.yunke.repository.model.WeWorkSendModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.helper.ui.windows.Windows.a.d0(1);
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_1);
    }

    public final Object n(int p24, int p25, kotlin.coroutines.Continuation p26)
    {
        int v2_1;
        if (!(p26 instanceof com.yunke.helper.script.util.WechatChattingManager$e)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$e(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$e) p26);
            int v3_35 = ((com.yunke.helper.script.util.WechatChattingManager$e) p26).h;
            if ((v3_35 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$e) p26).h = (v3_35 - -2147483648);
            }
        }
        Object v6_0 = v2_1;
        int v3_26;
        int v8_3;
        int v2_5;
        String v14_6;
        int v3_28;
        int v10_13;
        int v3_16;
        int v8_9;
        int v3_0;
        com.yunke.rpa.uni.UiObject v11_1;
        int v8_10;
        int v10_1;
        com.yunke.rpa.uni.UiObject v15_1;
        String v1_29;
        int v13_0;
        com.yunke.rpa.uni.UiObject v11_3;
        int v3_1;
        int v10_4;
        int v3_21;
        int v3_3;
        int v12_0;
        String v14_0;
        int v7_10;
        int v10_7;
        String v1_1;
        int v10_9;
        int v5_8;
        String v1_2 = v6_0.f;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_1 = 0;
        switch (v6_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v10_9 = new kotlin.jvm.internal.Ref$IntRef();
                v10_9.element = p25;
                String v1_5 = com.yunke.helper.script.Script.a.n();
                int v3_6 = v10_9.element;
                com.yunke.rpa.uni.UiObject v11_5 = new StringBuilder();
                v11_5.append("choosePhoto------ Initial count: ");
                v11_5.append(v3_6);
                com.yunke.util.j.c(v1_5, v11_5.toString());
                v6_0.a = this;
                v6_0.b = v10_9;
                v1_1 = p24;
                v6_0.d = p24;
                v6_0.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                    v11_3 = this;
                    v6_0.a = v10_9;
                    v6_0.b = 0;
                    v6_0.d = v1_1;
                    v6_0.h = 2;
                    int v3_11 = v11_3.A(v6_0);
                    if (v3_11 != v2_2) {
                        v11_1 = v10_9;
                        v10_7 = v1_1;
                        v1_2 = v3_11;
                        String v1_6 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        if (v1_6 == null) {
                            v13_0 = 1;
                            v12_0 = 0;
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "choosePhoto------ 没有找到顶部的字体去选择相册----");
                            String v1_22 = com.yunke.rpa.api.By.a.z("未选中,原图,复选框").w0(v13_0);
                            v6_0.a = v11_1;
                            v6_0.d = v10_7;
                            v6_0.h = 9;
                            v1_2 = v1_22.l0(1000, v6_0);
                            if (v1_2 != v2_2) {
                                int v3_25 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                if (v3_25 == 0) {
                                    v6_0.a = v11_1;
                                    v6_0.d = v10_7;
                                    v6_0.h = 11;
                                    v3_28 = 1500;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                        String v1_28 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                        v6_0.a = v11_1;
                                        v6_0.d = v10_7;
                                        v6_0.h = 12;
                                        v1_2 = v1_28.l0(100, v6_0);
                                        if (v1_2 != v2_2) {
                                            v1_29 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                            if (v1_29 != null) {
                                                v5_8 = new kotlin.jvm.internal.Ref$IntRef();
                                                v5_8.element = v10_7;
                                                int v7_7 = v1_29.o(0);
                                                if ((v7_7 == 0) || (v7_7.N(com.yunke.rpa.api.By.a.q("CheckBox")) == null)) {
                                                    int v7_9 = v5_8.element;
                                                    v5_8.element = (v7_9 + 1);
                                                    kotlin.coroutines.jvm.internal.Boxing.boxInt(v7_9);
                                                }
                                                v7_10 = v5_8.element;
                                                v8_9 = v1_29.p();
                                                while (v7_10 < v8_9) {
                                                    int v10_12 = v1_29.o(v7_10);
                                                    if ((v10_12 == 0) || (v10_12.getChildCount() <= 0)) {
                                                        String v14 = 100;
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v16 = v10_12.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                                                        if (v16 == null) {
                                                            v14 = 100;
                                                            v10_13 = v8_9;
                                                            v8_10 = v12_0;
                                                            if (v8_10 != 0) {
                                                                v8_9 = v10_13;
                                                            } else {
                                                                return "素材异常，无法被选中";
                                                            }
                                                        } else {
                                                            if (v16.n()) {
                                                                if (v11_1.element > 0) {
                                                                    v10_13 = v8_9;
                                                                    v8_10 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    String v1_37 = com.yunke.rpa.api.By.a.q("Button").r0("发送");
                                                                    v6_0.a = v5_8;
                                                                    v6_0.b = v12_0;
                                                                    v6_0.c = v12_0;
                                                                    v6_0.h = 15;
                                                                    v1_2 = v1_37.l0(100, v6_0);
                                                                    if (v1_2 != v2_2) {
                                                                        v3_21 = v5_8;
                                                                        int v7_11 = v6_0;
                                                                        long v4_11 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                        if (v4_11 == 0) {
                                                                            String v1_41 = com.yunke.helper.script.Script.a.n();
                                                                            int v2_7 = v3_21.element;
                                                                            int v3_33 = new StringBuilder();
                                                                            v3_33.append("choosePhoto------ success---startIndex=");
                                                                            v3_33.append(v2_7);
                                                                            com.yunke.util.j.c(v1_41, v3_33.toString());
                                                                            return v12_0;
                                                                        } else {
                                                                            v7_11.a = v3_21;
                                                                            v7_11.h = 16;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v4_11, 0, 0, v7_11, 3, 0) != v2_2) {
                                                                                v2_5 = v3_21;
                                                                                v3_21 = v2_5;
                                                                                v1_41 = com.yunke.helper.script.Script.a.n();
                                                                                v2_7 = v3_21.element;
                                                                                v3_33 = new StringBuilder();
                                                                                v3_33.append("choosePhoto------ success---startIndex=");
                                                                                v3_33.append(v2_7);
                                                                                com.yunke.util.j.c(v1_41, v3_33.toString());
                                                                                return v12_0;
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                v6_0.a = v11_1;
                                                                v6_0.b = v1_29;
                                                                v6_0.c = v5_8;
                                                                v6_0.d = v7_10;
                                                                v6_0.e = v8_9;
                                                                v6_0.h = 13;
                                                                Object v19_1 = v6_0;
                                                                if (com.yunke.rpa.uni.UiObject.B(v16, 0, 0, v19_1, 3, 0) != v2_2) {
                                                                    v14_6 = v1_29;
                                                                    v15_1 = v11_1;
                                                                    v6_0 = v19_1;
                                                                    v6_0.a = v15_1;
                                                                    v6_0.b = v14_6;
                                                                    v6_0.c = v5_8;
                                                                    v6_0.d = v7_10;
                                                                    v6_0.e = v8_9;
                                                                    v6_0.h = 14;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v3_28, v6_0) != v2_2) {
                                                                        v15_1.element = (v15_1.element - 1);
                                                                        v1_29 = v14_6;
                                                                        v11_1 = v15_1;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                return v12_0;
                                            } else {
                                                return "查找相册列表失败";
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v6_0.a = v11_1;
                                    v6_0.d = v10_7;
                                    v6_0.h = 10;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_25, 0, 0, v6_0, 3, 0) != v2_2) {
                                        v3_26 = v10_7;
                                        v10_7 = v3_26;
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "choosePhoto------ 顶部的字体获取正常，去选择目录----");
                            int v3_15 = v1_6.u0();
                            if (v3_15 == 0) {
                                v13_0 = 1;
                                v12_0 = 0;
                                v3_16 = v1_6;
                                if (v8_1 == 0) {
                                    v6_0.a = v11_1;
                                    v6_0.b = v12_0;
                                    v6_0.d = v10_7;
                                    v6_0.h = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_16, 0, 0, v6_0, 3, 0) == v2_2) {
                                        return v2_2;
                                    }
                                }
                                v3_1 = v10_7;
                                v10_1 = v11_1;
                                v6_0.a = v10_1;
                                v6_0.b = v12_0;
                                v6_0.d = v3_1;
                                v6_0.h = 5;
                                if (kotlinx.coroutines.DelayKt.delay(500, v6_0) != v2_2) {
                                    long v4_3 = com.yunke.common.b.b();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getSaveDownFile()");
                                    String v1_15 = com.yunke.rpa.api.By.a.R0(v4_3).m("TextView");
                                    v6_0.a = v10_1;
                                    v6_0.d = v3_1;
                                    v6_0.h = 6;
                                    v1_2 = v1_15.l0(500, v6_0);
                                    if (v1_2 != v2_2) {
                                        v14_0 = v10_1;
                                        int v10_11 = v3_1;
                                        int v3_19 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        if (v3_19 == 0) {
                                            v3_0 = v10_11;
                                            v8_3 = v12_0;
                                            if (v8_3 != 0) {
                                                v6_0.a = v14_0;
                                                v6_0.d = v3_0;
                                                v6_0.h = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                    v10_7 = v3_0;
                                                    v11_1 = v14_0;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return "图片下载异常";
                                            }
                                        } else {
                                            v6_0.a = v14_0;
                                            v6_0.d = v10_11;
                                            v6_0.h = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_19, 0, 0, v6_0, 3, 0) != v2_2) {
                                                v3_0 = v10_11;
                                                v8_3 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                v6_0.a = v11_1;
                                v6_0.b = v1_6;
                                v6_0.d = v10_7;
                                v6_0.h = 3;
                                v13_0 = 1;
                                v12_0 = 0;
                                if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6_0, 3, 0) != v2_2) {
                                    v3_3 = v10_7;
                                    v10_4 = v1_6;
                                    v8_1 = kotlin.Unit.INSTANCE;
                                    v10_7 = v3_3;
                                    v3_16 = v10_4;
                                } else {
                                    return v2_2;
                                }
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                int v3_5 = v6_0.d;
                v10_9 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v11_3 = ((com.yunke.helper.script.util.WechatChattingManager) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_5;
                break;
            case 2:
                int v3_4 = v6_0.d;
                int v10_6 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = v10_6;
                v10_7 = v3_4;
                break;
            case 3:
                v3_3 = v6_0.d;
                v10_4 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v11_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v12_0 = 0;
                break;
            case 4:
                v3_1 = v6_0.d;
                v10_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v12_0 = 0;
                break;
            case 5:
                v3_1 = v6_0.d;
                v10_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v12_0 = 0;
                break;
            case 6:
                v3_1 = v6_0.d;
                v14_0 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v12_0 = 0;
                break;
            case 7:
                v3_0 = v6_0.d;
                v14_0 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v12_0 = 0;
                break;
            case 8:
                v3_0 = v6_0.d;
                v14_0 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v12_0 = 0;
                break;
            case 9:
                int v3_38 = v6_0.d;
                int v12_13 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v10_7 = v3_38;
                v13_0 = 1;
                v11_1 = v12_13;
                v12_0 = 0;
                break;
            case 10:
                v3_26 = v6_0.d;
                int v12_11 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 1;
                v11_1 = v12_11;
                v12_0 = 0;
                break;
            case 11:
                int v3_37 = v6_0.d;
                int v12_9 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v10_7 = v3_37;
                v3_28 = 1500;
                v13_0 = 1;
                v11_1 = v12_9;
                v12_0 = 0;
                break;
            case 12:
                int v3_36 = v6_0.d;
                int v12_7 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v10_7 = v3_36;
                v3_28 = 1500;
                v13_0 = 1;
                v11_1 = v12_7;
                v12_0 = 0;
                break;
            case 13:
                int v3_34 = v6_0.e;
                int v12_5 = v6_0.d;
                int v13_4 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v14_6 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v15_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v8_9 = v3_34;
                v3_28 = 1500;
                v5_8 = v13_4;
                v13_0 = 1;
                v7_10 = v12_5;
                v12_0 = 0;
                break;
            case 14:
                int v3_27 = v6_0.e;
                int v12_4 = v6_0.d;
                int v13_2 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v14_6 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v15_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v8_9 = v3_27;
                v3_28 = 1500;
                v5_8 = v13_2;
                v13_0 = 1;
                v7_10 = v12_4;
                v12_0 = 0;
                break;
            case 15:
                v3_21 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_0 = 0;
                break;
            case 16:
                v2_5 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_0 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v7_10 += v13_0;
    }

    public final Object o(int p20, int p21, boolean p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        Object v2_1;
        if (!(p24 instanceof com.yunke.helper.script.util.WechatChattingManager$f)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$f(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$f) p24);
            int v3_34 = ((com.yunke.helper.script.util.WechatChattingManager$f) p24).i;
            if ((v3_34 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$f) p24).i = (v3_34 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$f v6 = v2_1;
        int v5_13;
        int v4_21;
        int v4_3;
        Object v13_3;
        int v1_36;
        Object v7_3;
        int v1_1;
        int v14;
        int v3_22;
        int v5_15;
        int v3_4;
        int v3_23;
        int v5_16;
        int v3_5;
        int v3_24;
        Object v7_25;
        Object v7_26;
        int v5_1;
        int v3_10;
        int v3_11;
        int v1_9;
        int v8_13;
        int v5_4;
        Object v2_5;
        int v4_14;
        int v4_15;
        int v5_8;
        int v4_16;
        int v3_16;
        int v4_17;
        int v4_18;
        int v4_0;
        Object v7_1;
        int v3_0;
        int v4_1;
        Object v13_1;
        int v3_19;
        int v3_1;
        int v1_5 = v6.g;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v5_1 = new kotlin.jvm.internal.Ref$IntRef();
                v5_1.element = p21;
                int v1_4 = com.yunke.helper.script.Script.a.n();
                int v3_6 = v5_1.element;
                int v4_6 = new StringBuilder();
                v4_6.append("choosePhoto------ Initial count: ");
                v4_6.append(v3_6);
                com.yunke.util.j.c(v1_4, v4_6.toString());
                v6.a = this;
                v6.b = v5_1;
                v1_1 = p20;
                v6.d = p20;
                v3_5 = p22;
                v6.f = p22;
                v6.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                    v7_3 = this;
                    v6.a = v5_1;
                    v6.b = 0;
                    v6.d = v1_1;
                    v6.f = v3_5;
                    v6.i = 2;
                    int v4_9 = v7_3.A(v6);
                    if (v4_9 != v2_2) {
                        v3_4 = v1_1;
                        v1_5 = v4_9;
                        v4_3 = v3_5;
                        int v1_6 = ((com.yunke.rpa.uni.UiObject) v1_5);
                        if (v1_6 == 0) {
                            Object v16_0 = v3_4;
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "choosePhoto------ 没有找到顶部的字体去选择相册----");
                            v3_10 = v16_0;
                            int v1_23 = com.yunke.rpa.api.By.a.z("未选中,原图,复选框").w0(1);
                            v6.a = v5_1;
                            v6.d = v3_10;
                            v6.f = v4_3;
                            v6.i = 9;
                            v1_5 = v1_23.l0(1000, v6);
                            if (v1_5 != v2_2) {
                                int v1_24 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                if (v1_24 == 0) {
                                    Object v16 = v5_1;
                                    v6.a = v5_1;
                                    v6.d = v3_10;
                                    v6.f = v4_3;
                                    v6.i = 11;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                        v4_18 = v3_10;
                                        v3_23 = v4_3;
                                        int v1_29 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                        v6.a = v5_1;
                                        v6.d = v4_18;
                                        v6.f = v3_23;
                                        v6.i = 12;
                                        v1_5 = v1_29.l0(1000, v6);
                                        if (v1_5 != v2_2) {
                                            v7_25 = v5_1;
                                            v5_15 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                            if (v5_15 != 0) {
                                                int v1_31 = new kotlin.jvm.internal.Ref$IntRef();
                                                v1_31.element = v4_18;
                                                v6.a = v7_25;
                                                v6.b = v5_15;
                                                v6.c = v1_31;
                                                v6.f = v3_23;
                                                v6.i = 13;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                    v4_21 = v1_31;
                                                    int v1_33 = v5_15.o(0);
                                                    if ((v1_33 == 0) || (v1_33.N(com.yunke.rpa.api.By.a.q("CheckBox")) == null)) {
                                                        int v1_35 = v4_21.element;
                                                        v4_21.element = (v1_35 + 1);
                                                        kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_35);
                                                    }
                                                    v1_36 = v4_21.element;
                                                    v13_1 = v4_21;
                                                    v14 = v5_15;
                                                    v5_16 = v5_15.p();
                                                    v4_15 = v3_23;
                                                    v3_24 = v7_25;
                                                    while (v1_36 < v5_16) {
                                                        Object v7_27 = v14.o(v1_36);
                                                        if (v7_27 != null) {
                                                            Object v7_28 = v7_27.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                                                            if (v7_28 != null) {
                                                                if (v7_28.n()) {
                                                                    int v17 = v5_16;
                                                                    if (v3_24.element > 0) {
                                                                    } else {
                                                                        int v1_43 = com.yunke.rpa.api.By.a.q("Button").r0("发送");
                                                                        v6.a = v13_1;
                                                                        v6.b = 0;
                                                                        v6.c = 0;
                                                                        v6.f = v4_15;
                                                                        v6.i = 16;
                                                                        v1_5 = v1_43.l0(100, v6);
                                                                        if (v1_5 != v2_2) {
                                                                            int v3_31 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                            if (v3_31 == 0) {
                                                                                int v1_47 = com.yunke.helper.script.Script.a.n();
                                                                                Object v2_7 = v13_1.element;
                                                                                int v3_33 = new StringBuilder();
                                                                                v3_33.append("choosePhoto------ success---startIndex=");
                                                                                v3_33.append(v2_7);
                                                                                com.yunke.util.j.c(v1_47, v3_33.toString());
                                                                                return 0;
                                                                            } else {
                                                                                v6.a = v13_1;
                                                                                v6.i = 17;
                                                                                if (com.yunke.rpa.uni.UiObject.w(v3_31, v4_15, 0, v6, 2, 0) != v2_2) {
                                                                                    v2_5 = v13_1;
                                                                                    v13_1 = v2_5;
                                                                                    v1_47 = com.yunke.helper.script.Script.a.n();
                                                                                    v2_7 = v13_1.element;
                                                                                    v3_33 = new StringBuilder();
                                                                                    v3_33.append("choosePhoto------ success---startIndex=");
                                                                                    v3_33.append(v2_7);
                                                                                    com.yunke.util.j.c(v1_47, v3_33.toString());
                                                                                    return 0;
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    v6.a = v3_24;
                                                                    v6.b = v14;
                                                                    v6.c = v13_1;
                                                                    v6.f = v4_15;
                                                                    v6.d = v1_36;
                                                                    v6.e = v5_16;
                                                                    v6.i = 14;
                                                                    if (com.yunke.rpa.uni.UiObject.w(v7_28, v4_15, 0, v6, 2, 0) != v2_2) {
                                                                        v5_13 = v4_15;
                                                                        v7_26 = v13_1;
                                                                        v8_13 = v14;
                                                                        v13_3 = v3_24;
                                                                        v3_19 = v5_16;
                                                                        v4_17 = v1_36;
                                                                        v6.a = v13_3;
                                                                        v6.b = v8_13;
                                                                        v6.c = v7_26;
                                                                        v6.f = v5_13;
                                                                        v6.d = v4_17;
                                                                        v6.e = v3_19;
                                                                        v6.i = 15;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                                            v13_3.element = (v13_3.element - 1);
                                                                            v1_36 = v4_17;
                                                                            v4_15 = v5_13;
                                                                            v14 = v8_13;
                                                                            v5_16 = v3_19;
                                                                            v3_24 = v13_3;
                                                                            v13_1 = v7_26;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    return 0;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return "查找相册列表失败";
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v6.a = v5_1;
                                    v6.d = v3_10;
                                    v6.f = v4_3;
                                    v6.i = 10;
                                    if (com.yunke.rpa.uni.UiObject.w(v1_24, v4_3, 0, v6, 2, 0) != v2_2) {
                                        v3_22 = v4_3;
                                        v4_16 = v3_10;
                                        v4_3 = v3_22;
                                        v3_10 = v4_16;
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "choosePhoto------ 顶部的字体获取正常，去选择目录----");
                            Object v7_7 = v1_6.u0();
                            if (v7_7 == null) {
                                v3_11 = v1_6;
                                v5_8 = v4_3;
                                v1_9 = 0;
                                v4_1 = v3_4;
                                v7_1 = v5_1;
                                int v4_10;
                                Object v16_3;
                                int v17_2;
                                if (v1_9 != 0) {
                                    v16_3 = v4_1;
                                    v4_10 = v5_8;
                                    v17_2 = v7_1;
                                } else {
                                    v6.a = v7_1;
                                    v6.b = 0;
                                    v6.d = v4_1;
                                    v6.f = v5_8;
                                    v6.i = 4;
                                    v16_3 = v4_1;
                                    v4_10 = v5_8;
                                    v17_2 = v7_1;
                                    if (com.yunke.rpa.uni.UiObject.w(v3_11, v4_10, 0, v6, 2, 0) == v2_2) {
                                        return v2_2;
                                    }
                                }
                                v3_0 = v4_10;
                                v4_0 = v16_3;
                                v5_1 = v17_2;
                                v6.a = v5_1;
                                v6.b = 0;
                                v6.d = v4_0;
                                v6.f = v3_0;
                                v6.i = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                    Object v7_10 = com.yunke.common.b.b();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_10, "getSaveDownFile()");
                                    int v1_16 = com.yunke.rpa.api.By.a.R0(v7_10).m("TextView");
                                    v6.a = v5_1;
                                    v6.d = v4_0;
                                    v6.f = v3_0;
                                    v6.i = 6;
                                    v1_5 = v1_16.l0(500, v6);
                                    if (v1_5 != v2_2) {
                                        int v1_18;
                                        int v4_11 = v3_0;
                                        int v3_14 = v4_0;
                                        int v1_17 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                        if (v1_17 == 0) {
                                            v1_18 = v3_14;
                                            v3_16 = v4_11;
                                        } else {
                                            v6.a = v5_1;
                                            v6.d = v3_14;
                                            v6.f = v4_11;
                                            v6.i = 7;
                                            v1_18 = v3_14;
                                            if (com.yunke.rpa.uni.UiObject.w(v1_17, v4_11, 0, v6, 2, 0) != v2_2) {
                                                v3_16 = v4_11;
                                            }
                                        }
                                        v4_14 = v1_18;
                                        v6.a = v5_1;
                                        v6.d = v4_14;
                                        v6.f = v3_16;
                                        v6.i = 8;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                            v4_3 = v3_16;
                                            v3_10 = v4_14;
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                v6.a = v5_1;
                                v6.b = v1_6;
                                v6.d = v3_4;
                                v6.f = v4_3;
                                v6.i = 3;
                                if (com.yunke.rpa.uni.UiObject.w(v7_7, v4_3, 0, v6, 2, 0) != v2_2) {
                                    v5_4 = v1_6;
                                    v3_1 = v4_3;
                                    v4_1 = v3_4;
                                    v7_1 = v5_1;
                                    v1_9 = kotlin.Unit.INSTANCE;
                                    v5_8 = v3_1;
                                    v3_11 = v5_4;
                                } else {
                                    return v2_2;
                                }
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_5 = v6.f;
                int v4_4 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v7_3 = ((com.yunke.helper.script.util.WechatChattingManager) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v1_1 = v4_4;
                break;
            case 2:
                int v3_2 = v6.f;
                int v4_2 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_3 = v3_2;
                v3_4 = v4_2;
                break;
            case 3:
                v3_1 = v6.f;
                v4_1 = v6.d;
                v5_4 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_0 = v6.f;
                v4_0 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_0 = v6.f;
                v4_0 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v3_0 = v6.f;
                v4_0 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                v3_16 = v6.f;
                v4_14 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 8:
                v3_16 = v6.f;
                v4_14 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 9:
                int v3_35 = v6.f;
                int v4_25 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_3 = v3_35;
                v3_10 = v4_25;
                break;
            case 10:
                v3_22 = v6.f;
                v4_16 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 11:
                v3_23 = v6.f;
                v4_18 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 12:
                v3_23 = v6.f;
                v4_18 = v6.d;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 13:
                v3_23 = v6.f;
                v4_21 = ((kotlin.jvm.internal.Ref$IntRef) v6.c);
                v5_15 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v7_25 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 14:
                v3_19 = v6.e;
                v4_17 = v6.d;
                v5_13 = v6.f;
                v7_26 = ((kotlin.jvm.internal.Ref$IntRef) v6.c);
                v8_13 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v13_3 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 15:
                v3_19 = v6.e;
                v4_17 = v6.d;
                v5_13 = v6.f;
                v7_26 = ((kotlin.jvm.internal.Ref$IntRef) v6.c);
                v8_13 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v13_3 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 16:
                int v3_15 = v6.f;
                int v4_13 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v13_1 = v4_13;
                v4_15 = v3_15;
                break;
            case 17:
                v2_5 = ((kotlin.jvm.internal.Ref$IntRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_36++;
    }

    public final Object o0(String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.util.WechatChattingManager$g0)) {
            v0_3 = new com.yunke.helper.script.util.WechatChattingManager$g0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatChattingManager$g0) p13);
            com.yunke.helper.script.util.WechatChattingManager v1_4 = ((com.yunke.helper.script.util.WechatChattingManager$g0) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$g0) p13).d = (v1_4 - -2147483648);
            }
        }
        int v4_0 = v0_3;
        Object v13_1 = v4_0.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatChattingManager v1_1 = v4_0.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
            v4_0.a = p12;
            v4_0.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v0_1) {
                v4_0.a = p12;
                v4_0.d = 2;
                v13_1 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v4_0, 2, 0);
                if (v13_1 != v0_1) {
                    if (!((Boolean) v13_1).booleanValue()) {
                        return "查找文件相册失败";
                    } else {
                        v4_0.a = p12;
                        v4_0.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v0_1) {
                            v4_0.a = 0;
                            v4_0.d = 4;
                            v13_1 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, p12, 0, 0, 0, 0, v4_0, 30, 0);
                            if (v13_1 == v0_1) {
                                return v0_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p12 = ((String) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v1_1 == 2) {
                    p12 = ((String) v4_0.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        p12 = ((String) v4_0.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        }
                    }
                }
            }
        }
        if (!((Boolean) v13_1).booleanValue()) {
            return "发送失败";
        } else {
            return "";
        }
    }

    public final Object q0(String p15, boolean p16, boolean p17, kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WechatChattingManager$i0)) {
            v1_1 = new com.yunke.helper.script.util.WechatChattingManager$i0(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatChattingManager$i0) p18);
            boolean v2_6 = ((com.yunke.helper.script.util.WechatChattingManager$i0) p18).g;
            if ((v2_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$i0) p18).g = (v2_6 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$i0 v5 = v1_1;
        boolean v2_1;
        boolean v4_1;
        boolean v3_3;
        boolean v13;
        Object v6_1;
        boolean v3_6;
        boolean v12_0;
        boolean v2_3;
        boolean v4_3;
        boolean v2_8;
        Object v6_3;
        Object v0_22;
        Object v0_7 = v5.e;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                if (!android.text.TextUtils.isEmpty(p15)) {
                    Object v0_26 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                    v5.a = p15;
                    v5.c = p16;
                    v5.d = p17;
                    v5.g = 1;
                    Object v0_27 = v0_26.l0(50, v5);
                    if (v0_27 != v1_2) {
                        v2_8 = v0_27;
                        v12_0 = p16;
                        v13 = p17;
                        v0_22 = p15;
                        boolean v2_11 = ((com.yunke.rpa.uni.UiObject) v2_8);
                        if (!v2_11) {
                        } else {
                            boolean v3_9 = v2_11.getText();
                            if ((v3_9) && (!android.text.TextUtils.isEmpty(v3_9))) {
                                if (kotlin.text.StringsKt.startsWith$default(v3_9, kotlin.text.StringsKt.take(v0_22, 10), 0, 2, 0)) {
                                } else {
                                    v5.a = v0_22;
                                    v5.b = v2_11;
                                    v5.c = v12_0;
                                    v5.d = v13;
                                    v5.g = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v2_11, 0, 0, v5, 3, 0) != v1_2) {
                                        v6_1 = v0_22;
                                        v4_1 = v2_11;
                                        v3_3 = v12_0;
                                        v2_1 = v13;
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了输入框");
                                        v5.a = v6_1;
                                        v5.b = v4_1;
                                        v5.c = v3_3;
                                        v5.d = v2_1;
                                        v5.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(2500, v5) != v1_2) {
                                            if (!v3_3) {
                                                v4_1.L0(v6_1, v3_3, v2_1);
                                            } else {
                                                v4_1.H0(v6_1);
                                            }
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没输入成功，再次输入下");
                                            v5.a = 0;
                                            v5.b = 0;
                                            v5.g = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(2500, v5) != v1_2) {
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                }
                            } else {
                                v5.a = v0_22;
                                v5.b = v2_11;
                                v5.c = v12_0;
                                v5.d = v13;
                                v5.g = 2;
                                if (com.yunke.rpa.uni.UiObject.B(v2_11, 0, 0, v5, 3, 0) != v1_2) {
                                    v6_3 = v0_22;
                                    v4_3 = v2_11;
                                    v3_6 = v12_0;
                                    v2_3 = v13;
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了输入框");
                                    v5.a = v6_3;
                                    v5.b = v4_3;
                                    v5.c = v3_6;
                                    v5.d = v2_3;
                                    v5.g = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2500, v5) != v1_2) {
                                        if (!v3_6) {
                                            v4_3.L0(v6_3, v3_6, v2_3);
                                        } else {
                                            v4_3.H0(v6_3);
                                        }
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "输入框为空，重新输入");
                                        v5.a = 0;
                                        v5.b = 0;
                                        v5.g = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(2500, v5) != v1_2) {
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            }
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                boolean v2_7 = v5.d;
                boolean v3_7 = v5.c;
                boolean v4_9 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v13 = v2_7;
                v12_0 = v3_7;
                v2_8 = v0_7;
                v0_22 = v4_9;
                break;
            case 2:
                v2_3 = v5.d;
                v3_6 = v5.c;
                v4_3 = ((com.yunke.rpa.uni.UiObject) v5.b);
                v6_3 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 3:
                v2_3 = v5.d;
                v3_6 = v5.c;
                v4_3 = ((com.yunke.rpa.uni.UiObject) v5.b);
                v6_3 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 5:
                v2_1 = v5.d;
                v3_3 = v5.c;
                v4_1 = ((com.yunke.rpa.uni.UiObject) v5.b);
                v6_1 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 6:
                v2_1 = v5.d;
                v3_3 = v5.c;
                v4_1 = ((com.yunke.rpa.uni.UiObject) v5.b);
                v6_1 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object s(String p21, boolean p22, kotlin.coroutines.Continuation p23)
    {
        com.yunke.rpa.uni.UiObject v2_1;
        int v0_0 = p21;
        if (!(p23 instanceof com.yunke.helper.script.util.WechatChattingManager$h)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$h(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$h) p23);
            com.yunke.helper.script.util.WechatChattingManager v3_2 = ((com.yunke.helper.script.util.WechatChattingManager$h) p23).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$h) p23).i = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$h v7 = v2_1;
        int v0_6;
        int v0_7;
        com.yunke.rpa.uni.BySelector v10_15;
        int v0_8;
        com.yunke.rpa.uni.UiObject v4_33;
        Boolean v5_17;
        com.yunke.rpa.uni.BySelector v8_0;
        com.yunke.rpa.uni.UiObject v6_9;
        int v0_28;
        Boolean v5_18;
        Boolean v5_0;
        com.yunke.rpa.uni.UiObject v13_0;
        com.yunke.rpa.uni.BySelector v10_1;
        int v9_3;
        com.yunke.rpa.uni.UiObject v4_1;
        int v0_13;
        int v9_4;
        Boolean v5_3;
        Boolean v5_4;
        int v9_5;
        com.yunke.rpa.uni.UiObject v4_39;
        Boolean v5_23;
        com.yunke.rpa.uni.BySelector v10_4;
        com.yunke.rpa.uni.UiObject v4_40;
        com.yunke.rpa.uni.BySelector v10_5;
        com.yunke.rpa.uni.UiObject v4_4;
        String v1_1;
        com.yunke.rpa.uni.BySelector v10_6;
        com.yunke.rpa.uni.BySelector v8_8;
        com.yunke.rpa.uni.UiObject v4_6;
        com.yunke.rpa.uni.UiObject v4_44;
        com.yunke.rpa.uni.UiObject v6_2;
        com.yunke.rpa.uni.UiObject v2_5;
        int v0_2;
        long v14_1;
        com.yunke.rpa.uni.UiObject v6_3;
        int v0_3;
        long v14_2;
        com.yunke.rpa.uni.UiObject v4_10;
        com.yunke.rpa.uni.UiObject v4_47;
        int v0_4;
        Boolean v5_14;
        String v1_6 = v7.g;
        com.yunke.rpa.uni.UiObject v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                String v1_3 = com.yunke.helper.script.Script.a.n();
                com.yunke.rpa.uni.UiObject v4_14 = new StringBuilder();
                v4_14.append("clickPhotoText------");
                v4_14.append(p21);
                com.yunke.util.j.c(v1_3, v4_14.toString());
                String v1_5 = com.yunke.rpa.api.By.a.z("更多功能按钮，已折叠");
                v7.a = p21;
                v7.d = p22;
                v7.i = 1;
                v1_6 = v1_5.l0(1000, v7);
                if (v1_6 != v2_2) {
                    v5_4 = p22;
                    com.yunke.rpa.uni.UiObject v4_18 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v4_18 == null) {
                        v13_0 = "GridView";
                        v1_1 = 0;
                        v7.a = v0_0;
                        v7.d = v5_4;
                        v7.i = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v2_2) {
                            v6_3 = v0_0;
                            v0_3 = v5_4;
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "clickPhotoText------222222");
                            v4_6 = new kotlin.jvm.internal.Ref$ObjectRef();
                            Boolean v5_9 = com.yunke.rpa.api.By.a.q(v13_0).w0(1);
                            v7.a = v6_3;
                            v7.b = v4_6;
                            v7.c = v4_6;
                            v7.d = v0_3;
                            v7.i = 4;
                            v5_3 = v5_9.l0(50, v7);
                            if (v5_3 != v2_2) {
                                v8_0 = v6_3;
                                v6_2 = v4_6;
                                v4_6.element = v5_3;
                                if (v6_2.element != null) {
                                    if (v6_2.element != null) {
                                        if ((kotlin.jvm.internal.Intrinsics.areEqual("相册", v8_0)) || (kotlin.jvm.internal.Intrinsics.areEqual("红包", v8_0))) {
                                            v14_2 = 1300;
                                            v10_5 = v0_3;
                                            v9_3 = v1_1;
                                            v4_39 = v6_2;
                                            v0_8 = 2;
                                            if (v9_3 >= v0_8) {
                                                int v0_10 = com.yunke.rpa.api.By.a.q(v13_0);
                                                v7.a = v8_0;
                                                v7.b = v4_39;
                                                v7.c = v4_39;
                                                v7.d = v10_5;
                                                v7.i = 12;
                                                int v0_11 = v0_10.l0(50, v7);
                                                if (v0_11 != v2_2) {
                                                    v5_17 = v4_39;
                                                    v4_40 = v0_11;
                                                    v0_3 = v10_5;
                                                    v10_6 = v8_0;
                                                    v8_8 = v5_17;
                                                    com.yunke.rpa.uni.UiObject v4_41 = ((com.yunke.rpa.uni.UiObject) v4_40);
                                                    if (v4_41 != null) {
                                                        v5_17.element = v4_41;
                                                        v7.a = v10_6;
                                                        v7.b = v8_8;
                                                        v7.c = 0;
                                                        v7.d = v0_3;
                                                        v7.i = 13;
                                                        if (kotlinx.coroutines.DelayKt.delay(v14_2, v7) != v2_2) {
                                                            v4_44 = v8_8;
                                                            v5_18 = v10_6;
                                                            long v14_4 = v0_3;
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sss---");
                                                            int v0_18 = ((com.yunke.rpa.uni.UiObject) v4_44.element).p();
                                                            v9_5 = v1_1;
                                                            while (v9_5 < v0_18) {
                                                                com.yunke.rpa.uni.UiObject v6_20;
                                                                com.yunke.rpa.uni.UiObject v6_19 = ((com.yunke.rpa.uni.UiObject) v4_44.element).o(v9_5);
                                                                if (v6_19 == null) {
                                                                    v6_20 = 0;
                                                                } else {
                                                                    v6_20 = v6_19.N(com.yunke.rpa.api.By.a.q("TextView"));
                                                                }
                                                                com.yunke.rpa.uni.UiObject v6_21;
                                                                com.yunke.rpa.uni.BySelector v10_11 = com.yunke.helper.script.Script.a.n();
                                                                if (v6_20 == null) {
                                                                    v6_21 = 0;
                                                                } else {
                                                                    v6_21 = v6_20.Q0();
                                                                }
                                                                com.yunke.rpa.uni.UiObject v13_3 = new StringBuilder();
                                                                v13_3.append("findOne--");
                                                                v13_3.append(v6_21);
                                                                com.yunke.util.j.c(v10_11, v13_3.toString());
                                                                com.yunke.rpa.uni.UiObject v6_25 = ((com.yunke.rpa.uni.UiObject) v4_44.element).o(v9_5);
                                                                if ((v6_25 == null) || (v6_25.N(com.yunke.rpa.api.By.a.R0(v5_18).m("TextView")) == null)) {
                                                                    v9_5++;
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject v13_4 = ((com.yunke.rpa.uni.UiObject) v4_44.element).o(v9_5);
                                                                    if (v13_4 == null) {
                                                                        int v9_6;
                                                                        int v0_25 = com.yunke.helper.script.Script.a.n();
                                                                        if (((com.yunke.rpa.uni.UiObject) v4_44.element).o(v9_5) != null) {
                                                                            v9_6 = v1_1;
                                                                        } else {
                                                                            v9_6 = 1;
                                                                        }
                                                                        String v1_9 = new StringBuilder();
                                                                        v1_9.append("---sss111---");
                                                                        v1_9.append(v9_6);
                                                                        com.yunke.util.j.c(v0_25, v1_9.toString());
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    } else {
                                                                        v7.a = v4_44;
                                                                        v7.b = 0;
                                                                        v7.e = v9_5;
                                                                        v7.i = 14;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v13_4, v14_4, 0, v7, 2, 0) != v2_2) {
                                                                            v2_5 = v4_44;
                                                                            v0_7 = v9_5;
                                                                            v9_5 = v0_7;
                                                                            v4_44 = v2_5;
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                com.yunke.helper.accessibility.n.v1(((com.yunke.rpa.uni.UiObject) v4_39.element), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_5));
                                                v7.a = v8_0;
                                                v7.b = v4_39;
                                                v7.c = 0;
                                                v7.d = v10_5;
                                                v7.e = v0_8;
                                                v7.f = v9_3;
                                                v7.i = 11;
                                                if (kotlinx.coroutines.DelayKt.delay(v14_2, v7) != v2_2) {
                                                    v5_23 = v4_39;
                                                    v4_47 = v0_8;
                                                    v0_13 = v9_3;
                                                    v9_3 = (v0_13 + 1);
                                                    v0_8 = v4_47;
                                                    v4_39 = v5_23;
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            v9_4 = v1_1;
                                            v4_44 = v6_2;
                                            v5_18 = v8_0;
                                            v6_9 = 2;
                                            if (v9_4 >= v6_9) {
                                                com.yunke.rpa.uni.UiObject v6_12 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q(v13_0), v1_1, 1, 0);
                                                if (v6_12 != null) {
                                                    v4_44.element = v6_12.get((v6_12.size() - 1));
                                                    v7.a = v5_18;
                                                    v7.b = v4_44;
                                                    v7.c = 0;
                                                    v7.d = v0_3;
                                                    v7.i = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(1300, v7) != v2_2) {
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                                                }
                                            } else {
                                                com.yunke.helper.accessibility.n.p1(((com.yunke.rpa.uni.UiObject) v4_44.element), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_3));
                                                v7.a = v5_18;
                                                v7.b = v4_44;
                                                v7.c = 0;
                                                v7.d = v0_3;
                                                v7.e = v6_9;
                                                v7.f = v9_4;
                                                v7.i = 9;
                                                if (kotlinx.coroutines.DelayKt.delay(1300, v7) != v2_2) {
                                                    v10_15 = v0_3;
                                                    v0_28 = v9_4;
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "clickPhotoText------gridView == null");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject v4_28 = com.yunke.rpa.api.By.a.z("更多功能按钮，已折叠");
                                    v7.a = v8_0;
                                    v7.b = v6_2;
                                    v7.c = 0;
                                    v7.d = v0_3;
                                    v7.i = 5;
                                    v4_4 = v4_28.l0(1000, v7);
                                    if (v4_4 != v2_2) {
                                        v5_0 = v0_3;
                                        v0_2 = v6_2;
                                        v10_1 = v8_0;
                                        com.yunke.rpa.uni.UiObject v4_29 = ((com.yunke.rpa.uni.UiObject) v4_4);
                                        if (v4_29 == null) {
                                            v7.a = v10_1;
                                            v7.b = v0_2;
                                            v7.d = v5_0;
                                            v7.i = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v2_2) {
                                                v4_33 = v0_2;
                                                v0_3 = v5_0;
                                                v14_1 = v10_1;
                                                Boolean v5_13 = com.yunke.rpa.api.By.a.q(v13_0).w0(1);
                                                v7.a = v14_1;
                                                v7.b = v4_33;
                                                v7.c = v4_33;
                                                v7.d = v0_3;
                                                v7.i = 8;
                                                v5_14 = v5_13.l0(50, v7);
                                                if (v5_14 != v2_2) {
                                                    v10_4 = v4_33;
                                                    v4_33.element = v5_14;
                                                    v6_2 = v10_4;
                                                    v8_0 = v14_1;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            v7.a = v10_1;
                                            v7.b = v0_2;
                                            v7.d = v5_0;
                                            v7.i = 6;
                                            if (com.yunke.rpa.uni.UiObject.B(v4_29, v5_0, 0, v7, 2, 0) != v2_2) {
                                                v4_1 = v0_2;
                                                v0_6 = v5_0;
                                                v5_0 = v0_6;
                                                v0_2 = v4_1;
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        v7.a = v0_0;
                        v7.d = v5_4;
                        v7.i = 2;
                        v13_0 = "GridView";
                        v1_1 = 0;
                        if (com.yunke.rpa.uni.UiObject.B(v4_18, v5_4, 0, v7, 2, 0) != v2_2) {
                            v4_10 = v0_0;
                            v0_4 = v5_4;
                            v5_4 = v0_4;
                            v0_0 = v4_10;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                int v0_5 = v7.d;
                com.yunke.rpa.uni.UiObject v4_12 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_4 = v0_5;
                v0_0 = v4_12;
                break;
            case 2:
                v0_4 = v7.d;
                v4_10 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = "GridView";
                v1_1 = 0;
                break;
            case 3:
                v0_3 = v7.d;
                com.yunke.rpa.uni.UiObject v4_8 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v6_3 = v4_8;
                v13_0 = "GridView";
                v1_1 = 0;
                break;
            case 4:
                v0_3 = v7.d;
                v4_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.c);
                Boolean v5_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                com.yunke.rpa.uni.UiObject v6_1 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = "GridView";
                v8_0 = v6_1;
                v6_2 = v5_2;
                v5_3 = v1_6;
                v1_1 = 0;
                break;
            case 5:
                int v0_1 = v7.d;
                com.yunke.rpa.uni.UiObject v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v10_1 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_0 = v0_1;
                v0_2 = v4_3;
                v13_0 = "GridView";
                v4_4 = v1_6;
                v1_1 = 0;
                break;
            case 6:
                v0_6 = v7.d;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v10_1 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = "GridView";
                v1_1 = 0;
                break;
            case 7:
                v0_3 = v7.d;
                v4_33 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v10_1 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = "GridView";
                v1_1 = 0;
                break;
            case 8:
                v0_3 = v7.d;
                v4_33 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.c);
                v10_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v14_1 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_14 = v1_6;
                v13_0 = "GridView";
                v1_1 = 0;
                break;
            case 9:
                v0_28 = v7.f;
                com.yunke.rpa.uni.UiObject v4_49 = v7.e;
                v10_15 = v7.d;
                com.yunke.rpa.uni.UiObject v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                long v14_9 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v6_9 = v4_49;
                v1_1 = 0;
                v4_44 = v13_8;
                v5_18 = v14_9;
                v13_0 = "GridView";
                break;
            case 10:
            case 13:
                v0_3 = v7.d;
                v4_44 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v5_18 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = 0;
                break;
            case 11:
                v0_13 = v7.f;
                v4_47 = v7.e;
                v10_5 = v7.d;
                com.yunke.rpa.uni.UiObject v13_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                long v14_7 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = 0;
                v5_23 = v13_6;
                v13_0 = "GridView";
                v8_0 = v14_7;
                v14_2 = 1300;
                break;
            case 12:
                v0_3 = v7.d;
                com.yunke.rpa.uni.UiObject v4_46 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.c);
                v8_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v10_6 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_17 = v4_46;
                v14_2 = 1300;
                v4_40 = v1_6;
                v1_1 = 0;
                break;
            case 14:
                v0_7 = v7.e;
                v2_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v9_4 = (v0_28 + 1);
        v0_3 = v10_15;
    }

    public final Object u(String p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        Object v0_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.util.WechatChattingManager$i)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$i(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$i) p21);
            com.yunke.helper.script.util.WechatChattingManager v3_2 = ((com.yunke.helper.script.util.WechatChattingManager$i) p21).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$i) p21).h = (v3_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.BySelector v7_0 = v2_1;
        int v5_3;
        String v4_14;
        Object v0_6;
        Object v0_2;
        StringBuilder v9_1;
        String v4_11;
        int v18;
        com.yunke.rpa.uni.UiObject v12_0;
        StringBuilder v9_2;
        String v4_12;
        Object v0_18;
        Object v0_9;
        int v5_2;
        Object v0_14;
        com.yunke.rpa.uni.UiObject v6_2;
        int v1_6;
        int v1_4 = v7_0.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                int v1_30 = com.yunke.helper.script.Script.a.n();
                String v4_27 = new StringBuilder();
                v4_27.append("clickPhotoText------");
                v4_27.append(p20);
                com.yunke.util.j.c(v1_30, v4_27.toString());
                v7_0.a = p20;
                v7_0.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v2_2) {
                    int v1_3 = com.yunke.rpa.api.By.a.z("更多功能按钮，已折叠");
                    v7_0.a = v0_0;
                    v7_0.h = 2;
                    v1_4 = v1_3.l0(1000, v7_0);
                    if (v1_4 != v2_2) {
                        String v4_2 = ((com.yunke.rpa.uni.UiObject) v1_4);
                        if (v4_2 != null) {
                            v7_0.a = v0_0;
                            v7_0.h = 3;
                            v12_0 = 1500;
                            v1_6 = "GridView";
                            v18 = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v4_2, 0, 0, v7_0, 3, 0) != v2_2) {
                                v7_0.a = v0_0;
                                v7_0.h = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v12_0, v7_0) != v2_2) {
                                    int v5_1 = v0_0;
                                    v0_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                    String v4_10 = com.yunke.rpa.api.By.a.q(v1_6);
                                    v7_0.a = v5_1;
                                    v7_0.b = v0_2;
                                    v7_0.c = v0_2;
                                    v7_0.h = 5;
                                    v4_11 = v4_10.l0(1000, v7_0);
                                    if (v4_11 != v2_2) {
                                        v6_2 = v5_1;
                                        v5_2 = v0_2;
                                        v0_2.element = v4_11;
                                        if (v5_2.element != null) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual("相册", v6_2)) {
                                                v9_1 = v18;
                                                v0_6 = 0;
                                                if (v0_6 >= v9_1) {
                                                    Object v0_8 = com.yunke.rpa.api.By.a.q(v1_6);
                                                    v7_0.a = v6_2;
                                                    v7_0.b = v5_2;
                                                    v7_0.c = v5_2;
                                                    v7_0.h = 9;
                                                    v1_4 = v0_8.l0(50, v7_0);
                                                    if (v1_4 != v2_2) {
                                                        v0_9 = v5_2;
                                                        v4_12 = v0_9;
                                                        v5_3 = v6_2;
                                                        v0_9.element = v1_4;
                                                        if (v4_12.element != null) {
                                                            v7_0.a = v5_3;
                                                            v7_0.b = v4_12;
                                                            v7_0.c = 0;
                                                            v7_0.h = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(1300, v7_0) != v2_2) {
                                                                v0_14 = v4_12;
                                                                v4_14 = v5_3;
                                                                com.yunke.helper.script.util.WechatChattingManager$i v15 = v7_0;
                                                                com.yunke.util.LogUtils.a.c("---sss---");
                                                                int v1_20 = ((com.yunke.rpa.uni.UiObject) v0_14.element).p();
                                                                int v5_6 = 0;
                                                                while (v5_6 < v1_20) {
                                                                    com.yunke.rpa.uni.UiObject v6_6;
                                                                    com.yunke.rpa.uni.UiObject v6_5 = ((com.yunke.rpa.uni.UiObject) v0_14.element).o(v5_6);
                                                                    if (v6_5 == null) {
                                                                        v6_6 = 0;
                                                                    } else {
                                                                        v6_6 = v6_5.N(com.yunke.rpa.api.By.a.q("TextView"));
                                                                    }
                                                                    com.yunke.rpa.uni.UiObject v6_7;
                                                                    if (v6_6 == null) {
                                                                        v6_7 = 0;
                                                                    } else {
                                                                        v6_7 = v6_6.Q0();
                                                                    }
                                                                    StringBuilder v9_5 = new StringBuilder();
                                                                    v9_5.append("findOne--");
                                                                    v9_5.append(v6_7);
                                                                    com.yunke.util.LogUtils.a.c(v9_5.toString());
                                                                    com.yunke.rpa.uni.UiObject v6_11 = ((com.yunke.rpa.uni.UiObject) v0_14.element).o(v5_6);
                                                                    if ((v6_11 == null) || (v6_11.N(com.yunke.rpa.api.By.a.R0(v4_14).m("TextView")) == null)) {
                                                                        v5_6++;
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject v12_4 = ((com.yunke.rpa.uni.UiObject) v0_14.element).o(v5_6);
                                                                        if (v12_4 == null) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        } else {
                                                                            v15.a = 0;
                                                                            v15.b = 0;
                                                                            v15.h = 11;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v12_4, 0, 0, v15, 3, 0) != v2_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Object v0_27 = com.yunke.helper.script.Script.a.n();
                                                                int v1_22 = new StringBuilder();
                                                                v1_22.append("clickPhotoTextNoSuspend面板中未找到目标项，text=");
                                                                v1_22.append(v4_14);
                                                                com.yunke.util.j.c(v0_27, v1_22.toString());
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            Object v0_16 = com.yunke.helper.script.Script.a.n();
                                                            int v1_11 = new StringBuilder();
                                                            v1_11.append("clickPhotoTextNoSuspend相册滑动后未找到GridView，text=");
                                                            v1_11.append(v5_3);
                                                            com.yunke.util.j.c(v0_16, v1_11.toString());
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.helper.accessibility.n.u1(((com.yunke.rpa.uni.UiObject) v5_2.element));
                                                    v7_0.a = v6_2;
                                                    v7_0.b = v5_2;
                                                    v7_0.c = 0;
                                                    v7_0.d = v9_1;
                                                    v7_0.e = v0_6;
                                                    v7_0.h = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(800, v7_0) != v2_2) {
                                                        v0_6++;
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                v0_18 = 0;
                                                v4_14 = v6_2;
                                                v9_2 = v18;
                                                if (v0_18 >= v9_2) {
                                                    Object v0_21 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q(v1_6), 0, 1, 0);
                                                    if (v0_21 != null) {
                                                        v5_2.element = v0_21.get((v0_21.size() - 1));
                                                        v7_0.a = v4_14;
                                                        v7_0.b = v5_2;
                                                        v7_0.c = 0;
                                                        v7_0.h = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(1300, v7_0) != v2_2) {
                                                            v0_14 = v5_2;
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        Object v0_36 = com.yunke.helper.script.Script.a.n();
                                                        String v2_7 = new StringBuilder();
                                                        v2_7.append("clickPhotoTextNoSuspend滑动后未找到GridView，text=");
                                                        v2_7.append(v4_14);
                                                        com.yunke.util.j.c(v0_36, v2_7.toString());
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    com.yunke.helper.accessibility.n.o1(((com.yunke.rpa.uni.UiObject) v5_2.element));
                                                    v7_0.a = v4_14;
                                                    v7_0.b = v5_2;
                                                    v7_0.c = 0;
                                                    v7_0.d = v9_2;
                                                    v7_0.e = v0_18;
                                                    v7_0.h = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(800, v7_0) != v2_2) {
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object v0_39 = com.yunke.helper.script.Script.a.n();
                                            int v1_26 = new StringBuilder();
                                            v1_26.append("clickPhotoTextNoSuspend未找到GridView，面板未展开，text=");
                                            v1_26.append(v6_2);
                                            com.yunke.util.j.c(v0_39, v1_26.toString());
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            int v1_8 = com.yunke.helper.script.Script.a.n();
                            String v4_5 = new StringBuilder();
                            v4_5.append("clickPhotoTextNoSuspend未找到更多功能按钮，text=");
                            v4_5.append(v0_0);
                            com.yunke.util.j.c(v1_8, v4_5.toString());
                            v12_0 = 1500;
                            v1_6 = "GridView";
                            v18 = 2;
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v0_0 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 2:
                v0_0 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v0_0 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v0_0 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_6 = "GridView";
                v18 = 2;
                break;
            case 5:
                v0_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                String v4_24 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                int v5_12 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_2 = v5_12;
                v18 = 2;
                v5_2 = v4_24;
                v4_11 = v1_4;
                v1_6 = "GridView";
                break;
            case 6:
                v0_18 = v7_0.e;
                String v4_22 = v7_0.d;
                v5_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                com.yunke.rpa.uni.UiObject v6_19 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v9_2 = v4_22;
                v4_14 = v6_19;
                v1_6 = "GridView";
                break;
            case 7:
            case 10:
                v0_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v4_14 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v0_6 = v7_0.e;
                String v4_20 = v7_0.d;
                v5_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v6_2 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v9_1 = v4_20;
                v1_6 = "GridView";
                break;
            case 9:
                v0_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.c);
                v4_12 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.b);
                v5_3 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v0_18++;
    }

    public final Object v(String p18, kotlin.coroutines.Continuation p19)
    {
        Object v2_1;
        Object v0_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.util.WechatChattingManager$j)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$j(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$j) p19);
            com.yunke.helper.script.util.WechatChattingManager v3_2 = ((com.yunke.helper.script.util.WechatChattingManager$j) p19).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$j) p19).f = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$j v7 = v2_1;
        long v14_0;
        int v5_2;
        Object v0_9;
        com.yunke.rpa.uni.UiObject v4_23;
        com.yunke.rpa.uni.UiObject v4_10;
        Object v0_4;
        com.yunke.rpa.uni.UiObject v4_15;
        String v1_3;
        com.yunke.rpa.uni.BySelector v10_1;
        int v8_2;
        com.yunke.rpa.uni.UiObject v4_12;
        String v1_2 = v7.d;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                String v1_9 = com.yunke.helper.script.Script.a.n();
                com.yunke.rpa.uni.UiObject v4_37 = new StringBuilder();
                v4_37.append("clickPhotoText------");
                v4_37.append(p18);
                com.yunke.util.j.c(v1_9, v4_37.toString());
                String v1_1 = com.yunke.rpa.api.By.a.z("更多功能按钮，已折叠");
                v7.a = p18;
                v7.f = 1;
                v1_2 = v1_1.l0(1000, v7);
                if (v1_2 != v2_2) {
                    com.yunke.rpa.uni.UiObject v4_1 = ((com.yunke.rpa.uni.UiObject) v1_2);
                    if (v4_1 == null) {
                        v14_0 = 1;
                        v1_3 = 0;
                        v7.a = v0_0;
                        v7.f = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v2_2) {
                            v8_2 = v0_0;
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "clickPhotoText------222222");
                            v0_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                            com.yunke.rpa.uni.UiObject v4_9 = com.yunke.rpa.api.By.a.q("GridView").w0(v14_0);
                            v7.a = v8_2;
                            v7.b = v0_4;
                            v7.c = v0_4;
                            v7.f = 4;
                            v4_10 = v4_9.l0(50, v7);
                            if (v4_10 != v2_2) {
                                v5_2 = v0_4;
                                v0_4.element = v4_10;
                                if (v5_2.element != null) {
                                    if (v5_2.element != null) {
                                        com.yunke.util.LogUtils.a.c("---sss---");
                                        Object v0_14 = ((com.yunke.rpa.uni.UiObject) v5_2.element).p();
                                        int v6_3 = 0;
                                        while (v6_3 < v0_14) {
                                            int v9_6;
                                            int v9_5 = ((com.yunke.rpa.uni.UiObject) v5_2.element).o(v6_3);
                                            if (v9_5 == 0) {
                                                v9_6 = v1_3;
                                            } else {
                                                v9_6 = v9_5.N(com.yunke.rpa.api.By.a.q("TextView"));
                                            }
                                            int v9_7;
                                            if (v9_6 == 0) {
                                                v9_7 = v1_3;
                                            } else {
                                                v9_7 = v9_6.Q0();
                                            }
                                            StringBuilder v12_2 = new StringBuilder();
                                            v12_2.append("findOne--");
                                            v12_2.append(v9_7);
                                            com.yunke.util.LogUtils.a.c(v12_2.toString());
                                            int v9_11 = ((com.yunke.rpa.uni.UiObject) v5_2.element).o(v6_3);
                                            if ((v9_11 == 0) || (v9_11.N(com.yunke.rpa.api.By.a.R0(v8_2).m("TextView")) == null)) {
                                                v6_3++;
                                            } else {
                                                com.yunke.rpa.uni.UiObject v4_25 = ((com.yunke.rpa.uni.UiObject) v5_2.element).o(v6_3);
                                                if (v4_25 == null) {
                                                } else {
                                                    v7.a = v1_3;
                                                    v7.b = v1_3;
                                                    v7.c = v1_3;
                                                    v7.f = 9;
                                                    if (com.yunke.rpa.uni.UiObject.B(v4_25, 0, 0, v7, 3, 0) != v2_2) {
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            }
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "clickPhotoText------gridView == null");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    Object v0_7 = com.yunke.rpa.api.By.a.z("更多功能按钮，已折叠");
                                    v7.a = v8_2;
                                    v7.b = v5_2;
                                    v7.c = v1_3;
                                    v7.f = 5;
                                    Object v0_8 = v0_7.l0(1000, v7);
                                    if (v0_8 != v2_2) {
                                        v4_12 = v0_8;
                                        v0_9 = v5_2;
                                        v10_1 = v8_2;
                                        com.yunke.rpa.uni.UiObject v4_13 = ((com.yunke.rpa.uni.UiObject) v4_12);
                                        if (v4_13 == null) {
                                            v7.a = v10_1;
                                            v7.b = v0_9;
                                            v7.f = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v2_2) {
                                                v8_2 = v10_1;
                                                com.yunke.rpa.uni.UiObject v4_22 = com.yunke.rpa.api.By.a.q("GridView").w0(v14_0);
                                                v7.a = v8_2;
                                                v7.b = v0_9;
                                                v7.c = v0_9;
                                                v7.f = 8;
                                                v4_23 = v4_22.l0(50, v7);
                                                if (v4_23 != v2_2) {
                                                    v5_2 = v0_9;
                                                    v0_9.element = v4_23;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            v7.a = v10_1;
                                            v7.b = v0_9;
                                            v7.f = 6;
                                            if (com.yunke.rpa.uni.UiObject.B(v4_13, 0, 0, v7, 3, 0) != v2_2) {
                                                v4_15 = v10_1;
                                                v10_1 = v4_15;
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        v7.a = v0_0;
                        v7.f = 2;
                        v14_0 = 1;
                        v1_3 = 0;
                        if (com.yunke.rpa.uni.UiObject.B(v4_1, 0, 0, v7, 3, 0) != v2_2) {
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v0_0 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v0_0 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v0_0 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v1_3 = 0;
                break;
            case 4:
                v0_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.c);
                com.yunke.rpa.uni.UiObject v4_34 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v8_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v5_2 = v4_34;
                v4_10 = v1_2;
                v1_3 = 0;
                break;
            case 5:
                v0_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                com.yunke.rpa.uni.UiObject v4_32 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v10_1 = v4_32;
                v14_0 = 1;
                v4_12 = v1_2;
                v1_3 = 0;
                break;
            case 6:
                v0_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v4_15 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v1_3 = 0;
                break;
            case 7:
                v0_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                com.yunke.rpa.uni.UiObject v4_29 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v8_2 = v4_29;
                v14_0 = 1;
                v1_3 = 0;
                break;
            case 8:
                v0_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.c);
                com.yunke.rpa.uni.UiObject v4_27 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.b);
                v8_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v5_2 = v4_27;
                v4_23 = v1_2;
                v1_3 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
    }

    public final Object w(String p31, boolean p32, boolean p33, kotlin.coroutines.Continuation p34)
    {
        String v2_1;
        if (!(p34 instanceof com.yunke.helper.script.util.WechatChattingManager$k)) {
            v2_1 = new com.yunke.helper.script.util.WechatChattingManager$k(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatChattingManager$k) p34);
            int v3_14 = ((com.yunke.helper.script.util.WechatChattingManager$k) p34).h;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatChattingManager$k) p34).h = (v3_14 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager$k v7_0 = v2_1;
        kotlin.Unit v1_27;
        int v5_2;
        kotlin.Unit v4_2;
        int v3_6;
        int v3_16;
        int v3_0;
        int v6_1;
        int v13_1;
        int v9_2;
        int v3_9;
        String v21;
        int v5_0;
        int v5_1;
        int v6_12;
        long v20;
        long v8_4;
        kotlin.Unit v4_1;
        int v15_0;
        int v6_4;
        kotlin.Unit v1_1 = v7_0.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_0.a = this;
                v1_27 = p31;
                v7_0.b = p31;
                v3_16 = p32;
                v7_0.d = p32;
                v6_12 = p33;
                v7_0.e = p33;
                v7_0.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v7_0) != v2_2) {
                    v9_2 = this;
                    long v8_17 = new kotlin.jvm.internal.Ref$BooleanRef();
                    int v15_4 = com.yunke.rpa.api.By.a.R0(v1_27).w0(1);
                    v7_0.a = v9_2;
                    v7_0.b = v1_27;
                    v7_0.c = v8_17;
                    v7_0.d = v3_16;
                    v7_0.e = v6_12;
                    v7_0.h = 2;
                    kotlin.Unit v4_0 = v15_4.l0(2000, v7_0);
                    if (v4_0 != v2_2) {
                        v15_0 = v1_27;
                        v1_1 = v4_0;
                        v5_0 = v6_12;
                        v13_1 = v8_17;
                        v4_1 = v3_16;
                        v3_0 = v9_2;
                        kotlin.Unit v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_2 == null) {
                            kotlin.Unit v1_4 = com.yunke.helper.script.Script.a.n();
                            int v3_2 = new StringBuilder();
                            v3_2.append("点击按钮失败---");
                            v3_2.append(v15_0);
                            com.yunke.util.j.a(v1_4, v3_2.toString());
                            kotlin.Unit v1_5 = com.yunke.helper.accessibility.n.T(v15_0);
                            if (v1_5 == null) {
                                v20 = v4_1;
                                v21 = v5_0;
                                v5_2 = v13_1;
                                v4_2 = v15_0;
                                if (v5_2.element) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    v7_0.a = 0;
                                    v7_0.b = 0;
                                    v7_0.c = 0;
                                    v7_0.h = 6;
                                    com.yunke.helper.script.util.WechatChattingManager$k v26 = v7_0;
                                    v7_0 = v26;
                                    if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, v4_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v20, v21, 0, 0, 0, 0, v26, 1998814, 0) != v2_2) {
                                        v7_0.h = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v2_2) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                com.yunke.rpa.api.By.a.w(v1_5, v4_1, v5_0);
                                v7_0.a = v15_0;
                                v7_0.b = v13_1;
                                v7_0.c = 0;
                                v7_0.d = v4_1;
                                v7_0.e = v5_0;
                                v7_0.h = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2500, v7_0) != v2_2) {
                                    v3_6 = v5_0;
                                    v5_1 = v13_1;
                                    v6_1 = v15_0;
                                    v5_1.element = 1;
                                    kotlin.Unit v1_10 = com.yunke.helper.script.Script.a.n();
                                    long v8_1 = new StringBuilder();
                                    v8_1.append("点击按钮成功---");
                                    v8_1.append(v6_1);
                                    com.yunke.util.j.a(v1_10, v8_1.toString());
                                    v13_1 = v5_1;
                                    v15_0 = v6_1;
                                    v5_0 = v3_6;
                                } else {
                                }
                            }
                        } else {
                            v7_0.a = v3_0;
                            v7_0.b = v15_0;
                            v7_0.c = v13_1;
                            v7_0.d = v4_1;
                            v7_0.e = v5_0;
                            v7_0.h = 3;
                            if (com.yunke.rpa.uni.UiObject.C(v1_2, v4_1, v5_0, 0, v7_0, 4, 0) != v2_2) {
                                v8_4 = v3_0;
                                v3_9 = v5_0;
                                v5_2 = v13_1;
                                v6_4 = v15_0;
                                v7_0.a = v8_4;
                                v7_0.b = v6_4;
                                v7_0.c = v5_2;
                                v7_0.d = v4_1;
                                v7_0.e = v3_9;
                                v7_0.h = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2500, v7_0) != v2_2) {
                                    v5_2.element = 1;
                                    kotlin.Unit v1_15 = com.yunke.helper.script.Script.a.n();
                                    long v8_6 = new StringBuilder();
                                    v8_6.append("点击按钮成功---");
                                    v8_6.append(v6_4);
                                    com.yunke.util.j.a(v1_15, v8_6.toString());
                                    v21 = v3_9;
                                    v20 = v4_1;
                                    v4_2 = v6_4;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                int v3_15 = v7_0.e;
                int v6_11 = v7_0.d;
                long v8_14 = ((String) v7_0.b);
                v9_2 = ((com.yunke.helper.script.util.WechatChattingManager) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_12 = v3_15;
                v3_16 = v6_11;
                v1_27 = v8_14;
                break;
            case 2:
                int v3_13 = v7_0.e;
                v4_1 = v7_0.d;
                int v5_8 = ((kotlin.jvm.internal.Ref$BooleanRef) v7_0.c);
                int v6_10 = ((String) v7_0.b);
                long v8_12 = ((com.yunke.helper.script.util.WechatChattingManager) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_1 = v5_8;
                v15_0 = v6_10;
                v5_0 = v3_13;
                v3_0 = v8_12;
                break;
            case 3:
                v3_9 = v7_0.e;
                v4_1 = v7_0.d;
                v5_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v7_0.c);
                v6_4 = ((String) v7_0.b);
                v8_4 = ((com.yunke.helper.script.util.WechatChattingManager) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_9 = v7_0.e;
                v4_1 = v7_0.d;
                v5_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v7_0.c);
                v6_4 = ((String) v7_0.b);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_6 = v7_0.e;
                v4_1 = v7_0.d;
                v5_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v7_0.b);
                v6_1 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final boolean y(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        if (p5.length() != 0) {
            try {
                return new kotlin.text.Regex("\\[[^\\[\\]]*\\]").containsMatchIn(p5);
            } catch (String v5_2) {
                String v0_2 = com.yunke.helper.script.Script.a.n();
                String v5_3 = v5_2.getMessage();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("检测昵称表情符号失败: ");
                v2_1.append(v5_3);
                com.yunke.util.j.c(v0_2, v2_1.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final String z(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "originalName");
        if (p7.length() != 0) {
            try {
                String v0_1 = new kotlin.text.Regex("\\[[^\\[\\]]*\\]").split(p7, 0);
                String v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_1, 10));
                String v0_2 = v0_1.iterator();
            } catch (Exception) {
                return p7;
            }
            while (v0_2.hasNext()) {
                v1_1.add(kotlin.text.StringsKt.trim(((String) v0_2.next())).toString());
            }
            String v0_4 = new java.util.ArrayList();
            String v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                String v2_16 = v1_2.next();
                if (((String) v2_16).length() > 0) {
                    v0_4.add(v2_16);
                }
            }
            String v1_7;
            String v1_4 = com.yunke.helper.script.Script.a.n();
            String v2_9 = new StringBuilder();
            v2_9.append("分割后的片段: ");
            v2_9.append(v0_4);
            com.yunke.util.j.a(v1_4, v2_9.toString());
            String v1_5 = v0_4.iterator();
            if (v1_5.hasNext()) {
                String v2_12 = v1_5.next();
                if (v1_5.hasNext()) {
                    int v3_4 = ((String) v2_12).length();
                    do {
                        boolean v4_0 = v1_5.next();
                        int v5_2 = ((String) v4_0).length();
                        if (v3_4 < v5_2) {
                            v2_12 = v4_0;
                            v3_4 = v5_2;
                        }
                    } while(v1_5.hasNext());
                }
                v1_7 = v2_12;
            } else {
                v1_7 = 0;
            }
            String v1_8 = ((String) v1_7);
            if ((v1_8 == null) || (v1_8.length() == 0)) {
                v1_8 = p7;
            }
            String v2_15 = com.yunke.helper.script.Script.a.n();
            int v3_6 = new StringBuilder();
            v3_6.append("通知昵称处理完成: 原始=\"");
            v3_6.append(p7);
            v3_6.append("\" -> 片段=");
            v3_6.append(v0_4);
            v3_6.append(" -> 最长片段=\"");
            v3_6.append(v1_8);
            v3_6.append("\"");
            com.yunke.util.j.a(v2_15, v3_6.toString());
            return v1_8;
        } else {
            return p7;
        }
    }
}
