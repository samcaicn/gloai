package com.yunke.helper.script;
public final class ChatContentScript {
    public static final com.yunke.helper.script.ChatContentScript a;
    public static final int b;

    static ChatContentScript()
    {
        com.yunke.helper.script.ChatContentScript.a = new com.yunke.helper.script.ChatContentScript();
        return;
    }

    private ChatContentScript()
    {
        return;
    }

    public static synthetic Object l(com.yunke.helper.script.ChatContentScript p0, String p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.k(p1, p2, p3);
    }

    public final Object a(int p25, int p26, kotlin.coroutines.Continuation p27)
    {
        com.yunke.helper.script.ChatContentScript$a v4_0;
        if (!(p27 instanceof com.yunke.helper.script.ChatContentScript$a)) {
            v4_0 = new com.yunke.helper.script.ChatContentScript$a(this, p27);
        } else {
            v4_0 = ((com.yunke.helper.script.ChatContentScript$a) p27);
            com.yunke.helper.script.ChatContentScript v5_2 = ((com.yunke.helper.script.ChatContentScript$a) p27).g;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$a) p27).g = (v5_2 - -2147483648);
            }
        }
        String v16;
        Boolean v11_2;
        Boolean v0_17;
        int v7_2;
        int v12_4;
        java.util.List v2_5;
        Boolean v11_0;
        java.util.List v13_0;
        int v7_1;
        Boolean v0_4 = v4_0.e;
        Object v6_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_17 = p25;
                v4_0.a = p25;
                v7_2 = p26;
                v4_0.b = p26;
                v4_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4_0) != v6_0) {
                    String v14_1;
                    Boolean v11_6 = com.yunke.rpa.api.By.a;
                    int v12_8 = com.yunke.rpa.uni.BySelector.G(v11_6.q("com.bytedance.ies.dmt.ui.widget.DmtTextView").w0(1), 0, 1, 0);
                    java.util.List v13_4 = com.yunke.helper.script.Script.a.n();
                    if (v12_8 == 0) {
                        v14_1 = 0;
                    } else {
                        v14_1 = v12_8.size();
                    }
                    StringBuilder v15_1 = new StringBuilder();
                    v16 = 1;
                    v15_1.append("DmtTextView 候选数=");
                    v15_1.append(v14_1);
                    com.yunke.util.j.a(v13_4, v15_1.toString());
                    if ((v12_8 != 0) && (!v12_8.isEmpty())) {
                        java.util.List v2_10 = new kotlin.jvm.functions.Function1[2];
                        v2_10[0] = com.yunke.helper.script.ChatContentScript$b.a;
                        v2_10[1] = com.yunke.helper.script.ChatContentScript$c.a;
                        v2_5 = kotlin.collections.CollectionsKt.sortedWith(v12_8, kotlin.comparisons.ComparisonsKt.compareBy(v2_10));
                        v11_2 = v2_5.size();
                        if (v0_17 < v11_2) {
                            if (com.yunke.helper.script.Script.a.v()) {
                                if (v7_2 > 0) {
                                    com.yunke.rpa.uni.UiObject v17_3 = ((com.yunke.rpa.uni.UiObject) v2_5.get(v0_17));
                                    v4_0.d = v2_5;
                                    v4_0.a = v7_2;
                                    v4_0.b = v0_17;
                                    v4_0.c = v11_2;
                                    v4_0.g = 2;
                                    com.yunke.helper.script.ChatContentScript$a v20_1 = v4_0;
                                    if (com.yunke.rpa.uni.UiObject.B(v17_3, 0, 0, v20_1, 2, 0) != v6_0) {
                                        v13_0 = v2_5;
                                        v4_0 = v20_1;
                                        v12_4 = v7_2;
                                        v7_1 = v11_2;
                                        v11_0 = v0_17;
                                        v4_0.d = v13_0;
                                        v4_0.a = v12_4;
                                        v4_0.b = v11_0;
                                        v4_0.c = v7_1;
                                        v4_0.g = 3;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v6_0) {
                                            v2_5 = v13_0;
                                            v7_2 = (v12_4 - 1);
                                            v0_17 = (v11_0 + 1);
                                            v11_2 = v7_1;
                                        } else {
                                            return v6_0;
                                        }
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                        int v12_1 = v4_0;
                        Boolean v0_3 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("发送");
                        v12_1.d = 0;
                        v12_1.g = 4;
                        v0_4 = v0_3.l0(3000, v12_1);
                        if (v0_4 != v6_0) {
                            v4_0 = v12_1;
                            java.util.List v2_3;
                            com.yunke.rpa.uni.UiObject v17_1 = ((com.yunke.rpa.uni.UiObject) v0_4);
                            Boolean v0_6 = com.yunke.helper.script.Script.a.n();
                            if (v17_1 != null) {
                                v2_3 = 0;
                            } else {
                                v2_3 = v16;
                            }
                            com.yunke.util.j.a(v0_6, String.valueOf(v2_3));
                            if (v17_1 == null) {
                                Boolean v0_7 = com.yunke.rpa.api.By.a;
                                com.yunke.rpa.api.By.h(v0_7, 0, 0, 2, 0);
                                com.yunke.rpa.api.By.h(v0_7, 0, 0, 2, 0);
                            } else {
                                v4_0.g = 5;
                                com.yunke.helper.script.ChatContentScript$a v20_0 = v4_0;
                                if (com.yunke.rpa.uni.UiObject.B(v17_1, 0, 0, v20_0, 2, 0) != v6_0) {
                                    v4_0 = v20_0;
                                    v4_0.g = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v4_0) != v6_0) {
                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    } else {
                                        return v6_0;
                                    }
                                } else {
                                    return v6_0;
                                }
                            }
                        } else {
                            return v6_0;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v11_6, 0, 0, 2, 0);
                        com.yunke.rpa.api.By.h(v11_6, 0, 0, 2, 0);
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return v6_0;
                }
            case 1:
                v7_2 = v4_0.b;
                Boolean v11_3 = v4_0.a;
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_17 = v11_3;
                break;
            case 2:
                v7_1 = v4_0.c;
                v11_0 = v4_0.b;
                v12_4 = v4_0.a;
                v13_0 = ((java.util.List) v4_0.d);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v16 = 1;
                break;
            case 3:
                v7_1 = v4_0.c;
                v11_0 = v4_0.b;
                v12_4 = v4_0.a;
                v13_0 = ((java.util.List) v4_0.d);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v16 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v16 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v16 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v16 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
    }

    public final Object b(int p24, int p25, kotlin.coroutines.Continuation p26)
    {
        Object v5_1;
        Object v4_0 = 1;
        if (!(p26 instanceof com.yunke.helper.script.ChatContentScript$d)) {
            v5_1 = new com.yunke.helper.script.ChatContentScript$d(this, p26);
        } else {
            v5_1 = ((com.yunke.helper.script.ChatContentScript$d) p26);
            boolean v6_16 = ((com.yunke.helper.script.ChatContentScript$d) p26).g;
            if ((v6_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$d) p26).g = (v6_16 - -2147483648);
            }
        }
        com.yunke.helper.script.ChatContentScript$d v9 = v5_1;
        int v1_3;
        int v13_2;
        int v2_0;
        int v14_0;
        int v7_12;
        int v14_2;
        int v1_8;
        int v16;
        boolean v6_14;
        int v0_6;
        int v15_0;
        boolean v6_17;
        Object v18_0;
        int v1_31;
        boolean v6_0;
        int v12_0;
        int v7_3;
        int v8_8;
        boolean v6_4;
        int v3_2;
        int v12_4;
        int v1_1 = v9.e;
        Object v5_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9.a = this;
                v1_31 = p24;
                v9.b = p24;
                v6_17 = p25;
                v9.c = p25;
                v9.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v9) != v5_2) {
                    v12_4 = this;
                    int v8_3 = com.yunke.rpa.api.By.a.q("TextView").n0("全部");
                    v9.a = v12_4;
                    v9.b = v1_31;
                    v9.c = v6_17;
                    v9.g = 2;
                    int v8_4 = v8_3.l0(1000, v9);
                    if (v8_4 != v5_2) {
                        v12_0 = v6_17;
                        v6_0 = v12_4;
                        v13_2 = v1_31;
                        v1_1 = v8_4;
                        int v10_0;
                        int v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        int v8_6 = com.yunke.helper.script.Script.a.n();
                        if (v1_2 == 0) {
                            v10_0 = 0;
                        } else {
                            v10_0 = 1;
                        }
                        int v11_1 = new StringBuilder();
                        v11_1.append("全部");
                        v11_1.append(v10_0);
                        com.yunke.util.j.a(v8_6, v11_1.toString());
                        if (v1_2 == 0) {
                            v16 = 2;
                            v1_3 = 0;
                            boolean v6_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(v4_0), 0, v4_0, v1_3);
                            if (!v6_8) {
                                v6_8 = kotlin.collections.CollectionsKt.emptyList();
                            }
                            int v7_7 = new java.util.ArrayList();
                            int v8_13 = v6_8.iterator();
                            while (v8_13.hasNext()) {
                                int v10_8 = v8_13.next();
                                int v11_6 = ((com.yunke.rpa.uni.UiObject) v10_8);
                                int v14_3 = v11_6.l();
                                int v15_3 = new java.util.ArrayList();
                                java.util.Iterator v17_1 = v6_8.iterator();
                                while (v17_1.hasNext()) {
                                    Object v18_3 = v4_0;
                                    Object v4_12 = v17_1.next();
                                    int v2_25 = ((com.yunke.rpa.uni.UiObject) v4_12);
                                    if (v2_25 != v11_6) {
                                        int v2_26 = v2_25.l();
                                        int v3_13 = v2_26.left;
                                        int v1_25 = v14_3.left;
                                        if (v3_13 <= v1_25) {
                                            int v0_28 = v2_26.top;
                                            int v1_26 = v14_3.top;
                                            if (v0_28 <= v1_26) {
                                                int v0_29 = v2_26.right;
                                                int v1_27 = v14_3.right;
                                                if (v0_29 >= v1_27) {
                                                    int v2_27 = v2_26.bottom;
                                                    int v0_30 = v14_3.bottom;
                                                    if ((v2_27 >= v0_30) && (((v0_29 - v3_13) > (v1_27 - v1_25)) && ((v2_27 - v0_28) > (v0_30 - v1_26)))) {
                                                        v15_3.add(v4_12);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    v4_0 = v18_3;
                                    int v2 = 1000;
                                }
                                int v1_20;
                                Object v18_2 = v4_0;
                                int v0_25 = v15_3.iterator();
                                if (v0_25.hasNext()) {
                                    v1_20 = v0_25.next();
                                    if (v0_25.hasNext()) {
                                        int v2_16 = ((com.yunke.rpa.uni.UiObject) v1_20).l();
                                        int v3_8 = ((v2_16.right - v2_16.left) * (v2_16.bottom - v2_16.top));
                                        do {
                                            int v2_18 = v0_25.next();
                                            Object v4_6 = ((com.yunke.rpa.uni.UiObject) v2_18).l();
                                            int v11_9 = ((v4_6.right - v4_6.left) * (v4_6.bottom - v4_6.top));
                                            if (v3_8 > v11_9) {
                                                v1_20 = v2_18;
                                                v3_8 = v11_9;
                                            }
                                        } while(v0_25.hasNext());
                                    }
                                } else {
                                    v1_20 = 0;
                                }
                                int v1_21 = ((com.yunke.rpa.uni.UiObject) v1_20);
                                if (v1_21 != 0) {
                                    int v0_26 = v1_21.l();
                                    if ((((v14_3.left + v14_3.right) / 2) > ((v0_26.left + v0_26.right) / 2)) && (((v14_3.top + v14_3.bottom) / 2) < ((v0_26.top + v0_26.bottom) / 2))) {
                                        v7_7.add(v10_8);
                                    }
                                }
                                v4_0 = v18_2;
                                v2 = 1000;
                            }
                            v18_0 = v4_0;
                            int v0_2 = com.yunke.helper.script.Script.a.n();
                            int v1_4 = v7_7.size();
                            int v2_2 = new StringBuilder();
                            v2_2.append("ImageView 选择圆圈候选数=");
                            v2_2.append(v1_4);
                            com.yunke.util.j.a(v0_2, v2_2.toString());
                            if (!v7_7.isEmpty()) {
                                v3_2 = 0;
                                int v0_4 = new kotlin.jvm.functions.Function1[v16];
                                v0_4[0] = com.yunke.helper.script.ChatContentScript$e.a;
                                v0_4[v18_0] = com.yunke.helper.script.ChatContentScript$f.a;
                                v0_6 = kotlin.collections.CollectionsKt.sortedWith(v7_7, kotlin.comparisons.ComparisonsKt.compareBy(v0_4));
                                v1_8 = v0_6.size();
                                if (v13_2 < v1_8) {
                                    if (com.yunke.helper.script.Script.a.v()) {
                                        if (v12_0 > 0) {
                                            boolean v6_13 = ((com.yunke.rpa.uni.UiObject) v0_6.get(v13_2));
                                            v9.a = v0_6;
                                            v9.b = v12_0;
                                            v9.c = v13_2;
                                            v9.d = v1_8;
                                            v9.g = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v6_13, 0, 0, v9, 2, 0) != v5_2) {
                                                v15_0 = v0_6;
                                                v6_14 = v1_8;
                                                v14_2 = v12_0;
                                                v7_12 = v13_2;
                                                v9.a = v15_0;
                                                v9.b = v14_2;
                                                v9.c = v7_12;
                                                v9.d = v6_14;
                                                v9.g = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v5_2) {
                                                    v1_8 = v6_14;
                                                    v0_6 = v15_0;
                                                    v12_0 = (v14_2 - 1);
                                                    v13_2 = (v7_12 + 1);
                                                    v3_2 = 0;
                                                } else {
                                                    return v5_2;
                                                }
                                            }
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_2);
                                    }
                                }
                                int v0_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("发送");
                                v9.a = 0;
                                v9.g = 9;
                                int v0_10 = v0_9.l0(3000, v9);
                                if (v0_10 != v5_2) {
                                    v1_1 = v0_10;
                                    int v7_9;
                                    boolean v6_11 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    int v0_12 = com.yunke.helper.script.Script.a.n();
                                    if (v6_11) {
                                        v7_9 = 0;
                                    } else {
                                        v7_9 = v18_0;
                                    }
                                    com.yunke.util.j.a(v0_12, String.valueOf(v7_9));
                                    if (!v6_11) {
                                        int v0_13 = com.yunke.rpa.api.By.a;
                                        com.yunke.rpa.api.By.h(v0_13, 0, 0, 2, 0);
                                        com.yunke.rpa.api.By.h(v0_13, 0, 0, 2, 0);
                                    } else {
                                        v9.g = 10;
                                        if (com.yunke.rpa.uni.UiObject.B(v6_11, 0, 0, v9, 2, 0) != v5_2) {
                                            v9.g = 11;
                                            if (kotlinx.coroutines.DelayKt.delay(3000, v9) != v5_2) {
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                            } else {
                                                return v5_2;
                                            }
                                        } else {
                                            return v5_2;
                                        }
                                    }
                                } else {
                                    return v5_2;
                                }
                            } else {
                                int v0_23 = com.yunke.rpa.api.By.a;
                                int v2_12 = v16;
                                com.yunke.rpa.api.By.h(v0_23, 0, 0, v2_12, 0);
                                com.yunke.rpa.api.By.h(v0_23, 0, 0, v2_12, 0);
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            v9.a = v6_0;
                            v9.b = v13_2;
                            v9.c = v12_0;
                            v9.g = 3;
                            v16 = 2;
                            v2_0 = 1000;
                            v1_3 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v9, 2, 0) != v5_2) {
                                v6_4 = v12_0;
                                v7_3 = v13_2;
                                v8_8 = v6_0;
                                v9.a = v8_8;
                                v9.b = v7_3;
                                v9.c = v6_4;
                                v9.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v9) != v5_2) {
                                    v14_0 = v8_8;
                                    v9.a = v1_3;
                                    v9.b = v7_3;
                                    v9.c = v6_4;
                                    v9.g = 5;
                                    if (v14_0.c(v9) != v5_2) {
                                        v9.b = v7_3;
                                        v9.c = v6_4;
                                        v9.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(v2_0, v9) != v5_2) {
                                            v12_0 = v6_4;
                                            v13_2 = v7_3;
                                        } else {
                                            return v5_2;
                                        }
                                    } else {
                                        return v5_2;
                                    }
                                } else {
                                    return v5_2;
                                }
                            } else {
                                return v5_2;
                            }
                        }
                    } else {
                        return v5_2;
                    }
                } else {
                    return v5_2;
                }
            case 1:
                v6_17 = v9.c;
                int v8_18 = v9.b;
                v12_4 = ((com.yunke.helper.script.ChatContentScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_31 = v8_18;
                break;
            case 2:
                boolean v6_15 = v9.c;
                int v8_17 = v9.b;
                int v12_2 = ((com.yunke.helper.script.ChatContentScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = v6_15;
                v6_0 = v12_2;
                v13_2 = v8_17;
                break;
            case 3:
                v6_4 = v9.c;
                v7_3 = v9.b;
                v8_8 = ((com.yunke.helper.script.ChatContentScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 2;
                v2_0 = 1000;
                v1_3 = 0;
                break;
            case 4:
                v6_4 = v9.c;
                v7_3 = v9.b;
                v14_0 = ((com.yunke.helper.script.ChatContentScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 2;
                v2_0 = 1000;
                v1_3 = 0;
                break;
            case 5:
                v6_4 = v9.c;
                v7_3 = v9.b;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 2;
                v2_0 = 1000;
                v1_3 = 0;
                break;
            case 6:
                v6_4 = v9.c;
                v7_3 = v9.b;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 2;
                v1_3 = 0;
                break;
            case 7:
                v6_14 = v9.d;
                v7_12 = v9.c;
                v14_2 = v9.b;
                v15_0 = ((java.util.List) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 1;
                break;
            case 8:
                v6_14 = v9.d;
                v7_12 = v9.c;
                v14_2 = v9.b;
                v15_0 = ((java.util.List) v9.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 1;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_0);
    }

    public final Object c(kotlin.coroutines.Continuation p21)
    {
        int v1_2;
        if (!(p21 instanceof com.yunke.helper.script.ChatContentScript$g)) {
            v1_2 = new com.yunke.helper.script.ChatContentScript$g(this, p21);
        } else {
            v1_2 = ((com.yunke.helper.script.ChatContentScript$g) p21);
            com.yunke.helper.script.ChatContentScript v2_2 = ((com.yunke.helper.script.ChatContentScript$g) p21).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$g) p21).e = (v2_2 - -2147483648);
            }
        }
        Boolean v0_8;
        long v4_4;
        int v1_1;
        Object v13_0;
        Boolean v0_2;
        int v21_1;
        long v4_3;
        Boolean v0_7 = v1_2.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_2 = v1_2.e;
        long v6_1 = 1000;
        int v11_1 = 1;
        if (v4_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_7);
            v0_8 = 0;
            v4_3 = 0;
            if (v0_8 >= 5) {
                v21_1 = v11_1;
                v0_2 = v1_2;
                v1_1 = v4_3;
                if (v1_1 == 0) {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = v1_1;
                    v0_2.e = 4;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v3_0) {
                        return v3_0;
                    }
                }
            } else {
                int v14_0 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_0, "getSaveDownFile()");
                Object v13_4 = com.yunke.rpa.api.By.a.R0(v14_0).m("TextView");
                v1_2.a = v4_3;
                v1_2.b = v0_8;
                v1_2.e = v11_1;
                Object v13_5 = v13_4.l0(v6_1, v1_2);
                if (v13_5 != v3_0) {
                    v4_4 = v0_8;
                    v0_7 = v13_5;
                    v13_0 = v4_3;
                    Boolean v0_9 = ((com.yunke.rpa.uni.UiObject) v0_7);
                    int v14_3 = com.yunke.helper.script.Script.a.n();
                    int v15_1 = com.yunke.common.b.b();
                    v21_1 = v11_1;
                    if (v0_9 != null) {
                        v11_1 = 0;
                    }
                    long v6_3 = new StringBuilder();
                    v6_3.append(v15_1);
                    v6_3.append(v11_1);
                    com.yunke.util.j.a(v14_3, v6_3.toString());
                    if (v0_9 != null) {
                        v1_2.e = 3;
                        int v16 = v1_2;
                        if (com.yunke.rpa.uni.UiObject.B(v0_9, 0, 0, v16, 2, 0) != v3_0) {
                            v1_2 = v16;
                            v0_2 = v1_2;
                            v1_1 = v21_1;
                        }
                    } else {
                        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v1_2.a = v13_0;
                        v1_2.b = v4_4;
                        v1_2.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_2) == v3_0) {
                            return v3_0;
                        } else {
                            v0_8 = (v4_4 + 1);
                            v11_1 = v21_1;
                            v4_3 = v13_0;
                            v6_1 = 1000;
                        }
                    }
                }
            }
        } else {
            if (v4_2 == 1) {
                v4_4 = v1_2.b;
                v13_0 = v1_2.a;
                kotlin.ResultKt.throwOnFailure(v0_7);
            } else {
                if (v4_2 == 2) {
                    v4_4 = v1_2.b;
                    v13_0 = v1_2.a;
                    kotlin.ResultKt.throwOnFailure(v0_7);
                    v21_1 = 1;
                } else {
                    if (v4_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v21_1 = 1;
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_1 = v1_2.a;
                            kotlin.ResultKt.throwOnFailure(v0_7);
                            v21_1 = 1;
                        }
                    }
                }
            }
        }
        int v11_0;
        if (v1_1 == 0) {
            v11_0 = 0;
        } else {
            v11_0 = v21_1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
    }

    public final Object d(String p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.ChatContentScript$h)) {
            v1_1 = new com.yunke.helper.script.ChatContentScript$h(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.ChatContentScript$h) p21);
            com.yunke.helper.script.ChatContentScript v2_2 = ((com.yunke.helper.script.ChatContentScript$h) p21).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$h) p21).h = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.ChatContentScript$h v6 = v1_1;
        int v7_8;
        Object v4_3;
        int v3_25;
        int v3_26;
        int v3_11;
        int v11_1;
        int v14_0;
        Object v4_9;
        Object v4_10;
        Object v0_11;
        Object v4_11;
        int v3_15;
        Object v8_3;
        int v11_8;
        Object v8_4;
        int v11_9;
        int v3_18;
        int v3_0;
        int v7_6;
        int v3_21;
        int v7_7;
        Boolean v5_4;
        int v12_0;
        int v3_4;
        Object v0_3 = v6.f;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                Object v0_2 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                v3_0 = p20;
                v6.a = p20;
                v6.h = 1;
                v0_3 = v0_2.l0(1000, v6);
                if (v0_3 != v1_2) {
                    Object v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_4 == null) {
                        Object v0_9 = com.yunke.rpa.api.By.a.z("关闭面板").w0(1);
                        v6.a = v3_0;
                        v6.b = 0;
                        v6.h = 3;
                        v0_3 = v0_9.l0(2000, v6);
                        if (v0_3 != v1_2) {
                            if (((com.yunke.rpa.uni.UiObject) v0_3) != null) {
                                v0_11 = 2;
                                v12_0 = 0;
                                v14_0 = 1000;
                                Object v4_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                Boolean v5_3 = com.yunke.rpa.api.By.a.q("GridView").w0(1);
                                v6.a = v3_0;
                                v6.b = v4_2;
                                v6.c = v4_2;
                                v6.h = 6;
                                v5_4 = v5_3.l0(50, v6);
                                if (v5_4 != v1_2) {
                                    v11_8 = v4_2;
                                    v4_3 = v3_0;
                                    v3_11 = v11_8;
                                    v3_11.element = v5_4;
                                    if (v11_8.element != null) {
                                        if (v11_8.element != null) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_3, "相册")) {
                                                v8_4 = v4_3;
                                                v3_25 = 0;
                                                v7_7 = v11_8;
                                                v4_10 = v0_11;
                                                if (v3_25 >= v4_10) {
                                                    Object v0_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v8_4);
                                                    v6.a = v12_0;
                                                    v6.b = v12_0;
                                                    v6.c = v12_0;
                                                    v6.h = 13;
                                                    v0_3 = v0_22.l0(2000, v6);
                                                    if (v0_3 != v1_2) {
                                                        int v3_31 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                                        if (v3_31 != 0) {
                                                            v6.h = 14;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_31, 0, 0, v6, 2, 0) != v1_2) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    com.yunke.helper.accessibility.n.p1(((com.yunke.rpa.uni.UiObject) v7_7.element), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                                                    v6.a = v8_4;
                                                    v6.b = v7_7;
                                                    v6.c = v12_0;
                                                    v6.d = v4_10;
                                                    v6.e = v3_25;
                                                    v6.h = 12;
                                                    if (kotlinx.coroutines.DelayKt.delay(1300, v6) != v1_2) {
                                                        v3_25++;
                                                    } else {
                                                        return v1_2;
                                                    }
                                                }
                                            } else {
                                                v8_4 = v4_3;
                                                v3_26 = 0;
                                                v7_8 = v11_8;
                                                v4_11 = v0_11;
                                                if (v3_26 >= v4_11) {
                                                } else {
                                                    com.yunke.helper.accessibility.n.v1(((com.yunke.rpa.uni.UiObject) v7_8.element), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                                                    v6.a = v8_4;
                                                    v6.b = v7_8;
                                                    v6.c = v12_0;
                                                    v6.d = v4_11;
                                                    v6.e = v3_26;
                                                    v6.h = 11;
                                                    if (kotlinx.coroutines.DelayKt.delay(1300, v6) != v1_2) {
                                                    } else {
                                                        return v1_2;
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "clickPhotoText------gridView == null");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        int v3_14 = com.yunke.rpa.api.By.a.z("更多功能按钮，已折叠");
                                        v6.a = v4_3;
                                        v6.b = v11_8;
                                        v6.c = v12_0;
                                        v6.h = 7;
                                        v3_15 = v3_14.l0(v14_0, v6);
                                        if (v3_15 != v1_2) {
                                            int v3_16 = ((com.yunke.rpa.uni.UiObject) v3_15);
                                            if (v3_16 == 0) {
                                                v6.a = v4_3;
                                                v6.b = v11_8;
                                                v6.h = 9;
                                                if (kotlinx.coroutines.DelayKt.delay(v14_0, v6) != v1_2) {
                                                    v8_3 = v4_3;
                                                    v3_21 = v11_8;
                                                    Object v4_8 = com.yunke.rpa.api.By.a.q("GridView").w0(1);
                                                    v6.a = v8_3;
                                                    v6.b = v3_21;
                                                    v6.c = v3_21;
                                                    v6.h = 10;
                                                    v4_9 = v4_8.l0(50, v6);
                                                    if (v4_9 != v1_2) {
                                                        v7_6 = v3_21;
                                                        v3_21.element = v4_9;
                                                        v11_8 = v7_6;
                                                        v4_3 = v8_3;
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                v6.a = v4_3;
                                                v6.b = v11_8;
                                                v6.h = 8;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_16, 0, 0, v6, 2, 0) != v1_2) {
                                                    v3_18 = v11_8;
                                                    v11_9 = v4_3;
                                                    v4_3 = v11_9;
                                                    v11_8 = v3_18;
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                Object v0_14 = com.yunke.rpa.api.By.a.z("更多面板").w0(1);
                                v6.a = v3_0;
                                v6.h = 4;
                                v0_3 = v0_14.l0(2000, v6);
                                if (v0_3 != v1_2) {
                                    int v11_7 = v3_0;
                                    int v3_8 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                    if (v3_8 != 0) {
                                        v6.a = v11_7;
                                        v6.h = 5;
                                        v0_11 = 2;
                                        v12_0 = 0;
                                        v14_0 = 1000;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 2, 0) != v1_2) {
                                            v3_0 = v11_7;
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        v6.a = v3_0;
                        v6.b = v0_4;
                        v6.h = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                            v11_1 = v3_0;
                            v3_4 = v0_4;
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_4.K0("", 0));
                            v3_0 = v11_1;
                        } else {
                            return v1_2;
                        }
                    }
                } else {
                    return v1_2;
                }
            case 1:
                v3_0 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v3_4 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v3_0 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v3_0 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v3_0 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                v3_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.c);
                v11_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                int v12_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_4 = v0_3;
                v0_11 = 2;
                v4_3 = v12_4;
                v12_0 = 0;
                v14_0 = 1000;
                break;
            case 7:
                int v3_37 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                int v11_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v3_15 = v0_3;
                v0_11 = 2;
                v4_3 = v11_12;
                v11_8 = v3_37;
                v12_0 = 0;
                v14_0 = 1000;
                break;
            case 8:
                v3_18 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                v11_9 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_11 = 2;
                v12_0 = 0;
                v14_0 = 1000;
                break;
            case 9:
                v3_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                int v7_14 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_11 = 2;
                v12_0 = 0;
                v8_3 = v7_14;
                break;
            case 10:
                v3_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.c);
                v7_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                v8_3 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v4_9 = v0_3;
                v0_11 = 2;
                v12_0 = 0;
                break;
            case 11:
                v3_26 = v6.e;
                v4_11 = v6.d;
                v7_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                v8_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v12_0 = 0;
                break;
            case 12:
                v3_25 = v6.e;
                v4_10 = v6.d;
                v7_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                v8_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v12_0 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v3_26++;
    }

    public final Object e(String p22, kotlin.coroutines.Continuation p23)
    {
        Object v4_1;
        if (!(p23 instanceof com.yunke.helper.script.ChatContentScript$i)) {
            v4_1 = new com.yunke.helper.script.ChatContentScript$i(this, p23);
        } else {
            v4_1 = ((com.yunke.helper.script.ChatContentScript$i) p23);
            com.yunke.helper.script.ChatContentScript v5_2 = ((com.yunke.helper.script.ChatContentScript$i) p23).e;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$i) p23).e = (v5_2 - -2147483648);
            }
        }
        int v9_0 = v4_1;
        Object v0_33;
        int v6_1;
        int v6_19;
        int v7_2;
        int v2_0;
        int v6_3;
        Object v0_6 = v9_0.c;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_6);
                Object v0_35 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                v6_1 = p22;
                v9_0.a = p22;
                v9_0.e = 1;
                v0_6 = v0_35.l0(1000, v9_0);
                if (v0_6 != v4_2) {
                    Object v0_36 = ((com.yunke.rpa.uni.UiObject) v0_6);
                    if (v0_36 == null) {
                        v2_0 = 1000;
                        Object v0_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v6_1);
                        v9_0.a = v6_1;
                        v9_0.e = 5;
                        v0_6 = v0_5.l0(2000, v9_0);
                        if (v0_6 != v4_2) {
                            v7_2 = v6_1;
                            v6_3 = ((com.yunke.rpa.uni.UiObject) v0_6);
                            if (v6_3 != 0) {
                                if (v6_3 != 0) {
                                    if (v6_3 != 0) {
                                        Object v0_23 = v6_3.l();
                                        int v2_5 = v0_23.left;
                                        int v7_9 = (v2_5 + ((v0_23.right - v2_5) / 2));
                                        int v2_6 = v0_23.top;
                                        int v8_6 = (v2_6 - ((v0_23.bottom - v2_6) * 2));
                                        v9_0.a = 0;
                                        v9_0.b = 0;
                                        v9_0.e = 10;
                                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v7_9, v8_6, 0, 0, v9_0, 8, 0) != v4_2) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    Object v0_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v7_2);
                                    v9_0.a = 0;
                                    v9_0.b = 0;
                                    v9_0.e = 9;
                                    v0_6 = v0_22.l0(2000, v9_0);
                                    if (v0_6 != v4_2) {
                                        v6_3 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                    } else {
                                    }
                                }
                            } else {
                                Object v0_8 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                                v9_0.a = v7_2;
                                v9_0.b = v6_3;
                                v9_0.e = 6;
                                v0_6 = v0_8.l0(v2_0, v9_0);
                                if (v0_6 != v4_2) {
                                    int v2_1 = v6_3;
                                    int v3_0 = v7_2;
                                    Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                    if (v0_9 != null) {
                                        int v6_8;
                                        int v6_5 = v0_9.l().top;
                                        Object v0_11 = v0_9.l().bottom;
                                        int v7_6 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(String v1_0), 0, 1, 0);
                                        if (v7_6 == 0) {
                                            v6_8 = 0;
                                        } else {
                                            int v8_4 = new java.util.ArrayList();
                                            int v7_7 = v7_6.iterator();
                                            while (v7_7.hasNext()) {
                                                com.yunke.rpa.uni.UiObject v10_6 = v7_7.next();
                                                int v11_7 = ((com.yunke.rpa.uni.UiObject) v10_6);
                                                if ((v11_7.l().bottom > v6_5) && (v11_7.l().top < v0_11)) {
                                                    v8_4.add(v10_6);
                                                }
                                                v6_3 = v2_1;
                                                v7_2 = v3_0;
                                            }
                                            Object v0_12 = new kotlin.jvm.functions.Function1[2];
                                            v0_12[0] = com.yunke.helper.script.ChatContentScript$j.a;
                                            v0_12[1] = com.yunke.helper.script.ChatContentScript$k.a;
                                            Object v0_14 = kotlin.collections.CollectionsKt.sortedWith(v8_4, kotlin.comparisons.ComparisonsKt.compareBy(v0_12));
                                            if (v0_14 == null) {
                                            } else {
                                                v6_8 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(v0_14));
                                            }
                                        }
                                        if (v6_8 != 0) {
                                            v9_0.a = v3_0;
                                            v9_0.b = v2_1;
                                            v9_0.e = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v6_8, 0, 0, v9_0, 2, 0) != v4_2) {
                                                v6_3 = v2_1;
                                                v7_2 = v3_0;
                                                v9_0.a = v7_2;
                                                v9_0.b = v6_3;
                                                v9_0.e = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v9_0) != v4_2) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        v9_0.a = v6_1;
                        v9_0.b = v0_36;
                        v9_0.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v9_0) != v4_2) {
                            v6_19 = v0_36;
                            v0_33 = v6_1;
                            v6_19.K0("", 0);
                            v9_0.a = v0_33;
                            v9_0.b = 0;
                            v9_0.e = 3;
                            v2_0 = 1000;
                            if (com.yunke.rpa.uni.UiObject.B(v6_19, 0, 0, v9_0, 2, 0) != v4_2) {
                                v6_1 = v0_33;
                                v9_0.a = v6_1;
                                v9_0.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v2_0, v9_0) != v4_2) {
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v6_1 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 2:
                v6_19 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                int v11_11 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_33 = v11_11;
                break;
            case 3:
                v6_1 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v2_0 = 1000;
                break;
            case 4:
                v6_1 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 5:
                v6_1 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v2_0 = 1000;
                break;
            case 6:
                v6_3 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                v7_2 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 7:
                v6_3 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                v7_2 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 8:
                v6_3 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                v7_2 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_6);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_2;
    }

    public final Object f(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.ChatContentScript$l)) {
            v0_2 = new com.yunke.helper.script.ChatContentScript$l(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.ChatContentScript$l) p11);
            Object v1_2 = ((com.yunke.helper.script.ChatContentScript$l) p11).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$l) p11).c = (v1_2 - -2147483648);
            }
        }
        Object v11_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_3 = com.yunke.rpa.api.By.a.D("更多功能按钮");
            v0_2.c = 1;
            v11_1 = v11_3.l0(2000, v0_2);
            if (v11_1 != v1_1) {
                if (v11_1 == null) {
                    v7 = 0;
                } else {
                    Object v11_5 = com.yunke.rpa.api.By.a.z("键盘");
                    v0_2.c = 2;
                    v11_1 = v11_5.l0(50, v0_2);
                    if (v11_1 != v1_1) {
                        if (v11_1 == null) {
                            Object v11_7 = com.yunke.rpa.api.By.a.z("表情");
                            v0_2.c = 3;
                            v11_1 = v11_7.l0(50, v0_2);
                            if (v11_1 != v1_1) {
                                if (v11_1 == null) {
                                }
                            } else {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public final Object g(java.util.List p28, kotlin.coroutines.Continuation p29)
    {
        String v2_1;
        if (!(p29 instanceof com.yunke.helper.script.ChatContentScript$m)) {
            v2_1 = new com.yunke.helper.script.ChatContentScript$m(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.script.ChatContentScript$m) p29);
            Object v3_23 = ((com.yunke.helper.script.ChatContentScript$m) p29).i;
            if ((v3_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$m) p29).i = (v3_23 - -2147483648);
            }
        }
        com.yunke.helper.script.ChatContentScript$m v6 = v2_1;
        Object v3_14;
        boolean v5_2;
        Object v7_3;
        boolean v13_6;
        long v9_0;
        long v9_1;
        int v8_1;
        Object v3_0;
        long v9_2;
        Object v3_1;
        boolean v5_7;
        long v9_6;
        Object v3_5;
        Object v4_0;
        Object v4_1;
        Object v4_18;
        Object v3_7;
        Object v4_3;
        Object v7_16;
        Object v3_10;
        Object v4_5;
        boolean v13_1;
        boolean v5_17;
        boolean v13_2;
        boolean v5_0;
        int v1_2;
        Object v7_1;
        int v1_1 = v6.g;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v12_0 = 5;
        switch (v6.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "processDouyinMsgs------TODO");
                v6.a = this;
                v1_2 = p28;
                v6.b = p28;
                v6.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                    v3_14 = this;
                    Object v4_14 = com.yunke.rpa.api.By.a.x0("com.ss.android.ugc.aweme").n0("按住 说话").w0(1);
                    v6.a = v3_14;
                    v6.b = v1_2;
                    v6.i = 2;
                    Object v16_0 = v3_14;
                    v9_2 = 1000;
                    Object v3_19 = com.yunke.rpa.uni.BySelector.m0(v4_14, 0, v6, 1, 0);
                    if (v3_19 != v2_2) {
                        v3_5 = v1_2;
                        v1_1 = v3_19;
                        v4_3 = v16_0;
                        if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                            Object v16 = v4_3;
                            v6.a = v4_3;
                            v6.b = v3_5;
                            v6.i = 5;
                            if (kotlinx.coroutines.DelayKt.delay(v9_2, v6) != v2_2) {
                                v7_1 = v3_5;
                                v8_1 = v4_3;
                                v3_1 = 0;
                                v4_1 = 0;
                                if (v4_1 >= v7_1.size()) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    if (com.yunke.helper.script.Script.a.v()) {
                                        v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_1.get(v4_1));
                                        int v1_19 = v5_7.getType();
                                        if (v1_19 != 0) {
                                            switch (v1_19.hashCode()) {
                                                case 49:
                                                    v9_1 = 1500;
                                                    if (v1_19.equals("1")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                                        int v1_55 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                                        v6.a = v8_1;
                                                        v6.b = v7_1;
                                                        v6.c = v5_7;
                                                        v6.d = v4_1;
                                                        v6.e = v3_1;
                                                        v6.i = 6;
                                                        v1_1 = v1_55.l0(100, v6);
                                                        if (v1_1 != v2_2) {
                                                            if (v1_1 != 0) {
                                                                int v1_64 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                                                v6.a = v8_1;
                                                                v6.b = v7_1;
                                                                v6.c = v5_7;
                                                                v6.d = v4_1;
                                                                v6.e = v3_1;
                                                                v6.i = 10;
                                                                v1_1 = v1_64.l0(50, v6);
                                                                if (v1_1 != v2_2) {
                                                                    int v1_65 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (v1_65 == 0) {
                                                                        long v12 = 0;
                                                                        v4_1++;
                                                                        v12_0 = 5;
                                                                    } else {
                                                                        boolean v5_33 = v5_7.getContent();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_33, "current.content");
                                                                        v1_65.K0(v5_33, 0);
                                                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                        v6.a = v8_1;
                                                                        v6.b = v7_1;
                                                                        v6.c = 0;
                                                                        v6.d = v4_1;
                                                                        v6.e = v3_1;
                                                                        v6.i = 11;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                            v5_2 = v7_1;
                                                                            v7_3 = v8_1;
                                                                            int v1_71 = com.yunke.rpa.api.By.a.z("发送").w0(1);
                                                                            v6.a = v7_3;
                                                                            v6.b = v5_2;
                                                                            v6.d = v4_1;
                                                                            v6.e = v3_1;
                                                                            v6.i = 12;
                                                                            v1_1 = v1_71.l0(50, v6);
                                                                            if (v1_1 != v2_2) {
                                                                                int v19_3 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                if (v19_3 == 0) {
                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                    v6.a = v7_3;
                                                                                    v6.b = v5_2;
                                                                                    v6.d = v4_1;
                                                                                    v6.e = v3_1;
                                                                                    v6.i = 14;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                        v8_1 = v7_3;
                                                                                        v7_1 = v5_2;
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                } else {
                                                                                    v6.a = v7_3;
                                                                                    v6.b = v5_2;
                                                                                    v6.d = v4_1;
                                                                                    v6.e = v3_1;
                                                                                    v6.i = 13;
                                                                                    int v22_2 = v6;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v19_3, 0, 0, v22_2, 2, 0) != v2_2) {
                                                                                        v6 = v22_2;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int v1_57 = com.yunke.rpa.api.By.a.z("更多面板");
                                                                v6.a = v8_1;
                                                                v6.b = v7_1;
                                                                v6.c = v5_7;
                                                                v6.d = v4_1;
                                                                v6.e = v3_1;
                                                                v6.i = 7;
                                                                v1_1 = v1_57.l0(500, v6);
                                                                if (v1_1 != v2_2) {
                                                                    com.yunke.helper.script.util.WechatChattingManager v17_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (v17_2 == null) {
                                                                        v6.a = v8_1;
                                                                        v6.b = v7_1;
                                                                        v6.c = v5_7;
                                                                        v6.d = v4_1;
                                                                        v6.e = v3_1;
                                                                        v6.i = 9;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v9_1, v6) != v2_2) {
                                                                        }
                                                                    } else {
                                                                        v6.a = v8_1;
                                                                        v6.b = v7_1;
                                                                        v6.c = v5_7;
                                                                        v6.d = v4_1;
                                                                        v6.e = v3_1;
                                                                        v6.i = 8;
                                                                        int v20_1 = v6;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v17_2, 0, 0, v20_1, 2, 0) != v2_2) {
                                                                            v6 = v20_1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                case 50:
                                                    if (v1_19.equals("2")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                                        int v1_40 = 1;
                                                        while(true) {
                                                            boolean v5_24 = (v4_1 + v1_40);
                                                            if ((v5_24 >= v7_1.size()) || (v1_40 >= v12_0)) {
                                                                break;
                                                            }
                                                            boolean v5_26 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_1.get(v5_24));
                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_26.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_26.getType(), "3"))) {
                                                                break;
                                                            }
                                                            v1_40++;
                                                        }
                                                        v6.a = v8_1;
                                                        v6.b = v7_1;
                                                        v6.c = 0;
                                                        v6.d = v4_1;
                                                        v6.e = v3_1;
                                                        v6.f = v1_40;
                                                        v6.i = 15;
                                                        v9_0 = 1500;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                            v5_0 = v4_1;
                                                            v4_0 = v3_1;
                                                            v3_0 = v1_40;
                                                            v6.a = v8_1;
                                                            v6.b = v7_1;
                                                            v6.d = v5_0;
                                                            v6.e = v4_0;
                                                            v6.f = v3_0;
                                                            v6.i = 16;
                                                            v1_1 = v8_1.d("相册", v6);
                                                            if (v1_1 != v2_2) {
                                                                if (!((Boolean) v1_1).booleanValue()) {
                                                                    v3_1 = (v3_0 + v4_0);
                                                                    v4_1 = (v5_0 + v3_0);
                                                                } else {
                                                                    v6.a = v8_1;
                                                                    v6.b = v7_1;
                                                                    v6.d = v5_0;
                                                                    v6.e = v4_0;
                                                                    v6.f = v3_0;
                                                                    v6.i = 17;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v9_0, v6) != v2_2) {
                                                                        v6.a = v8_1;
                                                                        v6.b = v7_1;
                                                                        v6.d = v5_0;
                                                                        v6.e = v4_0;
                                                                        v6.f = v3_0;
                                                                        v6.i = 18;
                                                                        if (v8_1.a(v4_0, v3_0, v6) != v2_2) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                    break;
                                                case 51:
                                                    if (v1_19.equals("3")) {
                                                    } else {
                                                    }
                                                    break;
                                                case 52:
                                                default:
                                                    break;
                                                case 53:
                                                    if (v1_19.equals("5")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                                        v6.a = v8_1;
                                                        v6.b = v7_1;
                                                        v6.c = v5_7;
                                                        v6.d = v4_1;
                                                        v6.e = v3_1;
                                                        v6.i = 19;
                                                        v9_6 = 1500;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                            v6.a = v8_1;
                                                            v6.b = v7_1;
                                                            v6.c = v5_7;
                                                            v6.d = v4_1;
                                                            v6.e = v3_1;
                                                            v6.i = 20;
                                                            v1_1 = v8_1.d("文件", v6);
                                                            if (v1_1 != v2_2) {
                                                                v13_6 = v7_1;
                                                                v7_16 = v8_1;
                                                                if (!((Boolean) v1_1).booleanValue()) {
                                                                    v8_1 = v7_16;
                                                                    v7_1 = v13_6;
                                                                    v4_1++;
                                                                } else {
                                                                    v6.a = v7_16;
                                                                    v6.b = v13_6;
                                                                    v6.c = v5_7;
                                                                    v6.d = v4_1;
                                                                    v6.e = v3_1;
                                                                    v6.i = 21;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v9_6, v6) != v2_2) {
                                                                        int v1_31 = v5_7.getDesc();
                                                                        if (v1_31 == 0) {
                                                                            v1_31 = "";
                                                                        }
                                                                        String v18_0 = v1_31;
                                                                        v6.a = v7_16;
                                                                        v6.b = v13_6;
                                                                        v6.c = 0;
                                                                        v6.d = v4_1;
                                                                        v6.e = v3_1;
                                                                        v6.i = 22;
                                                                        com.yunke.helper.script.ChatContentScript$m v23_0 = v6;
                                                                        if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v18_0, 0, 0, 0, 1, v23_0, 4, 0) != v2_2) {
                                                                            v13_2 = v4_1;
                                                                            v4_18 = v13_6;
                                                                            v5_17 = v7_16;
                                                                            v6 = v23_0;
                                                                            v6.a = v5_17;
                                                                            v6.b = v4_18;
                                                                            v6.d = v13_2;
                                                                            v6.e = v3_1;
                                                                            v6.i = 23;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v9_6, v6) != v2_2) {
                                                                                v7_1 = v4_18;
                                                                                v8_1 = v5_17;
                                                                                v4_1 = v13_2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                    break;
                                            }
                                        }
                                        v4_1++;
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            int v1_9 = com.yunke.rpa.api.By.a.x0("com.ss.android.ugc.aweme").v("语音").w0(1);
                            v6.a = v4_3;
                            v6.b = v3_5;
                            v6.i = 3;
                            Object v16_1 = v4_3;
                            int v1_10 = v3_5;
                            Object v3_21 = com.yunke.rpa.uni.BySelector.m0(v1_9, 0, v6, 1, 0);
                            if (v3_21 != v2_2) {
                                v13_1 = v1_10;
                                v1_1 = v3_21;
                                v3_10 = v16_1;
                                int v1_11 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if (v1_11 == 0) {
                                    v4_3 = v3_10;
                                    v3_5 = v13_1;
                                } else {
                                    v6.a = v3_10;
                                    v6.b = v13_1;
                                    v6.i = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_7 = v13_1;
                                        v4_5 = v3_10;
                                        v13_1 = v3_7;
                                        v3_10 = v4_5;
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
                Object v3_13 = ((java.util.List) v6.b);
                Object v4_10 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v3_13;
                v3_14 = v4_10;
                break;
            case 2:
                v3_5 = ((java.util.List) v6.b);
                v4_3 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_2 = 1000;
                break;
            case 3:
                Object v3_9 = ((java.util.List) v6.b);
                Object v4_7 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_1 = v3_9;
                v3_10 = v4_7;
                v9_2 = 1000;
                break;
            case 4:
                v3_7 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_2 = 1000;
                break;
            case 5:
                v3_5 = ((java.util.List) v6.b);
                v4_3 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_1 = 1500;
                break;
            case 7:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_1 = 1500;
                break;
            case 8:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_1 = 1500;
                break;
            case 9:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_2 = ((java.util.List) v6.b);
                v7_3 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_2 = ((java.util.List) v6.b);
                v7_3 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12 = 0;
                break;
            case 13:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_2 = ((java.util.List) v6.b);
                v7_3 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12 = 0;
                break;
            case 14:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_2 = ((java.util.List) v6.b);
                v7_3 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12 = 0;
                break;
            case 15:
                v3_0 = v6.f;
                v4_0 = v6.e;
                v5_0 = v6.d;
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 1500;
                break;
            case 16:
                v3_0 = v6.f;
                v4_0 = v6.e;
                v5_0 = v6.d;
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 1500;
                break;
            case 17:
                v3_0 = v6.f;
                v4_0 = v6.e;
                v5_0 = v6.d;
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 18:
                v3_0 = v6.f;
                v4_0 = v6.e;
                v5_0 = v6.d;
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 19:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_6 = 1500;
                break;
            case 20:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v7_1 = ((java.util.List) v6.b);
                v8_1 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_6 = 1500;
                break;
            case 21:
                v3_1 = v6.e;
                v4_1 = v6.d;
                v5_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6.c);
                v13_6 = ((java.util.List) v6.b);
                v7_16 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_6 = 1500;
                break;
            case 22:
                v3_1 = v6.e;
                Object v4_22 = v6.d;
                boolean v5_21 = ((java.util.List) v6.b);
                boolean v13_5 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_2 = v4_22;
                v4_18 = v5_21;
                v5_17 = v13_5;
                v9_6 = 1500;
                break;
            case 23:
                v3_1 = v6.e;
                v13_2 = v6.d;
                v4_18 = ((java.util.List) v6.b);
                v5_17 = ((com.yunke.helper.script.ChatContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object h(java.util.List p24, kotlin.coroutines.Continuation p25)
    {
        int v1_1;
        if (!(p25 instanceof com.yunke.helper.script.ChatContentScript$n)) {
            v1_1 = new com.yunke.helper.script.ChatContentScript$n(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.ChatContentScript$n) p25);
            com.yunke.helper.script.ChatContentScript v2_2 = ((com.yunke.helper.script.ChatContentScript$n) p25).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$n) p25).h = (v2_2 - -2147483648);
            }
        }
        boolean v12_8;
        int v10_6;
        int v10_2;
        boolean v12_12;
        boolean v13_8;
        int v11_2;
        int v10_3;
        int v1_2;
        int v4_0;
        boolean v12_1;
        int v11_7;
        int v4_5;
        int v0_1;
        int v10_0;
        int v0_2;
        int v11_0;
        int v11_14;
        int v0_4 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_1 = p24;
                v1_1.a = p24;
                v1_1.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                    v4_0 = 0;
                    v10_2 = v0_1;
                    v0_2 = 0;
                    while (v0_2 < v10_2.size()) {
                        if (com.yunke.helper.script.Script.a.v()) {
                            v11_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v10_2.get(v0_2));
                            boolean v12_2 = v11_7.getType();
                            if (v12_2) {
                                switch (v12_2.hashCode()) {
                                    case 49:
                                        if (v12_2.equals("1")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                            int v11_23 = v11_7.getContent();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_23, "current.content");
                                            v1_1.a = v10_2;
                                            v1_1.b = 0;
                                            v1_1.c = v0_2;
                                            v1_1.d = v4_0;
                                            v1_1.h = 2;
                                            int v16_4 = v1_1;
                                            if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v11_23, 0, 0, 1, 0, v16_4, 18, 0) != v3_0) {
                                                v10_0 = v0_2;
                                                v11_2 = v10_2;
                                                v1_1 = v16_4;
                                                v0_2 = (v10_0 + 1);
                                                v10_2 = v11_2;
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    case 50:
                                        if (v12_2.equals("2")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                            int v11_20 = 1;
                                            while(true) {
                                                boolean v12_14 = (v0_2 + v11_20);
                                                if ((v12_14 >= v10_2.size()) || (v11_20 >= 5)) {
                                                    break;
                                                }
                                                boolean v12_16 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v10_2.get(v12_14));
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v12_16.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v12_16.getType(), "3"))) {
                                                    break;
                                                }
                                                v11_20++;
                                            }
                                            v1_1.a = v10_2;
                                            v1_1.b = 0;
                                            v1_1.c = v0_2;
                                            v1_1.d = v4_0;
                                            v1_1.e = v11_20;
                                            v1_1.h = 3;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                v12_1 = v10_2;
                                                v10_6 = v4_0;
                                                v4_5 = v11_20;
                                                v11_0 = v0_2;
                                                v1_1.a = v12_1;
                                                v1_1.c = v11_0;
                                                v1_1.d = v10_6;
                                                v1_1.e = v4_5;
                                                v1_1.h = 4;
                                                v0_4 = com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.e("图片", v1_1);
                                                if (v0_4 != v3_0) {
                                                    if (!((Boolean) v0_4).booleanValue()) {
                                                        v0_2 = (v11_0 + v4_5);
                                                        v4_0 = (v4_5 + v10_6);
                                                        v10_2 = v12_1;
                                                    } else {
                                                        v1_1.a = v12_1;
                                                        v1_1.c = v11_0;
                                                        v1_1.d = v10_6;
                                                        v1_1.e = v4_5;
                                                        v1_1.h = 5;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                            v1_1.a = v12_1;
                                                            v1_1.c = v11_0;
                                                            v1_1.d = v10_6;
                                                            v1_1.e = v4_5;
                                                            v1_1.h = 6;
                                                            if (com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.b(v10_6, v4_5, v1_1) != v3_0) {
                                                                int v15_4 = v4_5;
                                                                int v14_4 = v10_6;
                                                                v1_1.a = v12_1;
                                                                v1_1.c = v11_0;
                                                                v1_1.d = v14_4;
                                                                v1_1.e = v15_4;
                                                                v1_1.h = 7;
                                                                int v18_1 = v1_1;
                                                                if (com.yunke.helper.script.util.WechatChattingManager.a.o(v14_4, v15_4, 0, 1, v18_1) != v3_0) {
                                                                    v10_6 = v14_4;
                                                                    v4_5 = v15_4;
                                                                    v1_1 = v18_1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 51:
                                        if (v12_2.equals("3")) {
                                        }
                                        break;
                                    case 52:
                                    default:
                                        break;
                                    case 53:
                                        if (v12_2.equals("5")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                            v1_1.a = v10_2;
                                            v1_1.b = v11_7;
                                            v1_1.c = v0_2;
                                            v1_1.d = v4_0;
                                            v1_1.h = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                v12_8 = v10_2;
                                                v10_0 = v0_2;
                                                v1_1.a = v12_8;
                                                v1_1.b = v11_7;
                                                v1_1.c = v10_0;
                                                v1_1.d = v4_0;
                                                v1_1.h = 9;
                                                v0_4 = com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.e("文件", v1_1);
                                                if (v0_4 != v3_0) {
                                                    if (!((Boolean) v0_4).booleanValue()) {
                                                        v11_2 = v12_8;
                                                    } else {
                                                        v1_1.a = v12_8;
                                                        v1_1.b = v11_7;
                                                        v1_1.c = v10_0;
                                                        v1_1.d = v4_0;
                                                        v1_1.h = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                            int v0_10 = v11_7.getDesc();
                                                            if (v0_10 == 0) {
                                                                v0_10 = "";
                                                            }
                                                            int v11_10 = com.yunke.rpa.api.By.a.R0("从本地文件选择").w0(1);
                                                            v1_1.a = v12_8;
                                                            v1_1.b = v0_10;
                                                            v1_1.c = v10_0;
                                                            v1_1.d = v4_0;
                                                            v1_1.h = 11;
                                                            int v11_11 = v11_10.l0(1000, v1_1);
                                                            if (v11_11 != v3_0) {
                                                                v13_8 = v1_1;
                                                                v1_2 = v10_0;
                                                                v10_3 = v0_10;
                                                                v0_4 = v11_11;
                                                                int v16_0;
                                                                int v0_12;
                                                                int v11_12 = v12_8;
                                                                int v0_11 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                                if (v0_11 == 0) {
                                                                    v0_12 = v10_3;
                                                                    v16_0 = v11_12;
                                                                } else {
                                                                    v13_8.a = v11_12;
                                                                    v13_8.b = v10_3;
                                                                    v13_8.c = v1_2;
                                                                    v13_8.d = v4_0;
                                                                    v13_8.h = 12;
                                                                    v16_0 = v11_12;
                                                                    v0_12 = v10_3;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v0_11, 0, 0, v13_8, 2, 0) == v3_0) {
                                                                        return v3_0;
                                                                    }
                                                                }
                                                                v11_14 = v0_12;
                                                                v10_0 = v1_2;
                                                                v1_1 = v13_8;
                                                                v12_12 = v16_0;
                                                                v1_1.a = v12_12;
                                                                v1_1.b = v11_14;
                                                                v1_1.c = v10_0;
                                                                v1_1.d = v4_0;
                                                                v1_1.h = 13;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                    int v14_3 = v11_14;
                                                                    v1_1.a = v12_12;
                                                                    v1_1.b = 0;
                                                                    v1_1.c = v10_0;
                                                                    v1_1.d = v4_0;
                                                                    v1_1.h = 14;
                                                                    int v19 = v1_1;
                                                                    if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v14_3, 0, 0, 0, 3, v19, 4, 0) != v3_0) {
                                                                        v11_2 = v12_12;
                                                                        v1_1 = v19;
                                                                        v1_1.a = v11_2;
                                                                        v1_1.c = v10_0;
                                                                        v1_1.d = v4_0;
                                                                        v1_1.h = 15;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                }
                            }
                            v0_2++;
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                    return kotlin.Unit.INSTANCE;
                } else {
                }
            case 1:
                int v4_2 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_1 = v4_2;
                break;
            case 2:
            case 15:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_2 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v4_5 = v1_1.e;
                v10_6 = v1_1.d;
                v11_0 = v1_1.c;
                v12_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v4_5 = v1_1.e;
                v10_6 = v1_1.d;
                v11_0 = v1_1.c;
                v12_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v4_5 = v1_1.e;
                v10_6 = v1_1.d;
                v11_0 = v1_1.c;
                v12_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v4_5 = v1_1.e;
                v10_6 = v1_1.d;
                v11_0 = v1_1.c;
                v12_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 7:
                v4_5 = v1_1.e;
                v10_6 = v1_1.d;
                v11_0 = v1_1.c;
                v12_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 8:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.b);
                v12_8 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 9:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.b);
                v12_8 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 10:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.b);
                v12_8 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 11:
                v4_0 = v1_1.d;
                int v10_9 = v1_1.c;
                int v11_25 = ((String) v1_1.b);
                v12_8 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v13_8 = v1_1;
                v1_2 = v10_9;
                v10_3 = v11_25;
                break;
            case 12:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_14 = ((String) v1_1.b);
                v12_12 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 13:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_14 = ((String) v1_1.b);
                v12_12 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 14:
                v4_0 = v1_1.d;
                v10_0 = v1_1.c;
                v11_2 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object i(java.util.List p32, kotlin.coroutines.Continuation p33)
    {
        int v2_1;
        if (!(p33 instanceof com.yunke.helper.script.ChatContentScript$o)) {
            v2_1 = new com.yunke.helper.script.ChatContentScript$o(this, p33);
        } else {
            v2_1 = ((com.yunke.helper.script.ChatContentScript$o) p33);
            Object v3_2 = ((com.yunke.helper.script.ChatContentScript$o) p33).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$o) p33).h = (v3_2 - -2147483648);
            }
        }
        long v4_1;
        int v1_13;
        int v11_2;
        int v11_8;
        long v4_12;
        int v1_1;
        String v10_6;
        String v10_8;
        int v12_6;
        String v10_1;
        int v1_21;
        String v10_7;
        String v33_1;
        int v12_3;
        int v11_15;
        long v4_10;
        int v1_4 = v2_1.f;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v9_5 = 1;
        switch (v2_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "processWechatMsgs------");
                v2_1.a = this;
                v1_1 = p32;
                v2_1.b = p32;
                v2_1.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                    v10_1 = this;
                    v2_1.a = v1_1;
                    v2_1.b = 0;
                    v2_1.h = 2;
                    long v4_9 = v10_1.f(v2_1);
                    if (v4_9 != v3_1) {
                        v4_1 = v1_1;
                        v1_4 = v4_9;
                        if (((Boolean) v1_4).booleanValue()) {
                            v2_1.a = v4_1;
                            v2_1.h = 3;
                            if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                com.hjq.window.n.w("script_task_cancel").Z0(1050253722);
                                v2_1.a = v4_1;
                                v2_1.h = 4;
                                if (kotlinx.coroutines.DelayKt.delay(700, v2_1) != v3_1) {
                                    v1_13 = 0;
                                    v10_6 = v4_1;
                                    v4_10 = 0;
                                    while (v1_13 < v10_6.size()) {
                                        int v16_0;
                                        int v2_7;
                                        v11_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v10_6.get(v1_13));
                                        int v12_0 = v11_2.getType();
                                        if (v12_0 == 0) {
                                            v16_0 = v2_1;
                                            v33_1 = v9_5;
                                            v2_7 = v10_6;
                                        } else {
                                            v33_1 = v9_5;
                                            switch (v12_0.hashCode()) {
                                                case 49:
                                                    if (v12_0.equals("1")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                                        int v11_17 = v11_2.getContent();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_17, "current.content");
                                                        v2_1.a = v10_6;
                                                        v2_1.b = 0;
                                                        v2_1.c = v1_13;
                                                        v2_1.d = v4_10;
                                                        v2_1.h = 5;
                                                        int v16_4 = v2_1;
                                                        if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v11_17, 0, 0, 0, 0, v16_4, 30, 0) != v3_1) {
                                                            v10_7 = v1_13;
                                                            v11_8 = v10_6;
                                                            v2_1 = v16_4;
                                                            v1_13 = (v10_7 + 1);
                                                            v9_5 = v33_1;
                                                            v10_6 = v11_8;
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        v16_0 = v2_1;
                                                        v2_7 = v10_6;
                                                    }
                                                case 50:
                                                    if (v12_0.equals("2")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                                        int v6_19 = v33_1;
                                                        while(true) {
                                                            boolean v7_2 = (v1_13 + v6_19);
                                                            if ((v7_2 >= v10_6.size()) || (v6_19 >= 5)) {
                                                                break;
                                                            }
                                                            boolean v7_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v10_6.get(v7_2));
                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getType(), "3"))) {
                                                                break;
                                                            }
                                                            v6_19++;
                                                        }
                                                        v2_1.a = v10_6;
                                                        v2_1.b = 0;
                                                        v2_1.c = v1_13;
                                                        v2_1.d = v4_10;
                                                        v2_1.e = v6_19;
                                                        v2_1.h = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                            v11_15 = v1_13;
                                                            v12_6 = v10_6;
                                                            v10_8 = v4_10;
                                                            v4_12 = v6_19;
                                                            v2_1.a = v12_6;
                                                            v2_1.c = v11_15;
                                                            v2_1.d = v10_8;
                                                            v2_1.e = v4_12;
                                                            v2_1.h = 7;
                                                            int v16_2 = v2_1;
                                                            v1_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v16_2, 2, 0);
                                                            if (v1_4 != v3_1) {
                                                                v2_1 = v16_2;
                                                                if (!((Boolean) v1_4).booleanValue()) {
                                                                    v1_13 = (v11_15 + v4_12);
                                                                    v4_10 = (v4_12 + v10_8);
                                                                    v9_5 = v33_1;
                                                                    v10_6 = v12_6;
                                                                } else {
                                                                    v2_1.a = v12_6;
                                                                    v2_1.c = v11_15;
                                                                    v2_1.d = v10_8;
                                                                    v2_1.e = v4_12;
                                                                    v2_1.h = 8;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                                        int v15_6 = v4_12;
                                                                        int v14_3 = v10_8;
                                                                        v2_1.a = v12_6;
                                                                        v2_1.c = v11_15;
                                                                        v2_1.d = v14_3;
                                                                        v2_1.e = v15_6;
                                                                        v2_1.h = 9;
                                                                        int v18_1 = v2_1;
                                                                        if (com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v14_3, v15_6, 0, 0, v18_1, 12, 0) != v3_1) {
                                                                            v10_8 = v14_3;
                                                                            v4_12 = v15_6;
                                                                            v2_1 = v18_1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                    break;
                                                case 51:
                                                    if (v12_0.equals("3")) {
                                                    } else {
                                                    }
                                                    break;
                                                case 52:
                                                default:
                                                    break;
                                                case 53:
                                                    if (v12_0.equals("5")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                                        v2_1.a = v10_6;
                                                        v2_1.b = v11_2;
                                                        v2_1.c = v1_13;
                                                        v2_1.d = v4_10;
                                                        v2_1.h = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                            v10_7 = v1_13;
                                                            v1_21 = v10_6;
                                                            int v15_4 = v2_1;
                                                            v15_4.a = v1_21;
                                                            v15_4.b = v11_2;
                                                            v15_4.c = v10_7;
                                                            v15_4.d = v4_10;
                                                            v15_4.h = 11;
                                                            int v2_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v15_4, 2, 0);
                                                            if (v2_4 != v3_1) {
                                                                v12_3 = v1_21;
                                                                v1_4 = v2_4;
                                                                v2_1 = v15_4;
                                                                if (!((Boolean) v1_4).booleanValue()) {
                                                                    v11_8 = v12_3;
                                                                } else {
                                                                    v2_1.a = v12_3;
                                                                    v2_1.b = v11_2;
                                                                    v2_1.c = v10_7;
                                                                    v2_1.d = v4_10;
                                                                    v2_1.h = 12;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                                        Object v22;
                                                                        int v1_26 = v11_2.getDesc();
                                                                        if (v1_26 != 0) {
                                                                            v22 = v1_26;
                                                                        } else {
                                                                            v22 = "";
                                                                        }
                                                                        v2_1.a = v12_3;
                                                                        v2_1.b = 0;
                                                                        v2_1.c = v10_7;
                                                                        v2_1.d = v4_10;
                                                                        v2_1.h = 13;
                                                                        String v27 = v2_1;
                                                                        if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v22, 0, 0, 0, 0, v27, 30, 0) != v3_1) {
                                                                            v11_8 = v12_3;
                                                                            v2_1 = v27;
                                                                            v2_1.a = v11_8;
                                                                            v2_1.c = v10_7;
                                                                            v2_1.d = v4_10;
                                                                            v2_1.h = 14;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                    break;
                                                case 54:
                                                    if (v12_0.equals("6")) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音内容...");
                                                        v2_1.a = v10_6;
                                                        v2_1.b = v11_2;
                                                        v2_1.c = v1_13;
                                                        v2_1.d = v4_10;
                                                        v2_1.h = 15;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                            v12_3 = v10_6;
                                                            v10_7 = v1_13;
                                                            int v1_15 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                                            String v9_8 = v11_2.getContent();
                                                            if (v9_8 == null) {
                                                                v9_8 = "";
                                                            }
                                                            String v9_9 = v1_15.g(v9_8, "material");
                                                            if ((v9_9 != null) && (v9_9.length() != 0)) {
                                                                int v13_1 = com.yunke.common.utils.m.s(v9_9);
                                                                int v11_6 = com.yunke.helper.script.Script.a.n();
                                                                int v15_2 = new StringBuilder();
                                                                v15_2.append("---当前语音时长--");
                                                                v15_2.append(v13_1);
                                                                com.yunke.util.j.c(v11_6, v15_2.toString());
                                                                if (v13_1 <= 0) {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                                                } else {
                                                                    v2_1.a = v12_3;
                                                                    v2_1.b = 0;
                                                                    v2_1.c = v10_7;
                                                                    v2_1.d = v4_10;
                                                                    v2_1.h = 16;
                                                                    if (v1_15.q(v9_9, v13_1, v2_1) != v3_1) {
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                    break;
                                            }
                                            v16_0 = v2_1;
                                        }
                                        v1_13++;
                                        v9_5 = v33_1;
                                        v10_6 = v2_7;
                                        v2_1 = v16_0;
                                    }
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                long v4_5 = ((java.util.List) v2_1.b);
                v10_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = v4_5;
                break;
            case 2:
                v4_1 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v4_1 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v4_1 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 5:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_8 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 6:
                v4_12 = v2_1.e;
                v10_8 = v2_1.d;
                v11_15 = v2_1.c;
                v12_6 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 7:
                v4_12 = v2_1.e;
                v10_8 = v2_1.d;
                v11_15 = v2_1.c;
                v12_6 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 8:
                v4_12 = v2_1.e;
                v10_8 = v2_1.d;
                v11_15 = v2_1.c;
                v12_6 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 9:
                v4_12 = v2_1.e;
                v10_8 = v2_1.d;
                v11_15 = v2_1.c;
                v12_6 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 10:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.b);
                int v12_13 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                v1_21 = v12_13;
                break;
            case 11:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.b);
                v12_3 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 12:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.b);
                v12_3 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 13:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_8 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 14:
            case 16:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_8 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            case 15:
                v4_10 = v2_1.d;
                v10_7 = v2_1.c;
                v11_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.b);
                v12_3 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v33_1 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object j(java.util.List p32, kotlin.coroutines.Continuation p33)
    {
        String v2_1;
        if (!(p33 instanceof com.yunke.helper.script.ChatContentScript$p)) {
            v2_1 = new com.yunke.helper.script.ChatContentScript$p(this, p33);
        } else {
            v2_1 = ((com.yunke.helper.script.ChatContentScript$p) p33);
            Object v3_2 = ((com.yunke.helper.script.ChatContentScript$p) p33).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$p) p33).i = (v3_2 - -2147483648);
            }
        }
        int v15_1;
        int v1_2;
        int v5_2;
        com.yunke.helper.script.ChatContentScript v11_7;
        boolean v6_8;
        Object v4_7;
        int v15_2;
        boolean v6_18;
        com.yunke.helper.script.ChatContentScript v11_1;
        int v15_3;
        com.yunke.helper.script.ChatContentScript v11_6;
        int v5_4;
        boolean v6_1;
        int v5_0;
        boolean v6_6;
        Object v4_0;
        int v18_1;
        int v5_6;
        int v1_1 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v14_1 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "processXhsMsgs------TODO");
                v2_1.a = this;
                v1_2 = p32;
                v2_1.b = p32;
                v2_1.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                    v5_2 = this;
                    v11_6 = v1_2;
                    v15_1 = v5_2;
                    v4_0 = 0;
                    v5_0 = 0;
                    if (v5_0 >= v11_6.size()) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        if (com.yunke.helper.script.Script.a.v()) {
                            v6_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v11_6.get(v5_0));
                            int v1_10 = v6_6.getType();
                            if (v1_10 != 0) {
                                switch (v1_10.hashCode()) {
                                    case 49:
                                        if (v1_10.equals("1")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                            int v1_46 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                            v2_1.a = v15_1;
                                            v2_1.b = v11_6;
                                            v2_1.c = v6_6;
                                            v2_1.d = v5_0;
                                            v2_1.e = v4_0;
                                            v2_1.i = 2;
                                            v1_1 = v1_46.l0(50, v2_1);
                                            if (v1_1 != v3_1) {
                                                int v1_47 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                if (v1_47 == 0) {
                                                    long v16 = 1000;
                                                    v18_1 = 1;
                                                    v5_0++;
                                                    v14_1 = v18_1;
                                                } else {
                                                    boolean v6_21 = v6_6.getContent();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_21, "current.content");
                                                    v1_47.K0(v6_21, 0);
                                                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                    v2_1.a = v15_1;
                                                    v2_1.b = v11_6;
                                                    v2_1.c = 0;
                                                    v2_1.d = v5_0;
                                                    v2_1.e = v4_0;
                                                    v2_1.i = 3;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                        v6_1 = v11_6;
                                                        v11_1 = v15_1;
                                                        int v1_53 = com.yunke.rpa.api.By.a.R0("发送").w0(1);
                                                        v2_1.a = v11_1;
                                                        v2_1.b = v6_1;
                                                        v2_1.d = v5_0;
                                                        v2_1.e = v4_0;
                                                        v2_1.i = 4;
                                                        v1_1 = v1_53.l0(50, v2_1);
                                                        if (v1_1 != v3_1) {
                                                            com.yunke.rpa.uni.UiObject v19_1 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                            if (v19_1 == null) {
                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                v2_1.a = v11_1;
                                                                v2_1.b = v6_1;
                                                                v2_1.d = v5_0;
                                                                v2_1.e = v4_0;
                                                                v2_1.i = 6;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                                    v15_1 = v11_1;
                                                                    v11_6 = v6_1;
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            } else {
                                                                v2_1.a = v11_1;
                                                                v2_1.b = v6_1;
                                                                v2_1.d = v5_0;
                                                                v2_1.e = v4_0;
                                                                v2_1.i = 5;
                                                                String v22_1 = v2_1;
                                                                if (com.yunke.rpa.uni.UiObject.B(v19_1, 0, 0, v22_1, 2, 0) != v3_1) {
                                                                    v2_1 = v22_1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            v16 = 1000;
                                            v18_1 = 1;
                                        }
                                    case 50:
                                        if (v1_10.equals("2")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                            int v1_31 = v14_1;
                                            while(true) {
                                                boolean v6_11 = (v5_0 + v1_31);
                                                if ((v6_11 >= v11_6.size()) || (v1_31 >= 5)) {
                                                    break;
                                                }
                                                boolean v6_13 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v11_6.get(v6_11));
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_13.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_13.getType(), "3"))) {
                                                    break;
                                                }
                                                v1_31++;
                                            }
                                            v2_1.a = v15_1;
                                            v2_1.b = v11_6;
                                            v2_1.c = 0;
                                            v2_1.d = v5_0;
                                            v2_1.e = v4_0;
                                            v2_1.f = v1_31;
                                            v2_1.i = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                v6_18 = v5_0;
                                                v5_6 = v4_0;
                                                v4_7 = v1_31;
                                                v2_1.a = v15_1;
                                                v2_1.b = v11_6;
                                                v2_1.d = v6_18;
                                                v2_1.e = v5_6;
                                                v2_1.f = v4_7;
                                                v2_1.i = 8;
                                                v1_1 = v15_1.e("相册", v2_1);
                                                if (v1_1 != v3_1) {
                                                    if (!((Boolean) v1_1).booleanValue()) {
                                                        v4_0 = (v4_7 + v5_6);
                                                        v5_0 = (v6_18 + v4_7);
                                                        v14_1 = 1;
                                                    } else {
                                                        v2_1.a = v15_1;
                                                        v2_1.b = v11_6;
                                                        v2_1.d = v6_18;
                                                        v2_1.e = v5_6;
                                                        v2_1.f = v4_7;
                                                        v2_1.i = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                            v2_1.a = v15_1;
                                                            v2_1.b = v11_6;
                                                            v2_1.d = v6_18;
                                                            v2_1.e = v5_6;
                                                            v2_1.f = v4_7;
                                                            v2_1.i = 10;
                                                            if (v15_1.b(v5_6, v4_7, v2_1) != v3_1) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 51:
                                        if (v1_10.equals("3")) {
                                        }
                                        break;
                                    case 52:
                                    default:
                                        break;
                                    case 53:
                                        if (v1_10.equals("5")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                            v2_1.a = v15_1;
                                            v2_1.b = v11_6;
                                            v2_1.c = v6_6;
                                            v2_1.d = v5_0;
                                            v2_1.e = v4_0;
                                            v2_1.i = 11;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                v2_1.a = v15_1;
                                                v2_1.b = v11_6;
                                                v2_1.c = v6_6;
                                                v2_1.d = v5_0;
                                                v2_1.e = v4_0;
                                                v2_1.i = 12;
                                                v1_1 = v15_1.e("文件", v2_1);
                                                if (v1_1 != v3_1) {
                                                    v15_2 = v11_6;
                                                    v11_7 = v15_1;
                                                    if (!((Boolean) v1_1).booleanValue()) {
                                                        v15_1 = v11_7;
                                                        v11_6 = v15_2;
                                                        v5_0 += v14_1;
                                                    } else {
                                                        v2_1.a = v11_7;
                                                        v2_1.b = v15_2;
                                                        v2_1.c = v6_6;
                                                        v2_1.d = v5_0;
                                                        v2_1.e = v4_0;
                                                        v2_1.i = 13;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                            int v1_22 = v6_6.getDesc();
                                                            if (v1_22 == 0) {
                                                                v1_22 = "";
                                                            }
                                                            String v22_0 = v1_22;
                                                            v2_1.a = v11_7;
                                                            v2_1.b = v15_2;
                                                            v2_1.c = 0;
                                                            v2_1.d = v5_0;
                                                            v2_1.e = v4_0;
                                                            v2_1.i = 14;
                                                            String v27 = v2_1;
                                                            if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v22_0, 0, 0, 0, 2, v27, 4, 0) != v3_1) {
                                                                v15_3 = v5_0;
                                                                v5_4 = v15_2;
                                                                v6_8 = v11_7;
                                                                v2_1 = v27;
                                                                v2_1.a = v6_8;
                                                                v2_1.b = v5_4;
                                                                v2_1.d = v15_3;
                                                                v2_1.e = v4_0;
                                                                v2_1.i = 15;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                                    v11_6 = v5_4;
                                                                    v5_0 = v15_3;
                                                                    v15_1 = v6_8;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                }
                            }
                            v18_1 = v14_1;
                            v16 = 1000;
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    return v3_1;
                }
            case 1:
                Object v4_2 = ((java.util.List) v2_1.b);
                v5_2 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v4_2;
                break;
            case 2:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.c);
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v4_7 = v2_1.f;
                v5_6 = v2_1.e;
                v6_18 = v2_1.d;
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_7 = v2_1.f;
                v5_6 = v2_1.e;
                v6_18 = v2_1.d;
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v4_7 = v2_1.f;
                v5_6 = v2_1.e;
                v6_18 = v2_1.d;
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v4_7 = v2_1.f;
                v5_6 = v2_1.e;
                v6_18 = v2_1.d;
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.c);
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.c);
                v11_6 = ((java.util.List) v2_1.b);
                v15_1 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v4_0 = v2_1.e;
                v5_0 = v2_1.d;
                v6_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_1.c);
                v15_2 = ((java.util.List) v2_1.b);
                v11_7 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v4_0 = v2_1.e;
                int v5_5 = v2_1.d;
                boolean v6_20 = ((java.util.List) v2_1.b);
                int v15_5 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_3 = v5_5;
                v5_4 = v6_20;
                v6_8 = v15_5;
                break;
            case 15:
                v4_0 = v2_1.e;
                v15_3 = v2_1.d;
                v5_4 = ((java.util.List) v2_1.b);
                v6_8 = ((com.yunke.helper.script.ChatContentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object k(String p11, int p12, kotlin.coroutines.Continuation p13)
    {
        String v1_1;
        if (!(p13 instanceof com.yunke.helper.script.ChatContentScript$q)) {
            v1_1 = new com.yunke.helper.script.ChatContentScript$q(this, p13);
        } else {
            v1_1 = ((com.yunke.helper.script.ChatContentScript$q) p13);
            Object v2_2 = ((com.yunke.helper.script.ChatContentScript$q) p13).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.ChatContentScript$q) p13).c = (v2_2 - -2147483648);
            }
        }
        StringBuilder v13_1 = v1_1.a;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v3_0 = v1_1.c;
        if (v3_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在执行请勿操作...");
            StringBuilder v13_5 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("startSendContent------platform=");
            v3_3.append(p12);
            com.yunke.util.j.c(v13_5, v3_3.toString());
            if (!android.text.TextUtils.isEmpty(p11)) {
                try {
                    Object v11_4 = ((java.util.List) new com.google.gson.Gson().fromJson(p11, new com.yunke.helper.script.ChatContentScript$startSendContent$msgModel$type$1().getType()));
                } catch (Object v11_5) {
                    Object v11_6 = v11_5.getMessage();
                    StringBuilder v3_8 = new StringBuilder();
                    v3_8.append("---ChatContentScript--JSON 解析失败--");
                    v3_8.append(v11_6);
                    v3_8.append("--");
                    com.yunke.util.LogUtils.a.c(v3_8.toString());
                    v11_4 = 0;
                }
                if ((v11_4 != null) && (!v11_4.isEmpty())) {
                    if (p12 == null) {
                        v1_1.c = 1;
                        if (this.i(v11_4, v1_1) != v2_1) {
                            return "";
                        }
                    } else {
                        if (p12 == 1) {
                            v1_1.c = 2;
                            if (this.g(v11_4, v1_1) != v2_1) {
                                return "";
                            }
                        } else {
                            if (p12 == 2) {
                                v1_1.c = 3;
                                if (this.j(v11_4, v1_1) != v2_1) {
                                    return "";
                                }
                            } else {
                                if (p12 == 3) {
                                    v1_1.c = 4;
                                    if (this.h(v11_4, v1_1) != v2_1) {
                                        return "";
                                    }
                                } else {
                                    StringBuilder v13_13 = new StringBuilder();
                                    v13_13.append("---ChatContentScript--未知平台 platform=");
                                    v13_13.append(p12);
                                    v13_13.append("--");
                                    com.yunke.util.LogUtils.a.c(v13_13.toString());
                                    return "";
                                }
                            }
                        }
                    }
                    return v2_1;
                }
            } else {
                return "";
            }
        } else {
            if ((v3_0 != 1) && ((v3_0 != 2) && ((v3_0 != 3) && (v3_0 != 4)))) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v13_1);
            }
        }
        return "";
    }
}
