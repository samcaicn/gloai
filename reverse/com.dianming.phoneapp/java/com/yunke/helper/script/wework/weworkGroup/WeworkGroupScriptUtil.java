package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupScriptUtil {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil a;
    public static final int b;

    static WeworkGroupScriptUtil()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil();
        return;
    }

    private WeworkGroupScriptUtil()
    {
        return;
    }

    public static synthetic Object D(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.C(p1, p2, p3);
    }

    private final Object E(java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        if ((p5 != null) && (!p5.isEmpty())) {
            Object v0_0;
            java.util.Iterator v5_1 = p5.iterator();
            if (v5_1.hasNext()) {
                v0_0 = v5_1.next();
                if (v5_1.hasNext()) {
                    int v1_4 = ((com.yunke.rpa.uni.UiObject) v0_0).l().right;
                    do {
                        boolean v2_0 = v5_1.next();
                        int v3_3 = ((com.yunke.rpa.uni.UiObject) v2_0).l().right;
                        if (v1_4 < v3_3) {
                            v0_0 = v2_0;
                            v1_4 = v3_3;
                        }
                    } while(v5_1.hasNext());
                }
            } else {
                v0_0 = 0;
            }
            Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_0);
            if (v0_2 != null) {
                return v0_2;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object F(kotlin.coroutines.Continuation p7)
    {
        String v0_3;
        if (!(p7 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r) p7);
            String v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_3.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(String v3_0), 0, 1, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            String v0_8 = com.yunke.helper.script.Script.a.n();
            String v1_4 = v7_8.size();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("listSize=");
            v2_3.append(v1_4);
            com.yunke.util.j.a(v0_8, v2_3.toString());
            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v7_8));
        } else {
            return 0;
        }
    }

    private final Object G(java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        if ((p5 != null) && (!p5.isEmpty())) {
            Object v0_0;
            java.util.Iterator v5_1 = p5.iterator();
            if (v5_1.hasNext()) {
                v0_0 = v5_1.next();
                if (v5_1.hasNext()) {
                    int v1_4 = ((com.yunke.rpa.uni.UiObject) v0_0).l().top;
                    do {
                        boolean v2_0 = v5_1.next();
                        int v3_3 = ((com.yunke.rpa.uni.UiObject) v2_0).l().top;
                        if (v1_4 > v3_3) {
                            v0_0 = v2_0;
                            v1_4 = v3_3;
                        }
                    } while(v5_1.hasNext());
                }
            } else {
                v0_0 = 0;
            }
            Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_0);
            if (v0_2 != null) {
                return v0_2;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static synthetic Object L(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.K(p1, p2, p3);
    }

    public static synthetic Object N(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.M(p1, p2, p3);
    }

    public static synthetic Object P(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, String p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "消息";
        }
        return p0.O(p1, p2);
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.E(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.G(p1, p2);
    }

    public static final synthetic Object e(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, String p1, boolean p2, android.graphics.Rect p3, kotlin.coroutines.Continuation p4)
    {
        return p0.p0(p1, p2, p3, p4);
    }

    public static final synthetic Object f(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q0(p1, p2);
    }

    public static synthetic Object j(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.i(p1, p2);
    }

    public static synthetic Object k0(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        return p0.j0(p1, p2);
    }

    public static synthetic Object l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.k(p1, p2, p3);
    }

    public static synthetic Object o(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        return p0.n(p1, p2);
    }

    public static synthetic Object o0(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p14, String p15, int p16, int p17, int p18, java.util.List p19, java.util.List p20, java.util.List p21, String p22, Boolean p23, java.util.List p24, kotlin.coroutines.Continuation p25, int p26, Object p27)
    {
        int v4;
        if ((p26 & 2) == 0) {
            v4 = p16;
        } else {
            v4 = 40;
        }
        int v6;
        if ((p26 & 8) == 0) {
            v6 = p18;
        } else {
            v6 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.k();
        }
        java.util.List v8;
        if ((p26 & 32) == 0) {
            v8 = p20;
        } else {
            v8 = 0;
        }
        java.util.List v9;
        if ((p26 & 64) == 0) {
            v9 = p21;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p26 & 128) == 0) {
            v10 = p22;
        } else {
            v10 = "";
        }
        Boolean v11;
        if ((p26 & 256) == 0) {
            v11 = p23;
        } else {
            v11 = Boolean.FALSE;
        }
        int v5;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_1;
        java.util.List v7;
        java.util.List v12;
        String v3;
        kotlin.coroutines.Continuation v13;
        if ((p26 & 512) == 0) {
            v12 = p24;
            v2_1 = p14;
            v3 = p15;
            v5 = p17;
            v7 = p19;
            v13 = p25;
        } else {
            v12 = 0;
            v3 = p15;
            v5 = p17;
            v7 = p19;
            v13 = p25;
            v2_1 = p14;
        }
        return v2_1.n0(v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13);
    }

    private final Object p0(String p12, boolean p13, android.graphics.Rect p14, kotlin.coroutines.Continuation p15)
    {
        StringBuilder v0_5;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s0)) {
            v0_5 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s0(this, p15);
        } else {
            v0_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s0) p15);
            Object v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s0) p15).c;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s0) p15).c = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s0 v5 = v0_5;
        int v15_2 = v5.a;
        StringBuilder v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_5 = v5.c;
        if (v1_5 == null) {
            kotlin.ResultKt.throwOnFailure(v15_2);
            int v15_1 = 0;
            Object v1_1 = 0;
            int v14_10 = com.yunke.rpa.uni.BySelector.J(com.yunke.rpa.api.By.a.q("ImageView").w0(1).h(p14.right, (p14.top - (p14.height() / 2)), com.blankj.utilcode.util.g1.i(), (p14.bottom + (p14.height() / 2))), 0, 1, 0);
            if ((v14_10 != 0) && (v14_10.size() >= 2)) {
                int v4_6;
                int v3_9 = v14_10.iterator();
                if (v3_9.hasNext()) {
                    v4_6 = v3_9.next();
                    if (v3_9.hasNext()) {
                        int v6_10 = ((com.yunke.rpa.uni.UiObject) v4_6).l().width();
                        do {
                            int v7_3 = v3_9.next();
                            int v10_3 = ((com.yunke.rpa.uni.UiObject) v7_3).l().width();
                            if (v6_10 < v10_3) {
                                v4_6 = v7_3;
                                v6_10 = v10_3;
                            }
                        } while(v3_9.hasNext());
                    }
                } else {
                    v4_6 = 0;
                }
                int v4_7 = ((com.yunke.rpa.uni.UiObject) v4_6);
                if (v4_7 != 0) {
                    int v7_5 = v14_10.iterator();
                    if (v7_5.hasNext()) {
                        v1_1 = v7_5.next();
                        if (v7_5.hasNext()) {
                            int v14_1 = ((com.yunke.rpa.uni.UiObject) v1_1).l().width();
                            do {
                                int v3_0 = v7_5.next();
                                int v6_3 = ((com.yunke.rpa.uni.UiObject) v3_0).l().width();
                                if (v14_1 > v6_3) {
                                    v1_1 = v3_0;
                                    v14_1 = v6_3;
                                }
                            } while(v7_5.hasNext());
                        }
                    }
                    Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    if (v1_2 != null) {
                        if (v1_2.l().centerX() > v4_7.l().centerX()) {
                            v15_1 = 1;
                        }
                        int v3_4;
                        int v14_5 = com.yunke.helper.script.Script.a.n();
                        if (v15_1 == 0) {
                            v3_4 = "当前是关闭状态";
                        } else {
                            v3_4 = "当前是开启状态";
                        }
                        int v6_4 = v4_7.getViewIdResourceName();
                        Object v1_3 = v1_2.getViewIdResourceName();
                        int v7_1 = new StringBuilder();
                        v7_1.append("----setSwitchStatusByImage---");
                        v7_1.append(p12);
                        v7_1.append("--");
                        v7_1.append(v3_4);
                        v7_1.append("--大图=");
                        v7_1.append(v6_4);
                        v7_1.append("-小图=");
                        v7_1.append(v1_3);
                        com.yunke.util.j.c(v14_5, v7_1.toString());
                        if (v15_1 != p13) {
                            v5.c = 1;
                            if (com.yunke.rpa.uni.UiObject.C(v4_7, 0, 1, 0, v5, 4, 0) != v0_1) {
                                v5.c = 2;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v5) == v0_1) {
                                    return v0_1;
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                int v14_6;
                String v13_2 = com.yunke.helper.script.Script.a.n();
                if (v14_10 == 0) {
                    v14_6 = 0;
                } else {
                    v14_6 = v14_10.size();
                }
                StringBuilder v0_3 = new StringBuilder();
                v0_3.append("----setSwitchStatusByImage---");
                v0_3.append(p12);
                v0_3.append("--开关图片未找到-");
                v0_3.append(v14_6);
                com.yunke.util.j.c(v13_2, v0_3.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_5 == 1) {
                kotlin.ResultKt.throwOnFailure(v15_2);
            } else {
                if (v1_5 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v15_2);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static synthetic Object q(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        return p0.p(p1, p2);
    }

    private final Object q0(com.yunke.rpa.uni.UiObject p14, kotlin.coroutines.Continuation p15)
    {
        String v0_6;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t0)) {
            v0_6 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t0(this, p15);
        } else {
            v0_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t0) p15);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t0) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t0) p15).g = (v1_2 - -2147483648);
            }
        }
        Boolean v8_0;
        Boolean v2_2;
        Boolean v14_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t0 v7_2;
        Boolean v2_0;
        int v15_13;
        int v15_3 = v0_6.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v2_1 = v0_6.g;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_3);
            v0_6.a = p14;
            v0_6.g = 1;
            v15_3 = this.w(v0_6);
            if (v15_3 != v1_1) {
                if ((!((Boolean) v15_3).booleanValue()) || (!p14.D0(0, 1))) {
                    if (!p14.D0(0, 1)) {
                        v2_2 = 3;
                        v15_13 = 0;
                        if (v15_13 >= v2_2) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "3次重试后仍无法滑动，已到底");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            v0_6.a = p14;
                            v0_6.b = v2_2;
                            v0_6.c = v15_13;
                            v0_6.d = v15_13;
                            v0_6.g = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_6) != v1_1) {
                                v8_0 = p14;
                                v14_1 = v15_13;
                                v7_2 = v2_2;
                                v2_0 = v14_1;
                                int v15_2 = com.yunke.helper.script.Script.a.n();
                                String v9_0 = (v14_1 + 1);
                                String v10_1 = new StringBuilder();
                                v10_1.append("滑动失败，第");
                                v10_1.append(v9_0);
                                v10_1.append("次重试");
                                com.yunke.util.j.a(v15_2, v10_1.toString());
                                v0_6.a = v8_0;
                                v0_6.b = v7_2;
                                v0_6.c = v2_0;
                                v0_6.d = v14_1;
                                v0_6.g = 3;
                                v15_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.w(v0_6);
                                if (v15_3 == v1_1) {
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_1 == 1) {
                p14 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
            } else {
                if (v2_1 == 2) {
                    v14_1 = v0_6.d;
                    v2_0 = v0_6.c;
                    v7_2 = v0_6.b;
                    v8_0 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                    kotlin.ResultKt.throwOnFailure(v15_3);
                } else {
                    if (v2_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v14_1 = v0_6.d;
                        v2_0 = v0_6.c;
                        v7_2 = v0_6.b;
                        v8_0 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                        kotlin.ResultKt.throwOnFailure(v15_3);
                        int v15_15 = v14_1;
                        p14 = v8_0;
                        if ((!((Boolean) v15_3).booleanValue()) || (!p14.D0(0, 1))) {
                            if (!p14.D0(0, 1)) {
                                v15_13 = (v2_0 + 1);
                                v2_2 = v7_2;
                            } else {
                                Boolean v14_3 = com.yunke.helper.script.Script.a.n();
                                int v15_5 = (v15_15 + 1);
                                String v0_2 = new StringBuilder();
                                v0_2.append("第");
                                v0_2.append(v15_5);
                                v0_2.append("次重试滑动成功");
                                com.yunke.util.j.a(v14_3, v0_2.toString());
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        } else {
                            Boolean v14_6 = com.yunke.helper.script.Script.a.n();
                            int v15_7 = (v15_15 + 1);
                            String v0_4 = new StringBuilder();
                            v0_4.append("第");
                            v0_4.append(v15_7);
                            v0_4.append("次重试滑动成功");
                            com.yunke.util.j.a(v14_6, v0_4.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object w(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n) p11);
            long v1_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n) p11).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n) p11).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n v5 = v0_3;
        Boolean v11_1 = v5.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v5.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_4 = com.yunke.rpa.api.By.a.R0("我知道了").w0(1);
            v5.c = 1;
            v11_1 = v11_4.l0(800, v5);
            if (v11_1 != v0_1) {
                long v1_4 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_4 != 0) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "检测到阻断弹窗，点击我知道了");
                    v5.c = 2;
                    if (com.yunke.rpa.uni.UiObject.C(v1_4, 0, 1, 0, v5, 4, 0) != v0_1) {
                        v5.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v5) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static synthetic Object y(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil p6, String p7, String p8, boolean p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = "";
        }
        return p6.x(p7, p8, p9, p10, p11);
    }

    public final Object A(java.util.List p13, kotlin.coroutines.Continuation p14)
    {
        int v14_0 = p13.size();
        com.yunke.rpa.uni.UiObject v1_3 = 0;
        while(true) {
            String v10_0;
            String v5 = "";
            if (v1_3 >= v14_0) {
                v10_0 = "";
            } else {
                int v7_7;
                com.yunke.rpa.uni.UiObject v6_1 = ((com.yunke.rpa.uni.UiObject) p13.get(v1_3));
                int v7_1 = v6_1.getText();
                if (v7_1 == 0) {
                    v7_7 = "";
                } else {
                    v7_7 = v7_1.toString();
                    if (v7_7 == 0) {
                    }
                }
                if (kotlin.text.StringsKt.contains$default(v7_7, "＠", 0, 2, 0)) {
                    break;
                }
                v1_3++;
            }
            if (android.text.TextUtils.isEmpty(v10_0)) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到包含@的节点，使用时间位置识别名称");
                int v14_15 = p13.iterator();
                while (v14_15.hasNext()) {
                    int v7_13;
                    com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.rpa.uni.UiObject) v14_15.next());
                    int v7_12 = v1_6.getText();
                    if (v7_12 == 0) {
                        v7_13 = "";
                    } else {
                        v7_13 = v7_12.toString();
                        if (v7_13 == 0) {
                        }
                    }
                    if (new kotlin.text.Regex("\\d{1,2}-\\d{1,2}").matches(v7_13)) {
                        int v14_17 = com.yunke.helper.script.Script.a.n();
                        int v8_9 = new StringBuilder();
                        v8_9.append("找到时间节点: ");
                        v8_9.append(v7_13);
                        com.yunke.util.j.a(v14_17, v8_9.toString());
                    }
                    int v14_1 = 2147483647;
                    if (v1_6 == null) {
                        String v13_1 = p13.iterator();
                        com.yunke.rpa.uni.UiObject v1_0 = 0;
                        while (v13_1.hasNext()) {
                            int v7_3;
                            com.yunke.rpa.uni.UiObject v6_4 = ((com.yunke.rpa.uni.UiObject) v13_1.next());
                            int v7_2 = v6_4.getText();
                            if (v7_2 == 0) {
                                v7_3 = "";
                            } else {
                                v7_3 = v7_2.toString();
                                if (v7_3 == 0) {
                                }
                            }
                            if ((v7_3.length() != 0) && (!kotlin.text.StringsKt.contains$default(v7_3, "＠", 0, 2, 0))) {
                                int v7_6 = v6_4.l().top;
                                if (v7_6 < v14_1) {
                                    v1_0 = v6_4;
                                    v14_1 = v7_6;
                                }
                            }
                        }
                        if (v1_0 != null) {
                            String v13_2 = v1_0.getText();
                            if (v13_2 != null) {
                                String v13_3 = v13_2.toString();
                                if (v13_3 != null) {
                                    v5 = v13_3;
                                }
                            }
                            String v13_5 = com.yunke.helper.script.Script.a.n();
                            int v14_3 = new StringBuilder();
                            v14_3.append("使用最顶部第一个作为名称: ");
                            v14_3.append(v5);
                            com.yunke.util.j.a(v13_5, v14_3.toString());
                            return v5;
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject v1_2 = v1_6.l().bottom;
                        String v13_6 = p13.iterator();
                        int v7_8 = 0;
                        while (v13_6.hasNext()) {
                            int v9_2;
                            int v8_3 = ((com.yunke.rpa.uni.UiObject) v13_6.next());
                            int v9_1 = v8_3.getText();
                            if (v9_1 == 0) {
                                v9_2 = "";
                            } else {
                                v9_2 = v9_1.toString();
                                if (v9_2 == 0) {
                                }
                            }
                            if ((v9_2.length() != 0) && ((!kotlin.text.StringsKt.contains$default(v9_2, "＠", 0, 2, 0)) && (!new kotlin.text.Regex("\\d{1,2}-\\d{1,2}").matches(v9_2)))) {
                                int v9_5 = v8_3.l().top;
                                if (v9_5 > v1_2) {
                                    int v9_6 = (v9_5 - v1_2);
                                    if (v9_6 < v14_1) {
                                        v7_8 = v8_3;
                                        v14_1 = v9_6;
                                    }
                                }
                            }
                        }
                        if (v7_8 != 0) {
                            String v13_7 = v7_8.getText();
                            if (v13_7 != null) {
                                String v13_8 = v13_7.toString();
                                if (v13_8 != null) {
                                    v5 = v13_8;
                                }
                            }
                            String v13_10 = com.yunke.helper.script.Script.a.n();
                            int v14_6 = new StringBuilder();
                            v14_6.append("根据时间位置找到名称: ");
                            v14_6.append(v5);
                            com.yunke.util.j.a(v13_10, v14_6.toString());
                            return v5;
                        }
                    }
                }
                v1_6 = 0;
            }
            return v10_0;
        }
        int v14_9 = v6_1.l().bottom;
        com.yunke.rpa.uni.UiObject v6_6 = v6_1.l().top;
        int v7_11 = ((v6_6 + v14_9) / 2);
        int v14_11 = ((v14_9 - v6_6) / 2);
        com.yunke.rpa.uni.UiObject v6_7 = p13.size();
        int v8_4 = 0;
        while (v8_4 < v6_7) {
            if (v8_4 != v1_3) {
                int v9_8 = ((com.yunke.rpa.uni.UiObject) p13.get(v8_4));
                String v10_1 = v9_8.getText();
                if (v10_1 == null) {
                    v10_0 = "";
                } else {
                    v10_0 = v10_1.toString();
                    if (v10_0 == null) {
                    }
                }
                if ((!kotlin.text.StringsKt.contains$default(v10_0, "＠", 0, 2, 0)) && (Math.abs((((v9_8.l().top + v9_8.l().bottom) / 2) - v7_11)) <= v14_11)) {
                }
            }
            v8_4++;
        }
    }

    public final Object B(java.util.List p28, kotlin.coroutines.Continuation p29)
    {
        kotlin.Unit v2_1;
        if (!(p29 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p) p29);
            Object v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p) p29).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p) p29).i = (v3_2 - -2147483648);
            }
        }
        kotlin.Unit v11_23;
        int v8_18;
        int v8_1;
        Object v1_17;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v0_7;
        Object v4_0;
        kotlin.Unit v11_7;
        int v8_4;
        Object v1_2;
        Object v1_3;
        kotlin.Unit v11_10;
        int v8_6;
        Object v1_4;
        Object v4_5;
        int v9_1;
        int v8_9;
        Object v4_9;
        int v9_3;
        kotlin.Unit v11_15;
        kotlin.Unit v14_1;
        Object v1_10;
        kotlin.Unit v11_1;
        int v7_0;
        kotlin.Unit v14_4;
        int v9_7;
        kotlin.Unit v11_3;
        int v7_2;
        int v9_10;
        Object v1_1 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v6_0 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v2_1.a = this;
                v1_2 = p28;
                v2_1.b = p28;
                v2_1.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(6000, v2_1) != v3_1) {
                    v7_2 = this;
                    v4_0 = v1_2.size();
                    v9_10 = v1_2;
                    v1_3 = 0;
                    if (v1_3 >= v4_0) {
                        v2_1.a = v7_2;
                        v1_4 = 0;
                        v2_1.b = 0;
                        v2_1.c = 0;
                        v2_1.i = 19;
                        if (kotlinx.coroutines.DelayKt.delay(5000, v2_1) != v3_1) {
                            v4_5 = v7_2;
                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v0_6 = com.yunke.rpa.api.By.a.q("TextView").o0("确定").w0(1);
                            v2_1.a = v4_5;
                            v2_1.i = 20;
                            v0_7 = v0_6.l0(3000, v2_1);
                            if (v0_7 != v3_1) {
                                int v8_14 = v2_1;
                                kotlin.Unit v2_4 = v4_5;
                                Object v4_7 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                if (v4_7 == null) {
                                    v11_15 = v1_4;
                                    if (v11_15 != null) {
                                        return "";
                                    } else {
                                        return "没找到确定按钮";
                                    }
                                } else {
                                    v8_14.a = v2_4;
                                    v8_14.i = 21;
                                    if (com.yunke.rpa.uni.UiObject.C(v4_7, 0, 1, 0, v8_14, 4, 0) != v3_1) {
                                        v4_9 = v2_4;
                                        v2_1 = v8_14;
                                        v2_1.a = v4_9;
                                        v2_1.i = 22;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签点击确定按钮--findAllLabel");
                                            v11_15 = kotlin.Unit.INSTANCE;
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                }
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        v8_9 = ((com.yunke.common.net.entity.GroupFriendsEntity) v9_10.get(v1_3)).getNickname();
                        kotlin.Unit v11_17 = com.yunke.helper.script.Script.a.n();
                        kotlin.Unit v14_8 = new StringBuilder();
                        v14_8.append("开始查询标签labelIndex=");
                        v14_8.append(v1_3);
                        com.yunke.util.j.c(v11_17, v14_8.toString());
                        kotlin.Unit v11_19 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        kotlin.Unit v14_11 = new StringBuilder();
                        v14_11.append("开始查询标签");
                        v14_11.append(v8_9);
                        v11_19.f(v14_11.toString());
                        v2_1.a = v7_2;
                        v2_1.b = v9_10;
                        v2_1.c = v8_9;
                        v2_1.e = v1_3;
                        v2_1.f = v4_0;
                        v2_1.i = 2;
                        kotlin.Unit v11_21 = v7_2.t(v2_1);
                        if (v11_21 != v3_1) {
                            v7_0 = v1_3;
                            v1_1 = v11_21;
                            v11_10 = v7_2;
                            if (((String) v1_1) == null) {
                                v2_1.a = v11_10;
                                v2_1.b = v9_10;
                                v2_1.c = v8_9;
                                v2_1.d = 0;
                                v2_1.e = v7_0;
                                v2_1.f = v4_0;
                                v2_1.i = 14;
                                if (kotlinx.coroutines.DelayKt.delay(4000, v2_1) != v3_1) {
                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v0_33 = com.yunke.helper.script.Script.a.n();
                                    Object v1_31 = new StringBuilder();
                                    v1_31.append("查询标签");
                                    v1_31.append(v8_9);
                                    com.yunke.util.j.c(v0_33, v1_31.toString());
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_9, "labelName");
                                    v2_1.a = v11_10;
                                    v2_1.b = v9_10;
                                    v2_1.c = v8_9;
                                    v2_1.e = v7_0;
                                    v2_1.f = v4_0;
                                    v2_1.i = 15;
                                    v1_1 = v11_10.l0(v8_9, v2_1);
                                    if (v1_1 != v3_1) {
                                        if (((String) v1_1) == null) {
                                            v2_1.a = v11_10;
                                            v2_1.b = v9_10;
                                            v2_1.c = v8_9;
                                            v2_1.e = v7_0;
                                            v2_1.f = v4_0;
                                            v2_1.i = 17;
                                            if (kotlinx.coroutines.DelayKt.delay(6000, v2_1) != v3_1) {
                                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v0_39 = com.yunke.helper.script.Script.a.n();
                                                Object v1_37 = new StringBuilder();
                                                v1_37.append("查询标签");
                                                v1_37.append(v8_9);
                                                v1_37.append("完成");
                                                com.yunke.util.j.c(v0_39, v1_37.toString());
                                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v0_41 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                Object v1_40 = new StringBuilder();
                                                v1_40.append("查询标签");
                                                v1_40.append(v8_9);
                                                v1_40.append("完成");
                                                v0_41.f(v1_40.toString());
                                                if (v7_0 != (v9_10.size() - 1)) {
                                                    v8_18 = v11_10;
                                                } else {
                                                    v2_1.a = v11_10;
                                                    v2_1.b = v9_10;
                                                    v2_1.c = 0;
                                                    v2_1.e = v7_0;
                                                    v2_1.f = v4_0;
                                                    v2_1.i = 18;
                                                    if (kotlinx.coroutines.DelayKt.delay(6000, v2_1) != v3_1) {
                                                        v8_18 = v11_10;
                                                        v11_23 = v9_10;
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "在等6秒，防止筛选慢");
                                                        v9_10 = v11_23;
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_9, "labelName");
                                            v2_1.a = v11_10;
                                            v2_1.b = v9_10;
                                            v2_1.c = v8_9;
                                            v2_1.e = v7_0;
                                            v2_1.f = v4_0;
                                            v2_1.i = 16;
                                            v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.l0(v8_9, v2_1);
                                            if (v1_1 != v3_1) {
                                                Object v1_35 = ((String) v1_1);
                                                if (v1_35 == null) {
                                                } else {
                                                    return v1_35;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            } else {
                                v2_1.a = v11_10;
                                v2_1.b = v9_10;
                                v2_1.c = v8_9;
                                v2_1.e = v7_0;
                                v2_1.f = v4_0;
                                v2_1.i = 3;
                                if (kotlinx.coroutines.DelayKt.delay(4000, v2_1) != v3_1) {
                                    v2_1.a = v11_10;
                                    v2_1.b = v9_10;
                                    v2_1.c = v8_9;
                                    v2_1.e = v7_0;
                                    v2_1.f = v4_0;
                                    v2_1.i = 4;
                                    v1_1 = com.yunke.helper.script.util.WeworkScriptUtil.a.H("根据标签筛选", v2_1);
                                    if (v1_1 != v3_1) {
                                        com.yunke.rpa.uni.BySelector v16_1 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                        if (v16_1 == null) {
                                            v1_10 = 0;
                                            com.yunke.rpa.uni.BySelector v16_2 = com.yunke.rpa.api.By.a.q("EditText").w0(v6_0);
                                            v2_1.a = v11_10;
                                            v2_1.b = v9_10;
                                            v2_1.c = v8_9;
                                            v2_1.d = v1_10;
                                            v2_1.e = v7_0;
                                            v2_1.f = v4_0;
                                            v2_1.i = 7;
                                            Object v19_1 = v2_1;
                                            kotlin.Unit v2_6 = com.yunke.rpa.uni.BySelector.m0(v16_2, 0, v19_1, 1, 0);
                                            if (v2_6 != v3_1) {
                                                v14_4 = v11_10;
                                                v11_7 = v9_10;
                                                v9_7 = v8_9;
                                                v8_6 = v1_10;
                                                v1_1 = v2_6;
                                                v2_1 = v19_1;
                                                v1_17 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                if (v1_17 != null) {
                                                    Object v12_2;
                                                    String v15_6 = com.yunke.helper.script.Script.a.n();
                                                    if (v8_6 != 0) {
                                                        v12_2 = 0;
                                                    } else {
                                                        v12_2 = v6_0;
                                                    }
                                                    int v13;
                                                    if (v1_17 != null) {
                                                        v13 = 0;
                                                    } else {
                                                        v13 = v6_0;
                                                    }
                                                    StringBuilder v6_3 = new StringBuilder();
                                                    v6_3.append("标签");
                                                    v6_3.append(v12_2);
                                                    v6_3.append("----");
                                                    v6_3.append(v13);
                                                    com.yunke.util.j.c(v15_6, v6_3.toString());
                                                    if ((v1_17 != null) && (v8_6 == 0)) {
                                                        v8_9 = v9_7;
                                                        v9_10 = v11_7;
                                                        v11_10 = v14_4;
                                                    } else {
                                                        v2_1.a = v14_4;
                                                        v2_1.b = v11_7;
                                                        v2_1.c = v9_7;
                                                        v2_1.d = 0;
                                                        v2_1.e = v7_0;
                                                        v2_1.f = v4_0;
                                                        v2_1.i = 9;
                                                        v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.t(v2_1);
                                                        if (v1_1 != v3_1) {
                                                            v8_4 = v9_7;
                                                            v9_1 = v11_7;
                                                            v11_1 = v14_4;
                                                            Object v1_24 = ((String) v1_1);
                                                            if (v1_24 == null) {
                                                                v14_4 = v11_1;
                                                                v11_7 = v9_1;
                                                                v9_7 = v8_4;
                                                            } else {
                                                                v2_1.a = v11_1;
                                                                v2_1.b = v9_1;
                                                                v2_1.c = v8_4;
                                                                v2_1.d = v1_24;
                                                                v2_1.e = v7_0;
                                                                v2_1.f = v4_0;
                                                                v2_1.i = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(4000, v2_1) != v3_1) {
                                                                    v14_1 = v11_1;
                                                                    v11_3 = v9_1;
                                                                    v9_3 = v8_4;
                                                                    v8_1 = v1_24;
                                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v0_25 = com.yunke.rpa.api.By.a.X("com.tencent.wework:id/nlq").w0(1);
                                                                    v2_1.a = v14_1;
                                                                    v2_1.b = v11_3;
                                                                    v2_1.c = v9_3;
                                                                    v2_1.d = v8_1;
                                                                    v2_1.e = v7_0;
                                                                    v2_1.f = v4_0;
                                                                    v2_1.i = 11;
                                                                    v1_1 = v0_25.l0(2000, v2_1);
                                                                    if (v1_1 != v3_1) {
                                                                        Object v19_4 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                        if (v19_4 != null) {
                                                                            v2_1.a = v14_1;
                                                                            v2_1.b = v11_3;
                                                                            v2_1.c = v9_3;
                                                                            v2_1.d = 0;
                                                                            v2_1.e = v7_0;
                                                                            v2_1.f = v4_0;
                                                                            v2_1.i = 12;
                                                                            Object v23 = v2_1;
                                                                            if (com.yunke.rpa.uni.UiObject.C(v19_4, 0, 1, 0, v23, 4, 0) != v3_1) {
                                                                                v8_4 = v9_3;
                                                                                v9_1 = v11_3;
                                                                                v11_1 = v14_1;
                                                                                v2_1 = v23;
                                                                                v2_1.a = v11_1;
                                                                                v2_1.b = v9_1;
                                                                                v2_1.c = v8_4;
                                                                                v2_1.e = v7_0;
                                                                                v2_1.f = v4_0;
                                                                                v2_1.i = 13;
                                                                                if (kotlinx.coroutines.DelayKt.delay(4000, v2_1) != v3_1) {
                                                                                } else {
                                                                                    return v3_1;
                                                                                }
                                                                            } else {
                                                                                return v3_1;
                                                                            }
                                                                        } else {
                                                                            return v8_1;
                                                                        }
                                                                    } else {
                                                                        return v3_1;
                                                                    }
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.rpa.uni.BySelector v16_3 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框").w0(v6_0);
                                                    v2_1.a = v14_4;
                                                    v2_1.b = v11_7;
                                                    v2_1.c = v9_7;
                                                    v2_1.d = v8_6;
                                                    v2_1.e = v7_0;
                                                    v2_1.f = v4_0;
                                                    v2_1.i = 8;
                                                    Object v19_2 = v2_1;
                                                    v1_1 = com.yunke.rpa.uni.BySelector.m0(v16_3, 0, v19_2, 1, 0);
                                                    if (v1_1 != v3_1) {
                                                        v2_1 = v19_2;
                                                        v1_17 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "根据标签筛选,点击下");
                                            v2_1.a = v11_10;
                                            v2_1.b = v9_10;
                                            v2_1.c = v8_9;
                                            v2_1.e = v7_0;
                                            v2_1.f = v4_0;
                                            v2_1.i = 5;
                                            int v20_0 = v2_1;
                                            if (com.yunke.rpa.uni.UiObject.C(v16_1, 0, 1, 0, v20_0, 4, 0) != v3_1) {
                                                v2_1 = v20_0;
                                                v2_1.a = v11_10;
                                                v2_1.b = v9_10;
                                                v2_1.c = v8_9;
                                                v2_1.e = v7_0;
                                                v2_1.f = v4_0;
                                                v2_1.i = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(5000, v2_1) != v3_1) {
                                                    v1_10 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    return v3_1;
                }
            case 1:
                Object v4_3 = ((java.util.List) v2_1.b);
                v7_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v4_3;
                break;
            case 2:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_6 = ((kotlin.Unit) v2_1.d);
                v9_7 = ((String) v2_1.c);
                v11_7 = ((java.util.List) v2_1.b);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_6 = ((kotlin.Unit) v2_1.d);
                v9_7 = ((String) v2_1.c);
                v11_7 = ((java.util.List) v2_1.b);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_4 = ((String) v2_1.c);
                v9_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_1 = ((String) v2_1.d);
                v9_3 = ((String) v2_1.c);
                v11_3 = ((java.util.List) v2_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_1 = ((String) v2_1.d);
                v9_3 = ((String) v2_1.c);
                v11_3 = ((java.util.List) v2_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_4 = ((String) v2_1.c);
                v9_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_4 = ((String) v2_1.c);
                v9_1 = ((java.util.List) v2_1.b);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 15:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 16:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 17:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v8_9 = ((String) v2_1.c);
                v9_10 = ((java.util.List) v2_1.b);
                v11_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 18:
                v4_0 = v2_1.f;
                v7_0 = v2_1.e;
                v11_23 = ((java.util.List) v2_1.b);
                v8_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 19:
                v4_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_4 = 0;
                break;
            case 20:
                v4_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_7 = v1_1;
                v1_4 = 0;
                break;
            case 21:
                v4_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_3 = (v7_0 + 1);
        v7_2 = v8_18;
        v6_0 = 1;
    }

    public final Object C(String p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        Object v3_1;
        if (!(p24 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q) p24);
            com.yunke.rpa.uni.UiObject v4_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q) p24).g;
            if ((v4_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q) p24).g = (v4_12 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q v8 = v3_1;
        com.yunke.rpa.uni.UiObject v4_11;
        com.yunke.rpa.uni.UiObject v4_2;
        int v9_2;
        String v14_2;
        Object v1_17;
        int v7_1;
        Object v1_4;
        com.yunke.rpa.uni.UiObject v4_0;
        Object v2_4 = v8.e;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12 = 0;
        switch (v8.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_4);
                if (kotlin.text.StringsKt.contains$default(p22, "@", 0, 2, 0)) {
                    v8.a = this;
                    v8.b = p22;
                    v8.d = p23;
                    v8.g = 1;
                    com.yunke.rpa.uni.UiObject v4_13 = this.Q(v8);
                    if (v4_13 != v3_2) {
                        v14_2 = p22;
                        v1_17 = p23;
                        v2_4 = v4_13;
                        v4_11 = this;
                        Object v2_14 = ((com.yunke.rpa.uni.UiObject) v2_4);
                        if (v2_14 != null) {
                            int v9_0;
                            int v9_8 = kotlin.text.StringsKt.split$default(v14_2, new String[] {"@"}), 0, 2, 2, 0);
                            String v14_4 = ((String) v9_8.get(0));
                            if (1 > kotlin.collections.CollectionsKt.getLastIndex(v9_8)) {
                                v9_0 = "";
                            } else {
                                v9_0 = v9_8.get(1);
                            }
                            int v9_1 = ((String) v9_0);
                            v8.a = v4_11;
                            v8.b = v14_4;
                            v8.c = v9_1;
                            v8.d = v1_17;
                            v8.g = 2;
                            if (v2_14.O0(v14_4, 0, 1, v8) != v3_2) {
                                v9_2 = v4_11;
                                v4_0 = v9_1;
                                v7_1 = v14_4;
                                v8.a = v9_2;
                                v8.b = v7_1;
                                v8.c = v4_0;
                                v8.d = v1_17;
                                v8.g = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v8) != v3_2) {
                                    v8.a = v7_1;
                                    v8.b = v4_0;
                                    v8.c = 0;
                                    v8.d = v1_17;
                                    v8.g = 4;
                                    v2_4 = v9_2.Z(v8);
                                    if (v2_4 != v3_2) {
                                        if (!((Boolean) v2_4).booleanValue()) {
                                            if (v1_17 != null) {
                                                Object v1_3 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                                                v8.a = v7_1;
                                                v8.b = v4_0;
                                                v8.g = 5;
                                                v2_4 = v1_3.l0(3000, v8);
                                                if (v2_4 != v3_2) {
                                                    v1_4 = v4_0;
                                                    v4_2 = v7_1;
                                                    Object v2_9 = ((com.yunke.rpa.uni.UiObject) v2_4);
                                                    if (v2_9 != null) {
                                                        int v5_0 = v2_9.p();
                                                        while (v12 < v5_0) {
                                                            int v6_0 = v2_9.o(v12);
                                                            if (v6_0 != 0) {
                                                                int v7_2 = com.yunke.rpa.api.By.a;
                                                                com.yunke.rpa.uni.UiObject v13_2 = v6_0.N(v7_2.q("TextView").n0(v4_2));
                                                                int v7_5 = v6_0.N(v7_2.q("TextView").n0(v1_4));
                                                                if ((v13_2 != null) && (v7_5 != 0)) {
                                                                    v8.a = 0;
                                                                    v8.b = 0;
                                                                    v8.g = 6;
                                                                    if (com.yunke.rpa.uni.UiObject.C(v6_0, 0, 1, 0, v8, 4, 0) != v3_2) {
                                                                        v8.g = 7;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v3_2) {
                                                                            return "";
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                            v12++;
                                                        }
                                                    }
                                                    return "未找到";
                                                } else {
                                                }
                                            } else {
                                                return "";
                                            }
                                        } else {
                                            return "暂无搜索结果";
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return "搜索框查找失败";
                        }
                    } else {
                    }
                } else {
                    return "不存在@";
                }
            case 1:
                v1_17 = v8.d;
                com.yunke.rpa.uni.UiObject v4_10 = ((String) v8.b);
                String v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v8.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v14_2 = v4_10;
                v4_11 = v14_1;
                break;
            case 2:
                v1_17 = v8.d;
                v4_0 = ((String) v8.c);
                v7_1 = ((String) v8.b);
                v9_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v8.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 3:
                v1_17 = v8.d;
                v4_0 = ((String) v8.c);
                v7_1 = ((String) v8.b);
                v9_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v8.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 4:
                v1_17 = v8.d;
                v4_0 = ((String) v8.b);
                v7_1 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 5:
                v1_4 = ((String) v8.b);
                v4_2 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v2_4);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object H(android.graphics.Rect p8, boolean p9, kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s) p10);
            boolean v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$s) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v10_1 = v0_2.b;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.d;
        int v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v8_2 = com.yunke.rpa.api.By.a.q("ImageView").w0(1).h(0, p8.top, p8.left, (p8.bottom + p8.height()));
            v0_2.a = p9;
            v0_2.d = 1;
            v10_1 = v8_2.l0(1000, v0_2);
            if (v10_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p9 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v10_1);
            }
        }
        com.yunke.rpa.uni.UiObject v10_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
        if (v10_5 == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            Boolean v8_7 = com.yunke.helper.script.Script.a.n();
            String v0_3 = v10_5.G0();
            boolean v1_3 = v10_5.H();
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("----itselected-----");
            v2_5.append(v0_3);
            v2_5.append("--- it.enabled()-");
            v2_5.append(v1_3);
            com.yunke.util.j.c(v8_7, v2_5.toString());
            if (p9 == null) {
                if (!v10_5.H()) {
                    v3_0 = 1;
                }
            } else {
                v3_0 = v10_5.G0();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
        }
    }

    public final String I(int p2)
    {
        if (p2 == 1) {
            return "群公告变更";
        } else {
            if (p2 == 2) {
                return "群名称变更";
            } else {
                if (p2 == 3) {
                    return "群主转移";
                } else {
                    if (p2 == 4) {
                        return "拉人进群";
                    } else {
                        if (p2 == 5) {
                            return "踢人出群";
                        } else {
                            return "";
                        }
                    }
                }
            }
        }
    }

    public final Object J(String p20, boolean p21, kotlin.coroutines.Continuation p22)
    {
        String v3_1;
        Object v0_0 = p20;
        StringBuilder v1_0 = p21;
        if (!(p22 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t(this, p22);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t) p22);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v4_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t) p22).g;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t) p22).g = (v4_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$t v9 = v3_1;
        Object v5_5;
        Object v5_10;
        Object v5_15;
        Object v0_1;
        Object v5_6;
        Object v2_1;
        Object v2_0;
        Object v5_17;
        int v11_5;
        Object v2_2 = v9.e;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9.g) {
            case 0:
                Object v5_32;
                kotlin.ResultKt.throwOnFailure(v2_2);
                Object v2_14 = com.yunke.helper.script.Script.a.n();
                Object v5_29 = new StringBuilder();
                v5_29.append("----getGroupSettingItemStatus---");
                v5_29.append(p20);
                com.yunke.util.j.c(v2_14, v5_29.toString());
                Object v2_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                if (!p21) {
                    v5_32 = "关闭";
                } else {
                    v5_32 = "开启";
                }
                int v11_12 = new StringBuilder();
                v11_12.append("准备");
                v11_12.append(v5_32);
                v11_12.append("：");
                v11_12.append(p20);
                v2_16.f(v11_12.toString());
                v2_0 = com.blankj.utilcode.util.g1.i();
                Object v5_4 = com.yunke.rpa.api.By.a.R0(p20).m("TextView").w0(1);
                v9.a = p20;
                v9.c = p21;
                v9.d = v2_0;
                v9.g = 1;
                v5_5 = v5_4.l0(2000, v9);
                if (v5_5 != v3_2) {
                    v5_6 = ((com.yunke.rpa.uni.UiObject) v5_5);
                    if (v5_6 == null) {
                    } else {
                        int v11_3 = com.yunke.helper.script.Script.a.n();
                        int v14_2 = new StringBuilder();
                        v14_2.append("----getGroupSettingItemStatus---已找到");
                        v14_2.append(v0_0);
                        v14_2.append("--准备查找状态");
                        com.yunke.util.j.c(v11_3, v14_2.toString());
                        v9.a = v0_0;
                        v9.b = v5_6;
                        v9.c = v1_0;
                        v9.d = v2_0;
                        v9.g = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v3_2) {
                            v11_5 = v0_0;
                            v0_1 = v2_0;
                            v2_1 = v5_6.l();
                            Object v5_9 = com.yunke.rpa.api.By.a.A("true").h(v2_1.right, (v2_1.top - (v2_1.height() / 2)), v0_1, (v2_1.bottom + (v2_1.height() / 2)));
                            v9.a = v11_5;
                            v9.b = v2_1;
                            v9.c = v1_0;
                            v9.d = v0_1;
                            v9.g = 3;
                            v5_10 = v5_9.l0(100, v9);
                            if (v5_10 != v3_2) {
                                Object v5_11 = ((com.yunke.rpa.uni.UiObject) v5_10);
                                if (v5_11 == null) {
                                    Object v0_2 = com.yunke.rpa.api.By.a.A("false").h(v2_1.right, (v2_1.top - (v2_1.height() / 2)), v0_1, (v2_1.bottom + (v2_1.height() / 2)));
                                    v9.a = v11_5;
                                    v9.b = v2_1;
                                    v9.c = v1_0;
                                    v9.g = 6;
                                    Object v0_3 = v0_2.l0(100, v9);
                                    if (v0_3 != v3_2) {
                                        v5_15 = v0_3;
                                        v0_0 = v11_5;
                                        Object v5_16 = ((com.yunke.rpa.uni.UiObject) v5_15);
                                        if (v5_16 == null) {
                                            v5_17 = 0;
                                            v9.a = v0_0;
                                            v9.b = 0;
                                            v9.g = 9;
                                            v2_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.p0(v0_0, v1_0, v2_1, v9);
                                            if (v2_2 != v3_2) {
                                                if (!((Boolean) v2_2).booleanValue()) {
                                                } else {
                                                    return v5_17;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            Object v2_10 = com.yunke.helper.script.Script.a.n();
                                            int v7_3 = new StringBuilder();
                                            v7_3.append("----");
                                            v7_3.append(v0_0);
                                            v7_3.append("--当前是关闭状态");
                                            com.yunke.util.j.c(v2_10, v7_3.toString());
                                            if (v1_0 == null) {
                                                return 0;
                                            } else {
                                                v9.a = 0;
                                                v9.b = 0;
                                                v9.g = 7;
                                                if (com.yunke.rpa.uni.UiObject.C(v5_16, 0, 1, 0, v9, 4, 0) != v3_2) {
                                                    v9.g = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v3_2) {
                                                        return 0;
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            }
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    Object v0_14 = com.yunke.helper.script.Script.a.n();
                                    Object v2_11 = v5_11.getViewIdResourceName();
                                    int v7_6 = new StringBuilder();
                                    v7_6.append("----");
                                    v7_6.append(v11_5);
                                    v7_6.append("----当前是开启状态-");
                                    v7_6.append(v2_11);
                                    com.yunke.util.j.c(v0_14, v7_6.toString());
                                    if (v1_0 != null) {
                                        return 0;
                                    } else {
                                        v9.a = 0;
                                        v9.b = 0;
                                        v9.g = 4;
                                        if (com.yunke.rpa.uni.UiObject.C(v5_11, 0, 1, 0, v9, 4, 0) != v3_2) {
                                            v9.g = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v3_2) {
                                                return 0;
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    }
                                }
                            } else {
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    }
                } else {
                    return v3_2;
                }
            case 1:
                Object v0_24 = v9.d;
                v1_0 = v9.c;
                Object v5_27 = ((String) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v2_0 = v0_24;
                v0_0 = v5_27;
                v5_5 = v2_2;
                break;
            case 2:
                v0_1 = v9.d;
                v1_0 = v9.c;
                v5_6 = ((com.yunke.rpa.uni.UiObject) v9.b);
                v11_5 = ((String) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 3:
                v0_1 = v9.d;
                v1_0 = v9.c;
                Object v5_24 = ((android.graphics.Rect) v9.b);
                v11_5 = ((String) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_10 = v2_2;
                v2_1 = v5_24;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return 0;
            case 6:
                Object v0_23 = v9.c;
                StringBuilder v1_10 = ((android.graphics.Rect) v9.b);
                Object v5_22 = ((String) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v1_0 = v0_23;
                v0_0 = v5_22;
                v5_15 = v2_2;
                v2_1 = v1_10;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return 0;
            case 9:
                v0_0 = ((String) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_17 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        StringBuilder v1_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        Object v2_6 = new StringBuilder();
        v2_6.append("未找到");
        v2_6.append(v0_0);
        v2_6.append("，设置失败");
        v1_3.f(v2_6.toString());
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----getGroupSettingItemStatus---未找到");
        StringBuilder v1_7 = new StringBuilder();
        v1_7.append("未找到");
        v1_7.append(v0_0);
        v1_7.append("，设置失败");
        return v1_7.toString();
    }

    public final Object K(String p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        Object v2_1;
        if (!(p20 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u) p20);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u) p20).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u) p20).d = (v3_2 - -2147483648);
            }
        }
        Object v0_15;
        int v20_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u v8 = v2_1;
        String v1_4 = v8.b;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_5 = v8.d;
        int v11_3 = 0;
        if (v4_5 == null) {
            kotlin.ResultKt.throwOnFailure(v1_4);
            String v1_7 = com.yunke.helper.script.Script.a.n();
            com.yunke.rpa.uni.UiObject v4_7 = new StringBuilder();
            v4_7.append("----getGroupTopMore---groupName1=");
            v4_7.append(p18);
            com.yunke.util.j.c(v1_7, v4_7.toString());
            Object v0_13 = com.yunke.rpa.api.By.a.q("TextView").r0(p18);
            v8.a = p19;
            v8.d = 1;
            Object v0_14 = v0_13.l0(3000, v8);
            if (v0_14 != v2_2) {
                v1_4 = v0_14;
                v0_15 = p19;
                String v1_11 = ((com.yunke.rpa.uni.UiObject) v1_4);
                if (v1_11 != null) {
                    com.yunke.rpa.uni.UiObject v4_9 = com.yunke.helper.script.Script.a;
                    String v12_7 = v4_9.n();
                    String v13_2 = v1_11.Q0();
                    String v14_2 = new StringBuilder();
                    v14_2.append("----获取到的群名称---");
                    v14_2.append(v13_2);
                    com.yunke.util.j.c(v12_7, v14_2.toString());
                    String v12_8 = v1_11.l();
                    int v5_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").w0(1).h(v12_8.right, 0, com.blankj.utilcode.util.g1.i(), (v12_8.bottom + v12_8.height())), 0, 1, 0);
                    if (v5_7 != 0) {
                        com.yunke.rpa.uni.UiObject v4_11 = v4_9.n();
                        String v12_11 = v5_7.size();
                        String v13_7 = new StringBuilder();
                        v13_7.append("----获取到的tvList数量---");
                        v13_7.append(v12_11);
                        com.yunke.util.j.c(v4_11, v13_7.toString());
                        com.yunke.rpa.uni.UiObject v4_0 = v5_7.iterator();
                        while (v4_0.hasNext()) {
                            String v12_3 = ((com.yunke.rpa.uni.UiObject) v4_0.next());
                            String v13_1 = com.yunke.helper.script.Script.a.n();
                            String v12_4 = v12_3.getViewIdResourceName();
                            String v14_0 = v1_11.Q0();
                            StringBuilder v15_1 = new StringBuilder();
                            int v20_2 = v11_3;
                            v15_1.append("----item---");
                            v15_1.append(v12_4);
                            v15_1.append("---");
                            v15_1.append(v14_0);
                            com.yunke.util.j.c(v13_1, v15_1.toString());
                            v11_3 = v20_2;
                        }
                        v20_1 = v11_3;
                        if (!v5_7.isEmpty()) {
                            if (v0_15 == null) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----点击中间的---");
                                if (v5_7.size() >= 2) {
                                    com.yunke.rpa.uni.UiObject v4_2 = ((com.yunke.rpa.uni.UiObject) v5_7.get(1));
                                    v8.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.C(v4_2, 0, 1, 0, v8, 4, 0) != v2_2) {
                                        return v20_1;
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----点击最后一个---");
                                v8.d = 2;
                                v1_4 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.E(v5_7, v8);
                                if (v1_4 != v2_2) {
                                    com.yunke.rpa.uni.UiObject v4_4 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                    if (v4_4 == null) {
                                        return v20_1;
                                    } else {
                                        v8.d = 3;
                                        if (com.yunke.rpa.uni.UiObject.C(v4_4, 0, 1, 0, v8, 4, 0) != v2_2) {
                                            return v20_1;
                                        }
                                    }
                                    return v20_1;
                                }
                            }
                        }
                    }
                }
                return "获取群聊更多按钮失败";
            }
        } else {
            if (v4_5 == 1) {
                v0_15 = v8.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
            } else {
                if (v4_5 == 2) {
                    kotlin.ResultKt.throwOnFailure(v1_4);
                    v20_1 = 0;
                } else {
                    if (v4_5 == 3) {
                        kotlin.ResultKt.throwOnFailure(v1_4);
                        v20_1 = 0;
                        return v20_1;
                    } else {
                        if (v4_5 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_4);
                            v20_1 = 0;
                        }
                    }
                }
            }
        }
        return v20_1;
    }

    public final Object M(String p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        Integer v2_1;
        if (!(p20 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v) p20);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v) p20).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v) p20).e = (v3_2 - -2147483648);
            }
        }
        int v0_20;
        int v0_9;
        int v0_13;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v v8 = v2_1;
        String v1_5 = v8.c;
        Integer v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_8 = v8.e;
        if (v4_8 == null) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            String v1_14 = com.yunke.helper.script.Script.a.n();
            com.yunke.rpa.uni.UiObject v4_10 = new StringBuilder();
            v4_10.append("----getGroupTopMore---groupName=");
            v4_10.append(p18);
            com.yunke.util.j.c(v1_14, v4_10.toString());
            int v0_18 = com.yunke.rpa.api.By.a.q("TextView").r0(p18);
            v8.a = p19;
            v8.e = 1;
            int v0_19 = v0_18.l0(3000, v8);
            if (v0_19 != v2_3) {
                v1_5 = v0_19;
                v0_20 = p19;
                com.yunke.rpa.uni.UiObject v18_1;
                String v1_18 = ((com.yunke.rpa.uni.UiObject) v1_5);
                com.yunke.rpa.uni.UiObject v4_5 = 0;
                if (v1_18 == null) {
                    v18_1 = 0;
                } else {
                    String v12_6 = com.yunke.helper.script.Script.a;
                    int v13_0 = v12_6.n();
                    String v14_2 = v1_18.Q0();
                    StringBuilder v15_3 = new StringBuilder();
                    v15_3.append("----获取到的群名称---");
                    v15_3.append(v14_2);
                    com.yunke.util.j.c(v13_0, v15_3.toString());
                    int v6_7 = v1_18.l();
                    int v13_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.z(v1_18.Q0());
                    int v5_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").w0(1).h(v6_7.right, 0, com.blankj.utilcode.util.g1.i(), (v6_7.bottom + v6_7.height())), 0, 1, 0);
                    if (v5_7 == 0) {
                    } else {
                        int v6_0 = v12_6.n();
                        int v7_0 = v5_7.size();
                        String v12_1 = new StringBuilder();
                        v12_1.append("----获取到的tvList数量---");
                        v12_1.append(v7_0);
                        com.yunke.util.j.c(v6_0, v12_1.toString());
                        int v6_1 = v5_7.iterator();
                        while (v6_1.hasNext()) {
                            int v7_5 = ((com.yunke.rpa.uni.UiObject) v6_1.next());
                            String v12_3 = com.yunke.helper.script.Script.a.n();
                            int v7_6 = v7_5.getViewIdResourceName();
                            String v14_1 = v1_18.Q0();
                            StringBuilder v15_1 = new StringBuilder();
                            com.yunke.rpa.uni.UiObject v18_2 = v4_5;
                            v15_1.append("----item---");
                            v15_1.append(v7_6);
                            v15_1.append("---");
                            v15_1.append(v14_1);
                            com.yunke.util.j.c(v12_3, v15_1.toString());
                            v4_5 = v18_2;
                        }
                        v18_1 = v4_5;
                        if (!v5_7.isEmpty()) {
                            if (v0_20 == 0) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----点击中间的---");
                                if (v5_7.size() >= 2) {
                                    com.yunke.rpa.uni.UiObject v4_1 = ((com.yunke.rpa.uni.UiObject) v5_7.get(1));
                                    v8.b = v13_2;
                                    v8.e = 4;
                                    if (com.yunke.rpa.uni.UiObject.C(v4_1, 0, 1, 0, v8, 4, 0) != v2_3) {
                                        v0_9 = v13_2;
                                        return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_9));
                                    } else {
                                        return v2_3;
                                    }
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----点击最后一个---");
                                v8.b = v13_2;
                                v8.e = 2;
                                v1_5 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.E(v5_7, v8);
                                if (v1_5 != v2_3) {
                                    v0_13 = v13_2;
                                    com.yunke.rpa.uni.UiObject v4_7 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                    if (v4_7 == null) {
                                        return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_13));
                                    } else {
                                        v8.b = v0_13;
                                        v8.e = 3;
                                        if (com.yunke.rpa.uni.UiObject.C(v4_7, 0, 1, 0, v8, 4, 0) != v2_3) {
                                            return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_13));
                                        }
                                    }
                                    return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_9));
                                }
                            }
                        }
                    }
                }
                return new kotlin.Pair("获取群聊更多按钮失败", kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_1));
            }
        } else {
            if (v4_8 == 1) {
                v0_20 = v8.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
            } else {
                if (v4_8 == 2) {
                    v0_13 = v8.b;
                    kotlin.ResultKt.throwOnFailure(v1_5);
                } else {
                    if (v4_8 == 3) {
                        v0_13 = v8.b;
                        kotlin.ResultKt.throwOnFailure(v1_5);
                        return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_13));
                    } else {
                        if (v4_8 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_9 = v8.b;
                            kotlin.ResultKt.throwOnFailure(v1_5);
                        }
                    }
                }
            }
        }
        return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_9));
    }

    public final Object O(String p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        java.util.List v0_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w) p19);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w) p19).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w) p19).e = (v3_2 - -2147483648);
            }
        }
        int v1_14;
        int v5_8;
        int v5_22;
        int v5_32;
        int v1_3;
        java.util.List v0_1;
        int v5_6;
        int v1_1 = v2_1.c;
        String v4_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_16 = v2_1.e;
        if (v5_16 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            v1_14 = com.blankj.utilcode.util.g1.i();
            int v5_21 = com.yunke.rpa.api.By.a.R0(p18).m("TextView").w0(1).h(0, 100, v1_14, 400);
            v2_1.a = p18;
            v2_1.b = v1_14;
            v2_1.e = 1;
            v5_22 = v5_21.l0(2000, v2_1);
            if (v5_22 != v4_0) {
                v5_8 = ((com.yunke.rpa.uni.UiObject) v5_22);
                if (v5_8 != 0) {
                    v1_3 = v0_0;
                    v0_1 = v1_14;
                    if (v5_8 != 0) {
                        if (v5_8 == 0) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "顶部消息3");
                            int v1_6 = com.yunke.rpa.api.By.a.q("TextView").r0(v1_3).w0(1).h(0, 0, v0_1, 800);
                            v2_1.a = 0;
                            v2_1.b = v0_1;
                            v2_1.e = 4;
                            v1_1 = v1_6.l0(500, v2_1);
                            if (v1_1 != v4_0) {
                                v5_8 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            } else {
                                return v4_0;
                            }
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "顶部消息2");
                        int v5_4 = com.yunke.rpa.api.By.a.q("TextView").n0(v1_3).w0(1).h(0, 0, v0_1, 800);
                        v2_1.a = v1_3;
                        v2_1.b = v0_1;
                        v2_1.e = 3;
                        int v5_5 = v5_4.l0(500, v2_1);
                        if (v5_5 != v4_0) {
                            v5_6 = v1_3;
                            v1_1 = v5_5;
                            v5_8 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            v1_3 = v5_6;
                        }
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "顶部消息1");
                    int v5_29 = com.yunke.rpa.api.By.a.X("com.tencent.wework:id/nh3").m("TextView");
                    v2_1.a = v0_0;
                    v2_1.b = v1_14;
                    v2_1.e = 2;
                    int v5_30 = v5_29.l0(500, v2_1);
                    if (v5_30 != v4_0) {
                        v5_32 = v0_0;
                        v0_1 = v1_14;
                        v1_1 = v5_30;
                        v5_8 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        v1_3 = v5_32;
                    }
                }
            }
        } else {
            if (v5_16 == 1) {
                java.util.List v0_6 = v2_1.b;
                int v5_24 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_14 = v0_6;
                v0_0 = v5_24;
                v5_22 = v1_1;
            } else {
                if (v5_16 == 2) {
                    v0_1 = v2_1.b;
                    v5_32 = ((String) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v5_16 == 3) {
                        v0_1 = v2_1.b;
                        v5_6 = ((String) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v5_16 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_1 = v2_1.b;
                            kotlin.ResultKt.throwOnFailure(v1_1);
                        }
                    }
                }
            }
        }
        if (v5_8 == 0) {
            java.util.List v0_5 = com.yunke.rpa.api.By.a.q("TextView").w0(1).h(0, 0, v0_1, 800).F(500);
            if ((v0_5 != null) && (!v0_5.isEmpty())) {
                int v1_13 = v0_5.size();
                int v14_0 = 0;
                while (v14_0 < v1_13) {
                    String v2_3 = com.yunke.helper.script.Script.a.n();
                    String v4_1 = v0_5.get(v14_0);
                    StringBuilder v6_4 = new StringBuilder();
                    v6_4.append("顶部消息获取");
                    v6_4.append(v14_0);
                    v6_4.append("---");
                    v6_4.append(v4_1);
                    com.yunke.util.j.a(v2_3, v6_4.toString());
                    v14_0++;
                }
            }
        }
        return v5_8;
    }

    public final Object Q(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$x)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$x(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$x) p10);
            String v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$x) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$x) p10).c = (v1_2 - -2147483648);
            }
        }
        Object v10_8;
        Object v10_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v8 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSearchEditView--11111---");
            Object v10_7 = com.yunke.rpa.api.By.a.q("EditText").n0("搜索").w0(1);
            v0_2.c = 1;
            v10_1 = v10_7.l0(3000, v0_2);
            if (v10_1 != v1_1) {
                v10_8 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v10_8 == null) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSearchEditView--2222---");
                    Object v10_13 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                    v0_2.c = 2;
                    v10_1 = v10_13.l0(3000, v0_2);
                    if (v10_1 != v1_1) {
                        v10_8 = ((com.yunke.rpa.uni.UiObject) v10_1);
                        if (v10_8 == null) {
                            Object v10_17 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框").w0(1);
                            v0_2.c = 3;
                            v10_1 = v10_17.l0(3000, v0_2);
                            if (v10_1 != v1_1) {
                                v10_8 = ((com.yunke.rpa.uni.UiObject) v10_1);
                            } else {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        String v0_6 = com.yunke.helper.script.Script.a.n();
        if (v10_8 == null) {
            v8 = 0;
        }
        String v1_4 = new StringBuilder();
        v1_4.append("---getSearchEditView--3333---");
        v1_4.append(v8);
        com.yunke.util.j.c(v0_6, v1_4.toString());
        return v10_8;
    }

    public final kotlin.Pair R(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        if (kotlin.text.StringsKt.contains$default(p11, "@", 0, 2, 0)) {
            String v11_2 = p11.substring(0, kotlin.text.StringsKt.lastIndexOf$default(p11, "@", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "this as java.lang.String…ing(startIndex, endIndex)");
            String v0_5 = p11.substring((kotlin.text.StringsKt.lastIndexOf$default(p11, "@", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "this as java.lang.String).substring(startIndex)");
            kotlin.Pair v1_3 = com.yunke.helper.script.Script.a.n();
            String v2_1 = new StringBuilder();
            v2_1.append("---姓名--");
            v2_1.append(v0_5);
            v2_1.append("---企业名称--");
            v2_1.append(v0_5);
            com.yunke.util.j.c(v1_3, v2_1.toString());
            return new kotlin.Pair(v11_2, v0_5);
        } else {
            return new kotlin.Pair(p11, "");
        }
    }

    public final Object S(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$y)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$y(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$y) p11);
            long v1_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$y) p11).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$y) p11).c = (v1_5 - -2147483648);
            }
        }
        Object v11_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$y v5 = v0_3;
        Object v11_1 = v5.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v5.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_5 = com.yunke.rpa.api.By.a.q("TextView").r0("根据标签筛选").w0(1);
            v5.c = 1;
            v11_1 = v11_5.l0(5000, v5);
            if (v11_1 != v0_1) {
                long v1_6 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_6 == 0) {
                    v11_6 = 0;
                    if (v11_6 != null) {
                        v5.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v5) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "未找到根据标签筛选";
                    }
                } else {
                    v5.c = 2;
                    if (com.yunke.rpa.uni.UiObject.C(v1_6, 0, 1, 0, v5, 4, 0) != v0_1) {
                        v11_6 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object T(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$z)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$z(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$z) p10);
            long v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$z) p10).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$z) p10).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$z v5 = v0_3;
        int v10_1 = v5.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v5.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            int v10_5 = com.yunke.rpa.api.By.a.q("TextView").n0("我的客户").w0(1);
            v5.c = 1;
            v10_1 = v10_5.l0(2000, v5);
            if (v10_1 != v0_1) {
                long v1_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v1_5 == 0) {
                    v5.c = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v5) == v0_1) {
                        return v0_1;
                    }
                } else {
                    v5.c = 2;
                    if (com.yunke.rpa.uni.UiObject.C(v1_5, 0, 1, 0, v5, 4, 0) != v0_1) {
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object U(String p18, kotlin.coroutines.Continuation p19)
    {
        String v3_1;
        int v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a0)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a0(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a0) p19);
            Object v4_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a0) p19).g;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a0) p19).g = (v4_2 - -2147483648);
            }
        }
        int v2_6;
        int v1_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v6_3;
        Object v14_0;
        int v5_1;
        int v1_11;
        int v5_20;
        Object v14_1;
        int v1_12;
        int v2_17;
        int v5_3;
        int v5_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v15_0;
        Object v7_0;
        int v5_0;
        int v2_4 = v3_1.e;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_4);
                v3_1.a = this;
                v3_1.b = p18;
                v3_1.g = 1;
                v2_4 = this.V(p18, v3_1);
                if (v2_4 != v4_1) {
                    v5_20 = this;
                    v2_6 = ((String) v2_4);
                    Object v14_6 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v15_4 = new StringBuilder();
                    v15_4.append("群管理标题111");
                    v15_4.append(v2_6);
                    v15_4.append("---");
                    v15_4.append(v1_0);
                    com.yunke.util.j.a(v14_6, v15_4.toString());
                    if ((v2_6 != 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "群管理"))) {
                        v14_0 = v5_20;
                        v5_0 = v1_0;
                        v1_1 = 0;
                        if (v1_1 == 0) {
                        } else {
                            v3_1.a = v14_0;
                            v3_1.b = v5_0;
                            v3_1.c = v2_6;
                            v3_1.g = 6;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v3_1) != v4_1) {
                                v1_11 = v2_6;
                                v7_0 = v14_0;
                                int v2_11 = com.yunke.rpa.api.By.a.q("TextView").n0(v5_0).w0(1);
                                v3_1.a = v7_0;
                                v3_1.b = v5_0;
                                v3_1.c = v1_11;
                                v3_1.g = 7;
                                int v2_13 = v2_11.l0(1000, v3_1);
                                if (v2_13 != v4_1) {
                                    v2_6 = v1_11;
                                    v1_12 = v5_0;
                                    v5_3 = v2_13;
                                    v6_3 = v7_0;
                                    if (((com.yunke.rpa.uni.UiObject) v5_3) != null) {
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到群管理标题2");
                                        com.yunke.rpa.api.By.a.g(0, 1);
                                        v3_1.a = v6_3;
                                        v3_1.b = v1_12;
                                        v2_17 = 0;
                                        v3_1.c = 0;
                                        v3_1.g = 8;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                            v5_8 = v6_3;
                                            v3_1.a = v2_17;
                                            v3_1.b = v2_17;
                                            v3_1.g = 9;
                                            v2_4 = v5_8.V(v1_12, v3_1);
                                            if (v2_4 != v4_1) {
                                                v2_6 = ((String) v2_4);
                                            } else {
                                                return v4_1;
                                            }
                                        } else {
                                            return v4_1;
                                        }
                                    }
                                } else {
                                    return v4_1;
                                }
                            } else {
                                return v4_1;
                            }
                        }
                    } else {
                        v3_1.a = v5_20;
                        v3_1.b = v1_0;
                        v3_1.c = v2_6;
                        v3_1.d = 0;
                        v3_1.g = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v3_1) != v4_1) {
                            v14_1 = v1_0;
                            v15_0 = v5_20;
                            v1_1 = 0;
                            v5_1 = v2_6;
                            int v2_3 = com.yunke.rpa.api.By.a.q("TextView").n0(v14_1).w0(1);
                            v3_1.a = v15_0;
                            v3_1.b = v14_1;
                            v3_1.c = v5_1;
                            v3_1.d = v1_1;
                            v3_1.g = 3;
                            v2_4 = v2_3.l0(1000, v3_1);
                            if (v2_4 != v4_1) {
                                if (((com.yunke.rpa.uni.UiObject) v2_4) != null) {
                                    v2_6 = v5_1;
                                    v5_0 = v14_1;
                                    v14_0 = v15_0;
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到群管理标题");
                                    com.yunke.rpa.api.By.a.g(0, 1);
                                    v3_1.a = v15_0;
                                    v3_1.b = v14_1;
                                    v3_1.c = 0;
                                    v3_1.g = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                        v5_0 = v14_1;
                                        v14_0 = v15_0;
                                        v3_1.a = v14_0;
                                        v3_1.b = v5_0;
                                        v3_1.d = 1;
                                        v3_1.g = 5;
                                        v2_4 = v14_0.V(v5_0, v3_1);
                                        if (v2_4 != v4_1) {
                                            v1_1 = 1;
                                            v2_6 = ((String) v2_4);
                                        } else {
                                            return v4_1;
                                        }
                                    } else {
                                        return v4_1;
                                    }
                                }
                            } else {
                                return v4_1;
                            }
                        } else {
                            return v4_1;
                        }
                    }
                } else {
                    return v4_1;
                }
            case 1:
                v1_0 = ((String) v3_1.b);
                v5_20 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 2:
                v1_1 = v3_1.d;
                v5_1 = ((String) v3_1.c);
                v14_1 = ((String) v3_1.b);
                v15_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 3:
                v1_1 = v3_1.d;
                v5_1 = ((String) v3_1.c);
                v14_1 = ((String) v3_1.b);
                v15_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 4:
                int v1_22 = ((String) v3_1.b);
                int v5_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v14_0 = v5_15;
                v5_0 = v1_22;
                break;
            case 5:
                v1_1 = v3_1.d;
                v5_0 = ((String) v3_1.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 6:
                v1_11 = ((String) v3_1.c);
                v5_0 = ((String) v3_1.b);
                v7_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 7:
                int v1_19 = ((String) v3_1.c);
                int v5_11 = ((String) v3_1.b);
                v6_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v2_6 = v1_19;
                v1_12 = v5_11;
                v5_3 = v2_4;
                break;
            case 8:
                v1_12 = ((String) v3_1.b);
                v5_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v2_17 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "群管理标题2222");
        return v2_6;
    }

    public final Object V(String p25, kotlin.coroutines.Continuation p26)
    {
        String v1_1;
        if (!(p26 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b0)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b0(this, p26);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b0) p26);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b0) p26).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b0) p26).i = (v2_2 - -2147483648);
            }
        }
        Object v4_6;
        int v26_1;
        Object v0_22;
        Object v0_13;
        Object v4_11;
        StringBuilder v12_3;
        String v14_1;
        Object v4_12;
        String v5_0;
        StringBuilder v12_0;
        String v9_1;
        Object v4_0;
        int v18_1;
        Object v4_5;
        Object v15_5;
        Object v0_2 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v10_0 = 1000;
        int v13_0 = 1;
        switch (v1_1.i) {
            case 0:
                v26_1 = 0;
                kotlin.ResultKt.throwOnFailure(v0_2);
                Object v0_26 = com.yunke.helper.script.Script.a.n();
                Object v4_20 = new StringBuilder();
                v4_20.append("----goToGroupSettingPage---");
                v9_1 = p25;
                v4_20.append(p25);
                com.yunke.util.j.c(v0_26, v4_20.toString());
                v0_22 = com.blankj.utilcode.util.g1.i();
                v4_12 = com.blankj.utilcode.util.g1.g();
                v12_3 = 0;
                v14_1 = 5;
                if (v12_3 >= v14_1) {
                    Object v0_28 = new StringBuilder();
                    v0_28.append("未找到");
                    v0_28.append(v9_1);
                    return v0_28.toString();
                } else {
                    Object v15_3 = com.yunke.rpa.api.By.a.q("TextView").n0(v9_1).w0(v13_0);
                    v1_1.a = v9_1;
                    v1_1.c = v0_22;
                    v1_1.d = v4_12;
                    v1_1.e = v14_1;
                    v1_1.f = v12_3;
                    v1_1.i = v13_0;
                    Object v15_4 = v15_3.l0(v10_0, v1_1);
                    if (v15_4 != v3_0) {
                        v12_0 = v0_22;
                        v0_2 = v15_4;
                        v15_5 = v4_12;
                        v4_0 = v12_3;
                        Object v0_3 = ((com.yunke.rpa.uni.UiObject) v0_2);
                        if (v0_3 != null) {
                            if (v0_3.l().bottom < v15_5) {
                                Object v4_2 = com.yunke.helper.script.Script.a.n();
                                int v8_2 = v0_3.getViewIdResourceName();
                                StringBuilder v12_2 = new StringBuilder();
                                v12_2.append("----goToGroupSettingPage--点击点击--");
                                v12_2.append(v8_2);
                                com.yunke.util.j.c(v4_2, v12_2.toString());
                                v1_1.a = v9_1;
                                v1_1.b = v0_3;
                                v1_1.i = 2;
                                if (kotlinx.coroutines.DelayKt.delay(v10_0, v1_1) != v3_0) {
                                    v4_5 = v0_3;
                                    v1_1.a = v9_1;
                                    v1_1.b = v4_5;
                                    v1_1.i = 3;
                                    String v20 = v1_1;
                                    int v16 = v4_5;
                                    if (com.yunke.rpa.uni.UiObject.C(v16, 0, 1, 0, v20, 4, 0) != v3_0) {
                                        v4_6 = v16;
                                        v1_1 = v20;
                                        v1_1.a = v9_1;
                                        v1_1.b = v4_6;
                                        v1_1.i = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                            v5_0 = v9_1;
                                            Object v0_11 = com.yunke.rpa.api.By.a.q("TextView").n0("查看全部群成员").w0(v13_0);
                                            v1_1.a = v5_0;
                                            v1_1.b = v4_6;
                                            v1_1.i = 5;
                                            v0_2 = v0_11.l0(v10_0, v1_1);
                                            if (v0_2 != v3_0) {
                                                Object v0_12 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                if (v0_12 == null) {
                                                    v0_13 = 0;
                                                    return v0_13;
                                                } else {
                                                    Boolean v6_2 = com.yunke.helper.script.Script.a.n();
                                                    Object v0_14 = v0_12.getViewIdResourceName();
                                                    StringBuilder v7_2 = new StringBuilder();
                                                    v7_2.append("----goToGroupSettingPage--当前还是存在-查看全部群成员， 再次点击一下---");
                                                    v7_2.append(v0_14);
                                                    com.yunke.util.j.c(v6_2, v7_2.toString());
                                                    com.yunke.helper.accessibility.n.X0(v4_6.unwrap(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_1), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_0));
                                                    v1_1.a = v5_0;
                                                    v0_13 = 0;
                                                    v1_1.b = 0;
                                                    v1_1.i = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(v10_0, v1_1) != v3_0) {
                                                        v4_11 = v5_0;
                                                        v1_1.a = v0_13;
                                                        v1_1.i = 7;
                                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.r(v4_11, v1_1) != v3_0) {
                                                            return v0_13;
                                                        } else {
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
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----goToGroupSettingPage--在最底部，滑动一下---");
                            }
                        }
                        int v8 = 5;
                        v18_1 = v13_0;
                        com.yunke.helper.accessibility.n.k1((v12_0 / 2), (v15_5 + -300), 300, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_1), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_1));
                        v1_1.a = v9_1;
                        v1_1.c = v12_0;
                        v1_1.d = v15_5;
                        v1_1.e = v14_1;
                        v1_1.f = v4_0;
                        v1_1.i = 8;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                            v0_22 = v12_0;
                            v12_3 = (v4_0 + 1);
                            v4_12 = v15_5;
                            v13_0 = v18_1;
                            v10_0 = 1000;
                        } else {
                        }
                    } else {
                    }
                }
            case 1:
                v26_1 = 0;
                v4_0 = v1_1.f;
                String v9_4 = v1_1.e;
                StringBuilder v12_4 = v1_1.d;
                String v14_2 = v1_1.c;
                Object v15_7 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_1 = v9_4;
                v9_1 = v15_7;
                v15_5 = v12_4;
                v12_0 = v14_2;
                break;
            case 2:
                v26_1 = 0;
                v4_5 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v9_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v26_1 = 0;
                v4_6 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v9_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 4:
                v26_1 = 0;
                v4_6 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v5_0 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 5:
                v26_1 = 0;
                v4_6 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v5_0 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 6:
                v4_11 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_13 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                v4_0 = v1_1.f;
                v14_1 = v1_1.e;
                v15_5 = v1_1.d;
                v26_1 = 0;
                v12_0 = v1_1.c;
                v9_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v18_1 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object W(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c0)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c0) p13);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c0) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c0) p13).d = (v1_4 - -2147483648);
            }
        }
        Object v13_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_9;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v11;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c0 v5 = v0_3;
        Object v13_1 = v5.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_1 = v5.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_5 = com.yunke.rpa.api.By.a.q("TextView").n0("我的客户").w0(1);
            v5.a = this;
            v5.d = 1;
            v13_1 = v13_5.l0(5000, v5);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_8 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_8 == null) {
                    v13_6 = 0;
                    v1_9 = v11;
                    if (v13_6 != null) {
                        v5.a = v1_9;
                        v5.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                            v5.a = 0;
                            v5.d = 4;
                            v13_1 = v1_9.S(v5);
                            if (v13_1 == v0_1) {
                                return v0_1;
                            }
                        }
                    } else {
                        return "未找到我的客户";
                    }
                } else {
                    v5.a = v11;
                    v5.d = 2;
                    if (com.yunke.rpa.uni.UiObject.C(v1_8, 0, 1, 0, v5, 4, 0) != v0_1) {
                        v1_9 = v11;
                        v13_6 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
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
        Object v13_12 = ((String) v13_1);
        if (v13_12 == null) {
            return 0;
        } else {
            return v13_12;
        }
    }

    public final Object X(kotlin.coroutines.Continuation p7)
    {
        Boolean v7_0 = com.yunke.rpa.api.By.a;
        int v2_1 = 1;
        java.util.List v1_0 = com.yunke.rpa.uni.BySelector.G(v7_0.q("TextView").n0("选择联系人").w0(1), 0, 1, 0);
        if ((v1_0 == null) || (v1_0.isEmpty())) {
            v1_0 = com.yunke.rpa.uni.BySelector.G(v7_0.q("TextView").n0("发起群聊").w0(v2_1), 0, 1, 0);
        }
        if ((v1_0 == null) || (v1_0.isEmpty())) {
            v1_0 = com.yunke.rpa.uni.BySelector.G(v7_0.q("TextView").r0("根据标签筛选").w0(v2_1), 0, v2_1, 0);
        }
        if (v1_0 == null) {
            v2_1 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_1);
    }

    public final Object Y(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$d0)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$d0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$d0) p7);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$d0) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$d0) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_5 = com.yunke.rpa.api.By.a.q("TextView").n0("我的客户").w0(1);
            v0_2.c = 1;
            v7_1 = v7_5.l0(1000, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v7_1) == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public final Object Z(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e0)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e0) p9);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e0) p9).c = (v1_2 - -2147483648);
            }
        }
        Boolean v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_5 = com.yunke.rpa.api.By.a.q("TextView").n0("暂无搜索结果").w0(1);
            v0_2.c = 1;
            v9_1 = v9_5.l0(100, v0_2);
            if (v9_1 != v1_1) {
                if (v9_1 == null) {
                    Boolean v9_9 = com.yunke.rpa.api.By.a.q("TextView").n0("无满足条件的成员").w0(1);
                    v0_2.c = 2;
                    v9_1 = v9_9.l0(100, v0_2);
                    if (v9_1 != v1_1) {
                        if (v9_1 == null) {
                            v7 = 0;
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public final Object a0(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f0)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f0) p8);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f0) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f0) p8).d = (v1_2 - -2147483648);
            }
        }
        String v2_1;
        kotlin.Unit v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = 0;
                v0_2.d = 2;
                if (v2_1.b0(v0_2) != v1_1) {
                    v0_2.d = 3;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.a.d("添加", v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object b0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g0)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g0(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g0) p10);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g0) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g0) p10).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        kotlin.Unit v10_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v2_1 = 0;
            kotlin.Unit v10_7 = com.yunke.rpa.api.By.a.R0("查看全部群成员").w0(1);
            v0_3.a = v2_1;
            v0_3.d = 1;
            v10_1 = v10_7.l0(1000, v0_3);
            if (v10_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                    v2_1++;
                    com.yunke.rpa.api.By.a.g(0, 1);
                    v0_3.a = v2_1;
                    v0_3.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到查看全部群成员");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_1 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v10_1);
                    if (v2_1 < 6) {
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object c0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h0)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h0(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h0) p10);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h0) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h0) p10).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        kotlin.Unit v10_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v2_1 = 0;
            kotlin.Unit v10_7 = com.yunke.rpa.api.By.a.R0("标签筛选").w0(1);
            v0_3.a = v2_1;
            v0_3.d = 1;
            v10_1 = v10_7.l0(1000, v0_3);
            if (v10_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                    v2_1++;
                    com.yunke.rpa.api.By.a.g(0, 1);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到标签筛选");
                    v0_3.a = v2_1;
                    v0_3.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                    }
                } else {
                    com.yunke.rpa.api.By.a.g(0, 1);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到标签筛选");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_1 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v10_1);
                    if (v2_1 < 6) {
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object d0(com.yunke.common.net.request.TaskCompleteBody p6, kotlin.coroutines.Continuation p7)
    {
        StringBuilder v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i0)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i0) p7);
            String v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i0) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i0) p7).c = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j0 v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                String v7_2 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j0 v2_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j0(p6, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v7_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (String v6_4) {
            String v7_5 = com.yunke.helper.script.Script.a.n();
            String v6_5 = v6_4.getMessage();
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("---onlyPushTaskLog--异常---");
            v0_4.append(v6_5);
            com.yunke.util.j.c(v7_5, v0_4.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object e0(com.yunke.common.net.request.TaskCompleteBody p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k0 v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k0)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k0(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k0) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k0) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k0) p11).d = (v1_2 - -2147483648);
            }
        }
        Throwable v10_3;
        String v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_1);
                try {
                    String v11_2 = kotlinx.coroutines.Dispatchers.getIO();
                    String v2_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$l0(p10, 0);
                    v0_2.a = this;
                    v0_2.d = 1;
                } catch (String v11_4) {
                    v10_3 = this;
                    String v2_4 = com.yunke.helper.script.Script.a.n();
                    String v11_5 = v11_4.getMessage();
                    StringBuilder v5_2 = new StringBuilder();
                    v5_2.append("---pushTaskLogAndBackToHome--异常---");
                    v5_2.append(v11_5);
                    com.yunke.util.j.c(v2_4, v5_2.toString());
                    v0_2.a = 0;
                    v0_2.d = 3;
                    v10_3 = v10_3.r0(v0_2);
                    if (v10_3 == v1_1) {
                        return v1_1;
                    }
                } catch (Throwable v10_2) {
                    String v11_3 = this;
                    v0_2.a = v10_2;
                    v0_2.d = 4;
                    if (v11_3.r0(v0_2) != v1_1) {
                        throw v10_2;
                    }
                }
                if (kotlinx.coroutines.BuildersKt.withContext(v11_2, v2_2, v0_2) != v1_1) {
                    v10_3 = this;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v10_3.r0(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            } else {
                if (v2_0 == 1) {
                    v10_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v0_2.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } catch (String v11_4) {
                    }
                } else {
                    if ((v2_0 == 2) || (v2_0 == 3)) {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v2_0 == 4) {
                            v10_2 = ((Throwable) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        } else {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }
        } catch (String v11_7) {
            v11_3 = v10_3;
            v10_2 = v11_7;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object f0(String p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.common.net.request.TaskCompleteBody v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.login.l0.C().userId);
        v0_1.setDoStatus(3);
        v0_1.setTaskKey(p3);
        kotlin.Unit v3_1 = this.g(v0_1, p4);
        if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_1;
        }
    }

    public final Object g(com.yunke.common.net.request.TaskCompleteBody p6, kotlin.coroutines.Continuation p7)
    {
        Object v0_2 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p7), 1);
        v0_2.initCancellability();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a v1_7 = com.yunke.helper.script.Script.a.n();
        String v2_0 = com.yunke.util.GsonUtils.a.d(p6);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---addTaskLog---");
        v3_1.append(v2_0);
        com.yunke.util.j.c(v1_7, v3_1.toString());
        Object v6_1 = com.yunke.common.net.d.with().O0(p6);
        v6_1.enqueue(new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$addTaskLog$2$1(v0_2));
        v0_2.invokeOnCancellation(new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$a(v6_1));
        Object v6_2 = v0_2.getResult();
        if (v6_2 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p7);
        }
        return v6_2;
    }

    public final Object g0(String p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m0)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m0(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m0) p14);
            Object v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m0) p14).f;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m0) p14).f = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m0 v5 = v0_3;
        Object v13_1;
        Object v9_4;
        Object v1_3;
        Object v14_11;
        Object v14_4 = v5.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_4);
                Object v14_22 = com.yunke.helper.script.Script.a.n();
                Object v1_15 = new StringBuilder();
                v1_15.append("---removeFriendEditFriends--");
                v1_15.append(p13);
                com.yunke.util.j.c(v14_22, v1_15.toString());
                v5.a = this;
                v5.b = p13;
                v5.f = 1;
                v14_4 = this.Q(v5);
                if (v14_4 != v0_1) {
                    v9_4 = this;
                    v14_11 = ((com.yunke.rpa.uni.UiObject) v14_4);
                    if (v14_11 != null) {
                        if (p13.length() <= 0) {
                            v5.a = 0;
                            v5.b = 0;
                            v5.f = 10;
                            if (v14_11.O0("", 0, 1, v5) != v0_1) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("备注查找失败");
                                return "未查询到该好友";
                            } else {
                                return v0_1;
                            }
                        } else {
                            Object v1_19 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            com.yunke.rpa.uni.UiObject v10_5 = new StringBuilder();
                            v10_5.append("准备搜索备注：");
                            v10_5.append(p13);
                            v1_19.f(v10_5.toString());
                            v5.a = v9_4;
                            v5.b = p13;
                            v5.c = v14_11;
                            v5.f = 2;
                            if (v14_11.O0(p13, 0, 1, v5) != v0_1) {
                                v1_3 = p13;
                                v13_1 = v14_11;
                                v5.a = v9_4;
                                v5.b = v1_3;
                                v5.c = v13_1;
                                v5.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v5) != v0_1) {
                                    v5.a = v9_4;
                                    v5.b = v1_3;
                                    v5.c = v13_1;
                                    v5.f = 4;
                                    v14_4 = v9_4.Z(v5);
                                    if (v14_4 != v0_1) {
                                        if (!((Boolean) v14_4).booleanValue()) {
                                            Object v14_9 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                                            v5.a = v1_3;
                                            v5.b = v13_1;
                                            v5.c = 0;
                                            v5.f = 7;
                                            v14_4 = v14_9.l0(3000, v5);
                                            if (v14_4 != v0_1) {
                                                Object v14_10 = ((com.yunke.rpa.uni.UiObject) v14_4);
                                                if (v14_10 != null) {
                                                    int v3_0 = v14_10.p();
                                                    int v4_0 = 0;
                                                    while (v4_0 < v3_0) {
                                                        Object v9_2 = v1_3;
                                                        Object v1_5 = v14_10.o(v4_0);
                                                        if ((v1_5 == null) || (v1_5.N(com.yunke.rpa.api.By.a.q("TextView").n0(v9_2)) == null)) {
                                                            v4_0++;
                                                            v1_3 = v9_2;
                                                        } else {
                                                            v5.a = 0;
                                                            v5.b = 0;
                                                            v5.f = 8;
                                                            if (com.yunke.rpa.uni.UiObject.C(v1_5, 0, 1, 0, v5, 4, 0) != v0_1) {
                                                                v5.f = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                                                    return 0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                v14_11 = v13_1;
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            v5.a = v13_1;
                                            v5.b = 0;
                                            v5.c = 0;
                                            v5.f = 5;
                                            v14_4 = v9_4.C(v1_3, 1, v5);
                                            if (v14_4 != v0_1) {
                                                if (!android.text.TextUtils.isEmpty(((String) v14_4))) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前好友不存在该群聊，暂无搜索结果");
                                                    v5.a = 0;
                                                    v5.f = 6;
                                                    if (v13_1.O0("", 0, 1, v5) != v0_1) {
                                                    } else {
                                                        return v0_1;
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---removeFriendEditFriends-分隔查询找到了好友");
                                                    return 0;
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
                                return v0_1;
                            }
                        }
                    } else {
                        return "搜索框查找失败";
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p13 = ((String) v5.b);
                Object v1_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                v9_4 = v1_13;
                break;
            case 2:
                v13_1 = ((com.yunke.rpa.uni.UiObject) v5.c);
                v1_3 = ((String) v5.b);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 3:
                v13_1 = ((com.yunke.rpa.uni.UiObject) v5.c);
                v1_3 = ((String) v5.b);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 4:
                v13_1 = ((com.yunke.rpa.uni.UiObject) v5.c);
                v1_3 = ((String) v5.b);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 5:
                v13_1 = ((com.yunke.rpa.uni.UiObject) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 7:
                v13_1 = ((com.yunke.rpa.uni.UiObject) v5.b);
                v1_3 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v14_4);
                return 0;
            case 10:
                kotlin.ResultKt.throwOnFailure(v14_4);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("备注查找失败");
                return "未查询到该好友";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "暂无搜索结果";
    }

    public final Object h(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b) p18);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b) p18).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b) p18).e = (v2_2 - -2147483648);
            }
        }
        int v3_4;
        int v4_3;
        Object v0_12;
        int v15_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$b v7 = v1_1;
        Object v0_6 = v7.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_5 = v7.e;
        int v14 = 3;
        if (v3_5 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_6);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----backToAddPage---");
            Object v0_11 = com.yunke.rpa.api.By.a.q("EditView").w0(1);
            v7.e = 1;
            v0_6 = v0_11.l0(500, v7);
            if (v0_6 != v1_3) {
                int v3_9 = ((com.yunke.rpa.uni.UiObject) v0_6);
                if (v3_9 == 0) {
                    v0_12 = 0;
                    v15_1 = 1;
                    v7.e = 3;
                    if (kotlinx.coroutines.DelayKt.delay(500, v7) != v1_3) {
                        v4_3 = v0_12;
                        if (v4_3 >= v14) {
                            com.yunke.helper.accessibility.n.k1((com.blankj.utilcode.util.g1.i() / 2), 500, (com.blankj.utilcode.util.g1.g() - 500), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_12), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_12));
                            v7.e = 5;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) == v1_3) {
                                return v1_3;
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----backToAddPage--back-");
                            com.yunke.rpa.api.By.a.g(v0_12, v15_1);
                            v7.a = v14;
                            v7.b = v4_3;
                            v7.e = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_3) {
                                v3_4 = v4_3;
                                v4_3 = (v3_4 + 1);
                            }
                        }
                    }
                } else {
                    v7.e = 2;
                    v0_12 = 0;
                    v15_1 = 1;
                    if (com.yunke.rpa.uni.UiObject.C(v3_9, 0, 1, 0, v7, 4, 0) != v1_3) {
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_6);
            } else {
                if (v3_5 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_6);
                } else {
                    if (v3_5 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_6);
                        v0_12 = 0;
                        v15_1 = 1;
                    } else {
                        if (v3_5 == 4) {
                            v3_4 = v7.b;
                            int v6_2 = v7.a;
                            kotlin.ResultKt.throwOnFailure(v0_6);
                            v0_12 = 0;
                            v14 = v6_2;
                            v15_1 = 1;
                        } else {
                            if (v3_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_6);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object h0(String p9, java.util.List p10, boolean p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        return this.i0(p9, p10, p11, p12, 0, "", p13);
    }

    public final Object i(com.yunke.repository.db.table.AppInstanceModel p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c) p12);
            com.yunke.helper.script.util.WeworkScriptUtil v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c) p12).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c) p12).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$c v4 = v0_3;
        Object v12_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WeworkScriptUtil v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备启动，请勿操作屏幕");
            v4.a = p11;
            v4.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(800, v4) != v0_1) {
                if (p11 != null) {
                    v4.a = p11;
                    v4.d = 3;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v4) != v0_1) {
                        String v11_4;
                        if (p11 == null) {
                            v11_4 = 0;
                        } else {
                            v11_4 = p11.getIndex();
                        }
                        String v11_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v11_4);
                        v4.a = 0;
                        v4.d = 4;
                        v12_1 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, v11_5, 0, v4, 2, 0);
                        if (v12_1 == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    Object v12_5 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.helper.script.util.WeworkScriptUtil v1_5 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$d(0);
                    v4.a = p11;
                    v4.d = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v12_5, v1_5, v4) != v0_1) {
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p11 = ((com.yunke.repository.db.table.AppInstanceModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    p11 = ((com.yunke.repository.db.table.AppInstanceModel) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        p11 = ((com.yunke.repository.db.table.AppInstanceModel) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        if (((Boolean) v12_1).booleanValue()) {
            return 0;
        } else {
            return "返回企业微信首页失败";
        }
    }

    public final Object i0(String p21, java.util.List p22, boolean p23, boolean p24, boolean p25, String p26, kotlin.coroutines.Continuation p27)
    {
        Integer v3_1;
        if (!(p27 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n0)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n0(this, p27);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n0) p27);
            Object v4_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n0) p27).k;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$n0) p27).k = (v4_2 - -2147483648);
            }
        }
        Object v9_2;
        long v14_1;
        Object v9_3;
        Object v13_1;
        Integer v11_0;
        Object v2_7;
        Object v10_1;
        Integer v3_2;
        Object v9_6;
        Object v10_3;
        Integer v11_3;
        Object v13_7;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v12_1;
        kotlin.Pair v1_1;
        java.util.List v5_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v12_4;
        Object v13_11;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v12_5;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v12_6;
        Integer v11_10;
        Object v2_18;
        Object v10_12;
        java.util.List v5_4;
        Object v2_19;
        java.util.List v5_5;
        Object v9_0;
        java.util.List v5_7;
        Object v2_4 = v3_1.i;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_1.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_4);
                Object v2_3 = com.yunke.rpa.api.By.a.q("TextView").n0(p21).w0(1);
                v3_1.a = this;
                v3_1.b = p21;
                v3_1.c = p22;
                v3_1.d = p26;
                v3_1.f = p23;
                v3_1.g = p24;
                v3_1.h = p25;
                v3_1.k = 1;
                v2_4 = v2_3.l0(5000, v3_1);
                if (v2_4 != v4_1) {
                    v12_1 = p21;
                    v1_1 = p25;
                    v11_0 = p22;
                    v5_0 = p24;
                    v10_1 = p26;
                    v9_0 = p23;
                    v13_1 = this;
                    Object v2_5 = ((com.yunke.rpa.uni.UiObject) v2_4);
                    if (v2_5 == null) {
                        v13_7 = v12_1;
                        v12_4 = v13_1;
                        v2_7 = 0;
                        if (v2_7 != null) {
                            v3_1.a = v12_4;
                            v3_1.b = v11_0;
                            v3_1.c = v10_1;
                            v3_1.d = 0;
                            v3_1.f = v9_0;
                            v3_1.g = v5_0;
                            v3_1.h = v1_1;
                            v3_1.k = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v3_1) != v4_1) {
                                v3_1.a = v12_4;
                                v3_1.b = v11_0;
                                v3_1.c = v10_1;
                                v3_1.f = v9_0;
                                v3_1.g = v1_1;
                                v3_1.k = 4;
                                v2_4 = v12_4.v(v5_0, v3_1);
                                if (v2_4 != v4_1) {
                                    v5_4 = v9_0;
                                    v9_2 = v10_1;
                                    v10_3 = v11_0;
                                    v11_3 = v12_4;
                                    Object v2_13 = ((String) v2_4);
                                    if (v2_13 == null) {
                                        v3_1.a = v11_3;
                                        v3_1.b = v10_3;
                                        v3_1.c = v9_2;
                                        v3_1.f = v5_4;
                                        v3_1.g = v1_1;
                                        v3_1.k = 5;
                                        v2_4 = v11_3.Q(v3_1);
                                        if (v2_4 != v4_1) {
                                            if (((com.yunke.rpa.uni.UiObject) v2_4) != null) {
                                                v14_1 = v3_1;
                                                v12_5 = v5_4;
                                                v5_5 = v9_2;
                                                v9_3 = v11_3;
                                                v3_2 = new java.util.ArrayList();
                                                v2_18 = v10_3.iterator();
                                                if (!v2_18.hasNext()) {
                                                    return new kotlin.Pair(0, v3_2);
                                                } else {
                                                    Object v10_7 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_18.next());
                                                    if (v10_7.getType() == 2) {
                                                        Integer v11_5 = v10_7.getNickname();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_5, "entity.nickname");
                                                        if (kotlin.text.StringsKt.contains$default(v11_5, "@", 0, 2, 0)) {
                                                            Object v6_5 = v10_7.getNickname();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "entity.nickname");
                                                            Object v6_6 = v9_3.R(v6_5);
                                                            Integer v11_14 = ((String) v6_6.getFirst());
                                                            Object v6_8 = ((String) v6_6.getSecond());
                                                            v14_1.a = v9_3;
                                                            v14_1.b = v5_5;
                                                            v14_1.c = v3_2;
                                                            v14_1.d = v2_18;
                                                            v14_1.e = v10_7;
                                                            v14_1.f = v12_5;
                                                            v14_1.g = v1_1;
                                                            v14_1.k = 6;
                                                            Object v6_9 = v9_3.x(v11_14, "", v12_5, v6_8, v14_1);
                                                            if (v6_9 != v4_1) {
                                                                v12_6 = v5_5;
                                                                v5_7 = v12_5;
                                                                v11_10 = v3_2;
                                                                v13_11 = v9_3;
                                                                v9_6 = v10_7;
                                                                v3_1 = v14_1;
                                                                v10_12 = v2_18;
                                                                v2_4 = v6_9;
                                                                v2_19 = ((String) v2_4);
                                                                if (v2_19 != null) {
                                                                    Object v6_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                    long v14_3 = new StringBuilder();
                                                                    v14_3.append("好友搜索失败 ");
                                                                    v14_3.append(v2_19);
                                                                    v6_11.f(v14_3.toString());
                                                                }
                                                                Object v6_13 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                                v6_13.setOperateObjectType(2);
                                                                v6_13.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_6.getId()));
                                                                if (v1_1 != null) {
                                                                    Object v9_9;
                                                                    v6_13.setNickname(v9_6.getNickname());
                                                                    v6_13.setObjectId(0);
                                                                    if (!android.text.TextUtils.isEmpty(v12_6)) {
                                                                        v9_9 = kotlin.text.StringsKt.toIntOrNull(v12_6);
                                                                    } else {
                                                                        v9_9 = 0;
                                                                    }
                                                                    v6_13.setParentId(v9_9);
                                                                }
                                                                Object v2_20;
                                                                if (v2_19 != null) {
                                                                    v2_20 = 2;
                                                                } else {
                                                                    v2_20 = 1;
                                                                }
                                                                v6_13.setAddMemberStatus(v2_20);
                                                                v11_10.add(v6_13);
                                                                v3_1.a = v13_11;
                                                                v3_1.b = v12_6;
                                                                v3_1.c = v11_10;
                                                                v3_1.d = v10_12;
                                                                v3_1.e = 0;
                                                                v3_1.f = v5_7;
                                                                v3_1.g = v1_1;
                                                                v3_1.k = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                    v12_5 = v5_7;
                                                                    v5_5 = v12_6;
                                                                    v14_1 = v3_1;
                                                                    v2_18 = v10_12;
                                                                    v3_2 = v11_10;
                                                                    v9_3 = v13_11;
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                    Object v6_3 = v10_7.getNickname();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "entity.nickname");
                                                    v14_1.a = v9_3;
                                                    v14_1.b = v5_5;
                                                    v14_1.c = v3_2;
                                                    v14_1.d = v2_18;
                                                    v14_1.e = v10_7;
                                                    v14_1.f = v12_5;
                                                    v14_1.g = v1_1;
                                                    v14_1.k = 7;
                                                    Object v6_4 = v10_7;
                                                    Object v10_11 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.y(v9_3, v6_3, "", v12_5, 0, v14_1, 8, 0);
                                                    if (v10_11 != v4_1) {
                                                        v10_12 = v2_18;
                                                        v2_4 = v10_11;
                                                        v12_6 = v5_5;
                                                        v5_7 = v12_5;
                                                        v11_10 = v3_2;
                                                        v13_11 = v9_3;
                                                        v3_1 = v14_1;
                                                        v9_6 = v6_4;
                                                        v2_19 = ((String) v2_4);
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                return new kotlin.Pair("搜索点击后失效", 0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return new kotlin.Pair(v2_13, 0);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            Object v2_26 = new StringBuilder();
                            v2_26.append("未找到");
                            v2_26.append(v13_7);
                            return new kotlin.Pair(v2_26.toString(), 0);
                        }
                    } else {
                        v3_1.a = v13_1;
                        v3_1.b = v12_1;
                        v3_1.c = v11_0;
                        v3_1.d = v10_1;
                        v3_1.f = v9_0;
                        v3_1.g = v5_0;
                        v3_1.h = v1_1;
                        v3_1.k = 2;
                        if (com.yunke.rpa.uni.UiObject.C(v2_5, 0, 1, 0, v3_1, 4, 0) != v4_1) {
                            v2_7 = kotlin.Unit.INSTANCE;
                            v13_7 = v12_1;
                            v12_4 = v13_1;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v1_1 = v3_1.h;
                v5_0 = v3_1.g;
                v9_0 = v3_1.f;
                v10_1 = ((String) v3_1.d);
                v11_0 = ((java.util.List) v3_1.c);
                v12_1 = ((String) v3_1.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 2:
                v1_1 = v3_1.h;
                v5_0 = v3_1.g;
                v9_0 = v3_1.f;
                v10_1 = ((String) v3_1.d);
                v11_0 = ((java.util.List) v3_1.c);
                v12_1 = ((String) v3_1.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 3:
                v1_1 = v3_1.h;
                v5_0 = v3_1.g;
                v9_0 = v3_1.f;
                v10_1 = ((String) v3_1.c);
                v11_0 = ((java.util.List) v3_1.b);
                v12_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 4:
                v1_1 = v3_1.g;
                v5_4 = v3_1.f;
                v9_2 = ((String) v3_1.c);
                v10_3 = ((java.util.List) v3_1.b);
                v11_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 5:
                v1_1 = v3_1.g;
                v5_4 = v3_1.f;
                v9_2 = ((String) v3_1.c);
                v10_3 = ((java.util.List) v3_1.b);
                v11_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 6:
                v1_1 = v3_1.g;
                v5_7 = v3_1.f;
                v9_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) v3_1.e);
                v10_12 = ((java.util.Iterator) v3_1.d);
                v11_10 = ((java.util.List) v3_1.c);
                v12_6 = ((String) v3_1.b);
                v13_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 7:
                v1_1 = v3_1.g;
                v5_7 = v3_1.f;
                v9_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) v3_1.e);
                v10_12 = ((java.util.Iterator) v3_1.d);
                v11_10 = ((java.util.List) v3_1.c);
                v12_6 = ((String) v3_1.b);
                v13_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 8:
                v1_1 = v3_1.g;
                java.util.List v5_6 = v3_1.f;
                Object v9_5 = ((java.util.Iterator) v3_1.d);
                Object v10_10 = ((java.util.List) v3_1.c);
                Integer v11_13 = ((String) v3_1.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v12_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v14_1 = v3_1;
                v2_18 = v9_5;
                v3_2 = v10_10;
                v9_3 = v12_8;
                v12_5 = v5_6;
                v5_5 = v11_13;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_1;
    }

    public final Object j0(boolean p20, kotlin.coroutines.Continuation p21)
    {
        StringBuilder v3_1;
        Object v1_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o0)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o0(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o0) p21);
            StringBuilder v4_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o0) p21).h;
            if ((v4_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o0) p21).h = (v4_13 - -2147483648);
            }
        }
        int v7_0 = v3_1;
        com.yunke.rpa.uni.UiObject v8_7;
        com.yunke.rpa.uni.UiObject v8_3;
        Object v6_2;
        com.yunke.rpa.uni.UiObject v13_3;
        int v2_9;
        StringBuilder v4_7;
        Object v6_12;
        StringBuilder v4_12;
        com.yunke.rpa.uni.UiObject v8_5;
        StringBuilder v4_4;
        com.yunke.rpa.uni.UiObject v13_1;
        int v2_4 = v7_0.f;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_4);
                v7_0.a = this;
                v7_0.b = p20;
                v4_12 = 1000;
                v7_0.c = 1000;
                v8_7 = 1500;
                v7_0.d = 1500;
                v7_0.e = 1000;
                v7_0.h = 1;
                v2_4 = this.n(p20, v7_0);
                if (v2_4 != v3_2) {
                    v6_12 = this;
                    v13_3 = 1000;
                    int v2_31 = ((String) v2_4);
                    if (v2_31 != 0) {
                        String v15_1 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v11_6 = new StringBuilder();
                        v11_6.append("第一步搜索失败: ");
                        v11_6.append(v2_31);
                        com.yunke.util.j.a(v15_1, v11_6.toString());
                        v7_0.a = v6_12;
                        v7_0.b = v1_0;
                        v7_0.c = v13_3;
                        v7_0.d = v8_7;
                        v7_0.e = v4_12;
                        v7_0.h = 2;
                        if (kotlinx.coroutines.DelayKt.delay(v13_3, v7_0) != v3_2) {
                            StringBuilder v11_0 = v4_12;
                            int v2_3 = v6_12;
                            StringBuilder v4_0 = v13_3;
                            com.yunke.rpa.uni.UiObject v13_0 = v8_7;
                            v7_0.a = v2_3;
                            v7_0.b = v1_0;
                            v7_0.c = v4_0;
                            v7_0.d = v13_0;
                            v7_0.e = v11_0;
                            v7_0.h = 3;
                            com.yunke.rpa.uni.UiObject v17 = v4_0;
                            StringBuilder v4_3 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v7_0, 3, 0);
                            if (v4_3 != v3_2) {
                                v6_2 = v2_3;
                                v2_4 = v4_3;
                                v4_4 = v11_0;
                                v8_3 = v13_0;
                                v13_1 = v17;
                                if (((Boolean) v2_4).booleanValue()) {
                                    v7_0.a = v6_2;
                                    v7_0.b = v1_0;
                                    v7_0.c = v13_1;
                                    v7_0.d = v8_3;
                                    v7_0.e = v4_4;
                                    v7_0.h = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(v8_3, v7_0) != v3_2) {
                                        v2_9 = 0;
                                        v7_0.a = v2_9;
                                        v7_0.b = v1_0;
                                        v7_0.c = v13_1;
                                        v7_0.d = v8_3;
                                        v7_0.e = v4_4;
                                        v7_0.h = 5;
                                        v2_4 = v6_2.p(v1_0, v7_0);
                                        if (v2_4 != v3_2) {
                                            int v2_11 = ((String) v2_4);
                                            if (v2_11 != 0) {
                                                Object v6_4 = com.yunke.helper.script.Script.a.n();
                                                StringBuilder v11_2 = new StringBuilder();
                                                v11_2.append("第二步搜索失败: ");
                                                v11_2.append(v2_11);
                                                com.yunke.util.j.a(v6_4, v11_2.toString());
                                                v7_0.b = v1_0;
                                                v7_0.c = v8_3;
                                                v7_0.d = v4_4;
                                                v7_0.h = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(v13_1, v7_0) != v3_2) {
                                                    StringBuilder v11_3 = v4_4;
                                                    com.yunke.rpa.uni.UiObject v13_2 = v8_3;
                                                    v7_0.b = v1_0;
                                                    v7_0.c = v13_2;
                                                    v7_0.d = v11_3;
                                                    v7_0.h = 7;
                                                    v2_4 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v7_0, 3, 0);
                                                    if (v2_4 != v3_2) {
                                                        v4_7 = v11_3;
                                                        v8_5 = v13_2;
                                                        if (((Boolean) v2_4).booleanValue()) {
                                                            v7_0.b = v1_0;
                                                            v7_0.c = v4_7;
                                                            v7_0.h = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(v8_5, v7_0) != v3_2) {
                                                                v7_0.b = v1_0;
                                                                v7_0.c = v4_7;
                                                                v7_0.h = 9;
                                                                v2_4 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.n(v7_0);
                                                                if (v2_4 != v3_2) {
                                                                    int v2_22 = ((String) v2_4);
                                                                    if (android.text.TextUtils.isEmpty(v2_22)) {
                                                                        v7_0.b = v1_0;
                                                                        v7_0.h = 10;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v4_7, v7_0) != v3_2) {
                                                                            if (v1_0 == null) {
                                                                            } else {
                                                                                Object v1_4 = com.yunke.rpa.api.By.a.q("TextView").n0("群聊").w0(1);
                                                                                v7_0.h = 11;
                                                                                v2_4 = v1_4.l0(5000, v7_0);
                                                                                if (v2_4 != v3_2) {
                                                                                    StringBuilder v4_10 = ((com.yunke.rpa.uni.UiObject) v2_4);
                                                                                    if (v4_10 != null) {
                                                                                        v7_0.h = 12;
                                                                                        if (com.yunke.rpa.uni.UiObject.C(v4_10, 0, 1, 0, v7_0, 4, 0) != v3_2) {
                                                                                        } else {
                                                                                            return v3_2;
                                                                                        }
                                                                                    } else {
                                                                                        return "未找到群聊选项";
                                                                                    }
                                                                                } else {
                                                                                    return v3_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v3_2;
                                                                        }
                                                                    } else {
                                                                        Object v1_9 = com.yunke.helper.script.Script.a.n();
                                                                        StringBuilder v3_4 = new StringBuilder();
                                                                        v3_4.append("第三步搜索失败: ");
                                                                        v3_4.append(v2_22);
                                                                        com.yunke.util.j.a(v1_9, v3_4.toString());
                                                                        return "未找到搜索按钮";
                                                                    }
                                                                } else {
                                                                    return v3_2;
                                                                }
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return "返回首页失败";
                                                        }
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    return "返回首页失败";
                                }
                            } else {
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v4_12 = v7_0.e;
                v8_7 = v7_0.d;
                v13_3 = v7_0.c;
                v1_0 = v7_0.b;
                v6_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 2:
                v4_12 = v7_0.e;
                v8_7 = v7_0.d;
                v13_3 = v7_0.c;
                v1_0 = v7_0.b;
                v6_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 3:
                v4_4 = v7_0.e;
                v8_3 = v7_0.d;
                v13_1 = v7_0.c;
                v1_0 = v7_0.b;
                v6_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 4:
                v4_4 = v7_0.e;
                v8_3 = v7_0.d;
                v13_1 = v7_0.c;
                v1_0 = v7_0.b;
                v6_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v2_9 = 0;
                break;
            case 5:
                v4_4 = v7_0.e;
                v8_3 = v7_0.d;
                v13_1 = v7_0.c;
                v1_0 = v7_0.b;
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 6:
                v4_4 = v7_0.d;
                v8_3 = v7_0.c;
                v1_0 = v7_0.b;
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 7:
                v4_7 = v7_0.d;
                v8_5 = v7_0.c;
                v1_0 = v7_0.b;
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 8:
                v4_7 = v7_0.c;
                v1_0 = v7_0.b;
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 9:
                v4_7 = v7_0.c;
                v1_0 = v7_0.b;
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 10:
                v1_0 = v7_0.b;
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v2_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final Object k(String p10, boolean p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e) p12);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e) p12).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e) p12).e = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$e v5 = v0_3;
        StringBuilder v12_3 = v5.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v5.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            StringBuilder v12_5 = com.yunke.rpa.api.By.a.q("TextView");
            com.yunke.rpa.uni.UiObject v1_4 = new StringBuilder();
            v1_4.append(p10);
            v1_4.append("(");
            StringBuilder v12_7 = v12_5.o0(v1_4.toString()).w0(1);
            v5.a = p10;
            v5.b = p11;
            v5.e = 1;
            v12_3 = v12_7.l0(3000, v5);
            if (v12_3 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_8 = ((com.yunke.rpa.uni.UiObject) v12_3);
                if (v1_8 == null) {
                    String v11_3 = new StringBuilder();
                    v11_3.append("未找到");
                    v11_3.append(p10);
                    v11_3.append("按钮");
                    return v11_3.toString();
                } else {
                    StringBuilder v12_10 = com.yunke.helper.script.Script.a.n();
                    int v3_3 = v1_8.Q0();
                    int v4_2 = new StringBuilder();
                    v4_2.append("----");
                    v4_2.append(p10);
                    v4_2.append("按钮---");
                    v4_2.append(v3_3);
                    com.yunke.util.j.c(v12_10, v4_2.toString());
                    if ((p11 == null) || (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.z(v1_8.Q0()) >= 2)) {
                        v5.a = 0;
                        v5.e = 2;
                        if (com.yunke.rpa.uni.UiObject.C(v1_8, 0, 1, 0, v5, 4, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前好友数量不足");
                        String v10_1 = v1_8.Q0();
                        StringBuilder v12_2 = new StringBuilder();
                        v12_2.append("当前好友数量不足");
                        v12_2.append(v10_1);
                        return v12_2.toString();
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p11 = v5.b;
                p10 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_3);
                }
            }
        }
        return 0;
    }

    public final Object l0(String p26, kotlin.coroutines.Continuation p27)
    {
        String v1_1;
        if (!(p27 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p0)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p0(this, p27);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p0) p27);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p0) p27).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$p0) p27).h = (v2_2 - -2147483648);
            }
        }
        int v4_6;
        int v0_7;
        Object v6_8;
        int v0_26;
        int v4_12;
        int v0_4;
        Object v12_5;
        int v14_3;
        int v0_1;
        int v4_0;
        int v4_5;
        int v16;
        Object v6_7;
        int v0_5 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v7_7 = 3000;
        long v9_1 = 2000;
        Object v12_6 = 0;
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---searchClickView--11111---");
                int v0_25 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                v4_12 = p26;
                v1_1.a = p26;
                v1_1.h = 1;
                v0_5 = v0_25.l0(2000, v1_1);
                if (v0_5 != v3_0) {
                    v0_26 = ((com.yunke.rpa.uni.UiObject) v0_5);
                    if (v0_26 != 0) {
                        v4_0 = v0_26;
                        v0_1 = v4_12;
                        v1_1.a = v0_1;
                        v1_1.b = v4_0;
                        v1_1.h = 3;
                        if (v4_0.O0(v0_1, 0, 1, v1_1) != v3_0) {
                            Object v6_3 = com.yunke.helper.script.Script.a.n();
                            int v4_1 = v4_0.R();
                            int v14_1 = new StringBuilder();
                            v14_1.append("two=");
                            v14_1.append(v4_1);
                            com.yunke.util.j.a(v6_3, v14_1.toString());
                            v1_1.a = v0_1;
                            v1_1.b = 0;
                            v1_1.h = 4;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
                                v4_5 = v0_1;
                                int v0_3 = com.yunke.helper.script.Script.a.n();
                                Object v6_5 = new StringBuilder();
                                v6_5.append("---searchClickView--2222---labelName=");
                                v6_5.append(v4_5);
                                com.yunke.util.j.c(v0_3, v6_5.toString());
                                v0_4 = com.blankj.utilcode.util.g1.g();
                                v6_7 = 0;
                                v14_3 = 5;
                                if (v6_7 >= v14_3) {
                                    return "未找到标签";
                                } else {
                                    v16 = v12_6;
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---searchClickView--repeat---");
                                    Object v12_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                                    v1_1.a = v4_5;
                                    v1_1.c = v0_4;
                                    v1_1.d = v14_3;
                                    v1_1.e = v6_7;
                                    v1_1.h = 5;
                                    Object v12_4 = v12_3.l0(v7_7, v1_1);
                                    if (v12_4 != v3_0) {
                                        v12_5 = v0_4;
                                        v0_5 = v12_4;
                                        v6_8 = v4_5;
                                        v4_6 = v6_7;
                                        int v0_6 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                        if (v0_6 == 0) {
                                            v0_7 = 0;
                                        } else {
                                            com.yunke.rpa.uni.UiObject v17_0 = com.yunke.helper.script.Script.a;
                                            com.yunke.util.j.c(v17_0.n(), "---searchClickView--repeat---1111");
                                            long v7_5 = v0_6.N(com.yunke.rpa.api.By.a.q("TextView").n0(v6_8).w0(1));
                                            if (v7_5 == 0) {
                                                com.yunke.util.j.c(v17_0.n(), "---searchClickView--repeat---3333");
                                                com.yunke.helper.accessibility.n.k1(v0_6.l().centerX(), (v12_5 / 2), 100, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16));
                                                v1_1.a = v6_8;
                                                v1_1.c = v12_5;
                                                v1_1.d = v14_3;
                                                v1_1.e = v4_6;
                                                v1_1.h = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1800, v1_1) != v3_0) {
                                                    v0_7 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                com.yunke.util.j.c(v17_0.n(), "---searchClickView--repeat---2222");
                                                v1_1.a = 0;
                                                v1_1.h = 6;
                                                if (com.yunke.rpa.uni.UiObject.C(v7_5, 0, 1, 0, v1_1, 4, 0) != v3_0) {
                                                    v1_1.h = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(v9_1, v1_1) != v3_0) {
                                                        return 0;
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            }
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
                    } else {
                        int v0_30 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框").w0(1);
                        v1_1.a = v4_12;
                        v1_1.h = 2;
                        v0_5 = v0_30.l0(2000, v1_1);
                        if (v0_5 != v3_0) {
                            v0_26 = ((com.yunke.rpa.uni.UiObject) v0_5);
                            if (v0_26 != 0) {
                            } else {
                                return "未找到输入框";
                            }
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_12 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                v4_12 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 3:
                v4_0 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                Object v6_12 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = v6_12;
                break;
            case 4:
                v4_5 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                v4_6 = v1_1.e;
                Object v6_10 = v1_1.d;
                int v14_4 = v1_1.c;
                int v15_7 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v16 = 0;
                v12_5 = v14_4;
                v14_3 = v6_10;
                v6_8 = v15_7;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_5);
                return 0;
            case 8:
                v4_6 = v1_1.e;
                v14_3 = v1_1.d;
                int v15_5 = v1_1.c;
                v6_8 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v16 = 0;
                v12_5 = v15_5;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v0_7 != 0) {
            v4_5 = v6_8;
            v7_7 = 3000;
            v9_1 = 2000;
            v6_7 = (v4_6 + 1);
            v0_4 = v12_5;
            v12_6 = v16;
        } else {
            return "未找到标签";
        }
    }

    public final Object m(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f) p18);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f) p18).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$f v7 = v1_1;
        Object v3_3;
        Object v3_18;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v4_21;
        Object v3_10;
        String v0_8;
        String v0_1 = v7.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将进入新建群聊界面，请勿操作屏幕");
                v7.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                    v7.d = 2;
                    v0_1 = com.yunke.helper.script.util.WeworkScriptUtil.a.x("消息", 2000, v7);
                    if (v0_1 != v1_2) {
                        Object v3_24 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v3_24 == null) {
                        } else {
                            v7.d = 3;
                            v0_8 = 0;
                            if (com.yunke.rpa.uni.UiObject.C(v3_24, 0, 1, 0, v7, 4, 0) != v1_2) {
                                v7.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了底部消息按钮");
                                    v3_18 = com.blankj.utilcode.util.g1.i();
                                    v7.a = v3_18;
                                    v7.d = 5;
                                    v4_21 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.P(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v0_8, v7, 1, v0_8);
                                    if (v4_21 != v1_2) {
                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v4_0 = ((com.yunke.rpa.uni.UiObject) v4_21);
                                        if (v4_0 != null) {
                                            int v5_1;
                                            int v5_0 = com.yunke.helper.script.Script.a;
                                            int v6_0 = v5_0.n();
                                            int v8_0 = v4_0.getViewIdResourceName();
                                            int v9_1 = new StringBuilder();
                                            v9_1.append("---first---");
                                            v9_1.append(v8_0);
                                            com.yunke.util.j.c(v6_0, v9_1.toString());
                                            com.yunke.util.j.c(v5_0.n(), "-找到首页顶部消息");
                                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v4_1 = v4_0.l();
                                            Object v3_2 = com.yunke.rpa.api.By.a.n(v4_1.right, 0, v3_18, (v4_1.bottom + v4_1.height())).m("TextView").F(2000);
                                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v4_5 = v5_0.n();
                                            if (v3_2 == null) {
                                                v5_1 = v0_8;
                                            } else {
                                                v5_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_2.size());
                                            }
                                            int v6_4 = new StringBuilder();
                                            v6_4.append("---objectList--11-");
                                            v6_4.append(v5_1);
                                            com.yunke.util.j.c(v4_5, v6_4.toString());
                                            if ((v3_2 != null) && (!v3_2.isEmpty())) {
                                                v7.d = 6;
                                                v3_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.E(v3_2, v7);
                                                if (v3_3 != v1_2) {
                                                    Object v3_4 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                                    if (v3_4 == null) {
                                                        v7.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                            Object v3_9 = com.yunke.rpa.api.By.a.q("ListView");
                                                            v7.d = 9;
                                                            v3_10 = v3_9.l0(100, v7);
                                                            if (v3_10 != v1_2) {
                                                                Object v3_11 = ((com.yunke.rpa.uni.UiObject) v3_10);
                                                                if (v3_11 == null) {
                                                                } else {
                                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v4_13 = com.yunke.rpa.api.By.a;
                                                                    int v5_8 = v3_11.N(v4_13.q("TextView").r0("发起"));
                                                                    if (v5_8 == 0) {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "clickMainSearch == null--加微信");
                                                                        v5_8 = v3_11.N(v4_13.q("TextView").o0("群聊"));
                                                                    }
                                                                    Object v3_13 = v5_8;
                                                                    if (v3_13 == null) {
                                                                        return "未找到添加好友弹窗";
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--clickMainSearch---群聊---");
                                                                        v7.d = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v3_13, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                                            v7.d = 11;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v1_2) {
                                                                                return v0_8;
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
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        v7.d = 7;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_4, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                return "未找到顶部添加按钮";
                                            }
                                        } else {
                                            return "未找到首页顶部消息";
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
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 0;
                break;
            case 5:
                v3_18 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_21 = v0_1;
                v0_8 = 0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_3 = v0_1;
                v0_8 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_10 = v0_1;
                v0_8 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = 0;
                return v0_8;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未找到首页消息按钮1";
    }

    public final Object m0(String p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q0)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q0(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q0) p11);
            int v1_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q0) p11).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q0) p11).e = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$q0 v5 = v0_3;
        int v1_4;
        Object v11_1 = v5.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_1);
                v5.a = this;
                v5.b = p10;
                v5.e = 1;
                v11_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.k0(this, 0, v5, 1, 0);
                if (v11_1 != v0_1) {
                    v1_4 = this;
                    Object v11_3 = ((String) v11_1);
                    if (v11_3 == null) {
                        v5.a = p10;
                        v5.b = 0;
                        v5.e = 2;
                        v11_1 = v1_4.Q(v5);
                        if (v11_1 != v0_1) {
                            Object v11_5 = ((com.yunke.rpa.uni.UiObject) v11_1);
                            if (v11_5 != null) {
                                if (p10.length() <= 0) {
                                } else {
                                    int v1_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    String v6_2 = new StringBuilder();
                                    v6_2.append("准备搜索群聊：");
                                    v6_2.append(p10);
                                    v1_8.f(v6_2.toString());
                                    v5.a = p10;
                                    v5.e = 3;
                                    if (v11_5.O0(p10, 0, 1, v5) != v0_1) {
                                        v5.a = p10;
                                        v5.e = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(3000, v5) != v0_1) {
                                            Object v10_18 = com.yunke.rpa.api.By.a.q("TextView").n0(p10);
                                            v5.a = 0;
                                            v5.e = 5;
                                            v11_1 = v10_18.l0(5000, v5);
                                            if (v11_1 != v0_1) {
                                                int v1_1 = ((com.yunke.rpa.uni.UiObject) v11_1);
                                                if (v1_1 == 0) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群聊查找失败");
                                                    v5.e = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                                    } else {
                                                        return v0_1;
                                                    }
                                                } else {
                                                    v5.e = 6;
                                                    if (com.yunke.rpa.uni.UiObject.C(v1_1, 0, 1, 0, v5, 4, 0) != v0_1) {
                                                        v5.e = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v5) != v0_1) {
                                                            return 0;
                                                        } else {
                                                            return v0_1;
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
                                        return v0_1;
                                    }
                                }
                            } else {
                                return "搜索框查找失败";
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return v11_3;
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p10 = ((String) v5.b);
                v1_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 2:
                p10 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 3:
                p10 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 4:
                p10 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_1);
                return 0;
            case 8:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "群聊查找失败";
    }

    public final Object n(boolean p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g) p21);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g) p21).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g) p21).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$g v7 = v1_1;
        Object v3_18;
        Object v3_23;
        int v4_3;
        Object v14_1;
        int v5_8;
        Object v3_1;
        String v0_3;
        String v0_8;
        Object v3_26;
        String v0_1 = v7.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将进入搜索界面，请勿操作屏幕");
                v0_8 = p20;
                v7.a = p20;
                v7.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                    v7.a = v0_8;
                    v7.d = 2;
                    Object v3_32 = com.yunke.helper.script.util.WeworkScriptUtil.a.x("消息", 2000, v7);
                    if (v3_32 != v1_2) {
                        v3_26 = v0_8;
                        v0_1 = v3_32;
                        String v0_11 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v0_11 == null) {
                        } else {
                            v7.a = v3_26;
                            v7.d = 3;
                            v14_1 = 1;
                            v0_3 = 0;
                            if (com.yunke.rpa.uni.UiObject.C(v0_11, 0, 1, 0, v7, 4, 0) != v1_2) {
                                v3_1 = v3_26;
                                v7.a = v3_1;
                                v7.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                    v7.a = v3_1;
                                    v7.d = 5;
                                    v4_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.P(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v0_3, v7, v14_1, v0_3);
                                    if (v4_3 != v1_2) {
                                        Object v12_0 = v3_1;
                                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v4_3);
                                        if (v4_4 != 0) {
                                            int v6_4;
                                            Object v3_2 = com.yunke.helper.script.Script.a;
                                            int v5_1 = v3_2.n();
                                            int v6_0 = v4_4.getViewIdResourceName();
                                            int v8_1 = new StringBuilder();
                                            v8_1.append("---clickMainTopSearch---first---");
                                            v8_1.append(v6_0);
                                            com.yunke.util.j.c(v5_1, v8_1.toString());
                                            int v4_5 = v4_4.l();
                                            int v5_5 = com.yunke.rpa.api.By.a.n(v4_5.right, 0, com.blankj.utilcode.util.g1.i(), (v4_5.bottom + v4_5.height())).m("TextView").F(2000);
                                            Object v3_3 = v3_2.n();
                                            if (v5_5 == 0) {
                                                v6_4 = v0_3;
                                            } else {
                                                v6_4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_5.size());
                                            }
                                            int v8_4 = new StringBuilder();
                                            v8_4.append("---clickMainTopSearch---objectList---");
                                            v8_4.append(v6_4);
                                            com.yunke.util.j.c(v3_3, v8_4.toString());
                                            if ((v5_5 != 0) && (!v5_5.isEmpty())) {
                                                if (v5_5.size() < 2) {
                                                } else {
                                                    if ((((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v5_5)).l().left - v4_5.right) <= 50) {
                                                        Object v3_12 = ((com.yunke.rpa.uni.UiObject) v5_5.get(v14_1));
                                                        v7.a = v12_0;
                                                        v7.d = 7;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_12, 0, 1, 0, v7, 4, 0) == v1_2) {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        Object v3_16 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v5_5));
                                                        v7.a = v12_0;
                                                        v7.d = 6;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_16, 0, 1, 0, v7, 4, 0) == v1_2) {
                                                            return v1_2;
                                                        }
                                                    }
                                                    v3_18 = v12_0;
                                                    v7.a = v3_18;
                                                    v7.d = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                        if (v3_18 == null) {
                                                            return v0_3;
                                                        } else {
                                                            Object v3_22 = com.yunke.rpa.api.By.a.q("TextView").n0("群聊").w0(v14_1);
                                                            v7.d = 9;
                                                            v3_23 = v3_22.l0(5000, v7);
                                                            if (v3_23 != v1_2) {
                                                                Object v3_24 = ((com.yunke.rpa.uni.UiObject) v3_23);
                                                                if (v3_24 == null) {
                                                                    v5_8 = v0_3;
                                                                    if (v5_8 != 0) {
                                                                        return v0_3;
                                                                    } else {
                                                                        v0_3 = "未找到搜索群聊字体";
                                                                        return v0_3;
                                                                    }
                                                                } else {
                                                                    v7.d = 10;
                                                                    if (com.yunke.rpa.uni.UiObject.C(v3_24, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                                        v5_8 = kotlin.Unit.INSTANCE;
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
                                                }
                                            } else {
                                                return "未找到顶部添加按钮";
                                            }
                                        } else {
                                            return "未找到首页顶部消息";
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
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                Object v3_27 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_8 = v3_27;
                break;
            case 2:
                v3_26 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v3_1 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_1 = 1;
                v0_3 = 0;
                break;
            case 4:
                v3_1 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_1 = 1;
                v0_3 = 0;
                break;
            case 5:
                v3_1 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_1 = 1;
                v4_3 = v0_1;
                v0_3 = 0;
                break;
            case 6:
            case 7:
                v3_18 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_1 = 1;
                v0_3 = 0;
                break;
            case 8:
                v3_18 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_1 = 1;
                v0_3 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_23 = v0_1;
                v0_3 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_3 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未找到首页消息按钮";
    }

    public final Object n0(String p38, int p39, int p40, int p41, java.util.List p42, java.util.List p43, java.util.List p44, String p45, Boolean p46, java.util.List p47, kotlin.coroutines.Continuation p48)
    {
        long v4_8;
        if (!(p48 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r0)) {
            v4_8 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r0(this, p48);
        } else {
            v4_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r0) p48);
            Object v5_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r0) p48).r;
            if ((v5_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$r0) p48).r = (v5_14 - -2147483648);
            }
        }
        int v1_15;
        int v3_24;
        int v12_11;
        int v39_2;
        int v1_18;
        int v3_28;
        int v2_45;
        java.util.Iterator v13_1;
        int v1_96;
        int v2_46;
        String v7_1;
        java.util.Iterator v13_2;
        String v7_2;
        int v15_5;
        int v10_26;
        int v1_99;
        String v7_4;
        java.util.Iterator v13_5;
        Object v11_1;
        String v7_5;
        Object v11_2;
        java.util.Iterator v13_7;
        long v4_6;
        int v16_3;
        int v9_43;
        int v1_106;
        Object v20_2;
        int v18_4;
        int v1_42;
        int v18_7;
        int v0_70;
        int v18_8;
        int v0_71;
        int v0_72;
        int v1_116;
        int v0_1;
        int v1_46;
        String v7_22;
        int v19_2;
        int v1_50;
        Object v11_22;
        java.util.Iterator v13_27;
        int v22_1;
        int v0_81;
        int v2_4;
        int v22_2;
        int v1_128;
        int v0_13;
        int v23_0;
        int v0_14;
        Object v38_5;
        int v8_0;
        int v14_0;
        Object v38_7;
        int v8_1;
        int v8_2;
        int v14_2;
        int v2_12;
        int v14_3;
        int v9_0;
        int v2_13;
        int v9_1;
        int v14_5;
        int v14_6;
        Object v5_3;
        Object v5_4;
        int v3_3;
        int v3_4;
        int v14_9;
        int v3_5;
        int v9_7;
        Object v5_10;
        int v10_1;
        Object v11_47;
        int v10_2;
        kotlin.Triple v6_0;
        int v12_4;
        int v1_7;
        int v12_5;
        int v1_8;
        long v4_0;
        int v12_6;
        kotlin.Triple v6_4;
        int v9_19;
        Object v38_29;
        int v12_7;
        int v1_10;
        kotlin.Triple v6_5;
        int v12_9;
        kotlin.Triple v6_7;
        int v1_12;
        int v12_10;
        int v14_28;
        int v3_6 = v4_8.p;
        Object v5_13 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_3 = "android.widget.TextView";
        int v15_9 = "到底了";
        switch (v4_8.r) {
            case 0:
                kotlin.Triple v6_11;
                kotlin.ResultKt.throwOnFailure(v3_6);
                int v3_30 = com.yunke.helper.script.Script.a.n();
                if (p42 == null) {
                    v6_11 = 0;
                } else {
                    v6_11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(p42.size());
                }
                String v7_29 = new StringBuilder();
                v7_29.append("已经拉取的列表friendsList=");
                v7_29.append(v6_11);
                v7_29.append("---currentCount=");
                v7_29.append(p40);
                com.yunke.util.j.c(v3_30, v7_29.toString());
                int v3_32 = new kotlin.jvm.internal.Ref$ObjectRef();
                v3_32.element = "";
                kotlin.Triple v6_17 = new kotlin.jvm.internal.Ref$BooleanRef();
                v4_8.a = this;
                v7_22 = p38;
                v4_8.b = p38;
                v4_8.c = p42;
                v9_43 = p43;
                v4_8.d = p43;
                v10_26 = p44;
                v4_8.e = p44;
                v11_47 = p45;
                v4_8.f = p45;
                v4_8.g = p46;
                v14_28 = p47;
                v4_8.h = p47;
                v4_8.i = v3_32;
                v4_8.j = v6_17;
                v4_8.k = p40;
                v4_8.l = p41;
                v4_8.m = p39;
                v4_8.r = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4_8) != v5_13) {
                    v0_72 = p39;
                    v2_46 = p41;
                    v1_128 = p42;
                    v20_2 = "到底了--44444";
                    v38_29 = p46;
                    v12_11 = v3_32;
                    v13_27 = v6_17;
                    v3_28 = this;
                    v6_4 = p40;
                    if ((v38_29 == null) || (!v38_29.booleanValue())) {
                        v4_8.a = v3_28;
                        v4_8.b = v7_22;
                        v4_8.c = v1_128;
                        v4_8.d = v9_43;
                        v4_8.e = v10_26;
                        v4_8.f = v11_47;
                        v4_8.g = v12_11;
                        v4_8.h = v13_27;
                        v4_8.i = 0;
                        v4_8.j = 0;
                        v4_8.k = v6_4;
                        v4_8.l = v2_46;
                        v4_8.m = v0_72;
                        v4_8.r = 3;
                        int v14_33 = v3_28.t(v4_8);
                        if (v14_33 != v5_13) {
                            v14_0 = v1_128;
                            v1_116 = v3_28;
                            v3_6 = v14_33;
                            v12_10 = v9_43;
                            v9_7 = v12_11;
                            v11_1 = v10_26;
                            v10_1 = v11_47;
                            if (((String) v3_6) == null) {
                                v4_8.a = v1_116;
                                v4_8.b = v7_22;
                                v4_8.c = v14_0;
                                v4_8.d = v12_10;
                                v4_8.e = v11_1;
                                v4_8.f = v10_1;
                                v4_8.g = v9_7;
                                v4_8.h = v13_27;
                                v4_8.k = v6_4;
                                v4_8.l = v2_46;
                                v4_8.m = v0_72;
                                v4_8.r = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4_8) != v5_13) {
                                    v1_106 = v1_116;
                                    v0_71 = v0_72;
                                    v4_8.a = v1_106;
                                    v4_8.b = v14_0;
                                    v4_8.c = v12_10;
                                    v4_8.d = v11_1;
                                    v4_8.e = v10_1;
                                    v4_8.f = v9_7;
                                    v4_8.g = v13_27;
                                    v4_8.h = 0;
                                    v4_8.k = v6_4;
                                    v4_8.l = v2_46;
                                    v4_8.m = v0_71;
                                    v4_8.r = 5;
                                    v3_6 = v1_106.l0(v7_22, v4_8);
                                    if (v3_6 != v5_13) {
                                        v7_2 = v13_27;
                                        v13_1 = v12_10;
                                        int v3_38 = ((String) v3_6);
                                        if (v3_38 == 0) {
                                            int v3_42 = com.yunke.rpa.api.By.a.q("TextView").o0("确定").w0(1);
                                            v4_8.a = v1_106;
                                            v4_8.b = v14_0;
                                            v4_8.c = v13_1;
                                            v4_8.d = v11_1;
                                            v4_8.e = v10_1;
                                            v4_8.f = v9_7;
                                            v4_8.g = v7_2;
                                            v4_8.k = v6_4;
                                            v4_8.l = v2_46;
                                            v4_8.m = v0_71;
                                            v4_8.r = 6;
                                            long v21_12 = v0_71;
                                            int v12_16 = v1_106;
                                            v3_6 = v3_42.l0(3000, v4_8);
                                            if (v3_6 != v5_13) {
                                                v1_99 = v12_16;
                                                v0_70 = v21_12;
                                                int v3_43 = ((com.yunke.rpa.uni.UiObject) v3_6);
                                                if (v3_43 == 0) {
                                                    v18_8 = v0_70;
                                                    v0_81 = 0;
                                                    if (v0_81 != 0) {
                                                        int v0_92 = v18_8;
                                                        v4_8.a = v1_99;
                                                        v4_8.b = v14_0;
                                                        v4_8.c = v13_1;
                                                        v4_8.d = v11_1;
                                                        v4_8.e = v10_1;
                                                        v4_8.f = v9_7;
                                                        v4_8.g = v7_2;
                                                        v4_8.k = v6_4;
                                                        v4_8.l = v2_46;
                                                        v4_8.m = v0_92;
                                                        v4_8.r = 9;
                                                        v12_6 = v0_92;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_8) != v5_13) {
                                                            v1_96 = v1_99;
                                                            v2_45 = v2_46;
                                                            int v0_97 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("无结果").w0(1);
                                                            v4_8.a = v1_96;
                                                            v4_8.b = v14_0;
                                                            v4_8.c = v13_1;
                                                            v4_8.d = v11_1;
                                                            v4_8.e = v10_1;
                                                            v4_8.f = v9_7;
                                                            v4_8.g = v7_2;
                                                            v4_8.k = v6_4;
                                                            v4_8.l = v2_45;
                                                            v4_8.m = v12_6;
                                                            v4_8.r = 10;
                                                            int v3_54 = v1_96;
                                                            int v18_10 = v2_45;
                                                            int v0_98 = v0_97.l0(1500, v4_8);
                                                            if (v0_98 != v5_13) {
                                                                v1_50 = v3_54;
                                                                v2_12 = v18_10;
                                                                v3_6 = v0_98;
                                                                if (((com.yunke.rpa.uni.UiObject) v3_6) == null) {
                                                                    v4_8.a = v1_50;
                                                                    v4_8.b = v14_0;
                                                                    v4_8.c = v13_1;
                                                                    v4_8.d = v11_1;
                                                                    v4_8.e = v10_1;
                                                                    v4_8.f = v9_7;
                                                                    v4_8.g = v7_2;
                                                                    v4_8.h = 0;
                                                                    v4_8.i = 0;
                                                                    v4_8.j = 0;
                                                                    v4_8.k = v6_4;
                                                                    v4_8.l = v2_12;
                                                                    v4_8.m = v12_6;
                                                                    v4_8.r = 11;
                                                                    v3_6 = v1_50.F(v4_8);
                                                                    if (v3_6 != v5_13) {
                                                                        int v3_57 = ((com.yunke.rpa.uni.UiObject) v3_6);
                                                                        if (v3_57 != 0) {
                                                                            int v0_100 = v3_57.p();
                                                                            Object v38_33 = v1_50;
                                                                            int v1_144 = com.yunke.helper.script.Script.a.n();
                                                                            int v39_11 = v2_12;
                                                                            int v2_55 = new StringBuilder();
                                                                            Object v40_6 = v3_57;
                                                                            v2_55.append("listView==---");
                                                                            v2_55.append(v0_100);
                                                                            com.yunke.util.j.a(v1_144, v2_55.toString());
                                                                            v3_24 = v39_11;
                                                                            v2_13 = v0_100;
                                                                            v18_7 = v8_3;
                                                                            v8_2 = v14_0;
                                                                            v1_46 = 0;
                                                                            v0_14 = v38_33;
                                                                            v14_9 = v40_6;
                                                                            if (v1_46 >= v2_13) {
                                                                                v2_12 = v3_24;
                                                                                v1_15 = v15_9;
                                                                                v23_0 = v18_7;
                                                                                int v17 = 1;
                                                                                v15_5 = v5_13;
                                                                                v14_0 = v8_2;
                                                                                v5_13 = v15_5;
                                                                                v8_3 = v23_0;
                                                                                v15_9 = v1_15;
                                                                                v1_50 = v0_14;
                                                                            } else {
                                                                                if (v12_6 != 0) {
                                                                                    long v21_0 = v2_13;
                                                                                    if ((v8_2.size() + v6_4) < v3_24) {
                                                                                        Object v5_8;
                                                                                        int v2_1 = v14_9.o(v1_46);
                                                                                        if (v2_1 != 0) {
                                                                                            if (v2_1.isVisibleToUser()) {
                                                                                                int v1_1;
                                                                                                int v18_1;
                                                                                                v19_2 = v15_9;
                                                                                                int v22_0 = v5_13;
                                                                                                Object v5_0 = v18_7;
                                                                                                int v15_2 = v2_1.I(com.yunke.rpa.api.By.a.q(v5_0));
                                                                                                v23_0 = v5_0;
                                                                                                Object v5_1 = com.yunke.helper.script.Script.a.n();
                                                                                                if (v15_2 == 0) {
                                                                                                    v18_1 = v1_46;
                                                                                                    v1_1 = 0;
                                                                                                } else {
                                                                                                    v18_1 = v1_46;
                                                                                                    v1_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v15_2.size());
                                                                                                }
                                                                                                Object v38_2 = v12_6;
                                                                                                int v12_1 = new StringBuilder();
                                                                                                int v24_0 = v3_24;
                                                                                                v12_1.append("个数===");
                                                                                                v12_1.append(v1_1);
                                                                                                com.yunke.util.j.a(v5_1, v12_1.toString());
                                                                                                if ((!v15_2.isEmpty()) && (v15_2.size() != 1)) {
                                                                                                    v4_8.a = v0_14;
                                                                                                    v4_8.b = v8_2;
                                                                                                    v4_8.c = v13_1;
                                                                                                    v4_8.d = v11_1;
                                                                                                    v4_8.e = v10_1;
                                                                                                    v4_8.f = v9_7;
                                                                                                    v4_8.g = v7_2;
                                                                                                    v4_8.h = v14_9;
                                                                                                    v4_8.i = v2_1;
                                                                                                    v4_8.j = v15_2;
                                                                                                    v4_8.k = v6_4;
                                                                                                    int v1_5 = v24_0;
                                                                                                    v4_8.l = v1_5;
                                                                                                    int v12_3 = v38_2;
                                                                                                    v4_8.m = v12_3;
                                                                                                    v4_8.n = v21_0;
                                                                                                    Object v5_2 = v18_1;
                                                                                                    v4_8.o = v5_2;
                                                                                                    Object v38_4 = v2_1;
                                                                                                    v4_8.r = 15;
                                                                                                    int v2_3 = v0_14.A(v15_2, v4_8);
                                                                                                    int v3_2 = v22_0;
                                                                                                    if (v2_3 != v3_2) {
                                                                                                        v22_1 = v3_2;
                                                                                                        v3_3 = v8_2;
                                                                                                        v8_0 = v9_7;
                                                                                                        v18_4 = v15_2;
                                                                                                        v9_0 = v6_4;
                                                                                                        v6_0 = v12_3;
                                                                                                        v12_4 = v38_4;
                                                                                                        v38_5 = v2_3;
                                                                                                        v2_4 = v1_5;
                                                                                                        v1_8 = v5_2;
                                                                                                        v5_3 = v14_9;
                                                                                                        v14_2 = v7_2;
                                                                                                        v7_1 = v4_8;
                                                                                                        v4_0 = v21_0;
                                                                                                        int v15_4 = ((String) v38_5);
                                                                                                        int v24_1 = v4_0;
                                                                                                        long v4_1 = com.yunke.helper.script.Script.a.n();
                                                                                                        long v21_2 = v6_0;
                                                                                                        kotlin.Triple v6_2 = new StringBuilder();
                                                                                                        Object v38_6 = v2_4;
                                                                                                        v6_2.append("index===");
                                                                                                        v6_2.append(v1_8);
                                                                                                        v6_2.append("---name===");
                                                                                                        v6_2.append(v15_4);
                                                                                                        com.yunke.util.j.a(v4_1, v6_2.toString());
                                                                                                        if ((!android.text.TextUtils.isEmpty(v15_4)) && ((!v3_3.contains(v15_4)) && ((v13_1 == null) || ((v13_1.isEmpty()) || (!v13_1.contains(v15_4)))))) {
                                                                                                            v7_1.a = v0_14;
                                                                                                            v7_1.b = v3_3;
                                                                                                            v7_1.c = v13_1;
                                                                                                            v7_1.d = v11_1;
                                                                                                            v7_1.e = v10_1;
                                                                                                            v7_1.f = v8_0;
                                                                                                            v7_1.g = v14_2;
                                                                                                            v7_1.h = v5_3;
                                                                                                            v7_1.i = v12_4;
                                                                                                            v7_1.j = v15_4;
                                                                                                            v7_1.k = v9_0;
                                                                                                            v2_12 = v38_6;
                                                                                                            v7_1.l = v2_12;
                                                                                                            kotlin.Triple v6_3 = v21_2;
                                                                                                            v7_1.m = v6_3;
                                                                                                            v7_1.n = v24_1;
                                                                                                            v7_1.o = v1_8;
                                                                                                            v7_1.r = 17;
                                                                                                            v15_5 = v22_1;
                                                                                                            if (v0_14.G(v18_4, v7_1) != v15_5) {
                                                                                                                v11_2 = v15_4;
                                                                                                                v4_6 = v1_8;
                                                                                                                v1_10 = v3_3;
                                                                                                                v3_4 = v13_1;
                                                                                                                v13_2 = v12_4;
                                                                                                                v12_5 = v0_14;
                                                                                                                v0_1 = v6_3;
                                                                                                                v6_4 = v9_0;
                                                                                                                v9_1 = v5_3;
                                                                                                                v5_4 = v7_1;
                                                                                                                v7_2 = v14_2;
                                                                                                                v14_3 = v11_1;
                                                                                                                v39_2 = v24_1;
                                                                                                                Object v11_23;
                                                                                                                int v18_6 = v11_2;
                                                                                                                int v22_3 = v15_5;
                                                                                                                Object v11_7 = v13_2.I(com.yunke.rpa.api.By.a.q("android.widget.ImageView").C(1).r(1));
                                                                                                                java.util.Iterator v13_4 = com.yunke.helper.script.Script.a.n();
                                                                                                                int v15_8 = v11_7.size();
                                                                                                                Object v38_10 = v11_7;
                                                                                                                Object v11_9 = new StringBuilder();
                                                                                                                v11_9.append(v4_6);
                                                                                                                long v21_3 = v9_1;
                                                                                                                v11_9.append("图片list");
                                                                                                                v11_9.append(v15_8);
                                                                                                                com.yunke.util.j.a(v13_4, v11_9.toString());
                                                                                                                if (!v38_10.isEmpty()) {
                                                                                                                    Object v20_1;
                                                                                                                    Object v11_10 = v19_2;
                                                                                                                    int v9_6 = v20_2;
                                                                                                                    v13_5 = v21_3;
                                                                                                                    v15_5 = v22_3;
                                                                                                                    int v19_3 = v38_10.iterator();
                                                                                                                    if (v19_3.hasNext()) {
                                                                                                                        v20_1 = v19_3.next();
                                                                                                                        if (v19_3.hasNext()) {
                                                                                                                            v22_2 = v9_6;
                                                                                                                            int v9_9 = ((com.yunke.rpa.uni.UiObject) v20_1).l().left;
                                                                                                                            while(true) {
                                                                                                                                long v21_7 = v19_3.next();
                                                                                                                                v38_7 = v11_10;
                                                                                                                                Object v11_12 = ((com.yunke.rpa.uni.UiObject) v21_7).l().left;
                                                                                                                                if (v9_9 > v11_12) {
                                                                                                                                    v9_9 = v11_12;
                                                                                                                                    v20_1 = v21_7;
                                                                                                                                }
                                                                                                                                if (!v19_3.hasNext()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v11_10 = v38_7;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            v22_2 = v9_6;
                                                                                                                            v38_7 = v11_10;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v22_2 = v9_6;
                                                                                                                        v38_7 = v11_10;
                                                                                                                        v20_1 = 0;
                                                                                                                    }
                                                                                                                    int v9_11 = ((com.yunke.rpa.uni.UiObject) v20_1);
                                                                                                                    if (v9_11 != 0) {
                                                                                                                        long v21_9 = v0_1;
                                                                                                                        v9_11.t(0, 1);
                                                                                                                        v7_2.element = 1;
                                                                                                                        int v9_13 = com.yunke.helper.script.Script.a.n();
                                                                                                                        Object v11_17 = new StringBuilder();
                                                                                                                        v11_17.append("添加");
                                                                                                                        v11_17.append(v4_6);
                                                                                                                        v11_17.append("---name");
                                                                                                                        com.yunke.util.j.a(v9_13, v11_17.toString());
                                                                                                                        int v0_6 = v18_6;
                                                                                                                        v1_10.add(v0_6);
                                                                                                                        if (v14_3 != 0) {
                                                                                                                            Object v11_19;
                                                                                                                            int v9_15 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                                                                                            v9_15.setOperateObjectType(2);
                                                                                                                            if (!android.text.TextUtils.isEmpty(v10_1)) {
                                                                                                                                v11_19 = kotlin.text.StringsKt.toIntOrNull(v10_1);
                                                                                                                            } else {
                                                                                                                                v11_19 = 0;
                                                                                                                            }
                                                                                                                            v9_15.setParentId(v11_19);
                                                                                                                            v9_15.setNickname(v0_6);
                                                                                                                            v9_15.setObjectId(0);
                                                                                                                            v9_15.setAddMemberStatus(1);
                                                                                                                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_3.add(v9_15));
                                                                                                                        }
                                                                                                                        if ((v1_10.size() + v6_4) < v2_12) {
                                                                                                                            int v0_11 = (v21_9 - 1);
                                                                                                                            v5_4.a = v12_5;
                                                                                                                            v5_4.b = v1_10;
                                                                                                                            v5_4.c = v3_4;
                                                                                                                            v5_4.d = v14_3;
                                                                                                                            v5_4.e = v10_1;
                                                                                                                            v5_4.f = v8_0;
                                                                                                                            v5_4.g = v7_2;
                                                                                                                            v5_4.h = v13_5;
                                                                                                                            v5_4.i = 0;
                                                                                                                            v5_4.j = 0;
                                                                                                                            v5_4.k = v6_4;
                                                                                                                            v5_4.l = v2_12;
                                                                                                                            v5_4.m = v0_11;
                                                                                                                            Object v11_21 = v39_2;
                                                                                                                            v5_4.n = v11_21;
                                                                                                                            v5_4.o = v4_6;
                                                                                                                            v5_4.r = 20;
                                                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v5_4) != v15_5) {
                                                                                                                                v9_19 = v6_4;
                                                                                                                                v0_13 = v10_1;
                                                                                                                                v6_5 = v0_11;
                                                                                                                                v10_2 = v7_2;
                                                                                                                                v7_4 = v2_12;
                                                                                                                                v2_13 = v11_21;
                                                                                                                                v11_1 = v14_3;
                                                                                                                                v14_5 = v8_0;
                                                                                                                                v8_1 = v3_4;
                                                                                                                                v3_5 = v1_10;
                                                                                                                                if (v6_5 != null) {
                                                                                                                                    if (v4_6 != (v2_13 - 1)) {
                                                                                                                                        v11_22 = v0_13;
                                                                                                                                        v0_14 = v12_5;
                                                                                                                                        v12_6 = v6_5;
                                                                                                                                        v6_4 = v9_19;
                                                                                                                                        v9_7 = v14_5;
                                                                                                                                        v14_3 = v11_1;
                                                                                                                                        v1_15 = v38_7;
                                                                                                                                        v16_3 = v13_5;
                                                                                                                                        v20_2 = v22_2;
                                                                                                                                        int v18 = 2;
                                                                                                                                        v13_1 = v8_1;
                                                                                                                                        v8_2 = v3_5;
                                                                                                                                    } else {
                                                                                                                                        v5_4.a = v12_5;
                                                                                                                                        v5_4.b = v3_5;
                                                                                                                                        v5_4.c = v8_1;
                                                                                                                                        v5_4.d = v11_1;
                                                                                                                                        v5_4.e = v0_13;
                                                                                                                                        v5_4.f = v14_5;
                                                                                                                                        v5_4.g = v10_2;
                                                                                                                                        v5_4.h = 0;
                                                                                                                                        v5_4.k = v9_19;
                                                                                                                                        v5_4.l = v7_4;
                                                                                                                                        v5_4.m = v6_5;
                                                                                                                                        v5_4.r = 21;
                                                                                                                                        int v1_17 = v12_5.q0(v13_5, v5_4);
                                                                                                                                        if (v1_17 != v15_5) {
                                                                                                                                            v4_8 = v5_4;
                                                                                                                                            v2_12 = v7_4;
                                                                                                                                            v13_7 = v14_5;
                                                                                                                                            v14_6 = v0_13;
                                                                                                                                            v7_5 = v3_5;
                                                                                                                                            v3_6 = v1_17;
                                                                                                                                            v1_18 = v12_5;
                                                                                                                                            if (((Boolean) v3_6).booleanValue()) {
                                                                                                                                                v14_0 = v7_5;
                                                                                                                                                v7_2 = v10_2;
                                                                                                                                                v10_1 = v14_6;
                                                                                                                                                v0_14 = v1_18;
                                                                                                                                                v12_6 = v6_5;
                                                                                                                                                v6_4 = v9_19;
                                                                                                                                                v9_7 = v13_7;
                                                                                                                                                v20_2 = v22_2;
                                                                                                                                                v17 = 1;
                                                                                                                                                v1_15 = v38_7;
                                                                                                                                                v13_1 = v8_1;
                                                                                                                                            } else {
                                                                                                                                                v13_7.element = v38_7;
                                                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到底了--55555");
                                                                                                                                                return new kotlin.Triple(v13_7.element, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_2.element), v7_5);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            return v15_5;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return new kotlin.Triple(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.m(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_2.element), v3_5);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return new kotlin.Triple(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.j(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v1_10);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        if (v4_6 != (v39_2 - 1)) {
                                                                                                                            v11_23 = v38_7;
                                                                                                                        } else {
                                                                                                                            v5_4.a = v12_5;
                                                                                                                            v5_4.b = v1_10;
                                                                                                                            v5_4.c = v3_4;
                                                                                                                            v5_4.d = v14_3;
                                                                                                                            v5_4.e = v10_1;
                                                                                                                            v5_4.f = v8_0;
                                                                                                                            v5_4.g = v7_2;
                                                                                                                            v5_4.h = 0;
                                                                                                                            v5_4.i = 0;
                                                                                                                            v5_4.j = 0;
                                                                                                                            v5_4.k = v6_4;
                                                                                                                            v5_4.l = v2_12;
                                                                                                                            v5_4.m = v0_1;
                                                                                                                            v5_4.r = 19;
                                                                                                                            long v4_12 = v12_5.q0(v13_5, v5_4);
                                                                                                                            if (v4_12 != v15_5) {
                                                                                                                                v13_1 = v3_4;
                                                                                                                                v3_6 = v4_12;
                                                                                                                                v4_8 = v5_4;
                                                                                                                                v9_7 = v8_0;
                                                                                                                                v11_1 = v14_3;
                                                                                                                                v14_0 = v1_10;
                                                                                                                                v1_7 = v12_5;
                                                                                                                                if (((Boolean) v3_6).booleanValue()) {
                                                                                                                                    v12_6 = v0_1;
                                                                                                                                    v0_14 = v1_7;
                                                                                                                                    v20_2 = v22_2;
                                                                                                                                    v17 = 1;
                                                                                                                                    v1_15 = v38_7;
                                                                                                                                } else {
                                                                                                                                    v9_7.element = v38_7;
                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v22_2);
                                                                                                                                    return new kotlin.Triple(v9_7.element, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    if (v4_6 != (v39_2 - 1)) {
                                                                                                                        v13_5 = v21_3;
                                                                                                                        v15_5 = v22_3;
                                                                                                                        v11_23 = v19_2;
                                                                                                                        v22_2 = v20_2;
                                                                                                                    } else {
                                                                                                                        v5_4.a = v12_5;
                                                                                                                        v5_4.b = v1_10;
                                                                                                                        v5_4.c = v3_4;
                                                                                                                        v5_4.d = v14_3;
                                                                                                                        v5_4.e = v10_1;
                                                                                                                        v5_4.f = v8_0;
                                                                                                                        v5_4.g = v7_2;
                                                                                                                        v5_4.h = 0;
                                                                                                                        v5_4.i = 0;
                                                                                                                        v5_4.j = 0;
                                                                                                                        v5_4.k = v6_4;
                                                                                                                        v5_4.l = v2_12;
                                                                                                                        v5_4.m = v0_1;
                                                                                                                        v5_4.r = 18;
                                                                                                                        long v4_15 = v12_5.q0(v21_3, v5_4);
                                                                                                                        v15_5 = v22_3;
                                                                                                                        if (v4_15 != v15_5) {
                                                                                                                            v13_1 = v3_4;
                                                                                                                            v3_6 = v4_15;
                                                                                                                            v4_8 = v5_4;
                                                                                                                            v9_7 = v8_0;
                                                                                                                            v11_1 = v14_3;
                                                                                                                            v14_0 = v1_10;
                                                                                                                            v1_12 = v12_5;
                                                                                                                            if (((Boolean) v3_6).booleanValue()) {
                                                                                                                                v12_6 = v0_1;
                                                                                                                                v0_14 = v1_12;
                                                                                                                                v1_15 = v19_2;
                                                                                                                                v17 = 1;
                                                                                                                            } else {
                                                                                                                                v9_7.element = v19_2;
                                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v20_2);
                                                                                                                                return new kotlin.Triple(v9_7.element, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                v12_6 = v0_1;
                                                                                                                v0_14 = v12_5;
                                                                                                                v9_7 = v8_0;
                                                                                                                v16_3 = v13_5;
                                                                                                                v20_2 = v22_2;
                                                                                                                v18 = 2;
                                                                                                                v8_2 = v1_10;
                                                                                                                v13_1 = v3_4;
                                                                                                                v1_15 = v11_23;
                                                                                                                v11_22 = v10_1;
                                                                                                                v10_2 = v7_2;
                                                                                                                v7_4 = v2_12;
                                                                                                                v2_13 = v39_2;
                                                                                                            }
                                                                                                        } else {
                                                                                                            v2_12 = v38_6;
                                                                                                            v12_7 = v0_14;
                                                                                                            long v4_16 = v3_3;
                                                                                                            v6_7 = v21_2;
                                                                                                            v15_5 = v22_1;
                                                                                                            int v3_16 = v1_8;
                                                                                                            v1_15 = v19_2;
                                                                                                            if (v3_16 != (v24_1 - 1)) {
                                                                                                                v11_22 = v10_1;
                                                                                                                v10_2 = v14_2;
                                                                                                                v14_3 = v11_1;
                                                                                                                v16_3 = v5_3;
                                                                                                                v5_4 = v7_1;
                                                                                                                v0_14 = v12_7;
                                                                                                                v7_4 = v2_12;
                                                                                                                v12_6 = v6_7;
                                                                                                                v6_4 = v9_0;
                                                                                                                v2_13 = v24_1;
                                                                                                                v9_7 = v8_0;
                                                                                                                v8_2 = v4_16;
                                                                                                                v4_6 = v3_16;
                                                                                                            } else {
                                                                                                                v7_1.a = v12_7;
                                                                                                                v7_1.b = v4_16;
                                                                                                                v7_1.c = v13_1;
                                                                                                                v7_1.d = v11_1;
                                                                                                                v7_1.e = v10_1;
                                                                                                                v7_1.f = v8_0;
                                                                                                                v7_1.g = v14_2;
                                                                                                                v7_1.h = 0;
                                                                                                                v7_1.i = 0;
                                                                                                                v7_1.j = 0;
                                                                                                                v7_1.k = v9_0;
                                                                                                                v7_1.l = v2_12;
                                                                                                                v7_1.m = v6_7;
                                                                                                                v7_1.r = 16;
                                                                                                                v3_6 = v12_7.q0(v5_3, v7_1);
                                                                                                                if (v3_6 != v15_5) {
                                                                                                                    v14_0 = v4_16;
                                                                                                                    v4_8 = v7_1;
                                                                                                                    v7_2 = v14_2;
                                                                                                                    if (((Boolean) v3_6).booleanValue()) {
                                                                                                                        v0_14 = v12_7;
                                                                                                                        v17 = 1;
                                                                                                                        v12_6 = v6_7;
                                                                                                                        v6_4 = v9_0;
                                                                                                                        v9_7 = v8_0;
                                                                                                                    } else {
                                                                                                                        v8_0.element = v1_15;
                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v20_2);
                                                                                                                        return new kotlin.Triple(v8_0.element, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        v15_5 = v3_2;
                                                                                                        return v15_5;
                                                                                                    }
                                                                                                } else {
                                                                                                    v12_6 = v38_2;
                                                                                                    v5_8 = v18_1;
                                                                                                    v1_15 = v19_2;
                                                                                                    v15_5 = v22_0;
                                                                                                    v2_12 = v24_0;
                                                                                                    if (v5_8 == (v21_0 - 1)) {
                                                                                                        v4_8.a = v0_14;
                                                                                                        v4_8.b = v8_2;
                                                                                                        v4_8.c = v13_1;
                                                                                                        v4_8.d = v11_1;
                                                                                                        v4_8.e = v10_1;
                                                                                                        v4_8.f = v9_7;
                                                                                                        v4_8.g = v7_2;
                                                                                                        v4_8.h = 0;
                                                                                                        v4_8.i = 0;
                                                                                                        v4_8.j = 0;
                                                                                                        v4_8.k = v6_4;
                                                                                                        v4_8.l = v2_12;
                                                                                                        v4_8.m = v12_6;
                                                                                                        v4_8.r = 14;
                                                                                                        v5_10 = v0_14.q0(v14_9, v4_8);
                                                                                                        if (v5_10 != v15_5) {
                                                                                                            v14_0 = v8_2;
                                                                                                            if (((Boolean) v5_10).booleanValue()) {
                                                                                                            } else {
                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到底了--333333");
                                                                                                                v9_7.element = v1_15;
                                                                                                                return new kotlin.Triple(v1_15, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                if (v1_46 != (v21_0 - 1)) {
                                                                                                    v5_8 = v1_46;
                                                                                                    v1_15 = v15_9;
                                                                                                    v15_5 = v5_13;
                                                                                                    v2_12 = v3_24;
                                                                                                    v23_0 = v18_7;
                                                                                                    v18 = 2;
                                                                                                } else {
                                                                                                    v4_8.a = v0_14;
                                                                                                    v4_8.b = v8_2;
                                                                                                    v4_8.c = v13_1;
                                                                                                    v4_8.d = v11_1;
                                                                                                    v4_8.e = v10_1;
                                                                                                    v4_8.f = v9_7;
                                                                                                    v4_8.g = v7_2;
                                                                                                    v4_8.h = 0;
                                                                                                    v4_8.i = 0;
                                                                                                    v4_8.j = 0;
                                                                                                    v4_8.k = v6_4;
                                                                                                    v4_8.l = v3_24;
                                                                                                    v4_8.m = v12_6;
                                                                                                    v4_8.r = 13;
                                                                                                    int v1_40 = v0_14.q0(v14_9, v4_8);
                                                                                                    if (v1_40 != v5_13) {
                                                                                                        v2_12 = v3_24;
                                                                                                        v14_0 = v8_2;
                                                                                                        v3_6 = v1_40;
                                                                                                        v1_42 = v0_14;
                                                                                                        if (((Boolean) v3_6).booleanValue()) {
                                                                                                            v0_14 = v1_42;
                                                                                                            v1_15 = v15_9;
                                                                                                            v23_0 = v18_7;
                                                                                                            v17 = 1;
                                                                                                            v15_5 = v5_13;
                                                                                                        } else {
                                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到底了--222222");
                                                                                                            v9_7.element = v15_9;
                                                                                                            return new kotlin.Triple(v15_9, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                                                        }
                                                                                                    } else {
                                                                                                        v15_5 = v5_13;
                                                                                                        return v15_5;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            if (v1_46 != (v21_0 - 1)) {
                                                                                            } else {
                                                                                                v4_8.a = v0_14;
                                                                                                v4_8.b = v8_2;
                                                                                                v4_8.c = v13_1;
                                                                                                v4_8.d = v11_1;
                                                                                                v4_8.e = v10_1;
                                                                                                v4_8.f = v9_7;
                                                                                                v4_8.g = v7_2;
                                                                                                v4_8.h = 0;
                                                                                                v4_8.i = 0;
                                                                                                v4_8.j = 0;
                                                                                                v4_8.k = v6_4;
                                                                                                v4_8.l = v3_24;
                                                                                                v4_8.m = v12_6;
                                                                                                v4_8.r = 12;
                                                                                                int v1_49 = v0_14.q0(v14_9, v4_8);
                                                                                                if (v1_49 != v5_13) {
                                                                                                    v2_12 = v3_24;
                                                                                                    v14_0 = v8_2;
                                                                                                    v3_6 = v1_49;
                                                                                                    v1_42 = v0_14;
                                                                                                    if (((Boolean) v3_6).booleanValue()) {
                                                                                                    } else {
                                                                                                        v9_7.element = v15_9;
                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到底了--111111");
                                                                                                        return new kotlin.Triple(v9_7.element, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        v5_4 = v4_8;
                                                                                        v4_6 = v5_8;
                                                                                        v16_3 = v14_9;
                                                                                        v14_3 = v11_1;
                                                                                        v11_22 = v10_1;
                                                                                        v10_2 = v7_2;
                                                                                        v7_4 = v2_12;
                                                                                        v2_13 = v21_0;
                                                                                    } else {
                                                                                        return new kotlin.Triple(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.j(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v8_2);
                                                                                    }
                                                                                } else {
                                                                                    return new kotlin.Triple(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.m(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v8_2);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return new kotlin.Triple("没找到列表", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v9_7.element = "到底了";
                                                                    return new kotlin.Triple("到底了", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        v9_7.element = "没找到确定按钮";
                                                        return new kotlin.Triple("没找到确定按钮", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                                    }
                                                } else {
                                                    v4_8.a = v1_99;
                                                    v4_8.b = v14_0;
                                                    v4_8.c = v13_1;
                                                    v4_8.d = v11_1;
                                                    v4_8.e = v10_1;
                                                    v4_8.f = v9_7;
                                                    v4_8.g = v7_2;
                                                    v4_8.k = v6_4;
                                                    v4_8.l = v2_46;
                                                    v4_8.m = v0_70;
                                                    v4_8.r = 7;
                                                    if (com.yunke.rpa.uni.UiObject.C(v3_43, 0, 1, 0, v4_8, 4, 0) != v5_13) {
                                                        v4_8.a = v1_99;
                                                        v4_8.b = v14_0;
                                                        v4_8.c = v13_1;
                                                        v4_8.d = v11_1;
                                                        v4_8.e = v10_1;
                                                        v4_8.f = v9_7;
                                                        v4_8.g = v7_2;
                                                        v4_8.k = v6_4;
                                                        v4_8.l = v2_46;
                                                        v4_8.m = v0_70;
                                                        v4_8.r = 8;
                                                        v12_9 = v0_70;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4_8) != v5_13) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签点击确定按钮");
                                                            v0_81 = kotlin.Unit.INSTANCE;
                                                            v18_8 = v12_9;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            v9_7.element = v3_38;
                                            return new kotlin.Triple(v3_38, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return new kotlin.Triple(v9_7.element, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_27.element), v14_0);
                            }
                        } else {
                        }
                    } else {
                        if ((v14_28 != 0) && (!v14_28.isEmpty())) {
                            v4_8.a = v3_28;
                            v4_8.b = v1_128;
                            v4_8.c = v9_43;
                            v4_8.d = v10_26;
                            v4_8.e = v11_47;
                            v4_8.f = v12_11;
                            v4_8.g = v13_27;
                            v4_8.h = 0;
                            v4_8.i = 0;
                            v4_8.j = 0;
                            v4_8.k = v6_4;
                            v4_8.l = v2_46;
                            v4_8.m = v0_72;
                            v4_8.r = 2;
                            String v7_33 = v3_28.B(v14_28, v4_8);
                            if (v7_33 != v5_13) {
                                v11_1 = v10_26;
                                v10_1 = v11_47;
                                v18_8 = v0_72;
                                v14_0 = v1_128;
                                v1_99 = v3_28;
                                v3_6 = v7_33;
                                v7_2 = v13_27;
                                v13_1 = v9_43;
                                v9_7 = v12_11;
                                int v3_48 = ((String) v3_6);
                                if (android.text.TextUtils.isEmpty(v3_48)) {
                                } else {
                                    return new kotlin.Triple(v3_48, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2.element), v14_0);
                                }
                            } else {
                            }
                        } else {
                            return new kotlin.Triple("未找到标签", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_27.element), v1_128);
                        }
                    }
                } else {
                }
            case 1:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                String v7_27 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.j);
                int v9_42 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.i);
                int v10_25 = ((java.util.List) v4_8.h);
                Object v11_45 = ((Boolean) v4_8.g);
                java.util.Iterator v13_32 = ((String) v4_8.f);
                int v14_27 = ((java.util.List) v4_8.e);
                Object v38_28 = v4_8.m;
                int v39_8 = ((java.util.List) v4_8.d);
                Object v40_3 = ((java.util.List) v4_8.c);
                int v41_3 = ((String) v4_8.b);
                int v1_127 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v14_28 = v10_25;
                v10_26 = v14_27;
                v0_72 = v38_28;
                v3_28 = v1_127;
                v38_29 = v11_45;
                v20_2 = "到底了--44444";
                v11_47 = v13_32;
                v1_128 = v40_3;
                v13_27 = v7_27;
                v12_11 = v9_42;
                v9_43 = v39_8;
                v7_22 = v41_3;
                break;
            case 2:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                v18_8 = v4_8.m;
                v1_99 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v20_2 = "到底了--44444";
                break;
            case 3:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                String v7_24 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.h);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.g);
                v10_1 = ((String) v4_8.f);
                v11_1 = ((java.util.List) v4_8.e);
                java.util.Iterator v13_29 = ((java.util.List) v4_8.d);
                v14_0 = ((java.util.List) v4_8.c);
                Object v38_27 = v4_8.m;
                int v39_7 = ((String) v4_8.b);
                v1_116 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_72 = v38_27;
                v20_2 = "到底了--44444";
                v12_10 = v13_29;
                v13_27 = v7_24;
                v7_22 = v39_7;
                break;
            case 4:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                String v7_21 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.h);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.g);
                v10_1 = ((String) v4_8.f);
                v11_1 = ((java.util.List) v4_8.e);
                java.util.Iterator v13_26 = ((java.util.List) v4_8.d);
                v14_0 = ((java.util.List) v4_8.c);
                Object v38_26 = v4_8.m;
                int v39_6 = ((String) v4_8.b);
                v1_106 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_71 = v38_26;
                v20_2 = "到底了--44444";
                v12_10 = v13_26;
                v13_27 = v7_21;
                v7_22 = v39_6;
                break;
            case 5:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_25 = v4_8.m;
                v1_106 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_71 = v38_25;
                v20_2 = "到底了--44444";
                break;
            case 6:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_24 = v4_8.m;
                v1_99 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_70 = v38_24;
                v20_2 = "到底了--44444";
                break;
            case 7:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_23 = v4_8.m;
                v1_99 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_70 = v38_23;
                v20_2 = "到底了--44444";
                break;
            case 8:
                v2_46 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_22 = v4_8.m;
                v1_99 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v20_2 = "到底了--44444";
                v12_9 = v38_22;
                break;
            case 9:
                v2_45 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_21 = v4_8.m;
                v1_96 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v20_2 = "到底了--44444";
                v12_6 = v38_21;
                break;
            case 10:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_19 = v4_8.m;
                v1_50 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v20_2 = "到底了--44444";
                v12_6 = v38_19;
                break;
            case 11:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_18 = v4_8.m;
                v1_50 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v20_2 = "到底了--44444";
                v12_6 = v38_18;
                break;
            case 12:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_17 = v4_8.m;
                v1_42 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v18_7 = "android.widget.TextView";
                v20_2 = "到底了--44444";
                v12_6 = v38_17;
                break;
            case 13:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_16 = v4_8.m;
                v1_42 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v18_7 = "android.widget.TextView";
                v20_2 = "到底了--44444";
                v12_6 = v38_16;
                break;
            case 14:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_15 = v4_8.m;
                int v1_84 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_14 = v1_84;
                v23_0 = "android.widget.TextView";
                v20_2 = "到底了--44444";
                v1_15 = "到底了";
                v12_6 = v38_15;
                v15_5 = v5_13;
                v5_10 = v3_6;
                break;
            case 15:
                int v2_44 = v4_8.n;
                v6_0 = v4_8.m;
                String v7_8 = v4_8.l;
                v9_0 = v4_8.k;
                int v10_7 = ((java.util.List) v4_8.j);
                Object v11_28 = ((com.yunke.rpa.uni.UiObject) v4_8.i);
                java.util.Iterator v13_13 = ((com.yunke.rpa.uni.UiObject) v4_8.h);
                v14_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                Object v38_14 = v4_8.o;
                int v39_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                Object v40_2 = ((String) v4_8.e);
                int v41_2 = ((java.util.List) v4_8.d);
                String v42_2 = ((java.util.List) v4_8.c);
                int v43_2 = ((java.util.List) v4_8.b);
                int v1_81 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v4_0 = v2_44;
                v2_4 = v7_8;
                v7_1 = v4_8;
                v0_14 = v1_81;
                v22_1 = v5_13;
                v23_0 = "android.widget.TextView";
                v18_4 = v10_7;
                v20_2 = "到底了--44444";
                v5_3 = v13_13;
                v19_2 = "到底了";
                v1_8 = v38_14;
                v8_0 = v39_5;
                v10_1 = v40_2;
                v13_1 = v42_2;
                v38_5 = v3_6;
                v12_4 = v11_28;
                v11_1 = v41_2;
                v3_3 = v43_2;
                break;
            case 16:
                v2_12 = v4_8.l;
                kotlin.Triple v6_9 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                int v9_25 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_13 = v4_8.m;
                int v1_67 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v23_0 = "android.widget.TextView";
                v8_0 = v9_25;
                v20_2 = "到底了--44444";
                v12_7 = v1_67;
                v9_0 = v6_9;
                v1_15 = "到底了";
                v6_7 = v38_13;
                v15_5 = v5_13;
                break;
            case 17:
                int v2_16 = v4_8.n;
                kotlin.Triple v6_6 = v4_8.m;
                String v7_6 = v4_8.l;
                int v9_21 = v4_8.k;
                int v10_4 = ((String) v4_8.j);
                Object v11_25 = ((com.yunke.rpa.uni.UiObject) v4_8.i);
                java.util.Iterator v13_9 = ((com.yunke.rpa.uni.UiObject) v4_8.h);
                int v14_8 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                Object v38_12 = v4_8.o;
                int v39_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                Object v40_1 = ((String) v4_8.e);
                int v41_1 = ((java.util.List) v4_8.d);
                String v42_1 = ((java.util.List) v4_8.c);
                int v43_1 = ((java.util.List) v4_8.b);
                int v1_41 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_1 = v6_6;
                v23_0 = "android.widget.TextView";
                v6_4 = v9_21;
                v20_2 = "到底了--44444";
                v9_1 = v13_9;
                v19_2 = "到底了";
                v8_0 = v39_4;
                v12_5 = v1_41;
                v39_2 = v2_16;
                v15_5 = v5_13;
                v2_12 = v7_6;
                v13_2 = v11_25;
                v7_2 = v14_8;
                v14_3 = v41_1;
                v1_10 = v43_1;
                v5_4 = v4_8;
                v11_2 = v10_4;
                v4_6 = v38_12;
                v10_1 = v40_1;
                v3_4 = v42_1;
                break;
            case 18:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_11 = v4_8.m;
                v1_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_1 = v38_11;
                v23_0 = "android.widget.TextView";
                v20_2 = "到底了--44444";
                v19_2 = "到底了";
                v15_5 = v5_13;
                break;
            case 19:
                v2_12 = v4_8.l;
                v6_4 = v4_8.k;
                v7_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v10_1 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                v13_1 = ((java.util.List) v4_8.c);
                v14_0 = ((java.util.List) v4_8.b);
                Object v38_3 = v4_8.m;
                v1_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v0_1 = v38_3;
                v23_0 = "android.widget.TextView";
                v22_2 = "到底了--44444";
                v38_7 = "到底了";
                v15_5 = v5_13;
                break;
            case 20:
                v2_13 = v4_8.n;
                v6_5 = v4_8.m;
                v7_4 = v4_8.l;
                v9_19 = v4_8.k;
                int v10_23 = ((com.yunke.rpa.uni.UiObject) v4_8.h);
                Object v11_46 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                java.util.Iterator v13_34 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                int v14_30 = ((String) v4_8.e);
                Object v38_30 = v4_8.o;
                int v39_9 = ((java.util.List) v4_8.d);
                Object v40_4 = ((java.util.List) v4_8.c);
                int v41_4 = ((java.util.List) v4_8.b);
                int v1_136 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v4_6 = v38_30;
                v38_7 = "到底了";
                v15_5 = v5_13;
                v5_4 = v4_8;
                v3_5 = v41_4;
                v23_0 = "android.widget.TextView";
                v22_2 = "到底了--44444";
                v0_13 = v14_30;
                v8_1 = v40_4;
                v12_5 = v1_136;
                v14_5 = v13_34;
                v13_5 = v10_23;
                v10_2 = v11_46;
                v11_1 = v39_9;
                break;
            case 21:
                v2_12 = v4_8.l;
                kotlin.Triple v6_10 = v4_8.k;
                v10_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v4_8.g);
                v13_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_8.f);
                v14_6 = ((String) v4_8.e);
                v11_1 = ((java.util.List) v4_8.d);
                int v9_31 = ((java.util.List) v4_8.c);
                v7_5 = ((java.util.List) v4_8.b);
                Object v38_20 = v4_8.m;
                v1_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v4_8.a);
                kotlin.ResultKt.throwOnFailure(v3_6);
                v23_0 = "android.widget.TextView";
                v8_1 = v9_31;
                v22_2 = "到底了--44444";
                v9_19 = v6_10;
                v6_5 = v38_20;
                v38_7 = "到底了";
                v15_5 = v5_13;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v15_9 = v1_15;
        v1_46 = (v4_6 + 1);
        v4_8 = v5_4;
        v5_13 = v15_5;
        v3_24 = v7_4;
        v7_2 = v10_2;
        v10_1 = v11_22;
        v11_1 = v14_3;
        v14_9 = v16_3;
        v18_7 = v23_0;
    }

    public final Object p(boolean p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h) p21);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h) p21).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h) p21).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$h v7 = v1_1;
        int v5_18;
        Object v13_0;
        Object v3_27;
        int v4_3;
        java.util.List v6_12;
        String v0_8;
        Object v3_24;
        String v0_1;
        Object v3_2;
        Object v3_16;
        String v0_2 = v7.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将进入搜索界面，请勿操作屏幕");
                v0_8 = p20;
                v7.a = p20;
                v7.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                    v7.a = v0_8;
                    v7.e = 2;
                    Object v3_33 = com.yunke.helper.script.util.WeworkScriptUtil.a.x("消息", 2000, v7);
                    if (v3_33 != v1_2) {
                        v3_27 = v0_8;
                        v0_2 = v3_33;
                        String v0_11 = ((com.yunke.rpa.uni.UiObject) v0_2);
                        if (v0_11 == null) {
                        } else {
                            v7.a = v3_27;
                            v7.e = 3;
                            v13_0 = 1;
                            v0_1 = 0;
                            if (com.yunke.rpa.uni.UiObject.C(v0_11, 0, 1, 0, v7, 4, 0) != v1_2) {
                                v3_2 = v3_27;
                                v7.a = v3_2;
                                v7.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                    v7.a = v3_2;
                                    v7.e = 5;
                                    v4_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.P(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v0_1, v7, v13_0, v0_1);
                                    if (v4_3 != v1_2) {
                                        Object v11_0 = v3_2;
                                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v4_3);
                                        if (v4_4 != 0) {
                                            int v5_7;
                                            Object v3_3 = com.yunke.helper.script.Script.a;
                                            int v5_1 = v3_3.n();
                                            java.util.List v6_0 = v4_4.getViewIdResourceName();
                                            int v8_1 = new StringBuilder();
                                            v8_1.append("---clickMainTopSearch---first---");
                                            v8_1.append(v6_0);
                                            com.yunke.util.j.c(v5_1, v8_1.toString());
                                            int v4_5 = v4_4.l();
                                            int v5_2 = v4_5.right;
                                            int v5_3 = (v5_2 + ((v5_2 - v4_5.left) * 2));
                                            java.util.List v6_5 = v3_3.n();
                                            int v8_2 = v4_5.right;
                                            java.util.List v12_1 = new StringBuilder();
                                            v12_1.append("---clickMainTopSearch---first---");
                                            v12_1.append(v5_3);
                                            v12_1.append("---");
                                            v12_1.append(v8_2);
                                            com.yunke.util.j.c(v6_5, v12_1.toString());
                                            java.util.List v12_4 = com.yunke.rpa.api.By.a.n(v5_3, 0, com.blankj.utilcode.util.g1.i(), (v4_5.bottom + v4_5.height())).m("TextView").w0(v13_0).F(2000);
                                            Object v3_4 = v3_3.n();
                                            if (v12_4 == null) {
                                                v5_7 = v0_1;
                                            } else {
                                                v5_7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v12_4.size());
                                            }
                                            java.util.List v6_9 = new StringBuilder();
                                            v6_9.append("---clickMainTopSearch---objectList---");
                                            v6_9.append(v5_7);
                                            com.yunke.util.j.c(v3_4, v6_9.toString());
                                            if ((v12_4 != null) && (!v12_4.isEmpty())) {
                                                if (v12_4.size() < 2) {
                                                } else {
                                                    if ((((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v12_4)).l().left - v4_5.right) <= 50) {
                                                        Object v3_14 = ((com.yunke.rpa.uni.UiObject) v12_4.get(v13_0));
                                                        v7.a = v11_0;
                                                        v7.e = 7;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_14, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                            v3_16 = v11_0;
                                                            v7.b = v0_1;
                                                            v7.a = v3_16;
                                                            v7.e = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                                if (v3_16 == null) {
                                                                    return v0_1;
                                                                } else {
                                                                    Object v3_23 = com.yunke.rpa.api.By.a.q("TextView").n0("群聊").w0(v13_0);
                                                                    v7.e = 9;
                                                                    v3_24 = v3_23.l0(5000, v7);
                                                                    if (v3_24 != v1_2) {
                                                                        Object v3_25 = ((com.yunke.rpa.uni.UiObject) v3_24);
                                                                        if (v3_25 == null) {
                                                                            v5_18 = v0_1;
                                                                            if (v5_18 != 0) {
                                                                                return v0_1;
                                                                            } else {
                                                                                v0_1 = "未找到搜索群聊字体";
                                                                                return v0_1;
                                                                            }
                                                                        } else {
                                                                            v7.e = 10;
                                                                            if (com.yunke.rpa.uni.UiObject.C(v3_25, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                                                v5_18 = kotlin.Unit.INSTANCE;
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
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        Object v3_18 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v12_4));
                                                        v7.b = v12_4;
                                                        v7.a = v11_0;
                                                        v7.e = 6;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_18, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                            v3_16 = v11_0;
                                                            v6_12 = v12_4;
                                                            int v4_14 = com.yunke.helper.script.Script.a.n();
                                                            int v5_16 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v6_12)).l().left;
                                                            java.util.List v6_14 = new StringBuilder();
                                                            v6_14.append("objectList.first()===");
                                                            v6_14.append(v5_16);
                                                            com.yunke.util.j.c(v4_14, v6_14.toString());
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                }
                                            } else {
                                                return "未找到顶部添加按钮";
                                            }
                                        } else {
                                            return "未找到首页顶部消息";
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
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                Object v3_29 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_8 = v3_29;
                break;
            case 2:
                v3_27 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v3_2 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = 1;
                v0_1 = 0;
                break;
            case 4:
                v3_2 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = 1;
                v0_1 = 0;
                break;
            case 5:
                v3_2 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = 1;
                v4_3 = v0_2;
                v0_1 = 0;
                break;
            case 6:
                v3_16 = v7.a;
                v6_12 = ((java.util.List) v7.b);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = 1;
                v0_1 = 0;
                break;
            case 7:
                v3_16 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = 1;
                v0_1 = 0;
                break;
            case 8:
                v3_16 = v7.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = 1;
                v0_1 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v3_24 = v0_2;
                v0_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未找到首页消息按钮";
    }

    public final Object r(String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i) p13);
            int v1_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i) p13).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$i v5 = v0_3;
        int v12_3;
        Object v13_3 = v5.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_3);
                v5.a = p12;
                v5.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1100, v5) != v0_1) {
                    Object v13_9 = com.yunke.rpa.api.By.a.q("TextView").n0("查看全部群成员").w0(1);
                    v5.a = p12;
                    v5.d = 2;
                    v13_3 = v13_9.l0(1000, v5);
                    if (v13_3 != v0_1) {
                        if (((com.yunke.rpa.uni.UiObject) v13_3) == null) {
                        } else {
                            Object v13_11 = com.blankj.utilcode.util.g1.i();
                            int v1_6 = com.blankj.utilcode.util.g1.g();
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----goToGroupSettingPage--当前还是存在-查看全部群成员， 再次点击一下---1");
                            com.yunke.helper.accessibility.n.k1((v13_11 / 2), (v1_6 - 300), 300, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                            v5.a = p12;
                            v5.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                int v12_16 = com.yunke.rpa.api.By.a.q("TextView").n0(p12).w0(1);
                                v5.a = 0;
                                v5.d = 4;
                                v13_3 = v12_16.l0(1000, v5);
                                if (v13_3 != v0_1) {
                                    int v1_9 = ((com.yunke.rpa.uni.UiObject) v13_3);
                                    if (v1_9 == 0) {
                                        v5.a = 0;
                                        v5.d = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        v5.a = v1_9;
                                        v5.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.C(v1_9, 0, 1, 0, v5, 4, 0) != v0_1) {
                                            v12_3 = v1_9;
                                            Object v13_2 = com.yunke.helper.script.Script.a.n();
                                            int v12_4 = v12_3.getViewIdResourceName();
                                            int v1_2 = new StringBuilder();
                                            v1_2.append("----goToGroupSettingPage--点击点击--");
                                            v1_2.append(v12_4);
                                            com.yunke.util.j.c(v13_2, v1_2.toString());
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
                        }
                    } else {
                        return v0_1;
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 2:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 3:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 5:
                v12_3 = ((com.yunke.rpa.uni.UiObject) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object r0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u0)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u0(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u0) p8);
            com.yunke.helper.script.util.WeworkScriptUtil v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u0) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u0) p8).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$u0 v4 = v0_3;
        kotlin.Unit v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WeworkScriptUtil v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v4.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                v4.c = 2;
                if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object s(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j) p6);
            StringBuilder v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$j) p6).c = (v1_2 - -2147483648);
            }
        }
        int v6_1 = v0_2.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v0_2.c = 1;
            v6_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("确定", 1, v0_2);
            if (v6_1 != v1_1) {
                if (((String) v6_1) != null) {
                    v0_2.c = 2;
                    v6_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("完成", 1, v0_2);
                    if (v6_1 != v1_1) {
                        int v6_7 = ((String) v6_1);
                        if (v6_7 != 0) {
                            String v0_5 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v1_4 = new StringBuilder();
                            v1_4.append("---确定---");
                            v1_4.append(v6_7);
                            com.yunke.util.j.c(v0_5, v1_4.toString());
                            return 0;
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
        return "失败";
    }

    public final Object s0(kotlin.coroutines.Continuation p10)
    {
        String v0_4;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v0)) {
            v0_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v0(this, p10);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v0) p10);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v0) p10).d;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v0) p10).d = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$v0 v5 = v0_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_3;
        Object v10_12 = v5.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_12);
                v5.a = this;
                v5.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_2) {
                    v1_3 = this;
                    Object v10_17 = com.yunke.rpa.api.By.a.V0("当前群聊人数较多").w0(1);
                    v5.a = v1_3;
                    v5.d = 2;
                    v10_12 = v10_17.l0(1000, v5);
                    if (v10_12 != v0_2) {
                        if (((com.yunke.rpa.uni.UiObject) v10_12) == null) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到当前群聊人数较多的弹窗");
                            v5.a = 0;
                            v5.d = 7;
                            if (v1_3.t0(v5) != v0_2) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "找到当前群聊人数较多的弹窗");
                            Object v10_23 = com.yunke.rpa.api.By.a.R0("邀请").w0(1);
                            v5.a = v1_3;
                            v5.d = 3;
                            v10_12 = v10_23.l0(1000, v5);
                            if (v10_12 != v0_2) {
                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v8 = v1_3;
                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_11 = ((com.yunke.rpa.uni.UiObject) v10_12);
                                if (v1_11 == null) {
                                    v1_3 = v8;
                                } else {
                                    v5.a = v8;
                                    v5.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.C(v1_11, 0, 1, 0, v5, 4, 0) != v0_2) {
                                        v1_3 = v8;
                                        v5.a = v1_3;
                                        v5.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(3000, v5) != v0_2) {
                                            v5.a = v1_3;
                                            v5.d = 6;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.t0(v5) != v0_2) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击邀请按钮");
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
                    }
                } else {
                }
            case 1:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 2:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 3:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 4:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 5:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 6:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v10_12);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object t(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k)) {
            v0_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k) p13);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k) p13).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k) p13).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$k v5 = v0_4;
        Object v13_5 = v5.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v5.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_5);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickSearchView--11111---");
            v5.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(5000, v5) != v0_2) {
                v5.c = 2;
                v13_5 = com.yunke.helper.script.util.WeworkScriptUtil.a.H("标签筛选", v5);
                if (v13_5 != v0_2) {
                    Object v13_10 = ((com.yunke.rpa.uni.UiObject) v13_5);
                    if (v13_10 == null) {
                        v5.c = 5;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v5) == v0_2) {
                            return v0_2;
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickSearchView--22222---");
                        Object v13_11 = v13_10.l();
                        Object v13_14 = com.yunke.rpa.api.By.a.q("TextView").w0(1).h(v13_11.right, 0, com.blankj.utilcode.util.g1.i(), (v13_11.bottom + v13_11.height()));
                        v5.c = 3;
                        v13_5 = v13_14.l0(1000, v5);
                        if (v13_5 != v0_2) {
                            com.yunke.rpa.uni.UiObject v1_11 = ((com.yunke.rpa.uni.UiObject) v13_5);
                            if (v1_11 == null) {
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickSearchView--33333---");
                                v5.c = 4;
                                if (com.yunke.rpa.uni.UiObject.C(v1_11, 0, 1, 0, v5, 4, 0) != v0_2) {
                                    return 0;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_5);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_5);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_5);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v13_5);
                            return 0;
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_5);
                            }
                        }
                    }
                }
            }
        }
        return "搜索按钮点击失败";
    }

    public final Object t0(kotlin.coroutines.Continuation p13)
    {
        String v0_6;
        if (!(p13 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w0)) {
            v0_6 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w0(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w0) p13);
            String v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w0) p13).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w0) p13).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$w0 v5 = v0_6;
        Object v13_10 = v5.a;
        String v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v5.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_10);
            v5.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_4) {
                Object v13_14 = com.yunke.rpa.api.By.a.T0("群聊失败").w0(1);
                v5.c = 2;
                v13_10 = v13_14.l0(1000, v5);
                if (v13_10 != v0_4) {
                    Object v13_15 = ((com.yunke.rpa.uni.UiObject) v13_10);
                    if (v13_15 != null) {
                        Object v13_17;
                        Object v13_16 = v13_15.getText();
                        if (v13_16 == null) {
                            v13_17 = 0;
                        } else {
                            v13_17 = v13_16.toString();
                        }
                        if (v13_17 == null) {
                            v13_17 = "";
                        }
                        if (kotlin.text.StringsKt.startsWith$default(v13_17, "邀请", 0, 2, 0)) {
                            String v1_7 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v4_2 = new StringBuilder();
                            v4_2.append("找到群聊失败弹窗：");
                            v4_2.append(v13_17);
                            com.yunke.util.j.c(v1_7, v4_2.toString());
                            Object v13_21 = com.yunke.rpa.api.By.a.R0("我知道了").w0(1);
                            v5.c = 3;
                            v13_10 = v13_21.l0(1000, v5);
                            if (v13_10 != v0_4) {
                                String v1_12 = ((com.yunke.rpa.uni.UiObject) v13_10);
                                if (v1_12 != null) {
                                    v5.c = 4;
                                    if (com.yunke.rpa.uni.UiObject.C(v1_12, 0, 1, 0, v5, 4, 0) != v0_4) {
                                        v5.c = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_4) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击我知道了按钮");
                                        } else {
                                            return v0_4;
                                        }
                                    }
                                }
                            }
                        } else {
                            String v0_9 = com.yunke.helper.script.Script.a.n();
                            String v1_10 = new StringBuilder();
                            v1_10.append("群聊失败弹窗非邀请类型，忽略：");
                            v1_10.append(v13_17);
                            com.yunke.util.j.c(v0_9, v1_10.toString());
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_10);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_10);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_10);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v13_10);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_10);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到当前群聊人数较多的弹窗");
        return kotlin.Unit.INSTANCE;
    }

    public final Object u(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$l)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$l(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$l) p6);
            StringBuilder v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$l) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$l) p6).c = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v0_2.c = 1;
            v6_1 = this.k("确定", 1, v0_2);
            if (v6_1 != v1_1) {
                if (((String) v6_1) != null) {
                    v0_2.c = 2;
                    v6_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("完成", 1, v0_2);
                    if (v6_1 != v1_1) {
                        String v6_7 = ((String) v6_1);
                        if (v6_7 != null) {
                            String v0_5 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v1_4 = new StringBuilder();
                            v1_4.append("---确定按钮---");
                            v1_4.append(v6_7);
                            com.yunke.util.j.c(v0_5, v1_4.toString());
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object v(boolean p17, kotlin.coroutines.Continuation p18)
    {
        String v1_2;
        if (!(p18 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m)) {
            v1_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m(this, p18);
        } else {
            v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m) p18);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m) p18).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m) p18).c = (v2_2 - -2147483648);
            }
        }
        int v0_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$m v7 = v1_2;
        int v0_16 = v7.a;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v3_4 = v7.c;
        int v5_2 = 1;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v0_16);
            int v0_23 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.c(v0_23.n(), "-----clickTopSearchBtn---");
            com.yunke.rpa.uni.UiObject v3_6 = com.yunke.rpa.api.By.a;
            int v8_9 = com.yunke.rpa.uni.BySelector.G(v3_6.q("TextView").n0("选择联系人").w0(v5_2), 0, v5_2, 0);
            if ((v8_9 == 0) || (v8_9.isEmpty())) {
                v8_9 = com.yunke.rpa.uni.BySelector.G(v3_6.q("TextView").n0("发起群聊").w0(v5_2), 0, 1, 0);
            }
            if ((v8_9 == 0) || (v8_9.isEmpty())) {
                v8_9 = com.yunke.rpa.uni.BySelector.G(v3_6.q("TextView").n0("添加群成员").w0(v5_2), 0, v5_2, 0);
            }
            if ((v8_9 != 0) && (!v8_9.isEmpty())) {
                int v8_17 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v8_9));
                if (v8_17 != 0) {
                    com.yunke.util.j.c(v0_23.n(), "-----  --111");
                    int v8_18 = v8_17.l();
                    com.yunke.rpa.uni.UiObject v3_11 = com.yunke.rpa.uni.BySelector.G(v3_6.q("TextView").h(v8_18.right, 0, com.blankj.utilcode.util.g1.i(), (v8_18.bottom + v8_18.height())).w0(1), 0, 1, 0);
                    if (v3_11 != null) {
                        int v0_3 = v0_23.n();
                        int v6_0 = v3_11.size();
                        int v8_1 = new StringBuilder();
                        v8_1.append("---clickTopSearchBtn--222----tvList----");
                        v8_1.append(v6_0);
                        com.yunke.util.j.c(v0_3, v8_1.toString());
                        int v0_4 = v3_11.iterator();
                        while (v0_4.hasNext()) {
                            int v6_6 = ((com.yunke.rpa.uni.UiObject) v0_4.next());
                            int v8_5 = com.yunke.helper.script.Script.a.n();
                            int v6_7 = v6_6.getViewIdResourceName();
                            int v9_4 = new StringBuilder();
                            v9_4.append("---uuii----");
                            v9_4.append(v6_7);
                            com.yunke.util.j.c(v8_5, v9_4.toString());
                        }
                        if (p17) {
                            if (v3_11.size() >= 3) {
                                com.yunke.rpa.uni.UiObject v3_1 = ((com.yunke.rpa.uni.UiObject) v3_11.get((v3_11.size() - 2)));
                                v7.c = 3;
                                if (com.yunke.rpa.uni.UiObject.C(v3_1, 0, 1, 0, v7, 4, 0) != v1_4) {
                                    v0_10 = 4;
                                    v7.c = v0_10;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) == v1_4) {
                                        return v1_4;
                                    }
                                    return 0;
                                }
                            }
                        } else {
                            if (!v3_11.isEmpty()) {
                                com.yunke.rpa.uni.UiObject v3_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v3_11));
                                v7.c = 1;
                                if (com.yunke.rpa.uni.UiObject.C(v3_3, 0, 1, 0, v7, 4, 0) != v1_4) {
                                    v7.c = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_4) {
                                        return 0;
                                    }
                                    return 0;
                                }
                            }
                        }
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----clickTopSearchBtn---顶部搜索按钮查找失败");
                        return "顶部搜索按钮查找失败";
                    }
                }
                com.yunke.util.j.c(v0_23.n(), "-----clickTopSearchBtn---未找到顶部选择联系人");
                return "未找到顶部选择联系人";
            } else {
                com.yunke.util.j.c(v0_23.n(), "没找到联系人");
                return "没找到联系人";
            }
        } else {
            if (v3_4 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_16);
            } else {
                if (v3_4 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_16);
                    return 0;
                } else {
                    if (v3_4 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_16);
                        v0_10 = 4;
                    } else {
                        if (v3_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v0_16);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object x(String p30, String p31, boolean p32, String p33, kotlin.coroutines.Continuation p34)
    {
        Object v4_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_0 = p30;
        com.yunke.rpa.uni.BySelector v2_1 = p33;
        if (!(p34 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o)) {
            v4_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o(this, p34);
        } else {
            v4_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o) p34);
            android.graphics.Rect v5_20 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o) p34).j;
            if ((v5_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o) p34).j = (v5_20 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o v9_0 = v4_1;
        android.graphics.Rect v5_2;
        android.graphics.Rect v5_16;
        Object v3_32;
        com.yunke.rpa.uni.BySelector v2_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_11;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_2;
        android.graphics.Rect v5_12;
        java.util.Iterator v15_2;
        android.graphics.Rect v5_8;
        com.yunke.rpa.uni.UiObject v14_8;
        com.yunke.rpa.uni.UiObject v11_20;
        Object v3_0;
        com.yunke.rpa.uni.BySelector v22_1;
        com.yunke.rpa.uni.UiObject v11_12;
        com.yunke.rpa.uni.BySelector v22_2;
        android.graphics.Rect v13_1;
        Object v0_27;
        Object v3_3 = v9_0.h;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_1 = "TextView";
        switch (v9_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_3);
                Object v3_2 = com.yunke.helper.script.Script.a.n();
                android.graphics.Rect v5_4 = new StringBuilder();
                v5_4.append("---editAndSearch--");
                v5_4.append(p30);
                v5_4.append("---");
                v5_4.append(p31);
                v5_4.append("--companyName--");
                v5_4.append(p33);
                com.yunke.util.j.c(v3_2, v5_4.toString());
                v9_0.a = this;
                v9_0.b = p30;
                v9_0.c = p33;
                v3_0 = p32;
                v9_0.f = p32;
                v9_0.j = 1;
                v5_2 = this.Q(v9_0);
                if (v5_2 != v4_2) {
                    v13_1 = this;
                    android.graphics.Rect v5_7 = ((com.yunke.rpa.uni.UiObject) v5_2);
                    if (v5_7 != null) {
                        if (v1_0.length() <= 0) {
                        } else {
                            com.yunke.rpa.uni.UiObject v11_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            com.yunke.rpa.uni.UiObject v14_1 = new StringBuilder();
                            v14_1.append("准备搜索备注：");
                            v14_1.append(v1_0);
                            v11_8.f(v14_1.toString());
                            v9_0.a = v13_1;
                            v9_0.b = v1_0;
                            v9_0.c = v2_1;
                            v9_0.d = v5_7;
                            v9_0.f = v3_0;
                            v9_0.j = 2;
                            if (v5_7.O0(v1_0, 0, 1, v9_0) != v4_2) {
                                v5_8 = v2_1;
                                v2_2 = v5_7;
                                v11_12 = v1_0;
                                v1_2 = v3_0;
                                v9_0.a = v13_1;
                                v9_0.b = v11_12;
                                v9_0.c = v5_8;
                                v9_0.d = v2_2;
                                v9_0.f = v1_2;
                                v9_0.j = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v9_0) != v4_2) {
                                    v9_0.a = v13_1;
                                    v9_0.b = v11_12;
                                    v9_0.c = v5_8;
                                    v9_0.d = v2_2;
                                    v9_0.f = v1_2;
                                    v9_0.j = 4;
                                    v3_3 = v13_1.Z(v9_0);
                                    if (v3_3 != v4_2) {
                                        if (!((Boolean) v3_3).booleanValue()) {
                                            if (v5_8.length() <= 0) {
                                                Object v0_3 = com.yunke.rpa.api.By.a.q("TextView").n0(v11_12);
                                                v9_0.a = v2_2;
                                                v9_0.b = 0;
                                                v9_0.c = 0;
                                                v9_0.d = 0;
                                                v9_0.f = v1_2;
                                                v9_0.j = 11;
                                                v3_3 = v0_3.l0(5000, v9_0);
                                                if (v3_3 != v4_2) {
                                                    Object v0_5 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                                    if (v0_5 == null) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("备注查找失败");
                                                        v9_0.a = 0;
                                                        v9_0.b = 0;
                                                        v9_0.c = 0;
                                                        v9_0.d = 0;
                                                        v9_0.e = 0;
                                                        v9_0.j = 15;
                                                        if (v2_2.O0("", 0, 1, v9_0) != v4_2) {
                                                        } else {
                                                            return v4_2;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---查找备注成功，准备查看是否存在---");
                                                        android.graphics.Rect v5_11 = v0_5.l();
                                                        v9_0.a = v2_2;
                                                        v9_0.b = v0_5;
                                                        v9_0.j = 12;
                                                        v3_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.H(v5_11, v1_2, v9_0);
                                                        if (v3_3 != v4_2) {
                                                            v5_12 = v0_5;
                                                            if (!((Boolean) v3_3).booleanValue()) {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---点击点击---");
                                                                v9_0.a = 0;
                                                                v9_0.b = 0;
                                                                v9_0.j = 14;
                                                                if (com.yunke.rpa.uni.UiObject.C(v5_12, 0, 1, 0, v9_0, 4, 0) != v4_2) {
                                                                    return 0;
                                                                } else {
                                                                    return v4_2;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "当前好友已在群聊中，准备搜索下一个内容");
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前好友已在群聊中，准备搜索下一个内容");
                                                                v9_0.a = 0;
                                                                v9_0.b = 0;
                                                                v9_0.j = 13;
                                                                if (v2_2.O0("", 0, 1, v9_0) != v4_2) {
                                                                    return 0;
                                                                } else {
                                                                    return v4_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v4_2;
                                                        }
                                                    }
                                                } else {
                                                    return v4_2;
                                                }
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---准备查找企业外部员工---");
                                                Object v3_31 = com.blankj.utilcode.util.g1.i();
                                                com.yunke.rpa.uni.UiObject v11_18 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").n0(v11_12), 0, 1, 0);
                                                if (v11_18 == null) {
                                                } else {
                                                    v3_32 = v1_2;
                                                    v1_11 = v3_31;
                                                    v15_2 = v11_18.iterator();
                                                    v11_20 = v5_8;
                                                    if (!v15_2.hasNext()) {
                                                    } else {
                                                        android.graphics.Rect v5_15 = ((com.yunke.rpa.uni.UiObject) v15_2.next());
                                                        android.graphics.Rect v13_8 = v5_15.l();
                                                        v22_1 = v7_1;
                                                        com.yunke.rpa.uni.BySelector v16 = com.yunke.rpa.api.By.a.q(v7_1).h(v13_8.right, v13_8.top, v1_11, v13_8.bottom);
                                                        v9_0.a = v11_20;
                                                        v9_0.b = v2_2;
                                                        v9_0.c = v15_2;
                                                        v9_0.d = v5_15;
                                                        v9_0.e = v13_8;
                                                        v9_0.f = v3_32;
                                                        v9_0.g = v1_11;
                                                        v9_0.j = 7;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$o v19 = v9_0;
                                                        Object v0_26 = com.yunke.rpa.uni.BySelector.m0(v16, 0, v19, 1, 0);
                                                        if (v0_26 != v4_2) {
                                                            v3_3 = v0_26;
                                                            v0_27 = v3_32;
                                                            v14_8 = v5_15;
                                                            v5_16 = v13_8;
                                                            v9_0 = v19;
                                                            Object v3_34 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                                            if ((v3_34 == null) || ((v3_34.Q0().length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v3_34.Q0(), v11_20)))) {
                                                                v3_32 = v0_27;
                                                                v7_1 = v22_1;
                                                                Object v0 = this;
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---查找备注成功，准备查看是否存在---");
                                                                v9_0.a = v2_2;
                                                                v9_0.b = v14_8;
                                                                v9_0.c = 0;
                                                                v9_0.d = 0;
                                                                v9_0.e = 0;
                                                                v9_0.j = 8;
                                                                v3_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.H(v5_16, v0_27, v9_0);
                                                                if (v3_3 != v4_2) {
                                                                    v22_2 = v14_8;
                                                                    if (!((Boolean) v3_3).booleanValue()) {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---外部企业员工点击点击---");
                                                                        v9_0.a = 0;
                                                                        v9_0.b = 0;
                                                                        v9_0.j = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v22_2, 0, 1, 0, v9_0, 4, 0) != v4_2) {
                                                                            return 0;
                                                                        } else {
                                                                            return v4_2;
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "当前好友已在群聊中，准备搜索下一个内容");
                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前好友已在群聊中，准备搜索下一个内容");
                                                                        v9_0.a = 0;
                                                                        v9_0.b = 0;
                                                                        v9_0.j = 9;
                                                                        if (v2_2.O0("", 0, 1, v9_0) != v4_2) {
                                                                            return 0;
                                                                        } else {
                                                                            return v4_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v4_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v4_2;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            v9_0.a = v11_12;
                                            v9_0.b = v5_8;
                                            v9_0.c = v2_2;
                                            v9_0.d = 0;
                                            v9_0.f = v1_2;
                                            v9_0.j = 5;
                                            android.graphics.Rect v13_2 = v13_1.C(v11_12, 0, v9_0);
                                            if (v13_2 != v4_2) {
                                                v3_3 = v13_2;
                                                if (!android.text.TextUtils.isEmpty(((String) v3_3))) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前好友不存在该群聊，暂无搜索结果");
                                                    v9_0.a = 0;
                                                    v9_0.b = 0;
                                                    v9_0.c = 0;
                                                    v9_0.j = 6;
                                                    if (v2_2.O0("", 0, 1, v9_0) != v4_2) {
                                                        return "暂无搜索结果";
                                                    } else {
                                                        return v4_2;
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---removeFriendEditFriends-分隔查询找到了好友");
                                                }
                                            } else {
                                                return v4_2;
                                            }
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
                        }
                    } else {
                        return "搜索框查找失败";
                    }
                } else {
                    return v4_2;
                }
            case 1:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_1 = v9_0.f;
                v2_1 = ((String) v9_0.c);
                android.graphics.Rect v5_1 = ((String) v9_0.b);
                com.yunke.rpa.uni.UiObject v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v3_0 = v1_1;
                v1_0 = v5_1;
                v5_2 = v3_3;
                v13_1 = v11_1;
                break;
            case 2:
                v1_2 = v9_0.f;
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.d);
                v5_8 = ((String) v9_0.c);
                v11_12 = ((String) v9_0.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 3:
                v1_2 = v9_0.f;
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.d);
                v5_8 = ((String) v9_0.c);
                v11_12 = ((String) v9_0.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 4:
                v1_2 = v9_0.f;
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.d);
                v5_8 = ((String) v9_0.c);
                v11_12 = ((String) v9_0.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 5:
                v1_2 = v9_0.f;
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.c);
                v5_8 = ((String) v9_0.b);
                v11_12 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v3_3);
                return "暂无搜索结果";
            case 7:
                v1_11 = v9_0.g;
                com.yunke.rpa.uni.BySelector v2_6 = v9_0.f;
                v5_16 = ((android.graphics.Rect) v9_0.e);
                v14_8 = ((com.yunke.rpa.uni.UiObject) v9_0.d);
                v15_2 = ((java.util.Iterator) v9_0.c);
                android.graphics.Rect v13_10 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                v11_20 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v0_27 = v2_6;
                v22_1 = "TextView";
                v2_2 = v13_10;
                break;
            case 8:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_14 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v22_2 = v1_14;
                break;
            case 9:
            case 10:
                kotlin.ResultKt.throwOnFailure(v3_3);
                return 0;
            case 11:
                v1_2 = v9_0.f;
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 12:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v1_10 = ((com.yunke.rpa.uni.UiObject) v9_0.b);
                v2_2 = ((com.yunke.rpa.uni.UiObject) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v5_12 = v1_10;
                break;
            case 13:
            case 14:
                kotlin.ResultKt.throwOnFailure(v3_3);
                return 0;
            case 15:
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未查询到该好友";
    }

    public final int z(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        int v1_4;
        int v1_9 = kotlin.text.Regex.find$default(new kotlin.text.Regex("[（(](\\d+)[）)]"), p6, 0, 2, 0);
        if (v1_9 == 0) {
            v1_4 = 0;
        } else {
            int v1_0 = v1_9.getGroupValues();
            if (v1_0 == 0) {
            } else {
                int v1_2 = ((String) kotlin.collections.CollectionsKt.getOrNull(v1_0, 1));
                if (v1_2 == 0) {
                } else {
                    int v1_3 = kotlin.text.StringsKt.toIntOrNull(v1_2);
                    if (v1_3 == 0) {
                    } else {
                        v1_4 = v1_3.intValue();
                    }
                }
            }
        }
        String v2_5 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("---提取群人数---原文本: ");
        v3_2.append(p6);
        v3_2.append(", 提取结果: ");
        v3_2.append(v1_4);
        com.yunke.util.j.c(v2_5, v3_2.toString());
        return v1_4;
    }
}
