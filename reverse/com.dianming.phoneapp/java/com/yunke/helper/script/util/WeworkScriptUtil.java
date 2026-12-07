package com.yunke.helper.script.util;
public final class WeworkScriptUtil {
    public static final com.yunke.helper.script.util.WeworkScriptUtil a;
    private static final java.util.List b;
    private static final java.util.List c;
    private static final java.util.List d;
    public static final int e;

    static WeworkScriptUtil()
    {
        com.yunke.helper.script.util.WeworkScriptUtil.a = new com.yunke.helper.script.util.WeworkScriptUtil();
        com.yunke.helper.script.util.WeworkScriptUtil.b = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"打开", "始终打开", "允许"}));
        com.yunke.helper.script.util.WeworkScriptUtil.c = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"允许访问全部", "全部允许"}));
        com.yunke.helper.script.util.WeworkScriptUtil.d = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"下载并安装", "立即安装"}));
        com.yunke.helper.script.util.WeworkScriptUtil.e = 8;
        return;
    }

    private WeworkScriptUtil()
    {
        return;
    }

    private final Object R(int p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.script.util.WeworkScriptUtil$u(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    static synthetic Object S(com.yunke.helper.script.util.WeworkScriptUtil p0, int p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.R(p1, p2);
    }

    public static synthetic boolean U(com.yunke.helper.script.util.WeworkScriptUtil p0, Integer p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = Integer.valueOf(0);
        }
        return p0.T(p1);
    }

    public static synthetic Object W(com.yunke.helper.script.util.WeworkScriptUtil p0, Integer p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = Integer.valueOf(0);
        }
        return p0.V(p1, p2);
    }

    public static synthetic Object Y(com.yunke.helper.script.util.WeworkScriptUtil p0, Integer p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = Integer.valueOf(0);
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.X(p1, p2, p3);
    }

    public static final synthetic Object a(com.yunke.helper.script.util.WeworkScriptUtil p0, boolean p1, int p2, int p3, kotlin.coroutines.Continuation p4)
    {
        return p0.g(p1, p2, p3, p4);
    }

    public static synthetic boolean a0(com.yunke.helper.script.util.WeworkScriptUtil p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.Z(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.util.WeworkScriptUtil p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.R(p1, p2);
    }

    public static synthetic Object c0(com.yunke.helper.script.util.WeworkScriptUtil p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.b0(p1, p2);
    }

    private final kotlin.Pair d0(java.util.List p14)
    {
        com.yunke.rpa.uni.UiObject v2 = 0;
        if (!p14.isEmpty()) {
            com.yunke.rpa.uni.UiObject v1_5 = new kotlin.jvm.functions.Function1[2];
            v1_5[0] = com.yunke.helper.script.util.WeworkScriptUtil$y.a;
            v1_5[1] = com.yunke.helper.script.util.WeworkScriptUtil$z.a;
            kotlin.Pair v14_1 = kotlin.collections.CollectionsKt.sortedWith(p14, kotlin.comparisons.ComparisonsKt.compareBy(v1_5));
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v14_1));
            android.graphics.Rect v3_1 = v1_2.l();
            int v4_1 = kotlin.ranges.RangesKt.coerceAtLeast(v3_1.height(), 1);
            int v5 = v14_1.size();
            int v6 = 2147483647;
            int v7 = 1;
            while (v7 < v5) {
                com.yunke.rpa.uni.UiObject v8_1 = ((com.yunke.rpa.uni.UiObject) v14_1.get(v7));
                int v9_0 = v8_1.l();
                int v10_0 = v9_0.top;
                int v11_0 = v3_1.bottom;
                if (v10_0 >= v11_0) {
                    int v10_1 = (v10_0 - v11_0);
                    if ((v10_1 <= v4_1) && (((Math.min(v9_0.right, v3_1.right) - Math.max(v9_0.left, v3_1.left)) > 0) && (v10_1 < v6))) {
                        v2 = v8_1;
                        v6 = v10_1;
                    }
                }
                v7++;
            }
            return kotlin.TuplesKt.to(v1_2, v2);
        } else {
            return 0;
        }
    }

    private final Object g(boolean p27, int p28, int p29, kotlin.coroutines.Continuation p30)
    {
        com.yunke.helper.script.util.WeworkScriptUtil$d v7_1;
        int v1_0 = p28;
        Object v6_13 = 1;
        if (!(p30 instanceof com.yunke.helper.script.util.WeworkScriptUtil$d)) {
            v7_1 = new com.yunke.helper.script.util.WeworkScriptUtil$d(this, p30);
        } else {
            v7_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$d) p30);
            Object v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$d) p30).h;
            if ((v8_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$d) p30).h = (v8_2 - -2147483648);
            }
        }
        Object v10_17;
        Object v3_2;
        Object v10_18;
        Object v2_0;
        Object v3_17;
        Object v9_13;
        com.yunke.rpa.uni.UiObject v17_0;
        Object v2_6;
        Object v9_5;
        Object v2_7;
        Object v9_15;
        Object v2_3;
        Object v9_11;
        Object v3_3 = v7_1.f;
        Object v8_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_3);
                Object v3_0 = com.yunke.helper.script.Script.a.n();
                Object v9_2 = new StringBuilder();
                v9_2.append("====chooseImgOrVideoBase====");
                v9_2.append(p28);
                v9_2.append("--");
                v9_2.append(p29);
                com.yunke.util.j.c(v3_0, v9_2.toString());
                v3_2 = new kotlin.jvm.internal.Ref$IntRef();
                v3_2.element = p29;
                v7_1.a = this;
                v7_1.b = v3_2;
                v2_0 = p27;
                v7_1.c = p27;
                v7_1.d = p28;
                v7_1.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v7_1) != v8_1) {
                    v9_5 = this;
                    Object v2_1;
                    if (v2_0 == null) {
                        v2_1 = com.yunke.common.b.b();
                    } else {
                        v2_1 = "所有视频";
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "if (video) \"所有视频\" else A…nfigure.getSaveDownFile()");
                    v7_1.a = v3_2;
                    v7_1.b = 0;
                    v7_1.d = v1_0;
                    v7_1.h = 2;
                    Object v2_2 = v9_5.r(v2_1, v7_1);
                    if (v2_2 != v8_1) {
                        v3_3 = v2_2;
                        v2_3 = v3_2;
                        if (!((Boolean) v3_3).booleanValue()) {
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====chooseImgOrVideoBase====111");
                            Object v3_8 = com.yunke.rpa.api.By.a;
                            v3_8.P0(5000);
                            Object v3_10 = v3_8.q("android.widget.GridView").w0(1);
                            v7_1.a = v2_3;
                            v7_1.d = v1_0;
                            v7_1.h = 3;
                            v3_3 = v3_10.l0(1000, v7_1);
                            if (v3_3 != v8_1) {
                                Object v3_11 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                if (v3_11 != null) {
                                    Object v9_9 = com.yunke.helper.script.Script.a.n();
                                    Object v3_12 = v3_11.p();
                                    java.util.Comparator v11_2 = new StringBuilder();
                                    v11_2.append("====chooseImgOrVideoBase====0000---");
                                    v11_2.append(v3_12);
                                    com.yunke.util.j.c(v9_9, v11_2.toString());
                                }
                                Object v3_16 = com.yunke.rpa.api.By.a.q("android.widget.GridView").w0(1);
                                v7_1.a = v2_3;
                                v7_1.d = v1_0;
                                v7_1.h = 4;
                                v3_3 = v3_16.l0(1000, v7_1);
                                if (v3_3 != v8_1) {
                                    v3_17 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                    if (v3_17 == null) {
                                    } else {
                                        v9_11 = v3_17.p();
                                        Object v10_2 = com.yunke.helper.script.Script.a.n();
                                        java.util.Comparator v11_4 = new StringBuilder();
                                        v11_4.append("====chooseImgOrVideoBase====222---");
                                        v11_4.append(v9_11);
                                        com.yunke.util.j.c(v10_2, v11_4.toString());
                                        Object v10_3 = 0;
                                        while (v10_3 < v9_11) {
                                            java.util.Comparator v11_17;
                                            java.util.Comparator v11_15 = v3_17.o(v10_3);
                                            com.yunke.helper.script.util.WeworkScriptUtil$f v12_6 = com.yunke.helper.script.Script.a.n();
                                            if (v11_15 == null) {
                                                v11_17 = "null";
                                            } else {
                                                java.util.Comparator v11_16 = v11_15.l();
                                                if (v11_16 == null) {
                                                } else {
                                                    v11_17 = v11_16.toShortString();
                                                    if (v11_17 == null) {
                                                    }
                                                }
                                            }
                                            com.yunke.rpa.uni.UiObject v17_1 = v6_13;
                                            Object v6_15 = new StringBuilder();
                                            v6_15.append("====chooseImgOrVideoBase====probe--");
                                            v6_15.append(v10_3);
                                            v6_15.append("--");
                                            v6_15.append(v11_17);
                                            com.yunke.util.j.c(v12_6, v6_15.toString());
                                            v10_3++;
                                            v6_13 = v17_1;
                                        }
                                        v17_0 = v6_13;
                                        if (v1_0 >= v9_11) {
                                        } else {
                                            com.yunke.helper.script.util.WeworkScriptUtil$d v22_0;
                                            Object v6_0 = v3_17.o(v1_0);
                                            if (v6_0 == null) {
                                                v22_0 = v7_1;
                                                Object v6_2 = com.yunke.helper.script.Script.a.n();
                                                com.yunke.helper.script.util.WeworkScriptUtil$d v7_3 = new StringBuilder();
                                                v7_3.append("====chooseImgOrVideoBase====666--");
                                                v7_3.append(v1_0);
                                                com.yunke.util.j.c(v6_2, v7_3.toString());
                                            } else {
                                                Object v18_0;
                                                Object v10_7 = com.yunke.helper.script.Script.a.n();
                                                java.util.Comparator v11_8 = new StringBuilder();
                                                v11_8.append("====chooseImgOrVideoBase====555--");
                                                v11_8.append(v1_0);
                                                com.yunke.util.j.c(v10_7, v11_8.toString());
                                                Object v10_10 = v6_0.I(com.yunke.rpa.api.By.a.q("TextView"));
                                                if (v10_10 == null) {
                                                    v18_0 = 0;
                                                } else {
                                                    java.util.Comparator v11_11 = new kotlin.jvm.functions.Function1[2];
                                                    v11_11[0] = com.yunke.helper.script.util.WeworkScriptUtil$e.a;
                                                    v11_11[v17_0] = com.yunke.helper.script.util.WeworkScriptUtil$f.a;
                                                    Object v10_11 = kotlin.collections.CollectionsKt.sortedWith(v10_10, kotlin.comparisons.ComparisonsKt.compareBy(v11_11));
                                                    if (v10_11 == null) {
                                                    } else {
                                                        v18_0 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v10_11));
                                                    }
                                                }
                                                if (v18_0 != null) {
                                                    Object v10_14 = v18_0.getText();
                                                    if ((v10_14 == null) || (v10_14.length() == 0)) {
                                                        v7_1.a = v2_3;
                                                        v7_1.b = v3_17;
                                                        v7_1.d = v9_11;
                                                        v7_1.e = v1_0;
                                                        v7_1.h = 5;
                                                        if (com.yunke.rpa.uni.UiObject.C(v18_0, 0, 1, 0, v7_1, 4, 0) != v8_1) {
                                                            v10_17 = v2_3;
                                                            v2_6 = v9_11;
                                                            v9_13 = v3_17;
                                                            v10_17.element = (v10_17.element - 1);
                                                            v7_1.a = v10_17;
                                                            v7_1.b = v9_13;
                                                            v7_1.d = v2_6;
                                                            v7_1.e = v1_0;
                                                            v7_1.h = 6;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7_1) != v8_1) {
                                                                v3_17 = v9_13;
                                                                v9_11 = v2_6;
                                                                v2_3 = v10_17;
                                                                if (v2_3.element != 0) {
                                                                    v1_0++;
                                                                } else {
                                                                    com.yunke.rpa.api.By.a.F0();
                                                                    v7_1.a = v2_3;
                                                                    v7_1.b = v3_17;
                                                                    v7_1.d = v9_11;
                                                                    v7_1.e = v1_0;
                                                                    v7_1.h = 9;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7_1) != v8_1) {
                                                                        v10_18 = v2_3;
                                                                        v2_7 = v9_11;
                                                                        v9_15 = v3_17;
                                                                        Object v3_29 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("发送");
                                                                        v7_1.a = v10_18;
                                                                        v7_1.b = v9_15;
                                                                        v7_1.d = v2_7;
                                                                        v7_1.e = v1_0;
                                                                        v7_1.h = 10;
                                                                        v3_3 = v3_29.l0(50, v7_1);
                                                                        if (v3_3 != v8_1) {
                                                                            Object v18_3 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                                                            if (v18_3 == null) {
                                                                                v3_17 = v9_15;
                                                                                v9_11 = v2_7;
                                                                                v2_3 = v10_18;
                                                                            } else {
                                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====chooseImgOrVideoBase====333");
                                                                                v7_1.a = 0;
                                                                                v7_1.b = 0;
                                                                                v7_1.h = 11;
                                                                                com.yunke.helper.script.util.WeworkScriptUtil$d v22_3 = v7_1;
                                                                                if (com.yunke.rpa.uni.UiObject.C(v18_3, 0, 1, 0, v22_3, 4, 0) != v8_1) {
                                                                                    v7_1 = v22_3;
                                                                                    v7_1.h = 12;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7_1) != v8_1) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                                    } else {
                                                                                        return v8_1;
                                                                                    }
                                                                                } else {
                                                                                    return v8_1;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v8_1;
                                                                        }
                                                                    } else {
                                                                        return v8_1;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (v18_0 != null) {
                                                    v22_0 = v7_1;
                                                } else {
                                                    v7_1.a = v2_3;
                                                    v7_1.b = v3_17;
                                                    v7_1.d = v9_11;
                                                    v7_1.e = v1_0;
                                                    v7_1.h = 7;
                                                    com.yunke.helper.script.util.WeworkScriptUtil$d v22_1 = v7_1;
                                                    if (com.yunke.rpa.uni.UiObject.C(v6_0, 0, 1, 0, v22_1, 4, 0) != v8_1) {
                                                        v10_17 = v2_3;
                                                        v2_6 = v9_11;
                                                        v7_1 = v22_1;
                                                        v9_13 = v3_17;
                                                        v10_17.element = (v10_17.element - 1);
                                                        v7_1.a = v10_17;
                                                        v7_1.b = v9_13;
                                                        v7_1.d = v2_6;
                                                        v7_1.e = v1_0;
                                                        v7_1.h = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7_1) != v8_1) {
                                                        }
                                                    }
                                                }
                                            }
                                            v7_1 = v22_0;
                                        }
                                    }
                                } else {
                                    return v8_1;
                                }
                            } else {
                                return v8_1;
                            }
                        }
                    } else {
                        return v8_1;
                    }
                } else {
                    return v8_1;
                }
            case 1:
                v1_0 = v7_1.d;
                v2_0 = v7_1.c;
                Object v9_21 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.b);
                String v15_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v3_2 = v9_21;
                v9_5 = v15_6;
                break;
            case 2:
                v1_0 = v7_1.d;
                v2_3 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 3:
                v1_0 = v7_1.d;
                v2_3 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 4:
                v1_0 = v7_1.d;
                v2_3 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 5:
                v1_0 = v7_1.e;
                v2_6 = v7_1.d;
                v9_13 = ((com.yunke.rpa.uni.UiObject) v7_1.b);
                v10_17 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                break;
            case 6:
            case 8:
                v1_0 = v7_1.e;
                v2_6 = v7_1.d;
                v9_13 = ((com.yunke.rpa.uni.UiObject) v7_1.b);
                v10_17 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                break;
            case 7:
                v1_0 = v7_1.e;
                v2_6 = v7_1.d;
                v9_13 = ((com.yunke.rpa.uni.UiObject) v7_1.b);
                v10_17 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                break;
            case 9:
                v1_0 = v7_1.e;
                v2_7 = v7_1.d;
                v9_15 = ((com.yunke.rpa.uni.UiObject) v7_1.b);
                v10_18 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                break;
            case 10:
                v1_0 = v7_1.e;
                v2_7 = v7_1.d;
                v9_15 = ((com.yunke.rpa.uni.UiObject) v7_1.b);
                v10_18 = ((kotlin.jvm.internal.Ref$IntRef) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_0 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====chooseImgOrVideoBase====444");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static synthetic Object i(com.yunke.helper.script.util.WeworkScriptUtil p1, int p2, int p3, boolean p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.h(p2, p3, p4, p5);
    }

    public static synthetic Object j0(com.yunke.helper.script.util.WeworkScriptUtil p0, String p1, String p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.i0(p1, p2, p3, p4);
    }

    public static synthetic Object k(com.yunke.helper.script.util.WeworkScriptUtil p0, int p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.j(p1, p2, p3);
    }

    private final int u(java.util.List p4, int p5, String p6)
    {
        int v0 = 1;
        while(true) {
            boolean v1_0 = (p5 + v0);
            if ((v1_0 >= p4.size()) || ((v0 >= 5) || (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) p4.get(v1_0)).getType(), p6)))) {
                break;
            }
            v0++;
        }
        return v0;
    }

    public static synthetic Object y(com.yunke.helper.script.util.WeworkScriptUtil p0, String p1, long p2, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1000;
        }
        return p0.x(p1, p2, p4);
    }

    public final java.util.List A()
    {
        return com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, 0, ((int) (((double) com.blankj.utilcode.util.g1.d()) * 4605380978949069210)), ((int) (((double) com.blankj.utilcode.util.g1.g()) * 4598175219545276416))).m("android.widget.TextView").w0(1), 0, 1, 0);
    }

    public final Object B(kotlin.coroutines.Continuation p7)
    {
        java.util.List v7_0 = com.blankj.utilcode.util.g1.g();
        int v1_6 = new StringBuilder();
        v1_6.append("----height--");
        v1_6.append(v7_0);
        com.yunke.util.LogUtils.a.c(v1_6.toString());
        return com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, 0, ((int) (((double) com.blankj.utilcode.util.g1.d()) * 4605380978949069210)), ((int) (((double) v7_0) * 4598175219545276416))).m("android.widget.TextView").w0(1), 0, 1, 0);
    }

    public final kotlin.Pair C()
    {
        kotlin.Pair v0_0 = this.A();
        if (v0_0 != null) {
            return this.d0(v0_0);
        } else {
            return 0;
        }
    }

    public final Object D(kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0_4;
        if (!(p5 instanceof com.yunke.helper.script.util.WeworkScriptUtil$p)) {
            v0_4 = new com.yunke.helper.script.util.WeworkScriptUtil$p(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WeworkScriptUtil$p) p5);
            Object v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$p) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$p) p5).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil v0_2;
        kotlin.Pair v5_1 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            v5_1 = this.B(v0_4);
            if (v5_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        kotlin.Pair v5_4 = ((java.util.List) v5_1);
        if (v5_4 != null) {
            return v0_2.d0(v5_4);
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.uni.UiObject E()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.blankj.utilcode.util.g1.g();
        long v2_4 = new StringBuilder();
        v2_4.append("----height--");
        v2_4.append(v0_0);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        return com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.n(0, 0, (com.blankj.utilcode.util.g1.d() / 3), (v0_0 / 5)).m("android.widget.ImageView").w0(1), 0, 1, 0);
    }

    public final Object F(String p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.util.WeworkScriptUtil$q)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$q(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$q) p20);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$q) p20).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$q) p20).e = (v2_2 - -2147483648);
            }
        }
        int v0_21;
        int v0_10;
        int v7_4;
        Object v3_7;
        int v6_0 = v1_1;
        int v0_8 = v6_0.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_5 = v6_0.e;
        StringBuilder v10_2 = 0;
        int v8_0 = 1;
        if (v3_5 == null) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getPhoneText----");
            v0_21 = p18;
            v6_0.a = p18;
            v3_7 = p19;
            v6_0.b = p19;
            v6_0.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v1_3) {
                int v9_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                v6_0.a = v0_21;
                v6_0.b = v3_7;
                v6_0.e = 2;
                int v7_3 = v9_5.l0(3000, v6_0);
                if (v7_3 != v1_3) {
                    v7_4 = v0_21;
                    v0_8 = v7_3;
                    int v0_9 = ((com.yunke.rpa.uni.UiObject) v0_8);
                    if (v0_9 != 0) {
                        int v11_7;
                        if (v3_7 == null) {
                            v11_7 = v0_9.I(com.yunke.rpa.api.By.a.q("TextView").o0(v7_4));
                        } else {
                            v11_7 = v0_9.I(com.yunke.rpa.api.By.a.q("TextView").p0(v7_4));
                        }
                        if (!v11_7.isEmpty()) {
                            com.yunke.rpa.uni.UiObject v12_6 = com.yunke.helper.script.Script.a.n();
                            com.yunke.rpa.uni.UiObject v14_3 = v11_7.size();
                            String v15_4 = new StringBuilder();
                            v15_4.append("当前查询到的数据---");
                            v15_4.append(v14_3);
                            com.yunke.util.j.c(v12_6, v15_4.toString());
                            if (v11_7.size() != 1) {
                                if (v3_7 == null) {
                                    Object v3_0 = v0_9.getChildCount();
                                    int v5_0 = 0;
                                    while (v5_0 < v3_0) {
                                        int v0_3;
                                        String v19_1;
                                        int v11_0 = v3_0;
                                        Object v3_1 = v0_9.o(v5_0);
                                        if (v3_1 == null) {
                                            v19_1 = v0_9;
                                            v0_3 = v10_2;
                                        } else {
                                            int v4_1;
                                            com.yunke.rpa.uni.UiObject v12_0 = com.yunke.rpa.api.By.a;
                                            com.yunke.rpa.uni.UiObject v14_2 = v3_1.N(v12_0.q("TextView").p0(v7_4));
                                            com.yunke.rpa.uni.UiObject v12_3 = v3_1.N(v12_0.q("TextView").n0("＠微信"));
                                            String v15_2 = com.yunke.helper.script.Script.a.n();
                                            if (v14_2 == null) {
                                                v4_1 = 0;
                                            } else {
                                                v4_1 = v8_0;
                                            }
                                            if (v12_3 == null) {
                                                v8_0 = 0;
                                            }
                                            StringBuilder v10_1 = new StringBuilder();
                                            v19_1 = v0_9;
                                            v10_1.append("findOne--");
                                            v10_1.append(v4_1);
                                            v10_1.append("----findOne1--");
                                            v10_1.append(v8_0);
                                            v10_1.append("----");
                                            com.yunke.util.j.c(v15_2, v10_1.toString());
                                            if ((v14_2 == null) || (v12_3 == null)) {
                                                v0_3 = 0;
                                            } else {
                                                v0_10 = 0;
                                                v6_0.a = 0;
                                                v6_0.e = 4;
                                                if (com.yunke.rpa.uni.UiObject.w(v3_1, 0, 0, v6_0, 3, 0) != v1_3) {
                                                    return v0_10;
                                                } else {
                                                    return v1_3;
                                                }
                                            }
                                        }
                                        v5_0++;
                                        v10_2 = v0_3;
                                        v3_0 = v11_0;
                                        v8_0 = 1;
                                        v0_9 = v19_1;
                                    }
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--没有符合条件的--");
                                    return "未搜索到数据";
                                } else {
                                    return "用户重复，不做发送消息";
                                }
                            } else {
                                Object v3_4 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v11_7));
                                v6_0.a = 0;
                                v6_0.e = 3;
                                if (com.yunke.rpa.uni.UiObject.C(v3_4, 0, 1, 0, v6_0, 5, 0) != v1_3) {
                                    return 0;
                                }
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未搜索到数据");
                            return "未搜索到数据";
                        }
                    } else {
                        return "搜索列表为空";
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                v3_7 = v6_0.b;
                int v9_3 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v0_21 = v9_3;
            } else {
                if (v3_5 == 2) {
                    v3_7 = v6_0.b;
                    v7_4 = ((String) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_8);
                } else {
                    if (v3_5 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_8);
                        return 0;
                    } else {
                        if (v3_5 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v0_8);
                            v0_10 = 0;
                        }
                    }
                }
            }
        }
        return v0_10;
    }

    public final com.yunke.rpa.uni.UiObject G(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        int v0_5 = com.blankj.utilcode.util.g1.g();
        long v2_4 = new StringBuilder();
        v2_4.append("----height--");
        v2_4.append(v0_5);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        return com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.n(0, 0, com.blankj.utilcode.util.g1.d(), (v0_5 / 4)).m("TextView").n0(p5), 0, 1, 0);
    }

    public final Object H(String p8, kotlin.coroutines.Continuation p9)
    {
        int v0_2 = (com.blankj.utilcode.util.g1.g() / 3);
        long v2_4 = new StringBuilder();
        v2_4.append("----height--");
        v2_4.append(v0_2);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        return com.yunke.rpa.uni.BySelector.m0(com.yunke.rpa.api.By.a.n(0, 0, com.blankj.utilcode.util.g1.d(), v0_2).m("TextView").r0(p8).w0(1), 0, p9, 1, 0);
    }

    public final Object I(String p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.blankj.utilcode.util.g1.g();
        long v2_3 = new StringBuilder();
        v2_3.append("----height--");
        v2_3.append(v0_0);
        com.yunke.util.LogUtils.a.c(v2_3.toString());
        return com.yunke.rpa.uni.BySelector.m0(com.yunke.rpa.api.By.a.n(0, 0, com.blankj.utilcode.util.g1.d(), (v0_0 / 4)).m("TextView").n0(p8), 0, p9, 1, 0);
    }

    public final com.yunke.rpa.uni.UiObject J()
    {
        String v0_0 = com.blankj.utilcode.util.g1.i();
        Object v1_0 = com.yunke.rpa.api.By.a;
        int v2_2 = v1_0.R0("消息").m("TextView").w0(1).h(300, 0, v0_0, 500).P(-1);
        String v5_2 = 0;
        if (v2_2 != 0) {
            int v6_1 = v2_2.getViewIdResourceName();
            String v8_1 = new StringBuilder();
            v8_1.append("----消息---");
            v8_1.append(v6_1);
            com.yunke.util.j.c("getTopSearchView", v8_1.toString());
            int v2_4 = v2_2.l();
            String v0_3 = com.yunke.rpa.uni.BySelector.G(v1_0.q("TextView").h(v2_4.right, 0, v0_0, (v2_4.bottom + v2_4.height())).w0(1), 0, 1, 0);
            if (v0_3 != null) {
                Object v1_3;
                String v0_4 = v0_3.iterator();
                if (v0_4.hasNext()) {
                    v1_3 = v0_4.next();
                    if (v0_4.hasNext()) {
                        int v2_11 = ((com.yunke.rpa.uni.UiObject) v1_3).l().right;
                        do {
                            boolean v3_2 = v0_4.next();
                            int v4_3 = ((com.yunke.rpa.uni.UiObject) v3_2).l().right;
                            if (v2_11 < v4_3) {
                                v1_3 = v3_2;
                                v2_11 = v4_3;
                            }
                        } while(v0_4.hasNext());
                    }
                } else {
                    v1_3 = 0;
                }
                Object v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                if (v1_4 != null) {
                    v5_2 = v1_4.getViewIdResourceName();
                }
                String v0_6 = new StringBuilder();
                v0_6.append("---maxRightNode---");
                v0_6.append(v5_2);
                com.yunke.util.j.c("getTopSearchView", v0_6.toString());
                return v1_4;
            }
        }
        return 0;
    }

    public final java.util.List K()
    {
        return com.yunke.helper.script.util.WeworkScriptUtil.d;
    }

    public final java.util.List L()
    {
        return com.yunke.helper.script.util.WeworkScriptUtil.b;
    }

    public final java.util.List M()
    {
        return com.yunke.helper.script.util.WeworkScriptUtil.c;
    }

    public final Object N(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.util.WeworkScriptUtil$r)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$r(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$r) p17);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$r) p17).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$r) p17).f = (v2_2 - -2147483648);
            }
        }
        int v7_3 = v1_1;
        String v3_6;
        int v8_1;
        String v3_2;
        Object v0_12;
        Object v0_2 = v7_3.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10_1 = 5;
        switch (v7_3.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--goToFriendsList--");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在前往好友界面");
                Object v0_19 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                v7_3.f = 1;
                v0_2 = v0_19.l0(4000, v7_3);
                if (v0_2 != v1_2) {
                    v3_6 = ((com.yunke.rpa.uni.UiObject) v0_2);
                    if (v3_6 != null) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickGroupUi---111");
                        v7_3.a = v3_6;
                        v7_3.f = 2;
                        v0_12 = 1;
                        if (com.yunke.rpa.uni.UiObject.C(v3_6, 0, 1, 0, v7_3, 4, 0) != v1_2) {
                            v7_3.a = v3_6;
                            v7_3.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(800, v7_3) != v1_2) {
                                v7_3.a = 0;
                                v7_3.f = 4;
                                if (com.yunke.rpa.uni.UiObject.C(v3_6, 0, 1, 0, v7_3, 4, 0) != v1_2) {
                                    v7_3.f = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7_3) != v1_2) {
                                        v8_1 = v7_3;
                                        v3_2 = 0;
                                        if (v3_2 >= v10_1) {
                                            return "未找到好友界面";
                                        } else {
                                            com.yunke.rpa.uni.UiObject v4_1 = com.yunke.helper.script.Script.a;
                                            com.yunke.util.j.c(v4_1.n(), "--goToFriendsList--????");
                                            int v5_2 = com.yunke.rpa.api.By.a;
                                            int v6_5 = com.yunke.rpa.uni.BySelector.G(v5_2.R0("外部联系人").m("TextView"), 0, v0_12, 0);
                                            if ((v6_5 == 0) || (v6_5.isEmpty())) {
                                                com.yunke.util.j.c(v4_1.n(), "--goToFriendsList--111");
                                                v6_5 = com.yunke.rpa.uni.BySelector.G(v5_2.R0("我的学员").m("TextView"), 0, v0_12, 0);
                                            }
                                            if ((v6_5 == 0) || (v6_5.isEmpty())) {
                                                com.yunke.util.j.c(v4_1.n(), "--goToFriendsList--222");
                                                v6_5 = com.yunke.rpa.uni.BySelector.G(v5_2.R0("我的客户").m("TextView"), 0, v0_12, 0);
                                            }
                                            if ((v6_5 != 0) && (!v6_5.isEmpty())) {
                                                com.yunke.util.j.c(v4_1.n(), "--goToFriendsList--click");
                                                com.yunke.rpa.uni.UiObject v4_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v6_5));
                                                v8_1.f = 6;
                                                if (com.yunke.rpa.uni.UiObject.C(v4_3, 0, 1, 0, v8_1, 4, 0) != v1_2) {
                                                    v7_3 = v8_1;
                                                    v7_3.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7_3) != v1_2) {
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                com.yunke.util.j.c(v4_1.n(), "---往上滑动一下---");
                                                v8_1.b = v10_1;
                                                v8_1.c = v3_2;
                                                v8_1.f = 8;
                                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.h0(v8_1) != v1_2) {
                                                    v3_2 += v0_12;
                                                } else {
                                                    return v1_2;
                                                }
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
                        return "未找到工作台";
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                v3_6 = ((com.yunke.rpa.uni.UiObject) v7_3.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_12 = 1;
                break;
            case 3:
                v3_6 = ((com.yunke.rpa.uni.UiObject) v7_3.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_12 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_12 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_12 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                v3_2 = v7_3.c;
                int v5_9 = v7_3.b;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_12 = 1;
                v10_1 = v5_9;
                v8_1 = v7_3;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final Object O(com.yunke.helper.script.entity.WeworkSendGroupEntity p41, kotlin.coroutines.Continuation p42)
    {
        String v2_1;
        if (!(p42 instanceof com.yunke.helper.script.util.WeworkScriptUtil$s)) {
            v2_1 = new com.yunke.helper.script.util.WeworkScriptUtil$s(this, p42);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$s) p42);
            int v3_40 = ((com.yunke.helper.script.util.WeworkScriptUtil$s) p42).j;
            if ((v3_40 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$s) p42).j = (v3_40 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$s v7_0 = v2_1;
        int v6_0;
        int v3_32;
        String v5_3;
        Object v4_7;
        String v5_4;
        Object v4_26;
        int v3_16;
        int v6_3;
        Object v0_29;
        String v5_5;
        Object v0_27;
        String v5_6;
        String v10_1;
        Object v4_10;
        Object v0_28;
        String v5_7;
        int v3_1;
        String v5_8;
        long v8_8;
        Object v29;
        long v8_27;
        long v8_9;
        Object v4_0;
        Object v1_11;
        int v3_0;
        int v3_4;
        Object v1_12;
        long v8_11;
        Object v1_13;
        String v16_0;
        Object v4_34;
        long v8_12;
        int v3_6;
        int v3_7;
        Object v4_4;
        String v42_1;
        String v10_10;
        Object v4_1;
        java.util.List v30_0;
        String v42_2;
        long v8_16;
        int v3_11;
        Object v1_1;
        int v9_1;
        String v5_19;
        Object v1_6 = v7_0.h;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v14_1 = "发送图片视频内容...";
        String v15_2 = "3";
        switch (v7_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---");
                v7_0.a = this;
                v1_13 = p41;
                v7_0.b = p41;
                v7_0.j = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v7_0) != v2_3) {
                    v8_16 = this;
                    int v3_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("按住 说话");
                    v7_0.a = v8_16;
                    v7_0.b = v1_13;
                    v7_0.j = 2;
                    int v3_28 = v3_26.l0(1000, v7_0);
                    if (v3_28 != v2_3) {
                        v3_16 = v1_13;
                        v1_6 = v3_28;
                        Object v1_16 = ((com.yunke.rpa.uni.UiObject) v1_6);
                        if (v1_16 == null) {
                            v29 = "2";
                            v30_0 = "图片";
                            int v17 = v3_16;
                            v4_10 = v8_16;
                            String v5_17 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                            v7_0.a = v4_10;
                            v7_0.b = v3_16;
                            v7_0.j = 5;
                            v5_8 = v5_17.l0(2000, v7_0);
                            if (v5_8 != v2_3) {
                                String v5_18 = ((com.yunke.rpa.uni.UiObject) v5_8);
                                if (v5_18 != null) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---111");
                                    v7_0.a = v4_10;
                                    v7_0.b = v3_16;
                                    v7_0.j = 6;
                                    if (com.yunke.rpa.uni.UiObject.C(v5_18, 0, 1, 0, v7_0, 4, 0) != v2_3) {
                                        v3_11 = v3_16;
                                        v4_7 = v4_10;
                                        v7_0.a = v4_7;
                                        v7_0.b = v3_11;
                                        v5_7 = 7;
                                        v7_0.j = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v2_3) {
                                            int v6_15 = v3_11.getMaterialType();
                                            if (v6_15 == 6) {
                                                Object v1_21 = v29;
                                                v6_3 = v30_0;
                                                String v28 = 1;
                                                Object v0_30 = com.yunke.helper.script.Script.a;
                                                com.yunke.util.j.c(v0_30.n(), "---inputMessage---6666");
                                                String v5_22 = v3_11.getMsgs();
                                                if ((v5_22 != null) && (!v5_22.isEmpty())) {
                                                    com.yunke.util.j.c(v0_30.n(), "---inputMessage---6666---1111");
                                                    Object v0_32 = v3_11.getMsgs();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_32);
                                                    Object v0_35 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_32.get(0)).getType();
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_35, v1_21)) {
                                                        v1_12 = "3";
                                                        v28 = kotlin.jvm.internal.Intrinsics.areEqual(v0_35, "3");
                                                    } else {
                                                        v1_12 = "3";
                                                    }
                                                    if (v28 == null) {
                                                        v8_9 = 0;
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                                        Object v0_39 = v3_11.getMsgs();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_39);
                                                        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialMsgsEntity) v0_39.get(0)).getDesc())) {
                                                            Object v0_49 = v3_11.getMsgs();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_49);
                                                            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialMsgsEntity) v0_49.get(0)).getContent())) {
                                                            } else {
                                                                v7_0.a = v3_11;
                                                                v7_0.b = 0;
                                                                v7_0.j = 10;
                                                                if (com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow(v6_3, v7_0) != v2_3) {
                                                                    Object v4_29 = v3_11.getMsgs();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_29);
                                                                    Object v4_33 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v4_29.get(0)).getPics().size();
                                                                    int v3_35 = v3_11.getMsgs();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_35);
                                                                    Object v1_23 = kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) v3_35.get(0)).getType(), v1_12);
                                                                    v7_0.a = 0;
                                                                    v7_0.j = 11;
                                                                    v1_6 = com.yunke.helper.script.util.WeworkScriptUtil.a.h(0, v4_33, v1_23, v7_0);
                                                                    if (v1_6 != v2_3) {
                                                                        if (((Boolean) v1_6).booleanValue()) {
                                                                        } else {
                                                                            return "发送图片视频失败";
                                                                        }
                                                                    } else {
                                                                        return v2_3;
                                                                    }
                                                                } else {
                                                                    return v2_3;
                                                                }
                                                            }
                                                        } else {
                                                            Object v0_44 = v3_11.getMsgs();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_44);
                                                            Object v0_47 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_44.get(0)).getDesc();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_47, "entity.msgs!![0].desc");
                                                            v7_0.a = v3_11;
                                                            v7_0.b = 0;
                                                            v7_0.j = 9;
                                                            if (v4_7.k0(v0_47, v7_0) != v2_3) {
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    Object v0_58 = v3_11.getMessage();
                                                    v8_9 = 0;
                                                    v7_0.a = 0;
                                                    v7_0.b = 0;
                                                    v7_0.j = 8;
                                                    if (v4_7.k0(v0_58, v7_0) != v2_3) {
                                                    } else {
                                                        return v2_3;
                                                    }
                                                }
                                            } else {
                                                if (v6_15 == v5_7) {
                                                    v6_0 = v30_0;
                                                    long v8_33 = com.yunke.helper.script.Script.a;
                                                    com.yunke.util.j.c(v8_33.n(), "---inputMessage---7777");
                                                    if (v3_11.getMsgs() != null) {
                                                        int v9_20 = v3_11.getMsgs();
                                                        if ((v9_20 != 0) && (!v9_20.isEmpty())) {
                                                            long v8_34 = v8_33.n();
                                                            int v9_22 = v3_11.getMsgs();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_22);
                                                            int v9_23 = v9_22.size();
                                                            String v10_13 = new StringBuilder();
                                                            v10_13.append("---entity.msgs!!.size--");
                                                            v10_13.append(v9_23);
                                                            com.yunke.util.j.c(v8_34, v10_13.toString());
                                                            v9_1 = v3_11;
                                                            v10_1 = v4_7;
                                                            v3_0 = 0;
                                                            v4_0 = 0;
                                                            v5_3 = 0;
                                                            long v8_35 = v9_1.getMsgs();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_35);
                                                            if (v5_3 >= v8_35.size()) {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---9999");
                                                            } else {
                                                                long v8_37 = v9_1.getMsgs();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_37);
                                                                v8_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v8_37.get(v5_3));
                                                                Object v0_62 = v8_8.getType();
                                                                if (v0_62 == null) {
                                                                    v16_0 = v14_1;
                                                                    v42_1 = v15_2;
                                                                    v1_1 = v29;
                                                                    v28 = 1;
                                                                } else {
                                                                    switch (v0_62.hashCode()) {
                                                                        case 49:
                                                                            v16_0 = v14_1;
                                                                            v42_1 = v15_2;
                                                                            v1_1 = v29;
                                                                            v28 = 1;
                                                                            if (v0_62.equals("1")) {
                                                                                Object v0_3 = v8_8.getContent();
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "current.content");
                                                                                v7_0.a = v10_1;
                                                                                v7_0.b = v9_1;
                                                                                v7_0.c = 0;
                                                                                v7_0.d = v5_3;
                                                                                v7_0.e = v3_0;
                                                                                v7_0.f = v4_0;
                                                                                v7_0.j = 12;
                                                                                if (v10_1.k0(v0_3, v7_0) != v2_3) {
                                                                                    v5_3++;
                                                                                    Object v0_6 = com.yunke.helper.script.Script.a.n();
                                                                                    long v8_5 = new StringBuilder();
                                                                                    v8_5.append("+1后的位置--");
                                                                                    v8_5.append(v5_3);
                                                                                    com.yunke.util.j.c(v0_6, v8_5.toString());
                                                                                    v15_2 = v42_1;
                                                                                    v29 = v1_1;
                                                                                    v14_1 = v16_0;
                                                                                }
                                                                            }
                                                                        case 50:
                                                                            String v16_9 = v3_0;
                                                                            int v17_5 = v4_0;
                                                                            v1_1 = v29;
                                                                            v28 = 1;
                                                                            if (v0_62.equals(v1_1)) {
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v14_1);
                                                                                Object v0_101 = v9_1.getMsgs();
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_101);
                                                                                Object v0_102 = v10_1.u(v0_101, v5_3, v1_1);
                                                                                v7_0.a = v10_1;
                                                                                v7_0.b = v9_1;
                                                                                v7_0.c = 0;
                                                                                v7_0.d = v5_3;
                                                                                int v3_45 = v16_9;
                                                                                v7_0.e = v3_45;
                                                                                v4_0 = v17_5;
                                                                                v7_0.f = v4_0;
                                                                                v7_0.g = v0_102;
                                                                                v7_0.j = 13;
                                                                                v16_0 = v14_1;
                                                                                v42_2 = v15_2;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v2_3) {
                                                                                    v8_12 = v5_3;
                                                                                    v5_6 = v3_45;
                                                                                    v3_7 = v0_102;
                                                                                    v7_0.a = v10_1;
                                                                                    v7_0.b = v9_1;
                                                                                    v7_0.d = v8_12;
                                                                                    v7_0.e = v5_6;
                                                                                    v7_0.f = v4_0;
                                                                                    v7_0.g = v3_7;
                                                                                    v7_0.j = 14;
                                                                                    v0_28 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow(v6_0, v7_0);
                                                                                    if (v0_28 != v2_3) {
                                                                                        if (!((Boolean) v0_28).booleanValue()) {
                                                                                            java.util.List v18 = v5_6;
                                                                                            Object v0_108 = com.yunke.helper.script.Script.a;
                                                                                            long v14_3 = v0_108.n();
                                                                                            String v15_0 = new StringBuilder();
                                                                                            v15_0.append("count----");
                                                                                            v15_0.append(v3_7);
                                                                                            com.yunke.util.j.c(v14_3, v15_0.toString());
                                                                                            long v8_0 = (v8_12 + v3_7);
                                                                                            v3_0 = (v3_7 + v5_6);
                                                                                            Object v0_1 = v0_108.n();
                                                                                            String v5_1 = new StringBuilder();
                                                                                            v5_1.append("+count后的位置--");
                                                                                            v5_1.append(v8_0);
                                                                                            com.yunke.util.j.c(v0_1, v5_1.toString());
                                                                                            v15_2 = v42_2;
                                                                                            v29 = v1_1;
                                                                                            v5_3 = v8_0;
                                                                                        } else {
                                                                                            v7_0.a = v10_1;
                                                                                            v7_0.b = v9_1;
                                                                                            v7_0.d = v8_12;
                                                                                            v7_0.e = v5_6;
                                                                                            v7_0.f = v4_0;
                                                                                            v7_0.g = v3_7;
                                                                                            v7_0.j = 15;
                                                                                            int v19 = v3_7;
                                                                                            java.util.List v18_2 = v5_6;
                                                                                            com.yunke.helper.script.util.WeworkScriptUtil$s v21 = v7_0;
                                                                                            if (com.yunke.helper.script.util.WeworkScriptUtil.i(com.yunke.helper.script.util.WeworkScriptUtil.a, v18_2, v19, 0, v21, 4, 0) != v2_3) {
                                                                                                v5_6 = v18_2;
                                                                                                v3_7 = v19;
                                                                                                v7_0 = v21;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v42_1 = v15_2;
                                                                                v3_0 = v16_9;
                                                                                v4_0 = v17_5;
                                                                                v16_0 = v14_1;
                                                                            }
                                                                            break;
                                                                        case 51:
                                                                            v1_11 = 1;
                                                                            if (v0_62.equals(v15_2)) {
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v14_1);
                                                                                Object v0_89 = v9_1.getMsgs();
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_89);
                                                                                Object v0_90 = v10_1.u(v0_89, v5_3, v15_2);
                                                                                v7_0.a = v10_1;
                                                                                v7_0.b = v9_1;
                                                                                v7_0.c = 0;
                                                                                v7_0.d = v5_3;
                                                                                v7_0.e = v3_0;
                                                                                v7_0.f = v4_0;
                                                                                v7_0.g = v0_90;
                                                                                v7_0.j = 16;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v2_3) {
                                                                                    v3_6 = v0_90;
                                                                                    v8_11 = v5_3;
                                                                                    v5_5 = v3_0;
                                                                                    v4_4 = v4_0;
                                                                                    v7_0.a = v10_1;
                                                                                    v7_0.b = v9_1;
                                                                                    v7_0.d = v8_11;
                                                                                    v7_0.e = v5_5;
                                                                                    v7_0.f = v4_4;
                                                                                    v7_0.g = v3_6;
                                                                                    v7_0.j = 17;
                                                                                    v0_27 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow(v6_0, v7_0);
                                                                                    if (v0_27 != v2_3) {
                                                                                        if (!((Boolean) v0_27).booleanValue()) {
                                                                                            String v16_8 = v5_5;
                                                                                            Object v0_96 = com.yunke.helper.script.Script.a;
                                                                                            String v5_36 = v0_96.n();
                                                                                            Object v1_38 = new StringBuilder();
                                                                                            v1_38.append("count----");
                                                                                            v1_38.append(v3_6);
                                                                                            com.yunke.util.j.c(v5_36, v1_38.toString());
                                                                                            v5_3 = (v8_11 + v3_6);
                                                                                            v4_0 = (v4_4 + v3_6);
                                                                                            Object v0_97 = v0_96.n();
                                                                                            Object v1_41 = new StringBuilder();
                                                                                            v1_41.append("+count后的位置--");
                                                                                            v1_41.append(v5_3);
                                                                                            com.yunke.util.j.c(v0_97, v1_41.toString());
                                                                                            v3_0 = v16_8;
                                                                                        } else {
                                                                                            v7_0.a = v10_1;
                                                                                            v7_0.b = v9_1;
                                                                                            v7_0.d = v8_11;
                                                                                            v7_0.e = v5_5;
                                                                                            v7_0.f = v4_4;
                                                                                            v7_0.g = v3_6;
                                                                                            String v16_7 = v5_5;
                                                                                            v7_0.j = 18;
                                                                                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.h(v4_4, v3_6, v1_11, v7_0) != v2_3) {
                                                                                                v5_5 = v16_7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v16_0 = v14_1;
                                                                                v42_1 = v15_2;
                                                                                v1_1 = v29;
                                                                            }
                                                                            break;
                                                                        case 53:
                                                                            if (v0_62.equals("5")) {
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                                                                v7_0.a = v10_1;
                                                                                v7_0.b = v9_1;
                                                                                v7_0.c = v8_8;
                                                                                v7_0.d = v5_3;
                                                                                v7_0.e = v3_0;
                                                                                v7_0.f = v4_0;
                                                                                v7_0.j = 19;
                                                                                v1_6 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow("文件", v7_0);
                                                                                if (v1_6 != v2_3) {
                                                                                    v4_1 = v3_0;
                                                                                    v3_4 = v4_0;
                                                                                    if (!((Boolean) v1_6).booleanValue()) {
                                                                                        String v16_2 = v3_4;
                                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---点击文件失败---");
                                                                                        v3_0 = v4_1;
                                                                                        v4_0 = v16_2;
                                                                                        v5_3++;
                                                                                        Object v0_85 = com.yunke.helper.script.Script.a.n();
                                                                                        long v8_45 = new StringBuilder();
                                                                                        v8_45.append("+1后的位置--");
                                                                                        v8_45.append(v5_3);
                                                                                        com.yunke.util.j.c(v0_85, v8_45.toString());
                                                                                    } else {
                                                                                        v7_0.a = v10_1;
                                                                                        v7_0.b = v9_1;
                                                                                        v7_0.c = v8_8;
                                                                                        v7_0.d = v5_3;
                                                                                        v7_0.e = v4_1;
                                                                                        v7_0.f = v3_4;
                                                                                        v7_0.j = 20;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v2_3) {
                                                                                            v3_1 = v3_4;
                                                                                            Object v0_75 = com.yunke.rpa.api.By.a.q("TextView").n0("从本地文件选择");
                                                                                            v7_0.a = v10_1;
                                                                                            v7_0.b = v9_1;
                                                                                            v7_0.c = v8_8;
                                                                                            v7_0.d = v5_3;
                                                                                            v7_0.e = v4_1;
                                                                                            v7_0.f = v3_1;
                                                                                            v7_0.j = 21;
                                                                                            Object v1_35 = v3_1;
                                                                                            String v16_4 = v4_1;
                                                                                            Object v0_76 = v0_75.l0(2000, v7_0);
                                                                                            if (v0_76 != v2_3) {
                                                                                                v3_32 = v1_35;
                                                                                                v4_34 = v16_4;
                                                                                                v1_6 = v0_76;
                                                                                                java.util.List v30_2 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                                                                if (v30_2 == null) {
                                                                                                    Object v0 = 2000;
                                                                                                    long v8_40 = v8_8.getDesc();
                                                                                                    if (v8_40 == 0) {
                                                                                                        v8_40 = "";
                                                                                                    }
                                                                                                    String v31_1 = v8_40;
                                                                                                    v7_0.a = v10_1;
                                                                                                    v7_0.b = v9_1;
                                                                                                    v7_0.c = 0;
                                                                                                    v7_0.d = v5_3;
                                                                                                    v7_0.e = v4_34;
                                                                                                    v7_0.f = v3_32;
                                                                                                    v7_0.j = 24;
                                                                                                    com.yunke.helper.script.util.WeworkScriptUtil$s v36_1 = v7_0;
                                                                                                    if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v31_1, 0, 0, 0, 0, v36_1, 28, 0) != v2_3) {
                                                                                                        v8_27 = v10_1;
                                                                                                        v7_0 = v36_1;
                                                                                                        v10_10 = v5_3;
                                                                                                        v5_19 = v4_34;
                                                                                                        v4_26 = v9_1;
                                                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---8888");
                                                                                                        v7_0.a = v8_27;
                                                                                                        v7_0.b = v4_26;
                                                                                                        v7_0.d = v10_10;
                                                                                                        v7_0.e = v5_19;
                                                                                                        v7_0.f = v3_32;
                                                                                                        v7_0.j = 25;
                                                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v2_3) {
                                                                                                            v9_1 = v4_26;
                                                                                                            v4_0 = v3_32;
                                                                                                            v3_0 = v5_19;
                                                                                                            v5_3 = v10_10;
                                                                                                            v10_1 = v8_27;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    v7_0.a = v10_1;
                                                                                                    v7_0.b = v9_1;
                                                                                                    v7_0.c = v8_8;
                                                                                                    v7_0.d = v5_3;
                                                                                                    v7_0.e = v4_34;
                                                                                                    v7_0.f = v3_32;
                                                                                                    v7_0.j = 22;
                                                                                                    int v34_0 = v7_0;
                                                                                                    if (com.yunke.rpa.uni.UiObject.C(v30_2, 0, 1, 0, v34_0, 4, 0) != v2_3) {
                                                                                                        v7_0 = v34_0;
                                                                                                        v7_0.a = v10_1;
                                                                                                        v7_0.b = v9_1;
                                                                                                        v7_0.c = v8_8;
                                                                                                        v7_0.d = v5_3;
                                                                                                        v7_0.e = v4_34;
                                                                                                        v7_0.f = v3_32;
                                                                                                        v7_0.j = 23;
                                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v7_0) != v2_3) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        default:
                                                                    }
                                                                }
                                                                v5_3++;
                                                            }
                                                        }
                                                    }
                                                    return "聊天发送数据为空";
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---10101010----");
                                                    if (android.text.TextUtils.isEmpty(v3_11.getMessage())) {
                                                        v5_4 = 0;
                                                        if (v3_11.getMaterialCount() != 0) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                                            v7_0.a = v3_11;
                                                            v7_0.b = v5_4;
                                                            v7_0.j = 27;
                                                            if (com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow(v30_0, v7_0) != v2_3) {
                                                                int v6_2;
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---1212----");
                                                                Object v1_5 = v3_11.getMaterialCount();
                                                                if (v3_11.getMaterialType() != 3) {
                                                                    v6_2 = 0;
                                                                } else {
                                                                    v6_2 = 1;
                                                                }
                                                                v7_0.a = v5_4;
                                                                v7_0.j = 28;
                                                                v1_6 = com.yunke.helper.script.util.WeworkScriptUtil.a.h(0, v1_5, v6_2, v7_0);
                                                                if (v1_6 != v2_3) {
                                                                    if (((Boolean) v1_6).booleanValue()) {
                                                                        v8_9 = v5_4;
                                                                    } else {
                                                                        return "发送图片视频失败";
                                                                    }
                                                                } else {
                                                                    return v2_3;
                                                                }
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---1010101----");
                                                            com.yunke.rpa.api.By.a.f();
                                                        }
                                                    } else {
                                                        Object v0_12 = v3_11.getMessage();
                                                        v7_0.a = v3_11;
                                                        v5_4 = 0;
                                                        v7_0.b = 0;
                                                        v7_0.j = 26;
                                                        if (v4_7.k0(v0_12, v7_0) != v2_3) {
                                                        } else {
                                                            return v2_3;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            return v2_3;
                                        }
                                    } else {
                                        return v2_3;
                                    }
                                } else {
                                    return "未找到聊天输入框按钮";
                                }
                            } else {
                                return v2_3;
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---111---");
                            Object v1_17 = v1_16.u0();
                            if (v1_17 != null) {
                                Object v1_18 = v1_17.I(com.yunke.rpa.api.By.a.q("ImageView"));
                                if (v1_18 != null) {
                                    Object v1_20 = ((com.yunke.rpa.uni.UiObject) v1_18.get(0));
                                    if (v1_20 != null) {
                                        v7_0.a = v8_16;
                                        v7_0.b = v3_16;
                                        v7_0.j = 3;
                                        v29 = "2";
                                        v30_0 = "图片";
                                        v0_29 = 1500;
                                        if (com.yunke.rpa.uni.UiObject.C(v1_20, 0, 1, 0, v7_0, 4, 0) != v2_3) {
                                            v4_10 = v8_16;
                                            v7_0.a = v4_10;
                                            v7_0.b = v3_16;
                                            v7_0.j = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(v0_29, v7_0) != v2_3) {
                                            } else {
                                                return v2_3;
                                            }
                                        }
                                    }
                                }
                            }
                            v29 = "2";
                            v30_0 = "图片";
                            v0_29 = 1500;
                            v4_10 = v8_16;
                        }
                    } else {
                        return v2_3;
                    }
                } else {
                    return v2_3;
                }
            case 1:
                int v3_21 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                Object v4_16 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_13 = v3_21;
                v8_16 = v4_16;
                break;
            case 2:
                v3_16 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                Object v4_14 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v8_16 = v4_14;
                break;
            case 3:
                v3_16 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v4_10 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v30_0 = "图片";
                v0_29 = 1500;
                break;
            case 4:
                v3_16 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v4_10 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v30_0 = "图片";
                break;
            case 5:
                v3_16 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v4_10 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_8 = v1_6;
                v29 = "2";
                v30_0 = "图片";
                break;
            case 6:
                v3_11 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v4_7 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v30_0 = "图片";
                break;
            case 7:
                v3_11 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v4_7 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v30_0 = "图片";
                v5_7 = 7;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 9:
                v3_11 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = "3";
                v6_3 = "图片";
                break;
            case 10:
                v3_11 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = "3";
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 12:
                int v3_9 = v7_0.f;
                Object v4_5 = v7_0.e;
                v5_3 = v7_0.d;
                long v8_14 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                int v9_10 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v4_0 = v3_9;
                v3_0 = v4_5;
                v10_1 = v9_10;
                v16_0 = "发送图片视频内容...";
                v42_1 = "3";
                v1_1 = "2";
                v6_0 = "图片";
                v9_1 = v8_14;
                break;
            case 13:
                v3_7 = v7_0.g;
                v4_0 = v7_0.f;
                v5_6 = v7_0.e;
                v8_12 = v7_0.d;
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v16_0 = "发送图片视频内容...";
                v42_2 = "3";
                v1_1 = "2";
                v6_0 = "图片";
                long v24 = 2000;
                break;
            case 14:
                v3_7 = v7_0.g;
                v4_0 = v7_0.f;
                v5_6 = v7_0.e;
                v8_12 = v7_0.d;
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v0_28 = v1_6;
                v16_0 = "发送图片视频内容...";
                v42_2 = "3";
                v1_1 = "2";
                v6_0 = "图片";
                v24 = 2000;
                break;
            case 15:
                v3_7 = v7_0.g;
                v4_0 = v7_0.f;
                v5_6 = v7_0.e;
                v8_12 = v7_0.d;
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v16_0 = "发送图片视频内容...";
                v42_2 = "3";
                v1_1 = "2";
                v6_0 = "图片";
                v24 = 2000;
                break;
            case 16:
                v3_6 = v7_0.g;
                v4_4 = v7_0.f;
                v5_5 = v7_0.e;
                v8_11 = v7_0.d;
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_11 = 1;
                v29 = "2";
                v6_0 = "图片";
                break;
            case 17:
                v3_6 = v7_0.g;
                v4_4 = v7_0.f;
                v5_5 = v7_0.e;
                v8_11 = v7_0.d;
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v0_27 = v1_6;
                v1_11 = 1;
                v29 = "2";
                v6_0 = "图片";
                break;
            case 18:
                v3_6 = v7_0.g;
                v4_4 = v7_0.f;
                v5_5 = v7_0.e;
                v8_11 = v7_0.d;
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 19:
                v3_4 = v7_0.f;
                v4_1 = v7_0.e;
                v5_3 = v7_0.d;
                v8_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_0.c);
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 20:
                v3_1 = v7_0.f;
                v4_1 = v7_0.e;
                v5_3 = v7_0.d;
                v8_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_0.c);
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 21:
                v3_32 = v7_0.f;
                v4_34 = v7_0.e;
                v5_3 = v7_0.d;
                v8_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_0.c);
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 22:
                v3_32 = v7_0.f;
                v4_34 = v7_0.e;
                v5_3 = v7_0.d;
                v8_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_0.c);
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 23:
                v3_32 = v7_0.f;
                v4_34 = v7_0.e;
                v5_3 = v7_0.d;
                v8_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_0.c);
                v9_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v10_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 24:
                v3_32 = v7_0.f;
                Object v4_27 = v7_0.e;
                String v5_30 = v7_0.d;
                long v8_31 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                int v9_17 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v10_10 = v5_30;
                v29 = "2";
                v6_0 = "图片";
                v5_19 = v4_27;
                v4_26 = v8_31;
                v8_27 = v9_17;
                break;
            case 25:
                v3_32 = v7_0.f;
                v5_19 = v7_0.e;
                v10_10 = v7_0.d;
                v4_26 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.b);
                v8_27 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v29 = "2";
                v6_0 = "图片";
                break;
            case 26:
                v3_11 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v30_0 = "图片";
                break;
            case 27:
                v3_11 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_4 = 0;
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_4 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v8_9;
    }

    public final boolean P()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        if (com.yunke.rpa.uni.BySelector.Q(v0_0.q("Button").n0("微信登录"), 0, 1, 0) == null) {
            if (com.yunke.rpa.uni.BySelector.Q(v0_0.q("Button").n0("手机号登录"), 0, 1, 0) == null) {
                if (com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("手机号登录"), 0, 1, 0) == null) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object Q(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.util.WeworkScriptUtil$t)) {
            v0_3 = new com.yunke.helper.script.util.WeworkScriptUtil$t(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WeworkScriptUtil$t) p14);
            com.yunke.rpa.uni.BySelector v1_4 = ((com.yunke.helper.script.util.WeworkScriptUtil$t) p14).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$t) p14).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$t v4 = v0_3;
        Boolean v14_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.rpa.uni.BySelector v1_3 = com.yunke.rpa.api.By.a.q("Button").n0("微信登录");
            v4.c = 1;
            v14_1 = com.yunke.rpa.uni.BySelector.m0(v1_3, 0, v4, 1, 0);
            if (v14_1 != v0_1) {
                if (((com.yunke.rpa.uni.UiObject) v14_1) == null) {
                    com.yunke.rpa.uni.BySelector v1_5 = com.yunke.rpa.api.By.a.q("Button").n0("手机号登录");
                    v4.c = 2;
                    v14_1 = com.yunke.rpa.uni.BySelector.m0(v1_5, 0, v4, 1, 0);
                    if (v14_1 != v0_1) {
                        if (((com.yunke.rpa.uni.UiObject) v14_1) == null) {
                            com.yunke.rpa.uni.BySelector v1_7 = com.yunke.rpa.api.By.a.q("TextView").n0("手机号登录");
                            v4.c = 3;
                            v14_1 = com.yunke.rpa.uni.BySelector.m0(v1_7, 0, v4, 1, 0);
                            if (v14_1 == v0_1) {
                                return v0_1;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    }
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v14_1) == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final boolean T(Integer p9)
    {
        if (!this.m0()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回企业微信首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!this.m0()) {
                        if ((v3_0 == 8) || (v3_0 == 13)) {
                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                            if ((p9 != null) && (p9.intValue() == 0)) {
                                com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
                                com.yunke.rpa.api.By.a.P0(2000);
                                this.l();
                            }
                            com.yunke.rpa.api.By.a.P0(1500);
                        } else {
                            com.yunke.util.LogUtils.a.c("---开始返回首页---");
                            this.e();
                            com.yunke.rpa.api.By.a.P0(2000);
                        }
                        v3_0++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
        }
    }

    public final Object V(Integer p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.util.WeworkScriptUtil v2_0;
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WeworkScriptUtil$v)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$v(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$v) p18);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$v) p18).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$v) p18).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Boolean v13_1;
        com.yunke.helper.script.util.WeworkScriptUtil v14_0;
        int v4_2;
        Boolean v0_10;
        Boolean v0_6 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.f;
        long v5_1 = 2000;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_6);
            if (!v2_0.m0()) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回企业微信首页，请勿操作");
                v0_10 = p17;
                v14_0 = v2_0;
                v4_2 = 0;
                if (v4_2 > 15) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    if (!com.yunke.helper.script.Script.a.h()) {
                        if (!v14_0.m0()) {
                            if ((v4_2 == 8) || (v4_2 == 13)) {
                                com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                                if ((v0_10 != null) && (v0_10.intValue() == 0)) {
                                    v13_1 = v0_10;
                                    v1_1.a = v14_0;
                                    v1_1.b = v13_1;
                                    v1_1.c = v4_2;
                                    v1_1.f = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) == v3_0) {
                                    }
                                } else {
                                    com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
                                    v1_1.a = v14_0;
                                    v1_1.b = v0_10;
                                    v1_1.c = v4_2;
                                    v1_1.f = 1;
                                    if (kotlinx.coroutines.DelayKt.delay(v5_1, v1_1) != v3_0) {
                                        v13_1 = v0_10;
                                        v14_0.l();
                                    }
                                }
                            } else {
                                com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                v1_1.a = v14_0;
                                v1_1.b = v0_10;
                                v1_1.c = v4_2;
                                v1_1.f = 3;
                                if (v14_0.f(v1_1) != v3_0) {
                                    v13_1 = v0_10;
                                    v1_1.a = v14_0;
                                    v1_1.b = v13_1;
                                    v1_1.c = v4_2;
                                    v1_1.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(v5_1, v1_1) == v3_0) {
                                    }
                                }
                            }
                        } else {
                            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            } else {
                com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_1.c;
                v13_1 = ((Integer) v1_1.b);
                v14_0 = ((com.yunke.helper.script.util.WeworkScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
            } else {
                if (v4_0 != 2) {
                    if (v4_0 == 3) {
                        v4_2 = v1_1.c;
                        v13_1 = ((Integer) v1_1.b);
                        v14_0 = ((com.yunke.helper.script.util.WeworkScriptUtil) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_6);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
                v4_2 = v1_1.c;
                v13_1 = ((Integer) v1_1.b);
                v14_0 = ((com.yunke.helper.script.util.WeworkScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_10 = v13_1;
                v4_2++;
                v5_1 = 2000;
            }
        }
        return v3_0;
    }

    public final Object X(Integer p18, com.yunke.repository.db.table.AppInstanceModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.util.WeworkScriptUtil$w)) {
            v2_1 = new com.yunke.helper.script.util.WeworkScriptUtil$w(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$w) p20);
            Object v3_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$w) p20).g;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$w) p20).g = (v3_2 - -2147483648);
            }
        }
        int v4_3;
        Boolean v12_1;
        int v11_4;
        com.yunke.helper.script.util.WeworkScriptUtil v13_6;
        int v4_0;
        int v11_5;
        int v1_22;
        int v11_15;
        Boolean v12_0;
        int v1_2 = v2_1.e;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v2_1.a = this;
                v1_22 = p18;
                v2_1.b = p18;
                v4_3 = p19;
                v2_1.c = p19;
                v2_1.g = 1;
                v11_15 = this.n0(v2_1);
                if (v11_15 != v3_1) {
                    v12_0 = this;
                    if (!((Boolean) v11_15).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回企业微信首页，请勿操作");
                        v11_4 = 0;
                        if (v11_4 > 15) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                v2_1.a = v12_0;
                                v2_1.b = v1_22;
                                v2_1.c = v4_3;
                                v2_1.d = v11_4;
                                v2_1.g = 2;
                                com.yunke.helper.script.util.WeworkScriptUtil v13_5 = v12_0.n0(v2_1);
                                if (v13_5 != v3_1) {
                                    v12_1 = v1_22;
                                    v1_2 = v13_5;
                                    v13_6 = v12_0;
                                    v11_5 = v4_3;
                                    v4_0 = v11_4;
                                    if (!((Boolean) v1_2).booleanValue()) {
                                        if ((v4_0 == 8) || (v4_0 == 13)) {
                                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                                            if (((v12_1 == null) || (v12_1.intValue() != 0)) && (v11_5 == 0)) {
                                                v2_1.a = v13_6;
                                                v2_1.b = v12_1;
                                                v2_1.c = v11_5;
                                                v2_1.d = v4_0;
                                                v2_1.g = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                    v1_22 = v12_1;
                                                    v12_0 = v13_6;
                                                    v11_4 = (v4_0 + 1);
                                                    v4_3 = v11_5;
                                                } else {
                                                }
                                            } else {
                                                int v1_8;
                                                if (v11_5 == 0) {
                                                    if (v12_1 == null) {
                                                        v1_8 = 0;
                                                    } else {
                                                        v1_8 = v12_1.intValue();
                                                    }
                                                } else {
                                                    v1_8 = v11_5.getIndex();
                                                }
                                                v2_1.a = v13_6;
                                                v2_1.b = v12_1;
                                                v2_1.c = v11_5;
                                                v2_1.d = v4_0;
                                                v2_1.g = 3;
                                                if (v13_6.R(v1_8, v2_1) != v3_1) {
                                                    v2_1.a = v13_6;
                                                    v2_1.b = v12_1;
                                                    v2_1.c = v11_5;
                                                    v2_1.d = v4_0;
                                                    v2_1.g = 4;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                        v2_1.a = v13_6;
                                                        v2_1.b = v12_1;
                                                        v2_1.c = v11_5;
                                                        v2_1.d = v4_0;
                                                        v2_1.g = 5;
                                                        if (v13_6.n(v2_1) != v3_1) {
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                            v2_1.a = v13_6;
                                            v2_1.b = v12_1;
                                            v2_1.c = v11_5;
                                            v2_1.d = v4_0;
                                            v2_1.g = 7;
                                            if (v13_6.m(v2_1) != v3_1) {
                                                v2_1.a = v13_6;
                                                v2_1.b = v12_1;
                                                v2_1.c = v11_5;
                                                v2_1.d = v4_0;
                                                v2_1.g = 8;
                                                if (v13_6.f(v2_1) != v3_1) {
                                                    v2_1.a = v13_6;
                                                    v2_1.b = v12_1;
                                                    v2_1.c = v11_5;
                                                    v2_1.d = v4_0;
                                                    v2_1.g = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                v4_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                int v11_14 = ((Integer) v2_1.b);
                v12_0 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_15 = v1_2;
                v1_22 = v11_14;
                break;
            case 2:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
            case 9:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v4_0 = v2_1.d;
                v11_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_1 = ((Integer) v2_1.b);
                v13_6 = ((com.yunke.helper.script.util.WeworkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final boolean Z(com.yunke.repository.db.table.AppInstanceModel p3)
    {
        if (!p3) {
            com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
        }
        com.yunke.rpa.api.By.a.P0(2000);
        this.l();
        return com.yunke.helper.script.util.WeworkScriptUtil.U(this, 0, 1, 0);
    }

    public final Object b0(com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.util.WeworkScriptUtil$x)) {
            v0_3 = new com.yunke.helper.script.util.WeworkScriptUtil$x(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WeworkScriptUtil$x) p11);
            com.yunke.helper.script.util.WeworkScriptUtil v1_4 = ((com.yunke.helper.script.util.WeworkScriptUtil$x) p11).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$x) p11).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil v1_2;
        com.yunke.helper.script.util.WeworkScriptUtil$x v4 = v0_3;
        String v11_1 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WeworkScriptUtil v1_1 = v4.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10 == null) {
                v4.a = this;
                v4.b = p10;
                v4.e = 1;
                if (com.yunke.helper.script.util.WeworkScriptUtil.S(this, 0, v4, 1, 0) == v0_1) {
                    return v0_1;
                }
            }
            v1_2 = this;
            v4.a = v1_2;
            v4.b = p10;
            v4.e = 2;
            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                v4.a = v1_2;
                v4.b = p10;
                v4.e = 3;
                if (v1_2.n(v4) != v0_1) {
                    v4.a = 0;
                    v4.b = 0;
                    v4.e = 4;
                    Object v10_4 = com.yunke.helper.script.util.WeworkScriptUtil.Y(v1_2, 0, p10, v4, 1, 0);
                    if (v10_4 != v0_1) {
                        return v10_4;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v4.b);
                v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 == 2) {
                    p10 = ((com.yunke.repository.db.table.AppInstanceModel) v4.b);
                    v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 == 3) {
                        p10 = ((com.yunke.repository.db.table.AppInstanceModel) v4.b);
                        v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                            return v11_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final Object c(String p24, java.util.List p25, String p26, kotlin.coroutines.Continuation p27)
    {
        String v2_1;
        if (!(p27 instanceof com.yunke.helper.script.util.WeworkScriptUtil$a)) {
            v2_1 = new com.yunke.helper.script.util.WeworkScriptUtil$a(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$a) p27);
            int v3_36 = ((com.yunke.helper.script.util.WeworkScriptUtil$a) p27).f;
            if ((v3_36 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$a) p27).f = (v3_36 - -2147483648);
            }
        }
        long v7_0 = v2_1;
        int v3_1;
        int v6_2;
        int v3_22;
        int v10_5;
        String v1_1;
        com.yunke.rpa.uni.UiObject v11_0;
        String v1_2;
        int v3_24;
        Object v4_1;
        int v12_1;
        com.yunke.rpa.uni.UiObject v8_9;
        Object v4_22;
        int v3_28;
        Object v4_6;
        Object v4_25;
        int v6_11;
        int v3_15;
        int v9_2;
        Object v4_13;
        com.yunke.rpa.uni.UiObject v8_2;
        int v3_19;
        String v1_4 = v7_0.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                String v1_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                v1_3.a().f("准备添加好友");
                if (p24.length() <= 0) {
                    v1_2 = p25;
                    v3_1 = p26;
                    v8_2 = this;
                    if (v1_2.isEmpty()) {
                        v6_2 = v7_0;
                        v1_1 = 0;
                        Object v4_12 = com.yunke.rpa.api.By.a.R0("添加为联系人").m("android.widget.TextView");
                        v6_2.a = v8_2;
                        v6_2.b = v3_1;
                        v6_2.c = v1_1;
                        v6_2.f = 8;
                        v4_13 = v4_12.l0(2000, v6_2);
                        if (v4_13 != v2_2) {
                            int v10_4 = v3_1;
                            com.yunke.rpa.uni.UiObject v11_1 = v8_2;
                            int v3_17 = ((com.yunke.rpa.uni.UiObject) v4_13);
                            if (v3_17 == 0) {
                                v12_1 = 1;
                            } else {
                                v6_2.a = v11_1;
                                v6_2.b = v10_4;
                                v6_2.f = 9;
                                long v7_2 = v6_2;
                                v12_1 = 1;
                                v6_2 = v7_2;
                                if (com.yunke.rpa.uni.UiObject.C(v3_17, 0, 1, 0, v7_2, 5, 0) == v2_2) {
                                }
                            }
                            v3_19 = v10_4;
                            v8_9 = v11_1;
                            if (v3_19.length() <= 0) {
                                v9_2 = 3000;
                                int v3_27 = com.yunke.rpa.api.By.a.R0("发送添加邀请").w0(v12_1);
                                v6_2.a = v8_9;
                                v6_2.b = v1_1;
                                v6_2.f = 13;
                                v3_28 = v3_27.l0(v9_2, v6_2);
                                if (v3_28 != v2_2) {
                                    v10_5 = v8_9;
                                    int v3_30 = ((com.yunke.rpa.uni.UiObject) v3_28);
                                    if (v3_30 == 0) {
                                        v4_25 = v1_1;
                                        v3_15 = v10_5;
                                        if (v4_25 != null) {
                                            Object v4_30 = com.yunke.rpa.api.By.a.R0("设置备注和描述").w0(v12_1);
                                            v6_2.a = v3_15;
                                            v6_2.f = 15;
                                            if (v4_30.l0(8000, v6_2) != v2_2) {
                                                v6_2.a = v1_1;
                                                v6_2.f = 16;
                                                if (com.yunke.helper.script.util.WeworkScriptUtil.c0(v3_15, v1_1, v6_2, v12_1, v1_1) != v2_2) {
                                                    return "";
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "未找到发送添加邀请";
                                        }
                                    } else {
                                        v6_2.a = v10_5;
                                        v6_2.f = 14;
                                        long v7_3 = v6_2;
                                        v6_2 = v7_3;
                                        if (com.yunke.rpa.uni.UiObject.C(v3_30, 0, 1, 0, v7_3, 5, 0) != v2_2) {
                                            v3_15 = v10_5;
                                            v4_25 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置验证消息内容");
                                Object v4_21 = com.yunke.rpa.api.By.a.q("EditText").w0(v12_1);
                                v6_2.a = v8_9;
                                v6_2.b = v3_19;
                                v6_2.f = 10;
                                v9_2 = 3000;
                                v4_22 = v4_21.l0(3000, v6_2);
                                if (v4_22 != v2_2) {
                                    Object v16_3 = ((com.yunke.rpa.uni.UiObject) v4_22);
                                    if (v16_3 == null) {
                                        return "未找到验证消息输入框";
                                    } else {
                                        com.yunke.rpa.uni.UiObject.M0(v16_3, v3_19, 0, 1, 2, 0);
                                        v6_2.a = v8_9;
                                        v6_2.b = v1_1;
                                        v6_2.f = 11;
                                        v3_22 = 800;
                                        if (kotlinx.coroutines.DelayKt.delay(800, v6_2) != v2_2) {
                                            com.yunke.rpa.api.By.a.f();
                                            v6_2.a = v8_9;
                                            v6_2.f = 12;
                                            if (kotlinx.coroutines.DelayKt.delay(v3_22, v6_2) != v2_2) {
                                                v3_24 = v8_9;
                                                v8_9 = v3_24;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置标签");
                        int v6_22 = com.yunke.rpa.api.By.a.R0("设置标签").w0(1);
                        v7_0.a = v8_2;
                        v7_0.b = v1_2;
                        v7_0.c = v3_1;
                        v7_0.f = 3;
                        int v6_23 = v6_22.l0(3000, v7_0);
                        if (v6_23 != v2_2) {
                            v11_0 = v1_2;
                            v1_4 = v6_23;
                            int v10_3 = v3_1;
                            int v3_11 = v8_2;
                            String v1_6 = ((com.yunke.rpa.uni.UiObject) v1_4);
                            if (v1_6 == null) {
                                v6_2 = v7_0;
                                v1_1 = 0;
                                v4_1 = 0;
                                v3_1 = v10_3;
                                v8_2 = v3_11;
                                if (v4_1 != null) {
                                    v6_2.a = v8_2;
                                    v6_2.b = v11_0;
                                    v6_2.c = v3_1;
                                    v6_2.f = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6_2) != v2_2) {
                                        v6_2.a = v8_2;
                                        v6_2.b = v3_1;
                                        v6_2.c = v1_1;
                                        v6_2.f = 6;
                                        v4_6 = com.yunke.helper.script.jiKe.JiKeWeWorkScript.a.c(v11_0, v6_2);
                                        if (v4_6 != v2_2) {
                                            Object v4_7 = ((String) v4_6);
                                            if (v4_7 == null) {
                                                v6_2.a = v8_2;
                                                v6_2.b = v3_1;
                                                v6_2.f = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(1300, v6_2) != v2_2) {
                                                } else {
                                                }
                                            } else {
                                                return v4_7;
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "未找到设置标签";
                                }
                            } else {
                                v7_0.a = v3_11;
                                v7_0.b = v11_0;
                                v7_0.c = v10_3;
                                v7_0.f = 4;
                                v6_2 = v7_0;
                                v1_1 = 0;
                                if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v6_2, 3, 0) != v2_2) {
                                    v3_1 = v10_3;
                                    v8_2 = v3_11;
                                    v4_1 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                    v1_3.a().f("准备设置备注信息");
                    v7_0.a = this;
                    v1_2 = p25;
                    v7_0.b = p25;
                    v3_1 = p26;
                    v7_0.c = p26;
                    v7_0.f = 1;
                    v6_11 = this.d(p24, v7_0);
                    if (v6_11 != v2_2) {
                        v8_2 = this;
                        int v6_14 = ((String) v6_11);
                        if (v6_14 == 0) {
                            v7_0.a = v8_2;
                            v7_0.b = v1_2;
                            v7_0.c = v3_1;
                            v7_0.f = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1300, v7_0) != v2_2) {
                            } else {
                            }
                        } else {
                            return v6_14;
                        }
                    } else {
                    }
                }
            case 1:
                v3_1 = ((String) v7_0.c);
                int v6_10 = ((java.util.List) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_11 = v1_4;
                v1_2 = v6_10;
                break;
            case 2:
                v3_1 = ((String) v7_0.c);
                int v6_8 = ((java.util.List) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_2 = v6_8;
                break;
            case 3:
                v3_1 = ((String) v7_0.c);
                int v6_6 = ((java.util.List) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = v6_6;
                break;
            case 4:
                v3_1 = ((String) v7_0.c);
                int v6_4 = ((java.util.List) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = v6_4;
                v6_2 = v7_0;
                v1_1 = 0;
                break;
            case 5:
                v3_1 = ((String) v7_0.c);
                com.yunke.rpa.uni.UiObject v8_1 = ((java.util.List) v7_0.b);
                int v6_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = v8_1;
                v1_1 = 0;
                v8_2 = v6_1;
                v6_2 = v7_0;
                break;
            case 6:
                v3_1 = ((String) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_6 = v1_4;
                v6_2 = v7_0;
                v1_1 = 0;
                break;
            case 7:
                v3_1 = ((String) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v3_1 = ((String) v7_0.b);
                v8_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_13 = v1_4;
                v6_2 = v7_0;
                v1_1 = 0;
                break;
            case 9:
                v3_19 = ((String) v7_0.b);
                v8_9 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_2 = v7_0;
                v12_1 = 1;
                v1_1 = 0;
                break;
            case 10:
                v3_19 = ((String) v7_0.b);
                v8_9 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_2 = v7_0;
                v12_1 = 1;
                v9_2 = 3000;
                v4_22 = v1_4;
                v1_1 = 0;
                break;
            case 11:
                int v3_35 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v8_9 = v3_35;
                v6_2 = v7_0;
                v12_1 = 1;
                v1_1 = 0;
                v9_2 = 3000;
                v3_22 = 800;
                break;
            case 12:
                v3_24 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_2 = v7_0;
                v12_1 = 1;
                v1_1 = 0;
                v9_2 = 3000;
                break;
            case 13:
                int v3_31 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10_5 = v3_31;
                v6_2 = v7_0;
                v12_1 = 1;
                v3_28 = v1_4;
                v1_1 = 0;
                break;
            case 14:
                v3_15 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_2 = v7_0;
                v12_1 = 1;
                v1_1 = 0;
                break;
            case 15:
                v3_15 = ((com.yunke.helper.script.util.WeworkScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_2 = v7_0;
                v12_1 = 1;
                v1_1 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object d(String p24, kotlin.coroutines.Continuation p25)
    {
        String v1_1;
        if (!(p25 instanceof com.yunke.helper.script.util.WeworkScriptUtil$b)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$b(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$b) p25);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$b) p25).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$b) p25).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$b v7 = v1_1;
        boolean v0_21;
        String v3_10;
        boolean v0_10;
        String v3_6;
        boolean v0_9 = v7.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v15 = 1;
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_9);
                boolean v0_19 = com.yunke.rpa.api.By.a.R0("设置备注和描述").w0(1);
                v3_10 = p24;
                v7.a = p24;
                v7.d = 1;
                v0_9 = v0_19.l0(2000, v7);
                if (v0_9 != v1_3) {
                    boolean v0_20 = v3_10;
                    String v3_13 = ((com.yunke.rpa.uni.UiObject) v0_9);
                    if (v3_13 == null) {
                        v3_6 = v0_20;
                        v0_21 = 0;
                        if (v0_21) {
                            v7.a = v3_6;
                            v7.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_3) {
                                boolean v0_26 = com.yunke.rpa.api.By.a.R0("备注名").w0(1);
                                v7.a = v3_6;
                                v7.d = 4;
                                if (v0_26.l0(2000, v7) != v1_3) {
                                    Object v17 = v3_6;
                                    boolean v0_1 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("EditText").w0(v15), 0, v15, 0);
                                    if (v0_1) {
                                        com.yunke.rpa.uni.UiObject v16_1 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v0_1));
                                        if (v16_1 != null) {
                                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.M0(v16_1, v17, 0, 1, 2, 0));
                                        }
                                    }
                                    v7.a = 0;
                                    v7.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_3) {
                                        boolean v0_8 = com.yunke.rpa.api.By.a.R0("保存").w0(1);
                                        v7.d = 6;
                                        v0_9 = v0_8.l0(2000, v7);
                                        if (v0_9 != v1_3) {
                                            String v3_3 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                            if (v3_3 == null) {
                                                v0_10 = 0;
                                            } else {
                                                v7.d = 7;
                                                if (com.yunke.rpa.uni.UiObject.C(v3_3, 0, 1, 0, v7, 5, 0) != v1_3) {
                                                    v0_10 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v1_3;
                                                }
                                            }
                                        } else {
                                            return v1_3;
                                        }
                                    } else {
                                        return v1_3;
                                    }
                                } else {
                                    return v1_3;
                                }
                            } else {
                                return v1_3;
                            }
                        } else {
                            return "未找到设置备注和描述";
                        }
                    } else {
                        v7.a = v0_20;
                        v7.d = 2;
                        if (com.yunke.rpa.uni.UiObject.C(v3_13, 0, 1, 0, v7, 5, 0) != v1_3) {
                            v3_6 = v0_20;
                            v0_21 = kotlin.Unit.INSTANCE;
                        } else {
                            return v1_3;
                        }
                    }
                } else {
                    return v1_3;
                }
            case 1:
                v3_10 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 2:
                v3_6 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 3:
                v3_6 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 4:
                v3_6 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v0_10) {
            return 0;
        } else {
            return "未找到保存按钮";
        }
    }

    public final void e()
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        if (!v1_1.g(0, 1)) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v4_3 = v1_1.q("android.widget.Button").n0("不保留").P(20);
            if (v4_3 == null) {
                v0_0.c("尝试返回 ... 3333");
                v4_3 = v1_1.q("android.widget.Button").n0("取消").P(20);
            }
            if (v4_3 != null) {
                v4_3.r0(0, 1);
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.BySelector v0_5 = v1_1.q("android.widget.Button").n0("取消").P(20);
            if (v0_5 != null) {
                v0_5.r0(0, 1);
                return;
            }
        }
        return;
    }

    public final boolean e0(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "message");
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        long v1_4 = v0_1.q("EditText").P(100);
        if (v1_4 != 0) {
            v1_4.r0(0, 1);
            v0_1.P0(1500);
            v1_4.L0(p7, 0, 1);
            v0_1.P0(2000);
            com.yunke.rpa.uni.UiObject v7_3 = com.yunke.rpa.uni.BySelector.Q(v0_1.R0("发送添加邀请"), 0, 1, 0);
            if (v7_3 == null) {
                v7_3 = com.yunke.rpa.uni.BySelector.Q(v0_1.R0("发送申请"), 0, 1, 0);
            }
            if (v7_3 != null) {
                v7_3.r0(0, 1);
                v0_1.P0(1000);
                return 1;
            }
        }
        return 0;
    }

    public final Object f(kotlin.coroutines.Continuation p15)
    {
        String v0_2;
        if (!(p15 instanceof com.yunke.helper.script.util.WeworkScriptUtil$c)) {
            v0_2 = new com.yunke.helper.script.util.WeworkScriptUtil$c(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$c) p15);
            Object v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$c) p15).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$c) p15).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v15_11;
        kotlin.Unit v15_2 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_2);
            kotlin.Unit v15_3 = com.yunke.util.LogUtils.a;
            v15_3.c("尝试返回 ... ");
            String v2_2 = com.yunke.rpa.api.By.a;
            if (!v2_2.g(0, 1)) {
                v15_3.c("尝试返回 ... 2222");
                kotlin.Unit v15_5 = v2_2.q("android.widget.Button").n0("不保留");
                v0_2.c = 3;
                v15_2 = v15_5.l0(20, v0_2);
                if (v15_2 != v1_1) {
                    v15_11 = ((com.yunke.rpa.uni.UiObject) v15_2);
                    if (v15_11 != null) {
                        if (v15_11 == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v0_2.c = 5;
                            if (v15_11.z(0, 1, v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("尝试返回 ... 3333");
                        kotlin.Unit v15_15 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("取消");
                        v0_2.c = 4;
                        v15_2 = v15_15.l0(20, v0_2);
                        if (v15_2 != v1_1) {
                            v15_11 = ((com.yunke.rpa.uni.UiObject) v15_2);
                        }
                    }
                }
            } else {
                v15_3.c("尝试返回 ... 1111");
                kotlin.Unit v15_7 = v2_2.q("android.widget.Button").n0("取消");
                v0_2.c = 1;
                v15_2 = v15_7.l0(20, v0_2);
                if (v15_2 != v1_1) {
                    kotlin.Unit v15_8 = ((com.yunke.rpa.uni.UiObject) v15_2);
                    if (v15_8 == null) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        v0_2.c = 2;
                        if (v15_8.z(0, 1, v0_2) != v1_1) {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v15_2);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v15_2);
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_2);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_2);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_2);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object f0(com.yunke.rpa.uni.UiObject p5, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v5_1 = p5.l();
        com.yunke.helper.accessibility.n.k1(v5_1.centerX(), (v5_1.bottom - 100), 200, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
        kotlin.Unit v5_2 = kotlinx.coroutines.DelayKt.delay(2000, p6);
        if (v5_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v5_2;
        }
    }

    public final Object g0(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.util.WeworkScriptUtil$a0)) {
            v0_3 = new com.yunke.helper.script.util.WeworkScriptUtil$a0(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WeworkScriptUtil$a0) p14);
            Object v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$a0) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$a0) p14).d = (v1_2 - -2147483648);
            }
        }
        Object v14_10;
        String v2_2;
        Object v14_6 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_3.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_6);
            com.yunke.util.LogUtils.a.c("---scrollRvTop----");
            Object v14_8 = com.yunke.rpa.api.By.a;
            v14_8.F0();
            Object v14_9 = v14_8.q("androidx.recyclerview.widget.RecyclerView");
            v0_3.a = this;
            v0_3.d = 1;
            v14_6 = v14_9.l0(200, v0_3);
            if (v14_6 != v1_1) {
                v2_2 = this;
                v14_10 = ((com.yunke.rpa.uni.UiObject) v14_6);
                if (v14_10 != null) {
                    String v5_0 = v14_10.R();
                    String v6_2 = new StringBuilder();
                    v6_2.append("---id--");
                    v6_2.append(v5_0);
                    com.yunke.util.LogUtils.a.c(v6_2.toString());
                    if ((v14_10 == null) || (!v14_10.A0(0, 1))) {
                        com.yunke.util.LogUtils.a.c("当前已经到顶部");
                        v0_3.a = 0;
                        v0_3.d = 5;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                            return v1_1;
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("滑动---scrollRvTop----");
                        v0_3.a = v2_2;
                        v0_3.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                            v0_3.a = 0;
                            v0_3.d = 4;
                            if (v2_2.g0(v0_3) != v1_1) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                } else {
                    com.yunke.util.LogUtils.a.c("---scrollRvTop----1111");
                    Object v14_13 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                    v0_3.a = v2_2;
                    v0_3.d = 2;
                    v14_6 = v14_13.l0(200, v0_3);
                    if (v14_6 != v1_1) {
                        v14_10 = ((com.yunke.rpa.uni.UiObject) v14_6);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
            } else {
                if (v2_0 == 2) {
                    v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v14_6);
                } else {
                    if (v2_0 == 3) {
                        v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil) v0_3.a);
                        kotlin.ResultKt.throwOnFailure(v14_6);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v14_6);
                            return kotlin.Unit.INSTANCE;
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_6);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object h(int p18, int p19, boolean p20, kotlin.coroutines.Continuation p21)
    {
        Object v4_1;
        String v1_0 = p18;
        Object v2_1 = p20;
        if (!(p21 instanceof com.yunke.helper.script.util.WeworkScriptUtil$g)) {
            v4_1 = new com.yunke.helper.script.util.WeworkScriptUtil$g(this, p21);
        } else {
            v4_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$g) p21);
            kotlin.jvm.internal.Ref$IntRef v5_18 = ((com.yunke.helper.script.util.WeworkScriptUtil$g) p21).g;
            if ((v5_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$g) p21).g = (v5_18 - -2147483648);
            }
        }
        kotlin.jvm.internal.Ref$IntRef v5_1;
        kotlin.jvm.internal.Ref$IntRef v15_1;
        kotlin.jvm.internal.Ref$IntRef v5_7;
        Object v2_4;
        int v6_1;
        String v1_6;
        com.yunke.helper.script.util.WeworkScriptUtil$g v9 = v4_1;
        Object v3_7 = v9.e;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.internal.Ref$IntRef v5_10 = v9.g;
        if (v5_10 == null) {
            kotlin.ResultKt.throwOnFailure(v3_7);
            Object v3_10 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.c(v3_10.n(), "====choosePhoto====");
            v15_1 = new kotlin.jvm.internal.Ref$IntRef();
            v15_1.element = p19;
            kotlin.jvm.internal.Ref$IntRef v5_13 = com.yunke.rpa.api.By.a;
            int v6_8 = com.yunke.rpa.uni.BySelector.G(v5_13.q("TextView").n0("图片和视频").w0(int v10_1), 0, 1, 0);
            if ((v6_8 != 0) && (!v6_8.isEmpty())) {
                Object v3_11 = v3_10.n();
                kotlin.jvm.internal.Ref$IntRef v5_14 = v6_8.size();
                int v7_5 = new StringBuilder();
                v7_5.append("====choosePhoto====找到one---");
                v7_5.append(v5_14);
                com.yunke.util.j.c(v3_11, v7_5.toString());
                kotlin.jvm.internal.Ref$IntRef v5_17 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v6_8));
                v9.a = this;
                v9.b = v15_1;
                v9.c = p18;
                v9.d = p20;
                v9.g = 1;
                if (com.yunke.rpa.uni.UiObject.C(v5_17, 0, 1, 0, v9, 4, 0) != v4_2) {
                    v6_1 = this;
                    v5_1 = v15_1;
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====点击了ONE--");
                    Object v3_2 = v5_1.element;
                    v9.a = 0;
                    v9.b = 0;
                    v9.g = 2;
                    String v1_1 = v6_1.g(v2_1, v1_0, v3_2, v9);
                    if (v1_1 != v4_2) {
                        return v1_1;
                    }
                }
            } else {
                Object v3_15 = v5_13.q("TextView").n0("标注");
                v9.a = v15_1;
                v9.c = p18;
                v9.d = p20;
                v9.g = 3;
                v3_7 = v3_15.l0(50, v9);
                if (v3_7 != v4_2) {
                    Object v3_3 = ((com.yunke.rpa.uni.UiObject) v3_7);
                    if (v3_3 != null) {
                        Object v3_4 = v3_3.u0();
                        if (v3_4 != null) {
                            kotlin.jvm.internal.Ref$IntRef v5_5 = v3_4.o(0);
                            if (v5_5 != null) {
                                v9.a = v15_1;
                                v9.c = v1_0;
                                v9.d = v2_1;
                                v9.g = 4;
                                if (com.yunke.rpa.uni.UiObject.C(v5_5, 0, 1, 0, v9, 4, 0) != v4_2) {
                                    v2_4 = v1_0;
                                    v1_6 = v2_1;
                                    v5_7 = v15_1;
                                    kotlin.jvm.internal.Ref$IntRef v5_9 = v5_7.element;
                                    v9.a = 0;
                                    v9.g = 5;
                                    String v1_7 = com.yunke.helper.script.util.WeworkScriptUtil.a.g(v1_6, v2_4, v5_9, v9);
                                    if (v1_7 != v4_2) {
                                        return v1_7;
                                    }
                                    return v4_2;
                                }
                            }
                        }
                    }
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====choosePhoto====标注没找到");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v5_10 == 1) {
                String v1_10 = v9.d;
                Object v2_0 = v9.c;
                v5_1 = ((kotlin.jvm.internal.Ref$IntRef) v9.b);
                v6_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v2_1 = v1_10;
                v1_0 = v2_0;
            } else {
                if (v5_10 == 2) {
                    kotlin.ResultKt.throwOnFailure(v3_7);
                    return v3_7;
                } else {
                    if (v5_10 == 3) {
                        String v1_2 = v9.d;
                        Object v2_2 = v9.c;
                        kotlin.jvm.internal.Ref$IntRef v5_3 = ((kotlin.jvm.internal.Ref$IntRef) v9.a);
                        kotlin.ResultKt.throwOnFailure(v3_7);
                        v2_1 = v1_2;
                        v1_0 = v2_2;
                        v15_1 = v5_3;
                    } else {
                        if (v5_10 == 4) {
                            v1_6 = v9.d;
                            v2_4 = v9.c;
                            v5_7 = ((kotlin.jvm.internal.Ref$IntRef) v9.a);
                            kotlin.ResultKt.throwOnFailure(v3_7);
                        } else {
                            if (v5_10 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v3_7);
                                return v3_7;
                            }
                        }
                    }
                }
            }
        }
        return v4_2;
    }

    public final Object h0(kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.accessibility.n.k1((com.blankj.utilcode.util.g1.i() / 2), 300, (com.blankj.utilcode.util.g1.g() - 300), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
        kotlin.Unit v6_1 = kotlinx.coroutines.DelayKt.delay(3000, p6);
        if (v6_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v6_1;
        }
    }

    public final Object i0(String p20, String p21, boolean p22, kotlin.coroutines.Continuation p23)
    {
        Object v4_1;
        String v1_0 = p20;
        String v2_0 = p21;
        if (!(p23 instanceof com.yunke.helper.script.util.WeworkScriptUtil$b0)) {
            v4_1 = new com.yunke.helper.script.util.WeworkScriptUtil$b0(this, p23);
        } else {
            v4_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$b0) p23);
            int v5_34 = ((com.yunke.helper.script.util.WeworkScriptUtil$b0) p23).g;
            if ((v5_34 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$b0) p23).g = (v5_34 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$b0 v9 = v4_1;
        String v1_1;
        int v5_15;
        int v5_21;
        int v5_26;
        int v5_22;
        int v6_1;
        int v6_13;
        int v6_18;
        int v11_5;
        int v5_11;
        int v6_14;
        int v5_2;
        int v0_1;
        int v10_0;
        Object v3_0;
        Object v3_7 = v9.e;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_7);
                Object v3_2 = com.yunke.helper.script.Script.a.n();
                int v5_4 = new StringBuilder();
                v5_4.append("---searchFriend----phone--");
                v5_4.append(p20);
                v5_4.append("---name--");
                v5_4.append(p21);
                v5_4.append("--");
                com.yunke.util.j.c(v3_2, v5_4.toString());
                Object v3_5 = com.yunke.rpa.api.By.a.q("TextView").n0("联系人");
                v9.a = this;
                v9.b = p20;
                v9.c = p21;
                v9.d = p22;
                v9.g = 1;
                Object v3_6 = v3_5.l0(3000, v9);
                if (v3_6 != v4_2) {
                    v5_2 = v3_6;
                    v3_0 = p22;
                    v6_1 = this;
                    int v5_10 = ((com.yunke.rpa.uni.UiObject) v5_2);
                    if (v5_10 == 0) {
                        v0_1 = 1000;
                        v5_11 = v1_0;
                        v11_5 = v6_1;
                        v10_0 = 0;
                        if (v10_0 != 0) {
                            v9.a = v11_5;
                            v9.b = v5_11;
                            v9.c = v2_0;
                            v9.d = v3_0;
                            v9.g = 3;
                            if (kotlinx.coroutines.DelayKt.delay(500, v9) != v4_2) {
                                if (v5_11.length() <= 0) {
                                    int v5_17 = com.yunke.helper.script.Script.a;
                                    com.yunke.util.j.c(v5_17.n(), "---searchFriend----333");
                                    if (v2_0.length() <= 0) {
                                        return "未搜索到数据";
                                    } else {
                                        com.yunke.util.j.c(v5_17.n(), "---searchFriend----444");
                                        int v5_20 = com.yunke.rpa.api.By.a.q("EditText");
                                        v9.a = v11_5;
                                        v9.b = v2_0;
                                        v9.c = 0;
                                        v9.d = v3_0;
                                        v9.g = 7;
                                        v5_21 = v5_20.l0(v0_1, v9);
                                        if (v5_21 != v4_2) {
                                            v5_22 = ((com.yunke.rpa.uni.UiObject) v5_21);
                                            if (v5_22 != 0) {
                                                if (v5_22 == 0) {
                                                    return "查找搜索输入框失败";
                                                } else {
                                                    v5_22.J0(v2_0);
                                                    v9.a = 0;
                                                    v9.b = 0;
                                                    v9.g = 9;
                                                    v3_7 = v11_5.F(v2_0, v3_0, v9);
                                                    if (v3_7 != v4_2) {
                                                        Object v3_9 = ((String) v3_7);
                                                        int v0_8 = com.yunke.helper.script.Script.a.n();
                                                        String v1_3 = new StringBuilder();
                                                        v1_3.append("---searchFriend----222--name---");
                                                        v1_3.append(v3_9);
                                                        com.yunke.util.j.c(v0_8, v1_3.toString());
                                                        return v3_9;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                int v5_25 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框");
                                                v9.a = v11_5;
                                                v9.b = v2_0;
                                                v9.d = v3_0;
                                                v9.g = 8;
                                                int v0_3 = v5_25.l0(v0_1, v9);
                                                if (v0_3 != v4_2) {
                                                    v1_1 = v3_0;
                                                    v5_26 = v11_5;
                                                    v3_7 = v0_3;
                                                    v3_0 = v1_1;
                                                    v11_5 = v5_26;
                                                    v5_22 = ((com.yunke.rpa.uni.UiObject) v3_7);
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---searchFriend----111");
                                    int v6_12 = com.yunke.rpa.api.By.a.q("EditText");
                                    v9.a = v11_5;
                                    v9.b = v5_11;
                                    v9.c = v2_0;
                                    v9.d = v3_0;
                                    v9.g = 4;
                                    v6_13 = v6_12.l0(v0_1, v9);
                                    if (v6_13 != v4_2) {
                                        v6_14 = ((com.yunke.rpa.uni.UiObject) v6_13);
                                        if (v6_14 != 0) {
                                            if (v6_14 == 0) {
                                                return "查找搜索输入框失败";
                                            } else {
                                                v6_14.L0(v5_11, 0, 1);
                                                int v6_20 = new StringBuilder();
                                                v6_20.append(":");
                                                v6_20.append(v5_11);
                                                int v5_14 = v6_20.toString();
                                                v9.a = v11_5;
                                                v9.b = v2_0;
                                                v9.c = 0;
                                                v9.d = v3_0;
                                                v9.g = 6;
                                                v5_15 = v11_5.F(v5_14, v3_0, v9);
                                                if (v5_15 != v4_2) {
                                                    int v5_16 = ((String) v5_15);
                                                    int v6_25 = com.yunke.helper.script.Script.a.n();
                                                    String v7_9 = new StringBuilder();
                                                    v7_9.append("---searchFriend----222--phone--");
                                                    v7_9.append(v5_16);
                                                    com.yunke.util.j.c(v6_25, v7_9.toString());
                                                    if (v5_16 != 0) {
                                                        if (v2_0.length() != 0) {
                                                        } else {
                                                            return v5_16;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            int v6_17 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框");
                                            v9.a = v11_5;
                                            v9.b = v5_11;
                                            v9.c = v2_0;
                                            v9.d = v3_0;
                                            v9.g = 5;
                                            v6_18 = v6_17.l0(v0_1, v9);
                                            if (v6_18 != v4_2) {
                                                v6_14 = ((com.yunke.rpa.uni.UiObject) v6_18);
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            return "查找联系人失败";
                        }
                    } else {
                        v9.a = v6_1;
                        v9.b = v1_0;
                        v9.c = v2_0;
                        v9.d = v3_0;
                        v9.g = 2;
                        v0_1 = 1000;
                        if (com.yunke.rpa.uni.UiObject.C(v5_10, 0, 1, 0, v9, 5, 0) != v4_2) {
                            v5_11 = v1_0;
                            v11_5 = v6_1;
                            v10_0 = kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                String v1_13 = v9.d;
                v2_0 = ((String) v9.c);
                int v5_1 = ((String) v9.b);
                int v11_1 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v3_0 = v1_13;
                v1_0 = v5_1;
                v5_2 = v3_7;
                v6_1 = v11_1;
                break;
            case 2:
                String v1_12 = v9.d;
                v2_0 = ((String) v9.c);
                v5_11 = ((String) v9.b);
                v11_5 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v3_0 = v1_12;
                v0_1 = 1000;
                break;
            case 3:
                String v1_11 = v9.d;
                v2_0 = ((String) v9.c);
                v5_11 = ((String) v9.b);
                v11_5 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v3_0 = v1_11;
                v0_1 = 1000;
                break;
            case 4:
                String v1_10 = v9.d;
                v2_0 = ((String) v9.c);
                v5_11 = ((String) v9.b);
                v11_5 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v6_13 = v3_7;
                v3_0 = v1_10;
                v0_1 = 1000;
                break;
            case 5:
                String v1_9 = v9.d;
                v2_0 = ((String) v9.c);
                v5_11 = ((String) v9.b);
                v11_5 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v6_18 = v3_7;
                v3_0 = v1_9;
                v0_1 = 1000;
                break;
            case 6:
                String v1_8 = v9.d;
                v2_0 = ((String) v9.b);
                int v5_31 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v11_5 = v5_31;
                v5_15 = v3_7;
                v3_0 = v1_8;
                v0_1 = 1000;
                break;
            case 7:
                String v1_7 = v9.d;
                v2_0 = ((String) v9.b);
                int v5_29 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                v11_5 = v5_29;
                v5_21 = v3_7;
                v3_0 = v1_7;
                v0_1 = 1000;
                break;
            case 8:
                v1_1 = v9.d;
                v2_0 = ((String) v9.b);
                v5_26 = ((com.yunke.helper.script.util.WeworkScriptUtil) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_7);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v3_7);
                v3_9 = ((String) v3_7);
                v0_8 = com.yunke.helper.script.Script.a.n();
                v1_3 = new StringBuilder();
                v1_3.append("---searchFriend----222--name---");
                v1_3.append(v3_9);
                com.yunke.util.j.c(v0_8, v1_3.toString());
                return v3_9;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_2;
    }

    public final Object j(int p21, int p22, kotlin.coroutines.Continuation p23)
    {
        Object v1_1;
        if (!(p23 instanceof com.yunke.helper.script.util.WeworkScriptUtil$h)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$h(this, p23);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$h) p23);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$h) p23).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$h) p23).g = (v2_2 - -2147483648);
            }
        }
        int v4_0;
        int v8_4;
        String v7_0;
        com.yunke.rpa.uni.UiObject v12_9;
        int v0_2;
        int v4_1;
        String v7_1;
        String v7_2;
        int v9_5;
        int v4_7;
        int v9_10;
        int v8_2;
        int v4_3;
        int v8_3;
        int v0_1 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                int v0_20 = new kotlin.jvm.internal.Ref$IntRef();
                v0_20.element = p22;
                int v4_12 = com.yunke.rpa.api.By.a.q("android.widget.GridView").w0(1);
                v1_1.c = v0_20;
                v12_9 = p21;
                v1_1.a = p21;
                v1_1.g = 1;
                int v4_13 = v4_12.l0(3000, v1_1);
                if (v4_13 != v3_0) {
                    v4_7 = v0_20;
                    v0_1 = v4_13;
                    if (((com.yunke.rpa.uni.UiObject) v0_1) != null) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====chooseImgOrVideoBase====666");
                    }
                    int v0_26 = com.yunke.rpa.api.By.a.q("android.widget.GridView").w0(1);
                    v1_1.c = v4_7;
                    v1_1.a = v12_9;
                    v1_1.g = 2;
                    v0_1 = v0_26.l0(3000, v1_1);
                    if (v0_1 != v3_0) {
                        v7_0 = v4_7;
                        v4_0 = v12_9;
                        v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v0_2 == 0) {
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====chooseImgOrVideoBase====222");
                            v8_2 = v0_2.p();
                            if (v4_0 >= v8_2) {
                            } else {
                                Object v16_0;
                                com.yunke.rpa.uni.UiObject v12_0 = v0_2.o(v4_0);
                                if (v12_0 == null) {
                                    v16_0 = v1_1;
                                } else {
                                    int v9_2 = com.yunke.helper.script.Script.a;
                                    com.yunke.util.j.c(v9_2.n(), "====chooseImgOrVideoBase====555");
                                    if (v12_0.N(com.yunke.rpa.api.By.a.R0("扫描文档")) != null) {
                                        v16_0 = v1_1;
                                        com.yunke.util.j.c(v9_2.n(), "====chooseImgOrVideoBase====扫描文档=---跳过");
                                    } else {
                                        v1_1.c = v7_0;
                                        v1_1.d = v0_2;
                                        v1_1.a = v4_0;
                                        v1_1.b = v8_2;
                                        v1_1.g = 3;
                                        Object v16_1 = v1_1;
                                        if (com.yunke.rpa.uni.UiObject.C(v12_0, 0, 1, 0, v16_1, 4, 0) != v3_0) {
                                            v9_5 = v7_0;
                                            v1_1 = v16_1;
                                            v7_1 = v4_0;
                                            v4_1 = v8_2;
                                            v8_3 = v0_2;
                                            v9_5.element = (v9_5.element - 1);
                                            v1_1.c = v9_5;
                                            v1_1.d = v8_3;
                                            v1_1.a = v7_1;
                                            v1_1.b = v4_1;
                                            v1_1.g = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                v0_2 = v8_3;
                                                v8_2 = v4_1;
                                                v4_0 = v7_1;
                                                v7_0 = v9_5;
                                                if (v7_0.element != 0) {
                                                    v4_0++;
                                                } else {
                                                    com.yunke.rpa.api.By.a.F0();
                                                    v1_1.c = v7_0;
                                                    v1_1.d = v0_2;
                                                    v1_1.a = v4_0;
                                                    v1_1.b = v8_2;
                                                    v1_1.g = 5;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                        v9_10 = v7_0;
                                                        v7_2 = v4_0;
                                                        v4_3 = v8_2;
                                                        v8_4 = v0_2;
                                                        int v0_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("发送");
                                                        v1_1.c = v9_10;
                                                        v1_1.d = v8_4;
                                                        v1_1.a = v7_2;
                                                        v1_1.b = v4_3;
                                                        v1_1.g = 6;
                                                        v0_1 = v0_10.l0(50, v1_1);
                                                        if (v0_1 != v3_0) {
                                                            com.yunke.rpa.uni.UiObject v12_6 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                            if (v12_6 == null) {
                                                                v0_2 = v8_4;
                                                                v8_2 = v4_3;
                                                                v4_0 = v7_2;
                                                                v7_0 = v9_10;
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "====chooseImgOrVideoBase====333");
                                                                v1_1.c = 0;
                                                                v1_1.d = 0;
                                                                v1_1.g = 7;
                                                                Object v16_2 = v1_1;
                                                                if (com.yunke.rpa.uni.UiObject.C(v12_6, 0, 1, 0, v16_2, 4, 0) != v3_0) {
                                                                    v1_1 = v16_2;
                                                                    v1_1.g = 8;
                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                        return 0;
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                v1_1 = v16_0;
                            }
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    return v3_0;
                }
            case 1:
                int v4_6 = v1_1.a;
                com.yunke.rpa.uni.UiObject v12_8 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v12_9 = v4_6;
                v4_7 = v12_8;
                break;
            case 2:
                v4_0 = v1_1.a;
                v7_0 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_1 = v1_1.b;
                v7_1 = v1_1.a;
                v8_3 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v9_5 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_1 = v1_1.b;
                v7_1 = v1_1.a;
                v8_3 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v9_5 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_3 = v1_1.b;
                v7_2 = v1_1.a;
                v8_4 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v9_10 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_3 = v1_1.b;
                v7_2 = v1_1.a;
                v8_4 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v9_10 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "选择相册异常";
    }

    public final Object k0(String p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.util.WeworkScriptUtil$c0)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$c0(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$c0) p20);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$c0) p20).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$c0) p20).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$c0 v7 = v1_1;
        int v10;
        Object v3_4;
        Object v3_23;
        int v5_4;
        Object v3_2;
        Object v0_5 = v7.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                Object v0_37 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("按住 说话");
                v3_23 = p19;
                v7.a = p19;
                v7.e = 1;
                v0_5 = v0_37.l0(2000, v7);
                if (v0_5 != v1_2) {
                    Object v0_38 = v3_23;
                    Object v3_27 = ((com.yunke.rpa.uni.UiObject) v0_5);
                    if (v3_27 == null) {
                        v10 = 1;
                        v3_2 = v0_38;
                        Object v0_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                        v7.a = v3_2;
                        v7.e = 4;
                        v0_5 = v0_4.l0(2000, v7);
                        if (v0_5 != v1_2) {
                            Object v11 = v3_2;
                            v3_4 = ((com.yunke.rpa.uni.UiObject) v0_5);
                            if (v3_4 != null) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---111");
                                v7.a = v11;
                                v7.b = v3_4;
                                v7.e = 5;
                                if (com.yunke.rpa.uni.UiObject.C(v3_4, 0, 1, 0, v7, 4, 0) != v1_2) {
                                    v5_4 = v11;
                                    v7.a = v5_4;
                                    v7.b = v3_4;
                                    v7.e = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(800, v7) != v1_2) {
                                        v7.a = 0;
                                        v7.b = 0;
                                        v7.e = 7;
                                        if (v3_4.O0(v5_4, 0, v10, v7) != v1_2) {
                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                            v7.e = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---7777");
                                                Object v0_24 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(v10);
                                                v7.e = 9;
                                                v0_5 = v0_24.l0(3000, v7);
                                                if (v0_5 != v1_2) {
                                                    Object v0_25 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                    if (v0_25 != null) {
                                                        Object v3_13 = com.yunke.helper.script.Script.a.n();
                                                        int v4_7 = v0_25.getViewIdResourceName();
                                                        int v5_6 = new StringBuilder();
                                                        v5_6.append("---inputMessage---send---");
                                                        v5_6.append(v4_7);
                                                        com.yunke.util.j.c(v3_13, v5_6.toString());
                                                        v7.e = 10;
                                                        if (v0_25.v(0, v10, v7) != v1_2) {
                                                            v7.e = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                                com.yunke.helper.ui.windows.Windows.a.d0(v10);
                                                                return 0;
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.helper.ui.windows.Windows.a.d0(v10);
                                                        return "未找到发送按钮";
                                                    }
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
                            } else {
                                return "未找到聊天输入框按钮";
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---111---");
                        Object v3_28 = v3_27.u0();
                        if (v3_28 == null) {
                            v10 = 1;
                        } else {
                            Object v3_29 = v3_28.I(com.yunke.rpa.api.By.a.q("ImageView"));
                            if (v3_29 == null) {
                            } else {
                                Object v3_0 = ((com.yunke.rpa.uni.UiObject) v3_29.get(0));
                                if (v3_0 == null) {
                                } else {
                                    v7.a = v0_38;
                                    v7.e = 2;
                                    v10 = 1;
                                    if (com.yunke.rpa.uni.UiObject.C(v3_0, 0, 1, 0, v7, 4, 0) == v1_2) {
                                    }
                                }
                            }
                        }
                        v3_2 = v0_38;
                        v7.a = v3_2;
                        v7.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v1_2) {
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_23 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 3:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 4:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 5:
                v3_4 = ((com.yunke.rpa.uni.UiObject) v7.b);
                v5_4 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 6:
                v3_4 = ((com.yunke.rpa.uni.UiObject) v7.b);
                v5_4 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v10 = 1;
                com.yunke.helper.ui.windows.Windows.a.d0(v10);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final void l()
    {
        long v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.S0("想要打开").P(500) != null) {
            long v0_2 = v0_0.S0("始终允许").P(100);
            if (v0_2 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v0_2, 0, 0, 2, 0);
            }
            long v0_4 = com.yunke.helper.script.util.WeworkScriptUtil.b.iterator();
            while (v0_4.hasNext()) {
                String v6_2 = ((String) v0_4.next());
                com.yunke.rpa.api.By v7 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.uni.UiObject v8_1 = v7.R0(v6_2).P(500);
                if (v8_1 != null) {
                    String v2_1 = new StringBuilder();
                    v2_1.append("---当前判断的弹窗---");
                    v2_1.append(v6_2);
                    com.yunke.util.LogUtils.a.c(v2_1.toString());
                    com.yunke.rpa.uni.UiObject.s0(v8_1, 0, 0, 2, 0);
                    v7.P0(2000);
                    break;
                }
            }
        }
        return;
    }

    public final Object l0(kotlin.coroutines.Continuation p12)
    {
        String v0_5;
        if (!(p12 instanceof com.yunke.helper.script.util.WeworkScriptUtil$d0)) {
            v0_5 = new com.yunke.helper.script.util.WeworkScriptUtil$d0(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.script.util.WeworkScriptUtil$d0) p12);
            com.yunke.rpa.api.By v1_8 = ((com.yunke.helper.script.util.WeworkScriptUtil$d0) p12).c;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$d0) p12).c = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$d0 v6 = v0_5;
        Object v12_9 = v6.a;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_9);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendVoice---");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送语音内容");
                Object v12_21 = com.yunke.rpa.api.By.a.q("TextView").n0("按住 说话").w0(1);
                v6.c = 1;
                v12_9 = v12_21.l0(2500, v6);
                if (v12_9 != v0_3) {
                    if (((com.yunke.rpa.uni.UiObject) v12_9) != null) {
                        Object v12_37 = com.yunke.rpa.api.By.a.q("TextView").n0("按住 说话").w0(1);
                        v6.c = 4;
                        v12_9 = v12_37.l0(2500, v6);
                        if (v12_9 != v0_3) {
                            Object v12_1 = ((com.yunke.rpa.uni.UiObject) v12_9);
                            if (v12_1 != null) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendVoice---333");
                                Object v12_2 = v12_1.l();
                                int v2_1 = v12_2.centerX();
                                int v3_0 = v12_2.centerY();
                                v6.c = 5;
                                if (com.yunke.rpa.api.By.a.S(v2_1, v3_0, 5000, v6) != v0_3) {
                                    v6.c = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(6000, v6) != v0_3) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendVoice---444");
                                        return 0;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return "未找到按住说话按钮";
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendVoice---111");
                        Object v12_27 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v6.c = 2;
                        v12_9 = v12_27.l0(2000, v6);
                        if (v12_9 != v0_3) {
                            Object v12_28 = ((com.yunke.rpa.uni.UiObject) v12_9);
                            if (v12_28 == null) {
                            } else {
                                Object v12_29 = v12_28.l();
                                int v9_2 = (v12_29.left / 2);
                                Object v12_30 = v12_29.centerY();
                                v6.c = 3;
                                if (com.yunke.rpa.api.By.a.P(v9_2, v12_30, v6) != v0_3) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendVoice---222");
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_9);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendVoice---444");
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_3;
    }

    public final Object m(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.util.WeworkScriptUtil$i)) {
            v0_4 = new com.yunke.helper.script.util.WeworkScriptUtil$i(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WeworkScriptUtil$i) p14);
            int v1_4 = ((com.yunke.helper.script.util.WeworkScriptUtil$i) p14).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$i) p14).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$i v5 = v0_4;
        Object v14_3 = v5.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_3);
                Object v14_5 = com.yunke.rpa.api.By.a.S0("退出本次");
                v5.c = 1;
                v14_3 = v14_5.l0(500, v5);
                if (v14_3 != v0_2) {
                    if (((com.yunke.rpa.uni.UiObject) v14_3) == null) {
                        Object v14_13 = com.yunke.rpa.api.By.a.S0("放弃群主身份");
                        v5.c = 4;
                        v14_3 = v14_13.l0(500, v5);
                        if (v14_3 != v0_2) {
                            if (((com.yunke.rpa.uni.UiObject) v14_3) == null) {
                            } else {
                                Object v14_17 = com.yunke.rpa.api.By.a.q("TextView").n0("确定");
                                v5.c = 5;
                                v14_3 = v14_17.l0(50, v5);
                                if (v14_3 != v0_2) {
                                    int v1_14 = ((com.yunke.rpa.uni.UiObject) v14_3);
                                    if (v1_14 == 0) {
                                    } else {
                                        v5.c = 6;
                                        if (com.yunke.rpa.uni.UiObject.C(v1_14, 0, 1, 0, v5, 4, 0) != v0_2) {
                                        } else {
                                            return v0_2;
                                        }
                                    }
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        Object v14_9 = com.yunke.rpa.api.By.a.q("TextView").n0("退出");
                        v5.c = 2;
                        v14_3 = v14_9.l0(50, v5);
                        if (v14_3 != v0_2) {
                            int v1_8 = ((com.yunke.rpa.uni.UiObject) v14_3);
                            if (v1_8 == 0) {
                            } else {
                                v5.c = 3;
                                if (com.yunke.rpa.uni.UiObject.C(v1_8, 0, 1, 0, v5, 4, 0) != v0_2) {
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final boolean m0()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("消息"), 0, 1, 0);
        com.yunke.rpa.uni.UiObject v7_2 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("工作台"), 0, 1, 0);
        com.yunke.rpa.uni.UiObject v8_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("通讯录"), 0, 1, 0);
        int v0_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("团队"), 0, 1, 0);
        if ((v2_0 == null) || ((v7_2 == null) || (v8_3 == null))) {
            if ((v2_0 == null) || (v0_3 == 0)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final Object n(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WeworkScriptUtil$j)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$j(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$j) p18);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$j) p18).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$j) p18).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$j v6 = v1_1;
        String v3_4;
        StringBuilder v4_1;
        Object v0_9 = v6.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_9);
                Object v0_11 = com.yunke.rpa.api.By.a.S0("想要打开");
                v6.e = 1;
                v0_9 = v0_11.l0(500, v6);
                if (v0_9 != v1_3) {
                    if (((com.yunke.rpa.uni.UiObject) v0_9) == null) {
                    } else {
                        Object v0_14 = com.yunke.rpa.api.By.a.S0("始终允许");
                        v6.e = 2;
                        v0_9 = v0_14.l0(100, v6);
                        if (v0_9 != v1_3) {
                            String v3_11 = ((com.yunke.rpa.uni.UiObject) v0_9);
                            if (v3_11 == null) {
                                v4_1 = com.yunke.helper.script.util.WeworkScriptUtil.b.iterator();
                                if (!v4_1.hasNext()) {
                                } else {
                                    v3_4 = ((String) v4_1.next());
                                    Object v0_23 = com.yunke.rpa.api.By.a.R0(v3_4);
                                    v6.a = v4_1;
                                    v6.b = v3_4;
                                    v6.e = 4;
                                    v0_9 = v0_23.l0(500, v6);
                                    if (v0_9 != v1_3) {
                                        com.yunke.helper.script.util.WeworkScriptUtil$j v14 = v6;
                                        com.yunke.rpa.uni.UiObject v11_1 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                        if (v11_1 == null) {
                                            v6 = v14;
                                        } else {
                                            StringBuilder v4_5 = new StringBuilder();
                                            v4_5.append("---当前判断的弹窗---");
                                            v4_5.append(v3_4);
                                            com.yunke.util.LogUtils.a.c(v4_5.toString());
                                            v14.a = 0;
                                            v14.b = 0;
                                            v14.e = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v11_1, 0, 0, v14, 2, 0) != v1_3) {
                                                v6 = v14;
                                                v6.e = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_3) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v1_3;
                                                }
                                            } else {
                                                return v1_3;
                                            }
                                        }
                                    } else {
                                        return v1_3;
                                    }
                                }
                            } else {
                                v6.e = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 2, 0) != v1_3) {
                                } else {
                                    return v1_3;
                                }
                            }
                        } else {
                            return v1_3;
                        }
                    }
                } else {
                    return v1_3;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 4:
                v3_4 = ((String) v6.b);
                v4_1 = ((java.util.Iterator) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_9);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object n0(kotlin.coroutines.Continuation p13)
    {
        com.yunke.rpa.uni.UiObject v0_6;
        if (!(p13 instanceof com.yunke.helper.script.util.WeworkScriptUtil$e0)) {
            v0_6 = new com.yunke.helper.script.util.WeworkScriptUtil$e0(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.script.util.WeworkScriptUtil$e0) p13);
            com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.helper.script.util.WeworkScriptUtil$e0) p13).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$e0) p13).f = (v1_7 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v8_1;
        com.yunke.rpa.uni.UiObject v9_1;
        com.yunke.rpa.uni.UiObject v2_0;
        com.yunke.rpa.uni.UiObject v1_2;
        com.yunke.rpa.uni.UiObject v0_1;
        com.yunke.helper.script.util.WeworkScriptUtil$e0 v4 = v0_6;
        Boolean v13_1 = v4.d;
        com.yunke.rpa.uni.UiObject v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_4 = v4.f;
        int v11 = 1;
        if (v1_4 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.rpa.uni.UiObject v1_6 = com.yunke.rpa.api.By.a.q("TextView").n0("消息");
            v4.f = 1;
            v13_1 = com.yunke.rpa.uni.BySelector.m0(v1_6, 0, v4, 1, 0);
            if (v13_1 != v0_4) {
                Boolean v13_8 = ((com.yunke.rpa.uni.UiObject) v13_1);
                com.yunke.rpa.uni.UiObject v1_10 = com.yunke.rpa.api.By.a.q("TextView").n0("工作台");
                v4.a = v13_8;
                v4.f = 2;
                com.yunke.rpa.uni.UiObject v1_11 = com.yunke.rpa.uni.BySelector.m0(v1_10, 0, v4, 1, 0);
                if (v1_11 != v0_4) {
                    v9_1 = v13_8;
                    v13_1 = v1_11;
                    Boolean v13_9 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    com.yunke.rpa.uni.UiObject v1_16 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                    v4.a = v9_1;
                    v4.b = v13_9;
                    v4.f = 3;
                    com.yunke.rpa.uni.UiObject v1_17 = com.yunke.rpa.uni.BySelector.m0(v1_16, 0, v4, 1, 0);
                    if (v1_17 != v0_4) {
                        v8_1 = v13_9;
                        v13_1 = v1_17;
                        Boolean v13_10 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        com.yunke.rpa.uni.UiObject v1_22 = com.yunke.rpa.api.By.a.q("TextView").n0("团队");
                        v4.a = v9_1;
                        v4.b = v8_1;
                        v4.c = v13_10;
                        v4.f = 4;
                        com.yunke.rpa.uni.UiObject v1_1 = com.yunke.rpa.uni.BySelector.m0(v1_22, 0, v4, 1, 0);
                        if (v1_1 != v0_4) {
                            v0_1 = v13_10;
                            v13_1 = v1_1;
                            v1_2 = v8_1;
                            v2_0 = v9_1;
                        } else {
                            return v0_4;
                        }
                    }
                }
            }
        } else {
            if (v1_4 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v1_4 == 2) {
                    com.yunke.rpa.uni.UiObject v1_13 = ((com.yunke.rpa.uni.UiObject) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                    v9_1 = v1_13;
                } else {
                    if (v1_4 == 3) {
                        com.yunke.rpa.uni.UiObject v1_19 = ((com.yunke.rpa.uni.UiObject) v4.b);
                        com.yunke.rpa.uni.UiObject v2_9 = ((com.yunke.rpa.uni.UiObject) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                        v8_1 = v1_19;
                        v9_1 = v2_9;
                    } else {
                        if (v1_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_1 = ((com.yunke.rpa.uni.UiObject) v4.c);
                            v1_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                            v2_0 = ((com.yunke.rpa.uni.UiObject) v4.a);
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        }
                    }
                }
            }
        }
        if (((v2_0 == null) || ((v1_2 == null) || (v0_1 == null))) && ((v2_0 == null) || (((com.yunke.rpa.uni.UiObject) v13_1) == null))) {
            v11 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11);
    }

    public final void o()
    {
        long v0_2 = com.yunke.helper.script.util.WeworkScriptUtil.c.iterator();
        while (v0_2.hasNext()) {
            com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v1_1 = v2.R0(((String) v0_2.next())).P(500);
            if (v1_1 != null) {
                com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                v2.P0(2000);
                break;
            }
        }
        return;
    }

    public final Object p(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.util.WeworkScriptUtil$k)) {
            v0_3 = new com.yunke.helper.script.util.WeworkScriptUtil$k(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WeworkScriptUtil$k) p12);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.util.WeworkScriptUtil$k) p12).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$k) p12).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$k v4 = v0_3;
        String v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            String v12_2 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v1_5 = com.yunke.rpa.uni.BySelector.Q(v12_2.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
            if (v1_5 != null) {
                com.yunke.helper.script.Script v8 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.c(v8.n(), "clickSearchTv---111---");
                int v9_1 = com.blankj.utilcode.util.g1.i();
                com.yunke.rpa.uni.UiObject v1_9 = com.yunke.rpa.uni.BySelector.Q(v12_2.q("TextView").h((v9_1 - (v9_1 / 3)), 0, v9_1, v1_5.l().top), 0, 1, 0);
                if (v1_9 == null) {
                    com.yunke.util.j.c(v8.n(), "clickSearchTv---333---");
                } else {
                    com.yunke.util.j.c(v8.n(), "clickSearchTv---222---");
                    v4.c = 1;
                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) != v0_1) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    } else {
                        return v0_1;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v12_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object q(com.yunke.rpa.uni.UiObject p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.script.util.WeworkScriptUtil$l)) {
            v0_3 = new com.yunke.helper.script.util.WeworkScriptUtil$l(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WeworkScriptUtil$l) p12);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.util.WeworkScriptUtil$l) p12).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$l) p12).c = (v1_4 - -2147483648);
            }
        }
        Object v11_4;
        com.yunke.helper.script.util.WeworkScriptUtil$l v5 = v0_3;
        String v12_1 = v5.a;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v5.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            Object v11_1 = p11.l();
            Object v11_3 = com.yunke.rpa.api.By.a.q("TextView").h(v11_1.left, v11_1.bottom, v11_1.right, com.blankj.utilcode.util.g1.g());
            v5.c = 1;
            v12_1 = v11_3.l0(100, v5);
            if (v12_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_6 == null) {
                    v11_4 = 0;
                    if (v11_4 != null) {
                        v5.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v5) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "点击好友微信失败";
                    }
                } else {
                    v5.c = 2;
                    if (com.yunke.rpa.uni.UiObject.C(v1_6, 0, 1, 0, v5, 5, 0) != v0_1) {
                        v11_4 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object r(String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.util.WeworkScriptUtil$m)) {
            v0_3 = new com.yunke.helper.script.util.WeworkScriptUtil$m(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WeworkScriptUtil$m) p13);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.util.WeworkScriptUtil$m) p13).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$m) p13).e = (v1_6 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v1_7;
        com.yunke.helper.script.util.WeworkScriptUtil$m v5 = v0_3;
        Object v13_2 = v5.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v5.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            com.yunke.rpa.uni.UiObject v1_3 = new StringBuilder();
            v1_3.append("---当前发送的类型---");
            v1_3.append(p12);
            com.yunke.util.LogUtils.a.c(v1_3.toString());
            Object v13_5 = com.yunke.rpa.api.By.a.q("ListView");
            v5.a = this;
            v5.b = p12;
            v5.e = 1;
            v13_2 = v13_5.l0(2000, v5);
            if (v13_2 != v0_1) {
                v1_7 = this;
                Object v13_6 = ((com.yunke.rpa.uni.UiObject) v13_2);
                if (v13_6 != null) {
                    com.yunke.rpa.uni.UiObject v9_4 = v13_6.N(com.yunke.rpa.api.By.a.q("TextView").n0(p12));
                    if (v9_4 == null) {
                        if (v13_6.D0(0, 1)) {
                            v5.a = v1_7;
                            v5.b = p12;
                            v5.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v5) != v0_1) {
                                v5.a = 0;
                                v5.b = 0;
                                v5.e = 4;
                                Object v12_1 = v1_7.r(p12, v5);
                                if (v12_1 != v0_1) {
                                    return v12_1;
                                }
                                return v0_1;
                            }
                        }
                    } else {
                        v5.a = 0;
                        v5.b = 0;
                        v5.e = 2;
                        if (com.yunke.rpa.uni.UiObject.C(v9_4, 0, 1, 0, v5, 4, 0) != v0_1) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_1 == 1) {
                p12 = ((String) v5.b);
                v1_7 = ((com.yunke.helper.script.util.WeworkScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_2);
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    if (v1_1 == 3) {
                        p12 = ((String) v5.b);
                        v1_7 = ((com.yunke.helper.script.util.WeworkScriptUtil) v5.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_2);
                            return v13_2;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final void s()
    {
        long v0_2 = com.yunke.helper.script.util.WeworkScriptUtil.d.iterator();
        while (v0_2.hasNext()) {
            com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
            int v1_1 = v2.R0(((String) v0_2.next())).P(1000);
            if (v1_1 != 0) {
                int v3_2 = new StringBuilder();
                v3_2.append("-----");
                v3_2.append(v1_1);
                com.yunke.util.LogUtils.a.c(v3_2.toString());
                com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
                v2.P0(2000);
                break;
            }
        }
        return;
    }

    public final Object t(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.util.WeworkScriptUtil$n)) {
            v0_2 = new com.yunke.helper.script.util.WeworkScriptUtil$n(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$n) p8);
            Object v1_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$n) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$n) p8).d = (v1_2 - -2147483648);
            }
        }
        long v2_1;
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v2_1 = com.yunke.helper.script.util.WeworkScriptUtil.d.iterator();
            if (!v2_1.hasNext()) {
                return kotlin.Unit.INSTANCE;
            } else {
                Object v8_9 = com.yunke.rpa.api.By.a.R0(((String) v2_1.next()));
                v0_2.a = v2_1;
                v0_2.d = 1;
                v8_1 = v8_9.l0(1000, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                } else {
                    Object v8_4 = ((com.yunke.rpa.uni.UiObject) v8_1);
                    if (v8_4 == null) {
                    } else {
                        int v3_2 = new StringBuilder();
                        v3_2.append("-----");
                        v3_2.append(v8_4);
                        com.yunke.util.LogUtils.a.c(v3_2.toString());
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v0_2.a = 0;
                        v0_2.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((java.util.Iterator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object v(String p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.util.WeworkScriptUtil$o)) {
            v1_1 = new com.yunke.helper.script.util.WeworkScriptUtil$o(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WeworkScriptUtil$o) p20);
            com.yunke.helper.script.util.WeworkScriptUtil v2_2 = ((com.yunke.helper.script.util.WeworkScriptUtil$o) p20).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WeworkScriptUtil$o) p20).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil$o v7 = v1_1;
        int v13_0;
        Object v3_26;
        String v0_12;
        String v0_5;
        long v20_1;
        Object v3_41;
        Object v3_14;
        Object v3_5;
        Object v3_28;
        Object v3_19;
        Object v3_33;
        String v0_4 = v7.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                if (p19.length() <= 0) {
                    return "手机号数据异常";
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--到这里说明没有符合条件的--准备去添加---");
                    String v0_32 = com.yunke.rpa.api.By.a.q("EditText");
                    v3_41 = p19;
                    v7.a = p19;
                    v7.d = 1;
                    v0_4 = v0_32.l0(1000, v7);
                    if (v0_4 != v1_2) {
                        v0_5 = ((com.yunke.rpa.uni.UiObject) v0_4);
                        if (v0_5 != null) {
                            if (v0_5 == null) {
                                return "查找搜索输入框失败";
                            } else {
                                v0_5.J0(v3_41);
                                v7.a = 0;
                                v7.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                    String v0_11 = com.yunke.rpa.api.By.a.q("TextView").r0("网络查找手机/邮箱");
                                    v7.d = 4;
                                    v0_4 = v0_11.l0(2000, v7);
                                    if (v0_4 != v1_2) {
                                        Object v3_4 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                        if (v3_4 == null) {
                                            v0_12 = "android.widget.TextView";
                                            v20_1 = 0;
                                            v13_0 = 2000;
                                            v3_5 = 0;
                                            if (v3_5 != null) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---editPhoneAndAdd----11111");
                                                v7.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(v13_0, v7) != v1_2) {
                                                    Object v3_13 = com.yunke.rpa.api.By.a.q(v0_12).n0("个人信息");
                                                    v7.d = 7;
                                                    v3_14 = v3_13.l0(3000, v7);
                                                    if (v3_14 != v1_2) {
                                                        if (v3_14 != null) {
                                                            v7.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                                Object v3_25 = com.yunke.rpa.api.By.a.q(v0_12).n0("对方同时使用微信和企业微信");
                                                                v7.d = 10;
                                                                v3_26 = v3_25.l0(500, v7);
                                                                if (v3_26 != v1_2) {
                                                                    Object v3_27 = ((com.yunke.rpa.uni.UiObject) v3_26);
                                                                    if (v3_27 == null) {
                                                                        Object v3_32 = com.yunke.rpa.api.By.a.R0("发消息").m(v0_12);
                                                                        v7.d = 12;
                                                                        v3_33 = v3_32.l0(v13_0, v7);
                                                                        if (v3_33 != v1_2) {
                                                                            Object v3_34 = ((com.yunke.rpa.uni.UiObject) v3_33);
                                                                            if (v3_34 == null) {
                                                                                String v0_14 = com.yunke.rpa.api.By.a.R0("添加为联系人").m(v0_12);
                                                                                v7.d = 15;
                                                                                v0_4 = v0_14.l0(v13_0, v7);
                                                                                if (v0_4 != v1_2) {
                                                                                    if (((com.yunke.rpa.uni.UiObject) v0_4) == null) {
                                                                                        return "点击添加异常";
                                                                                    } else {
                                                                                        return v20_1;
                                                                                    }
                                                                                } else {
                                                                                    return v1_2;
                                                                                }
                                                                            } else {
                                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---editPhoneAndAdd----当前手机号已经是好友");
                                                                                v7.d = 13;
                                                                                if (com.yunke.rpa.uni.UiObject.C(v3_34, 0, 1, 0, v7, 5, 0) != v1_2) {
                                                                                    v7.d = 14;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                                                    } else {
                                                                                        return v1_2;
                                                                                    }
                                                                                } else {
                                                                                    return v1_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v1_2;
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---editPhoneAndAdd----对方同时使用微信和企业微信");
                                                                        v7.d = 11;
                                                                        v3_28 = com.yunke.helper.script.util.WeworkScriptUtil.a.q(v3_27, v7);
                                                                        if (v3_28 != v1_2) {
                                                                            Object v3_29 = ((String) v3_28);
                                                                            if (v3_29 == null) {
                                                                            } else {
                                                                                return v3_29;
                                                                            }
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
                                                            Object v3_17 = com.yunke.rpa.api.By.a.q(v0_12).n0("客户详情");
                                                            v7.d = 8;
                                                            v3_19 = v3_17.l0(500, v7);
                                                            if (v3_19 != v1_2) {
                                                                if (((com.yunke.rpa.uni.UiObject) v3_19) != null) {
                                                                } else {
                                                                    return "网络异常查找失败";
                                                                }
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
                                                return "添加字体查找失败";
                                            }
                                        } else {
                                            v7.d = 5;
                                            v0_12 = "android.widget.TextView";
                                            v20_1 = 0;
                                            v13_0 = 2000;
                                            if (com.yunke.rpa.uni.UiObject.C(v3_4, 0, 1, 0, v7, 5, 0) != v1_2) {
                                                v3_5 = kotlin.Unit.INSTANCE;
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
                            }
                        } else {
                            String v0_3 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框");
                            v7.a = v3_41;
                            v7.d = 2;
                            v0_4 = v0_3.l0(1000, v7);
                            if (v0_4 != v1_2) {
                                v0_5 = ((com.yunke.rpa.uni.UiObject) v0_4);
                            } else {
                                return v1_2;
                            }
                        }
                    } else {
                        return v1_2;
                    }
                }
            case 1:
                v3_41 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v3_41 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_14 = v0_4;
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_19 = v0_4;
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_26 = v0_4;
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_28 = v0_4;
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_33 = v0_4;
                v0_12 = "android.widget.TextView";
                v20_1 = 0;
                v13_0 = 2000;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v20_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "发消息";
    }

    public final com.yunke.rpa.uni.UiObject w(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        int v0_4 = com.blankj.utilcode.util.g1.g();
        long v2_5 = new StringBuilder();
        v2_5.append("----height--");
        v2_5.append(v0_4);
        com.yunke.util.LogUtils.a.c(v2_5.toString());
        return com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.n(0, ((v0_4 * 3) / 4), com.blankj.utilcode.util.g1.d(), v0_4).m("TextView").n0(p6), 0, 1, 0);
    }

    public final Object x(String p6, long p7, kotlin.coroutines.Continuation p9)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.blankj.utilcode.util.g1.g();
        int v2_3 = new StringBuilder();
        v2_3.append("----height--");
        v2_3.append(v0_0);
        com.yunke.util.LogUtils.a.c(v2_3.toString());
        return com.yunke.rpa.api.By.a.n(0, ((v0_0 * 3) / 4), com.blankj.utilcode.util.g1.d(), v0_0).m("TextView").n0(p6).l0(p7, p9);
    }

    public final com.yunke.rpa.uni.UiObject z()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.blankj.utilcode.util.g1.g();
        int v2_4 = new StringBuilder();
        v2_4.append("----height--");
        v2_4.append(v0_0);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        return com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.n(0, 0, (com.blankj.utilcode.util.g1.d() - 100), (v0_0 / 5)).m("TextView"), 0, 1, 0);
    }
}
