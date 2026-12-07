package com.yunke.helper.script.dazhongdianping;
public final class DZDPBaseUtilScript {
    public static final com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript a;
    private static final java.util.Set b;
    public static final int c;

    static DZDPBaseUtilScript()
    {
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.b = new java.util.LinkedHashSet();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.c = 8;
        return;
    }

    private DZDPBaseUtilScript()
    {
        return;
    }

    private final String A(String p13)
    {
        return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(p13, 65288, 40, 0, 4, 0), 65289, 41, 0, 4, 0), "，", "", 0, 4, 0), ",", "", 0, 4, 0), " ", "", 0, 4, 0)).toString();
    }

    private final java.util.List B(java.util.List p5)
    {
        int v0_4 = com.yunke.helper.script.Script.a.n();
        int v1_7 = p5.size();
        int v2_2 = new StringBuilder();
        v2_2.append("获取的list");
        v2_2.append(v1_7);
        com.yunke.util.j.a(v0_4, v2_2.toString());
        if (p5.size() == 5) {
            java.util.List v5_1 = kotlin.collections.CollectionsKt.sortedWith(p5, new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$normalizeStarImageList$$inlined$sortedBy$1());
            int v0_7 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v5_1)).l();
            if (Math.abs((v0_7.centerY() - ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v5_1)).l().centerY())) <= v0_7.height()) {
                return v5_1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static synthetic Object D(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.C(p1, p2);
    }

    private final Object H(kotlin.coroutines.Continuation p4)
    {
        com.blankj.utilcode.util.g1.c();
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final String O(String p7, int p8)
    {
        int v0 = p7.length();
        int v2 = 0;
        int v3 = 0;
        while (v2 < v0) {
            int v4_1 = String.valueOf(p7.charAt(v2)).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "this as java.lang.String).getBytes(charset)");
            v3 += v4_1.length;
            if (v3 <= p8) {
                v2++;
            } else {
                String v7_1 = p7.substring(0, v2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "this as java.lang.String…ing(startIndex, endIndex)");
                return v7_1;
            }
        }
        return p7;
    }

    public static final synthetic Object a(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p0, com.yunke.rpa.uni.UiObject p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.j(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    private final Object j(com.yunke.rpa.uni.UiObject p13, String p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$g)) {
            v0_3 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$g(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$g) p15);
            com.yunke.rpa.api.By v1_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$g) p15).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$g) p15).f = (v1_4 - -2147483648);
            }
        }
        Object v14_8;
        kotlin.Unit v13_10;
        kotlin.Unit v13_9;
        com.yunke.rpa.api.By v1_6;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$g v6 = v0_3;
        Object v15_1 = v6.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.api.By v1_1 = v6.f;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            kotlin.Unit v13_5 = p13.l();
            Object v15_3 = (v13_5.right - 10);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v3_0 = v13_5.centerY();
            kotlin.Unit v13_7 = com.yunke.helper.script.Script.a.n();
            com.yunke.rpa.api.By v1_3 = new StringBuilder();
            v1_3.append("评价评分：开始点击");
            v1_3.append(p14);
            v1_3.append(" 坐标[");
            v1_3.append(v15_3);
            v1_3.append(", ");
            v1_3.append(v3_0);
            v1_3.append("]");
            com.yunke.util.j.a(v13_7, v1_3.toString());
            v6.a = this;
            v6.b = v15_3;
            v6.c = v3_0;
            v6.f = 1;
            int v2_2 = v15_3;
            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v2_2, v3_0, 0, 0, v6, 8, 0) != v0_1) {
                v1_6 = this;
                v14_8 = v2_2;
                v13_9 = v3_0;
                v6.a = v1_6;
                v6.b = v14_8;
                v6.c = v13_9;
                v6.f = 2;
                if (v1_6.N(1000, v6) != v0_1) {
                    com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v3_2 = v13_9;
                    int v2_4 = v14_8;
                    v13_10 = v1_6;
                    v6.a = v13_10;
                    v6.f = 3;
                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v2_4, v3_2, 0, 0, v6, 8, 0) != v0_1) {
                        v6.a = 0;
                        v6.f = 4;
                        if (v13_10.N(4000, v6) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v13_9 = v6.c;
                v14_8 = v6.b;
                v1_6 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v1_1 == 2) {
                    v13_9 = v6.c;
                    v14_8 = v6.b;
                    v1_6 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v1_1 == 3) {
                        v13_10 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final com.yunke.rpa.uni.UiObject n(com.yunke.rpa.uni.UiObject p5, java.util.List p6)
    {
        Object v5_1 = p5.l();
        int v0_3 = v5_1.centerY();
        Object v5_7 = (kotlin.ranges.RangesKt.coerceAtLeast(v5_1.height(), 1) / 2);
        boolean v1_1 = new java.util.ArrayList();
        Object v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            int v2_5 = v6_1.next();
            if (Math.abs((((com.yunke.rpa.uni.UiObject) v2_5).l().centerY() - v0_3)) <= v5_7) {
                v1_1.add(v2_5);
            }
        }
        Object v5_3;
        Object v5_2 = v1_1.iterator();
        if (v5_2.hasNext()) {
            Object v6_3 = v5_2.next();
            if (v5_2.hasNext()) {
                int v0_5 = ((com.yunke.rpa.uni.UiObject) v6_3).l().right;
                do {
                    boolean v1_2 = v5_2.next();
                    int v2_4 = ((com.yunke.rpa.uni.UiObject) v1_2).l().right;
                    if (v0_5 < v2_4) {
                        v6_3 = v1_2;
                        v0_5 = v2_4;
                    }
                } while(v5_2.hasNext());
            }
            v5_3 = v6_3;
        } else {
            v5_3 = 0;
        }
        return ((com.yunke.rpa.uni.UiObject) v5_3);
    }

    private final Object q(kotlin.coroutines.Continuation p13)
    {
        Object v0_19;
        if (!(p13 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$m)) {
            v0_19 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$m(this, p13);
        } else {
            v0_19 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$m) p13);
            int v1_32 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$m) p13).f;
            if ((v1_32 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$m) p13).f = (v1_32 - -2147483648);
            }
        }
        String v4_0 = v0_19;
        java.util.List v11;
        int v1_6;
        Object v0_2;
        int v1_9;
        int v3_0;
        boolean v2_4;
        int v1_13;
        boolean v2_6;
        kotlin.jvm.internal.Ref$ObjectRef v10_0;
        String v13_36;
        String v13_1 = v4_0.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v8 = 0;
        switch (v4_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "通过锚点获取我的页昵称...");
                v4_0.f = 1;
                if (this.N(1500, v4_0) != v0_1) {
                    int v1_36 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("个人主页").w0(1);
                    v4_0.f = 2;
                    v13_1 = com.yunke.rpa.uni.BySelector.m0(v1_36, 0, v4_0, 1, 0);
                    if (v13_1 != v0_1) {
                        v13_36 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        if (v13_36 != null) {
                            if (v13_36 != null) {
                                v10_0 = new kotlin.jvm.internal.Ref$ObjectRef();
                                int v1_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("粉丝").w0(1);
                                v4_0.a = v13_36;
                                v4_0.b = v10_0;
                                v4_0.c = v10_0;
                                v4_0.f = 4;
                                int v1_5 = com.yunke.rpa.uni.BySelector.m0(v1_4, 0, v4_0, 1, 0);
                                if (v1_5 != v0_1) {
                                    v11 = v13_36;
                                    v13_1 = v1_5;
                                    v1_6 = v10_0;
                                    v1_6.element = v13_1;
                                    if (v10_0.element != null) {
                                        if (v10_0.element != null) {
                                        } else {
                                            int v1_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("获赞").w0(1);
                                            v4_0.a = v11;
                                            v4_0.b = v10_0;
                                            v4_0.c = v10_0;
                                            v4_0.f = 6;
                                            v13_1 = com.yunke.rpa.uni.BySelector.m0(v1_12, 0, v4_0, 1, 0);
                                            if (v13_1 != v0_1) {
                                                v0_2 = v10_0;
                                                v1_13 = v0_2;
                                                v2_6 = v11;
                                                v0_2.element = v13_1;
                                                v10_0 = v1_13;
                                                v11 = v2_6;
                                            } else {
                                                return v0_1;
                                            }
                                        }
                                    } else {
                                        int v1_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注").w0(1);
                                        v4_0.a = v11;
                                        v4_0.b = v10_0;
                                        v4_0.c = v10_0;
                                        v4_0.f = 5;
                                        v13_1 = com.yunke.rpa.uni.BySelector.m0(v1_8, 0, v4_0, 1, 0);
                                        if (v13_1 != v0_1) {
                                            v1_9 = v10_0;
                                            v2_4 = v1_9;
                                            v3_0 = v11;
                                            v1_9.element = v13_1;
                                            v10_0 = v2_4;
                                            v11 = v3_0;
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取昵称失败：没找到编辑资料");
                                return 0;
                            }
                        } else {
                            int v1_38 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("编辑资料").w0(1);
                            v4_0.f = 3;
                            v13_1 = com.yunke.rpa.uni.BySelector.m0(v1_38, 0, v4_0, 1, 0);
                            if (v13_1 != v0_1) {
                                v13_36 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取昵称失败：没找到个人主页");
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
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v1_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_0.c);
                boolean v2_22 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_0.b);
                int v3_14 = ((com.yunke.rpa.uni.UiObject) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v10_0 = v2_22;
                v11 = v3_14;
                break;
            case 5:
                v1_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_0.c);
                v2_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_0.b);
                v3_0 = ((com.yunke.rpa.uni.UiObject) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                v0_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_0.c);
                v1_13 = ((kotlin.jvm.internal.Ref$ObjectRef) v4_0.b);
                v2_6 = ((com.yunke.rpa.uni.UiObject) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v10_0.element != null) {
            Object v0_6;
            String v13_16 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, 0, v11.l().left, ((com.yunke.rpa.uni.UiObject) v10_0.element).l().top).m("TextView"), 0, 1, 0);
            if (v13_16 == null) {
                v0_6 = 0;
            } else {
                Object v0_9 = new java.util.ArrayList();
                String v13_17 = v13_16.iterator();
                while (v13_17.hasNext()) {
                    int v1_30 = v13_17.next();
                    if (((com.yunke.rpa.uni.UiObject) v1_30).l().bottom <= ((com.yunke.rpa.uni.UiObject) v10_0.element).l().top) {
                        v0_9.add(v1_30);
                    }
                }
                String v13_19 = new java.util.ArrayList();
                Object v0_10 = v0_9.iterator();
                while (v0_10.hasNext()) {
                    int v1_28 = v0_10.next();
                    boolean v2_14 = ((com.yunke.rpa.uni.UiObject) v1_28).Q0();
                    if (!v2_14) {
                        v2_14 = "";
                    }
                    if (!com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.v(v2_14)) {
                        v13_19.add(v1_28);
                    }
                }
                Object v0_13;
                String v13_20 = v13_19.iterator();
                if (v13_20.hasNext()) {
                    v0_13 = v13_20.next();
                    if (v13_20.hasNext()) {
                        int v1_24 = ((com.yunke.rpa.uni.UiObject) v0_13).l().top;
                        do {
                            boolean v2_8 = v13_20.next();
                            int v3_4 = ((com.yunke.rpa.uni.UiObject) v2_8).l().top;
                            if (v1_24 > v3_4) {
                                v0_13 = v2_8;
                                v1_24 = v3_4;
                            }
                        } while(v13_20.hasNext());
                    }
                } else {
                    v0_13 = 0;
                }
                v0_6 = ((com.yunke.rpa.uni.UiObject) v0_13);
            }
            String v13_21;
            if (v0_6 == null) {
                v13_21 = 0;
            } else {
                v13_21 = v0_6.Q0();
            }
            int v1_26 = com.yunke.helper.script.Script.a;
            boolean v2_10 = v1_26.n();
            int v3_6 = new StringBuilder();
            v3_6.append("name");
            v3_6.append(v0_6);
            com.yunke.util.j.a(v2_10, v3_6.toString());
            if (!android.text.TextUtils.isEmpty(v13_21)) {
                v8 = v13_21;
            }
            String v13_22 = v1_26.n();
            Object v0_17 = new StringBuilder();
            v0_17.append("获取昵称结果：");
            v0_17.append(v8);
            com.yunke.util.j.a(v13_22, v0_17.toString());
            return v8;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取昵称失败：没找到粉丝/关注/获赞锚点");
            return 0;
        }
    }

    private final Object s(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v2_0;
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$n)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$n(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$n) p19);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v2_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$n) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$n) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v12_0;
        Object v0_10;
        int v12_2;
        int v4_1;
        int v13_1;
        Object v0_9 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.f;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_9);
            v0_10 = com.yunke.common.b.b();
            v4_1 = 0;
            v12_0 = v2_0;
            if (v4_1 < 5) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "name");
                int v13_8 = com.yunke.rpa.api.By.a.R0(v0_10).m("TextView").w0(1);
                v1_1.a = v12_0;
                v1_1.b = v0_10;
                v1_1.c = v4_1;
                v1_1.f = 1;
                int v13_9 = v13_8.l0(500, v1_1);
                if (v13_9 != v3_0) {
                    v12_2 = v0_10;
                    v0_9 = v13_9;
                    v13_1 = v12_0;
                    String v15_1 = v1_1;
                    Object v0_11 = ((com.yunke.rpa.uni.UiObject) v0_9);
                    if (v0_11 != null) {
                        v15_1.a = 0;
                        v15_1.b = 0;
                        v15_1.f = 5;
                        if (com.yunke.rpa.uni.UiObject.B(v0_11, 0, 0, v15_1, 2, 0) == v3_0) {
                            return v3_0;
                        }
                    } else {
                        v15_1.a = v13_1;
                        v15_1.b = v12_2;
                        v15_1.c = v4_1;
                        v15_1.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(500, v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.a = v13_1;
                            v1_1.b = v12_2;
                            v1_1.c = v4_1;
                            v1_1.f = 3;
                            if (v13_1.H(v1_1) != v3_0) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动一次");
                                v1_1.a = v13_1;
                                v1_1.b = v12_2;
                                v1_1.c = v4_1;
                                v1_1.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) == v3_0) {
                                    return v3_0;
                                } else {
                                    v0_10 = v12_2;
                                    v12_0 = v13_1;
                                    v4_1++;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.c;
                v12_2 = ((String) v1_1.b);
                v13_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.c;
                    v12_2 = ((String) v1_1.b);
                    v13_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                } else {
                    if (v4_0 == 3) {
                        v4_1 = v1_1.c;
                        v12_2 = ((String) v1_1.b);
                        v13_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                    } else {
                        if (v4_0 == 4) {
                            v4_1 = v1_1.c;
                            v12_2 = ((String) v1_1.b);
                            v13_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_9);
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_9);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final boolean v(String p5)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "我的")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "首页")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "快捷入口")) && ((!kotlin.text.StringsKt.startsWith$default(p5, "消息", 0, 2, 0)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "地图")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "添加简介让大家更好地认识你")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "个人主页")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "粉丝")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "关注")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "获赞")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "点击设置昵称")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "手机号登录/注册"))))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic Object z(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.y(p1, p2);
    }

    public final Object C(com.yunke.repository.db.table.AppInstanceModel p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$t(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object E(String p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$u)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$u(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$u) p23);
            Object v3_41 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$u) p23).e;
            if ((v3_41 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$u) p23).e = (v3_41 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$u v6_0 = v2_1;
        Object v3_20;
        Object v1_9;
        int v12;
        int v9_2;
        Object v3_12;
        int v10_5;
        int v4_12;
        Object v1_1;
        int v5_3;
        int v9_3;
        int v4_3;
        Object v3_2;
        int v4_18;
        int v10_4;
        int v5_1;
        Object v1_7 = v6_0.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                Object v1_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("说点什么吧").w0(1);
                v6_0.a = this;
                v6_0.b = p22;
                v6_0.e = 1;
                Object v1_6 = v1_5.l0(1000, v6_0);
                if (v1_6 != v2_2) {
                    v3_2 = v1_6;
                    v1_1 = p22;
                    v5_3 = this;
                    Object v3_6 = ((com.yunke.rpa.uni.UiObject) v3_2);
                    if (v3_6 == null) {
                        int v10_0 = v5_3;
                        v12 = 1000;
                        Object v3_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("点赞").w0(1);
                        v6_0.a = v10_0;
                        v6_0.b = v1_1;
                        v6_0.e = 3;
                        Object v3_11 = v3_10.l0(1000, v6_0);
                        if (v3_11 != v2_2) {
                            v3_12 = v1_1;
                            v1_7 = v3_11;
                            v4_3 = v10_0;
                            int v19;
                            Object v1_8 = ((com.yunke.rpa.uni.UiObject) v1_7);
                            if (v1_8 == null) {
                                v19 = v4_3;
                                v1_9 = 1;
                            } else {
                                int v5_7 = (v1_8.l().top + ((v1_8.l().bottom - v1_8.l().top) / 2));
                                int v7_5 = (com.blankj.utilcode.util.g1.i() / 2);
                                v6_0.a = v4_3;
                                v6_0.b = v3_12;
                                v6_0.e = 4;
                                int v8_1 = v6_0;
                                v19 = v4_3;
                                v1_9 = 1;
                                v6_0 = v8_1;
                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v7_5, v5_7, 0, 0, v8_1, 8, 0) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            }
                            v5_1 = v19;
                            v6_0.a = v5_1;
                            v6_0.b = v3_12;
                            v6_0.e = 5;
                            if (v5_1.N(1500, v6_0) != v2_2) {
                                int v4_11 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v1_9);
                                v6_0.a = v5_1;
                                v6_0.b = v3_12;
                                v6_0.e = 6;
                                v4_12 = v4_11.l0(v12, v6_0);
                                if (v4_12 != v2_2) {
                                    int v4_13 = ((com.yunke.rpa.uni.UiObject) v4_12);
                                    if (v4_13 != 0) {
                                        v9_2 = 0;
                                        v10_4 = 0;
                                        v4_13.K0(v3_12, 0);
                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                        v6_0.a = v5_1;
                                        v6_0.b = 0;
                                        v6_0.e = 10;
                                        if (v5_1.N(v12, v6_0) != v2_2) {
                                            v3_20 = v5_1;
                                            int v4_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(v1_9);
                                            v6_0.a = v3_20;
                                            v6_0.e = 11;
                                            v4_18 = v4_17.l0(v12, v6_0);
                                            if (v4_18 != v2_2) {
                                                int v4_19 = ((com.yunke.rpa.uni.UiObject) v4_18);
                                                if (v4_19 == 0) {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v10_4, v10_4, 2, v9_2);
                                                    com.yunke.helper.ui.windows.Windows.a.d0(v1_9);
                                                    v6_0.a = v9_2;
                                                    v6_0.e = 14;
                                                    if (v3_20.N(v12, v6_0) != v2_2) {
                                                        Object v1_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("问答详情").w0(v1_9);
                                                        v6_0.e = 15;
                                                        v1_7 = v1_13.l0(v12, v6_0);
                                                        if (v1_7 != v2_2) {
                                                            if (((com.yunke.rpa.uni.UiObject) v1_7) == null) {
                                                                return v9_2;
                                                            } else {
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v10_4, v10_4, 2, v9_2);
                                                                v6_0.e = 16;
                                                                if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(v12, v6_0) != v2_2) {
                                                                    return v9_2;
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
                                                    v6_0.a = v3_20;
                                                    v6_0.e = 12;
                                                    if (com.yunke.rpa.uni.UiObject.B(v4_19, 0, 0, v6_0, 2, 0) != v2_2) {
                                                        v6_0.a = v3_20;
                                                        v6_0.e = 13;
                                                        if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(1500, v6_0) != v2_2) {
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
                                        v9_3 = 0;
                                        v10_5 = 0;
                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                        v6_0.a = 0;
                                        v6_0.b = 0;
                                        v6_0.e = 7;
                                        if (v5_1.N(v12, v6_0) != v2_2) {
                                            Object v1_18 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("问答详情").w0(v1_9);
                                            v6_0.e = 8;
                                            v1_7 = v1_18.l0(v12, v6_0);
                                            if (v1_7 != v2_2) {
                                                if (((com.yunke.rpa.uni.UiObject) v1_7) == null) {
                                                } else {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v10_5, v10_5, 2, v9_3);
                                                    v6_0.e = 9;
                                                    if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(v12, v6_0) != v2_2) {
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
                    } else {
                        v6_0.a = v5_3;
                        v6_0.b = v1_1;
                        v6_0.e = 2;
                        v12 = 1000;
                        if (com.yunke.rpa.uni.UiObject.B(v3_6, 0, 0, v6_0, 2, 0) != v2_2) {
                            v3_12 = v1_1;
                            v5_1 = v5_3;
                            v1_9 = 1;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                Object v3_1 = ((String) v6_0.b);
                v5_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v3_2 = v1_7;
                v1_1 = v3_1;
                break;
            case 2:
            case 4:
                v3_12 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v12 = 1000;
                break;
            case 3:
                v3_12 = ((String) v6_0.b);
                int v5_19 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v4_3 = v5_19;
                v12 = 1000;
                break;
            case 5:
                v3_12 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v12 = 1000;
                v1_9 = 1;
                break;
            case 6:
                v3_12 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v4_12 = v1_7;
                v12 = 1000;
                v1_9 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_5 = 0;
                v12 = 1000;
                v1_9 = 1;
                v9_3 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_5 = 0;
                v12 = 1000;
                v9_3 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 10:
                v3_20 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_4 = 0;
                v12 = 1000;
                v1_9 = 1;
                v9_2 = 0;
                break;
            case 11:
                v3_20 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_4 = 0;
                v12 = 1000;
                v4_18 = v1_7;
                v1_9 = 1;
                v9_2 = 0;
                break;
            case 12:
                v3_20 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_4 = 0;
                v12 = 1000;
                v1_9 = 1;
                v9_2 = 0;
                break;
            case 13:
                v3_20 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_4 = 0;
                v12 = 1000;
                v1_9 = 1;
                v9_2 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_4 = 0;
                v12 = 1000;
                v1_9 = 1;
                v9_2 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_4 = 0;
                v12 = 1000;
                v9_2 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v9_2 = 0;
                return v9_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "失败";
    }

    public final Object F(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_3 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_0 = new StringBuilder();
        v1_0.append("checkVideo scroll=");
        v1_0.append(v4_3);
        com.yunke.util.j.a(v0_2, v1_0.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final Object G(com.yunke.rpa.uni.UiObject p4, kotlin.coroutines.Continuation p5)
    {
        String v0_1;
        Boolean v4_2 = com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
        String v5_2 = com.yunke.helper.script.Script.a.n();
        if (v4_2 == null) {
            v0_1 = "已到底部";
        } else {
            v0_1 = "可继续滑动";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("列表滚动：");
        v1_1.append(v0_1);
        com.yunke.util.j.a(v5_2, v1_1.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_2);
    }

    public final Object I(kotlin.coroutines.Continuation p5)
    {
        try {
            kotlin.Unit v5_5 = (com.blankj.utilcode.util.g1.c() / 9);
            String v0_6 = (com.blankj.utilcode.util.g1.d() / 11);
            com.yunke.helper.accessibility.n.h1(((float) (v0_6 * 3)), ((float) (v5_5 * 5)), ((float) (v0_6 * 6)), ((float) (v5_5 * 3)));
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "scrollView 滑动完成");
        } catch (kotlin.Unit v5_6) {
            String v0_4 = com.yunke.helper.script.Script.a.n();
            String v1_1 = v5_6.getClass().getSimpleName();
            kotlin.Unit v5_7 = v5_6.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("scrollView 异常：");
            v2_1.append(v1_1);
            v2_1.append(" - ");
            v2_1.append(v5_7);
            com.yunke.util.j.a(v0_4, v2_1.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object J(com.yunke.common.net.entity.TaskEntity p19, kotlin.coroutines.Continuation p20)
    {
        boolean v2_1;
        if (!(p20 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$v)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$v(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$v) p20);
            com.yunke.rpa.uni.UiObject v3_26 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$v) p20).e;
            if ((v3_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$v) p20).e = (v3_26 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$v v6 = v2_1;
        int v4_14;
        com.yunke.rpa.uni.UiObject v3_29;
        com.yunke.rpa.uni.UiObject v9_1;
        int v4_1;
        com.yunke.rpa.uni.UiObject v3_2;
        Object v1_22;
        com.yunke.rpa.uni.UiObject v3_7;
        Object v1_45;
        com.yunke.rpa.uni.UiObject v3_10;
        Object v1_9 = v6.c;
        boolean v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_9);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击写评价...");
                Object v1_51 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("写评价").w0(1);
                v6.a = this;
                v6.b = p19;
                v6.e = 1;
                Object v1_52 = v1_51.l0(2000, v6);
                if (v1_52 != v2_2) {
                    v3_29 = v1_52;
                    v1_45 = p19;
                    v4_14 = this;
                    com.yunke.rpa.uni.UiObject v3_0 = ((com.yunke.rpa.uni.UiObject) v3_29);
                    if (v3_0 != null) {
                        v6.a = v4_14;
                        v6.b = v1_45;
                        v6.e = 6;
                        if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 2, 0) != v2_2) {
                            v3_2 = v1_45;
                            v4_1 = v4_14;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "写评价：已点击写评价按钮");
                            v6.a = v4_1;
                            v6.b = v3_2;
                            v6.e = 7;
                            if (v4_1.N(2000, v6) != v2_2) {
                                Object v1_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("新增评价").w0(1);
                                v6.a = v4_1;
                                v6.b = v3_2;
                                v6.e = 8;
                                v1_9 = v1_8.l0(1000, v6);
                                if (v1_9 != v2_2) {
                                    Object v1_10 = ((com.yunke.rpa.uni.UiObject) v1_9);
                                    if (v1_10 == null) {
                                        int v16 = v4_1;
                                        v6.a = v4_1;
                                        v6.b = 0;
                                        v6.e = 11;
                                        v1_9 = v4_1.K(v3_2, v6);
                                        if (v1_9 != v2_2) {
                                            v3_7 = v4_1;
                                            Object v1_15 = ((String) v1_9);
                                            if (v1_15 == null) {
                                                v6.a = v3_7;
                                                v6.e = 12;
                                                if (v3_7.N(1000, v6) != v2_2) {
                                                    Object v1_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发布").w0(1);
                                                    v6.a = v3_7;
                                                    v6.e = 13;
                                                    v1_9 = v1_21.l0(1000, v6);
                                                    if (v1_9 != v2_2) {
                                                        v9_1 = v3_7;
                                                        com.yunke.rpa.uni.UiObject v3_9 = ((com.yunke.rpa.uni.UiObject) v1_9);
                                                        if (v3_9 == null) {
                                                            v1_22 = 0;
                                                            if (v1_22 != null) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "写评价成功：已返回");
                                                                v6.a = 0;
                                                                v6.e = 15;
                                                                if (v9_1.N(2000, v6) != v2_2) {
                                                                    return 0;
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return "没找到发布按钮";
                                                            }
                                                        } else {
                                                            v6.a = v9_1;
                                                            v6.e = 14;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6, 2, 0) != v2_2) {
                                                                v3_10 = v9_1;
                                                                v1_22 = kotlin.Unit.INSTANCE;
                                                                v9_1 = v3_10;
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
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_15, "今日已经发送过评论了")) {
                                                    return v1_15;
                                                } else {
                                                    return 0;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        v6.a = v4_1;
                                        v6.b = v3_2;
                                        v6.e = 9;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v6, 2, 0) != v2_2) {
                                            v6.a = v4_1;
                                            v6.b = v3_2;
                                            v6.e = 10;
                                            if (v4_1.N(4000, v6) != v2_2) {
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
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "写评价失败：没找到写评价按钮");
                        v6.a = 0;
                        v6.b = 0;
                        v6.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                            Object v1_37 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("退出评价").w0(1);
                            v6.e = 3;
                            v1_9 = v1_37.l0(2000, v6);
                            if (v1_9 != v2_2) {
                                com.yunke.rpa.uni.UiObject v3_17 = ((com.yunke.rpa.uni.UiObject) v1_9);
                                if (v3_17 == null) {
                                    v6.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v6.e = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_17, 0, 0, v6, 2, 0) != v2_2) {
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
            case 1:
                com.yunke.rpa.uni.UiObject v3_28 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v3_29 = v1_9;
                v1_45 = v3_28;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 6:
                v3_2 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 7:
                v3_2 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 8:
                v3_2 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 9:
                v3_2 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 10:
                v3_2 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 11:
                v3_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 12:
                v3_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 13:
                v3_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 14:
                v3_10 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_9);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没找到写评价按钮";
    }

    public final Object K(com.yunke.common.net.entity.TaskEntity p34, kotlin.coroutines.Continuation p35)
    {
        StringBuilder v2_1;
        if (!(p35 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$w)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$w(this, p35);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$w) p35);
            int v3_41 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$w) p35).i;
            if ((v3_41 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$w) p35).i = (v3_41 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$w v8 = v2_1;
        int v3_36;
        boolean v7_14;
        int v3_0;
        String v9_5;
        int v13_0;
        int v3_19;
        Object v10_9;
        java.util.HashSet v6_1;
        int v3_2;
        java.util.Iterator v4_3;
        int v13_2;
        java.util.Iterator v4_4;
        Object v0_1;
        int v21;
        Object v10_13;
        java.util.Iterator v4_6;
        Object v0_2;
        java.util.Iterator v4_7;
        Object v0_3;
        String v11_2;
        int v3_26;
        int v3_8;
        java.util.HashSet v6_26;
        int v3_27;
        int v12_0;
        Object v10_1;
        java.util.HashSet v6_11;
        int v19;
        int v3_32;
        Object v10_5;
        StringBuilder v2_3;
        String v9_1;
        java.util.List v35_1;
        int v1_1;
        Object v10_7;
        String v9_3;
        java.util.Iterator v4_0;
        int v1_2 = v8.g;
        StringBuilder v2_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v35_2 = " bottom=";
        switch (v8.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_8 = new kotlin.jvm.internal.Ref$ObjectRef();
                int v1_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("您今日已在该店评价，本次编辑上传");
                v8.a = this;
                v8.b = p34;
                v8.c = v3_8;
                v8.d = v3_8;
                v8.i = 1;
                v1_2 = v1_5.l0(1000, v8);
                if (v1_2 != v2_4) {
                    v10_7 = p34;
                    v13_2 = this;
                    v9_5 = v3_8;
                    v3_8.element = v1_2;
                    if (v9_5.element == null) {
                        int v1_10 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1).F(1000);
                        if (v1_10 != 0) {
                            int v3_14;
                            int v1_11 = v1_10.iterator();
                            if (v1_11.hasNext()) {
                                v3_14 = v1_11.next();
                                if (v1_11.hasNext()) {
                                    Object v0_5 = ((com.yunke.rpa.uni.UiObject) v3_14).l().top;
                                    while(true) {
                                        Object v29_3 = v1_11.next();
                                        int v34_1 = v1_11;
                                        int v1_13 = ((com.yunke.rpa.uni.UiObject) v29_3).l().top;
                                        if (v0_5 > v1_13) {
                                            v0_5 = v1_13;
                                            v3_14 = v29_3;
                                        }
                                        if (!v34_1.hasNext()) {
                                            break;
                                        }
                                        v19 = "子评分区域异常";
                                        v21 = 3;
                                        int v23 = 2;
                                        int v27 = 0;
                                        long v31 = 2000;
                                        v1_11 = v34_1;
                                    }
                                }
                            } else {
                                v3_14 = 0;
                            }
                            int v3_15 = ((com.yunke.rpa.uni.UiObject) v3_14);
                            if (v3_15 != 0) {
                                Object v0_10 = v10_7.getWaterArmyConfig().getCommentContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "msg");
                                v3_15.K0(v0_10, 0);
                                v8.a = v13_2;
                                v8.b = v9_5;
                                v8.c = 0;
                                v8.d = 0;
                                v8.i = 2;
                                if (v13_2.N(4000, v8) != v2_4) {
                                    v3_2 = v9_5;
                                    v9_3 = v13_2;
                                    if (v3_2.element != null) {
                                        v10_9 = v9_3;
                                        if (v3_2.element == null) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评价评分：开始处理总评分和子评分");
                                            Object v0_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("很棒").w0(1);
                                            v8.a = v10_9;
                                            v8.b = v3_2;
                                            v8.c = 0;
                                            v8.i = 4;
                                            v13_0 = v10_9;
                                            v0_2 = v0_25.l0(2000, v8);
                                            if (v0_2 != v2_4) {
                                                Object v0_26 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                if (v0_26 != null) {
                                                    v4_0 = v0_26.l().left;
                                                    int v3_20 = (v0_26.l().bottom + (v0_26.l().height() * 2));
                                                    java.util.HashSet v6_7 = com.yunke.helper.script.Script.a.n();
                                                    int v1_20 = new StringBuilder();
                                                    v1_20.append("评价评分：点击总评分坐标[");
                                                    v1_20.append(v4_0);
                                                    v1_20.append(", ");
                                                    v1_20.append(v3_20);
                                                    v1_20.append("]");
                                                    com.yunke.util.j.a(v6_7, v1_20.toString());
                                                    v8.a = v13_0;
                                                    v8.b = v0_26;
                                                    v8.e = v4_0;
                                                    v8.f = v3_20;
                                                    v8.i = 6;
                                                    v1_1 = "android.widget.TextView";
                                                    int v5_1 = v3_20;
                                                    v19 = "子评分区域异常";
                                                    v12_0 = 1000;
                                                    v21 = 3;
                                                    v0_1 = v35_2;
                                                    v35_1 = "";
                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_0, v5_1, 0, 0, v8, 8, 0) != v2_4) {
                                                        v6_1 = v0_26;
                                                        v3_0 = v5_1;
                                                        v10_1 = v13_0;
                                                        v8.a = v10_1;
                                                        v8.b = v6_1;
                                                        v8.e = v4_0;
                                                        v8.f = v3_0;
                                                        v8.i = 7;
                                                        if (v10_1.N(v12_0, v8) != v2_4) {
                                                            int v5_4 = v3_0;
                                                            int v3_23 = v6_1;
                                                            java.util.HashSet v6_12 = v10_1;
                                                            v8.a = v6_12;
                                                            v8.b = v3_23;
                                                            v8.i = 8;
                                                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_0, v5_4, 0, 0, v8, 8, 0) != v2_4) {
                                                                v3_26 = v3_23;
                                                                v4_4 = v6_12;
                                                                v8.a = v4_4;
                                                                v8.b = v3_26;
                                                                v8.i = 9;
                                                                if (v4_4.N(3000, v8) != v2_4) {
                                                                    int v5_10 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1).F(1000);
                                                                    if (v5_10 != 0) {
                                                                        String v9_25;
                                                                        int v5_11 = v5_10.iterator();
                                                                        if (v5_11.hasNext()) {
                                                                            v9_25 = v5_11.next();
                                                                            if (v5_11.hasNext()) {
                                                                                java.util.HashSet v6_20 = ((com.yunke.rpa.uni.UiObject) v9_25).l().top;
                                                                                while(true) {
                                                                                    boolean v7_5 = v5_11.next();
                                                                                    Object v10_19 = ((com.yunke.rpa.uni.UiObject) v7_5).l().top;
                                                                                    if (v6_20 > v10_19) {
                                                                                        v9_25 = v7_5;
                                                                                        v6_20 = v10_19;
                                                                                    }
                                                                                    if (!v5_11.hasNext()) {
                                                                                        break;
                                                                                    }
                                                                                    int v22 = 4;
                                                                                    v27 = 0;
                                                                                    v31 = 2000;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v9_25 = 0;
                                                                        }
                                                                        String v9_26 = ((com.yunke.rpa.uni.UiObject) v9_25);
                                                                        if (v9_26 != null) {
                                                                            int v5_14 = (v3_26.l().bottom + (v3_26.l().height() * 3));
                                                                            v3_32 = v9_26.l().top;
                                                                            if (v3_32 > v5_14) {
                                                                                java.util.HashSet v6_22 = com.yunke.helper.script.Script.a.n();
                                                                                boolean v7_8 = new StringBuilder();
                                                                                v7_8.append("评价评分：子评分区域 top=");
                                                                                v7_8.append(v5_14);
                                                                                v7_8.append(v0_1);
                                                                                v7_8.append(v3_32);
                                                                                com.yunke.util.j.a(v6_22, v7_8.toString());
                                                                                v8.a = v4_4;
                                                                                v8.b = 0;
                                                                                v8.e = v5_14;
                                                                                v8.f = v3_32;
                                                                                v8.i = 10;
                                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v8) != v2_4) {
                                                                                    v6_26 = v4_4;
                                                                                    v4_7 = v5_14;
                                                                                    int v5_15 = com.yunke.rpa.api.By.a;
                                                                                    v7_14 = com.yunke.rpa.uni.BySelector.G(v5_15.n(0, v4_7, com.blankj.utilcode.util.g1.d(), v3_32).m(v1_1).w0(1), 0, 1, 0);
                                                                                    v3_36 = com.yunke.rpa.uni.BySelector.G(v5_15.n(0, v4_7, com.blankj.utilcode.util.g1.d(), v3_32).m("android.widget.FrameLayout").w0(1), 0, 1, 0);
                                                                                    if ((v3_36 != 0) && (!v3_36.isEmpty())) {
                                                                                        if ((v3_36 != 0) && (!v3_36.isEmpty())) {
                                                                                            if ((v7_14) && (!v7_14.isEmpty())) {
                                                                                                Object v0_36 = com.yunke.helper.script.Script.a.n();
                                                                                                java.util.Iterator v4_8 = v7_14.size();
                                                                                                int v5_26 = new StringBuilder();
                                                                                                v5_26.append("middleTextViewList==");
                                                                                                v5_26.append(v4_8);
                                                                                                v5_26.append("---");
                                                                                                com.yunke.util.j.a(v0_36, v5_26.toString());
                                                                                                Object v0_38 = new java.util.HashSet();
                                                                                                v4_3 = v7_14.iterator();
                                                                                                v10_13 = v3_36;
                                                                                                v11_2 = v6_26;
                                                                                                v3_19 = 0;
                                                                                                v6_11 = v0_38;
                                                                                                while (v4_3.hasNext()) {
                                                                                                    Object v0_41 = ((com.yunke.rpa.uni.UiObject) v4_3.next());
                                                                                                    int v5_27 = com.yunke.helper.script.Script.a;
                                                                                                    boolean v7_18 = v5_27.n();
                                                                                                    String v9_35 = v0_41.getText();
                                                                                                    int v12_6 = new StringBuilder();
                                                                                                    v12_6.append("textView==");
                                                                                                    v12_6.append(v9_35);
                                                                                                    v12_6.append("-----");
                                                                                                    com.yunke.util.j.a(v7_18, v12_6.toString());
                                                                                                    boolean v7_19 = v11_2.n(v0_41, v10_13);
                                                                                                    if (v7_19) {
                                                                                                        int v5_28 = v5_27.n();
                                                                                                        String v9_39 = new StringBuilder();
                                                                                                        v9_39.append("frameLayout==");
                                                                                                        v9_39.append(v7_19);
                                                                                                        v9_39.append("-----");
                                                                                                        com.yunke.util.j.a(v5_28, v9_39.toString());
                                                                                                        int v5_29 = v7_19.l();
                                                                                                        String v9_41 = v5_29.left;
                                                                                                        int v12_9 = v5_29.top;
                                                                                                        int v13_7 = v5_29.right;
                                                                                                        int v5_30 = v5_29.bottom;
                                                                                                        StringBuilder v14_2 = new StringBuilder();
                                                                                                        v14_2.append(v9_41);
                                                                                                        v14_2.append("_");
                                                                                                        v14_2.append(v12_9);
                                                                                                        v14_2.append("_");
                                                                                                        v14_2.append(v13_7);
                                                                                                        v14_2.append("_");
                                                                                                        v14_2.append(v5_30);
                                                                                                        if (v6_11.add(v14_2.toString())) {
                                                                                                            Object v0_42 = v0_41.Q0();
                                                                                                            if (v0_42 == null) {
                                                                                                                v0_42 = v35_1;
                                                                                                            }
                                                                                                            int v5_34 = new StringBuilder();
                                                                                                            v5_34.append("子评分-");
                                                                                                            v5_34.append(v0_42);
                                                                                                            Object v0_43 = v5_34.toString();
                                                                                                            v8.a = v11_2;
                                                                                                            v8.b = v10_13;
                                                                                                            v8.c = v6_11;
                                                                                                            v8.d = v4_3;
                                                                                                            v8.e = v3_19;
                                                                                                            v8.i = 12;
                                                                                                            if (v11_2.j(v7_19, v0_43, v8) != v2_4) {
                                                                                                                do {
                                                                                                                    v3_19++;
                                                                                                                    if (v3_19 >= 4) {
                                                                                                                        if (v3_19 >= v21) {
                                                                                                                            v8.a = 0;
                                                                                                                            v8.b = 0;
                                                                                                                            v8.c = 0;
                                                                                                                            v8.d = 0;
                                                                                                                            v8.i = 13;
                                                                                                                            if (v11_2.N(2000, v8) == v2_4) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            Object v0_51 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q(v1_1).n0("超预期").w0(1), 0, 1, 0);
                                                                                                                            if ((v0_51 != null) && (!v0_51.isEmpty())) {
                                                                                                                                if (v0_51.size() >= 4) {
                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评价评分成功：总评分和3个子评分已处理完成");
                                                                                                                                } else {
                                                                                                                                    return "没有全部选五星，退出";
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return "不是五星";
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            Object v0_58 = com.yunke.helper.script.Script.a.n();
                                                                                                                            int v1_29 = new StringBuilder();
                                                                                                                            v1_29.append("评价评分失败：只处理了");
                                                                                                                            v1_29.append(v3_19);
                                                                                                                            v1_29.append("个子评分");
                                                                                                                            com.yunke.util.j.a(v0_58, v1_29.toString());
                                                                                                                            return "子评分不足3个";
                                                                                                                        }
                                                                                                                    }
                                                                                                                } while(v11_2.j(v7_19, v0_43, v8) != v2_4);
                                                                                                                return v2_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评价评分失败：没找到子评分文案");
                                                                                                return "没找到子评分文案";
                                                                                            }
                                                                                        } else {
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "frameLayoutList为null");
                                                                                            return "没找到子评分文案";
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "首次未找到 frameLayoutList，重新获取控件");
                                                                                        v8.a = v6_26;
                                                                                        v8.e = v4_7;
                                                                                        v8.i = 11;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v2_4) {
                                                                                            v3_27 = v4_7;
                                                                                            v4_6 = v6_26;
                                                                                            String v9_31;
                                                                                            int v5_21 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1).F(1000);
                                                                                            if (v5_21 == 0) {
                                                                                                v9_31 = 0;
                                                                                            } else {
                                                                                                String v9_32;
                                                                                                int v5_22 = v5_21.iterator();
                                                                                                if (v5_22.hasNext()) {
                                                                                                    v9_32 = v5_22.next();
                                                                                                    if (v5_22.hasNext()) {
                                                                                                        java.util.HashSet v6_33 = ((com.yunke.rpa.uni.UiObject) v9_32).l().top;
                                                                                                        do {
                                                                                                            boolean v7_16 = v5_22.next();
                                                                                                            Object v10_24 = ((com.yunke.rpa.uni.UiObject) v7_16).l().top;
                                                                                                            if (v6_33 > v10_24) {
                                                                                                                v9_32 = v7_16;
                                                                                                                v6_33 = v10_24;
                                                                                                            }
                                                                                                        } while(v5_22.hasNext());
                                                                                                    }
                                                                                                } else {
                                                                                                    v9_32 = 0;
                                                                                                }
                                                                                                v9_31 = ((com.yunke.rpa.uni.UiObject) v9_32);
                                                                                            }
                                                                                            if (v9_31 != null) {
                                                                                                int v5_24 = v9_31.l().top;
                                                                                                if (v5_24 > v3_27) {
                                                                                                    Object v0_29 = com.yunke.rpa.api.By.a;
                                                                                                    v7_14 = com.yunke.rpa.uni.BySelector.G(v0_29.n(0, v3_27, com.blankj.utilcode.util.g1.d(), v5_24).m(v1_1).w0(1), 0, 1, 0);
                                                                                                    v3_36 = com.yunke.rpa.uni.BySelector.G(v0_29.n(0, v3_27, com.blankj.utilcode.util.g1.d(), v5_24).m("android.widget.FrameLayout").w0(1), 0, 1, 0);
                                                                                                    v6_26 = v4_6;
                                                                                                } else {
                                                                                                    int v1_34 = com.yunke.helper.script.Script.a.n();
                                                                                                    StringBuilder v2_11 = new StringBuilder();
                                                                                                    v2_11.append("评价评分失败：重新获取后子评分区域异常 top=");
                                                                                                    v2_11.append(v3_27);
                                                                                                    v2_11.append(v0_1);
                                                                                                    v2_11.append(v5_24);
                                                                                                    com.yunke.util.j.a(v1_34, v2_11.toString());
                                                                                                    return v19;
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "重新获取输入框失败");
                                                                                                return "没找到输入框";
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                int v1_37 = com.yunke.helper.script.Script.a.n();
                                                                                StringBuilder v2_13 = new StringBuilder();
                                                                                v2_13.append("评价评分失败：子评分区域异常 top=");
                                                                                v2_13.append(v5_14);
                                                                                v2_13.append(v0_1);
                                                                                v2_13.append(v3_32);
                                                                                com.yunke.util.j.a(v1_37, v2_13.toString());
                                                                                return v19;
                                                                            }
                                                                        }
                                                                    }
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评价评分失败：没找到输入框");
                                                                    return "没找到输入框";
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    Object v0_70 = com.yunke.helper.script.Script.a;
                                                    com.yunke.util.j.a(v0_70.n(), "评价评分失败：没找到“很棒”文案");
                                                    int v1_39 = com.yunke.rpa.api.By.a;
                                                    boolean v7_24 = com.yunke.rpa.uni.BySelector.G(v1_39.q("android.widget.TextView").n0("超预期").w0(1), 0, 1, 0);
                                                    if ((!v7_24) || (v7_24.size() < 4)) {
                                                        boolean v7_25;
                                                        Object v0_71 = v0_70.n();
                                                        if (!v7_24) {
                                                            v7_25 = 0;
                                                        } else {
                                                            v7_25 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v7_24.size());
                                                        }
                                                        String v9_50 = new StringBuilder();
                                                        v9_50.append("cyqView==");
                                                        v9_50.append(v7_25);
                                                        com.yunke.util.j.a(v0_71, v9_50.toString());
                                                        Object v0_73 = v1_39.q("android.widget.TextView").r0("您今日已在该店评价，本次编辑上传");
                                                        v8.a = v3_2;
                                                        v8.b = v3_2;
                                                        v8.i = 5;
                                                        v1_2 = v0_73.l0(1000, v8);
                                                        if (v1_2 != v2_4) {
                                                            v2_3 = v3_2;
                                                            v2_3.element = v1_2;
                                                            if (v3_2.element == null) {
                                                                return "没找到很棒评分";
                                                            } else {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("今日已经发送过评论了");
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "今日已经发送过评论了");
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("今日已经发送过评论了");
                                                        com.yunke.util.j.a(v0_70.n(), "今日已经发送过评论了");
                                                        return 0;
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("今日已经发送过评论了");
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "今日已经发送过评论了");
                                        }
                                    } else {
                                        Object v0_18 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("您今日已在该店评价，本次编辑上传");
                                        v8.a = v9_3;
                                        v8.b = v3_2;
                                        v8.c = v3_2;
                                        v8.i = 3;
                                        int v13_4 = v9_3;
                                        v0_3 = v0_18.l0(1000, v8);
                                        if (v0_3 != v2_4) {
                                            v10_5 = v3_2;
                                            v9_1 = v13_4;
                                            v3_2.element = v0_3;
                                            v3_2 = v10_5;
                                            v10_9 = v9_1;
                                        }
                                    }
                                }
                            }
                        }
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评价评分失败：没找到输入框");
                        return "没找到输入框";
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("今日已经发送过评论了");
                        int v1_45 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.a(v1_45.n(), "今日已经发送过评论了");
                        com.yunke.helper.task.data.z0.j(v1_45.n(), "今日已评论过，不做二次发布评论", 0, "", -1);
                        return "今日已经发送过评论了";
                    }
                } else {
                    return v2_4;
                }
            case 1:
                v3_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.d);
                v9_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.c);
                v10_7 = ((com.yunke.common.net.entity.TaskEntity) v8.b);
                v13_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v3_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.b);
                v9_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.c);
                v10_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.b);
                v9_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_3 = v1_2;
                break;
            case 4:
                v3_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.b);
                Object v10_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_2 = v1_2;
                v13_0 = v10_3;
                String v9 = 2000;
                break;
            case 5:
                v2_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.b);
                v3_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v3_0 = v8.f;
                v4_0 = v8.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v10_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = " bottom=";
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v19 = "子评分区域异常";
                v12_0 = 1000;
                v21 = 3;
                break;
            case 7:
                v3_0 = v8.f;
                v4_0 = v8.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v10_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = " bottom=";
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v19 = "子评分区域异常";
                v21 = 3;
                break;
            case 8:
                v3_26 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v4_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = " bottom=";
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v19 = "子评分区域异常";
                v21 = 3;
                break;
            case 9:
                v3_26 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v4_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = " bottom=";
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v19 = "子评分区域异常";
                v21 = 3;
                break;
            case 10:
                v3_32 = v8.f;
                v4_7 = v8.e;
                v6_26 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = " bottom=";
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v19 = "子评分区域异常";
                v21 = 3;
                break;
            case 11:
                v3_27 = v8.e;
                v4_6 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = " bottom=";
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v19 = "子评分区域异常";
                v21 = 3;
                break;
            case 12:
                v3_19 = v8.e;
                v4_3 = ((java.util.Iterator) v8.d);
                v6_11 = ((java.util.HashSet) v8.c);
                v10_13 = ((java.util.List) v8.b);
                v11_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                v35_1 = "";
                v21 = 3;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final Object L(String p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$x)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$x(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$x) p21);
            String v3_37 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$x) p21).e;
            if ((v3_37 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$x) p21).e = (v3_37 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$x v6 = v2_1;
        int v5_12;
        long v14_0;
        int v7_1;
        String v3_25;
        String v3_2;
        int v7_11;
        int v1_10;
        int v1_1;
        int v5_14;
        String v3_31;
        int v7_12;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_1;
        String v3_18;
        int v5_6;
        String v3_14;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_7;
        String v3_10;
        String v3_6;
        int v1_8 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_8);
                v6.a = this;
                v1_1 = p20;
                v6.b = p20;
                v6.e = 1;
                v3_2 = this.g(v6);
                if (v3_2 != v2_2) {
                    v7_1 = this;
                    String v3_3 = ((String) v3_2);
                    if (v3_3 == null) {
                        v6.a = v7_1;
                        v6.b = v1_1;
                        v6.e = 2;
                        if (v7_1.N(2000, v6) != v2_2) {
                            v3_6 = v1_1;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "chooseToQes 成功");
                            int v1_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("去提问").w0(1);
                            v6.a = v7_1;
                            v6.b = v3_6;
                            v6.e = 3;
                            v1_8 = v1_7.l0(3000, v6);
                            if (v1_8 != v2_2) {
                                String v11_1 = v3_6;
                                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v12 = v7_1;
                                String v3_8 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                if (v3_8 != null) {
                                    v6.a = v12;
                                    v6.b = v11_1;
                                    v6.e = 5;
                                    v1_10 = 0;
                                    v14_0 = 1000;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_10 = v11_1;
                                        v4_1 = v12;
                                        v6.a = v4_1;
                                        v6.b = v3_10;
                                        v6.e = 6;
                                        if (v4_1.N(2000, v6) != v2_2) {
                                            int v5_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                            v6.a = v4_1;
                                            v6.b = v3_10;
                                            v6.e = 7;
                                            v5_6 = v5_5.l0(v14_0, v6);
                                            if (v5_6 != v2_2) {
                                                int v5_7 = ((com.yunke.rpa.uni.UiObject) v5_6);
                                                if (v5_7 != 0) {
                                                    v5_7.K0(v3_10, 0);
                                                    v6.a = v4_1;
                                                    v6.b = v1_10;
                                                    v6.e = 10;
                                                    if (v4_1.N(2000, v6) != v2_2) {
                                                        v3_14 = v4_1;
                                                        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发布").w0(1);
                                                        v6.a = v3_14;
                                                        v6.e = 11;
                                                        v4_7 = v4_6.l0(v14_0, v6);
                                                        if (v4_7 != v2_2) {
                                                            String v9_1 = v3_14;
                                                            String v3_16 = ((com.yunke.rpa.uni.UiObject) v4_7);
                                                            if (v3_16 != null) {
                                                                v6.a = v9_1;
                                                                v6.e = 14;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_16, 0, 0, v6, 3, 0) != v2_2) {
                                                                    v3_18 = v9_1;
                                                                    v6.a = v3_18;
                                                                    v6.e = 15;
                                                                    if (v3_18.N(v14_0, v6) != v2_2) {
                                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v1_10);
                                                                        v6.a = v1_10;
                                                                        v6.e = 16;
                                                                        if (v3_18.N(v14_0, v6) != v2_2) {
                                                                            return v1_10;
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
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到send");
                                                                v5_12 = 2;
                                                                v7_11 = 0;
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v1_10);
                                                                v6.a = v9_1;
                                                                v6.e = 12;
                                                                if (v9_1.N(v14_0, v6) != v2_2) {
                                                                    v3_25 = v9_1;
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v7_11, v7_11, v5_12, v1_10);
                                                                    v6.a = v1_10;
                                                                    v6.e = 13;
                                                                    if (v3_25.N(v14_0, v6) != v2_2) {
                                                                        return "没找到输入框";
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
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到输入框");
                                                    v5_14 = 2;
                                                    v7_12 = 0;
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v1_10);
                                                    v6.a = v4_1;
                                                    v6.b = v1_10;
                                                    v6.e = 8;
                                                    if (v4_1.N(v14_0, v6) != v2_2) {
                                                        v3_31 = v4_1;
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v7_12, v7_12, v5_14, v1_10);
                                                        v6.a = v1_10;
                                                        v6.e = 9;
                                                        if (v3_31.N(v14_0, v6) != v2_2) {
                                                            return "没找到输入框";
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
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到去提问");
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.e = 4;
                                    if (v12.N(1000, v6) != v2_2) {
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
                        int v1_21 = com.yunke.helper.script.Script.a.n();
                        String v2_5 = new StringBuilder();
                        v2_5.append("chooseToQes 返回：");
                        v2_5.append(v3_3);
                        com.yunke.util.j.a(v1_21, v2_5.toString());
                        return v3_3;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                String v3_1 = ((String) v6.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v3_2 = v1_8;
                v1_1 = v3_1;
                break;
            case 2:
                v3_6 = ((String) v6.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 3:
                v3_6 = ((String) v6.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 5:
                v3_10 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 6:
                v3_10 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 7:
                v3_10 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v5_6 = v1_8;
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 8:
                v3_31 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v5_14 = 2;
                v7_12 = 0;
                v14_0 = 1000;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_8);
                return "没找到输入框";
            case 10:
                v3_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 11:
                v3_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v4_7 = v1_8;
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 12:
                v3_25 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v5_12 = 2;
                v7_11 = 0;
                v14_0 = 1000;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_8);
                return "没找到输入框";
            case 14:
                v3_18 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 15:
                v3_18 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                v14_0 = 1000;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_10 = 0;
                return v1_10;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没找到去提问";
    }

    public final Object M(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$y)) {
            v0_3 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$y(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$y) p15);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$y) p15).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$y) p15).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v13;
        Object v15_6;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_9;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$y v4 = v0_3;
        Object v15_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            Object v15_5 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("food_poi_share").w0(1);
            v4.a = this;
            v4.d = 1;
            v15_1 = v15_5.l0(1000, v4);
            if (v15_1 != v0_1) {
                v13 = this;
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_8 = ((com.yunke.rpa.uni.UiObject) v15_1);
                if (v1_8 == null) {
                    v15_6 = 0;
                    v1_9 = v13;
                    if (v15_6 != null) {
                        v4.a = v1_9;
                        v4.d = 3;
                        if (v1_9.N(1500, v4) != v0_1) {
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                            v4.a = 0;
                            v4.d = 4;
                            if (v1_9.N(1000, v4) == v0_1) {
                                return v0_1;
                            }
                        }
                    } else {
                        return "没找到分享按钮";
                    }
                } else {
                    v4.a = v13;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_1) {
                        v1_9 = v13;
                        v15_6 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_6 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v13 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object N(long p5, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$z)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$z(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$z) p7);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$z) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$z) p7).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v7_1 = v0_2.a;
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
        } catch (String v5_4) {
            String v6_2 = com.yunke.helper.script.Script.a.n();
            String v5_5 = v5_4.getMessage();
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("延时异常：");
            v7_3.append(v5_5);
            com.yunke.util.j.a(v6_2, v7_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object P(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a0)) {
            v0_4 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a0(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a0) p13);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a0) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a0) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_3;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_9;
        Boolean v13_13;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a0 v4 = v0_4;
        Boolean v13_6 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_6);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到首页...");
            v4.a = this;
            v4.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                v1_3 = this;
                Boolean v13_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页");
                v4.a = v1_3;
                v4.d = 2;
                v13_6 = v13_12.l0(10, v4);
                if (v13_6 != v0_2) {
                    com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v11 = v1_3;
                    com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_8 = ((com.yunke.rpa.uni.UiObject) v13_6);
                    if (v1_8 == null) {
                        v13_13 = 0;
                    } else {
                        v4.a = v11;
                        v4.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_2) {
                            v1_9 = v11;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到首页：已点击首页Tab");
                            v4.a = v1_9;
                            v4.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                v13_13 = kotlin.Unit.INSTANCE;
                            } else {
                                return v0_2;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_6);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_6);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_6);
                        }
                    }
                }
            }
        }
        if (v13_13 != null) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到首页成功");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到首页失败：没找到首页按钮");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object Q(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b0)) {
            v0_4 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b0(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b0) p13);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b0) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b0) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_3;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_9;
        Boolean v13_13;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b0 v4 = v0_4;
        Boolean v13_6 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_6);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到我的页面...");
            v4.a = this;
            v4.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                v1_3 = this;
                Boolean v13_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我的");
                v4.a = v1_3;
                v4.d = 2;
                v13_6 = v13_12.l0(10, v4);
                if (v13_6 != v0_2) {
                    com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v11 = v1_3;
                    com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_8 = ((com.yunke.rpa.uni.UiObject) v13_6);
                    if (v1_8 == null) {
                        v13_13 = 0;
                    } else {
                        v4.a = v11;
                        v4.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_2) {
                            v1_9 = v11;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到我的页面：已点击我的Tab");
                            v4.a = v1_9;
                            v4.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                v13_13 = kotlin.Unit.INSTANCE;
                            } else {
                                return v0_2;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_6);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_6);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_6);
                        }
                    }
                }
            }
        }
        if (v13_13 != null) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到我的页面成功");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "切换到我的页面失败：没找到我的按钮");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object R(kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c0)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c0(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c0) p24);
            int v3_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c0) p24).g;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c0) p24).g = (v3_14 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c0 v6 = v2_1;
        long v4_18;
        String v5_8;
        long v7_1;
        int v3_0;
        int v11_1;
        int v8_5;
        int v3_1;
        long v7_4;
        long v4_23;
        int v8_8;
        int v12;
        long v7_8;
        int v3_8;
        com.yunke.rpa.api.By v1_1;
        long v4_12;
        String v5_0;
        int v3_12;
        String v5_22;
        long v4_17;
        int v14_9;
        long v4_0;
        com.yunke.rpa.api.By v1_9 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_9);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "验证打卡类型：等待完成按钮...");
                v6.a = this;
                v6.d = 0;
                v6.g = 1;
                if (this.N(3000, v6) != v2_2) {
                    v7_4 = this;
                    v3_1 = 0;
                    com.yunke.rpa.api.By v1_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("打卡").w0(1);
                    v6.a = v7_4;
                    v6.d = v3_1;
                    v6.g = 2;
                    v1_9 = v1_8.l0(2000, v6);
                    if (v1_9 != v2_2) {
                        int v14_1 = v3_1;
                        Object v15_0 = v7_4;
                        int v3_5 = ((com.yunke.rpa.uni.UiObject) v1_9);
                        if (v3_5 == 0) {
                            v1_1 = "android.widget.TextView";
                            v11_1 = 1;
                            v12 = 0;
                        } else {
                            v6.a = v15_0;
                            v6.d = v14_1;
                            v6.g = 3;
                            v1_1 = "android.widget.TextView";
                            v11_1 = 1;
                            v12 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 2, 0) == v2_2) {
                                return v2_2;
                            }
                        }
                        v3_0 = v14_1;
                        v7_1 = v15_0;
                        long v4_5 = com.yunke.rpa.api.By.a.q(v1_1).n0("完成").w0(v11_1);
                        v6.a = v7_1;
                        v6.d = v3_0;
                        v6.g = 4;
                        v4_0 = v4_5.l0(1000, v6);
                        if (v4_0 != v2_2) {
                            long v4_6 = ((com.yunke.rpa.uni.UiObject) v4_0);
                            String v5_7 = com.yunke.rpa.api.By.a.q(v1_1).n0("轻点拍照").w0(v11_1);
                            v6.a = v7_1;
                            v6.b = v4_6;
                            v6.d = v3_0;
                            v6.g = 5;
                            v5_0 = v5_7.l0(1000, v6);
                            if (v5_0 != v2_2) {
                                v8_5 = v7_1;
                                v7_8 = v4_6;
                                v5_8 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                if (v5_8 != null) {
                                    if (v5_8 != null) {
                                        if (v5_8 != null) {
                                            v4_18 = v5_8;
                                            String v5_21 = com.yunke.rpa.api.By.a.q(v1_1).n0("打卡失败").w0(v11_1);
                                            v6.a = v8_5;
                                            v6.b = v7_8;
                                            v6.c = v4_18;
                                            v6.d = v3_0;
                                            v6.g = 9;
                                            v5_22 = v5_21.l0(1000, v6);
                                            if (v5_22 != v2_2) {
                                                v14_9 = v8_5;
                                                v8_8 = v4_18;
                                                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v17 = v7_8;
                                                if ((v17 == null) || (v8_8 == 0)) {
                                                    if (((com.yunke.rpa.uni.UiObject) v5_22) == null) {
                                                        v3_0++;
                                                        v6.a = v14_9;
                                                        v6.b = v12;
                                                        v6.c = v12;
                                                        v6.d = v3_0;
                                                        v6.g = 14;
                                                        if (v14_9.N(3000, v6) != v2_2) {
                                                            if (v3_0 < 15) {
                                                                v7_1 = v14_9;
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "验证打卡失败：15次尝试后未找到完成按钮");
                                                                return "失败";
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        if (v17 == null) {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v12);
                                                            v6.a = v12;
                                                            v6.b = v12;
                                                            v6.c = v12;
                                                            v6.g = 13;
                                                            if (v14_9.N(1000, v6) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            v6.a = v14_9;
                                                            v6.b = v12;
                                                            v6.c = v12;
                                                            v6.g = 12;
                                                            if (com.yunke.rpa.uni.UiObject.B(v17, 0, 0, v6, 2, 0) != v2_2) {
                                                                v3_8 = v14_9;
                                                                v14_9 = v3_8;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By v1_20 = com.yunke.helper.script.Script.a.n();
                                                    long v4_26 = new StringBuilder();
                                                    v4_26.append("验证打卡：第");
                                                    v4_26.append(v3_0);
                                                    v4_26.append("次找到完成按钮，点击完成");
                                                    com.yunke.util.j.a(v1_20, v4_26.toString());
                                                    v6.a = v14_9;
                                                    v6.b = v12;
                                                    v6.c = v12;
                                                    v6.g = 10;
                                                    if (com.yunke.rpa.uni.UiObject.B(v17, 0, 0, v6, 2, 0) != v2_2) {
                                                        v3_12 = v14_9;
                                                        v6.a = v12;
                                                        v6.g = 11;
                                                        if (v3_12.N(1500, v6) != v2_2) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "验证打卡成功");
                                                            return v12;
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
                                            long v4_22 = com.yunke.rpa.api.By.a.q(v1_1).n0("打卡记录").w0(v11_1);
                                            v6.a = v8_5;
                                            v6.b = v7_8;
                                            v6.d = v3_0;
                                            v6.g = 8;
                                            v4_23 = v4_22.l0(1000, v6);
                                            if (v4_23 != v2_2) {
                                                v4_18 = ((com.yunke.rpa.uni.UiObject) v4_23);
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        long v4_16 = com.yunke.rpa.api.By.a.q(v1_1).n0("上榜好去处").w0(v11_1);
                                        v6.a = v8_5;
                                        v6.b = v7_8;
                                        v6.d = v3_0;
                                        v6.g = 7;
                                        v4_17 = v4_16.l0(1000, v6);
                                        if (v4_17 != v2_2) {
                                            v5_8 = ((com.yunke.rpa.uni.UiObject) v4_17);
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    long v4_10 = com.yunke.rpa.api.By.a.q(v1_1).n0("我今年打卡的").w0(v11_1);
                                    v6.a = v8_5;
                                    v6.b = v7_8;
                                    v6.d = v3_0;
                                    v6.g = 6;
                                    v4_12 = v4_10.l0(1000, v6);
                                    if (v4_12 != v2_2) {
                                        v5_8 = ((com.yunke.rpa.uni.UiObject) v4_12);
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
            case 1:
                v3_1 = v6.d;
                v7_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 2:
                v3_1 = v6.d;
                v7_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 3:
                v3_0 = v6.d;
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v1_1 = "android.widget.TextView";
                v11_1 = 1;
                v12 = 0;
                break;
            case 4:
                v3_0 = v6.d;
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v4_0 = v1_9;
                v1_1 = "android.widget.TextView";
                v11_1 = 1;
                v12 = 0;
                break;
            case 5:
                v3_0 = v6.d;
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v8_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11_1 = 1;
                v12 = 0;
                v5_0 = v1_9;
                v1_1 = "android.widget.TextView";
                break;
            case 6:
                v3_0 = v6.d;
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v8_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v4_12 = v1_9;
                v1_1 = "android.widget.TextView";
                v11_1 = 1;
                v12 = 0;
                break;
            case 7:
                v3_0 = v6.d;
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v8_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v4_17 = v1_9;
                v1_1 = "android.widget.TextView";
                v11_1 = 1;
                v12 = 0;
                break;
            case 8:
                v3_0 = v6.d;
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v8_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v4_23 = v1_9;
                v1_1 = "android.widget.TextView";
                v11_1 = 1;
                v12 = 0;
                break;
            case 9:
                v3_0 = v6.d;
                v8_8 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v14_9 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11_1 = 1;
                v12 = 0;
                v5_22 = v1_9;
                v1_1 = "android.widget.TextView";
                break;
            case 10:
                v3_12 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v12 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v12 = 0;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "验证打卡成功");
                return v12;
            case 12:
                v3_8 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v12 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 14:
                v3_0 = v6.d;
                int v8_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v1_1 = "android.widget.TextView";
                v14_9 = v8_7;
                v12 = 0;
                v11_1 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "打卡失败";
    }

    public final Object e(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a) p11);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$a) p11).e = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        int v6_1;
        kotlin.Unit v11_2;
        kotlin.Unit v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = this;
            v2_1 = 0;
            int v6_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("去提问").w0(1);
            v0_2.a = v11_2;
            v0_2.b = v2_1;
            v0_2.e = 1;
            int v6_8 = v6_7.l0(1000, v0_2);
            if (v6_8 != v1_1) {
                v6_1 = v11_2;
                v11_1 = v6_8;
                if (((com.yunke.rpa.uni.UiObject) v11_1) != null) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    v2_1++;
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = v6_1;
                    v0_2.b = v2_1;
                    v0_2.e = 2;
                    if (v6_1.N(1500, v0_2) == v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.b;
                v6_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_1 = v0_2.b;
                    v6_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v11_2 = v6_1;
                    if (v2_1 < 5) {
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object f(kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b) p23);
            int v3_27 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b) p23).g;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$b) p23).g = (v3_27 - -2147483648);
            }
        }
        int v6_0 = v2_1;
        int v3_16;
        String v7_5;
        Exception v10_3;
        int v3_12;
        String v0_5;
        String v7_1;
        String v5_4;
        int v4_7;
        String v7_11;
        int v9_0;
        com.yunke.rpa.uni.UiObject v8_7;
        int v3_1;
        int v3_15;
        String v0_3 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_1 = 0;
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                String v0_2 = new kotlin.jvm.internal.Ref$IntRef();
                v0_2.element = 1;
                int v3_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("上传照片").w0(1);
                v6_0.a = this;
                v6_0.b = v0_2;
                v6_0.g = 1;
                int v3_7 = v3_5.l0(1000, v6_0);
                if (v3_7 != v2_2) {
                    v3_1 = v0_2;
                    v0_3 = v3_7;
                    v7_1 = this;
                    String v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_4 == null) {
                        v9_0 = 1;
                        v0_5 = 0;
                        if (v5_1 != null) {
                            v6_0.a = v7_1;
                            v6_0.b = v3_1;
                            v6_0.g = 3;
                            if (v7_1.N(2000, v6_0) != v2_2) {
                                int v4_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("最近项目").w0(v9_0);
                                v6_0.a = v7_1;
                                v6_0.b = v3_1;
                                v6_0.g = 4;
                                v4_7 = v4_6.l0(1000, v6_0);
                                if (v4_7 != v2_2) {
                                    Exception v10_0 = v3_1;
                                    int v3_10 = v7_1;
                                    int v4_8 = ((com.yunke.rpa.uni.UiObject) v4_7);
                                    if (v4_8 == 0) {
                                        v5_4 = v0_5;
                                        v3_12 = v10_0;
                                        v7_5 = v3_10;
                                        if (v5_4 != null) {
                                            v6_0.a = v7_5;
                                            v6_0.b = v3_12;
                                            v6_0.g = 6;
                                            if (v7_5.N(2000, v6_0) != v2_2) {
                                                v6_0.a = v3_12;
                                                v6_0.b = v0_5;
                                                v6_0.g = 7;
                                                if (v7_5.s(v6_0) != v2_2) {
                                                    v6_0.a = v3_12;
                                                    v6_0.g = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                        int v4_19 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.support.v7.widget.RecyclerView").w0(v9_0), 0, v9_0, v0_5);
                                                        if (v4_19 != 0) {
                                                            if (!v4_19.isEmpty()) {
                                                                int v4_21;
                                                                if (v4_19.size() <= v9_0) {
                                                                    v4_21 = v4_19.get(0);
                                                                } else {
                                                                    v4_21 = v4_19.get(v9_0);
                                                                }
                                                                int v4_22 = ((com.yunke.rpa.uni.UiObject) v4_21);
                                                                String v5_10 = v4_22.p();
                                                                if (v5_10 > null) {
                                                                    if (v5_10 >= v3_12.element) {
                                                                        String v7_10 = com.yunke.helper.script.Script.a.n();
                                                                        com.yunke.rpa.uni.UiObject v8_5 = new StringBuilder();
                                                                        v8_5.append("---------相册个数");
                                                                        v8_5.append(v5_10);
                                                                        com.yunke.util.j.a(v7_10, v8_5.toString());
                                                                        v10_3 = v3_12;
                                                                        v8_7 = v4_22;
                                                                        v7_11 = v5_10;
                                                                        v3_15 = 0;
                                                                        if (v3_15 >= v7_11) {
                                                                            return v0_5;
                                                                        } else {
                                                                            String v5_11;
                                                                            int v4_23 = v8_7.o(v3_15);
                                                                            if (v4_23 == 0) {
                                                                                v5_11 = v0_5;
                                                                            } else {
                                                                                v5_11 = v4_23.N(com.yunke.rpa.api.By.a.X("com.dianping.v1:id/ugc_album_item_select_layout"));
                                                                            }
                                                                            if (v5_11 == null) {
                                                                                int v4 = 2;
                                                                                if (v10_3.element > 0) {
                                                                                    v3_15 += v9_0;
                                                                                } else {
                                                                                    int v3_19 = com.yunke.rpa.api.By.a.q("TextView").r0("下一步");
                                                                                    v6_0.a = v0_5;
                                                                                    v6_0.b = v0_5;
                                                                                    v6_0.g = 11;
                                                                                    v3_16 = v3_19.l0(5000, v6_0);
                                                                                    if (v3_16 != v2_2) {
                                                                                        String v7_12 = v6_0;
                                                                                        int v4_32 = ((com.yunke.rpa.uni.UiObject) v3_16);
                                                                                        if (v4_32 != 0) {
                                                                                            v7_12.g = 12;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v4_32, 0, 0, v7_12, 2, 0) != v2_2) {
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---------相册选择成功");
                                                                                                return v0_5;
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return "未找到下一步按钮";
                                                                                        }
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if ((!v5_11.isClickable()) || (!v5_11.isEnabled())) {
                                                                                    v6_0.a = v10_3;
                                                                                    v6_0.b = v8_7;
                                                                                    v6_0.c = v7_11;
                                                                                    v6_0.d = v3_15;
                                                                                    v6_0.g = 9;
                                                                                    int v19 = v6_0;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v5_11, 0, 0, v19, 2, 0) != v2_2) {
                                                                                        v6_0 = v19;
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---------clicks");
                                                                                        v6_0.a = v10_3;
                                                                                        v6_0.b = v8_7;
                                                                                        v6_0.c = v7_11;
                                                                                        v6_0.d = v3_15;
                                                                                        v6_0.g = 10;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                                                            v10_3.element = (v10_3.element - 1);
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---------相册选择item");
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.rpa.uni.UiObject.u(v5_11, 0, 0, 2, v0_5);
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---------click");
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return "数量不够";
                                                                    }
                                                                } else {
                                                                    return "没有内容";
                                                                }
                                                            } else {
                                                                return "没有列表";
                                                            }
                                                        } else {
                                                            return "未找到相册列表";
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
                                            return "没找到最近项目按钮";
                                        }
                                    } else {
                                        v6_0.a = v3_10;
                                        v6_0.b = v10_0;
                                        v6_0.g = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_8, 0, 0, v6_0, 2, 0) != v2_2) {
                                            v3_12 = v10_0;
                                            v7_5 = v3_10;
                                            v5_4 = kotlin.Unit.INSTANCE;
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
                            return "没找到上传照片按钮";
                        }
                    } else {
                        v6_0.a = v7_1;
                        v6_0.b = v3_1;
                        v6_0.g = 2;
                        v0_5 = 0;
                        v9_0 = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v0_4, 0, 0, v6_0, 2, 0) != v2_2) {
                            v5_1 = kotlin.Unit.INSTANCE;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 3:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 4:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v7_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v4_7 = v0_3;
                v0_5 = 0;
                break;
            case 5:
                v3_12 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v7_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 6:
                v3_12 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.b);
                v7_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 7:
                v3_12 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 8:
                v3_12 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 9:
                v3_15 = v6_0.d;
                v7_11 = v6_0.c;
                v8_7 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v10_3 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 10:
                v3_15 = v6_0.d;
                v7_11 = v6_0.c;
                v8_7 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v10_3 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1;
                v0_5 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v3_16 = v0_3;
                v0_5 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_5 = 0;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---------相册选择成功");
                return v0_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        while(true) {
String v0_13            String v2_7 = com.yunke.helper.script.Script.a.n();
            int v3_24 = new StringBuilder();
            v3_24.append("e==");
            v3_24.append(v0_13);
            com.yunke.util.j.a(v2_7, v3_24.toString());
            return "失败";
        }
    }

    public final Object g(kotlin.coroutines.Continuation p35)
    {
        String v4_2;
        int v2_7 = "，第";
        String v3_3 = "次";
        if (!(p35 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c)) {
            v4_2 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c(this, p35);
        } else {
            v4_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c) p35);
            Object v5_24 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c) p35).i;
            if ((v5_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$c) p35).i = (v5_24 - -2147483648);
            }
        }
        int v8_0 = v4_2;
        try {
            int v9_0;
            int v13_0;
            Object v5_3;
            java.util.Iterator v15_2;
            Exception v0_12;
            int v14_0;
            boolean v6_2;
            Object v5_0;
            int v17;
            Object v7_2;
            int v20_0;
            Object v5_5;
            java.util.ArrayList v12_0;
            boolean v6_0;
            String v33;
            Exception v0_13 = v8_0.g;
            String v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int v11_0 = "android.widget.TextView";
            switch (v8_0.i) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    Exception v0_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("评价").w0(1);
                    v8_0.a = this;
                    v8_0.i = 1;
                    v0_13 = v0_17.l0(2000, v8_0);
                    if (v0_13 != v4_3) {
                        v15_2 = this;
                        Object v5_10 = ((com.yunke.rpa.uni.UiObject) v0_13);
                        if (v5_10 != null) {
                            v8_0.a = v15_2;
                            v8_0.i = 2;
                            v0_12 = "没找到评价Tab";
                            v12_0 = 1500;
                            if (com.yunke.rpa.uni.UiObject.B(v5_10, 0, 0, v8_0, 2, 0) != v4_3) {
                                v5_5 = v15_2;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了评价按钮");
                                v8_0.a = v5_5;
                                v8_0.i = 3;
                                if (v5_5.N(v12_0, v8_0) != v4_3) {
                                    v6_2 = v5_5;
                                    Object v5_17 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("评价").w0(1), 0, 1, 0);
                                    if (v5_17 == null) {
                                        v5_3 = 0;
                                    } else {
                                        Object v7_12;
                                        Object v5_18 = v5_17.iterator();
                                        if (v5_18.hasNext()) {
                                            v7_12 = v5_18.next();
                                            if (v5_18.hasNext()) {
                                                int v9_8 = ((com.yunke.rpa.uni.UiObject) v7_12).l().top;
                                                do {
                                                    boolean v10_2 = v5_18.next();
                                                    int v14_5 = ((com.yunke.rpa.uni.UiObject) v10_2).l().top;
                                                    if (v9_8 > v14_5) {
                                                        v7_12 = v10_2;
                                                        v9_8 = v14_5;
                                                    }
                                                } while(v5_18.hasNext());
                                            }
                                        } else {
                                            v7_12 = 0;
                                        }
                                        v5_3 = ((com.yunke.rpa.uni.UiObject) v7_12);
                                    }
                                    if (v5_3 != null) {
                                        Exception v0_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("写评价").w0(1);
                                        v8_0.a = v6_2;
                                        v8_0.b = v5_3;
                                        v8_0.i = 4;
                                        v0_13 = v0_21.l0(2000, v8_0);
                                        if (v0_13 != v4_3) {
                                            Exception v0_22 = ((com.yunke.rpa.uni.UiObject) v0_13);
                                            if (v0_22 != null) {
                                                Object v5_20 = v5_3.l();
                                                Exception v0_23 = v0_22.l();
                                                Object v7_17 = (v5_20.bottom + v5_20.height());
                                                v14_0 = (v0_23.top - (v0_23.height() * 2));
                                                if (v14_0 > v7_17) {
                                                    java.util.ArrayList v12_2 = com.yunke.helper.script.Script.a.n();
                                                    int v13_3 = new StringBuilder();
                                                    v13_3.append("问答区安全带：top=");
                                                    v13_3.append(v7_17);
                                                    v13_3.append(" bottom=");
                                                    v13_3.append(v14_0);
                                                    v13_3.append(" 评价Tab=");
                                                    v13_3.append(v5_20);
                                                    v13_3.append(" 写评价=");
                                                    v13_3.append(v0_23);
                                                    com.yunke.util.j.a(v12_2, v13_3.toString());
                                                    v7_2 = v6_2;
                                                    v6_0 = v7_17;
                                                    v5_0 = 15;
                                                    v13_0 = 0;
                                                    v8_0.a = v7_2;
                                                    try {
                                                        v8_0.b = 0;
                                                    } catch (Exception v0_11) {
                                                        v17 = v2_7;
                                                        v33 = v3_3;
                                                        v20_0 = v11_0;
                                                        int v16 = 3;
                                                        long v25 = 2000;
                                                        String v1_26 = com.yunke.helper.script.Script.a.n();
                                                        String v3_21 = v0_11.getMessage();
                                                        int v9_32 = new StringBuilder();
                                                        v9_32.append("chooseToQes 循环异常，第");
                                                        v9_32.append(v13_0);
                                                        v9_32.append("次，异常：");
                                                        v9_32.append(v3_21);
                                                        com.yunke.util.j.a(v1_26, v9_32.toString());
                                                        v13_0++;
                                                        if (v13_0 < v5_0) {
                                                            v2_7 = v17;
                                                            v11_0 = v20_0;
                                                            v3_3 = v33;
                                                        } else {
                                                            Exception v0_87 = v0_11.getMessage();
                                                            String v1_28 = new StringBuilder();
                                                            v1_28.append("循环异常超过");
                                                            v1_28.append(v5_0);
                                                            v1_28.append("次：");
                                                            v1_28.append(v0_87);
                                                            return v1_28.toString();
                                                        }
                                                    }
                                                    v8_0.c = v6_0;
                                                    v8_0.d = v14_0;
                                                    v8_0.e = v13_0;
                                                    v8_0.f = v5_0;
                                                    v8_0.i = 5;
                                                    if (kotlinx.coroutines.DelayKt.delay(500, v8_0) != v4_3) {
                                                        Exception v0_28 = com.yunke.helper.script.Script.a.n();
                                                        int v9_15 = new StringBuilder();
                                                        v9_15.append("chooseToQes 循环开始，第");
                                                        v9_15.append(v13_0);
                                                        v9_15.append("次，准备查找提问...");
                                                        com.yunke.util.j.a(v0_28, v9_15.toString());
                                                        Exception v0_32 = com.yunke.rpa.api.By.a.q(v11_0).n0("提问").w0(1);
                                                        v8_0.a = v7_2;
                                                        v8_0.c = v6_0;
                                                        v8_0.d = v14_0;
                                                        v8_0.e = v13_0;
                                                        v8_0.f = v5_0;
                                                        v8_0.i = 6;
                                                        v0_13 = v0_32.l0(2000, v8_0);
                                                        if (v0_13 != v4_3) {
                                                            try {
                                                                boolean v10_7;
                                                                Exception v0_33 = ((com.yunke.rpa.uni.UiObject) v0_13);
                                                                int v9_21 = com.yunke.helper.script.Script.a.n();
                                                            } catch (Exception v0_11) {
                                                                v17 = v2_7;
                                                                v33 = v3_3;
                                                                java.util.ArrayList v12 = v6_0;
                                                                v20_0 = v11_0;
                                                            }
                                                            if (v0_33 == null) {
                                                                v10_7 = 0;
                                                            } else {
                                                                v10_7 = 1;
                                                            }
                                                            java.util.ArrayList v12_4 = new StringBuilder();
                                                            v12_4.append("查找提问结果：twView=");
                                                            v12_4.append(v10_7);
                                                            com.yunke.util.j.a(v9_21, v12_4.toString());
                                                            int v9_25 = com.yunke.rpa.api.By.a.q(v11_0).n0("问大家").w0(1);
                                                            v8_0.a = v7_2;
                                                            v8_0.b = v0_33;
                                                            v8_0.c = v6_0;
                                                            v8_0.d = v14_0;
                                                            v8_0.e = v13_0;
                                                            v8_0.f = v5_0;
                                                            v8_0.i = 7;
                                                            boolean v10_12 = v5_0;
                                                            java.util.ArrayList v12_5 = v6_0;
                                                            try {
                                                                int v9_26 = v9_25.l0(2000, v8_0);
                                                            } catch (Exception v0_11) {
                                                                v17 = v2_7;
                                                                v33 = v3_3;
                                                                v20_0 = v11_0;
                                                                int v11 = 15;
                                                                int v21 = 2;
                                                                v5_0 = v10_12;
                                                                v6_0 = v12_5;
                                                            }
                                                            if (v9_26 != v4_3) {
                                                                Object v5_23 = v8_0;
                                                                v8_0 = v0_33;
                                                                v0_13 = v9_26;
                                                                v9_0 = v5_23;
                                                                v5_0 = v10_12;
                                                                v6_0 = v12_5;
                                                                try {
                                                                    java.util.Iterator v15_7;
                                                                    Exception v0_34 = ((com.yunke.rpa.uni.UiObject) v0_13);
                                                                    boolean v10_13 = com.yunke.helper.script.Script.a;
                                                                    java.util.ArrayList v12_6 = v10_13.n();
                                                                } catch (Exception v0_11) {
                                                                    v17 = v2_7;
                                                                    v33 = v3_3;
                                                                    v20_0 = v11_0;
                                                                    v11 = 15;
                                                                    long v22 = 1500;
                                                                    v8_0 = v9_0;
                                                                }
                                                                if (v0_34 == null) {
                                                                    v15_7 = 0;
                                                                } else {
                                                                    v15_7 = 1;
                                                                }
                                                                Exception v19_1 = v0_34;
                                                                Exception v0_40;
                                                                Exception v0_36 = new StringBuilder();
                                                                v0_36.append("查找问大家结果：twView1=");
                                                                v0_36.append(v15_7);
                                                                v0_36.append(v2_7);
                                                                v0_36.append(v13_0);
                                                                v0_36.append(v3_3);
                                                                com.yunke.util.j.a(v12_6, v0_36.toString());
                                                                Exception v0_39 = com.yunke.helper.accessibility.n.T("问答讨论");
                                                                try {
                                                                    if ((v0_39 == null) || (!v0_39.isVisibleToUser())) {
                                                                        v0_40 = 0;
                                                                    } else {
                                                                        v0_40 = com.yunke.rpa.api.By.a.y(v0_39);
                                                                        String v1_4 = v10_13.n();
                                                                        java.util.ArrayList v12_8 = new StringBuilder();
                                                                        v12_8.append("查找问答讨论结果：wdView=");
                                                                        v12_8.append(v0_40);
                                                                        v12_8.append(v2_7);
                                                                        v12_8.append(v13_0);
                                                                        v12_8.append(v3_3);
                                                                        com.yunke.util.j.a(v1_4, v12_8.toString());
                                                                    }
                                                                } catch (Exception v0_11) {
                                                                    v17 = v2_7;
                                                                    v33 = v3_3;
                                                                    v8_0 = v9_0;
                                                                }
                                                                if (((v8_0 != 0) && (v19_1 != null)) || (v0_40 != null)) {
                                                                    try {
                                                                        int v20_1 = v0_40;
                                                                        v17 = v2_7;
                                                                        try {
                                                                            Exception v0_46 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(((com.blankj.utilcode.util.g1.d() / 3) * 2), v6_0, com.blankj.utilcode.util.g1.d(), v14_0).m(v11_0).n0("查看全部").w0(1), 0, 1, 0);
                                                                            try {
                                                                                if ((v0_46 != null) && (!v0_46.isEmpty())) {
                                                                                    int v2_11 = v10_13.n();
                                                                                    int v8_4 = v0_46.size();
                                                                                    java.util.ArrayList v12_12 = new StringBuilder();
                                                                                    v12_12.append("allView==");
                                                                                    v12_12.append(v8_4);
                                                                                    com.yunke.util.j.a(v2_11, v12_12.toString());
                                                                                    if (v19_1 == null) {
                                                                                        if (v20_1 != 0) {
                                                                                            v19_1 = v20_1;
                                                                                        } else {
                                                                                            try {
                                                                                                com.yunke.util.j.a(v10_13.n(), "定位查看全部失败：问大家与问答讨论锚点均为空");
                                                                                                return "问大家锚点为空，未定位到查看全部";
                                                                                            } catch (Exception v0_11) {
                                                                                                v33 = v3_3;
                                                                                                v8_0 = v9_0;
                                                                                                v20_0 = v11_0;
                                                                                                v11 = 15;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    int v2_12 = v19_1.l();
                                                                                    int v8_6 = v2_12.centerY();
                                                                                    boolean v10_16 = (kotlin.ranges.RangesKt.coerceAtLeast(v2_12.height(), 1) * 2);
                                                                                    try {
                                                                                        java.util.ArrayList v12_15 = new java.util.ArrayList();
                                                                                        java.util.Iterator v15_14 = v0_46.iterator();
                                                                                        try {
                                                                                            while (v15_14.hasNext()) {
                                                                                                Exception v19_4 = v0_46;
                                                                                                try {
                                                                                                    Exception v0_64 = v15_14.next();
                                                                                                    v33 = v3_3;
                                                                                                    try {
                                                                                                        String v3_18 = ((com.yunke.rpa.uni.UiObject) v0_64).l();
                                                                                                        v20_0 = v11_0;
                                                                                                    } catch (Exception v0_11) {
                                                                                                        v20_0 = v11_0;
                                                                                                        v8_0 = v9_0;
                                                                                                        v11 = 15;
                                                                                                    }
                                                                                                    String v3_20;
                                                                                                    if (v3_18.left <= v2_12.right) {
                                                                                                        v3_20 = 0;
                                                                                                    } else {
                                                                                                        v3_20 = 1;
                                                                                                    }
                                                                                                    int v11_13;
                                                                                                    if (Math.abs((v3_18.centerY() - v8_6)) > v10_16) {
                                                                                                        v11_13 = 0;
                                                                                                    } else {
                                                                                                        v11_13 = 1;
                                                                                                    }
                                                                                                    if ((v3_20 != null) && (v11_13 != 0)) {
                                                                                                        v12_15.add(v0_64);
                                                                                                    }
                                                                                                    v0_46 = v19_4;
                                                                                                    v11_0 = v20_0;
                                                                                                    v3_3 = v33;
                                                                                                } catch (Exception v0_11) {
                                                                                                    v33 = v3_3;
                                                                                                }
                                                                                            }
                                                                                        } catch (Exception v0_11) {
                                                                                        }
                                                                                        Exception v19_3 = v0_46;
                                                                                        v33 = v3_3;
                                                                                        v20_0 = v11_0;
                                                                                        try {
                                                                                            int v2_14;
                                                                                            Exception v0_47 = v12_15.iterator();
                                                                                        } catch (Exception v0_11) {
                                                                                        }
                                                                                        if (v0_47.hasNext()) {
                                                                                            v2_14 = v0_47.next();
                                                                                            if (v0_47.hasNext()) {
                                                                                                String v3_10 = Math.abs((((com.yunke.rpa.uni.UiObject) v2_14).l().centerY() - v8_6));
                                                                                                do {
                                                                                                    boolean v10_17 = v0_47.next();
                                                                                                    int v11_6 = Math.abs((((com.yunke.rpa.uni.UiObject) v10_17).l().centerY() - v8_6));
                                                                                                    if (v3_10 > v11_6) {
                                                                                                        v2_14 = v10_17;
                                                                                                        v3_10 = v11_6;
                                                                                                    }
                                                                                                } while(v0_47.hasNext());
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                            v2_14 = 0;
                                                                                        }
                                                                                        try {
                                                                                            com.yunke.rpa.uni.UiObject v27_1 = ((com.yunke.rpa.uni.UiObject) v2_14);
                                                                                        } catch (Exception v0_11) {
                                                                                            v25 = 2000;
                                                                                        }
                                                                                        if (v27_1 != null) {
                                                                                            Exception v0_49 = com.yunke.helper.script.Script.a.n();
                                                                                            String v1_7 = v27_1.l().centerY();
                                                                                            int v2_16 = new StringBuilder();
                                                                                            v2_16.append("选中问大家同行右侧的查看全部，askCenterY=");
                                                                                            v2_16.append(v8_6);
                                                                                            v2_16.append(" targetCenterY=");
                                                                                            v2_16.append(v1_7);
                                                                                            com.yunke.util.j.a(v0_49, v2_16.toString());
                                                                                            v9_0.a = v7_2;
                                                                                            v9_0.b = 0;
                                                                                            v9_0.c = v6_0;
                                                                                            v9_0.d = v14_0;
                                                                                            v9_0.e = v13_0;
                                                                                            v9_0.f = v5_0;
                                                                                            v9_0.i = 14;
                                                                                            int v30 = v9_0;
                                                                                            try {
                                                                                                if (com.yunke.rpa.uni.UiObject.B(v27_1, 0, 0, v30, 2, 0) != v4_3) {
                                                                                                    v8_0 = v9_0;
                                                                                                    try {
                                                                                                        v8_0.a = v7_2;
                                                                                                        v8_0.c = v6_0;
                                                                                                        v8_0.d = v14_0;
                                                                                                        v8_0.e = v13_0;
                                                                                                        v8_0.f = v5_0;
                                                                                                        try {
                                                                                                            v8_0.i = 15;
                                                                                                            try {
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v8_0) != v4_3) {
                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了查看全部");
                                                                                                                    return 0;
                                                                                                                } else {
                                                                                                                }
                                                                                                            } catch (Exception v0_11) {
                                                                                                            }
                                                                                                        } catch (Exception v0_11) {
                                                                                                        }
                                                                                                    } catch (Exception v0_11) {
                                                                                                    }
                                                                                                } else {
                                                                                                }
                                                                                            } catch (Exception v0_11) {
                                                                                                v9_0 = v30;
                                                                                            }
                                                                                        } else {
                                                                                            Exception v0_55 = com.yunke.helper.script.Script.a;
                                                                                            int v2_17 = v0_55.n();
                                                                                            String v3_14 = v19_3.size();
                                                                                            boolean v10_21 = new StringBuilder();
                                                                                            v10_21.append("同行查看全部不在安全带内，忽略并滑动：askCenterY=");
                                                                                            v10_21.append(v8_6);
                                                                                            v10_21.append(" allView==");
                                                                                            v10_21.append(v3_14);
                                                                                            com.yunke.util.j.a(v2_17, v10_21.toString());
                                                                                            v13_0++;
                                                                                            if (v13_0 < v5_0) {
                                                                                                v9_0.a = v7_2;
                                                                                                v9_0.b = 0;
                                                                                                v9_0.c = v6_0;
                                                                                                v9_0.d = v14_0;
                                                                                                v9_0.e = v13_0;
                                                                                                v9_0.f = v5_0;
                                                                                                v9_0.i = 12;
                                                                                                if (v7_2.I(v9_0) != v4_3) {
                                                                                                    v8_0 = v9_0;
                                                                                                    try {
                                                                                                        v8_0.a = v7_2;
                                                                                                        v8_0.c = v6_0;
                                                                                                        v8_0.d = v14_0;
                                                                                                        v8_0.e = v13_0;
                                                                                                        v8_0.f = v5_0;
                                                                                                        v8_0.i = 13;
                                                                                                    } catch (Exception v0_11) {
                                                                                                    }
                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v8_0) != v4_3) {
                                                                                                        v11 = 15;
                                                                                                        int v24 = 1;
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                }
                                                                                            } else {
                                                                                                Exception v0_60 = v0_55.n();
                                                                                                int v2_19 = new StringBuilder();
                                                                                                v2_19.append("同行查看全部超过");
                                                                                                v2_19.append(v5_0);
                                                                                                v2_19.append("次仍未进入安全带，退出");
                                                                                                com.yunke.util.j.a(v0_60, v2_19.toString());
                                                                                                Exception v0_62 = new StringBuilder();
                                                                                                v0_62.append("滑动");
                                                                                                v0_62.append(v5_0);
                                                                                                v0_62.append("次同行查看全部仍未进入安全带");
                                                                                                return v0_62.toString();
                                                                                            }
                                                                                        }
                                                                                    } catch (Exception v0_11) {
                                                                                        v33 = v3_3;
                                                                                        v20_0 = v11_0;
                                                                                    }
                                                                                } else {
                                                                                    v33 = v3_3;
                                                                                    v20_0 = v11_0;
                                                                                    v11_0 = 15;
                                                                                    v25 = 2000;
                                                                                    try {
                                                                                        com.yunke.util.j.a(v10_13.n(), "没有找到查看全部，继续滑动");
                                                                                        v13_0++;
                                                                                    } catch (Exception v0_11) {
                                                                                    }
                                                                                    if (v13_0 < v5_0) {
                                                                                        v9_0.a = v7_2;
                                                                                        try {
                                                                                            v9_0.b = 0;
                                                                                            v9_0.c = v6_0;
                                                                                            v9_0.d = v14_0;
                                                                                            v9_0.e = v13_0;
                                                                                            v9_0.f = v5_0;
                                                                                            v9_0.i = 10;
                                                                                        } catch (Exception v0_11) {
                                                                                        }
                                                                                        if (v7_2.I(v9_0) != v4_3) {
                                                                                            v8_0 = v9_0;
                                                                                            try {
                                                                                                v8_0.a = v7_2;
                                                                                                v8_0.c = v6_0;
                                                                                                v8_0.d = v14_0;
                                                                                                v8_0.e = v13_0;
                                                                                                v8_0.f = v5_0;
                                                                                                v8_0.i = 11;
                                                                                                try {
                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v8_0) != v4_3) {
                                                                                                        v24 = 1;
                                                                                                    } else {
                                                                                                    }
                                                                                                } catch (Exception v0_11) {
                                                                                                }
                                                                                            } catch (Exception v0_11) {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        try {
                                                                                            Exception v0_72 = v10_13.n();
                                                                                            String v1_15 = new StringBuilder();
                                                                                            v1_15.append("查找查看全部超过");
                                                                                            v1_15.append(v5_0);
                                                                                            v1_15.append("次，退出");
                                                                                            com.yunke.util.j.a(v0_72, v1_15.toString());
                                                                                            return "找到提问区域但未找到查看全部按钮";
                                                                                        } catch (Exception v0_11) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Exception v0_11) {
                                                                                v33 = v3_3;
                                                                                v20_0 = v11_0;
                                                                                v21 = 2;
                                                                            }
                                                                            v8_0 = v9_0;
                                                                        } catch (Exception v0_11) {
                                                                            v33 = v3_3;
                                                                            v20_0 = v11_0;
                                                                        }
                                                                    } catch (Exception v0_11) {
                                                                        v17 = 0;
                                                                        v33 = v3_3;
                                                                        v20_0 = v11_0;
                                                                    }
                                                                } else {
                                                                    v13_0++;
                                                                    if (v13_0 < v5_0) {
                                                                        Exception v0_74 = v10_13.n();
                                                                        String v1_18 = new StringBuilder();
                                                                        v1_18.append("未找到提问/问大家，准备滑动，第");
                                                                        v1_18.append(v13_0);
                                                                        v1_18.append(v3_3);
                                                                        com.yunke.util.j.a(v0_74, v1_18.toString());
                                                                        v9_0.a = v7_2;
                                                                        v9_0.b = 0;
                                                                        v9_0.c = v6_0;
                                                                        v9_0.d = v14_0;
                                                                        v9_0.e = v13_0;
                                                                        v9_0.f = v5_0;
                                                                        v9_0.i = 8;
                                                                        if (v7_2.I(v9_0) != v4_3) {
                                                                            v8_0 = v9_0;
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动完成，准备delay 1500ms");
                                                                            v8_0.a = v7_2;
                                                                            v8_0.c = v6_0;
                                                                            v8_0.d = v14_0;
                                                                            v8_0.e = v13_0;
                                                                            v8_0.f = v5_0;
                                                                            v8_0.i = 9;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v8_0) != v4_3) {
                                                                                Exception v0_82 = com.yunke.helper.script.Script.a.n();
                                                                                String v1_22 = new StringBuilder();
                                                                                v1_22.append("delay完成，第");
                                                                                v1_22.append(v13_0);
                                                                                v1_22.append("次，继续循环");
                                                                                com.yunke.util.j.a(v0_82, v1_22.toString());
                                                                                v17 = v2_7;
                                                                                v33 = v3_3;
                                                                                v20_0 = v11_0;
                                                                                v11 = 15;
                                                                                v21 = 2;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        Exception v0_83 = v10_13.n();
                                                                        int v8_10 = new StringBuilder();
                                                                        v8_10.append("查找提问超过");
                                                                        v8_10.append(v5_0);
                                                                        v8_10.append("次，退出");
                                                                        com.yunke.util.j.a(v0_83, v8_10.toString());
                                                                        Exception v0_85 = new StringBuilder();
                                                                        v0_85.append("滑动");
                                                                        v0_85.append(v5_0);
                                                                        v0_85.append("次仍未找到提问区域");
                                                                        return v0_85.toString();
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    int v2_2 = com.yunke.helper.script.Script.a.n();
                                                    String v3_1 = new StringBuilder();
                                                    v3_1.append("问答区安全带异常：评价Tab=");
                                                    v3_1.append(v5_20);
                                                    v3_1.append(" 写评价=");
                                                    v3_1.append(v0_23);
                                                    com.yunke.util.j.a(v2_2, v3_1.toString());
                                                    return "问答区安全带异常";
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到写评价，无法确定问答区安全带");
                                                return "没找到写评价";
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击评价后没找到评价Tab，无法确定问答区安全带");
                                        return v0_12;
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到评价Tab，无法确定问答区安全带");
                            return "没找到评价Tab";
                        }
                    } else {
                    }
                case 1:
                    Object v5_8 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v15_2 = v5_8;
                    break;
                case 2:
                    v5_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v0_12 = "没找到评价Tab";
                    v12_0 = 1500;
                    break;
                case 3:
                    v5_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v0_12 = "没找到评价Tab";
                    break;
                case 4:
                    v5_3 = ((com.yunke.rpa.uni.UiObject) v8_0.b);
                    v6_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    break;
                case 5:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    break;
                case 6:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    break;
                case 7:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    Object v7_5 = ((com.yunke.rpa.uni.UiObject) v8_0.b);
                    java.util.Iterator v15_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_13);
                        v9_0 = v8_0;
                        v8_0 = v7_5;
                        v7_2 = v15_1;
                    } catch (Exception v0_11) {
                        v17 = "，第";
                        v33 = "次";
                        v20_0 = "android.widget.TextView";
                        v7_2 = v15_1;
                        v11 = 15;
                        v21 = 2;
                    }
                    break;
                case 8:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    break;
                case 9:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    break;
                case 10:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v17 = "，第";
                    v33 = "次";
                    v20_0 = "android.widget.TextView";
                    v2_7 = 0;
                    v11_0 = 15;
                    v21 = 2;
                    break;
                case 11:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v17 = "，第";
                    v33 = "次";
                    v20_0 = "android.widget.TextView";
                    v2_7 = 0;
                    v11_0 = 15;
                    v21 = 2;
                    break;
                case 12:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v17 = "，第";
                    v33 = "次";
                    v20_0 = "android.widget.TextView";
                    v21 = 2;
                    break;
                case 13:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v17 = "，第";
                    v33 = "次";
                    v20_0 = "android.widget.TextView";
                    v21 = 2;
                    break;
                case 14:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v17 = "，第";
                    v33 = "次";
                    v20_0 = "android.widget.TextView";
                    v21 = 2;
                    break;
                case 15:
                    v5_0 = v8_0.f;
                    v13_0 = v8_0.e;
                    v14_0 = v8_0.d;
                    v6_0 = v8_0.c;
                    v7_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_13);
                    v33 = "次";
                    int v20 = "android.widget.TextView";
                    v11_0 = 15;
                    v21 = 2;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了查看全部");
                    return 0;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Exception v0_11) {
            v17 = v2_7;
            v33 = v3_3;
            v20_0 = v11_0;
        } catch (Exception v0_11) {
            v17 = v2_7;
            v33 = v3_3;
        }
        return v4_3;
    }

    public final Object h(String p45, String p46, int p47, String p48, kotlin.coroutines.Continuation p49)
    {
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$d v8_0;
        java.util.List v1_0 = p45;
        String v2_20 = p46;
        java.util.List v3_14 = p47;
        if (!(p49 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$d)) {
            v8_0 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$d(this, p49);
        } else {
            v8_0 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$d) p49);
            int v9_28 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$d) p49).o;
            if ((v9_28 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$d) p49).o = (v9_28 - -2147483648);
            }
        }
        java.util.List v4_7;
        String v0_2;
        String v10_4;
        String v12_2;
        java.util.List v1_5;
        java.util.List v6_23;
        String v0_3;
        String v12_3;
        java.util.List v1_6;
        String v0_4;
        String v10_6;
        int v41_0;
        String v7_24;
        String v7_6;
        java.util.List v1_8;
        String v0_1;
        int v9_17;
        java.util.List v6_9;
        int v41_2;
        StringBuilder v15_0;
        int v23_3;
        String v2_6;
        int v9_0;
        Object v14_0;
        int v41_3;
        String v12_7;
        int v29;
        Object v24_2;
        String v0_8;
        int v9_1;
        int v9_21;
        java.util.List v4_6;
        int v11_0;
        String v7_14;
        java.util.List v4_0;
        java.util.List v13_5;
        java.util.List v4_19;
        java.util.List v3_0;
        String v10_16;
        int v5_6;
        java.util.List v1_1;
        int v32_0;
        int v20_0;
        int v5_25;
        java.util.List v1_2;
        java.util.List v6_1;
        String v7_0;
        StringBuilder v30;
        java.util.List v6_2;
        java.util.List v1_57;
        java.util.List v4_5;
        java.util.List v1_4;
        java.util.List v6_3;
        String v12_0;
        String v10_2;
        String v7_2;
        java.util.List v3_5;
        String v2_0;
        String v10_3;
        boolean v31;
        java.util.List v4_9 = v8_0.m;
        int v9_20 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11_9 = "已完成所有任务，viewedQesItemSet.size=";
        Object v14_18 = "点赞";
        StringBuilder v15_16 = "android.widget.TextView";
        int v5_32 = ", number=";
        java.util.List v13_13 = "滚动失败，结束遍历";
        switch (v8_0.o) {
            case 0:
                v20_0 = 0;
                kotlin.ResultKt.throwOnFailure(v4_9);
                java.util.List v4_21 = com.yunke.helper.script.Script.a.n();
                java.util.List v6_25 = new StringBuilder();
                v6_25.append("chooseToQesBase 开始，replyMsg=");
                v6_25.append(p45);
                v6_25.append(", likeMsg=");
                v6_25.append(p46);
                v6_25.append(", number=");
                v6_25.append(p47);
                com.yunke.util.j.a(v4_21, v6_25.toString());
                v8_0.a = this;
                v8_0.b = p45;
                v8_0.c = p46;
                v4_19 = p48;
                v8_0.d = p48;
                v8_0.i = p47;
                v8_0.o = 1;
                v6_23 = this.g(v8_0);
                if (v6_23 != v9_20) {
                    v7_14 = this;
                    java.util.List v6_28 = ((String) v6_23);
                    if (v6_28 == null) {
                        v8_0.a = v7_14;
                        v8_0.b = v1_0;
                        v8_0.c = v2_20;
                        v8_0.d = v4_19;
                        v8_0.i = v3_14;
                        v8_0.o = 2;
                        if (v7_14.N(2000, v8_0) != v9_20) {
                            v1_4 = v3_14;
                            v6_1 = v1_0;
                            v3_5 = v2_20;
                            v2_6 = v4_19;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "chooseToQes 成功");
                            String v0_33 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.b;
                            if (v0_33.size() < v1_4) {
                                v8_0.a = v7_14;
                                v8_0.b = v6_1;
                                v8_0.c = v3_5;
                                v8_0.d = v2_6;
                                String v0_34 = v20_0;
                                v8_0.e = v0_34;
                                v8_0.f = v0_34;
                                v8_0.g = v0_34;
                                v8_0.i = v1_4;
                                v8_0.o = 3;
                                if (v7_14.N(1500, v8_0) != v9_20) {
                                    v1_57 = v1_4;
                                    String v0_38 = com.yunke.rpa.api.By.a;
                                    Object v45_10 = v1_57;
                                    java.util.List v4_28 = com.yunke.rpa.uni.BySelector.G(v0_38.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
                                    if ((v4_28 == null) || (v4_28.isEmpty())) {
                                        v4_28 = com.yunke.rpa.uni.BySelector.G(v0_38.q("android.support.v7.widget.RecyclerView").w0(1), 0, 1, 0);
                                    }
                                    String v0_41 = "没找到列表";
                                    if ((v4_28 != null) && (!v4_28.isEmpty())) {
                                        String v10_22;
                                        String v46_8;
                                        java.util.List v4_30 = v4_28.iterator();
                                        if (v4_30.hasNext()) {
                                            v10_22 = v4_30.next();
                                            if (v4_30.hasNext()) {
                                                String v12_20 = ((com.yunke.rpa.uni.UiObject) v10_22).l().top;
                                                while(true) {
                                                    int v23_10 = v4_30.next();
                                                    v46_8 = v0_41;
                                                    String v0_43 = ((com.yunke.rpa.uni.UiObject) v23_10).l().top;
                                                    if (v12_20 < v0_43) {
                                                        v12_20 = v0_43;
                                                        v10_22 = v23_10;
                                                    }
                                                    if (!v4_30.hasNext()) {
                                                        break;
                                                    }
                                                    long v17 = 2000;
                                                    int v22 = 1;
                                                    v0_41 = v46_8;
                                                }
                                            } else {
                                                v46_8 = "没找到列表";
                                            }
                                        } else {
                                            v46_8 = "没找到列表";
                                            v10_22 = 0;
                                        }
                                        v10_4 = ((com.yunke.rpa.uni.UiObject) v10_22);
                                        if (v10_4 != null) {
                                            String v0_45 = v10_4.p();
                                            java.util.List v1_64 = com.yunke.helper.script.Script.a.n();
                                            java.util.List v4_32 = new StringBuilder();
                                            v4_32.append("查找：列表共");
                                            v4_32.append(v0_45);
                                            v4_32.append("项，正在遍历");
                                            com.yunke.util.j.a(v1_64, v4_32.toString());
                                            v1_4 = v45_10;
                                            v4_6 = v3_5;
                                            v12_0 = v7_14;
                                            v3_0 = v0_45;
                                            v0_3 = v2_6;
                                            v2_0 = 0;
                                            if (v2_0 >= v3_0) {
                                                v29 = v5_32;
                                                v30 = v11_9;
                                                v32_0 = v14_18;
                                                v31 = v15_16;
                                                v5_25 = 0;
                                                int v16 = 0;
                                                int v21 = 2;
                                                v11_0 = v9_20;
                                                v9_21 = v13_13;
                                                v2_6 = v0_3;
                                                v3_5 = v4_6;
                                                v7_14 = v12_0;
                                            } else {
                                                Object v45_12 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.b;
                                                if (v45_12.size() < v1_4) {
                                                    java.util.List v13_11;
                                                    String v7_13;
                                                    String v7_17 = v10_4.o(v2_0);
                                                    v29 = v5_32;
                                                    if (v7_17 != null) {
                                                        v30 = v11_9;
                                                        if (v7_17.isVisibleToUser()) {
                                                            int v11_13 = v7_17.I(com.yunke.rpa.api.By.a.q(v15_16));
                                                            if ((v11_13 != 0) && (!v11_13.isEmpty())) {
                                                                v31 = v15_16;
                                                                int v11_15 = kotlin.collections.CollectionsKt.drop(kotlin.collections.CollectionsKt.sortedWith(v11_13, new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$chooseToQesBase$$inlined$sortedBy$1()), 1);
                                                                StringBuilder v15_21 = new java.util.ArrayList();
                                                                int v11_4 = v11_15.iterator();
                                                                while (v11_4.hasNext()) {
                                                                    Object v45_3 = v11_4;
                                                                    int v11_3 = ((com.yunke.rpa.uni.UiObject) v11_4.next()).Q0();
                                                                    if (v11_3 != 0) {
                                                                        v15_21.add(v11_3);
                                                                    }
                                                                    v11_4 = v45_3;
                                                                }
                                                                int v11_17 = new java.util.ArrayList();
                                                                StringBuilder v15_15 = v15_21.iterator();
                                                                while (v15_15.hasNext()) {
                                                                    Object v45_2 = v15_15;
                                                                    StringBuilder v15_14 = v45_2.next();
                                                                    String v46_1 = v3_0;
                                                                    java.util.List v3_7 = ((String) v15_14);
                                                                    String v47_1 = v7_17;
                                                                    int v42_0 = v9_20;
                                                                    int v41_1 = v13_13;
                                                                    if ((!kotlin.text.StringsKt.isBlank(v3_7)) && (!kotlin.text.StringsKt.contains$default(v3_7, v14_18, 0, 2, 0))) {
                                                                        v11_17.add(v15_14);
                                                                    }
                                                                    v15_15 = v45_2;
                                                                    v3_0 = v46_1;
                                                                    v7_17 = v47_1;
                                                                    v13_13 = v41_1;
                                                                    v9_20 = v42_0;
                                                                }
                                                                String v46_9 = v3_0;
                                                                String v47_4 = v7_17;
                                                                int v42_1 = v9_20;
                                                                v41_3 = v13_13;
                                                                java.util.List v3_25 = kotlin.collections.CollectionsKt.joinToString$default(v11_17, "", 0, 0, 0, 0, 0, 62, 0);
                                                                String v7_45 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.b;
                                                                if (!v7_45.contains(v3_25)) {
                                                                    int v23_15;
                                                                    java.util.List v4_34;
                                                                    int v11_18 = v41_3;
                                                                    int v9_26 = v42_1;
                                                                    v7_45.add(v3_25);
                                                                    int v5_35 = com.yunke.helper.script.Script.a.n();
                                                                    String v7_46 = v7_45.size();
                                                                    java.util.List v13_16 = new StringBuilder();
                                                                    v13_16.append("已记录查看条目，当前记录数=");
                                                                    v13_16.append(v7_46);
                                                                    com.yunke.util.j.a(v5_35, v13_16.toString());
                                                                    if (v6_1 == null) {
                                                                        v13_11 = v6_1;
                                                                        v23_15 = v4_6;
                                                                        v32_0 = v14_18;
                                                                        v4_34 = 0;
                                                                    } else {
                                                                        int v23_14 = v6_1;
                                                                        java.util.List v6_33 = kotlin.text.StringsKt.split$default(v23_14, new String[] {",", "，"}), 0, 0, 6, 0);
                                                                        v13_11 = v23_14;
                                                                        if (v6_33 == null) {
                                                                        } else {
                                                                            v23_15 = v4_6;
                                                                            v32_0 = v14_18;
                                                                            StringBuilder v15_24 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_33, 10));
                                                                            java.util.List v4_36 = v6_33.iterator();
                                                                            while (v4_36.hasNext()) {
                                                                                v15_24.add(kotlin.text.StringsKt.trim(((String) v4_36.next())).toString());
                                                                            }
                                                                            v4_34 = new java.util.ArrayList();
                                                                            java.util.List v6_35 = v15_24.iterator();
                                                                            while (v6_35.hasNext()) {
                                                                                Object v14_17 = v6_35.next();
                                                                                if (!kotlin.text.StringsKt.isBlank(((String) v14_17))) {
                                                                                    v4_34.add(v14_17);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (v4_34 == null) {
                                                                        v4_34 = kotlin.collections.CollectionsKt.emptyList();
                                                                    }
                                                                    int v5_38;
                                                                    if (v23_15 == 0) {
                                                                        v6_9 = v23_15;
                                                                        v5_38 = 0;
                                                                    } else {
                                                                        int v5_37 = kotlin.text.StringsKt.split$default(v23_15, new String[] {",", "，"}), 0, 0, 6, 0);
                                                                        v6_9 = v23_15;
                                                                        if (v5_37 == 0) {
                                                                        } else {
                                                                            String v7_50 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_37, 10));
                                                                            int v5_39 = v5_37.iterator();
                                                                            while (v5_39.hasNext()) {
                                                                                v7_50.add(kotlin.text.StringsKt.trim(((String) v5_39.next())).toString());
                                                                            }
                                                                            v5_38 = new java.util.ArrayList();
                                                                            String v7_51 = v7_50.iterator();
                                                                            while (v7_51.hasNext()) {
                                                                                Object v14_12 = v7_51.next();
                                                                                if (!kotlin.text.StringsKt.isBlank(((String) v14_12))) {
                                                                                    v5_38.add(v14_12);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (v5_38 == 0) {
                                                                        v5_38 = kotlin.collections.CollectionsKt.emptyList();
                                                                    }
                                                                    if ((!v4_34.isEmpty()) && ((v0_3 != null) && (!kotlin.text.StringsKt.isBlank(v0_3)))) {
                                                                        String v7_54 = 1;
                                                                    } else {
                                                                        v7_54 = 0;
                                                                    }
                                                                    int v42_2;
                                                                    Object v45_13;
                                                                    Object v24_9;
                                                                    Object v14_24 = v5_38.isEmpty();
                                                                    StringBuilder v15_26 = (v14_24 ^ 1);
                                                                    if ((v7_54 != null) && ((v4_34 == null) || (!v4_34.isEmpty()))) {
                                                                        int v23_17 = v4_34.iterator();
                                                                        while (v23_17.hasNext()) {
                                                                            v45_13 = v14_24;
                                                                            v42_2 = v9_26;
                                                                            v24_9 = v10_4;
                                                                            v41_3 = v11_18;
                                                                            if (!kotlin.text.StringsKt.contains$default(v3_25, ((String) v23_17.next()), 0, 2, 0)) {
                                                                                v14_24 = v45_13;
                                                                                v10_4 = v24_9;
                                                                                v11_18 = v41_3;
                                                                                v9_26 = v42_2;
                                                                            } else {
                                                                                v9_1 = 1;
                                                                            }
                                                                        }
                                                                        v42_2 = v9_26;
                                                                        v24_9 = v10_4;
                                                                        v41_3 = v11_18;
                                                                        v45_13 = v14_24;
                                                                        v9_1 = 0;
                                                                    }
                                                                    if ((v45_13 == null) && ((v5_38 == 0) || (!v5_38.isEmpty()))) {
                                                                        String v10_27 = v5_38.iterator();
                                                                        while (v10_27.hasNext()) {
                                                                            int v23_18 = v1_4;
                                                                            if (!kotlin.text.StringsKt.contains$default(v3_25, ((String) v10_27.next()), 0, 2, 0)) {
                                                                                v1_4 = v23_18;
                                                                            } else {
                                                                                java.util.List v1_67 = 1;
                                                                            }
                                                                        }
                                                                        v23_18 = v1_4;
                                                                        v1_67 = 0;
                                                                    }
                                                                    String v10_29 = com.yunke.helper.script.Script.a;
                                                                    int v11_24 = v10_29.n();
                                                                    Object v14_30 = new StringBuilder();
                                                                    Object v45_16 = v10_29;
                                                                    v14_30.append("模糊匹配：filteredText=");
                                                                    v14_30.append(v3_25);
                                                                    v14_30.append(", replyMsgList=");
                                                                    v14_30.append(v4_34);
                                                                    v14_30.append(", likeMsgList=");
                                                                    v14_30.append(v5_38);
                                                                    v14_30.append(", canReply=");
                                                                    v14_30.append(v7_54);
                                                                    v14_30.append(", canLike=");
                                                                    v14_30.append(v15_26);
                                                                    v14_30.append(", isReplyMatch=");
                                                                    v14_30.append(v9_1);
                                                                    v14_30.append(", isLikeMatch=");
                                                                    v14_30.append(v1_67);
                                                                    com.yunke.util.j.a(v11_24, v14_30.toString());
                                                                    if ((v9_1 == 0) && (v1_67 == null)) {
                                                                        java.util.List v1_69 = v45_16.n();
                                                                        java.util.List v3_33 = new StringBuilder();
                                                                        v3_33.append("未命中回复或点赞，index=");
                                                                        v3_33.append(v2_0);
                                                                        com.yunke.util.j.a(v1_69, v3_33.toString());
                                                                        if (v2_0 != (v46_9 - 1)) {
                                                                            v7_13 = v23_18;
                                                                            v10_4 = v24_9;
                                                                            v11_0 = v42_2;
                                                                            v3_0 = v46_9;
                                                                            v9_17 = v41_3;
                                                                            Object v14 = 10;
                                                                            v17 = 2000;
                                                                        } else {
                                                                            v8_0.a = v12_0;
                                                                            v8_0.b = v13_11;
                                                                            v8_0.c = v6_9;
                                                                            v8_0.d = v0_3;
                                                                            v8_0.e = 0;
                                                                            v8_0.f = 0;
                                                                            v8_0.g = 0;
                                                                            String v7_57 = v23_18;
                                                                            v8_0.i = v7_57;
                                                                            v8_0.o = 17;
                                                                            v4_9 = v12_0.G(v24_9, v8_0);
                                                                            v11_0 = v42_2;
                                                                            if (v4_9 != v11_0) {
                                                                                v2_6 = v0_3;
                                                                                v3_5 = v6_9;
                                                                                v1_4 = v7_57;
                                                                                v10_16 = v13_11;
                                                                                if (((Boolean) v4_9).booleanValue()) {
                                                                                    v6_1 = v10_16;
                                                                                    v7_14 = v12_0;
                                                                                    v9_21 = v41_3;
                                                                                    v5_25 = 0;
                                                                                    v16 = 0;
                                                                                    v21 = 2;
                                                                                } else {
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v41_3);
                                                                                    return "";
                                                                                }
                                                                            } else {
                                                                                return v11_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v7_24 = v23_18;
                                                                        v10_4 = v24_9;
                                                                        Object v14_32 = v41_3;
                                                                        v11_0 = v42_2;
                                                                        int v5_42 = v45_16.n();
                                                                        StringBuilder v15_28 = new StringBuilder();
                                                                        v41_0 = v14_32;
                                                                        v15_28.append("命中成功，index=");
                                                                        v15_28.append(v2_0);
                                                                        v15_28.append(", isReplyMatch=");
                                                                        v15_28.append(v9_1);
                                                                        v15_28.append(", isLikeMatch=");
                                                                        v15_28.append(v1_67);
                                                                        com.yunke.util.j.a(v5_42, v15_28.toString());
                                                                        if (v1_67 == null) {
                                                                            v3_0 = v46_9;
                                                                            v7_0 = v47_4;
                                                                            v1_4 = v7_24;
                                                                            v4_6 = v6_9;
                                                                            v6_1 = v13_11;
                                                                            if ((v9_1 == 0) || (android.text.TextUtils.isEmpty(v0_3))) {
                                                                                v17 = 2000;
                                                                                int v5_22 = com.yunke.helper.script.Script.a.n();
                                                                                String v7_8 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.b.size();
                                                                                int v9_16 = new StringBuilder();
                                                                                v9_16.append("处理item完成，当前已查看数量=");
                                                                                v9_16.append(v7_8);
                                                                                v9_16.append(", 目标数量=");
                                                                                v9_16.append(v1_4);
                                                                                com.yunke.util.j.a(v5_22, v9_16.toString());
                                                                                v9_17 = v41_0;
                                                                                v2_0++;
                                                                                v13_13 = v9_17;
                                                                                v9_20 = v11_0;
                                                                                v5_32 = v29;
                                                                                v11_9 = v30;
                                                                                v15_16 = v31;
                                                                                v14_18 = v32_0;
                                                                            } else {
                                                                                int v34_0 = (v7_0.l().right - ((v7_0.l().right - v7_0.l().left) / 10));
                                                                                int v35_0 = (v7_0.l().top + ((v7_0.l().bottom - v7_0.l().top) / 10));
                                                                                v8_0.a = v12_0;
                                                                                v8_0.b = v6_1;
                                                                                v8_0.c = v4_6;
                                                                                v8_0.d = v0_3;
                                                                                v8_0.e = v10_4;
                                                                                v8_0.f = 0;
                                                                                v8_0.g = 0;
                                                                                v8_0.i = v1_4;
                                                                                v8_0.j = v3_0;
                                                                                v8_0.k = v2_0;
                                                                                v8_0.o = 13;
                                                                                int v38_1 = v8_0;
                                                                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v34_0, v35_0, 0, 0, v38_1, 8, 0) != v11_0) {
                                                                                    v7_2 = v0_3;
                                                                                    v0_8 = v1_4;
                                                                                    v1_8 = v12_0;
                                                                                    v8_0 = v38_1;
                                                                                    v12_2 = v6_1;
                                                                                    v6_2 = v10_4;
                                                                                    v10_6 = v4_6;
                                                                                    v8_0.a = v1_8;
                                                                                    v8_0.b = v12_2;
                                                                                    v8_0.c = v10_6;
                                                                                    v8_0.d = v7_2;
                                                                                    v8_0.e = v6_2;
                                                                                    v8_0.i = v0_8;
                                                                                    v8_0.j = v3_0;
                                                                                    v8_0.k = v2_0;
                                                                                    v8_0.o = 14;
                                                                                    if (v1_8.N(2000, v8_0) != v11_0) {
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
                                                                                        v8_0.a = v1_8;
                                                                                        v8_0.b = v12_2;
                                                                                        v8_0.c = v10_6;
                                                                                        v8_0.d = v7_2;
                                                                                        v8_0.e = v6_2;
                                                                                        v8_0.i = v0_8;
                                                                                        v8_0.j = v3_0;
                                                                                        v8_0.k = v2_0;
                                                                                        v8_0.o = 15;
                                                                                        v9_0 = v1_8.E(v7_2, v8_0);
                                                                                        if (v9_0 != v11_0) {
                                                                                            v10_4 = v6_2;
                                                                                            v6_3 = v10_6;
                                                                                            v12_3 = v7_2;
                                                                                            v7_6 = v12_2;
                                                                                            if (((String) v9_0) == null) {
                                                                                                v1_4 = v0_8;
                                                                                                v0_3 = v12_3;
                                                                                                v12_0 = v1_8;
                                                                                                v4_6 = v6_3;
                                                                                                v6_1 = v7_6;
                                                                                            } else {
                                                                                                v8_0.a = v1_8;
                                                                                                v8_0.b = v7_6;
                                                                                                v8_0.c = v6_3;
                                                                                                v8_0.d = v12_3;
                                                                                                v8_0.e = v10_4;
                                                                                                v8_0.i = v0_8;
                                                                                                v8_0.j = v3_0;
                                                                                                v8_0.k = v2_0;
                                                                                                v8_0.o = 16;
                                                                                                if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.e(v8_0) != v11_0) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                            v8_0.a = v12_0;
                                                                            v8_0.b = v13_11;
                                                                            v8_0.c = v6_9;
                                                                            v8_0.d = v0_3;
                                                                            v8_0.e = v10_4;
                                                                            java.util.List v1_73 = v47_4;
                                                                            v8_0.f = v1_73;
                                                                            v8_0.g = 0;
                                                                            v8_0.i = v7_24;
                                                                            v3_0 = v46_9;
                                                                            v8_0.j = v3_0;
                                                                            v8_0.k = v2_0;
                                                                            v8_0.l = v9_1;
                                                                            v8_0.o = 8;
                                                                            if (v12_0.N(1000, v8_0) != v11_0) {
                                                                                v4_5 = v10_4;
                                                                                v10_3 = v12_0;
                                                                                v12_7 = v0_3;
                                                                                v0_1 = v1_73;
                                                                                v1_1 = v13_11;
                                                                                int v5_0 = com.yunke.rpa.api.By.a;
                                                                                v14_0 = v31;
                                                                                v15_0 = v32_0;
                                                                                int v23_0 = v0_1.N(v5_0.q(v14_0).n0(v15_0));
                                                                                if (v23_0 == 0) {
                                                                                    int v5_2 = v0_1.I(v5_0.q(v14_0));
                                                                                    if (v5_2 == 0) {
                                                                                        v31 = v14_0;
                                                                                        v32_0 = v15_0;
                                                                                        v7_0 = v0_1;
                                                                                        v0_3 = v12_7;
                                                                                        v12_0 = v10_3;
                                                                                        v10_4 = v4_5;
                                                                                        v4_6 = v6_9;
                                                                                        v6_1 = v1_1;
                                                                                        v1_4 = v7_24;
                                                                                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                    } else {
                                                                                        Object v14_4;
                                                                                        v31 = v14_0;
                                                                                        Object v14_1 = new kotlin.jvm.functions.Function1[2];
                                                                                        v14_1[0] = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$e.a;
                                                                                        v14_1[1] = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$f.a;
                                                                                        int v5_4 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.maxWithOrNull(v5_2, kotlin.comparisons.ComparisonsKt.compareBy(v14_1)));
                                                                                        if (v5_4 == 0) {
                                                                                            v14_4 = 0;
                                                                                        } else {
                                                                                            Object v14_3 = v5_4.Q0();
                                                                                            if (v14_3 == null) {
                                                                                            } else {
                                                                                                v14_4 = kotlin.text.StringsKt.trim(v14_3).toString();
                                                                                            }
                                                                                        }
                                                                                        if (v14_4 == null) {
                                                                                            v14_4 = "";
                                                                                        }
                                                                                        if ((v5_4 == 0) || (v14_4.length() <= 0)) {
                                                                                            int v26_0 = v8_0;
                                                                                            v32_0 = v15_0;
                                                                                        } else {
                                                                                            v32_0 = v15_0;
                                                                                            java.util.List v13_3 = 0;
                                                                                            while (v13_3 < v14_4.length()) {
                                                                                                if (Character.isDigit(((char) ((char) v14_4.charAt(v13_3))))) {
                                                                                                    v13_3++;
                                                                                                } else {
                                                                                                    v26_0 = v8_0;
                                                                                                }
                                                                                            }
                                                                                            v8_0.a = v10_3;
                                                                                            v8_0.b = v1_1;
                                                                                            v8_0.c = v6_9;
                                                                                            v8_0.d = v12_7;
                                                                                            v8_0.e = v4_5;
                                                                                            v8_0.f = v0_1;
                                                                                            v8_0.g = v10_3;
                                                                                            v8_0.h = v5_4;
                                                                                            v8_0.i = v7_24;
                                                                                            v8_0.j = v3_0;
                                                                                            v8_0.k = v2_0;
                                                                                            v8_0.l = v9_1;
                                                                                            v8_0.o = 11;
                                                                                            int v23_1 = v5_4;
                                                                                            int v26_1 = v8_0;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v23_1, 0, 0, v26_1, 3, 0) != v11_0) {
                                                                                                v5_6 = v0_1;
                                                                                                v0_2 = v1_1;
                                                                                                v13_5 = v4_5;
                                                                                                v1_2 = v10_3;
                                                                                                v4_0 = v23_1;
                                                                                                v8_0 = v26_1;
                                                                                                v8_0.a = v1_2;
                                                                                                v8_0.b = v0_2;
                                                                                                v8_0.c = v6_9;
                                                                                                v8_0.d = v12_7;
                                                                                                v8_0.e = v13_5;
                                                                                                v8_0.f = v5_6;
                                                                                                v8_0.g = v4_0;
                                                                                                v8_0.h = 0;
                                                                                                v8_0.i = v7_24;
                                                                                                v8_0.j = v3_0;
                                                                                                v8_0.k = v2_0;
                                                                                                v8_0.l = v9_1;
                                                                                                v8_0.o = 12;
                                                                                                if (v10_3.N(1000, v8_0) != v11_0) {
                                                                                                    v10_2 = v5_6;
                                                                                                    int v5_8 = com.yunke.helper.script.Script.a.n();
                                                                                                    java.util.List v4_2 = v4_0.Q0();
                                                                                                    Object v14_10 = new StringBuilder();
                                                                                                    v14_10.append("兜底点赞，点击最下最右数字=");
                                                                                                    v14_10.append(v4_2);
                                                                                                    com.yunke.util.j.a(v5_8, v14_10.toString());
                                                                                                    v1_1 = v0_2;
                                                                                                    v0_1 = v10_2;
                                                                                                    v10_3 = v1_2;
                                                                                                    v4_5 = v13_5;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        v8_0 = v26_0;
                                                                                    }
                                                                                } else {
                                                                                    v8_0.a = v10_3;
                                                                                    v8_0.b = v1_1;
                                                                                    v8_0.c = v6_9;
                                                                                    v8_0.d = v12_7;
                                                                                    v8_0.e = v4_5;
                                                                                    v8_0.f = v0_1;
                                                                                    v8_0.i = v7_24;
                                                                                    v8_0.j = v3_0;
                                                                                    v8_0.k = v2_0;
                                                                                    v8_0.l = v9_1;
                                                                                    v8_0.o = 9;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v23_0, 0, 0, v8_0, 2, 0) != v11_0) {
                                                                                        v4_7 = v0_1;
                                                                                        v0_4 = v1_1;
                                                                                        v1_5 = v10_3;
                                                                                        v10_4 = v4_5;
                                                                                        v8_0.a = v1_5;
                                                                                        v8_0.b = v0_4;
                                                                                        v8_0.c = v6_9;
                                                                                        v8_0.d = v12_7;
                                                                                        v8_0.e = v10_4;
                                                                                        v8_0.f = v4_7;
                                                                                        v8_0.i = v7_24;
                                                                                        v8_0.j = v3_0;
                                                                                        v8_0.k = v2_0;
                                                                                        v8_0.l = v9_1;
                                                                                        v8_0.o = 10;
                                                                                        v24_2 = v0_4;
                                                                                        if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(1000, v8_0) != v11_0) {
                                                                                            v1_6 = v1_5;
                                                                                            v23_3 = v9_1;
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v15_0);
                                                                                            v0_3 = v12_7;
                                                                                            v31 = v14_0;
                                                                                            v32_0 = v15_0;
                                                                                            v9_1 = v23_3;
                                                                                            v12_0 = v1_6;
                                                                                            v1_4 = v7_24;
                                                                                            v7_0 = v4_7;
                                                                                            v4_6 = v6_9;
                                                                                            v6_1 = v24_2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    String v7_12 = com.yunke.helper.script.Script.a.n();
                                                                    int v9_19 = new StringBuilder();
                                                                    v9_19.append("index=");
                                                                    v9_19.append(v2_0);
                                                                    v9_19.append(" 已查看过，跳过：filteredText=");
                                                                    v9_19.append(v3_25);
                                                                    com.yunke.util.j.a(v7_12, v9_19.toString());
                                                                    if (v2_0 != (v46_9 - 1)) {
                                                                        v3_0 = v46_9;
                                                                        v7_13 = v1_4;
                                                                        v13_11 = v6_1;
                                                                        v32_0 = v14_18;
                                                                        v9_17 = v41_3;
                                                                        v11_0 = v42_1;
                                                                        v14 = 10;
                                                                        v17 = 2000;
                                                                        v6_9 = v4_6;
                                                                    } else {
                                                                        v8_0.a = v12_0;
                                                                        v8_0.b = v6_1;
                                                                        v8_0.c = v4_6;
                                                                        v8_0.d = v0_3;
                                                                        v8_0.e = 0;
                                                                        v8_0.f = 0;
                                                                        v8_0.g = 0;
                                                                        v8_0.i = v1_4;
                                                                        v8_0.o = 7;
                                                                        String v2_5 = v12_0.G(v10_4, v8_0);
                                                                        v9_20 = v42_1;
                                                                        if (v2_5 != v9_20) {
                                                                            v3_5 = v4_6;
                                                                            v7_14 = v12_0;
                                                                            v4_9 = v2_5;
                                                                            v2_6 = v0_3;
                                                                            if (((Boolean) v4_9).booleanValue()) {
                                                                                v11_0 = v9_20;
                                                                                v32_0 = v14_18;
                                                                            } else {
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v41_3);
                                                                                return "";
                                                                            }
                                                                        } else {
                                                                            v11_0 = v9_20;
                                                                            return v11_0;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v7_13 = v1_4;
                                                                v11_0 = v9_20;
                                                                v41_2 = v13_13;
                                                                v32_0 = v14_18;
                                                                v31 = v15_16;
                                                                v16 = 0;
                                                                v21 = 2;
                                                                v13_11 = v6_1;
                                                                v6_9 = v4_6;
                                                                java.util.List v1_11 = com.yunke.helper.script.Script.a.n();
                                                                java.util.List v4_12 = new StringBuilder();
                                                                v4_12.append("index=");
                                                                v4_12.append(v2_0);
                                                                v4_12.append(" 没有找到TextView");
                                                                com.yunke.util.j.a(v1_11, v4_12.toString());
                                                                if (v2_0 != (v3_0 - 1)) {
                                                                    v9_17 = v41_2;
                                                                } else {
                                                                    v8_0.a = v12_0;
                                                                    v8_0.b = v13_11;
                                                                    v8_0.c = v6_9;
                                                                    v8_0.d = v0_3;
                                                                    v5_25 = 0;
                                                                    v8_0.e = 0;
                                                                    v8_0.f = 0;
                                                                    v8_0.g = 0;
                                                                    v8_0.i = v7_13;
                                                                    v8_0.o = 6;
                                                                    v4_9 = v12_0.G(v10_4, v8_0);
                                                                    if (v4_9 != v11_0) {
                                                                        v2_6 = v0_3;
                                                                        v3_5 = v6_9;
                                                                        v1_4 = v7_13;
                                                                        v7_14 = v12_0;
                                                                        v6_1 = v13_11;
                                                                        if (((Boolean) v4_9).booleanValue()) {
                                                                            v9_21 = v41_2;
                                                                        } else {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v41_2);
                                                                            return "";
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            String v7_19 = com.yunke.helper.script.Script.a.n();
                                                            int v11_6 = new StringBuilder();
                                                            v11_6.append("index=");
                                                            v11_6.append(v2_0);
                                                            v11_6.append(" 不可见，跳过");
                                                            com.yunke.util.j.a(v7_19, v11_6.toString());
                                                            if (v2_0 != (v3_0 - 1)) {
                                                                v7_13 = v1_4;
                                                                v11_0 = v9_20;
                                                                v9_17 = v13_13;
                                                                v32_0 = v14_18;
                                                                v31 = v15_16;
                                                                v14 = 10;
                                                                v17 = 2000;
                                                                v13_11 = v6_1;
                                                            } else {
                                                                v8_0.a = v12_0;
                                                                v8_0.b = v6_1;
                                                                v8_0.c = v4_6;
                                                                v8_0.d = v0_3;
                                                                v8_0.e = 0;
                                                                v8_0.f = 0;
                                                                v8_0.g = 0;
                                                                v8_0.i = v1_4;
                                                                v8_0.o = 5;
                                                                String v2_9 = v12_0.G(v10_4, v8_0);
                                                                if (v2_9 != v9_20) {
                                                                    v3_5 = v4_6;
                                                                    v7_14 = v12_0;
                                                                    v4_9 = v2_9;
                                                                    v2_6 = v0_3;
                                                                    if (((Boolean) v4_9).booleanValue()) {
                                                                        v11_0 = v9_20;
                                                                        v9_21 = v13_13;
                                                                        v32_0 = v14_18;
                                                                        v31 = v15_16;
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v13_13);
                                                                        return "";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String v7_21 = com.yunke.helper.script.Script.a.n();
                                                        v30 = v11_9;
                                                        int v11_8 = new StringBuilder();
                                                        v11_8.append("index=");
                                                        v11_8.append(v2_0);
                                                        v11_8.append(" itemAllView为空");
                                                        com.yunke.util.j.a(v7_21, v11_8.toString());
                                                        if (v2_0 != (v3_0 - 1)) {
                                                        } else {
                                                            v8_0.a = v12_0;
                                                            v8_0.b = v6_1;
                                                            v8_0.c = v4_6;
                                                            v8_0.d = v0_3;
                                                            v8_0.e = 0;
                                                            v8_0.f = 0;
                                                            v8_0.g = 0;
                                                            v8_0.i = v1_4;
                                                            v8_0.o = 4;
                                                            String v2_12 = v12_0.G(v10_4, v8_0);
                                                            if (v2_12 != v9_20) {
                                                                v3_5 = v4_6;
                                                                v7_14 = v12_0;
                                                                v4_9 = v2_12;
                                                                v2_6 = v0_3;
                                                                if (((Boolean) v4_9).booleanValue()) {
                                                                } else {
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v13_13);
                                                                    return "";
                                                                }
                                                            }
                                                        }
                                                    }
                                                    v4_6 = v6_9;
                                                    v1_4 = v7_13;
                                                    v6_1 = v13_11;
                                                } else {
                                                    String v0_22 = com.yunke.helper.script.Script.a.n();
                                                    String v2_13 = v45_12.size();
                                                    java.util.List v3_10 = new StringBuilder();
                                                    v3_10.append(v11_9);
                                                    v3_10.append(v2_13);
                                                    v3_10.append(v5_32);
                                                    v3_10.append(v1_4);
                                                    com.yunke.util.j.a(v0_22, v3_10.toString());
                                                    return 0;
                                                }
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找失败：没找到列表");
                                            return v46_8;
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找失败：没找到列表");
                                        return "没找到列表";
                                    }
                                } else {
                                }
                            } else {
                                String v2_15 = com.yunke.helper.script.Script.a.n();
                                String v0_27 = v0_33.size();
                                java.util.List v3_12 = new StringBuilder();
                                v3_12.append(v11_9);
                                v3_12.append(v0_27);
                                v3_12.append(v5_32);
                                v3_12.append(v1_4);
                                com.yunke.util.j.a(v2_15, v3_12.toString());
                                return v20_0;
                            }
                        } else {
                        }
                    } else {
                        java.util.List v1_18 = com.yunke.helper.script.Script.a.n();
                        String v2_17 = new StringBuilder();
                        v2_17.append("chooseToQes 返回：");
                        v2_17.append(v6_28);
                        com.yunke.util.j.a(v1_18, v2_17.toString());
                        return v6_28;
                    }
                } else {
                }
            case 1:
                v20_0 = 0;
                java.util.List v1_58 = v8_0.i;
                String v2_29 = ((String) v8_0.d);
                java.util.List v3_23 = ((String) v8_0.c);
                java.util.List v6_22 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v3_14 = v1_58;
                v1_0 = v6_22;
                v6_23 = v4_9;
                v4_19 = v2_29;
                v2_20 = v3_23;
                break;
            case 2:
                v20_0 = 0;
                v1_4 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v6_1 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                break;
            case 3:
                v1_57 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v6_1 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                break;
            case 4:
                v1_4 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v6_1 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                break;
            case 5:
                v1_4 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v6_1 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                break;
            case 6:
                v1_4 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v6_1 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_2 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v5_25 = 0;
                v16 = 0;
                v21 = 2;
                v11_0 = v9_20;
                break;
            case 7:
                v1_4 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v6_1 = ((String) v8_0.b);
                v7_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_3 = "滚动失败，结束遍历";
                v31 = "android.widget.TextView";
                break;
            case 8:
                v2_0 = v8_0.k;
                v3_0 = v8_0.j;
                java.util.List v6_14 = v8_0.i;
                String v7_32 = ((com.yunke.rpa.uni.UiObject) v8_0.f);
                String v10_14 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                v12_7 = ((String) v8_0.d);
                int v23_9 = v8_0.l;
                Object v45_9 = ((String) v8_0.c);
                String v46_7 = ((String) v8_0.b);
                java.util.List v1_56 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v0_1 = v7_32;
                v4_5 = v10_14;
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v10_3 = v1_56;
                v7_24 = v6_14;
                v11_0 = v9_20;
                v9_1 = v23_9;
                v6_9 = v45_9;
                v1_1 = v46_7;
                break;
            case 9:
                v2_0 = v8_0.k;
                v3_0 = v8_0.j;
                java.util.List v6_13 = v8_0.i;
                String v7_30 = ((com.yunke.rpa.uni.UiObject) v8_0.f);
                v10_4 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                v12_7 = ((String) v8_0.d);
                int v23_8 = v8_0.l;
                Object v45_8 = ((String) v8_0.c);
                String v46_6 = ((String) v8_0.b);
                v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v15_0 = "点赞";
                v14_0 = "android.widget.TextView";
                v0_4 = v46_6;
                v29 = ", number=";
                v4_7 = v7_30;
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v7_24 = v6_13;
                v11_0 = v9_20;
                v9_1 = v23_8;
                v6_9 = v45_8;
                break;
            case 10:
                v2_0 = v8_0.k;
                v3_0 = v8_0.j;
                java.util.List v6_12 = v8_0.i;
                String v7_28 = ((com.yunke.rpa.uni.UiObject) v8_0.f);
                v10_4 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                v12_7 = ((String) v8_0.d);
                v23_3 = v8_0.l;
                Object v45_7 = ((String) v8_0.c);
                String v46_5 = ((String) v8_0.b);
                v1_6 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v15_0 = "点赞";
                v14_0 = "android.widget.TextView";
                v24_2 = v46_5;
                v29 = ", number=";
                v4_7 = v7_28;
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v7_24 = v6_12;
                v11_0 = v9_20;
                v6_9 = v45_7;
                break;
            case 11:
                v2_0 = v8_0.k;
                v3_0 = v8_0.j;
                java.util.List v6_11 = v8_0.i;
                String v7_26 = ((com.yunke.rpa.uni.UiObject) v8_0.h);
                v10_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.g);
                String v12_9 = ((com.yunke.rpa.uni.UiObject) v8_0.f);
                Object v45_6 = v8_0.l;
                String v46_4 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                String v47_3 = ((String) v8_0.d);
                String v48_2 = ((String) v8_0.c);
                int v23_7 = ((String) v8_0.b);
                v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v4_0 = v7_26;
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v5_6 = v12_9;
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v0_2 = v23_7;
                v13_5 = v46_4;
                v12_7 = v47_3;
                v7_24 = v6_11;
                v11_0 = v9_20;
                v9_1 = v45_6;
                v6_9 = v48_2;
                break;
            case 12:
                v2_0 = v8_0.k;
                v3_0 = v8_0.j;
                java.util.List v6_10 = v8_0.i;
                String v7_23 = ((com.yunke.rpa.uni.UiObject) v8_0.g);
                v10_2 = ((com.yunke.rpa.uni.UiObject) v8_0.f);
                String v12_6 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                Object v45_5 = v8_0.l;
                String v46_3 = ((String) v8_0.d);
                String v47_2 = ((String) v8_0.c);
                String v48_1 = ((String) v8_0.b);
                v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v0_2 = v48_1;
                v29 = ", number=";
                v4_0 = v7_23;
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v16 = 0;
                v7_24 = v6_10;
                v11_0 = v9_20;
                v13_5 = v12_6;
                v9_1 = v45_5;
                v12_7 = v46_3;
                v6_9 = v47_2;
                break;
            case 13:
                String v2_2 = v8_0.j;
                java.util.List v3_4 = v8_0.i;
                v6_2 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                v7_2 = ((String) v8_0.d);
                v10_6 = ((String) v8_0.c);
                v12_2 = ((String) v8_0.b);
                Object v45_4 = v8_0.k;
                v1_8 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v0_8 = v3_4;
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v16 = 0;
                v3_0 = v2_2;
                v11_0 = v9_20;
                v2_0 = v45_4;
                break;
            case 14:
                String v2_1 = v8_0.j;
                java.util.List v3_1 = v8_0.i;
                v6_2 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                v7_2 = ((String) v8_0.d);
                v10_6 = ((String) v8_0.c);
                v12_2 = ((String) v8_0.b);
                Object v45_1 = v8_0.k;
                v1_8 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v0_8 = v3_1;
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v16 = 0;
                v3_0 = v2_1;
                v11_0 = v9_20;
                v2_0 = v45_1;
                break;
            case 15:
                String v2_31 = v8_0.j;
                java.util.List v3_26 = v8_0.i;
                java.util.List v6_37 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                String v7_56 = ((String) v8_0.d);
                String v10_25 = ((String) v8_0.c);
                String v12_24 = ((String) v8_0.b);
                Object v45_15 = v8_0.k;
                v1_8 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v10_4 = v6_37;
                v6_3 = v10_25;
                v12_3 = v7_56;
                v7_6 = v12_24;
                v0_8 = v3_26;
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v16 = 0;
                v3_0 = v2_31;
                v11_0 = v9_20;
                v2_0 = v45_15;
                v9_0 = v4_9;
                break;
            case 16:
                String v2_30 = v8_0.j;
                java.util.List v3_24 = v8_0.i;
                v10_4 = ((com.yunke.rpa.uni.UiObject) v8_0.e);
                v12_3 = ((String) v8_0.d);
                v6_3 = ((String) v8_0.c);
                v7_6 = ((String) v8_0.b);
                Object v45_11 = v8_0.k;
                v1_8 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v0_8 = v3_24;
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_0 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v16 = 0;
                v3_0 = v2_30;
                v11_0 = v9_20;
                v2_0 = v45_11;
                break;
            case 17:
                v1_4 = v8_0.i;
                v2_6 = ((String) v8_0.d);
                v3_5 = ((String) v8_0.c);
                v10_16 = ((String) v8_0.b);
                v12_0 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v4_9);
                v29 = ", number=";
                v30 = "已完成所有任务，viewedQesItemSet.size=";
                v41_3 = "滚动失败，结束遍历";
                v32_0 = "点赞";
                v31 = "android.widget.TextView";
                v11_0 = v9_20;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v20_0 = v5_25;
        v13_13 = v9_21;
        v9_20 = v11_0;
        v5_32 = v29;
        v11_9 = v30;
        v15_16 = v31;
        v14_18 = v32_0;
    }

    public final void i()
    {
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.b.clear();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已清除问答项目查看记录");
        return;
    }

    public final Object k(kotlin.coroutines.Continuation p12)
    {
        String v0_7;
        if (!(p12 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$h)) {
            v0_7 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$h(this, p12);
        } else {
            v0_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$h) p12);
            Object v1_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$h) p12).d;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$h) p12).d = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$h v4 = v0_7;
        Object v12_31;
        Object v1_5;
        Object v12_11 = v4.b;
        String v0_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_11);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索框...");
                v4.a = this;
                v4.d = 1;
                v12_11 = this.w(v4);
                if (v12_11 != v0_5) {
                    v1_5 = this;
                    if (((Boolean) v12_11).booleanValue()) {
                        v4.a = 0;
                        v4.d = 2;
                        v12_11 = v1_5.P(v4);
                        if (v12_11 != v0_5) {
                            if (((Boolean) v12_11).booleanValue()) {
                                v4.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_5) {
                                    Object v12_30 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                                    v4.d = 4;
                                    v12_11 = v12_30.l0(1000, v4);
                                    if (v12_11 != v0_5) {
                                        v12_31 = ((com.yunke.rpa.uni.UiObject) v12_11);
                                        if (v12_31 != null) {
                                            Object v1_10 = v12_31;
                                            if (v1_10 != null) {
                                                v4.d = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 2, 0) != v0_5) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索框成功");
                                                    v4.d = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_5) {
                                                        return 0;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索框失败：没找到搜索");
                                                return "没找到搜索";
                                            }
                                        } else {
                                            v4.d = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(3000, v4) != v0_5) {
                                                Object v12_37 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                                                v4.d = 6;
                                                v12_11 = v12_37.l0(1000, v4);
                                                if (v12_11 != v0_5) {
                                                    v12_31 = ((com.yunke.rpa.uni.UiObject) v12_11);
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
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索框失败：没找到首页按钮");
                                return "没找到首页按钮";
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索框失败：没找到首页");
                        return "没找到首页";
                    }
                } else {
                }
            case 1:
                v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v12_11);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_5;
    }

    public final Object l(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$i)) {
            v0_3 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$i(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$i) p11);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$i) p11).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$i) p11).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v9;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_10;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$i v4 = v0_3;
        Object v11_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击收藏...");
            Object v11_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("收藏").w0(1);
            v4.a = this;
            v4.d = 1;
            v11_1 = v11_7.l0(2000, v4);
            if (v11_1 != v0_1) {
                v9 = this;
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_9 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_9 != null) {
                    v4.a = v9;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) != v0_1) {
                        v1_10 = v9;
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "收藏成功：已点击收藏");
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_10.N(4000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return "没找到收藏";
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v9 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_10 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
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

    public final Object m(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$j)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$j(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$j) p18);
            Object v3_18 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$j) p18).d;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$j) p18).d = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$j v6 = v2_1;
        Object v1_28;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v12_0;
        Object v3_14;
        Object v3_5;
        Object v3_1;
        Object v1_5 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击打卡...");
                Object v1_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("打卡").w0(1);
                v6.a = this;
                v6.d = 1;
                v1_5 = v1_27.l0(2000, v6);
                if (v1_5 != v2_2) {
                    v3_14 = this;
                    v1_28 = ((com.yunke.rpa.uni.UiObject) v1_5);
                    if (v1_28 != null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "打卡：点击打卡按钮");
                        Object v3_19 = v1_28;
                        Object v1_1 = v3_14;
                        v6.a = v1_1;
                        v6.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v3_19, 0, 0, v6, 2, 0) != v2_2) {
                            v3_1 = v1_1;
                            v6.a = v3_1;
                            v6.d = 4;
                            if (v3_1.N(5000, v6) != v2_2) {
                                v6.a = v3_1;
                                v6.d = 5;
                                v1_5 = v3_1.R(v6);
                                if (v1_5 != v2_2) {
                                    Object v1_6 = ((String) v1_5);
                                    if (v1_6 != null) {
                                        return v1_6;
                                    } else {
                                        v6.a = v3_1;
                                        v6.d = 6;
                                        if (v3_1.N(2000, v6) != v2_2) {
                                            Object v1_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("知道了").w0(1);
                                            v6.a = v3_1;
                                            v6.d = 7;
                                            v1_5 = v1_12.l0(1000, v6);
                                            if (v1_5 != v2_2) {
                                                v12_0 = v3_1;
                                                Object v3_4 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                if (v3_4 == null) {
                                                    v6.a = 0;
                                                    v6.d = 9;
                                                    if (v12_0.N(1000, v6) != v2_2) {
                                                        return 0;
                                                    } else {
                                                    }
                                                } else {
                                                    v6.a = v12_0;
                                                    v6.d = 8;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6, 2, 0) != v2_2) {
                                                        v3_5 = v12_0;
                                                        v12_0 = v3_5;
                                                    } else {
                                                    }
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
                        } else {
                        }
                    } else {
                        Object v1_32 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("已打卡").w0(1);
                        v6.a = v3_14;
                        v6.d = 2;
                        v1_5 = v1_32.l0(2000, v6);
                        if (v1_5 != v2_2) {
                            v1_28 = ((com.yunke.rpa.uni.UiObject) v1_5);
                            if (v1_28 != null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "打卡：当前已打卡状态，点击已打卡");
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "打卡失败：没找到打卡按钮");
                                return "没找到打卡按钮";
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 2:
                v3_14 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 8:
                v3_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object o(String p22, kotlin.coroutines.Continuation p23)
    {
        StringBuilder v3_1;
        String v1_0 = p22;
        if (!(p23 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$k)) {
            v3_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$k(this, p23);
        } else {
            v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$k) p23);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_13 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$k) p23).f;
            if ((v4_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$k) p23).f = (v4_13 - -2147483648);
            }
        }
        int v5_15;
        Object v2_10;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_4;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v14;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$k v7 = v3_1;
        Object v2_0 = v7.d;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_2 = v7.f;
        int v5_12 = 2;
        com.yunke.rpa.api.By v13_1 = 0;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v2_0);
            Object v2_8 = com.yunke.helper.script.Script.a;
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_7 = v2_8.n();
            int v8_4 = new StringBuilder();
            v8_4.append("查找并点击商家：");
            v8_4.append(p22);
            com.yunke.util.j.a(v4_7, v8_4.toString());
            if ((!android.text.TextUtils.isEmpty(p22)) && (p22 != null)) {
                v2_10 = this.A(p22);
                v7.a = this;
                v7.b = p22;
                v7.c = v2_10;
                v7.f = 1;
                if (this.N(2000, v7) != v3_2) {
                    v14 = this;
                    com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_12 = com.yunke.rpa.api.By.a;
                    int v8_11 = com.yunke.rpa.uni.BySelector.G(v4_12.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
                    if ((v8_11 == 0) || (v8_11.isEmpty())) {
                        v8_11 = com.yunke.rpa.uni.BySelector.G(v4_12.q("android.support.v7.widget.RecyclerView").w0(1), 0, 1, 0);
                    }
                    if ((v8_11 != 0) && (!v8_11.isEmpty())) {
                        boolean v16_0;
                        int v8_13 = v8_11.iterator();
                        if (v8_13.hasNext()) {
                            v16_0 = v8_13.next();
                            if (v8_13.hasNext()) {
                                int v9_1 = ((com.yunke.rpa.uni.UiObject) v16_0).l().bottom;
                                do {
                                    Object v17_3 = v8_13.next();
                                    int v10_1 = ((com.yunke.rpa.uni.UiObject) v17_3).l().bottom;
                                    if (v9_1 < v10_1) {
                                        v9_1 = v10_1;
                                        v16_0 = v17_3;
                                    }
                                } while(v8_13.hasNext());
                            }
                        } else {
                            v16_0 = 0;
                        }
                        int v8_1 = ((com.yunke.rpa.uni.UiObject) v16_0);
                        if (v8_1 != 0) {
                            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_1 = v8_1.p();
                            int v9_3 = com.yunke.helper.script.Script.a.n();
                            int v10_4 = new StringBuilder();
                            v10_4.append("查找商家：列表共");
                            v10_4.append(v4_1);
                            v10_4.append("项，正在遍历");
                            com.yunke.util.j.a(v9_3, v10_4.toString());
                            int v9_5 = v2_10.getBytes(kotlin.text.Charsets.UTF_8);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "this as java.lang.String).getBytes(charset)");
                            int v9_6 = v9_5.length;
                            int v10_7 = 0;
                            while (v10_7 < v4_1) {
                                int v11_3;
                                int v5_10;
                                int v11_2 = v8_1.o(v10_7);
                                if (v11_2 == 0) {
                                    v11_3 = v5_12;
                                    v5_10 = v13_1;
                                } else {
                                    if (v11_2.isVisibleToUser()) {
                                        int v5_1;
                                        if (v9_6 <= 12) {
                                            int v5_0 = com.yunke.rpa.api.By.a;
                                            int v12_3 = v11_2.N(v5_0.R0(v2_10).w0(1));
                                            if (v12_3 != 0) {
                                                v5_1 = v12_3;
                                            } else {
                                                v5_1 = v11_2.N(v5_0.R0(v1_0).w0(1));
                                            }
                                        } else {
                                            com.yunke.rpa.api.By v13_0 = com.yunke.rpa.api.By.a;
                                            v5_1 = v11_2.N(v13_0.V0(v14.O(v2_10, 13)).w0(1));
                                            if (v5_1 == 0) {
                                                v5_1 = v11_2.N(v13_0.V0(v14.O(v1_0, 13)).w0(1));
                                            }
                                        }
                                        if (v5_1 == 0) {
                                            v5_10 = 0;
                                            v11_3 = 2;
                                        } else {
                                            v7.a = v14;
                                            v7.b = v1_0;
                                            v7.c = 0;
                                            v7.f = 2;
                                            if (com.yunke.rpa.uni.UiObject.B(v5_1, 0, 0, v7, 2, 0) != v3_2) {
                                                v4_4 = v14;
                                                Object v2_7 = com.yunke.helper.script.Script.a.n();
                                                int v5_14 = new StringBuilder();
                                                v5_14.append("查找商家成功：已点击 ");
                                                v5_14.append(v1_0);
                                                com.yunke.util.j.a(v2_7, v5_14.toString());
                                                v5_15 = 0;
                                                v7.a = 0;
                                                v7.b = 0;
                                                v7.f = 3;
                                                if (v4_4.N(2000, v7) == v3_2) {
                                                    return v3_2;
                                                }
                                                return v5_15;
                                            }
                                        }
                                    } else {
                                        if (v10_7 == (v4_1 - 1)) {
                                            break;
                                        }
                                    }
                                }
                                v10_7++;
                                v13_1 = v5_10;
                                v5_12 = v11_3;
                            }
                            Object v2_5 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v3_4 = new StringBuilder();
                            v3_4.append("查找商家失败：没找到");
                            v3_4.append(v1_0);
                            com.yunke.util.j.a(v2_5, v3_4.toString());
                            return "店铺匹配不成功";
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找商家失败：没找到列表");
                            return "店铺匹配不成功";
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找商家失败：没找到列表");
                        return "店铺匹配不成功";
                    }
                }
            } else {
                com.yunke.util.j.a(v2_8.n(), "查找商家失败：没有名称");
                return "没有名称";
            }
        } else {
            if (v4_2 == 1) {
                String v1_15 = ((String) v7.c);
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v4_11 = ((String) v7.b);
                int v8_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_10 = v1_15;
                v1_0 = v4_11;
                v14 = v8_7;
            } else {
                if (v4_2 == 2) {
                    v1_0 = ((String) v7.b);
                    v4_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_0);
                } else {
                    if (v4_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v2_0);
                        v5_15 = 0;
                    }
                }
            }
        }
        return v5_15;
    }

    public final Object p(kotlin.coroutines.Continuation p12)
    {
        String v0_7;
        if (!(p12 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$l)) {
            v0_7 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$l(this, p12);
        } else {
            v0_7 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$l) p12);
            String v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$l) p12).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$l) p12).d = (v1_5 - -2147483648);
            }
        }
        String v2_3;
        String v12_1 = v0_7.b;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_7.d;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取我的页名称...");
            v0_7.a = this;
            v0_7.d = 1;
            v12_1 = this.Q(v0_7);
            if (v12_1 != v1_4) {
                v2_3 = this;
                if (((Boolean) v12_1).booleanValue()) {
                    v0_7.a = v2_3;
                    v0_7.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_7) != v1_4) {
                        v0_7.a = v2_3;
                        v0_7.d = 3;
                        v12_1 = v2_3.x(v0_7);
                        if (v12_1 != v1_4) {
                            if (!((Boolean) v12_1).booleanValue()) {
                                String v12_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("点击设置昵称").w0(1);
                                v0_7.a = v2_3;
                                v0_7.d = 4;
                                v12_1 = v12_21.l0(10, v0_7);
                                if (v12_1 != v1_4) {
                                    if (((com.yunke.rpa.uni.UiObject) v12_1) == null) {
                                        v0_7.a = 0;
                                        v0_7.d = 5;
                                        v12_1 = v2_3.q(v0_7);
                                        if (v12_1 == v1_4) {
                                            return v1_4;
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取我的页名称失败：用户未设置昵称");
                                        return "";
                                    }
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取我的页名称失败：当前在登录页，未登录");
                                return "";
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取我的页名称失败：无法切换到我的页面");
                    return "";
                }
            }
        } else {
            if (v2_1 == 1) {
                v2_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_1 == 2) {
                    v2_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v0_7.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_1 == 3) {
                        v2_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v0_7.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_1 == 4) {
                            v2_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v0_7.a);
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        } else {
                            if (v2_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v12_1);
                            }
                        }
                    }
                }
            }
        }
        String v12_6 = ((String) v12_1);
        if (v12_6 == null) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取我的页名称失败：无法解析昵称");
            return "";
        } else {
            String v0_5 = com.yunke.helper.script.Script.a.n();
            String v1_2 = new StringBuilder();
            v1_2.append("获取我的页名称成功：");
            v1_2.append(v12_6);
            com.yunke.util.j.a(v0_5, v1_2.toString());
            return v12_6;
        }
    }

    public final Object r(kotlin.coroutines.Continuation p7)
    {
        String v7_1 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.support.v7.widget.RecyclerView").w0(1), 0, 1, 0);
        if ((v7_1 != null) && (!v7_1.isEmpty())) {
            Object v1_2;
            String v7_2 = v7_1.iterator();
            if (v7_2.hasNext()) {
                v1_2 = v7_2.next();
                if (v7_2.hasNext()) {
                    int v3_4 = ((com.yunke.rpa.uni.UiObject) v1_2).l().top;
                    do {
                        boolean v4_0 = v7_2.next();
                        int v5_3 = ((com.yunke.rpa.uni.UiObject) v4_0).l().top;
                        if (v3_4 < v5_3) {
                            v1_2 = v4_0;
                            v3_4 = v5_3;
                        }
                    } while(v7_2.hasNext());
                }
            } else {
                v1_2 = 0;
            }
            Object v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
            if (v1_3 != null) {
                return v1_3;
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找失败：没找到列表");
                return 0;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找失败：没找到列表");
            return 0;
        }
    }

    public final Object t(String p20, kotlin.coroutines.Continuation p21)
    {
        Object v3_1;
        com.yunke.rpa.uni.BySelector v1_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$o)) {
            v3_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$o(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$o) p21);
            Object v4_18 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$o) p21).e;
            if ((v4_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$o) p21).e = (v4_18 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$o v7 = v3_1;
        Object v4_3;
        int v13_4;
        Object v4_17;
        com.yunke.rpa.uni.BySelector v1_5;
        com.yunke.rpa.uni.BySelector v1_6;
        Object v2_3;
        Object v2_2 = v7.c;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_2);
                Object v2_35 = com.yunke.helper.script.Script.a.n();
                Object v4_22 = new StringBuilder();
                v4_22.append("输入搜索关键词：");
                v4_22.append(p20);
                com.yunke.util.j.a(v2_35, v4_22.toString());
                v7.a = this;
                v7.b = p20;
                v7.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                    v4_17 = this;
                    Object v2_1 = com.yunke.rpa.api.By.a.X("com.dianping.v1:id/search_keyword").w0(1);
                    v7.a = v4_17;
                    v7.b = v1_0;
                    v7.e = 2;
                    v2_2 = v2_1.l0(5000, v7);
                    if (v2_2 != v3_2) {
                        v2_3 = ((com.yunke.rpa.uni.UiObject) v2_2);
                        if (v2_3 != null) {
                            Object v4_0 = v2_3;
                            Object v2_7 = v4_17;
                            if (v4_0 != null) {
                                v7.a = v2_7;
                                v7.b = v1_0;
                                v7.e = 4;
                                v13_4 = 5000;
                                if (com.yunke.rpa.uni.UiObject.B(v4_0, 0, 0, v7, 2, 0) != v3_2) {
                                    v4_3 = v2_7;
                                    v7.a = v4_3;
                                    v7.b = v1_0;
                                    v7.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                        Object v2_12 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                        v7.a = v4_3;
                                        v7.b = v1_0;
                                        v7.e = 6;
                                        v2_2 = v2_12.l0(10, v7);
                                        if (v2_2 != v3_2) {
                                            Object v2_13 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                            if (v2_13 != null) {
                                                v2_13.K0(v1_0, 0);
                                                Object v2_15 = com.yunke.helper.script.Script.a.n();
                                                int v5_6 = new StringBuilder();
                                                v5_6.append("已输入关键词：");
                                                v5_6.append(v1_0);
                                                com.yunke.util.j.a(v2_15, v5_6.toString());
                                                v7.a = v4_3;
                                                v7.b = 0;
                                                v7.e = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                                    v1_5 = v4_3;
                                                    Object v2_19 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                                                    v7.a = v1_5;
                                                    v7.e = 8;
                                                    v2_2 = v2_19.l0(10, v7);
                                                    if (v2_2 != v3_2) {
                                                        Object v4_8 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                                        if (v4_8 == null) {
                                                            v1_6 = 0;
                                                            if (v1_6 != null) {
                                                                com.yunke.rpa.uni.BySelector v1_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("商户").w0(1);
                                                                v7.a = 0;
                                                                v7.e = 11;
                                                                v2_2 = v1_12.l0(1000, v7);
                                                                if (v2_2 != v3_2) {
                                                                    Object v4_12 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                                                    if (v4_12 == null) {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "输入搜索成功，已进入商户列表");
                                                                        v7.e = 14;
                                                                        if (kotlinx.coroutines.DelayKt.delay(4000, v7) != v3_2) {
                                                                            return 0;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v7.e = 12;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v4_12, 0, 0, v7, 2, 0) != v3_2) {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已点击商户Tab");
                                                                            v7.e = 13;
                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "输入搜索失败：没找到搜索按钮");
                                                                return "没找到搜索按钮";
                                                            }
                                                        } else {
                                                            v7.a = v1_5;
                                                            v7.e = 9;
                                                            if (com.yunke.rpa.uni.UiObject.B(v4_8, 0, 0, v7, 2, 0) != v3_2) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已点击搜索按钮");
                                                                v7.a = v1_5;
                                                                v7.e = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(v13_4, v7) != v3_2) {
                                                                    v1_6 = kotlin.Unit.INSTANCE;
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
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "输入搜索失败：没找到输入框");
                                                return "没找到输入框";
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "输入搜索失败：没进入搜索");
                                return "没进入搜索";
                            }
                        } else {
                            Object v2_6 = com.yunke.rpa.api.By.a.X("com.dianping.v1:id/search_content").w0(1);
                            v7.a = v4_17;
                            v7.b = v1_0;
                            v7.e = 3;
                            v2_2 = v2_6.l0(2000, v7);
                            if (v2_2 != v3_2) {
                                v2_3 = ((com.yunke.rpa.uni.UiObject) v2_2);
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v1_0 = ((String) v7.b);
                v4_17 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 2:
                v1_0 = ((String) v7.b);
                v4_17 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 3:
                v1_0 = ((String) v7.b);
                v4_17 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 4:
                v1_0 = ((String) v7.b);
                v4_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v13_4 = 5000;
                break;
            case 5:
                v1_0 = ((String) v7.b);
                v4_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v13_4 = 5000;
                break;
            case 6:
                v1_0 = ((String) v7.b);
                v4_3 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v13_4 = 5000;
                break;
            case 7:
                v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v13_4 = 5000;
                break;
            case 8:
                v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v13_4 = 5000;
                break;
            case 9:
                v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v13_4 = 5000;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object u(kotlin.coroutines.Continuation p12)
    {
        String v0_5;
        if (!(p12 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$p)) {
            v0_5 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$p(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$p) p12);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$p) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$p) p12).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_10;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_5;
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$p v4 = v0_5;
        Object v12_6 = v4.b;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_6);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测转正答题弹窗...");
            Object v12_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("请转正答题").w0(1);
            v4.a = this;
            v4.d = 1;
            v12_6 = v12_12.l0(2000, v4);
            if (v12_6 != v0_3) {
                v1_5 = this;
                if (((com.yunke.rpa.uni.UiObject) v12_6) != null) {
                    Object v12_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("放弃本次答题").w0(1);
                    v4.a = v1_5;
                    v4.d = 2;
                    v12_6 = v12_17.l0(2000, v4);
                    if (v12_6 != v0_3) {
                        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v8_1 = v1_5;
                        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v1_9 = ((com.yunke.rpa.uni.UiObject) v12_6);
                        if (v1_9 != null) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到转正弹窗，点击放弃本次答题");
                            v4.a = v8_1;
                            v4.d = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) != v0_3) {
                                v1_10 = v8_1;
                                v4.a = 0;
                                v4.d = 4;
                                if (v1_10.N(1500, v4) == v0_3) {
                                    return v0_3;
                                }
                            }
                        } else {
                            return 0;
                        }
                    }
                } else {
                    return 0;
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_6);
            } else {
                if (v1_1 == 2) {
                    v1_5 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_6);
                } else {
                    if (v1_1 == 3) {
                        v1_10 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_6);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_6);
                        }
                    }
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "转正弹窗已处理：找到了转正弹窗");
        return "找到了转正弹窗";
    }

    public final Object w(kotlin.coroutines.Continuation p12)
    {
        int v0_2;
        if (!(p12 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$q)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$q(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$q) p12);
            String v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$q) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$q) p12).d = (v1_2 - -2147483648);
            }
        }
        String v2_5;
        Boolean v12_3 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_2.d;
        int v5 = 0;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测是否在首页...");
            Boolean v12_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页");
            v0_2.d = 1;
            v12_3 = v12_8.l0(10, v0_2);
            if (v12_3 != v1_1) {
                v2_5 = ((com.yunke.rpa.uni.UiObject) v12_3);
                Boolean v12_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我的");
                v0_2.a = v2_5;
                v0_2.d = 2;
                v12_3 = v12_11.l0(10, v0_2);
                if (v12_3 != v1_1) {
                    if ((v2_5 == null) && (((com.yunke.rpa.uni.UiObject) v12_3) == null)) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "首页检测失败：未找到首页/我的Tab");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        Boolean v12_18 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("消息");
                        v0_2.a = 0;
                        v0_2.d = 3;
                        v12_3 = v12_18.l0(10, v0_2);
                        if (v12_3 == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_3);
            } else {
                if (v2_1 == 2) {
                    v2_5 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_3);
                } else {
                    if (v2_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_3);
                    }
                }
            }
        }
        int v0_6;
        Boolean v12_21 = ((com.yunke.rpa.uni.UiObject) v12_3);
        if (v12_21 == null) {
            v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        String v1_4 = com.yunke.helper.script.Script.a.n();
        if (v12_21 != null) {
            v5 = 1;
        }
        Boolean v12_23 = new StringBuilder();
        v12_23.append("首页检测结果：");
        v12_23.append(v0_6);
        v12_23.append("（消息=");
        v12_23.append(v5);
        com.yunke.util.j.a(v1_4, v12_23.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_6);
    }

    public final Object x(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$r)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$r(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$r) p8);
            String v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$r) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$r) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测是否在登录页...");
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                Boolean v8_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("手机号登录/注册").w0(1);
                v0_2.c = 2;
                v8_1 = v8_8.l0(10, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        if (v8_1 == null) {
            v4 = 0;
        }
        Boolean v8_12 = com.yunke.helper.script.Script.a.n();
        String v0_5 = new StringBuilder();
        v0_5.append("登录页检测结果：");
        v0_5.append(v4);
        com.yunke.util.j.a(v8_12, v0_5.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }

    public final Object y(com.yunke.repository.db.table.AppInstanceModel p27, kotlin.coroutines.Continuation p28)
    {
        String v2_1;
        if (!(p28 instanceof com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$s)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$s(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$s) p28);
            String v3_4 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$s) p28).f;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$s) p28).f = (v3_4 - -2147483648);
            }
        }
        String v13_12;
        Object v1_49;
        Object v1_31;
        String v13_0;
        int v14_1;
        int v4_1;
        int v4_6;
        Object v1_9 = v2_1.d;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v2_1.a = this;
                v1_49 = p27;
                v2_1.b = p27;
                v2_1.f = 1;
                v4_6 = this.w(v2_1);
                if (v4_6 != v3_1) {
                    v13_12 = this;
                    if (!((Boolean) v4_6).booleanValue()) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航到首页：正在返回大众点评首页，请勿操作");
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回大众点评首页，请勿操作");
                        v4_1 = 0;
                        v14_1 = v13_12;
                        v13_0 = v1_49;
                        if (v4_1 > 15) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航到首页失败：尝试15次后仍未到达首页");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            Object v1_8 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("暂不查看").w0(1);
                            v2_1.a = v14_1;
                            v2_1.b = v13_0;
                            v2_1.c = v4_1;
                            v2_1.f = 2;
                            v1_9 = v1_8.l0(500, v2_1);
                            if (v1_9 != v3_1) {
                                Object v1_10 = ((com.yunke.rpa.uni.UiObject) v1_9);
                                if (v1_10 == null) {
                                    Object v1 = v14_1;
                                    v2_1.a = v14_1;
                                    v2_1.b = v13_0;
                                    v2_1.c = v4_1;
                                    v2_1.f = 5;
                                    v1_9 = v14_1.w(v2_1);
                                    if (v1_9 != v3_1) {
                                        if (!((Boolean) v1_9).booleanValue()) {
                                            if ((v4_1 == 8) || (v4_1 == 13)) {
                                                long v6_4 = com.yunke.helper.script.Script.a.n();
                                                String v7_2 = new StringBuilder();
                                                v7_2.append("导航到首页：第");
                                                v7_2.append(v4_1);
                                                v7_2.append("次，重新启动大众点评");
                                                com.yunke.util.j.a(v6_4, v7_2.toString());
                                                v2_1.a = v14_1;
                                                v2_1.b = v13_0;
                                                v2_1.c = v4_1;
                                                v2_1.f = 6;
                                                if (v14_1.C(v13_0, v2_1) != v3_1) {
                                                    v2_1.a = v14_1;
                                                    v2_1.b = v13_0;
                                                    v2_1.c = v4_1;
                                                    v2_1.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                        v4_1++;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                String v7_4 = com.yunke.helper.script.Script.a.n();
                                                StringBuilder v15_6 = new StringBuilder();
                                                v15_6.append("导航到首页：第");
                                                v15_6.append(v4_1);
                                                v15_6.append("次尝试，尝试关闭弹窗或回退");
                                                com.yunke.util.j.a(v7_4, v15_6.toString());
                                                Object v1_30 = com.yunke.rpa.api.By.a.z("关闭").w0(1);
                                                v2_1.a = v14_1;
                                                v2_1.b = v13_0;
                                                v2_1.c = v4_1;
                                                v2_1.f = 8;
                                                v1_9 = v1_30.l0(500, v2_1);
                                                if (v1_9 != v3_1) {
                                                    com.yunke.rpa.uni.UiObject v19_1 = ((com.yunke.rpa.uni.UiObject) v1_9);
                                                    if (v19_1 == null) {
                                                        v1_31 = 0;
                                                        if (v1_31 == null) {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航到首页：执行回退操作");
                                                        }
                                                        v2_1.a = v14_1;
                                                        v2_1.b = v13_0;
                                                        v2_1.c = v4_1;
                                                        v2_1.f = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                        } else {
                                                        }
                                                    } else {
                                                        v2_1.a = v14_1;
                                                        v2_1.b = v13_0;
                                                        v2_1.c = v4_1;
                                                        v2_1.f = 9;
                                                        String v22 = v2_1;
                                                        if (com.yunke.rpa.uni.UiObject.B(v19_1, 0, 0, v22, 2, 0) != v3_1) {
                                                            v2_1 = v22;
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航到首页：点击了关闭按钮");
                                                            v1_31 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            Object v1_42 = com.yunke.helper.script.Script.a.n();
                                            String v2_6 = new StringBuilder();
                                            v2_6.append("导航到首页成功：第");
                                            v2_6.append(v4_1);
                                            v2_6.append("次尝试到达首页");
                                            com.yunke.util.j.a(v1_42, v2_6.toString());
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        }
                                    } else {
                                    }
                                } else {
                                    v2_1.a = v14_1;
                                    v2_1.b = v13_0;
                                    v2_1.c = v4_1;
                                    v2_1.f = 3;
                                    Boolean v16_2 = v2_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v16_2, 2, 0) != v3_1) {
                                        v2_1 = v16_2;
                                        v2_1.a = v14_1;
                                        v2_1.b = v13_0;
                                        v2_1.c = v4_1;
                                        v2_1.f = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航到首页：点击了暂不查看按钮");
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航到首页：当前已在首页");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                int v4_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v13_12 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v4_6 = v1_9;
                v1_49 = v4_5;
                break;
            case 2:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 3:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 4:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 5:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 6:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 7:
            case 10:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 8:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 9:
                v4_1 = v2_1.c;
                v13_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }
}
