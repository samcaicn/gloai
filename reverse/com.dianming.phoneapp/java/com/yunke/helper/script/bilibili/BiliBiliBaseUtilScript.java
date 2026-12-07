package com.yunke.helper.script.bilibili;
public final class BiliBiliBaseUtilScript {
    public static final com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript a;
    public static final int b;

    static BiliBiliBaseUtilScript()
    {
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript();
        return;
    }

    private BiliBiliBaseUtilScript()
    {
        return;
    }

    public static synthetic Object B(com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript p0, boolean p1, Integer p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Integer.valueOf(0);
        }
        return p0.A(p1, p2, p3);
    }

    private final String e(com.yunke.rpa.uni.UiObject p6)
    {
        int v6_4 = p6.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
        if ((v6_4 != 0) && (!v6_4.isEmpty())) {
            Object v1_3 = new java.util.ArrayList();
            int v6_1 = v6_4.iterator();
            while (v6_1.hasNext()) {
                int v2_6 = v6_1.next();
                if (!android.text.TextUtils.isEmpty(((com.yunke.rpa.uni.UiObject) v2_6).Q0())) {
                    v1_3.add(v2_6);
                }
            }
            Object v1_5;
            int v6_2 = v1_3.iterator();
            if (v6_2.hasNext()) {
                v1_5 = v6_2.next();
                if (v6_2.hasNext()) {
                    int v2_5 = ((com.yunke.rpa.uni.UiObject) v1_5).l().bottom;
                    do {
                        boolean v3_0 = v6_2.next();
                        int v4_3 = ((com.yunke.rpa.uni.UiObject) v3_0).l().bottom;
                        if (v2_5 < v4_3) {
                            v1_5 = v3_0;
                            v2_5 = v4_3;
                        }
                    } while(v6_2.hasNext());
                }
            } else {
                v1_5 = 0;
            }
            int v6_3;
            Object v1_7 = ((com.yunke.rpa.uni.UiObject) v1_5);
            if (v1_7 == null) {
                v6_3 = 0;
            } else {
                v6_3 = v1_7.Q0();
            }
            if (!android.text.TextUtils.isEmpty(v6_3)) {
                return v6_3;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String g(com.yunke.rpa.uni.UiObject p3)
    {
        int v3_1;
        int v3_2 = p3.N(com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/title").w0(1));
        if (v3_2 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = v3_2.Q0();
        }
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            return v3_1;
        } else {
            return 0;
        }
    }

    public static synthetic Object p(com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.o(p1, p2);
    }

    public static synthetic Object r(com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.q(p1, p2);
    }

    public final Object A(boolean p23, Integer p24, kotlin.coroutines.Continuation p25)
    {
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_1;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2_0;
        if (!(p25 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$v)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$v(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$v) p25);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2_20 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$v) p25).i;
            if ((v2_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$v) p25).i = (v2_20 - -2147483648);
                v2_0 = this;
            }
        }
        String v4_8;
        int v0_6;
        String v9_2;
        int v0_25;
        String v4_4;
        String v15_1;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_4;
        int v13_3;
        int v25_1;
        java.util.LinkedHashSet v14_1;
        String v4_1;
        Object v7_6;
        int v0_13;
        Object v6_3;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_11;
        String v4_2;
        int v5_1;
        int v0_1 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11_3 = 0;
        StringBuilder v12_0 = 0;
        int v13_4 = 1;
        switch (v1_1.i) {
            case 0:
                int v0_29;
                v25_1 = 3;
                kotlin.ResultKt.throwOnFailure(v0_1);
                if ((p24 != null) && (p24.intValue() >= 1)) {
                    v0_29 = p24.intValue();
                } else {
                    v0_29 = 1;
                }
                v15_1 = v2_0;
                v14_1 = new java.util.LinkedHashSet();
                v5_1 = 0;
                v4_2 = v0_29;
                v0_6 = p23;
                Object v6_8 = com.yunke.rpa.api.By.a;
                Object v7_3 = com.yunke.rpa.uni.BySelector.G(v6_8.q("androidx.recyclerview.widget.RecyclerView").w0(v13_4), v11_3, v13_4, v12_0);
                if ((v7_3 != null) && (!v7_3.isEmpty())) {
                    Object v6_1;
                    Object v7_4 = v7_3.iterator();
                    if (v7_4.hasNext()) {
                        v6_1 = v7_4.next();
                        if (v7_4.hasNext()) {
                            int v11_1 = ((com.yunke.rpa.uni.UiObject) v6_1).l().bottom;
                            while(true) {
                                com.yunke.rpa.uni.UiObject v16_4 = v7_4.next();
                                int v13_1 = ((com.yunke.rpa.uni.UiObject) v16_4).l().bottom;
                                if (v11_1 < v13_1) {
                                    v11_1 = v13_1;
                                    v6_1 = v16_4;
                                }
                                if (!v7_4.hasNext()) {
                                    break;
                                }
                                int v13 = 1;
                            }
                        }
                    } else {
                        v6_1 = v12_0;
                    }
                    Object v6_2 = ((com.yunke.rpa.uni.UiObject) v6_1);
                    if (v6_2 != null) {
                        Object v7_5 = v6_2.p();
                        int v11_2 = 0;
                        v13_3 = 0;
                        while (v11_2 < v7_5) {
                            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2_14;
                            com.yunke.rpa.uni.UiObject v8_1 = v6_2.o(v11_2);
                            if ((v8_1 != null) && (v8_1.isVisibleToUser())) {
                                String v9_1;
                                if (v0_6 == 0) {
                                    v9_1 = v15_1.e(v8_1);
                                } else {
                                    v9_1 = v15_1.g(v8_1);
                                }
                                if ((!android.text.TextUtils.isEmpty(v9_1)) && ((!android.text.TextUtils.isEmpty(v9_1)) && (!kotlin.collections.CollectionsKt.contains(v14_1, v9_1)))) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
                                    v14_1.add(v9_1);
                                    v5_1++;
                                    int v13_6 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v12_2 = new StringBuilder();
                                    v12_2.append("videoOrImgContentClick from=");
                                    v12_2.append(v4_2);
                                    v12_2.append(" currentIndex=");
                                    v12_2.append(v5_1);
                                    v12_2.append(" marker=");
                                    v12_2.append(v9_1);
                                    com.yunke.util.j.a(v13_6, v12_2.toString());
                                    if (v5_1 == v4_2) {
                                        v1_1.a = v15_1;
                                        v0_13 = 0;
                                        v1_1.b = 0;
                                        v1_1.i = 4;
                                        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v19 = v1_1;
                                        if (com.yunke.rpa.uni.UiObject.B(v8_1, 0, 0, v19, 2, 0) != v3_0) {
                                            v1_1 = v19;
                                            v4_4 = v15_1;
                                            v1_1.a = v0_13;
                                            v1_1.i = 5;
                                            if (v4_4.w(4000, v1_1) != v3_0) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到视频");
                                                return v0_13;
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        v2_14 = v1_1;
                                        v13_3 = 1;
                                    }
                                } else {
                                    v2_14 = v1_1;
                                }
                            }
                            v11_2++;
                            v1_1 = v2_14;
                            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2 = this;
                        }
                        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2_2 = v1_1;
                        v2_2.a = v15_1;
                        v2_2.b = v14_1;
                        v2_2.f = v0_6;
                        v2_2.c = v4_2;
                        v2_2.d = v5_1;
                        v2_2.e = v13_3;
                        v2_2.i = 6;
                        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_3 = v15_1.s(v6_2, v2_2);
                        if (v1_3 != v3_0) {
                            v7_6 = v0_6;
                            v0_1 = v1_3;
                            v1_1 = v2_2;
                            if (((Boolean) v0_1).booleanValue()) {
                                v1_1.a = v15_1;
                                v1_1.b = v14_1;
                                v1_1.f = v7_6;
                                v1_1.c = v4_2;
                                v1_1.d = v5_1;
                                v1_1.e = v13_3;
                                v1_1.i = 7;
                                if (v15_1.w(1500, v1_1) != v3_0) {
                                    v6_3 = v4_2;
                                    v4_1 = v13_3;
                                    v0_6 = v7_6;
                                    if (v4_1 != null) {
                                        v4_2 = v6_3;
                                        v11_3 = 0;
                                        v12_0 = 0;
                                        v13_4 = 1;
                                    } else {
                                        v1_1.a = v15_1;
                                        v1_1.b = v14_1;
                                        v1_1.f = v0_6;
                                        v1_1.c = v6_3;
                                        v1_1.d = v5_1;
                                        v1_1.i = 8;
                                        if (v15_1.w(500, v1_1) != v3_0) {
                                            v4_2 = v6_3;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                v1_1.a = 0;
                                v1_1.b = 0;
                                v1_1.c = v4_2;
                                v1_1.i = 9;
                                if (v15_1.w(2000, v1_1) != v3_0) {
                                    v1_4 = v4_2;
                                    int v0_11 = new StringBuilder();
                                    v0_11.append("没找到from===");
                                    v0_11.append(v1_4);
                                    return v0_11.toString();
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        return "没找到列表";
                    }
                } else {
                    com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2_15 = v1_1;
                    v1_11 = 1;
                    int v0_17 = v6_8.q("android.widget.TextView").n0("最新发布").w0(1);
                    v2_15.a = v15_1;
                    v2_15.b = 0;
                    v2_15.c = v4_2;
                    v2_15.i = 1;
                    v0_1 = v0_17.l0(2000, v2_15);
                    if (v0_1 != v3_0) {
                        v9_2 = v2_15;
                        int v0_18 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v0_18 != 0) {
                            if (v4_2 != v1_11) {
                                return "没找到列表";
                            } else {
                                int v5_7 = (com.blankj.utilcode.util.g1.i() / 2);
                                Object v6_6 = (v0_18.l().bottom + ((v0_18.l().bottom - v0_18.l().top) * 3));
                                v9_2.a = v15_1;
                                v9_2.i = 2;
                                if (com.yunke.rpa.api.By.a.Q(v5_7, v6_6, 0, 0, v9_2) != v3_0) {
                                    v1_1 = v9_2;
                                    v4_8 = v15_1;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "videoOrImgContentClick x y");
                                    v0_25 = 0;
                                    v1_1.a = 0;
                                    v1_1.i = v25_1;
                                    if (v4_8.w(4000, v1_1) != v3_0) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到视频11");
                                        return v0_25;
                                    } else {
                                    }
                                } else {
                                }
                            }
                        } else {
                            return "没找到列表";
                        }
                    } else {
                    }
                }
            case 1:
                v25_1 = 3;
                v4_2 = v1_1.c;
                int v5_10 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v9_2 = v1_1;
                v15_1 = v5_10;
                v1_11 = 1;
                break;
            case 2:
                v25_1 = 3;
                v4_8 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_25 = 0;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到视频11");
                return v0_25;
            case 4:
                v4_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_13 = 0;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_13 = 0;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到视频");
                return v0_13;
            case 6:
                v25_1 = 3;
                String v4_9 = v1_1.e;
                v5_1 = v1_1.d;
                Object v6_7 = v1_1.c;
                v7_6 = v1_1.f;
                v14_1 = ((java.util.Set) v1_1.b);
                v15_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_3 = v4_9;
                v4_2 = v6_7;
                break;
            case 7:
                v25_1 = 3;
                v4_1 = v1_1.e;
                v5_1 = v1_1.d;
                v6_3 = v1_1.c;
                v7_6 = v1_1.f;
                v14_1 = ((java.util.Set) v1_1.b);
                v15_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                String v4_3 = v1_1.d;
                java.util.LinkedHashSet v14_0 = v1_1.c;
                String v15_0 = v1_1.f;
                v25_1 = 3;
                int v5_4 = ((java.util.Set) v1_1.b);
                Object v6_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_1 = v4_3;
                v4_2 = v14_0;
                v14_1 = v5_4;
                v0_6 = v15_0;
                v15_1 = v6_5;
                break;
            case 9:
                v1_4 = v1_1.c;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_11 = new StringBuilder();
                v0_11.append("没找到from===");
                v0_11.append(v1_4);
                return v0_11.toString();
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object C(boolean p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$w)) {
            v2_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$w(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$w) p18);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v3_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$w) p18).d;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$w) p18).d = (v3_6 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v3_0;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$w v6 = v2_1;
        Object v1_6 = v6.b;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v3_4 = v6.d;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_6);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v3_1 = 0;
            Object v1_10 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(int v5_0), 0, 1, 0);
            if ((v1_10 != null) && (!v1_10.isEmpty())) {
                int v8_2;
                Object v1_11 = v1_10.iterator();
                if (v1_11.hasNext()) {
                    v8_2 = v1_11.next();
                    if (v1_11.hasNext()) {
                        com.yunke.rpa.uni.BySelector v13_4 = ((com.yunke.rpa.uni.UiObject) v8_2).l().bottom;
                        do {
                            String v14_0 = v1_11.next();
                            int v15_3 = ((com.yunke.rpa.uni.UiObject) v14_0).l().bottom;
                            if (v13_4 < v15_3) {
                                v8_2 = v14_0;
                                v13_4 = v15_3;
                            }
                        } while(v1_11.hasNext());
                    }
                } else {
                    v8_2 = 0;
                }
                int v8_3 = ((com.yunke.rpa.uni.UiObject) v8_2);
                if (v8_3 != 0) {
                    Object v1_12 = v8_3.p();
                    while (v3_1 < v1_12) {
                        int v7_2 = v8_3.o(v3_1);
                        if (v7_2 != 0) {
                            if (v7_2.isVisibleToUser()) {
                                String v14_2;
                                if (!p17) {
                                    v14_2 = "图文";
                                } else {
                                    v14_2 = "视频";
                                }
                                int v7_3 = v7_2.N(com.yunke.rpa.api.By.a.R0(v14_2).w0(1));
                                if (v7_3 != 0) {
                                    v6.a = this;
                                    v6.d = 1;
                                    if (com.yunke.rpa.uni.UiObject.B(v7_3, 0, 0, v6, 2, 0) != v2_3) {
                                        v3_0 = this;
                                        v6.a = 0;
                                        v6.d = 2;
                                        if (v3_0.w(2000, v6) != v2_3) {
                                            return 0;
                                        } else {
                                            return v2_3;
                                        }
                                        return "没找到";
                                    }
                                }
                            } else {
                                if (v3_1 == (v1_12 - 1)) {
                                    break;
                                }
                            }
                        }
                        v3_1++;
                    }
                    v6.d = 3;
                    if (this.w(2000, v6) != v2_3) {
                        return "没找到";
                    }
                } else {
                    return "没找到列表";
                }
            } else {
                return "没找到列表";
            }
        } else {
            if (v3_4 == 1) {
                v3_0 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
            } else {
                if (v3_4 == 2) {
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    return 0;
                } else {
                    if (v3_4 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v1_6);
                    }
                }
            }
        }
        return "没找到";
    }

    public final Object a(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$a)) {
            v0_4 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$a(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$a) p11);
            int v1_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$a) p11).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$a) p11).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$a v4 = v0_4;
        int v1_5;
        Object v11_2;
        Object v11_1 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_1);
                v4.a = this;
                v4.d = 1;
                v11_1 = this.j(v4);
                if (v11_1 != v0_2) {
                    v1_5 = this;
                    if (((Boolean) v11_1).booleanValue()) {
                        v4.a = 0;
                        v4.d = 2;
                        v11_1 = v1_5.y(v4);
                        if (v11_1 != v0_2) {
                            if (((Boolean) v11_1).booleanValue()) {
                                v4.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                    Object v11_22 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").w("搜索栏，按钮").w0(1);
                                    v4.d = 4;
                                    v11_1 = v11_22.l0(10, v4);
                                    if (v11_1 != v0_2) {
                                        v11_2 = ((com.yunke.rpa.uni.UiObject) v11_1);
                                        if (v11_2 != null) {
                                            if (v11_2 != null) {
                                                int v1_1 = v11_2;
                                                if (v1_1 != 0) {
                                                    v4.d = 7;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_1, 0, 0, v4, 2, 0) != v0_2) {
                                                        v4.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                                            return 0;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "没找到搜索";
                                                }
                                            } else {
                                                Object v11_30 = com.yunke.rpa.api.By.a.q("android.view.View").v("Search Icon").w0(1);
                                                v4.d = 6;
                                                v11_1 = v11_30.l0(10, v4);
                                                if (v11_1 != v0_2) {
                                                    v11_2 = ((com.yunke.rpa.uni.UiObject) v11_1);
                                                } else {
                                                }
                                            }
                                        } else {
                                            Object v11_26 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("搜索，按钮").w0(1);
                                            v4.d = 5;
                                            v11_1 = v11_26.l0(10, v4);
                                            if (v11_1 != v0_2) {
                                                v11_2 = ((com.yunke.rpa.uni.UiObject) v11_1);
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return "没找到首页按钮";
                            }
                        } else {
                        }
                    } else {
                        return "没找到首页";
                    }
                } else {
                }
            case 1:
                v1_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 4:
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
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v11_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object b(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$b)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$b) p13);
            Object v1_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$b) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$b) p13).d = (v1_5 - -2147483648);
            }
        }
        Object v13_5;
        Object v1_3;
        Object v1_9;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$b v4 = v0_3;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_4 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/frame_fav").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_4.l0(2000, v4);
            if (v13_1 != v0_1) {
                v1_3 = this;
                v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v13_5 != null) {
                    Object v1_7 = v13_5;
                    Object v13_6 = v1_3;
                    v4.a = v13_6;
                    v4.d = 3;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
                        v1_9 = v13_6;
                        v4.a = 0;
                        v4.d = 4;
                        if (v1_9.w(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return "没找到收藏";
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                    v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v13_5 != null) {
                    } else {
                        return "没找到收藏";
                    }
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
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
        return 0;
    }

    public final Object c(String p19, kotlin.coroutines.Continuation p20)
    {
        String v3_1;
        int v1_0 = p19;
        if (!(p20 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$c)) {
            v3_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$c(this, p20);
        } else {
            v3_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$c) p20);
            StringBuilder v4_23 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$c) p20).e;
            if ((v4_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$c) p20).e = (v4_23 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$c v7 = v3_1;
        StringBuilder v2_5;
        StringBuilder v4_5;
        StringBuilder v2_1;
        StringBuilder v4_10;
        StringBuilder v4_1;
        int v1_4;
        StringBuilder v2_0 = v7.c;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                if ((!android.text.TextUtils.isEmpty(p19)) && (p19 != null)) {
                    v7.a = this;
                    v7.b = p19;
                    v7.e = 1;
                    if (this.w(2000, v7) != v3_2) {
                        v2_5 = this;
                        StringBuilder v4_22 = com.yunke.rpa.api.By.a;
                        int v5_11 = com.yunke.rpa.uni.BySelector.G(v4_22.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
                        if ((v5_11 != 0) && (!v5_11.isEmpty())) {
                            StringBuilder v4_0;
                            int v5_12 = v5_11.iterator();
                            if (v5_12.hasNext()) {
                                v4_0 = v5_12.next();
                                if (v5_12.hasNext()) {
                                    int v6_10 = ((com.yunke.rpa.uni.UiObject) v4_0).l().bottom;
                                    do {
                                        int v8_6 = v5_12.next();
                                        int v9_12 = ((com.yunke.rpa.uni.UiObject) v8_6).l().bottom;
                                        if (v6_10 < v9_12) {
                                            v4_0 = v8_6;
                                            v6_10 = v9_12;
                                        }
                                    } while(v5_12.hasNext());
                                }
                            } else {
                                v4_0 = 0;
                            }
                            v4_1 = ((com.yunke.rpa.uni.UiObject) v4_0);
                            if (v4_1 != null) {
                                int v5_5 = v4_1.p();
                                if (!kotlin.text.StringsKt.startsWith$default(v1_0, "UID:", 0, 2, 0)) {
                                    int v6_2 = 0;
                                    while (v6_2 < v5_5) {
                                        int v8_3 = v4_1;
                                        StringBuilder v4_8 = v8_3.o(v6_2);
                                        if (v4_8 != null) {
                                            if (v4_8.isVisibleToUser()) {
                                                int v9_6 = v4_8.N(com.yunke.rpa.api.By.a.R0(v1_0).w0(1));
                                                if (v9_6 != 0) {
                                                    if ((!v4_8.isClickable()) || (!v4_8.isEnabled())) {
                                                        v7.a = v2_5;
                                                        v7.b = v9_6;
                                                        v7.e = 5;
                                                        v1_4 = v9_6;
                                                        if (com.yunke.rpa.uni.UiObject.B(v4_8, 0, 0, v7, 2, 0) != v3_2) {
                                                            v4_10 = v2_5;
                                                            v2_5 = v4_10;
                                                            v7.a = v1_4;
                                                            v7.b = 0;
                                                            v7.e = 6;
                                                            if (v2_5.w(2000, v7) != v3_2) {
                                                                StringBuilder v2_9 = com.yunke.helper.script.Script.a.n();
                                                                String v3_4 = new StringBuilder();
                                                                v3_4.append("点击了");
                                                                v3_4.append(v1_4);
                                                                com.yunke.util.j.a(v2_9, v3_4.toString());
                                                                return 0;
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.u(v4_8, 0, 0, 2, 0);
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了click");
                                                        v1_4 = v9_6;
                                                    }
                                                }
                                            } else {
                                                if (v6_2 == (v5_5 - 1)) {
                                                    break;
                                                }
                                            }
                                        }
                                        v6_2++;
                                        v4_1 = v8_3;
                                    }
                                    StringBuilder v2_11 = new StringBuilder();
                                    v2_11.append("没找到");
                                    v2_11.append(v1_0);
                                    return v2_11.toString();
                                } else {
                                    StringBuilder v4_16 = v4_1.o(0);
                                    if (v4_16 == null) {
                                        return 0;
                                    } else {
                                        v7.a = 0;
                                        v7.b = 0;
                                        v7.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_16, 0, 0, v7, 2, 0) != v3_2) {
                                            return 0;
                                        } else {
                                        }
                                    }
                                }
                            } else {
                                return "没找到列表";
                            }
                        } else {
                            StringBuilder v4_3 = v4_22.q("android.widget.GridView").w0(1);
                            v7.a = v2_5;
                            v7.b = v1_0;
                            v7.e = 2;
                            StringBuilder v4_4 = com.yunke.rpa.uni.BySelector.m0(v4_3, 0, v7, 1, 0);
                            if (v4_4 != v3_2) {
                                v4_5 = v2_5;
                                v2_0 = v4_4;
                                v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                if (v2_1 != null) {
                                    v4_1 = v2_1;
                                    v2_5 = v4_5;
                                } else {
                                    StringBuilder v2_4 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/recycler_view").w0(1);
                                    v7.a = v4_5;
                                    v7.b = v1_0;
                                    v7.e = 3;
                                    com.yunke.rpa.uni.BySelector v16_0 = v4_5;
                                    v2_0 = com.yunke.rpa.uni.BySelector.m0(v2_4, 0, v7, 1, 0);
                                    if (v2_0 != v3_2) {
                                        v4_5 = v16_0;
                                        v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    return "没有名称";
                }
            case 1:
                v1_0 = ((String) v7.b);
                StringBuilder v4_21 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_5 = v4_21;
                break;
            case 2:
                v1_0 = ((String) v7.b);
                v4_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_0 = ((String) v7.b);
                v4_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_0);
                return 0;
            case 5:
                v1_4 = ((com.yunke.rpa.uni.UiObject) v7.b);
                v4_10 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                v1_4 = ((com.yunke.rpa.uni.UiObject) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_9 = com.yunke.helper.script.Script.a.n();
                v3_4 = new StringBuilder();
                v3_4.append("点击了");
                v3_4.append(v1_4);
                com.yunke.util.j.a(v2_9, v3_4.toString());
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object d(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$d)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$d(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$d) p13);
            Object v1_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$d) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$d) p13).d = (v1_5 - -2147483648);
            }
        }
        Object v13_11;
        Object v1_3;
        Object v13_6;
        Object v1_9;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$d v4 = v0_3;
        Object v13_2 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            Object v13_5 = com.yunke.rpa.api.By.a.z("关注up主，按钮").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_2 = v13_5.l0(2000, v4);
            if (v13_2 != v0_1) {
                v1_3 = this;
                v13_6 = ((com.yunke.rpa.uni.UiObject) v13_2);
                if (v13_6 != null) {
                    Object v1_7 = v13_6;
                    v13_11 = v1_3;
                    if (v1_7 != null) {
                        if ((!v1_7.isClickable()) || (!v1_7.isEnabled())) {
                            v4.a = v13_11;
                            v4.d = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
                                v1_9 = v13_11;
                                v13_11 = v1_9;
                                v4.a = 0;
                                v4.d = 4;
                                if (v13_11.w(2000, v4) == v0_1) {
                                    return v0_1;
                                }
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v1_7, 0, 0, 2, 0);
                        }
                    } else {
                        return "没找到关注";
                    }
                } else {
                    Object v13_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注").w0(1);
                    v4.a = v1_3;
                    v4.d = 2;
                    v13_2 = v13_10.l0(2000, v4);
                    if (v13_2 != v0_1) {
                        v13_6 = ((com.yunke.rpa.uni.UiObject) v13_2);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object f(kotlin.coroutines.Continuation p11)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p11 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$e)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$e(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$e) p11);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$e) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$e) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v0_4;
        Object v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v0_2.d = 1;
            v11_1 = this.z(v0_2);
            if (v11_1 != v1_1) {
                if (((Boolean) v11_1).booleanValue()) {
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                        Object v11_6 = new kotlin.jvm.internal.Ref$ObjectRef();
                        v11_6.element = "";
                        com.yunke.rpa.uni.BySelector v2_3 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/nick_name").w0(1);
                        v0_2.a = v11_6;
                        v0_2.d = 3;
                        com.yunke.rpa.uni.UiObject v0_3 = v2_3.l0(1000, v0_2);
                        if (v0_3 != v1_1) {
                            v0_4 = v11_6;
                            v11_1 = v0_3;
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return "";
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
                        v0_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        Object v11_9 = ((com.yunke.rpa.uni.UiObject) v11_1);
        if (v11_9 != null) {
            v0_4.element = v11_9.Q0();
        }
        return v0_4.element;
    }

    public final Object h(String p18, int p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$f)) {
            v1_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$f(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$f) p20);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v2_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$f) p20).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$f) p20).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$f v6 = v1_1;
        Object v0_26;
        Object v0_14;
        Object v0_1;
        int v3_2;
        int v7_3;
        Object v0_13 = v6.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_13);
                v0_26 = p18;
                v6.a = p18;
                v3_2 = p19;
                v6.b = p19;
                v6.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                    int v7_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v6.a = v0_26;
                    v6.b = v3_2;
                    v6.e = 2;
                    int v7_10 = v7_9.l0(10, v6);
                    if (v7_10 != v1_2) {
                        v7_3 = v0_26;
                        v0_13 = v7_10;
                        Object v0_27 = ((com.yunke.rpa.uni.UiObject) v0_13);
                        if (v0_27 != null) {
                            v0_27.K0(v7_3, 0);
                            v6.a = 0;
                            v6.b = v3_2;
                            v6.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                Object v0_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                                v6.b = v3_2;
                                v6.e = 4;
                                v0_13 = v0_33.l0(10, v6);
                                if (v0_13 != v1_2) {
                                    Object v0_34 = ((com.yunke.rpa.uni.UiObject) v0_13);
                                    if (v0_34 == null) {
                                        v0_1 = 0;
                                        if (v0_1 != null) {
                                            Object v0_6 = com.yunke.helper.script.Script.a.n();
                                            String v4_4 = new StringBuilder();
                                            v4_4.append("subjectType==");
                                            v4_4.append(v3_2);
                                            com.yunke.util.j.a(v0_6, v4_4.toString());
                                            if (v3_2 == 2) {
                                                v6.e = 11;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                    return 0;
                                                } else {
                                                }
                                            } else {
                                                v6.e = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                    Object v0_12 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("用户").w0(1);
                                                    v6.e = 8;
                                                    v0_13 = v0_12.l0(1000, v6);
                                                    if (v0_13 != v1_2) {
                                                        int v3_7 = ((com.yunke.rpa.uni.UiObject) v0_13);
                                                        if (v3_7 == 0) {
                                                            v0_14 = 0;
                                                            if (v0_14 != null) {
                                                            } else {
                                                                return "没找到用户按钮";
                                                            }
                                                        } else {
                                                            v6.e = 9;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 2, 0) != v1_2) {
                                                                v6.e = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                                    v0_14 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            return "没找到搜索按钮";
                                        }
                                    } else {
                                        v6.b = v3_2;
                                        v6.e = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v0_34, 0, 0, v6, 2, 0) != v1_2) {
                                            v6.b = v3_2;
                                            v6.e = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(5000, v6) != v1_2) {
                                                v0_1 = kotlin.Unit.INSTANCE;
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
                            return "没找到输入框";
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v3_2 = v6.b;
                int v7_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                v0_26 = v7_5;
                break;
            case 2:
                v3_2 = v6.b;
                v7_3 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 3:
                v3_2 = v6.b;
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 4:
                v3_2 = v6.b;
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 5:
                v3_2 = v6.b;
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 6:
                v3_2 = v6.b;
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_13);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object i(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$g)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$g(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$g) p12);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$g) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$g) p12).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_9;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_3;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$g v4 = v0_3;
        Object v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            Object v12_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("请转正答题").w0(1);
            v4.a = this;
            v4.d = 1;
            v12_1 = v12_5.l0(2000, v4);
            if (v12_1 != v0_1) {
                v1_3 = this;
                if (((com.yunke.rpa.uni.UiObject) v12_1) != null) {
                    Object v12_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("放弃本次答题").w0(1);
                    v4.a = v1_3;
                    v4.d = 2;
                    v12_1 = v12_10.l0(2000, v4);
                    if (v12_1 != v0_1) {
                        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v8_1 = v1_3;
                        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v1_8 = ((com.yunke.rpa.uni.UiObject) v12_1);
                        if (v1_8 != null) {
                            v4.a = v8_1;
                            v4.d = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_1) {
                                v1_9 = v8_1;
                                v4.a = 0;
                                v4.d = 4;
                                if (v1_9.w(1500, v4) == v0_1) {
                                    return v0_1;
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
                v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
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
        return "找到了转正弹窗";
    }

    public final Object j(kotlin.coroutines.Continuation p14)
    {
        Object v0_5;
        if (!(p14 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$h)) {
            v0_5 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$h(this, p14);
        } else {
            v0_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$h) p14);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$h) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$h) p14).d = (v1_2 - -2147483648);
            }
        }
        Object v2_9;
        Boolean v14_6;
        Boolean v14_20;
        Boolean v14_16;
        Boolean v14_3;
        Object v2_13;
        Object v0_1;
        Boolean v14_2 = v0_5.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4 = 0;
        switch (v0_5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_2);
                Boolean v14_15 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("首页");
                v0_5.d = 1;
                v14_2 = v14_15.l0(10, v0_5);
                if (v14_2 != v1_1) {
                    v14_16 = ((com.yunke.rpa.uni.UiObject) v14_2);
                    if (v14_16 != null) {
                        Object v2_19 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("关注");
                        v0_5.a = v14_16;
                        v0_5.d = 3;
                        Object v2_20 = v2_19.l0(10, v0_5);
                        if (v2_20 != v1_1) {
                            v2_13 = v14_16;
                            v14_2 = v2_20;
                            v14_20 = ((com.yunke.rpa.uni.UiObject) v14_2);
                            if (v14_20 != null) {
                                if ((v2_13 == null) && (v14_20 == null)) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    Boolean v14_1 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("发布内容");
                                    v0_5.a = 0;
                                    v0_5.d = 5;
                                    v14_2 = v14_1.l0(10, v0_5);
                                    if (v14_2 != v1_1) {
                                        v14_3 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                        if (v14_3 != null) {
                                            Object v2_7 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("我的");
                                            v0_5.a = v14_3;
                                            v0_5.d = 7;
                                            Object v2_8 = v2_7.l0(10, v0_5);
                                            if (v2_8 != v1_1) {
                                                v2_9 = v14_3;
                                                v14_2 = v2_8;
                                                v14_6 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                                if (v14_6 != null) {
                                                } else {
                                                    Boolean v14_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我的");
                                                    v0_5.a = v2_9;
                                                    v0_5.d = 8;
                                                    v14_2 = v14_9.l0(10, v0_5);
                                                    if (v14_2 != v1_1) {
                                                        v0_1 = v2_9;
                                                        v14_6 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                                        v2_9 = v0_1;
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            Boolean v14_5 = com.yunke.rpa.api.By.a.z("发布按钮");
                                            v0_5.d = 6;
                                            v14_2 = v14_5.l0(10, v0_5);
                                            if (v14_2 != v1_1) {
                                                v14_3 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                            } else {
                                                return v1_1;
                                            }
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                Boolean v14_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注");
                                v0_5.a = v2_13;
                                v0_5.d = 4;
                                v14_2 = v14_23.l0(10, v0_5);
                                if (v14_2 != v1_1) {
                                    v14_20 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        Boolean v14_19 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页");
                        v0_5.d = 2;
                        v14_2 = v14_19.l0(10, v0_5);
                        if (v14_2 != v1_1) {
                            v14_16 = ((com.yunke.rpa.uni.UiObject) v14_2);
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 3:
                v2_13 = ((com.yunke.rpa.uni.UiObject) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 4:
                v2_13 = ((com.yunke.rpa.uni.UiObject) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 7:
                v2_9 = ((com.yunke.rpa.uni.UiObject) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 8:
                v0_1 = ((com.yunke.rpa.uni.UiObject) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if ((v2_9 != null) && (v14_6 != null)) {
            v4 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }

    public final Object k(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$i)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$i(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$i) p8);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$i) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$i) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                Boolean v8_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("手机号登录/注册").w0(1);
                v0_2.c = 2;
                v8_1 = v8_6.l0(10, v0_2);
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
        if (((com.yunke.rpa.uni.UiObject) v8_1) != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object l(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$j)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$j(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$j) p13);
            String v1_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$j) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$j) p13).d = (v1_5 - -2147483648);
            }
        }
        String v1_3;
        String v1_9;
        String v13_5;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$j v4 = v0_3;
        String v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            String v13_4 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/frame_like").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_4.l0(2000, v4);
            if (v13_1 != v0_1) {
                v1_3 = this;
                v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v13_5 != null) {
                    String v1_7 = v13_5;
                    String v13_10 = v1_3;
                    v4.a = v13_10;
                    v4.d = 3;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
                        v1_9 = v13_10;
                        v4.a = 0;
                        v4.d = 4;
                        if (v1_9.w(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    String v13_9 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("点赞").w0(1);
                    v4.a = v1_3;
                    v4.d = 2;
                    v13_1 = v13_9.l0(2000, v4);
                    if (v13_1 != v0_1) {
                        v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        if (v13_5 != null) {
                        } else {
                            return "没找到点赞";
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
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
        return 0;
    }

    public final Object m(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$k)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$k(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$k) p13);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$k) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$k) p13).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v1_9;
        com.yunke.rpa.uni.UiObject v11;
        Object v13_6;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$k v4 = v0_3;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_5 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("主页").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_5.l0(2000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.rpa.uni.UiObject v1_8 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_8 == null) {
                    v13_6 = 0;
                    if (v13_6 != null) {
                        v4.a = 0;
                        v4.d = 3;
                        if (v11.w(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "没找到主页";
                    }
                } else {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_1) {
                        v1_9 = v11;
                        v13_6 = kotlin.Unit.INSTANCE;
                        v11 = v1_9;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object n(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$l)) {
            v0_4 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$l(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$l) p15);
            String v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$l) p15).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$l) p15).d = (v1_3 - -2147483648);
            }
        }
        String v1_9;
        String v1_4;
        String v15_9;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$l v4 = v0_4;
        String v15_4 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_4);
            String v15_8 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("评论").w0(1);
            v4.a = this;
            v4.d = 1;
            v15_4 = v15_8.l0(2000, v4);
            if (v15_4 != v0_2) {
                v1_4 = this;
                v15_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                if (v15_9 != null) {
                    String v1_7 = v15_9;
                    String v15_14 = v1_4;
                    if (v1_7 != null) {
                        v4.a = v15_14;
                        v4.d = 4;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_2) {
                            v1_9 = v15_14;
                            v4.a = 0;
                            v4.d = 5;
                            if (v1_9.w(2000, v4) == v0_2) {
                                return v0_2;
                            }
                        }
                    } else {
                        String v15_15 = com.yunke.helper.accessibility.n.T("评论");
                        if (v15_15 == null) {
                            return "没找到评论";
                        } else {
                            com.yunke.helper.accessibility.n.N0(v15_15);
                            v4.a = 0;
                            v4.d = 3;
                            if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(2000, v4) != v0_2) {
                                return 0;
                            }
                        }
                    }
                } else {
                    String v15_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("评论").w0(1);
                    v4.a = v1_4;
                    v4.d = 2;
                    v15_4 = v15_13.l0(2000, v4);
                    if (v15_4 != v0_2) {
                        v15_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
            } else {
                if (v1_1 == 2) {
                    v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_4);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_4);
                        return 0;
                    } else {
                        if (v1_1 == 4) {
                            v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v15_4);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object o(com.yunke.repository.db.table.AppInstanceModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$m)) {
            v2_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$m(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$m) p20);
            Object v3_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$m) p20).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$m) p20).f = (v3_2 - -2147483648);
            }
        }
        Object v12_1;
        int v4_1;
        String v11_12;
        String v11_3;
        Object v1_24;
        int v4_4;
        Object v1_11 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_11);
                v2_1.a = this;
                v1_24 = p19;
                v2_1.b = p19;
                v2_1.f = 1;
                v4_4 = this.j(v2_1);
                if (v4_4 != v3_1) {
                    v11_12 = this;
                    if (!((Boolean) v4_4).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回哔哩哔哩首页，请勿操作");
                        v4_1 = 0;
                        v12_1 = v11_12;
                        v11_3 = v1_24;
                        if (v4_1 > 15) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            v2_1.a = v12_1;
                            v2_1.b = v11_3;
                            v2_1.c = v4_1;
                            v2_1.f = 2;
                            v1_11 = v12_1.j(v2_1);
                            if (v1_11 != v3_1) {
                                if (!((Boolean) v1_11).booleanValue()) {
                                    if ((v4_1 == 8) || (v4_1 == 13)) {
                                        com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                                        v2_1.a = v12_1;
                                        v2_1.b = v11_3;
                                        v2_1.c = v4_1;
                                        v2_1.f = 3;
                                        if (v12_1.q(v11_3, v2_1) != v3_1) {
                                            v2_1.a = v12_1;
                                            v2_1.b = v11_3;
                                            v2_1.c = v4_1;
                                            v2_1.f = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                v4_1++;
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                        Object v1_10 = com.yunke.rpa.api.By.a.z("关闭").w0(1);
                                        v2_1.a = v12_1;
                                        v2_1.b = v11_3;
                                        v2_1.c = v4_1;
                                        v2_1.f = 5;
                                        v1_11 = v1_10.l0(500, v2_1);
                                        if (v1_11 != v3_1) {
                                            String v14 = v2_1;
                                            String v2_2 = v11_3;
                                            String v11_0 = v12_1;
                                            Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_11);
                                            if (v1_12 == null) {
                                                Object v1_13 = v11_0;
                                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0));
                                                v12_1 = v1_13;
                                                v11_3 = v2_2;
                                                v2_1 = v14;
                                                v2_1.a = v12_1;
                                                v2_1.b = v11_3;
                                                v2_1.c = v4_1;
                                                v2_1.f = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                } else {
                                                }
                                            } else {
                                                v14.a = v11_0;
                                                v14.b = v2_2;
                                                v14.c = v4_1;
                                                v14.f = 6;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_12, 0, 0, v14, 2, 0) != v3_1) {
                                                    v12_1 = v11_0;
                                                    v11_3 = v2_2;
                                                    v2_1 = v14;
                                                    com.yunke.util.LogUtils.a.c("---点击关闭---");
                                                } else {
                                                }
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
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                int v4_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_12 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                v4_4 = v1_11;
                v1_24 = v4_3;
                break;
            case 2:
                v4_1 = v2_1.c;
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 3:
                v4_1 = v2_1.c;
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 4:
            case 7:
                v4_1 = v2_1.c;
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 5:
                v4_1 = v2_1.c;
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 6:
                v4_1 = v2_1.c;
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object q(com.yunke.repository.db.table.AppInstanceModel p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$n(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object s(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public final Object t(String p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$o)) {
            v2_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$o(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$o) p20);
            com.yunke.helper.utils.WindowConsoleLogUtils v3_19 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$o) p20).e;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$o) p20).e = (v3_19 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$o v6 = v2_1;
        com.yunke.helper.utils.WindowConsoleLogUtils v1_3;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_6;
        int v14_1;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_11;
        com.yunke.helper.utils.WindowConsoleLogUtils v1_22;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_2;
        long v9_0;
        int v4_6;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_3;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_8;
        int v4_2;
        com.yunke.helper.utils.WindowConsoleLogUtils v1_38;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_9;
        int v5_5;
        com.yunke.helper.utils.WindowConsoleLogUtils v1_1 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6.a = this;
                v1_38 = p19;
                v6.b = p19;
                v6.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                    v5_5 = this;
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_0 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("弹幕输入框").w0(1);
                    v6.a = v5_5;
                    v6.b = v1_38;
                    v6.e = 2;
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_1 = v3_0.l0(2000, v6);
                    if (v3_1 != v2_2) {
                        v3_2 = v1_38;
                        v1_1 = v3_1;
                        com.yunke.helper.utils.WindowConsoleLogUtils v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_2 != null) {
                            v3_3 = v1_2;
                            v1_3 = v3_2;
                            v14_1 = v5_5;
                            if (v3_3 != null) {
                                if (v3_3.isEnabled()) {
                                    v6.a = v14_1;
                                    v6.b = v1_3;
                                    v6.e = 4;
                                    v9_0 = 2000;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_6 = v1_3;
                                        v4_6 = v14_1;
                                        v6.a = v4_6;
                                        v6.b = v3_6;
                                        v6.e = 5;
                                        if (v4_6.w(v9_0, v6) != v2_2) {
                                            v6.a = v4_6;
                                            v6.b = v3_6;
                                            v6.e = 6;
                                            if (v4_6.i(v6) != v2_2) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_14 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                v6.a = v4_6;
                                                v6.b = v3_6;
                                                v6.e = 7;
                                                v1_1 = v1_14.l0(v9_0, v6);
                                                if (v1_1 != v2_2) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_15 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                    if (v1_15 != null) {
                                                        v1_15.K0(v3_6, 0);
                                                        v6.a = v4_6;
                                                        v6.b = 0;
                                                        v6.e = 8;
                                                        if (v4_6.w(1500, v6) != v2_2) {
                                                            v3_8 = v4_6;
                                                            com.yunke.helper.utils.WindowConsoleLogUtils v1_20 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/player_input_send").w0(1);
                                                            v6.a = v3_8;
                                                            v6.e = 9;
                                                            v1_1 = v1_20.l0(v9_0, v6);
                                                            if (v1_1 != v2_2) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_21 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                if (v1_21 != null) {
                                                                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                    v6.a = v3_8;
                                                                    v6.b = v1_21;
                                                                    v6.e = 11;
                                                                    if (v3_8.w(1500, v6) != v2_2) {
                                                                        v3_9 = v1_21;
                                                                        v1_22 = v3_8;
                                                                        v6.a = v1_22;
                                                                        v6.b = 0;
                                                                        v6.e = 12;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6, 2, 0) != v2_2) {
                                                                            v3_11 = v1_22;
                                                                            v6.a = 0;
                                                                            v6.e = 13;
                                                                            if (v3_11.w(1500, v6) != v2_2) {
                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "弹幕发送完成");
                                                                                return 0;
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
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                    v6.a = 0;
                                                                    v6.e = 10;
                                                                    if (v3_8.w(1000, v6) != v2_2) {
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
                                                        return "没找到输入框";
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
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("弹幕按钮不能点击");
                                    return "弹幕按钮不能点击";
                                }
                            } else {
                                return "没找到弹幕按钮";
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils v1_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("点我发弹幕").w0(1);
                            v6.a = v5_5;
                            v6.b = v3_2;
                            v6.e = 3;
                            v1_1 = v1_7.l0(2000, v6);
                            if (v1_1 != v2_2) {
                                v4_2 = v5_5;
                                v3_3 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                v1_3 = v3_2;
                                v14_1 = v4_2;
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
                com.yunke.helper.utils.WindowConsoleLogUtils v3_24 = ((String) v6.b);
                v5_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_38 = v3_24;
                break;
            case 2:
                v3_2 = ((String) v6.b);
                v5_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_2 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_6 = ((String) v6.b);
                v4_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 2000;
                break;
            case 5:
                v3_6 = ((String) v6.b);
                v4_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 2000;
                break;
            case 6:
                v3_6 = ((String) v6.b);
                v4_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 2000;
                break;
            case 7:
                v3_6 = ((String) v6.b);
                v4_6 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 2000;
                break;
            case 8:
                v3_8 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_0 = 2000;
                break;
            case 9:
                v3_8 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v3_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                int v4_18 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_22 = v4_18;
                break;
            case 12:
                v3_11 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.ui.windows.Windows.a.d0(1);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "弹幕发送完成");
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没找到发送按钮";
    }

    public final Object u(String p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$p)) {
            v2_1 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$p(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$p) p22);
            Object v3_45 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$p) p22).f;
            if ((v3_45 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$p) p22).f = (v3_45 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$p v6 = v2_1;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v11_0;
        Object v3_10;
        Object v4_15;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v11_2;
        Object v3_12;
        Object v3_31;
        com.yunke.rpa.uni.UiObject v1_14;
        Object v3_33;
        long v13_0;
        com.yunke.helper.ui.windows.Windows v10_2;
        Object v3_37;
        com.yunke.rpa.uni.UiObject v1_1;
        int v15_0;
        com.yunke.rpa.uni.UiObject v1_2;
        com.yunke.helper.ui.windows.Windows v10_4;
        Object v3_39;
        Object v4_8;
        com.yunke.helper.ui.windows.Windows v10_5;
        com.yunke.rpa.uni.UiObject v1_4;
        Object v3_23;
        Object v3_24;
        int v9_1;
        com.yunke.rpa.uni.UiObject v1_27;
        com.yunke.rpa.uni.UiObject v1_3 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6.a = this;
                v1_2 = p21;
                v6.b = p21;
                v6.f = 1;
                if (this.w(1500, v6) != v2_2) {
                    v10_4 = this;
                    Object v3_8 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v6.a = v10_4;
                    v6.b = v1_2;
                    v6.f = 2;
                    Object v3_9 = v3_8.l0(2000, v6);
                    if (v3_9 != v2_2) {
                        v11_0 = v10_4;
                        v10_2 = v1_2;
                        v1_3 = v3_9;
                        v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                        if (v1_4 != null) {
                            v3_10 = "android.widget.EditText";
                            v15_0 = 1;
                            v13_0 = 2000;
                            v11_2 = v10_2;
                            v10_5 = v11_0;
                            v6.a = v10_5;
                            v6.b = v11_2;
                            v6.c = v1_4;
                            v6.f = 6;
                            v3_24 = v1_4;
                            v1_14 = v3_10;
                            if (com.yunke.rpa.uni.UiObject.B(v3_24, 0, 0, v6, 2, 0) != v2_2) {
                                Object v4_14 = com.yunke.helper.script.Script.a.n();
                                Object v3_25 = v3_24.R();
                                int v5_13 = new StringBuilder();
                                v5_13.append("edit0---");
                                v5_13.append(v3_25);
                                com.yunke.util.j.a(v4_14, v5_13.toString());
                                v6.a = v10_5;
                                v6.b = v11_2;
                                v6.c = 0;
                                v6.f = 7;
                                if (v10_5.w(4000, v6) != v2_2) {
                                    v4_15 = v10_5;
                                    v3_31 = v11_2;
                                    com.yunke.rpa.uni.UiObject v1_16 = com.yunke.rpa.api.By.a.q(v1_14).w0(v15_0);
                                    v6.a = v4_15;
                                    v6.b = v3_31;
                                    v6.f = 8;
                                    v1_3 = v1_16.l0(v13_0, v6);
                                    if (v1_3 != v2_2) {
                                        com.yunke.rpa.uni.UiObject v1_17 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                        if (v1_17 != null) {
                                            v1_17.K0(v3_31, 0);
                                            Object v3_35 = com.yunke.helper.script.Script.a.n();
                                            com.yunke.rpa.uni.UiObject v1_18 = v1_17.R();
                                            int v5_18 = new StringBuilder();
                                            v5_18.append("edit1---");
                                            v5_18.append(v1_18);
                                            com.yunke.util.j.a(v3_35, v5_18.toString());
                                            v6.a = v4_15;
                                            v6.b = 0;
                                            v6.f = 9;
                                            if (v4_15.w(v13_0, v6) != v2_2) {
                                                v3_37 = v4_15;
                                                com.yunke.rpa.uni.UiObject v1_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发布").w0(v15_0);
                                                v6.a = v3_37;
                                                v6.f = 10;
                                                v1_3 = v1_25.l0(v13_0, v6);
                                                if (v1_3 != v2_2) {
                                                    com.yunke.rpa.uni.UiObject v1_26 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                    if (v1_26 != null) {
                                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                        v6.a = v3_37;
                                                        v6.b = v1_26;
                                                        v6.f = 11;
                                                        if (v3_37.w(1500, v6) != v2_2) {
                                                            v3_39 = v1_26;
                                                            v1_27 = v3_37;
                                                            v6.a = v1_27;
                                                            v9_1 = 0;
                                                            v6.b = 0;
                                                            v6.f = 12;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_39, 0, 0, v6, 2, 0) != v2_2) {
                                                                v3_33 = v1_27;
                                                                v6.a = v9_1;
                                                                v6.f = 13;
                                                                if (v3_33.w(3000, v6) != v2_2) {
                                                                    com.yunke.helper.ui.windows.Windows.a.d0(v15_0);
                                                                    return v9_1;
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return "没找到发布";
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "没找到";
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject v1_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1), 0, 1, 0);
                            if (v1_8 == null) {
                                v3_12 = 0;
                            } else {
                                Object v3_14 = new java.util.ArrayList();
                                com.yunke.rpa.uni.UiObject v1_9 = v1_8.iterator();
                                while (v1_9.hasNext()) {
                                    int v5_21 = v1_9.next();
                                    if (!android.text.TextUtils.isEmpty(((com.yunke.rpa.uni.UiObject) v5_21).Q0())) {
                                        v3_14.add(v5_21);
                                    }
                                }
                                Object v3_16;
                                com.yunke.rpa.uni.UiObject v1_10 = v3_14.iterator();
                                if (v1_10.hasNext()) {
                                    v3_16 = v1_10.next();
                                    if (v1_10.hasNext()) {
                                        int v5_4 = ((com.yunke.rpa.uni.UiObject) v3_16).l().bottom;
                                        do {
                                            Object v17_0 = v1_10.next();
                                            long v7_1 = ((com.yunke.rpa.uni.UiObject) v17_0).l().bottom;
                                            if (v5_4 < v7_1) {
                                                v5_4 = v7_1;
                                                v3_16 = v17_0;
                                            }
                                        } while(v1_10.hasNext());
                                    }
                                } else {
                                    v3_16 = 0;
                                }
                                v3_12 = ((com.yunke.rpa.uni.UiObject) v3_16);
                            }
                            if (v3_12 != null) {
                                v6.a = v11_0;
                                v6.b = v10_2;
                                v6.c = v3_12;
                                v6.f = 3;
                                v1_1 = "android.widget.EditText";
                                v13_0 = 2000;
                                v15_0 = 1;
                                if (com.yunke.rpa.uni.UiObject.B(v3_12, 0, 0, v6, 2, 0) != v2_2) {
                                    Object v4_3 = com.yunke.helper.script.Script.a.n();
                                    Object v3_18 = v3_12.Q0();
                                    int v5_7 = new StringBuilder();
                                    v5_7.append("edit0-fallback---");
                                    v5_7.append(v3_18);
                                    com.yunke.util.j.a(v4_3, v5_7.toString());
                                    v6.a = v11_0;
                                    v6.b = v10_2;
                                    v6.c = 0;
                                    v6.f = 4;
                                    if (v11_0.w(4000, v6) != v2_2) {
                                        v3_23 = v10_2;
                                        v10_5 = v11_0;
                                        Object v4_7 = com.yunke.rpa.api.By.a.q(v1_1).w0(v15_0);
                                        v6.a = v10_5;
                                        v6.b = v3_23;
                                        v6.f = 5;
                                        v4_8 = v4_7.l0(v13_0, v6);
                                        if (v4_8 != v2_2) {
                                            Object v4_9 = ((com.yunke.rpa.uni.UiObject) v4_8);
                                            if (v4_9 != null) {
                                                v11_2 = v3_23;
                                                v3_10 = v1_1;
                                                v1_4 = v4_9;
                                            } else {
                                                return "没找到";
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return "没找到输入框";
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Object v3_3 = ((String) v6.b);
                v10_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_2 = v3_3;
                break;
            case 2:
                Object v3_1 = ((String) v6.b);
                com.yunke.helper.ui.windows.Windows v10_1 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v11_0 = v10_1;
                v10_2 = v3_1;
                break;
            case 3:
                v3_12 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v10_2 = ((String) v6.b);
                v11_0 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = "android.widget.EditText";
                v15_0 = 1;
                v13_0 = 2000;
                break;
            case 4:
                v3_23 = ((String) v6.b);
                v10_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = "android.widget.EditText";
                v15_0 = 1;
                v13_0 = 2000;
                break;
            case 5:
                v3_23 = ((String) v6.b);
                v10_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_8 = v1_3;
                v1_1 = "android.widget.EditText";
                v15_0 = 1;
                v13_0 = 2000;
                break;
            case 6:
                v3_24 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v11_2 = ((String) v6.b);
                v10_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_14 = "android.widget.EditText";
                v15_0 = 1;
                v13_0 = 2000;
                break;
            case 7:
                v3_31 = ((String) v6.b);
                com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v11_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_14 = "android.widget.EditText";
                v15_0 = 1;
                v13_0 = 2000;
                v4_15 = v11_4;
                break;
            case 8:
                v3_31 = ((String) v6.b);
                v4_15 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = 1;
                v13_0 = 2000;
                break;
            case 9:
                v3_37 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = 1;
                v13_0 = 2000;
                break;
            case 10:
                v3_37 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = 1;
                break;
            case 11:
                v3_39 = ((com.yunke.rpa.uni.UiObject) v6.b);
                Object v4_25 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_27 = v4_25;
                v15_0 = 1;
                break;
            case 12:
                v3_33 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = 1;
                v9_1 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = 1;
                v9_1 = 0;
                com.yunke.helper.ui.windows.Windows.a.d0(v15_0);
                return v9_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object v(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$q)) {
            v0_4 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$q(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$q) p15);
            Object v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$q) p15).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$q) p15).d = (v1_3 - -2147483648);
            }
        }
        Object v1_9;
        Object v15_9;
        Object v1_4;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$q v4 = v0_4;
        Object v15_4 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_4);
            Object v15_8 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/frame_share").z("分享").w0(1);
            v4.a = this;
            v4.d = 1;
            v15_4 = v15_8.l0(2000, v4);
            if (v15_4 != v0_2) {
                v1_4 = this;
                v15_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                if (v15_9 != null) {
                    Object v1_7 = v15_9;
                    Object v15_14 = v1_4;
                    if (v1_7 != null) {
                        v4.a = v15_14;
                        v4.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_2) {
                            v1_9 = v15_14;
                            v4.a = v1_9;
                            v4.d = 4;
                            if (v1_9.w(2000, v4) != v0_2) {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v4.a = 0;
                                v4.d = 5;
                                if (v1_9.w(2000, v4) == v0_2) {
                                    return v0_2;
                                }
                            }
                        }
                    } else {
                        return "没找到分享";
                    }
                } else {
                    Object v15_13 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("分享").w0(1);
                    v4.a = v1_4;
                    v4.d = 2;
                    v15_4 = v15_13.l0(2000, v4);
                    if (v15_4 != v0_2) {
                        v15_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
            } else {
                if (v1_1 == 2) {
                    v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_4);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v15_4);
                    } else {
                        if (v1_1 == 4) {
                            v1_9 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v15_4);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object w(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$r v0_2;
        if (!(p7 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$r)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$r(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$r) p7);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$r) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$r) p7).c = (v1_2 - -2147483648);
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

    public final Object x(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$s)) {
            v0_4 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$s(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$s) p14);
            Object v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$s) p14).e;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$s) p14).e = (v1_3 - -2147483648);
            }
        }
        Object v1_10;
        Object v1_7;
        com.yunke.helper.ui.windows.Windows v14_10;
        Object v1_4;
        com.yunke.helper.ui.windows.Windows v14_14;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$s v4 = v0_4;
        com.yunke.helper.ui.windows.Windows v14_5 = v4.c;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_5);
            com.yunke.helper.ui.windows.Windows v14_9 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("投稿").w0(1);
            v4.a = this;
            v4.e = 1;
            v14_5 = v14_9.l0(2000, v4);
            if (v14_5 != v0_2) {
                v1_4 = this;
                v14_10 = ((com.yunke.rpa.uni.UiObject) v14_5);
                if (v14_10 != null) {
                    v1_7 = v14_10;
                    v14_14 = v1_4;
                    if (v1_7 != null) {
                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                        v4.a = v14_14;
                        v4.b = v1_7;
                        v4.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                            v4.a = v14_14;
                            v4.b = 0;
                            v4.e = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_2) {
                                v1_10 = v14_14;
                                v4.a = 0;
                                v4.e = 5;
                                if (v1_10.w(2000, v4) == v0_2) {
                                    return v0_2;
                                }
                            }
                        }
                    } else {
                        return "没找到主页";
                    }
                } else {
                    com.yunke.helper.ui.windows.Windows v14_13 = com.yunke.rpa.api.By.a.R0("投稿").w0(1);
                    v4.a = v1_4;
                    v4.e = 2;
                    v14_5 = v14_13.l0(2000, v4);
                    if (v14_5 != v0_2) {
                        v14_10 = ((com.yunke.rpa.uni.UiObject) v14_5);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_5);
            } else {
                if (v1_1 == 2) {
                    v1_4 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v14_5);
                } else {
                    if (v1_1 == 3) {
                        v1_7 = ((com.yunke.rpa.uni.UiObject) v4.b);
                        Object v2_5 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v14_5);
                        v14_14 = v2_5;
                    } else {
                        if (v1_1 == 4) {
                            v1_10 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v14_5);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_5);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.windows.Windows.a.d0(1);
        return 0;
    }

    public final Object y(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$t)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$t(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$t) p14);
            Object v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$t) p14).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$t) p14).c = (v1_3 - -2147483648);
            }
        }
        Boolean v14_6;
        Boolean v14_10;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$t v4 = v0_3;
        Boolean v14_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v4.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                Boolean v14_5 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("首页");
                v4.c = 2;
                v14_1 = v14_5.l0(10, v4);
                if (v14_1 != v0_1) {
                    v14_6 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    if (v14_6 != null) {
                        Object v1_5 = v14_6;
                        if (v1_5 == null) {
                            v14_10 = 0;
                        } else {
                            v4.c = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) != v0_1) {
                                v4.c = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                    v14_10 = kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_1;
                                }
                            }
                        }
                    } else {
                        Boolean v14_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页");
                        v4.c = 3;
                        v14_1 = v14_9.l0(10, v4);
                        if (v14_1 != v0_1) {
                            v14_6 = ((com.yunke.rpa.uni.UiObject) v14_1);
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_1);
                            }
                        }
                    }
                }
            }
        }
        if (v14_10 != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object z(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$u)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$u(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$u) p14);
            Object v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$u) p14).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$u) p14).c = (v1_3 - -2147483648);
            }
        }
        Boolean v14_10;
        Boolean v14_6;
        com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript$u v4 = v0_3;
        Boolean v14_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v4.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                Boolean v14_5 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("我的");
                v4.c = 2;
                v14_1 = v14_5.l0(10, v4);
                if (v14_1 != v0_1) {
                    v14_6 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    if (v14_6 != null) {
                        Object v1_5 = v14_6;
                        if (v1_5 == null) {
                            v14_10 = 0;
                        } else {
                            v4.c = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) != v0_1) {
                                v4.c = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                    v14_10 = kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_1;
                                }
                            }
                        }
                    } else {
                        Boolean v14_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我的");
                        v4.c = 3;
                        v14_1 = v14_9.l0(10, v4);
                        if (v14_1 != v0_1) {
                            v14_6 = ((com.yunke.rpa.uni.UiObject) v14_1);
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_1);
                            }
                        }
                    }
                }
            }
        }
        if (v14_10 != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }
}
