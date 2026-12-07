package com.yunke.helper.script.util;
public final class MultipleAccountSelectionSuspendUtil {
    public static final com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil a;
    public static final int b;

    static MultipleAccountSelectionSuspendUtil()
    {
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil();
        return;
    }

    private MultipleAccountSelectionSuspendUtil()
    {
        return;
    }

    public static synthetic Object B(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.A(p1, p2, p3, p4);
    }

    public static synthetic Object E(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.D(p1, p2, p3, p4);
    }

    public static final synthetic Object a(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j(p1, p2);
    }

    public static synthetic Object f(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, String p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.e(p1, p2, p3, p4);
    }

    private final boolean g(java.util.List p9, String p10, int p11, boolean p12)
    {
        int v1_2;
        if (p9 == null) {
            v1_2 = 0;
        } else {
            v1_2 = Integer.valueOf(p9.size());
        }
        String v2_2 = new StringBuilder();
        v2_2.append("---itemsList---size: ");
        v2_2.append(v1_2);
        com.yunke.util.j.c("AutoTaskQueueService", v2_2.toString());
        if (p9 != null) {
            java.util.Iterator v3_0 = p9.iterator();
            while (v3_0.hasNext()) {
                boolean v5_4;
                String v4_2 = ((com.yunke.rpa.uni.UiObject) v3_0.next());
                boolean v5_0 = v4_2.Q0();
                int v6_1 = new StringBuilder();
                v6_1.append("item----");
                v6_1.append(v5_0);
                com.yunke.util.j.c("AutoTaskQueueService", v6_1.toString());
                if (!android.text.TextUtils.isEmpty(v4_2.Q0())) {
                    v5_4 = v4_2.Q0();
                } else {
                    v5_4 = v4_2.F();
                }
                if (v5_4) {
                    int v6_3 = new StringBuilder();
                    v6_3.append("textOrDesc----");
                    v6_3.append(v5_4);
                    com.yunke.util.j.c("AutoTaskQueueService", v6_3.toString());
                    if (v5_4.length() <= 7) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_4, p10)) {
                            if ((kotlin.text.StringsKt.contains$default(v5_4, p10, 0, 2, 0)) && (p11 > 0)) {
                                com.yunke.util.j.c("AutoTaskQueueService", "item----22222");
                                if (!p12) {
                                    v4_2.q0();
                                    com.yunke.util.j.c("AutoTaskQueueService", "item----22222---item.oldClicks()");
                                }
                                return 1;
                            }
                        } else {
                            if (p11 != 0) {
                                if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_2, kotlin.collections.CollectionsKt.last(p9))) && (p11 > 0)) {
                                    com.yunke.util.j.c("AutoTaskQueueService", "---有可能名字一样，直接点吧");
                                    if (!p12) {
                                        v4_2.q0();
                                    }
                                    return 1;
                                }
                            } else {
                                com.yunke.util.j.c("AutoTaskQueueService", "item----11111");
                                if (!p12) {
                                    v4_2.q0();
                                }
                                return 1;
                            }
                        }
                    } else {
                        String v4_4 = new StringBuilder();
                        v4_4.append("跳过过长的文本: ");
                        v4_4.append(v5_4);
                        com.yunke.util.j.c("AutoTaskQueueService", v4_4.toString());
                    }
                }
            }
        }
        return 0;
    }

    private final Object h(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$c)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$c(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$c) p7);
            Object v1_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$c) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$c) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_4 = com.yunke.rpa.api.By.a.S0("选择要使用的应用程序").m("android.widget.TextView");
            v0_2.c = 1;
            v7_1 = v7_4.l0(-1, v0_2);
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
        if (v7_1 == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    private final Object j(String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$d v0_2;
        if (!(p8 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$d)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$d(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$d) p8);
            Object v1_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$d) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$d) p8).c = (v1_2 - -2147483648);
            }
        }
        String v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            Boolean v7_1 = com.yunke.rpa.api.By.a.x0(p7);
            v0_2.c = 1;
            v8_1 = v7_1.l0(-1, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        if (v8_1 == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public static synthetic Object o(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.n(p1, p2, p3, p4);
    }

    public static synthetic Object q(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.p(p1, p2, p3, p4);
    }

    public static synthetic Object s(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.r(p1, p2, p3, p4);
    }

    public static synthetic Object u(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.t(p1, p2, p3, p4);
    }

    public static synthetic Object w(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.v(p1, p2, p3, p4);
    }

    public static synthetic Object y(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.x(p1, p2, p3, p4);
    }

    public final Object A(String p12, int p13, boolean p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$i v0_2;
        if (!(p15 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$i)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$i(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$i) p15);
            Object v1_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$i) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$i) p15).g = (v1_2 - -2147483648);
            }
        }
        Integer v12_1;
        Object v15_2;
        com.yunke.rpa.uni.UiObject v14_1;
        int v2_1;
        Object v15_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                Object v15_20 = new StringBuilder();
                v15_20.append("--openVivoWechat---packageName");
                v15_20.append(p12);
                com.yunke.util.j.c("AutoTaskQueueService", v15_20.toString());
                Object v15_25 = com.yunke.rpa.api.By.a.q("TextView").n0(p12).w0(1);
                v0_2.a = p12;
                v0_2.c = p13;
                v0_2.d = p14;
                v0_2.g = 1;
                v15_1 = v15_25.l0(-1, v0_2);
                if (v15_1 != v1_1) {
                    Object v15_26 = ((com.yunke.rpa.uni.UiObject) v15_1);
                    int v2_14 = com.yunke.rpa.api.By.a.q("TextView");
                    int v8_14 = new StringBuilder();
                    v8_14.append("·");
                    v8_14.append(p12);
                    int v2_16 = v2_14.o0(v8_14.toString()).w0(1);
                    v0_2.a = p12;
                    v0_2.b = v15_26;
                    v0_2.c = p13;
                    v0_2.d = p14;
                    v0_2.g = 2;
                    int v2_0 = v2_16.l0(-1, v0_2);
                    if (v2_0 != v1_1) {
                        v2_1 = p12;
                        v12_1 = p14;
                        v14_1 = v15_26;
                        v15_1 = v2_0;
                        v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                        if (v15_2 != null) {
                        } else {
                            Object v15_4 = com.yunke.rpa.api.By.a.q("TextView");
                            int v8_2 = new StringBuilder();
                            v8_2.append(v2_1);
                            v8_2.append("(");
                            Object v15_6 = v15_4.o0(v8_2.toString()).w0(1);
                            v0_2.a = v2_1;
                            v0_2.b = v14_1;
                            v0_2.c = p13;
                            v0_2.d = v12_1;
                            v0_2.g = 3;
                            v15_1 = v15_6.l0(-1, v0_2);
                            if (v15_1 != v1_1) {
                                v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                if (v15_2 != null) {
                                } else {
                                    Object v15_8 = com.yunke.rpa.api.By.a.q("TextView");
                                    int v8_6 = new StringBuilder();
                                    v8_6.append(v2_1);
                                    v8_6.append("2");
                                    Object v15_10 = v15_8.o0(v8_6.toString()).w0(1);
                                    v0_2.a = v2_1;
                                    v0_2.b = v14_1;
                                    v0_2.c = p13;
                                    v0_2.d = v12_1;
                                    v0_2.g = 4;
                                    v15_1 = v15_10.l0(-1, v0_2);
                                    if (v15_1 != v1_1) {
                                        v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                        if (v15_2 != null) {
                                        } else {
                                            Object v15_12 = com.yunke.rpa.api.By.a.q("TextView");
                                            int v8_10 = new StringBuilder();
                                            v8_10.append(v2_1);
                                            v8_10.append("分身");
                                            Object v15_14 = v15_12.n0(v8_10.toString()).w0(1);
                                            v0_2.a = v2_1;
                                            v0_2.b = v14_1;
                                            v0_2.c = p13;
                                            v0_2.d = v12_1;
                                            v0_2.g = 5;
                                            v15_1 = v15_14.l0(-1, v0_2);
                                            if (v15_1 != v1_1) {
                                                v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                                if (v15_2 != null) {
                                                } else {
                                                    Object v15_16 = com.yunke.rpa.api.By.a.q("TextView");
                                                    StringBuilder v6_2 = new StringBuilder();
                                                    v6_2.append(v2_1);
                                                    v6_2.append("分身");
                                                    Object v15_18 = v15_16.v(v6_2.toString()).w0(1);
                                                    v0_2.a = v14_1;
                                                    v0_2.b = 0;
                                                    v0_2.c = p13;
                                                    v0_2.d = v12_1;
                                                    v0_2.g = 6;
                                                    v15_1 = v15_18.l0(-1, v0_2);
                                                    if (v15_1 != v1_1) {
                                                        v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p14 = v0_2.d;
                p13 = v0_2.c;
                p12 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                v12_1 = v0_2.d;
                p13 = v0_2.c;
                v14_1 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v2_1 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                v12_1 = v0_2.d;
                p13 = v0_2.c;
                v14_1 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v2_1 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                v12_1 = v0_2.d;
                p13 = v0_2.c;
                v14_1 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v2_1 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                v12_1 = v0_2.d;
                p13 = v0_2.c;
                v14_1 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v2_1 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                v12_1 = v0_2.d;
                p13 = v0_2.c;
                v14_1 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v12_1 == null) {
            if (p13 != 0) {
                if (v15_2 != null) {
                    v15_2.q0();
                }
            } else {
                if (v14_1 != null) {
                    v14_1.q0();
                }
            }
        }
        Integer v12_3 = new kotlin.jvm.internal.Ref$IntRef();
        if (v14_1 != null) {
            v12_3.element = (v12_3.element + 1);
        }
        if (v15_2 != null) {
            v12_3.element = (v12_3.element + 1);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v12_3.element);
    }

    public final Object C(String p9, int p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$j)) {
            v0_3 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$j(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$j) p11);
            com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v1_5 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$j) p11).f;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$j) p11).f = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$j v5 = v0_3;
        String v3_0;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v1_3;
        String v10_1;
        int v11_2 = v5.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_2);
                v5.a = this;
                v5.b = p9;
                v5.c = p10;
                v5.f = 1;
                if (this.z(2000, v5) != v0_1) {
                    v1_3 = this;
                    com.yunke.util.j.c("AutoTaskQueueService", "------啊啊啊啊----啊啊啊啊----");
                    if (!com.yunke.helper.script.Script.a.h()) {
                        v5.a = v1_3;
                        v5.b = p9;
                        v5.c = p10;
                        v5.f = 2;
                        v11_2 = v1_3.j("com.miui.securitycore", v5);
                        if (v11_2 != v0_1) {
                            v3_0 = p10;
                            v10_1 = p9;
                            if (!((Boolean) v11_2).booleanValue()) {
                                v5.a = v1_3;
                                v5.b = v10_1;
                                v5.c = v3_0;
                                v5.f = 4;
                                v11_2 = v1_3.j("com.huawei.android.internal.app", v5);
                                if (v11_2 != v0_1) {
                                    if (!((Boolean) v11_2).booleanValue()) {
                                        v5.a = v1_3;
                                        v5.b = v10_1;
                                        v5.c = v3_0;
                                        v5.f = 6;
                                        v11_2 = v1_3.j("com.android.intentresolver", v5);
                                        if (v11_2 != v0_1) {
                                            if (!((Boolean) v11_2).booleanValue()) {
                                                v5.a = v1_3;
                                                v5.b = v10_1;
                                                v5.c = v3_0;
                                                v5.f = 8;
                                                v11_2 = v1_3.j("com.vivo.doubleinstance", v5);
                                                if (v11_2 != v0_1) {
                                                    if (!((Boolean) v11_2).booleanValue()) {
                                                        v5.a = v1_3;
                                                        v5.b = v10_1;
                                                        v5.c = v3_0;
                                                        v5.f = 10;
                                                        v11_2 = v1_3.j("com.hihonor.android.internal.app", v5);
                                                        if (v11_2 != v0_1) {
                                                            if (!((Boolean) v11_2).booleanValue()) {
                                                                v5.a = v1_3;
                                                                v5.b = v10_1;
                                                                v5.c = v3_0;
                                                                v5.f = 12;
                                                                v11_2 = v1_3.h(v5);
                                                                if (v11_2 != v0_1) {
                                                                    if ((!((Boolean) v11_2).booleanValue()) && (!com.yunke.common.utils.b0.b("key_motorola", 0))) {
                                                                        v5.a = 0;
                                                                        v5.b = 0;
                                                                        v5.f = 14;
                                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.o(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                                            return kotlin.Unit.INSTANCE;
                                                                        } else {
                                                                            return v0_1;
                                                                        }
                                                                    } else {
                                                                        String v2_2 = v10_1;
                                                                        v5.a = 0;
                                                                        v5.b = 0;
                                                                        v5.f = 13;
                                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.E(v1_3, v2_2, v3_0, 0, v5, 4, 0) != v0_1) {
                                                                            return kotlin.Unit.INSTANCE;
                                                                        } else {
                                                                            return v0_1;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            } else {
                                                                v5.a = 0;
                                                                v5.b = 0;
                                                                v5.f = 11;
                                                                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.q(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                                    return kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            }
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        v5.a = 0;
                                                        v5.b = 0;
                                                        v5.f = 9;
                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.y(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                            return kotlin.Unit.INSTANCE;
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                v5.a = 0;
                                                v5.b = 0;
                                                v5.f = 7;
                                                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.B(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v0_1;
                                                }
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        v5.a = 0;
                                        v5.b = 0;
                                        v5.f = 5;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.s(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                v5.a = 0;
                                v5.b = 0;
                                v5.f = 3;
                                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.u(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p10 = v5.c;
                p9 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 2:
                Object v9_48 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v3_0 = v9_48;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 4:
                Object v9_47 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v3_0 = v9_47;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.Unit.INSTANCE;
            case 6:
                Object v9_46 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v3_0 = v9_46;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.Unit.INSTANCE;
            case 8:
                Object v9_45 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v3_0 = v9_45;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.Unit.INSTANCE;
            case 10:
                Object v9_44 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v3_0 = v9_44;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.Unit.INSTANCE;
            case 12:
                Object v9_26 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v3_0 = v9_26;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.Unit.INSTANCE;
            case 14:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object D(String p17, int p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v4_1;
        String v2_0 = p18;
        if (!(p20 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$k)) {
            v4_1 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$k(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$k) p20);
            kotlin.jvm.internal.Ref$ObjectRef v5_4 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$k) p20).h;
            if ((v5_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$k) p20).h = (v5_4 - -2147483648);
            }
        }
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v13_1;
        String v1_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v14_3;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v12_0;
        kotlin.jvm.internal.Ref$ObjectRef v5_0;
        String v9_0;
        String v4_2;
        String v6_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v14_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v11_1;
        java.util.Iterator v3_3 = v4_1.f;
        kotlin.jvm.internal.Ref$ObjectRef v5_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v6_7 = v4_1.h;
        if (v6_7 == null) {
            kotlin.ResultKt.throwOnFailure(v3_3);
            java.util.Iterator v3_8 = new StringBuilder();
            v3_8.append("---openMtlaWechat---packageName");
            v3_8.append(p17);
            v3_8.append("---index");
            v3_8.append(p18);
            com.yunke.util.j.c("AutoTaskQueueService", v3_8.toString());
            java.util.Iterator v3_12 = new kotlin.jvm.internal.Ref$ObjectRef();
            v3_12.element = new java.util.ArrayList();
            v4_1.a = this;
            v4_1.b = p17;
            v4_1.c = v3_12;
            v4_1.d = p18;
            v4_1.e = p19;
            v4_1.h = 1;
            if (this.z(1000, v4_1) != v5_3) {
                v11_1 = this;
                v14_1 = p17;
                v1_1 = p19;
                v6_1 = v3_12;
                java.util.Iterator v3_14 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
                v4_1.a = v11_1;
                v4_1.b = v14_1;
                v4_1.c = v6_1;
                v4_1.d = v2_0;
                v4_1.e = v1_1;
                v4_1.h = 2;
                v3_3 = v3_14.l0(-1, v4_1);
                if (v3_3 != v5_3) {
                    v13_1 = v14_1;
                    v14_3 = v11_1;
                    java.util.Iterator v3_15 = ((com.yunke.rpa.uni.UiObject) v3_3);
                    if (v3_15 != null) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_15.C0());
                    }
                    v4_1.a = v13_1;
                    v4_1.b = v6_1;
                    v9_0 = 0;
                    v4_1.c = 0;
                    v4_1.d = v2_0;
                    v4_1.e = v1_1;
                    v4_1.h = 3;
                    if (v14_3.z(1500, v4_1) != v5_3) {
                        v12_0 = v13_1;
                        java.util.Iterator v3_1 = com.yunke.rpa.api.By.a;
                        v3_1.F0();
                        java.util.Iterator v3_2 = v3_1.q("android.widget.ListView");
                        v4_1.a = v12_0;
                        v4_1.b = v6_1;
                        v4_1.d = v2_0;
                        v4_1.e = v1_1;
                        v4_1.h = 4;
                        v3_3 = v3_2.l0(-1, v4_1);
                        if (v3_3 != v5_3) {
                            v5_0 = v6_1;
                            v4_2 = v12_0;
                        } else {
                            return v5_3;
                        }
                    }
                }
            }
        } else {
            if (v6_7 == 1) {
                v1_1 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.c);
                v14_1 = ((String) v4_1.b);
                v11_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
            } else {
                if (v6_7 == 2) {
                    v1_1 = v4_1.e;
                    v2_0 = v4_1.d;
                    v6_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.c);
                    v13_1 = ((String) v4_1.b);
                    v14_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v4_1.a);
                    kotlin.ResultKt.throwOnFailure(v3_3);
                } else {
                    if (v6_7 == 3) {
                        v1_1 = v4_1.e;
                        v2_0 = v4_1.d;
                        v6_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.b);
                        v12_0 = ((String) v4_1.a);
                        kotlin.ResultKt.throwOnFailure(v3_3);
                        v9_0 = 0;
                    } else {
                        if (v6_7 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_1 = v4_1.e;
                            v2_0 = v4_1.d;
                            v5_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.b);
                            v4_2 = ((String) v4_1.a);
                            kotlin.ResultKt.throwOnFailure(v3_3);
                            v9_0 = 0;
                        }
                    }
                }
            }
        }
        String v7_4;
        java.util.Iterator v3_4 = ((com.yunke.rpa.uni.UiObject) v3_3);
        if (v3_4 == null) {
            v7_4 = v9_0;
        } else {
            java.util.Iterator v3_5 = v3_4.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").o0(v4_2));
            String v6_5 = v3_5.size();
            String v7_7 = new StringBuilder();
            v7_7.append("--Matching items count: ");
            v7_7.append(v6_5);
            v7_7.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v7_7.toString());
            java.util.Iterator v3_6 = v3_5.iterator();
            while (v3_6.hasNext()) {
                String v7_11 = ((com.yunke.rpa.uni.UiObject) v3_6.next());
                boolean v8_1 = v7_11.Q0();
                String v9_2 = new StringBuilder();
                v9_2.append("--Item text: ");
                v9_2.append(v8_1);
                v9_2.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v9_2.toString());
                if (v1_1 != null) {
                    if (!((java.util.ArrayList) v5_0.element).contains(v7_11.Q0())) {
                        ((java.util.ArrayList) v5_0.element).add(v7_11.Q0());
                    }
                } else {
                    boolean v8_8;
                    if (v2_0 <= null) {
                        v8_8 = v4_2;
                    } else {
                        boolean v8_10 = new StringBuilder();
                        v8_10.append(v4_2);
                        v8_10.append(" ");
                        v8_10.append(v2_0);
                        v8_8 = v8_10.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v7_11.Q0(), v8_8)) {
                        com.yunke.util.j.c("AutoTaskQueueService", "----click----");
                        v7_11.q0();
                        break;
                    }
                }
            }
            v7_4 = kotlin.Unit.INSTANCE;
        }
        if (v7_4 == null) {
            com.yunke.util.LogUtils.a.c("ListView not found");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(((java.util.ArrayList) v5_0.element).size());
    }

    public final Object c(String p9, int p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$a)) {
            v0_3 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$a(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$a) p11);
            com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v1_5 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$a) p11).f;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$a) p11).f = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$a v5 = v0_3;
        String v10_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v1_3;
        String v3_0;
        int v11_3 = v5.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_3);
                v5.a = this;
                v5.b = p9;
                v5.c = p10;
                v5.f = 1;
                if (this.z(2000, v5) != v0_1) {
                    v1_3 = this;
                    int v11_14 = new StringBuilder();
                    v11_14.append("------啊啊啊啊----");
                    v11_14.append(p9);
                    v11_14.append("----");
                    v11_14.append(p10);
                    com.yunke.util.j.c("AutoTaskQueueService", v11_14.toString());
                    if (!com.yunke.helper.script.Script.a.h()) {
                        v5.a = v1_3;
                        v5.b = p9;
                        v5.c = p10;
                        v5.f = 2;
                        v11_3 = v1_3.j("com.miui.securitycore", v5);
                        if (v11_3 != v0_1) {
                            v3_0 = p10;
                            v10_1 = p9;
                            if (!((Boolean) v11_3).booleanValue()) {
                                v5.a = v1_3;
                                v5.b = v10_1;
                                v5.c = v3_0;
                                v5.f = 4;
                                v11_3 = v1_3.j("com.huawei.android.internal.app", v5);
                                if (v11_3 != v0_1) {
                                    if (!((Boolean) v11_3).booleanValue()) {
                                        v5.a = v1_3;
                                        v5.b = v10_1;
                                        v5.c = v3_0;
                                        v5.f = 6;
                                        v11_3 = v1_3.j("com.android.intentresolver", v5);
                                        if (v11_3 != v0_1) {
                                            if (!((Boolean) v11_3).booleanValue()) {
                                                v5.a = v1_3;
                                                v5.b = v10_1;
                                                v5.c = v3_0;
                                                v5.f = 8;
                                                v11_3 = v1_3.j("com.vivo.doubleinstance", v5);
                                                if (v11_3 != v0_1) {
                                                    if (!((Boolean) v11_3).booleanValue()) {
                                                        v5.a = v1_3;
                                                        v5.b = v10_1;
                                                        v5.c = v3_0;
                                                        v5.f = 10;
                                                        v11_3 = v1_3.j("com.hihonor.android.internal.app", v5);
                                                        if (v11_3 != v0_1) {
                                                            if (!((Boolean) v11_3).booleanValue()) {
                                                                v5.a = v1_3;
                                                                v5.b = v10_1;
                                                                v5.c = v3_0;
                                                                v5.f = 12;
                                                                v11_3 = v1_3.h(v5);
                                                                if (v11_3 != v0_1) {
                                                                    if ((!((Boolean) v11_3).booleanValue()) && (!com.yunke.common.utils.b0.b("key_motorola", 0))) {
                                                                        v5.a = 0;
                                                                        v5.b = 0;
                                                                        v5.f = 14;
                                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.o(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                                            return kotlin.Unit.INSTANCE;
                                                                        } else {
                                                                            return v0_1;
                                                                        }
                                                                    } else {
                                                                        String v2_2 = v10_1;
                                                                        v5.a = 0;
                                                                        v5.b = 0;
                                                                        v5.f = 13;
                                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.w(v1_3, v2_2, v3_0, 0, v5, 4, 0) != v0_1) {
                                                                            return kotlin.Unit.INSTANCE;
                                                                        } else {
                                                                            return v0_1;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            } else {
                                                                v5.a = 0;
                                                                v5.b = 0;
                                                                v5.f = 11;
                                                                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.q(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                                    return kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            }
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        v5.a = 0;
                                                        v5.b = 0;
                                                        v5.f = 9;
                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.y(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                            return kotlin.Unit.INSTANCE;
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                v5.a = 0;
                                                v5.b = 0;
                                                v5.f = 7;
                                                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.B(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v0_1;
                                                }
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        v5.a = 0;
                                        v5.b = 0;
                                        v5.f = 5;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.s(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                v5.a = 0;
                                v5.b = 0;
                                v5.f = 3;
                                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.u(v1_3, v10_1, v3_0, 0, v5, 4, 0) != v0_1) {
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p10 = v5.c;
                p9 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 2:
                Object v9_48 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v3_0 = v9_48;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 4:
                Object v9_47 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v3_0 = v9_47;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return kotlin.Unit.INSTANCE;
            case 6:
                Object v9_46 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v3_0 = v9_46;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return kotlin.Unit.INSTANCE;
            case 8:
                Object v9_45 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v3_0 = v9_45;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return kotlin.Unit.INSTANCE;
            case 10:
                Object v9_44 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v3_0 = v9_44;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return kotlin.Unit.INSTANCE;
            case 12:
                Object v9_24 = v5.c;
                v10_1 = ((String) v5.b);
                v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v3_0 = v9_24;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return kotlin.Unit.INSTANCE;
            case 14:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object d(String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return this.e(p2, p3, 0, p4);
    }

    public final Object e(String p9, String p10, boolean p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$b v0_2;
        if (!(p12 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$b)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$b(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$b) p12);
            Object v1_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$b) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$b) p12).e = (v1_2 - -2147483648);
            }
        }
        Integer v9_2;
        Object v10_1;
        Integer v9_3;
        Object v12_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_2);
                Object v12_10 = new StringBuilder();
                v12_10.append("packageName:");
                v12_10.append(p9);
                v12_10.append(" -- appName: ");
                v12_10.append(p10);
                v12_10.append("---");
                v12_10.append(p11);
                com.yunke.util.j.c("AutoTaskQueueService", v12_10.toString());
                if (p11 != null) {
                    com.yunke.util.j.c("AutoTaskQueueService", "忽略2500毫秒");
                    v9_2 = this;
                    v0_2.a = v9_2;
                    v0_2.b = p10;
                    v0_2.e = 2;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                        v10_1 = v9_2;
                        v9_3 = p10;
                        v0_2.a = v10_1;
                        v0_2.b = v9_3;
                        v0_2.e = 3;
                        if (v10_1.z(1000, v0_2) != v1_1) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "微信")) || (!v10_1.k(v9_3))) {
                                if (!v10_1.l(v9_3)) {
                                    if (!v10_1.i(v9_3)) {
                                        if (!com.yunke.helper.script.Script.a.h()) {
                                            v0_2.a = v10_1;
                                            v0_2.b = v9_3;
                                            v0_2.e = 4;
                                            v12_2 = v10_1.j("com.miui.securitycore", v0_2);
                                            if (v12_2 != v1_1) {
                                                if (!((Boolean) v12_2).booleanValue()) {
                                                    v0_2.a = v10_1;
                                                    v0_2.b = v9_3;
                                                    v0_2.e = 6;
                                                    v12_2 = v10_1.j("com.huawei.android.internal.app", v0_2);
                                                    if (v12_2 != v1_1) {
                                                        if (!((Boolean) v12_2).booleanValue()) {
                                                            v0_2.a = v10_1;
                                                            v0_2.b = v9_3;
                                                            v0_2.e = 8;
                                                            v12_2 = v10_1.j("com.android.intentresolver", v0_2);
                                                            if (v12_2 != v1_1) {
                                                                if (!((Boolean) v12_2).booleanValue()) {
                                                                    v0_2.a = v10_1;
                                                                    v0_2.b = v9_3;
                                                                    v0_2.e = 10;
                                                                    v12_2 = v10_1.j("com.vivo.doubleinstance", v0_2);
                                                                    if (v12_2 != v1_1) {
                                                                        if (!((Boolean) v12_2).booleanValue()) {
                                                                            v0_2.a = v10_1;
                                                                            v0_2.b = v9_3;
                                                                            v0_2.e = 12;
                                                                            v12_2 = v10_1.j("com.hihonor.android.internal.app", v0_2);
                                                                            if (v12_2 != v1_1) {
                                                                                if (!((Boolean) v12_2).booleanValue()) {
                                                                                    v0_2.a = v10_1;
                                                                                    v0_2.b = v9_3;
                                                                                    v0_2.e = 14;
                                                                                    v12_2 = v10_1.h(v0_2);
                                                                                    if (v12_2 != v1_1) {
                                                                                        if (!((Boolean) v12_2).booleanValue()) {
                                                                                            v0_2.a = 0;
                                                                                            v0_2.b = 0;
                                                                                            v0_2.e = 16;
                                                                                            Integer v9_4 = v10_1.n(v9_3, 0, 1, v0_2);
                                                                                            if (v9_4 != v1_1) {
                                                                                                return v9_4;
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                            v0_2.a = 0;
                                                                                            v0_2.b = 0;
                                                                                            v0_2.e = 15;
                                                                                            Integer v9_5 = v10_1.v(v9_3, 0, 1, v0_2);
                                                                                            if (v9_5 != v1_1) {
                                                                                                return v9_5;
                                                                                            } else {
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    v0_2.a = 0;
                                                                                    v0_2.b = 0;
                                                                                    v0_2.e = 13;
                                                                                    Integer v9_6 = v10_1.p(v9_3, 0, 1, v0_2);
                                                                                    if (v9_6 != v1_1) {
                                                                                        return v9_6;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            v0_2.a = 0;
                                                                            v0_2.b = 0;
                                                                            v0_2.e = 11;
                                                                            Integer v9_7 = v10_1.x(v9_3, 0, 1, v0_2);
                                                                            if (v9_7 != v1_1) {
                                                                                return v9_7;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v0_2.a = 0;
                                                                    v0_2.b = 0;
                                                                    v0_2.e = 9;
                                                                    Integer v9_9 = v10_1.A(v9_3, 0, 1, v0_2);
                                                                    if (v9_9 != v1_1) {
                                                                        return v9_9;
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            v0_2.a = 0;
                                                            v0_2.b = 0;
                                                            v0_2.e = 7;
                                                            Integer v9_10 = v10_1.r(v9_3, 0, 1, v0_2);
                                                            if (v9_10 != v1_1) {
                                                                return v9_10;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v0_2.a = 0;
                                                    v0_2.b = 0;
                                                    v0_2.e = 5;
                                                    Integer v9_11 = v10_1.t(v9_3, 0, 1, v0_2);
                                                    if (v9_11 != v1_1) {
                                                        return v9_11;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                        }
                                    } else {
                                        com.yunke.util.j.c("AutoTaskQueueService", "--isDYMainUi--");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "--isXHSMainUi--");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                }
                            } else {
                                com.yunke.util.j.c("AutoTaskQueueService", "--isWechatMainUi--");
                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                    com.yunke.helper.utils.AppUtils.a.n(p9);
                    v0_2.a = this;
                    v0_2.b = p10;
                    v0_2.e = 1;
                    if (this.z(2500, v0_2) != v1_1) {
                        v9_2 = this;
                        com.yunke.util.j.c("AutoTaskQueueService", "没有忽略2500毫秒");
                    } else {
                    }
                }
            case 1:
                p10 = ((String) v0_2.b);
                v9_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 2:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 3:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 4:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            case 6:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            case 8:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            case 10:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            case 12:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            case 14:
                v9_3 = ((String) v0_2.b);
                v10_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            case 16:
                kotlin.ResultKt.throwOnFailure(v12_2);
                return v12_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final boolean i(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appName");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, "抖音")) {
            return com.yunke.helper.script.util.TiktokScriptUtil.a.n();
        } else {
            return 0;
        }
    }

    public final boolean k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appName");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, "微信")) {
            boolean v2_6 = com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK;
            if (v2_6) {
                if (com.yunke.helper.accessibility.n.O(v2_6) == null) {
                    return com.yunke.helper.script.util.WechatScriptUtil.a.d0();
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appName");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, "小红书")) {
            return com.yunke.helper.script.util.XhsScriptUtil.a.e();
        } else {
            return 0;
        }
    }

    public final void m(String p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "appName");
        String v0_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_5 = new StringBuilder();
        v1_5.append("正在启动");
        v1_5.append(p5);
        v0_6.f(v1_5.toString());
        String v0_2 = new StringBuilder();
        v0_2.append("packageName:");
        v0_2.append(p4);
        v0_2.append(" -- appName: ");
        v0_2.append(p5);
        v0_2.append(" -- index: ");
        v0_2.append(p6);
        com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "微信")) {
            com.yunke.helper.utils.AppUtils.a.n(p4);
            return;
        } else {
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            return;
        }
    }

    public final Object n(String p6, int p7, boolean p8, kotlin.coroutines.Continuation p9)
    {
        java.util.List v9_1 = new StringBuilder();
        v9_1.append("---openGeneralApp---packageName");
        v9_1.append(p6);
        v9_1.append("---index");
        v9_1.append(p7);
        com.yunke.util.j.c("AutoTaskQueueService", v9_1.toString());
        java.util.List v9_2 = com.yunke.rpa.api.By.a;
        int v1 = 0;
        java.util.List v0_2 = com.yunke.rpa.uni.BySelector.G(v9_2.S0(p6), 0, 1, 0);
        if (!this.g(v0_2, p6, p7, p8)) {
            java.util.List v9_4 = com.yunke.rpa.uni.BySelector.G(v9_2.A(p6), 0, 1, 0);
            this.g(v9_4, p6, p7, p8);
            if (v9_4 != null) {
                v1 = v9_4.size();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v1);
        } else {
            if (v0_2 != null) {
                v1 = v0_2.size();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v1);
        }
    }

    public final Object p(String p3, int p4, boolean p5, kotlin.coroutines.Continuation p6)
    {
        int v6_1 = new StringBuilder();
        v6_1.append("--openHuaWeiRongYao---packageName");
        v6_1.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v6_1.toString());
        int v1 = 0;
        com.yunke.rpa.uni.UiObject v3_2 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").n0(p3), 0, 1, 0);
        if (p5 == 0) {
            if ((v3_2 != null) && ((!v3_2.isEmpty()) && (p4 < v3_2.size()))) {
                ((com.yunke.rpa.uni.UiObject) v3_2.get(p4)).q0();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        } else {
            if (v3_2 != null) {
                v1 = v3_2.size();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v1);
        }
    }

    public final Object r(String p10, int p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.util.LogUtils v0_2;
        if (!(p13 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$e)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$e(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$e) p13);
            String v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$e) p13).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$e) p13).f = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v12_1;
        Integer v10_11;
        com.yunke.rpa.uni.UiObject v13_1 = v0_2.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.util.j.c("AutoTaskQueueService", "--openHuaweiWechat--");
            com.yunke.rpa.uni.UiObject v13_6 = com.yunke.rpa.api.By.a.q("TextView").v(p10).w0(1);
            v0_2.a = p10;
            v0_2.b = p11;
            v0_2.c = p12;
            v0_2.f = 1;
            v13_1 = v13_6.l0(-1, v0_2);
            if (v13_1 != v1_2) {
                com.yunke.rpa.uni.UiObject v13_7 = ((com.yunke.rpa.uni.UiObject) v13_1);
                StringBuilder v2_3 = com.yunke.rpa.api.By.a.q("TextView");
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append(p10);
                v5_2.append("分身");
                Integer v10_9 = v2_3.v(v5_2.toString()).w0(1);
                v0_2.a = v13_7;
                v0_2.b = p11;
                v0_2.c = p12;
                v0_2.f = 2;
                Integer v10_10 = v10_9.l0(-1, v0_2);
                if (v10_10 != v1_2) {
                    v13_1 = v10_10;
                    v10_11 = p12;
                    v12_1 = v13_7;
                } else {
                    return v1_2;
                }
            }
        } else {
            if (v2_0 == 1) {
                p12 = v0_2.c;
                p11 = v0_2.b;
                p10 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_11 = v0_2.c;
                    p11 = v0_2.b;
                    v12_1 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        StringBuilder v2_5;
        com.yunke.rpa.uni.UiObject v13_8 = ((com.yunke.rpa.uni.UiObject) v13_1);
        com.yunke.util.LogUtils v0_4 = com.yunke.util.LogUtils.a;
        String v1_4 = 0;
        if (v12_1 == null) {
            v2_5 = 0;
        } else {
            v2_5 = 1;
        }
        String v3_4 = new StringBuilder();
        v3_4.append("wx1--");
        v3_4.append(v2_5);
        v0_4.c(v3_4.toString());
        if (v13_8 != null) {
            v1_4 = 1;
        }
        StringBuilder v2_8 = new StringBuilder();
        v2_8.append("wx2--");
        v2_8.append(v1_4);
        v0_4.c(v2_8.toString());
        if (v10_11 == null) {
            if (p11 != 0) {
                if (v13_8 != null) {
                    v13_8.q0();
                }
            } else {
                if (v12_1 != null) {
                    v12_1.q0();
                }
            }
        }
        Integer v10_2 = new kotlin.jvm.internal.Ref$IntRef();
        if (v12_1 != null) {
            v10_2.element = (v10_2.element + 1);
        }
        if (v13_8 != null) {
            v10_2.element = (v10_2.element + 1);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v10_2.element);
    }

    public final Object t(String p11, int p12, boolean p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.util.LogUtils v0_2;
        if (!(p14 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$f)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$f(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$f) p14);
            String v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$f) p14).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$f) p14).f = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v13_1;
        Integer v11_10;
        com.yunke.rpa.uni.UiObject v14_1 = v0_2.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.util.j.c("AutoTaskQueueService", "--openMiuiWechat--");
            com.yunke.rpa.uni.UiObject v14_6 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v(p11).w0(1);
            v0_2.a = p11;
            v0_2.b = p12;
            v0_2.c = p13;
            v0_2.f = 1;
            v14_1 = v14_6.l0(-1, v0_2);
            if (v14_1 != v1_2) {
                com.yunke.rpa.uni.UiObject v14_7 = ((com.yunke.rpa.uni.UiObject) v14_1);
                StringBuilder v2_3 = com.yunke.rpa.api.By.a.q("android.widget.ImageView");
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("双开");
                v5_2.append(p11);
                Integer v11_8 = v2_3.v(v5_2.toString()).w0(1);
                v0_2.a = v14_7;
                v0_2.b = p12;
                v0_2.c = p13;
                v0_2.f = 2;
                Integer v11_9 = v11_8.l0(-1, v0_2);
                if (v11_9 != v1_2) {
                    v14_1 = v11_9;
                    v11_10 = p13;
                    v13_1 = v14_7;
                } else {
                    return v1_2;
                }
            }
        } else {
            if (v2_0 == 1) {
                p13 = v0_2.c;
                p12 = v0_2.b;
                p11 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v11_10 = v0_2.c;
                    p12 = v0_2.b;
                    v13_1 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                }
            }
        }
        StringBuilder v2_5;
        com.yunke.rpa.uni.UiObject v14_8 = ((com.yunke.rpa.uni.UiObject) v14_1);
        com.yunke.util.LogUtils v0_4 = com.yunke.util.LogUtils.a;
        String v1_4 = 0;
        if (v13_1 == null) {
            v2_5 = 0;
        } else {
            v2_5 = 1;
        }
        String v3_4 = new StringBuilder();
        v3_4.append("wx1--");
        v3_4.append(v2_5);
        v0_4.c(v3_4.toString());
        if (v14_8 != null) {
            v1_4 = 1;
        }
        StringBuilder v2_8 = new StringBuilder();
        v2_8.append("wx2--");
        v2_8.append(v1_4);
        v0_4.c(v2_8.toString());
        if (v11_10 == null) {
            if (p12 != 0) {
                if (v14_8 != null) {
                    v14_8.q0();
                }
            } else {
                if (v13_1 != null) {
                    v13_1.q0();
                }
            }
        }
        Integer v11_2 = new kotlin.jvm.internal.Ref$IntRef();
        if (v13_1 != null) {
            v11_2.element = (v11_2.element + 1);
        }
        if (v14_8 != null) {
            v11_2.element = (v11_2.element + 1);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v11_2.element);
    }

    public final Object v(String p17, int p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v4_1;
        String v2_0 = p18;
        if (!(p20 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$g)) {
            v4_1 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$g(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$g) p20);
            kotlin.jvm.internal.Ref$ObjectRef v5_4 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$g) p20).h;
            if ((v5_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$g) p20).h = (v5_4 - -2147483648);
            }
        }
        kotlin.jvm.internal.Ref$ObjectRef v5_0;
        String v9_0;
        String v4_2;
        String v6_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v14_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v11_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v13_1;
        String v1_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v14_3;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v12_0;
        java.util.Iterator v3_3 = v4_1.f;
        kotlin.jvm.internal.Ref$ObjectRef v5_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v6_7 = v4_1.h;
        if (v6_7 == null) {
            kotlin.ResultKt.throwOnFailure(v3_3);
            java.util.Iterator v3_8 = new StringBuilder();
            v3_8.append("---openMtlaWechat---packageName");
            v3_8.append(p17);
            v3_8.append("---index");
            v3_8.append(p18);
            com.yunke.util.j.c("AutoTaskQueueService", v3_8.toString());
            java.util.Iterator v3_12 = new kotlin.jvm.internal.Ref$ObjectRef();
            v3_12.element = new java.util.ArrayList();
            v4_1.a = this;
            v4_1.b = p17;
            v4_1.c = v3_12;
            v4_1.d = p18;
            v4_1.e = p19;
            v4_1.h = 1;
            if (this.z(1000, v4_1) != v5_3) {
                v11_1 = this;
                v14_1 = p17;
                v1_1 = p19;
                v6_1 = v3_12;
                java.util.Iterator v3_14 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
                v4_1.a = v11_1;
                v4_1.b = v14_1;
                v4_1.c = v6_1;
                v4_1.d = v2_0;
                v4_1.e = v1_1;
                v4_1.h = 2;
                v3_3 = v3_14.l0(-1, v4_1);
                if (v3_3 != v5_3) {
                    v13_1 = v14_1;
                    v14_3 = v11_1;
                    java.util.Iterator v3_15 = ((com.yunke.rpa.uni.UiObject) v3_3);
                    if (v3_15 != null) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_15.C0());
                    }
                    v4_1.a = v13_1;
                    v4_1.b = v6_1;
                    v9_0 = 0;
                    v4_1.c = 0;
                    v4_1.d = v2_0;
                    v4_1.e = v1_1;
                    v4_1.h = 3;
                    if (v14_3.z(1500, v4_1) != v5_3) {
                        v12_0 = v13_1;
                        java.util.Iterator v3_1 = com.yunke.rpa.api.By.a;
                        v3_1.F0();
                        java.util.Iterator v3_2 = v3_1.q("android.widget.ListView");
                        v4_1.a = v12_0;
                        v4_1.b = v6_1;
                        v4_1.d = v2_0;
                        v4_1.e = v1_1;
                        v4_1.h = 4;
                        v3_3 = v3_2.l0(-1, v4_1);
                        if (v3_3 != v5_3) {
                            v5_0 = v6_1;
                            v4_2 = v12_0;
                        } else {
                            return v5_3;
                        }
                    }
                }
            }
        } else {
            if (v6_7 == 1) {
                v1_1 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.c);
                v14_1 = ((String) v4_1.b);
                v11_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_3);
            } else {
                if (v6_7 == 2) {
                    v1_1 = v4_1.e;
                    v2_0 = v4_1.d;
                    v6_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.c);
                    v13_1 = ((String) v4_1.b);
                    v14_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil) v4_1.a);
                    kotlin.ResultKt.throwOnFailure(v3_3);
                } else {
                    if (v6_7 == 3) {
                        v1_1 = v4_1.e;
                        v2_0 = v4_1.d;
                        v6_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.b);
                        v12_0 = ((String) v4_1.a);
                        kotlin.ResultKt.throwOnFailure(v3_3);
                        v9_0 = 0;
                    } else {
                        if (v6_7 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_1 = v4_1.e;
                            v2_0 = v4_1.d;
                            v5_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_1.b);
                            v4_2 = ((String) v4_1.a);
                            kotlin.ResultKt.throwOnFailure(v3_3);
                            v9_0 = 0;
                        }
                    }
                }
            }
        }
        String v7_4;
        java.util.Iterator v3_4 = ((com.yunke.rpa.uni.UiObject) v3_3);
        if (v3_4 == null) {
            v7_4 = v9_0;
        } else {
            java.util.Iterator v3_5 = v3_4.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").o0(v4_2));
            String v6_5 = v3_5.size();
            String v7_7 = new StringBuilder();
            v7_7.append("--Matching items count: ");
            v7_7.append(v6_5);
            v7_7.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v7_7.toString());
            java.util.Iterator v3_6 = v3_5.iterator();
            while (v3_6.hasNext()) {
                String v7_11 = ((com.yunke.rpa.uni.UiObject) v3_6.next());
                boolean v8_1 = v7_11.Q0();
                String v9_2 = new StringBuilder();
                v9_2.append("--Item text: ");
                v9_2.append(v8_1);
                v9_2.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v9_2.toString());
                if (v1_1 != null) {
                    if (!((java.util.ArrayList) v5_0.element).contains(v7_11.Q0())) {
                        ((java.util.ArrayList) v5_0.element).add(v7_11.Q0());
                    }
                } else {
                    boolean v8_8;
                    if (v2_0 <= null) {
                        v8_8 = v4_2;
                    } else {
                        boolean v8_10 = new StringBuilder();
                        v8_10.append(v4_2);
                        v8_10.append(" ");
                        v8_10.append(v2_0);
                        v8_8 = v8_10.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v7_11.Q0(), v8_8)) {
                        com.yunke.util.j.c("AutoTaskQueueService", "----click----");
                        v7_11.q0();
                        break;
                    }
                }
            }
            v7_4 = kotlin.Unit.INSTANCE;
        }
        if (v7_4 == null) {
            com.yunke.util.LogUtils.a.c("ListView not found");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(((java.util.ArrayList) v5_0.element).size());
    }

    public final Object x(String p11, int p12, boolean p13, kotlin.coroutines.Continuation p14)
    {
        kotlin.jvm.internal.Ref$ObjectRef v14_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        kotlin.jvm.internal.Ref$ObjectRef v0_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        com.yunke.rpa.api.By v1_5 = new StringBuilder();
        v1_5.append("--openOppoTwo---packageName");
        v1_5.append(p11);
        com.yunke.util.j.c("AutoTaskQueueService", v1_5.toString());
        com.yunke.rpa.api.By v1_2 = com.yunke.helper.accessibility.n.W("android:id/text1");
        int v2_0 = 0;
        if (v1_2 != null) {
            Object v3_0 = v1_2.iterator();
            do {
                boolean v4_1;
                Object v5 = 0;
                if (!v3_0.hasNext()) {
                    v4_1 = 0;
                    break;
                } else {
                    v4_1 = v3_0.next();
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v4_1)), p11));
            v14_1.element = v4_1;
            com.yunke.rpa.api.By v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                Object v3_2 = v1_3.next();
                boolean v4_3 = ((android.view.accessibility.AccessibilityNodeInfo) v3_2);
                String v6_4 = com.yunke.helper.accessibility.n.g0(v4_3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "getNodeInfoText(it)");
                String v8_1 = new StringBuilder();
                v8_1.append("·");
                v8_1.append(p11);
                if (!kotlin.text.StringsKt.endsWith$default(v6_4, v8_1.toString(), 0, 2, 0)) {
                    boolean v4_4 = com.yunke.helper.accessibility.n.g0(v4_3);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getNodeInfoText(it)");
                    String v6_7 = new StringBuilder();
                    v6_7.append(p11);
                    v6_7.append("(");
                    if (kotlin.text.StringsKt.startsWith$default(v4_4, v6_7.toString(), 0, 2, 0)) {
                    }
                }
                v5 = v3_2;
                break;
            }
            v0_1.element = v5;
        }
        if (p13 == null) {
            if (p12 == null) {
                com.yunke.rpa.api.By v13_1 = v14_1.element;
                if (v13_1 != null) {
                    com.yunke.rpa.api.By v13_3 = com.yunke.rpa.api.By.a.y(((android.view.accessibility.AccessibilityNodeInfo) v13_1));
                    if (v13_3 != null) {
                        v13_3.q0();
                    }
                }
            }
            if (p12 == 1) {
                com.yunke.rpa.uni.UiObject v12_1 = v0_1.element;
                if (v12_1 != null) {
                    com.yunke.rpa.uni.UiObject v12_3 = com.yunke.rpa.api.By.a.y(((android.view.accessibility.AccessibilityNodeInfo) v12_1));
                    if (v12_3 != null) {
                        v12_3.q0();
                    }
                }
            }
        }
        if (((android.view.accessibility.AccessibilityNodeInfo) v14_1.element) != null) {
            v2_0 = 1;
        }
        if (((android.view.accessibility.AccessibilityNodeInfo) v0_1.element) != null) {
            v2_0++;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_0);
    }

    public final Object z(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$h v0_2;
        if (!(p7 instanceof com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$h)) {
            v0_2 = new com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$h(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$h) p7);
            Object v1_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$h) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil$h) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
