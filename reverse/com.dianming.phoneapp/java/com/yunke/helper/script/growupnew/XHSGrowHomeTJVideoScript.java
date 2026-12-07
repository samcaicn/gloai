package com.yunke.helper.script.growupnew;
public final class XHSGrowHomeTJVideoScript {
    public static final com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript a;
    private static java.util.List b;
    private static int c;
    private static int d;
    private static String e;
    private static int f;
    public static final int g;

    static XHSGrowHomeTJVideoScript()
    {
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.a = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript();
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.b = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.e = "";
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g = 8;
        return;
    }

    private XHSGrowHomeTJVideoScript()
    {
        return;
    }

    private final com.yunke.rpa.uni.UiObject c(java.util.List p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            Object v1_5 = new java.util.ArrayList();
            com.yunke.rpa.uni.UiObject v6_5 = p6.iterator();
            while (v6_5.hasNext()) {
                int v2_8 = ((com.yunke.rpa.uni.UiObject) v6_5.next());
                if (!android.text.TextUtils.isEmpty(v2_8.F())) {
                    boolean v3_4 = v2_8.l();
                    v1_5.add(new kotlin.Pair(v2_8, Integer.valueOf((v3_4.width() * v3_4.height()))));
                }
            }
            if (!v1_5.isEmpty()) {
                Object v1_1;
                com.yunke.rpa.uni.UiObject v6_2 = v1_5.iterator();
                if (v6_2.hasNext()) {
                    v1_1 = v6_2.next();
                    if (v6_2.hasNext()) {
                        int v2_6 = ((Number) ((kotlin.Pair) v1_1).getSecond()).intValue();
                        do {
                            boolean v3_0 = v6_2.next();
                            int v4_4 = ((Number) ((kotlin.Pair) v3_0).getSecond()).intValue();
                            if (v2_6 < v4_4) {
                                v1_1 = v3_0;
                                v2_6 = v4_4;
                            }
                        } while(v6_2.hasNext());
                    }
                } else {
                    v1_1 = 0;
                }
                Object v1_3 = ((kotlin.Pair) v1_1);
                if (v1_3 != null) {
                    return ((com.yunke.rpa.uni.UiObject) v1_3.getFirst());
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    private static final boolean g(long p2, int p4)
    {
        if ((System.currentTimeMillis() - p2) < ((long) p4)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static final long h(long p2, int p4)
    {
        return kotlin.ranges.RangesKt.coerceAtLeast((((long) p4) - (System.currentTimeMillis() - p2)), 0);
    }

    private final int k(String p21, com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p22)
    {
        if (!android.text.TextUtils.isEmpty(p21)) {
            String v12;
            int v13;
            if (!kotlin.text.StringsKt.contains$default(p21, "直播", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.contains$default(p21, "笔记", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p21, "视频", 0, 2, 0)) {
                        v12 = "1";
                        v13 = -1;
                    } else {
                        v13 = 3;
                        v12 = "1";
                    }
                } else {
                    v12 = "3";
                    v13 = 3;
                }
            } else {
                v12 = "2";
                v13 = 2;
            }
            String v2_1;
            String v5_2;
            String v2_24 = kotlin.text.StringsKt.indexOf$default(p21, "来自", 0, 0, 6, 0);
            if (v2_24 <= null) {
                v5_2 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("^(笔记|视频|直播)\\s+").replace(kotlin.text.StringsKt.trim(p21).toString(), "")).toString();
                v2_1 = "";
            } else {
                String v5_6 = p21.substring(0, v2_24);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "this as java.lang.String…ing(startIndex, endIndex)");
                v5_2 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("^(笔记|视频|直播)\\s+").replace(kotlin.text.StringsKt.trim(v5_6).toString(), "")).toString();
                String v2_31 = p21.substring((v2_24 + 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_31, "this as java.lang.String).substring(startIndex)");
                String v14 = kotlin.text.StringsKt.trim(v2_31).toString();
                String v2_35 = kotlin.text.Regex.find$default(new kotlin.text.Regex("^(.+?)\\s+(\\d+[\\.\\d]*[万千]?[人]?[观看赞收藏]*)"), v14, 0, 2, 0);
                if (v2_35 == null) {
                    String v2_36 = kotlin.text.StringsKt.indexOf$default(v14, " ", 0, 0, 6, 0);
                    if (v2_36 <= null) {
                        v2_1 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\s*\\d+[\\.\\d]*[万千]?[人]?[观看赞收藏]*$").replace(v14, "")).toString();
                        if (android.text.TextUtils.isEmpty(v2_1)) {
                            v2_1 = kotlin.text.StringsKt.trim(v14).toString();
                        }
                    } else {
                        String v2_3 = v14.substring(0, v2_36);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "this as java.lang.String…ing(startIndex, endIndex)");
                        v2_1 = kotlin.text.StringsKt.trim(v2_3).toString();
                    }
                } else {
                    v2_1 = kotlin.text.StringsKt.trim(((String) v2_35.getGroupValues().get(1))).toString();
                }
            }
            if (android.text.TextUtils.isEmpty(v5_2)) {
                v5_2 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("^(笔记|视频|直播)\\s+").replace(kotlin.text.StringsKt.trim(p21).toString(), "")).toString();
            }
            com.yunke.helper.script.Script v3_2 = com.yunke.helper.script.Script.a;
            String v4_0 = v3_2.n();
            String v6_6 = new StringBuilder();
            v6_6.append("title");
            v6_6.append(v5_2);
            com.yunke.util.j.a(v4_0, v6_6.toString());
            p22.setTitle(v5_2);
            p22.setThirdUserNickname(v2_1);
            p22.setContentType(v12);
            String v0_2 = new StringBuilder();
            v0_2.append(v2_1);
            v0_2.append(v5_2);
            v0_2.append(v12);
            String v0_3 = v0_2.toString();
            if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.b.contains(v0_3)) {
                com.yunke.util.j.a(v3_2.n(), "查看过了");
                return -1;
            } else {
                com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.b.add(v0_3);
                return v13;
            }
        } else {
            return -1;
        }
    }

    public final Object a(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$a)) {
            v0_3 = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$a(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$a) p9);
            long v1_6 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$a) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$a) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$a v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("关闭").w0(1);
            v4.c = 1;
            v9_1 = v9_5.l0(3000, v4);
            if (v9_1 != v0_1) {
                long v1_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_5 != 0) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object b(kotlin.coroutines.Continuation p26)
    {
        String v1_1;
        Object v2_0;
        if (!(p26 instanceof com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$b)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$b(this, p26);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$b) p26);
            Object v2_19 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$b) p26).l;
            if ((v2_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$b) p26).l = (v2_19 - -2147483648);
                v2_0 = this;
            }
        }
        int v14_6;
        int v13_2;
        int v14_7;
        int v13_3;
        int v14_8;
        int v7_1;
        Object v0_26;
        int v7_2;
        int v8_2;
        int v15_0;
        int v5_1;
        int v13_9;
        int v8_4;
        Object v2_8;
        int v15_2;
        int v5_2;
        int v13_10;
        int v12_2;
        int v10_3;
        int v8_6;
        int v15_4;
        int v5_4;
        int v13_12;
        int v4_1;
        int v12_4;
        int v15_5;
        int v8_8;
        int v10_5;
        Object v0_34;
        int v4_3;
        int v8_9;
        int v14_1;
        int v12_7;
        int v4_5;
        int v17_0;
        int v14_4;
        int v4_7;
        Object v0_2;
        Object v0_1 = v1_1.j;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v9_0 = "";
        int v11_0 = 0;
        switch (v1_1.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_2 = v2_0;
                v4_7 = 0;
                int v5_8 = com.yunke.helper.script.Script.a;
                if (!v5_8.h()) {
                    v1_1.a = v0_2;
                    v1_1.b = v11_0;
                    v1_1.c = v11_0;
                    v1_1.d = v11_0;
                    v1_1.e = v11_0;
                    v1_1.f = v4_7;
                    v1_1.l = 1;
                    int v5_10 = v0_2.d(v1_1);
                    if (v5_10 != v3_0) {
                        v5_4 = v0_2;
                        v0_1 = v5_10;
                        if (!((Boolean) v0_1).booleanValue()) {
                            v1_1.a = v5_4;
                            v1_1.f = v4_7;
                            v1_1.l = 2;
                            v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.J(v1_1);
                            if (v0_1 != v3_0) {
                                if (!((Boolean) v0_1).booleanValue()) {
                                    v1_1.a = v5_4;
                                    v1_1.f = v4_7;
                                    v1_1.l = 3;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("开始查看内容", v1_1) != v3_0) {
                                        v1_1.a = v5_4;
                                        v1_1.f = v4_7;
                                        v1_1.l = 4;
                                        v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.w(v1_1);
                                        if (v0_1 != v3_0) {
                                            Object v0_11 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                            if (v0_11 != null) {
                                                v8_6 = v0_11;
                                                v10_5 = v5_4;
                                                v5_2 = v0_11.p();
                                                v7_2 = v4_7;
                                                v4_3 = 0;
                                                if (v4_3 >= v5_2) {
                                                    v17_0 = v9_0;
                                                    int v5 = 3;
                                                    int v16 = 1;
                                                    v4_7 = v7_2;
                                                    v0_2 = v10_5;
                                                } else {
                                                    v1_1.a = v10_5;
                                                    v1_1.b = v8_6;
                                                    v1_1.c = v11_0;
                                                    v1_1.d = v11_0;
                                                    v1_1.e = v11_0;
                                                    v1_1.f = v7_2;
                                                    v1_1.g = v5_2;
                                                    v1_1.h = v4_3;
                                                    v1_1.l = 5;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                        v1_1.a = v10_5;
                                                        v1_1.b = v8_6;
                                                        v1_1.f = v7_2;
                                                        v1_1.g = v5_2;
                                                        v1_1.h = v4_3;
                                                        v1_1.l = 6;
                                                        v0_1 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v1_1);
                                                        if (v0_1 != v3_0) {
                                                            v12_4 = v10_5;
                                                            v10_3 = v8_6;
                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                v8_4 = v10_3.o(v4_3);
                                                                if (v8_4 != 0) {
                                                                    if (v8_4.isVisibleToUser()) {
                                                                        v1_1.a = v12_4;
                                                                        v1_1.b = v10_3;
                                                                        v1_1.c = v8_4;
                                                                        v1_1.f = v7_2;
                                                                        v1_1.g = v5_2;
                                                                        v1_1.h = v4_3;
                                                                        v1_1.l = 9;
                                                                        v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.E(v1_1);
                                                                        if (v0_1 != v3_0) {
                                                                            Object v0_19 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_1);
                                                                            v1_1.a = v12_4;
                                                                            v1_1.b = v10_3;
                                                                            v1_1.c = v8_4;
                                                                            v1_1.d = v0_19;
                                                                            v1_1.f = v7_2;
                                                                            v1_1.g = v5_2;
                                                                            v1_1.h = v4_3;
                                                                            v1_1.l = 10;
                                                                            int v13_6 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.D(v1_1);
                                                                            if (v13_6 != v3_0) {
                                                                                v8_2 = v4_3;
                                                                                v4_1 = v12_4;
                                                                                v12_2 = v5_2;
                                                                                v5_1 = v8_4;
                                                                                v15_0 = v0_19;
                                                                                v0_1 = v13_6;
                                                                                v13_2 = v7_2;
                                                                                v7_1 = v10_3;
                                                                                v14_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v0_1);
                                                                                Object v0_23 = v5_1.I(com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").w0(1));
                                                                                if ((v0_23 != null) && (!v0_23.isEmpty())) {
                                                                                    int v10_10 = com.yunke.helper.script.Script.a;
                                                                                    int v11_1 = v10_10.n();
                                                                                    Object v2_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_23.size());
                                                                                    v17_0 = v9_0;
                                                                                    int v9_2 = new StringBuilder();
                                                                                    com.yunke.rpa.api.By v18_0 = v10_10;
                                                                                    v9_2.append("baseFrameLayoutView");
                                                                                    v9_2.append(v2_2);
                                                                                    com.yunke.util.j.a(v11_1, v9_2.toString());
                                                                                    Object v0_24 = v4_1.c(v0_23);
                                                                                    if (v0_24 == null) {
                                                                                        v5 = 3;
                                                                                        v15_2 = v4_1;
                                                                                        v14_1 = v7_1;
                                                                                        v4_3 = v8_2;
                                                                                        v1_1.a = v15_2;
                                                                                        v1_1.b = v14_1;
                                                                                        v1_1.c = 0;
                                                                                        v1_1.d = 0;
                                                                                        v1_1.f = 1;
                                                                                        v1_1.g = v12_2;
                                                                                        v1_1.h = v4_3;
                                                                                        v1_1.l = 19;
                                                                                        v0_1 = v15_2.d(v1_1);
                                                                                        if (v0_1 != v3_0) {
                                                                                            v13_3 = 1;
                                                                                            if (!((Boolean) v0_1).booleanValue()) {
                                                                                                v7_2 = v13_3;
                                                                                                v8_6 = v14_1;
                                                                                                v10_5 = v15_2;
                                                                                                v11_0 = 0;
                                                                                                v4_3++;
                                                                                                v5_2 = v12_2;
                                                                                                v9_0 = v17_0;
                                                                                            } else {
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到数量了");
                                                                                                return v17_0;
                                                                                            }
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                        v17_0 = v9_0;
                                                                                        v8_6 = v10_3;
                                                                                        v10_5 = v12_4;
                                                                                        int v9 = 0;
                                                                                        v12_2 = v5_2;
                                                                                    } else {
                                                                                        Object v0_25 = v0_24.F();
                                                                                        if (v0_25 == null) {
                                                                                            v0_25 = v17_0;
                                                                                        }
                                                                                        Object v2_4 = v18_0.n();
                                                                                        int v9_4 = new StringBuilder();
                                                                                        v9_4.append("找到FrameLayout desc: ");
                                                                                        v9_4.append(v0_25);
                                                                                        com.yunke.util.j.a(v2_4, v9_4.toString());
                                                                                        v0_26 = v4_1.k(v0_25, v14_4);
                                                                                        if (v0_26 >= null) {
                                                                                            if (v0_26 != 2) {
                                                                                                v8_8 = v4_1;
                                                                                                v4_3 = v8_2;
                                                                                                v13_10 = v14_4;
                                                                                                v14_7 = v15_0;
                                                                                                v15_4 = v7_1;
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("开始查看内容，准备进行操作");
                                                                                                if ((!v5_1.isClickable()) || (!v5_1.isEnabled())) {
                                                                                                    com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, v5_1.unwrap(), 0, 0, 4, 0);
                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clickedItem---clicks");
                                                                                                } else {
                                                                                                    com.yunke.rpa.uni.UiObject.u(v5_1, 0, 0, 2, 0);
                                                                                                }
                                                                                                com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.c = (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.c + 1);
                                                                                                if (v0_26 == 1) {
                                                                                                    v5 = 3;
                                                                                                    v1_1.a = v8_8;
                                                                                                    v1_1.b = v15_4;
                                                                                                    v1_1.c = v14_7;
                                                                                                    v1_1.d = v13_10;
                                                                                                    v1_1.e = 0;
                                                                                                    v1_1.f = v12_2;
                                                                                                    v1_1.g = v4_3;
                                                                                                    v1_1.l = 16;
                                                                                                    if (v8_8.j(v13_10, v1_1) == v3_0) {
                                                                                                        return v3_0;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v0_26 == 2) {
                                                                                                        v1_1.a = v8_8;
                                                                                                        v1_1.b = v15_4;
                                                                                                        v1_1.c = v14_7;
                                                                                                        v1_1.d = v13_10;
                                                                                                        v1_1.e = 0;
                                                                                                        v1_1.f = v12_2;
                                                                                                        v1_1.g = v4_3;
                                                                                                        v1_1.l = 15;
                                                                                                        if (v8_8.i(v13_10, v1_1) == v3_0) {
                                                                                                            return v3_0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (v0_26 == 3) {
                                                                                                            v1_1.a = v8_8;
                                                                                                            v1_1.b = v15_4;
                                                                                                            v1_1.c = v14_7;
                                                                                                            v1_1.d = v13_10;
                                                                                                            v1_1.e = 0;
                                                                                                            v1_1.f = v12_2;
                                                                                                            v1_1.g = v4_3;
                                                                                                            v1_1.l = 17;
                                                                                                            if (v8_8.f(v13_10, v1_1) != v3_0) {
                                                                                                                v0_34 = v14_7;
                                                                                                                v14_8 = v15_4;
                                                                                                                v15_5 = v8_8;
                                                                                                                int v7_15 = new java.util.ArrayList();
                                                                                                                v7_15.add(v13_10);
                                                                                                                v0_34.setLogs(v7_15);
                                                                                                                v1_1.a = v15_5;
                                                                                                                v1_1.b = v14_8;
                                                                                                                v1_1.c = 0;
                                                                                                                v1_1.d = 0;
                                                                                                                v1_1.e = 0;
                                                                                                                v1_1.f = v12_2;
                                                                                                                v1_1.g = v4_3;
                                                                                                                v1_1.l = 18;
                                                                                                                if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.O(v0_34, v1_1) != v3_0) {
                                                                                                                    v13_9 = v14_8;
                                                                                                                    v14_6 = v15_5;
                                                                                                                    v15_2 = v14_6;
                                                                                                                    v14_1 = v13_9;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        v11_0 = 0;
                                                                                                        v10_5 = v4_1;
                                                                                                        v4_3 = v8_2;
                                                                                                        v8_6 = v7_1;
                                                                                                        v7_2 = v13_2;
                                                                                                    }
                                                                                                }
                                                                                                v15_5 = v8_8;
                                                                                                v8_9 = v12_2;
                                                                                                v12_7 = v13_10;
                                                                                                v13_12 = v14_7;
                                                                                                v14_8 = v15_4;
                                                                                                v0_34 = v13_12;
                                                                                                v13_10 = v12_7;
                                                                                                v12_2 = v8_9;
                                                                                            } else {
                                                                                                v1_1.a = v4_1;
                                                                                                v1_1.b = v7_1;
                                                                                                v1_1.c = v5_1;
                                                                                                v1_1.d = v15_0;
                                                                                                v1_1.e = v14_4;
                                                                                                v1_1.f = v13_2;
                                                                                                v1_1.g = v12_2;
                                                                                                v1_1.h = v8_2;
                                                                                                v1_1.i = v0_26;
                                                                                                v1_1.l = 13;
                                                                                                Object v2_7 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.H(v1_1);
                                                                                                if (v2_7 != v3_0) {
                                                                                                    v2_8 = v0_26;
                                                                                                    v0_1 = v2_7;
                                                                                                    if (((Boolean) v0_1).booleanValue()) {
                                                                                                        v8_8 = v4_1;
                                                                                                        v4_3 = v8_2;
                                                                                                        v0_26 = v2_8;
                                                                                                    } else {
                                                                                                        if (v8_2 != (v12_2 - 1)) {
                                                                                                            v10_5 = v4_1;
                                                                                                            v4_3 = v8_2;
                                                                                                            v5 = 3;
                                                                                                            v11_0 = 0;
                                                                                                        } else {
                                                                                                            v1_1.a = v4_1;
                                                                                                            v1_1.b = 0;
                                                                                                            v1_1.c = 0;
                                                                                                            v1_1.d = 0;
                                                                                                            v1_1.e = 0;
                                                                                                            v1_1.l = 14;
                                                                                                            v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.S(v7_1, v1_1);
                                                                                                            if (v0_1 != v3_0) {
                                                                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                                                                    v0_2 = v4_1;
                                                                                                                    v4_7 = 1;
                                                                                                                    v9 = 0;
                                                                                                                    v11_0 = 0;
                                                                                                                } else {
                                                                                                                    return v17_0;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            if (v8_2 != (v12_2 - 1)) {
                                                                                                v5 = 3;
                                                                                            } else {
                                                                                                v1_1.a = v4_1;
                                                                                                v1_1.b = 0;
                                                                                                v1_1.c = 0;
                                                                                                v1_1.d = 0;
                                                                                                v1_1.l = 12;
                                                                                                v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.S(v7_1, v1_1);
                                                                                                if (v0_1 != v3_0) {
                                                                                                    if (((Boolean) v0_1).booleanValue()) {
                                                                                                    } else {
                                                                                                        return v17_0;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v17_0 = v9_0;
                                                                                    v5 = 3;
                                                                                    if (v8_2 == (v12_2 - 1)) {
                                                                                        v1_1.a = v4_1;
                                                                                        v11_0 = 0;
                                                                                        v1_1.b = 0;
                                                                                        v1_1.c = 0;
                                                                                        v1_1.d = 0;
                                                                                        v1_1.l = 11;
                                                                                        v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.S(v7_1, v1_1);
                                                                                        if (v0_1 != v3_0) {
                                                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                                                v0_2 = v4_1;
                                                                                                v4_7 = 1;
                                                                                            } else {
                                                                                                return v17_0;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (v4_3 == (v5_2 - 1)) {
                                                                            v1_1.a = v12_4;
                                                                            v1_1.b = v11_0;
                                                                            v1_1.l = 8;
                                                                            v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.S(v10_3, v1_1);
                                                                            if (v0_1 != v3_0) {
                                                                                v4_5 = v12_4;
                                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                                    v0_2 = v4_5;
                                                                                    v17_0 = v9_0;
                                                                                    v4_7 = 1;
                                                                                    v9 = 0;
                                                                                } else {
                                                                                    return v9_0;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (v4_3 == (v5_2 - 1)) {
                                                                        v1_1.a = v12_4;
                                                                        v1_1.b = v11_0;
                                                                        v1_1.l = 7;
                                                                        v0_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.S(v10_3, v1_1);
                                                                        if (v0_1 != v3_0) {
                                                                            v4_5 = v12_4;
                                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                            } else {
                                                                                return v9_0;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                                return "未找到主界面";
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            } else {
                                                return "没找到列表";
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有点数了");
                                    return v9_0;
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到数量了");
                            return v9_0;
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    com.yunke.util.j.a(v5_8.n(), "任务被中断，停止执行");
                    return "任务被中断";
                }
            case 1:
                v4_7 = v1_1.f;
                v5_4 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_7 = v1_1.f;
                v5_4 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_7 = v1_1.f;
                v5_4 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_7 = v1_1.f;
                v5_4 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_3 = v1_1.h;
                v5_2 = v1_1.g;
                v7_2 = v1_1.f;
                v8_6 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v10_5 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_3 = v1_1.h;
                v5_2 = v1_1.g;
                v7_2 = v1_1.f;
                v8_6 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v10_5 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                v4_5 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_5 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                v4_3 = v1_1.h;
                v5_2 = v1_1.g;
                v7_2 = v1_1.f;
                v8_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v10_3 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v12_4 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                int v4_2 = v1_1.h;
                int v5_0 = v1_1.g;
                int v7_0 = v1_1.f;
                int v8_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.d);
                int v10_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                int v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                int v13_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15_0 = v8_1;
                v8_2 = v4_2;
                v4_1 = v13_1;
                v13_2 = v7_0;
                v7_1 = v12_1;
                v12_2 = v5_0;
                v5_1 = v10_1;
                break;
            case 11:
                v4_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                v5 = 3;
                break;
            case 12:
                v4_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                break;
            case 13:
                int v4_13 = v1_1.i;
                v8_2 = v1_1.h;
                v12_2 = v1_1.g;
                v13_2 = v1_1.f;
                v14_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.e);
                v15_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.d);
                v5_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v7_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                int v10_15 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_8 = v4_13;
                v17_0 = "";
                v4_1 = v10_15;
                break;
            case 14:
                v4_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                break;
            case 15:
            case 16:
                v4_3 = v1_1.g;
                v8_9 = v1_1.f;
                v12_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v13_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v14_8 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v15_5 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                v5 = 3;
                break;
            case 17:
                v4_3 = v1_1.g;
                v12_2 = v1_1.f;
                v13_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v14_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v15_4 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v8_8 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                v5 = 3;
                break;
            case 18:
                v4_3 = v1_1.g;
                v12_2 = v1_1.f;
                v13_9 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v14_6 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                v5 = 3;
                break;
            case 19:
                v4_3 = v1_1.h;
                v12_2 = v1_1.g;
                v13_3 = v1_1.f;
                v14_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v15_2 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v17_0 = "";
                v5 = 3;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v4_7 != 0) {
            v9_0 = v17_0;
        } else {
            return v17_0;
        }
    }

    public final Object d(kotlin.coroutines.Continuation p2)
    {
        if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.d > com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.c) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object e(kotlin.coroutines.Continuation p2)
    {
        kotlin.Unit v2_0 = com.yunke.helper.script.util.WechatScriptUtil.a;
        v2_0.r();
        v2_0.r();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点赞一次");
        return kotlin.Unit.INSTANCE;
    }

    public final Object f(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p26, kotlin.coroutines.Continuation p27)
    {
        int v2_1;
        if (!(p27 instanceof com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$c)) {
            v2_1 = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$c(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$c) p27);
            boolean v3_34 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$c) p27).j;
            if ((v3_34 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$c) p27).j = (v3_34 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$c v6_1 = v2_1;
        boolean v3_5;
        int v10_17;
        long v4_0;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_5;
        boolean v3_24;
        boolean v3_23;
        int v10_0;
        Object v15_10;
        Object v11_6;
        boolean v3_7;
        long v4_20;
        Object v7_7;
        long v4_2;
        int v10_1;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_1;
        boolean v3_26;
        int v10_20;
        Object v8_28;
        Object v7_8;
        boolean v12_0;
        int v13_7;
        Object v8_11;
        Object v15_13;
        Object v7_10;
        boolean v12_2;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_41;
        int v14_0;
        Object v11_10;
        Object v8_31;
        boolean v12_3;
        int v14_19;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_42;
        int v13_10;
        int v14_2;
        int v2_2;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_13;
        Object v11_13;
        int v10_26;
        Object v8_34;
        int v10_8;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_14;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_19;
        long v4_10;
        Object v8_17;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_38;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_15;
        boolean v3_16;
        int v13_14;
        int v10_10;
        long v4_11;
        Object v15_3;
        boolean v3_17;
        int v10_29;
        Object v8_1;
        long v16;
        int v14_8;
        Object v11_0;
        int v13_17;
        boolean v3_1;
        boolean v3_19;
        Object v8_21;
        boolean v3_2;
        int v10_14;
        Object v15_7;
        Object v8_4;
        boolean v3_21;
        Object v7_0;
        int v13_1;
        Object v11_21;
        Object v8_24;
        Object v8_6;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_27;
        Object v11_4;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_1 = v6_1.h;
        int v2_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_1.j) {
            case 0:
                v16 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_1.a = this;
                v3_26 = p26;
                v6_1.b = p26;
                v6_1.j = 1;
                v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.M(v6_1);
                if (v1_1 != v2_7) {
                    v10_29 = this;
                    v5_15 = (((Number) v1_1).intValue() * 1000);
                    int v14_13 = System.currentTimeMillis();
                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_32 = com.yunke.helper.script.Script.a.n();
                    long v4_15 = new StringBuilder();
                    v4_15.append("查看时间");
                    v4_15.append(v5_15);
                    com.yunke.util.j.a(v1_32, v4_15.toString());
                    v3_26.setContentType("3");
                    Object v7_13 = ((long) (((double) v5_15) * 4596373779694328218));
                    v6_1.a = v10_29;
                    v6_1.b = v3_26;
                    v6_1.f = v5_15;
                    v6_1.g = v14_13;
                    v6_1.j = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v7_13, v6_1) != v2_7) {
                        v8_34 = v3_26;
                        v3_24 = v14_13;
                        Object v7_16 = com.yunke.rpa.api.By.a.X("com.xingin.xhs:id/nickNameTV").w0(1);
                        v6_1.a = v10_29;
                        v6_1.b = v8_34;
                        v6_1.f = v5_15;
                        v6_1.g = v3_24;
                        v6_1.j = 3;
                        v7_10 = v7_16.l0(1000, v6_1);
                        if (v7_10 != v2_7) {
                            v11_21 = v10_29;
                            v10_26 = v8_34;
                            v8_31 = ((com.yunke.rpa.uni.UiObject) v7_10);
                            if (v8_31 != null) {
                                v10_26.setThirdUserNickname(v8_31.Q0());
                            }
                            if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v3_24, v5_15)) {
                                if (!com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v3_24, v5_15)) {
                                    int v14_18 = ((long) (((double) com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.h(v3_24, v5_15)) * 4600877379321698714));
                                    v6_1.a = v11_21;
                                    v6_1.b = v10_26;
                                    v6_1.c = v8_31;
                                    v6_1.f = v5_15;
                                    v6_1.g = v3_24;
                                    v6_1.j = 5;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_18, v6_1) != v2_7) {
                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_37 = v5_15;
                                        v14_8 = v8_31;
                                        v15_13 = v10_26;
                                        v3_19 = v11_21;
                                        v10_20 = v3_24;
                                        v4_20 = new kotlin.jvm.internal.Ref$BooleanRef();
                                        if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v10_20, v1_37)) {
                                            long v22 = v4_20;
                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1 = 0;
                                            v5_14 = v1_37;
                                            if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v10_20, v5_14)) {
                                                v1_38 = v4_20;
                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_54 = v5_14;
                                                if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v10_20, v0_54)) {
                                                    v13_14 = v3_19;
                                                    v5_13 = v0_54;
                                                    v8_11 = v1_38;
                                                    v3_16 = v10_20;
                                                    v10_8 = v14_8;
                                                    v11_4 = v15_13;
                                                    if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v3_16, v5_13)) {
                                                        v14_19 = v10_8;
                                                        v15_3 = v11_4;
                                                        v10_1 = v3_16;
                                                        v3_1 = v5_13;
                                                        if (!com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v10_1, v3_1)) {
                                                            v6_1.a = v15_3;
                                                            v6_1.b = v14_19;
                                                            v6_1.c = v8_11;
                                                            v6_1.d = 0;
                                                            v6_1.e = 0;
                                                            v6_1.f = v3_1;
                                                            v6_1.g = v10_1;
                                                            v6_1.j = 18;
                                                            if (v13_14.l(v6_1) == v2_7) {
                                                                return v2_7;
                                                            }
                                                        }
                                                        v13_7 = v14_19;
                                                        if (!com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v10_1, v3_1)) {
                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_76 = com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.h(v10_1, v3_1);
                                                            if (v0_76 <= v16) {
                                                                v0_41 = v13_7;
                                                                v13_1 = v15_3;
                                                                if ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v10_1, v3_1)) || (!v8_11.element)) {
                                                                    v12_0 = v0_41;
                                                                    v7_0 = v10_1;
                                                                    if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v7_0, v3_1)) {
                                                                        if (com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.g(v7_0, v3_1)) {
                                                                            v4_2 = v3_1;
                                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_31 = com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.h(v7_0, v4_2);
                                                                            if (v0_31 <= v16) {
                                                                            } else {
                                                                                boolean v3_10 = com.yunke.helper.script.Script.a.n();
                                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_7 = new StringBuilder();
                                                                                v5_7.append("等待剩余时间");
                                                                                v5_7.append(v0_31);
                                                                                v5_7.append("ms");
                                                                                com.yunke.util.j.a(v3_10, v5_7.toString());
                                                                                v6_1.a = 0;
                                                                                v6_1.b = 0;
                                                                                v6_1.c = 0;
                                                                                v6_1.d = 0;
                                                                                v6_1.e = 0;
                                                                                v6_1.f = v4_2;
                                                                                v6_1.g = v7_0;
                                                                                v6_1.j = 35;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v0_31, v6_1) != v2_7) {
                                                                                    v2_2 = v7_0;
                                                                                    v7_0 = v2_2;
                                                                                } else {
                                                                                    return v2_7;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v6_1.a = v13_1;
                                                                            v6_1.b = v12_0;
                                                                            v6_1.c = 0;
                                                                            v6_1.d = 0;
                                                                            v6_1.e = 0;
                                                                            v6_1.f = v3_1;
                                                                            v6_1.g = v7_0;
                                                                            v6_1.j = 27;
                                                                            v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.N(v6_1);
                                                                            if (v1_1 != v2_7) {
                                                                                if (!((Boolean) v1_1).booleanValue()) {
                                                                                } else {
                                                                                    v6_1.a = v13_1;
                                                                                    v6_1.b = v12_0;
                                                                                    v6_1.f = v3_1;
                                                                                    v6_1.g = v7_0;
                                                                                    v6_1.j = 28;
                                                                                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_17 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.u(0, v6_1);
                                                                                    if (v0_17 != v2_7) {
                                                                                        v1_1 = v0_17;
                                                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_18 = v3_1;
                                                                                        int v10_2 = v7_0;
                                                                                        boolean v3_3 = v12_0;
                                                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_14 = ((String) v1_1);
                                                                                        long v4_4 = com.yunke.helper.script.Script.a.n();
                                                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_2 = new StringBuilder();
                                                                                        v5_2.append("私信发送内容");
                                                                                        v5_2.append(v1_14);
                                                                                        com.yunke.util.j.a(v4_4, v5_2.toString());
                                                                                        if ((android.text.TextUtils.isEmpty(v1_14)) || (!v3_3)) {
                                                                                            v4_2 = v0_18;
                                                                                            v7_0 = v10_2;
                                                                                        } else {
                                                                                            v6_1.a = v13_1;
                                                                                            v6_1.b = v1_14;
                                                                                            v6_1.f = v0_18;
                                                                                            v6_1.g = v10_2;
                                                                                            v6_1.j = 29;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6_1, 2, 0) != v2_7) {
                                                                                                v3_5 = v0_18;
                                                                                                v7_7 = v1_14;
                                                                                                v8_4 = v13_1;
                                                                                                v12_3 = v10_2;
                                                                                                v6_1.a = v8_4;
                                                                                                v6_1.b = v7_7;
                                                                                                v6_1.f = v3_5;
                                                                                                v6_1.g = v12_3;
                                                                                                v6_1.j = 30;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6_1) != v2_7) {
                                                                                                    v6_1.a = 0;
                                                                                                    v6_1.b = 0;
                                                                                                    v6_1.f = v3_5;
                                                                                                    v6_1.g = v12_3;
                                                                                                    v6_1.j = 31;
                                                                                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.m(v7_7, v8_4, v6_1);
                                                                                                    if (v1_1 != v2_7) {
                                                                                                        ((Boolean) v1_1).getClass();
                                                                                                        v6_1.f = v3_5;
                                                                                                        v6_1.g = v12_3;
                                                                                                        v6_1.j = 32;
                                                                                                        v14_0 = 1000;
                                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6_1) != v2_7) {
                                                                                                            v1_19 = 0;
                                                                                                            v7_8 = 0;
                                                                                                            v11_0 = 2;
                                                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                                                            v6_1.f = v3_5;
                                                                                                            v6_1.g = v12_3;
                                                                                                            v6_1.j = 33;
                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_0, v6_1) != v2_7) {
                                                                                                                v5_5 = v3_5;
                                                                                                                v3_7 = v12_3;
                                                                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v1_19, v1_19, v11_0, v7_8);
                                                                                                                v6_1.f = v5_5;
                                                                                                                v6_1.g = v3_7;
                                                                                                                v6_1.j = 34;
                                                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_0, v6_1) != v2_7) {
                                                                                                                    v7_0 = v3_7;
                                                                                                                    v4_2 = v5_5;
                                                                                                                } else {
                                                                                                                    return v2_7;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return v2_7;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v2_7;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_7;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_7;
                                                                                                }
                                                                                            } else {
                                                                                                return v2_7;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return v2_7;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v2_7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v6_1.a = v13_1;
                                                                        v6_1.b = v12_0;
                                                                        v6_1.c = 0;
                                                                        v6_1.d = 0;
                                                                        v6_1.e = 0;
                                                                        v6_1.f = v3_1;
                                                                        v6_1.g = v7_0;
                                                                        v6_1.j = 24;
                                                                        v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.U(v6_1);
                                                                        if (v1_1 != v2_7) {
                                                                            if (!((Boolean) v1_1).booleanValue()) {
                                                                            } else {
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "分享");
                                                                                v6_1.a = v13_1;
                                                                                v6_1.b = v12_0;
                                                                                v6_1.f = v3_1;
                                                                                v6_1.g = v7_0;
                                                                                v6_1.j = 25;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_7) {
                                                                                    v6_1.a = v13_1;
                                                                                    v6_1.b = v12_0;
                                                                                    v6_1.f = v3_1;
                                                                                    v6_1.g = v7_0;
                                                                                    v6_1.j = 26;
                                                                                    if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.V(v13_1, v6_1) != v2_7) {
                                                                                    } else {
                                                                                        return v2_7;
                                                                                    }
                                                                                } else {
                                                                                    return v2_7;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_7;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v6_1.a = v13_1;
                                                                    v6_1.b = v0_41;
                                                                    v6_1.c = 0;
                                                                    v6_1.d = 0;
                                                                    v6_1.e = 0;
                                                                    v6_1.f = v3_1;
                                                                    v6_1.g = v10_1;
                                                                    v6_1.j = 20;
                                                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.u(1, v6_1);
                                                                    if (v1_1 != v2_7) {
                                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_59 = ((String) v1_1);
                                                                        long v4_44 = com.yunke.helper.script.Script.a.n();
                                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_30 = new StringBuilder();
                                                                        v5_30.append("评论发送内容");
                                                                        v5_30.append(v1_59);
                                                                        com.yunke.util.j.a(v4_44, v5_30.toString());
                                                                        if (android.text.TextUtils.isEmpty(v1_59)) {
                                                                        } else {
                                                                            v6_1.a = v13_1;
                                                                            v6_1.b = v0_41;
                                                                            v6_1.c = v1_59;
                                                                            v6_1.f = v3_1;
                                                                            v6_1.g = v10_1;
                                                                            v6_1.j = 21;
                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备去发评论", v6_1) != v2_7) {
                                                                                v8_6 = v1_59;
                                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_63 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("评论框").w0(1);
                                                                                v6_1.a = v13_1;
                                                                                v6_1.b = v0_41;
                                                                                v6_1.c = v8_6;
                                                                                v6_1.f = v3_1;
                                                                                v6_1.g = v10_1;
                                                                                v6_1.j = 22;
                                                                                v1_1 = v1_63.l0(1000, v6_1);
                                                                                if (v1_1 != v2_7) {
                                                                                    v12_0 = v0_41;
                                                                                    v0_1 = v3_1;
                                                                                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_0 = v8_6;
                                                                                    v4_0 = v13_1;
                                                                                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                    if (v1_2 == null) {
                                                                                        v3_1 = v0_1;
                                                                                        v13_1 = v4_0;
                                                                                    } else {
                                                                                        v6_1.a = v4_0;
                                                                                        v6_1.b = v12_0;
                                                                                        v6_1.c = 0;
                                                                                        v6_1.f = v0_1;
                                                                                        v6_1.g = v10_1;
                                                                                        v6_1.j = 23;
                                                                                        Object v8_0 = v6_1;
                                                                                        v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.T(v4_0, v5_0, v1_2, 0, v8_0);
                                                                                        v6_1 = v8_0;
                                                                                        if (v1_1 != v2_7) {
                                                                                            v3_2 = v0_1;
                                                                                            v8_1 = v12_0;
                                                                                            v12_2 = v10_1;
                                                                                            v10_0 = v4_0;
                                                                                            if (!((Boolean) v1_1).booleanValue()) {
                                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                            }
                                                                                            v0_1 = v3_2;
                                                                                            v4_0 = v10_0;
                                                                                            v10_1 = v12_2;
                                                                                            v12_0 = v8_1;
                                                                                        } else {
                                                                                            return v2_7;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v2_7;
                                                                                }
                                                                            } else {
                                                                                return v2_7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_7;
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_79 = ((long) (((double) v0_76) * 4599075939470750515));
                                                                v6_1.a = v15_3;
                                                                v6_1.b = v13_7;
                                                                v6_1.c = v8_11;
                                                                v6_1.d = 0;
                                                                v6_1.e = 0;
                                                                v6_1.f = v3_1;
                                                                v6_1.g = v10_1;
                                                                v6_1.j = 19;
                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v0_79, v6_1) != v2_7) {
                                                                } else {
                                                                    return v2_7;
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第二阶段已完成，总时间已到");
                                                            return kotlin.Unit.INSTANCE;
                                                        }
                                                    } else {
                                                        v6_1.a = v13_14;
                                                        v6_1.b = v11_4;
                                                        v6_1.c = v10_8;
                                                        v6_1.d = v8_11;
                                                        v6_1.e = 0;
                                                        v6_1.f = v5_13;
                                                        v6_1.g = v3_16;
                                                        v6_1.j = 15;
                                                        v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.p(v6_1);
                                                        if (v1_1 != v2_7) {
                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_66 = v5_13;
                                                            v14_19 = v10_8;
                                                            v15_3 = v11_4;
                                                            v10_1 = v3_16;
                                                            boolean v3_39 = v13_14;
                                                            int v13_24 = v8_11;
                                                            if (!((Boolean) v1_1).booleanValue()) {
                                                                v3_1 = v0_66;
                                                                v8_11 = v13_24;
                                                                v13_14 = v3_39;
                                                            } else {
                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_51 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注");
                                                                v6_1.a = v3_39;
                                                                v6_1.b = v15_3;
                                                                v6_1.c = v14_19;
                                                                v6_1.d = v13_24;
                                                                v6_1.f = v0_66;
                                                                v6_1.g = v10_1;
                                                                v6_1.j = 16;
                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_52 = v3_39;
                                                                boolean v3_41 = com.yunke.rpa.uni.BySelector.m0(v1_51, 0, v6_1, 1, 0);
                                                                if (v3_41 != v2_7) {
                                                                    v4_10 = v1_52;
                                                                    v1_1 = v3_41;
                                                                    v8_11 = v13_24;
                                                                    v13_10 = v14_19;
                                                                    v3_1 = v0_66;
                                                                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_53 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (v1_53 == null) {
                                                                        v13_14 = v4_10;
                                                                        v14_19 = v13_10;
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject.u(v1_53, 0, 0, 2, 0);
                                                                        v15_3.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                        v6_1.a = v4_10;
                                                                        v6_1.b = v15_3;
                                                                        v6_1.c = v13_10;
                                                                        v6_1.d = v8_11;
                                                                        v6_1.f = v3_1;
                                                                        v6_1.g = v10_1;
                                                                        v6_1.j = 17;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v6_1) != v2_7) {
                                                                        } else {
                                                                            return v2_7;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_7;
                                                                }
                                                            }
                                                        } else {
                                                            return v2_7;
                                                        }
                                                    }
                                                } else {
                                                    long v4_34 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(1).z("点赞").w0(1);
                                                    v6_1.a = v3_19;
                                                    v6_1.b = v15_13;
                                                    v6_1.c = v14_8;
                                                    v6_1.d = v1_38;
                                                    v6_1.e = 0;
                                                    v6_1.f = v0_54;
                                                    v6_1.g = v10_20;
                                                    v6_1.j = 12;
                                                    v13_14 = v3_19;
                                                    boolean v3_38 = com.yunke.rpa.uni.BySelector.m0(v4_34, 0, v6_1, 1, 0);
                                                    if (v3_38 != v2_7) {
                                                        v5_13 = v0_54;
                                                        v8_11 = v1_38;
                                                        v1_1 = v3_38;
                                                        v3_16 = v10_20;
                                                        v10_8 = v14_8;
                                                        v11_4 = v15_13;
                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_42 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                        if (v1_42 == null) {
                                                        } else {
                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_55 = v1_42.F();
                                                            if ((v0_55 != null) && (v0_55.length() != 0)) {
                                                                v6_1.a = v13_14;
                                                                v6_1.b = v11_4;
                                                                v6_1.c = v10_8;
                                                                v6_1.d = v8_11;
                                                                v6_1.e = v1_42;
                                                                v6_1.f = v5_13;
                                                                v6_1.g = v3_16;
                                                                v6_1.j = 13;
                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_58 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.K(v6_1);
                                                                if (v0_58 != v2_7) {
                                                                    v15_7 = v13_14;
                                                                    v13_17 = v11_4;
                                                                    v11_6 = v10_8;
                                                                    v10_10 = v8_11;
                                                                    v8_17 = v1_42;
                                                                    v1_1 = v0_58;
                                                                    if (!((Boolean) v1_1).booleanValue()) {
                                                                        v8_11 = v10_10;
                                                                        v10_8 = v11_6;
                                                                        v11_4 = v13_17;
                                                                        v13_14 = v15_7;
                                                                    } else {
                                                                        v6_1.a = v15_7;
                                                                        v6_1.b = v13_17;
                                                                        v6_1.c = v11_6;
                                                                        v6_1.d = v10_10;
                                                                        v6_1.e = v8_17;
                                                                        v6_1.f = v5_13;
                                                                        v6_1.g = v3_16;
                                                                        v6_1.j = 14;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_7) {
                                                                            com.yunke.rpa.uni.UiObject.u(v8_17, 0, 0, 2, 0);
                                                                            v13_17.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                        } else {
                                                                            return v2_7;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_7;
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        return v2_7;
                                                    }
                                                }
                                            } else {
                                                v6_1.a = v3_19;
                                                v6_1.b = v15_13;
                                                v6_1.c = v14_8;
                                                v6_1.d = v4_20;
                                                v6_1.f = v5_14;
                                                v6_1.g = v10_20;
                                                v6_1.j = 8;
                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6_1) != v2_7) {
                                                    v1_27 = v4_20;
                                                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_44 = v5_14;
                                                    long v4_26 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(1).z("收藏").w0(1);
                                                    v6_1.a = v3_19;
                                                    v6_1.b = v15_13;
                                                    v6_1.c = v14_8;
                                                    v6_1.d = v1_27;
                                                    v6_1.f = v0_44;
                                                    v6_1.g = v10_20;
                                                    v6_1.j = 9;
                                                    kotlin.Unit v19 = v3_19;
                                                    boolean v3_36 = com.yunke.rpa.uni.BySelector.m0(v4_26, 0, v6_1, 1, 0);
                                                    if (v3_36 != v2_7) {
                                                        v5_14 = v0_44;
                                                        v8_24 = v1_27;
                                                        v1_1 = v3_36;
                                                        v3_17 = v10_20;
                                                        v10_17 = v14_8;
                                                        v11_13 = v15_13;
                                                        v14_2 = v19;
                                                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v1_39 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                        if (v1_39 == null) {
                                                            v1_38 = v8_24;
                                                            v15_13 = v11_13;
                                                            v14_8 = v10_17;
                                                            v10_20 = v3_17;
                                                            v3_19 = v14_2;
                                                        } else {
                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_45 = v1_39.F();
                                                            if ((v0_45 != null) && (v0_45.length() != 0)) {
                                                                v6_1.a = v14_2;
                                                                v6_1.b = v11_13;
                                                                v6_1.c = v10_17;
                                                                v6_1.d = v8_24;
                                                                v6_1.e = v1_39;
                                                                v6_1.f = v5_14;
                                                                v6_1.g = v3_17;
                                                                v6_1.j = 10;
                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_48 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.k(v6_1);
                                                                if (v0_48 != v2_7) {
                                                                    v15_10 = v11_13;
                                                                    v11_10 = v10_17;
                                                                    v10_14 = v8_24;
                                                                    v8_21 = v1_39;
                                                                    v1_1 = v0_48;
                                                                    if (!((Boolean) v1_1).booleanValue()) {
                                                                        v8_24 = v10_14;
                                                                        v10_17 = v11_10;
                                                                        v11_13 = v15_10;
                                                                    } else {
                                                                        v6_1.a = v14_2;
                                                                        v6_1.b = v15_10;
                                                                        v6_1.c = v11_10;
                                                                        v6_1.d = v10_14;
                                                                        v6_1.e = v8_21;
                                                                        v6_1.f = v5_14;
                                                                        v6_1.g = v3_17;
                                                                        v6_1.j = 11;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_7) {
                                                                            com.yunke.rpa.uni.UiObject.u(v8_21, 0, 0, 2, 0);
                                                                            v15_10.setCollect(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                        } else {
                                                                            return v2_7;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_7;
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        return v2_7;
                                                    }
                                                } else {
                                                    return v2_7;
                                                }
                                            }
                                        } else {
                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_21 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(1).z("评论").w0(1);
                                            v6_1.a = v3_19;
                                            v6_1.b = v15_13;
                                            v6_1.c = v14_8;
                                            v6_1.d = v4_20;
                                            v6_1.f = v1_37;
                                            v6_1.g = v10_20;
                                            v6_1.j = 6;
                                            Object v20_2 = v3_19;
                                            v22 = v4_20;
                                            int v18_1 = v1_37;
                                            v0_42 = 1;
                                            v3_23 = com.yunke.rpa.uni.BySelector.m0(v5_21, 0, v6_1, 1, 0);
                                            if (v3_23 != v2_7) {
                                                v5_14 = v18_1;
                                                v4_11 = v20_2;
                                                v8_28 = v22;
                                                boolean v3_28 = ((com.yunke.rpa.uni.UiObject) v3_23);
                                                if ((!v3_28) || (android.text.TextUtils.isEmpty(v3_28.F()))) {
                                                    v3_19 = v4_11;
                                                    v4_20 = v8_28;
                                                } else {
                                                    v6_1.a = v4_11;
                                                    v6_1.b = v15_13;
                                                    v6_1.c = v14_8;
                                                    v6_1.d = v8_28;
                                                    v6_1.f = v5_14;
                                                    v6_1.g = v10_20;
                                                    v6_1.j = 7;
                                                    v3_21 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.l(v6_1);
                                                    if (v3_21 != v2_7) {
                                                        if (!((Boolean) v3_21).booleanValue()) {
                                                        } else {
                                                            v8_28.element = v0_42;
                                                        }
                                                    } else {
                                                        return v2_7;
                                                    }
                                                }
                                            } else {
                                                return v2_7;
                                            }
                                        }
                                    } else {
                                        return v2_7;
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一阶段已完成，总时间已到");
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                v6_1.a = v11_21;
                                v6_1.b = v10_26;
                                v6_1.c = v8_31;
                                v6_1.f = v5_15;
                                v6_1.g = v3_24;
                                v6_1.j = 4;
                                if (v11_21.l(v6_1) != v2_7) {
                                } else {
                                    return v2_7;
                                }
                            }
                        } else {
                            return v2_7;
                        }
                    } else {
                        return v2_7;
                    }
                } else {
                    return v2_7;
                }
            case 1:
                v16 = 0;
                v3_26 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                long v4_13 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_29 = v4_13;
                break;
            case 2:
                v16 = 0;
                v3_24 = v6_1.g;
                v5_15 = v6_1.f;
                v8_34 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v10_29 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v16 = 0;
                v3_24 = v6_1.g;
                v5_15 = v6_1.f;
                v8_34 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v10_29 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_10 = v1_1;
                break;
            case 4:
                v16 = 0;
                v3_24 = v6_1.g;
                v5_15 = v6_1.f;
                v8_31 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v10_26 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v11_21 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v16 = 0;
                v3_24 = v6_1.g;
                v5_15 = v6_1.f;
                v8_31 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v10_26 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v11_21 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v16 = 0;
                boolean v3_22 = v6_1.g;
                v5_14 = v6_1.f;
                v8_28 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                int v10_24 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                Object v11_19 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                int v14_12 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_42 = 1;
                v15_13 = v11_19;
                v3_23 = v1_1;
                v4_11 = v14_12;
                v14_8 = v10_24;
                v10_20 = v3_22;
                break;
            case 7:
                v16 = 0;
                boolean v3_20 = v6_1.g;
                v5_14 = v6_1.f;
                v8_28 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                int v10_22 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                Object v11_17 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                int v14_10 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_42 = 1;
                v15_13 = v11_17;
                v3_21 = v1_1;
                v4_11 = v14_10;
                v14_8 = v10_22;
                v10_20 = v3_20;
                break;
            case 8:
                v16 = 0;
                boolean v3_18 = v6_1.g;
                v5_14 = v6_1.f;
                Object v8_26 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                int v10_19 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                Object v11_15 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                int v14_7 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_27 = v8_26;
                v15_13 = v11_15;
                v14_8 = v10_19;
                v10_20 = v3_18;
                v3_19 = v14_7;
                break;
            case 9:
                v16 = 0;
                v3_17 = v6_1.g;
                v5_14 = v6_1.f;
                v8_24 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v10_17 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v11_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v14_2 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v16 = 0;
                v3_17 = v6_1.g;
                v5_14 = v6_1.f;
                v8_21 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                v10_14 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v11_10 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                int v14_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                Object v15_12 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_10 = v14_4;
                v14_2 = v15_12;
                break;
            case 11:
                v16 = 0;
                v3_17 = v6_1.g;
                v5_14 = v6_1.f;
                v8_21 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                v10_14 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v11_10 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v15_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v14_2 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v16 = 0;
                v3_16 = v6_1.g;
                v5_13 = v6_1.f;
                v8_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v10_8 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v11_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v13_14 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v16 = 0;
                v3_16 = v6_1.g;
                v5_13 = v6_1.f;
                v8_17 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                v10_10 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v11_6 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v13_17 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v15_7 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v16 = 0;
                v3_16 = v6_1.g;
                v5_13 = v6_1.f;
                v8_17 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                v10_10 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v11_6 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v13_17 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v15_7 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 15:
                v16 = 0;
                v3_16 = v6_1.g;
                v5_13 = v6_1.f;
                v8_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v10_8 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v11_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v13_14 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 16:
                v16 = 0;
                boolean v3_15 = v6_1.g;
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_12 = v6_1.f;
                v8_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                int v10_6 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                Object v11_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                int v13_12 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_3 = v11_2;
                v3_1 = v5_12;
                v4_10 = v13_12;
                v13_10 = v10_6;
                v10_1 = v3_15;
                break;
            case 17:
                v16 = 0;
                v10_1 = v6_1.g;
                v3_1 = v6_1.f;
                v8_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.d);
                v13_10 = ((com.yunke.rpa.uni.UiObject) v6_1.c);
                v15_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.b);
                v4_10 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 18:
                v16 = 0;
                v10_1 = v6_1.g;
                v3_1 = v6_1.f;
                v8_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.c);
                v13_7 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v15_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 19:
                v16 = 0;
                v10_1 = v6_1.g;
                v3_1 = v6_1.f;
                v8_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_1.c);
                v13_7 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v15_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 20:
                v16 = 0;
                v10_1 = v6_1.g;
                v3_1 = v6_1.f;
                Object v8_9 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_41 = v8_9;
                break;
            case 21:
                v16 = 0;
                v10_1 = v6_1.g;
                v3_1 = v6_1.f;
                v8_6 = ((String) v6_1.c);
                int v13_4 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                Object v15_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_41 = v13_4;
                v13_1 = v15_1;
                break;
            case 22:
                v16 = 0;
                v10_1 = v6_1.g;
                v3_1 = v6_1.f;
                v8_6 = ((String) v6_1.c);
                v12_0 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 23:
                v12_2 = v6_1.g;
                v3_2 = v6_1.f;
                v8_1 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v16 = 0;
                v10_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 24:
                v7_0 = v6_1.g;
                v3_1 = v6_1.f;
                v12_0 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 25:
                v7_0 = v6_1.g;
                v3_1 = v6_1.f;
                v12_0 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 26:
                v7_0 = v6_1.g;
                v3_1 = v6_1.f;
                v12_0 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 27:
                v7_0 = v6_1.g;
                v3_1 = v6_1.f;
                v12_0 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 28:
                v7_0 = v6_1.g;
                v3_1 = v6_1.f;
                v12_0 = ((com.yunke.rpa.uni.UiObject) v6_1.b);
                v13_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 29:
                Object v7_26 = v6_1.g;
                v3_5 = v6_1.f;
                boolean v12_7 = ((String) v6_1.b);
                int v13_21 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                v7_7 = v12_7;
                v8_4 = v13_21;
                v12_3 = v7_26;
                break;
            case 30:
                v12_3 = v6_1.g;
                v3_5 = v6_1.f;
                v7_7 = ((String) v6_1.b);
                v8_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 31:
                v12_3 = v6_1.g;
                v3_5 = v6_1.f;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 32:
                v12_3 = v6_1.g;
                v3_5 = v6_1.f;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = 1000;
                v16 = 0;
                break;
            case 33:
                v12_3 = v6_1.g;
                v3_5 = v6_1.f;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_19 = 0;
                v7_8 = 0;
                v11_0 = 2;
                v14_0 = 1000;
                v16 = 0;
                break;
            case 34:
                v3_7 = v6_1.g;
                v5_5 = v6_1.f;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                break;
            case 35:
                v2_2 = v6_1.g;
                v4_2 = v6_1.f;
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v0_34 = (System.currentTimeMillis() - v7_0);
        int v2_4 = com.yunke.helper.script.Script.a.n();
        boolean v3_13 = new StringBuilder();
        v3_13.append("总耗时");
        v3_13.append(v0_34);
        v3_13.append("ms，目标时间");
        v3_13.append(v4_2);
        v3_13.append("ms");
        com.yunke.util.j.a(v2_4, v3_13.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final Object i(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p19, kotlin.coroutines.Continuation p20)
    {
        Object v3_1;
        Object v1_0 = p19;
        if (!(p20 instanceof com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$d)) {
            v3_1 = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$d(this, p20);
        } else {
            v3_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$d) p20);
            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_19 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$d) p20).i;
            if ((v4_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$d) p20).i = (v4_19 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$d v7 = v3_1;
        int v2_17;
        int v9_10;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_2;
        Object v1_5;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_12;
        Object v8_3;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_4;
        Object v1_4;
        Object v6_2;
        long v5_12;
        Object v8_0;
        Object v15_1;
        Object v6_8;
        int v2_6 = v7.g;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_6);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了直播间");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入了直播间...");
                p19.setContentType("2");
                v7.a = this;
                v7.b = p19;
                v7.i = 1;
                v2_6 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.r(v7);
                if (v2_6 != v3_2) {
                    v4_4 = this;
                    int v2_8 = ((Number) v2_6).intValue();
                    v7.a = v4_4;
                    v7.b = v1_0;
                    v7.c = v2_8;
                    v7.i = 2;
                    Object v6_4 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.L(v7);
                    if (v6_4 != v3_2) {
                        v8_0 = v4_4;
                        v4_2 = v2_8;
                        v2_6 = v6_4;
                        v6_2 = v1_0;
                        v1_4 = ((((Number) v2_6).intValue() * 1000) / 2);
                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v14_0 = ((long) v1_4);
                        v7.a = v8_0;
                        v7.b = v6_2;
                        v7.c = v4_2;
                        v7.d = v1_4;
                        v7.i = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_0, v7) != v3_2) {
                            int v2_13 = com.yunke.helper.script.Script.a.n();
                            int v9_2 = new StringBuilder();
                            v9_2.append("直播间停留时间");
                            v9_2.append(v1_4);
                            com.yunke.util.j.a(v2_13, v9_2.toString());
                            v7.a = v8_0;
                            v7.b = v6_2;
                            v7.c = v4_2;
                            v7.d = v1_4;
                            v7.i = 4;
                            v2_6 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.q(v7);
                            if (v2_6 != v3_2) {
                                if (!((Boolean) v2_6).booleanValue()) {
                                    v2_17 = 1;
                                    if (v4_2 <= null) {
                                        v4_12 = 0;
                                        Object v1_8 = (v1_4 - v4_12);
                                        if (v1_8 <= 1000) {
                                            v1_8 = 1500;
                                        }
                                        long v5_7 = ((long) v1_8);
                                        v7.a = 0;
                                        v7.b = 0;
                                        v7.i = 11;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v5_7, v7) != v3_2) {
                                            Object v1_14 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("关闭").w0(v2_17);
                                            v7.i = 12;
                                            v2_6 = v1_14.l0(2000, v7);
                                            if (v2_6 != v3_2) {
                                                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_18 = ((com.yunke.rpa.uni.UiObject) v2_6);
                                                if (v4_18 == null) {
                                                } else {
                                                    if ((!v4_18.isClickable()) || (!v4_18.isEnabled())) {
                                                        v7.i = 13;
                                                        if (com.yunke.rpa.uni.UiObject.B(v4_18, 0, 0, v7, 2, 0) != v3_2) {
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    } else {
                                                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v4_18, 0, 0, 2, 0));
                                                    }
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        v9_10 = v6_2;
                                        v15_1 = v8_0;
                                        v6_8 = v1_4;
                                        v8_3 = v4_2;
                                        v1_5 = 0;
                                        v4_12 = 0;
                                        if (v1_5 >= v8_3) {
                                            v9_10.setLiveLikeCount(kotlin.coroutines.jvm.internal.Boxing.boxInt(v8_3));
                                            v9_10.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_17));
                                            v1_4 = v6_8;
                                        } else {
                                            v7.a = v15_1;
                                            v7.b = v9_10;
                                            v7.c = v8_3;
                                            v7.d = v6_8;
                                            v7.e = v4_12;
                                            v7.f = v1_5;
                                            v7.i = 8;
                                            if (v15_1.e(v7) != v3_2) {
                                                v7.a = v15_1;
                                                v7.b = v9_10;
                                                v7.c = v8_3;
                                                v7.d = v6_8;
                                                v7.e = v4_12;
                                                v7.f = v1_5;
                                                v7.i = 9;
                                                v5_12 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.s(v7);
                                                if (v5_12 != v3_2) {
                                                    long v5_15 = (((Number) v5_12).intValue() * 1000);
                                                    v4_12 += v5_15;
                                                    long v10_1 = ((long) v5_15);
                                                    v7.a = v15_1;
                                                    v7.b = v9_10;
                                                    v7.c = v8_3;
                                                    v7.d = v6_8;
                                                    v7.e = v4_12;
                                                    v7.f = v1_5;
                                                    v7.i = 10;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v10_1, v7) != v3_2) {
                                                        v1_5 += v2_17;
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        }
                                    }
                                } else {
                                    v7.a = v8_0;
                                    v7.b = v6_2;
                                    v7.c = v4_2;
                                    v7.d = v1_4;
                                    v7.i = 5;
                                    v2_6 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("关注", v7);
                                    if (v2_6 != v3_2) {
                                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v14_2 = v4_2;
                                        Object v15_0 = v6_2;
                                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_9 = v8_0;
                                        int v2_20 = ((com.yunke.rpa.uni.UiObject) v2_6);
                                        if (v2_20 == 0) {
                                            v2_17 = 1;
                                            v4_2 = v14_2;
                                            v6_2 = v15_0;
                                            v8_0 = v4_9;
                                        } else {
                                            v7.a = v4_9;
                                            v7.b = v15_0;
                                            v7.c = v14_2;
                                            v7.d = v1_4;
                                            v7.i = 6;
                                            v2_17 = 1;
                                            if (com.yunke.rpa.uni.UiObject.B(v2_20, 0, 0, v7, 2, 0) != v3_2) {
                                                v4_2 = v14_2;
                                                v6_2 = v15_0;
                                                v8_0 = v4_9;
                                                v7.a = v8_0;
                                                v7.b = v6_2;
                                                v7.c = v4_2;
                                                v7.d = v1_4;
                                                v7.i = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "关注成功");
                                                    v6_2.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_17));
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
                                }
                            } else {
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        return v3_2;
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v1_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v4_4 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            case 2:
                Object v1_24 = v7.c;
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v4_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                Object v6_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v8_0 = v6_1;
                v6_2 = v4_1;
                v4_2 = v1_24;
                break;
            case 3:
                v1_4 = v7.d;
                v4_2 = v7.c;
                v6_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v8_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            case 4:
                v1_4 = v7.d;
                v4_2 = v7.c;
                v6_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v8_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            case 5:
                v1_4 = v7.d;
                v4_2 = v7.c;
                v6_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v8_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            case 6:
                v1_4 = v7.d;
                v4_2 = v7.c;
                v6_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v8_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v2_17 = 1;
                break;
            case 7:
                v1_4 = v7.d;
                v4_2 = v7.c;
                v6_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v8_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v2_17 = 1;
                break;
            case 8:
                v1_5 = v7.f;
                v4_12 = v7.e;
                v6_8 = v7.d;
                v8_3 = v7.c;
                v9_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v15_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v2_17 = 1;
                break;
            case 9:
                v1_5 = v7.f;
                v4_12 = v7.e;
                v6_8 = v7.d;
                v8_3 = v7.c;
                v9_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v15_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v5_12 = v2_6;
                v2_17 = 1;
                break;
            case 10:
                v1_5 = v7.f;
                v4_12 = v7.e;
                v6_8 = v7.d;
                v8_3 = v7.c;
                v9_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v7.b);
                v15_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v2_17 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v2_6);
                v2_17 = 1;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final Object j(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$e)) {
            v2_1 = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$e(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$e) p22);
            int v3_53 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$e) p22).i;
            if ((v3_53 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$e) p22).i = (v3_53 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$e v6_0 = v2_1;
        int v14_1;
        int v5_12;
        int v8_4;
        int v3_33;
        int v14_3;
        int v11_0;
        Object v4_19;
        int v3_16;
        Object v4_1;
        int v5_15;
        Object v4_21;
        int v3_1;
        int v14_6;
        int v8_8;
        int v3_56;
        int v3_3;
        Object v4_5;
        int v3_21;
        int v5_1;
        int v7_5;
        int v3_59;
        int v8_12;
        int v3_23;
        int v5_3;
        int v7_25;
        int v3_7;
        Object v4_9;
        int v15_0;
        int v8_15;
        int v5_6;
        int v10_0;
        int v8_17;
        int v12_0;
        int v3_11;
        int v9_0;
        Object v4_13;
        int v5_8;
        int v8_0;
        int v10_3;
        int v17_0;
        int v8_2;
        int v7_14;
        int v1_1 = v6_0.g;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.a = this;
                v3_23 = p21;
                v6_0.b = p21;
                v6_0.i = 1;
                v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.M(v6_0);
                if (v1_1 != v2_2) {
                    v4_21 = this;
                    int v1_5 = (((Number) v1_1).intValue() * 1000);
                    int v14_4 = ((long) v1_5);
                    v6_0.a = v4_21;
                    v6_0.b = v3_23;
                    v6_0.f = v1_5;
                    v6_0.i = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_4, v6_0) != v2_2) {
                        v5_12 = v4_21;
                        v4_19 = v3_23;
                        v3_21 = v1_5;
                        int v1_7 = com.yunke.helper.script.Script.a.n();
                        int v8_21 = new StringBuilder();
                        v8_21.append("查看时间");
                        v8_21.append(v3_21);
                        com.yunke.util.j.a(v1_7, v8_21.toString());
                        int v1_10 = com.yunke.rpa.api.By.a.X("com.xingin.xhs:id/matrixNickNameView").w0(1);
                        v6_0.a = v5_12;
                        v6_0.b = v4_19;
                        v6_0.i = 3;
                        v1_1 = v1_10.l0(2000, v6_0);
                        if (v1_1 != v2_2) {
                            v14_3 = v4_19;
                            v15_0 = v5_12;
                            int v1_11 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            if (v1_11 != 0) {
                                v14_3.setThirdUserNickname(v1_11.Q0());
                            }
                            int v3_29 = new kotlin.jvm.internal.Ref$BooleanRef();
                            Object v4_26 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(1).z("评论").w0(1);
                            v6_0.a = v15_0;
                            v6_0.b = v14_3;
                            v6_0.c = v1_11;
                            v6_0.d = v3_29;
                            v6_0.i = 4;
                            kotlin.jvm.internal.Ref$BooleanRef v18 = v3_29;
                            v10_0 = 1;
                            int v3_31 = com.yunke.rpa.uni.BySelector.m0(v4_26, 0, v6_0, 1, 0);
                            if (v3_31 != v2_2) {
                                v4_13 = v1_11;
                                v1_1 = v3_31;
                                v5_8 = v14_3;
                                v8_17 = v15_0;
                                v3_16 = v18;
                                int v1_12 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if ((v1_12 == 0) || (android.text.TextUtils.isEmpty(v1_12.F()))) {
                                    v6_0.a = v8_17;
                                    v6_0.b = v5_8;
                                    v6_0.c = v4_13;
                                    v6_0.d = v3_16;
                                    v6_0.i = 6;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6_0) != v2_2) {
                                        int v1_20 = v3_16;
                                        int v14_8 = v4_13;
                                        int v15_1 = v5_8;
                                        int v3_34 = v8_17;
                                        Object v4_32 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(v10_0).z("收藏").w0(v10_0);
                                        v6_0.a = v3_34;
                                        v6_0.b = v15_1;
                                        v6_0.c = v14_8;
                                        v6_0.d = v1_20;
                                        v6_0.i = 7;
                                        Object v16 = v3_34;
                                        int v3_37 = com.yunke.rpa.uni.BySelector.m0(v4_32, 0, v6_0, 1, 0);
                                        if (v3_37 != v2_2) {
                                            v3_7 = v1_20;
                                            v1_1 = v3_37;
                                            v4_5 = v14_8;
                                            v5_6 = v15_1;
                                            v8_15 = v16;
                                            int v1_21 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                            if (v1_21 != 0) {
                                                int v7_8 = v1_21.F();
                                                if ((v7_8 != 0) && (v7_8.length() != 0)) {
                                                    v6_0.a = v8_15;
                                                    v6_0.b = v5_6;
                                                    v6_0.c = v4_5;
                                                    v6_0.d = v3_7;
                                                    v6_0.e = v1_21;
                                                    v6_0.i = 8;
                                                    int v7_11 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.k(v6_0);
                                                    if (v7_11 != v2_2) {
                                                        v14_1 = v8_15;
                                                        v8_12 = v5_6;
                                                        v5_3 = v4_5;
                                                        v4_9 = v3_7;
                                                        v3_11 = v1_21;
                                                        v1_1 = v7_11;
                                                        if (!((Boolean) v1_1).booleanValue()) {
                                                            v17_0 = v10_0;
                                                            v3_7 = v4_9;
                                                            v4_5 = v5_3;
                                                            v5_6 = v8_12;
                                                            v8_15 = v14_1;
                                                            int v1_28 = v5_6;
                                                            v5_1 = v8_15;
                                                            v6_0.a = v5_1;
                                                            v6_0.b = v1_28;
                                                            v6_0.c = v4_5;
                                                            v6_0.d = v3_7;
                                                            v6_0.e = 0;
                                                            v6_0.i = 10;
                                                            int v7_15 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.K(v6_0);
                                                            if (v7_15 != v2_2) {
                                                                v8_8 = v1_28;
                                                                v1_1 = v7_15;
                                                                if (!((Boolean) v1_1).booleanValue()) {
                                                                    v6_0.a = v8_8;
                                                                    v6_0.b = v4_5;
                                                                    v6_0.c = v3_7;
                                                                    v6_0.d = 0;
                                                                    v6_0.i = 12;
                                                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.p(v6_0);
                                                                    if (v1_1 != v2_2) {
                                                                        v10_3 = v3_7;
                                                                        int v11_5 = v4_5;
                                                                        int v14_10 = v8_8;
                                                                        if (!((Boolean) v1_1).booleanValue()) {
                                                                            v3_1 = v11_5;
                                                                            v8_2 = v14_10;
                                                                            if (!v10_3.element) {
                                                                                v7_14 = v8_2;
                                                                                v6_0.a = v7_14;
                                                                                v6_0.b = v3_1;
                                                                                v6_0.c = 0;
                                                                                v6_0.i = 20;
                                                                                v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.U(v6_0);
                                                                                if (v1_1 != v2_2) {
                                                                                    if (!((Boolean) v1_1).booleanValue()) {
                                                                                        v6_0.a = v7_14;
                                                                                        v6_0.b = v3_1;
                                                                                        v6_0.i = 23;
                                                                                        v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.N(v6_0);
                                                                                        if (v1_1 != v2_2) {
                                                                                            if (!((Boolean) v1_1).booleanValue()) {
                                                                                            } else {
                                                                                                v6_0.a = v7_14;
                                                                                                v6_0.b = v3_1;
                                                                                                v6_0.i = 24;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                                                    v6_0.a = v7_14;
                                                                                                    v6_0.b = v3_1;
                                                                                                    v6_0.i = 25;
                                                                                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.u(0, v6_0);
                                                                                                    if (v1_1 != v2_2) {
                                                                                                        int v9_2 = v7_14;
                                                                                                        int v1_74 = ((String) v1_1);
                                                                                                        Object v4_54 = com.yunke.helper.script.Script.a.n();
                                                                                                        int v5_27 = new StringBuilder();
                                                                                                        v5_27.append("私信发送内容");
                                                                                                        v5_27.append(v1_74);
                                                                                                        com.yunke.util.j.a(v4_54, v5_27.toString());
                                                                                                        if ((android.text.TextUtils.isEmpty(v1_74)) || (v3_1 == 0)) {
                                                                                                        } else {
                                                                                                            v6_0.a = v9_2;
                                                                                                            v6_0.b = v1_74;
                                                                                                            v6_0.i = 26;
                                                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                                                v3_33 = v1_74;
                                                                                                                v7_5 = v9_2;
                                                                                                                v6_0.a = v7_5;
                                                                                                                v6_0.b = v3_33;
                                                                                                                v6_0.i = 27;
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                                                                                                    v6_0.a = 0;
                                                                                                                    v6_0.b = 0;
                                                                                                                    v6_0.i = 28;
                                                                                                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.m(v3_33, v7_5, v6_0);
                                                                                                                    if (v1_1 != v2_2) {
                                                                                                                        ((Boolean) v1_1).getClass();
                                                                                                                        v6_0.i = 29;
                                                                                                                        v14_6 = 1000;
                                                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6_0) != v2_2) {
                                                                                                                            v5_15 = 0;
                                                                                                                            v11_0 = 0;
                                                                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                                                                            v6_0.i = 30;
                                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_6, v6_0) != v2_2) {
                                                                                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v5_15, v5_15, 2, v11_0);
                                                                                                                                v6_0.i = 31;
                                                                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v14_6, v6_0) != v2_2) {
                                                                                                                                    return kotlin.Unit.INSTANCE;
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
                                                                                        v6_0.a = v7_14;
                                                                                        v6_0.b = v3_1;
                                                                                        v6_0.i = 21;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                                            v6_0.a = v7_14;
                                                                                            v6_0.b = v3_1;
                                                                                            v6_0.i = 22;
                                                                                            if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.V(v7_14, v6_0) != v2_2) {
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
                                                                                v6_0.a = v8_2;
                                                                                v6_0.b = v3_1;
                                                                                v6_0.c = 0;
                                                                                v6_0.i = 15;
                                                                                v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.u(1, v6_0);
                                                                                if (v1_1 != v2_2) {
                                                                                    int v10_5 = v3_1;
                                                                                    int v11_8 = v8_2;
                                                                                    int v1_50 = ((String) v1_1);
                                                                                    int v3_45 = com.yunke.helper.script.Script.a.n();
                                                                                    Object v4_39 = new StringBuilder();
                                                                                    v4_39.append("评论发送内容");
                                                                                    v4_39.append(v1_50);
                                                                                    com.yunke.util.j.a(v3_45, v4_39.toString());
                                                                                    if (android.text.TextUtils.isEmpty(v1_50)) {
                                                                                        v3_1 = v10_5;
                                                                                        v7_14 = v11_8;
                                                                                    } else {
                                                                                        int v3_52 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(1).z("评论").w0(1);
                                                                                        v6_0.a = v11_8;
                                                                                        v6_0.b = v10_5;
                                                                                        v6_0.c = v1_50;
                                                                                        v6_0.i = 16;
                                                                                        int v3_54 = com.yunke.rpa.uni.BySelector.m0(v3_52, 0, v6_0, 1, 0);
                                                                                        if (v3_54 != v2_2) {
                                                                                            v8_0 = v1_50;
                                                                                            v1_1 = v3_54;
                                                                                            v9_0 = v10_5;
                                                                                            v12_0 = v11_8;
                                                                                            v3_56 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                            if ((v3_56 == 0) || (android.text.TextUtils.isEmpty(v3_56.F()))) {
                                                                                                v3_1 = v9_0;
                                                                                                v7_14 = v12_0;
                                                                                            } else {
                                                                                                v6_0.a = v12_0;
                                                                                                v6_0.b = v9_0;
                                                                                                v6_0.c = v8_0;
                                                                                                v6_0.d = v3_56;
                                                                                                v6_0.i = 17;
                                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备去发评论", v6_0) != v2_2) {
                                                                                                    int v5_24 = v8_0;
                                                                                                    Object v4_46 = v12_0;
                                                                                                    v6_0.a = v4_46;
                                                                                                    v6_0.b = v9_0;
                                                                                                    v6_0.c = 0;
                                                                                                    v6_0.d = 0;
                                                                                                    v6_0.i = 18;
                                                                                                    int v8_29 = v6_0;
                                                                                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.T(v4_46, v5_24, v3_56, 1, v8_29);
                                                                                                    v6_0 = v8_29;
                                                                                                    if (v1_1 != v2_2) {
                                                                                                        v7_25 = v4_46;
                                                                                                        v3_59 = v9_0;
                                                                                                        if (!((Boolean) v1_1).booleanValue()) {
                                                                                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                        }
                                                                                                        v6_0.a = v7_25;
                                                                                                        v6_0.b = v3_59;
                                                                                                        v6_0.i = 19;
                                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                                                                            v9_0 = v3_59;
                                                                                                            v12_0 = v7_25;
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
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            int v3_40 = v17_0;
                                                                            int v1_43 = com.yunke.rpa.api.By.a.q("android.widget.Button").r(v3_40).n0("关注").w0(v3_40);
                                                                            v6_0.a = v14_10;
                                                                            v6_0.b = v11_5;
                                                                            v6_0.c = v10_3;
                                                                            v6_0.i = 13;
                                                                            v1_1 = com.yunke.rpa.uni.BySelector.m0(v1_43, 0, v6_0, 1, 0);
                                                                            if (v1_1 != v2_2) {
                                                                                v3_3 = v10_3;
                                                                                v8_4 = v11_5;
                                                                                v4_1 = v14_10;
                                                                                int v1_44 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                if (v1_44 == 0) {
                                                                                    v10_3 = v3_3;
                                                                                    v3_1 = v8_4;
                                                                                    v8_2 = v4_1;
                                                                                } else {
                                                                                    com.yunke.rpa.uni.UiObject.u(v1_44, 0, 0, 2, 0);
                                                                                    v4_1.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                                    v6_0.a = v4_1;
                                                                                    v6_0.b = v8_4;
                                                                                    v6_0.c = v3_3;
                                                                                    v6_0.i = 14;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v6_0) != v2_2) {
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
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备点赞");
                                                                    v6_0.a = v8_8;
                                                                    v6_0.b = v4_5;
                                                                    v6_0.c = v3_7;
                                                                    v6_0.d = 0;
                                                                    v6_0.i = 11;
                                                                    if (v5_1.e(v6_0) != v2_2) {
                                                                        v8_8.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(v17_0));
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            v6_0.a = v14_1;
                                                            v6_0.b = v8_12;
                                                            v6_0.c = v5_3;
                                                            v6_0.d = v4_9;
                                                            v6_0.e = v3_11;
                                                            v6_0.i = 9;
                                                            v17_0 = v10_0;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                com.yunke.rpa.uni.UiObject.u(v3_11, 0, 0, 2, 0);
                                                                v8_12.setCollect(kotlin.coroutines.jvm.internal.Boxing.boxInt(v17_0));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v17_0 = v10_0;
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v6_0.a = v8_17;
                                    v6_0.b = v5_8;
                                    v6_0.c = v4_13;
                                    v6_0.d = v3_16;
                                    v6_0.i = 5;
                                    v1_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.l(v6_0);
                                    if (v1_1 != v2_2) {
                                        if (!((Boolean) v1_1).booleanValue()) {
                                        } else {
                                            v3_16.element = v10_0;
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
                    return v2_2;
                }
            case 1:
                v3_23 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v4_21 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_21 = v6_0.f;
                v4_19 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v5_12 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                int v3_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                Object v4_17 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_3 = v3_20;
                v15_0 = v4_17;
                break;
            case 4:
                v3_16 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v4_13 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v5_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v8_17 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1;
                break;
            case 5:
                v3_16 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v4_13 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v5_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v8_17 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1;
                break;
            case 6:
                v3_16 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v4_13 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v5_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v8_17 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1;
                break;
            case 7:
                v3_7 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v4_5 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v5_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v8_15 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1;
                break;
            case 8:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6_0.e);
                v4_9 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v5_3 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v8_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v14_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1;
                break;
            case 9:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6_0.e);
                v4_9 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v5_3 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v8_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v14_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = 1;
                break;
            case 10:
                v3_7 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.d);
                v4_5 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v8_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.b);
                v5_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = 1;
                break;
            case 11:
                v3_7 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                v4_5 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = 1;
                break;
            case 12:
                v3_7 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                v4_5 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = 1;
                break;
            case 13:
                v3_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                Object v4_3 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v8_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_4 = v4_3;
                v4_1 = v8_6;
                break;
            case 14:
                v3_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                v8_4 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v4_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 15:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 16:
                int v3_69 = ((String) v6_0.c);
                int v8_35 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v9_5 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = v9_5;
                v9_0 = v8_35;
                v8_0 = v3_69;
                break;
            case 17:
                v3_56 = ((com.yunke.rpa.uni.UiObject) v6_0.d);
                v8_0 = ((String) v6_0.c);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v12_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 18:
                v3_59 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v8_32 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_25 = v8_32;
                break;
            case 19:
                v3_59 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 20:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 21:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 22:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 23:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 24:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 25:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 26:
                v3_33 = ((String) v6_0.b);
                v7_5 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 27:
                v3_33 = ((String) v6_0.b);
                v7_5 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 29:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_6 = 1000;
                break;
            case 30:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_15 = 0;
                v11_0 = 0;
                v14_6 = 1000;
                break;
            case 31:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object l(kotlin.coroutines.Continuation p5)
    {
        com.blankj.utilcode.util.g1.c();
        kotlin.Unit v5_0 = com.yunke.rpa.api.By.a;
        long v0_3 = com.yunke.rpa.api.By.M0(v5_0, 0, 0, 2, 0);
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("列表滚动 scroll=");
        v2_1.append(v0_3);
        com.yunke.util.j.a(v1_2, v2_1.toString());
        v5_0.P0(1000);
        return kotlin.Unit.INSTANCE;
    }

    public final Object m(com.yunke.repository.db.table.AppInstanceModel p36, int p37, kotlin.coroutines.Continuation p38)
    {
        String v2_1;
        if (!(p38 instanceof com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$f)) {
            v2_1 = new com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$f(this, p38);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$f) p38);
            Object v3_2 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$f) p38).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript$f) p38).e = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript v9_0;
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript v4_3;
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript v4_0;
        String v1_11 = v2_1.c;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript v4_2 = v2_1.e;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v1_11);
            v2_1.a = this;
            v4_3 = p37;
            v2_1.b = p37;
            v2_1.e = 1;
            v1_11 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v2_1);
            if (v1_11 != v3_1) {
                v9_0 = this;
                if (((Boolean) v1_11).booleanValue()) {
                    v2_1.a = v9_0;
                    v2_1.b = v4_3;
                    v2_1.e = 2;
                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.m(v2_1) != v3_1) {
                        String v1_22 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "首页", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                        if ((v1_22 != null) && (v1_22.length() != 0)) {
                            return "没找到首页";
                        } else {
                            com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.d = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(kotlin.ranges.RangesKt.coerceAtLeast((v4_3 - 2), 1), (v4_3 + 2)), kotlin.random.Random.Default);
                            com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.c = 0;
                            v2_1.a = v9_0;
                            v2_1.e = 3;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v2_1) != v3_1) {
                                v4_0 = v9_0;
                                String v1_6 = com.yunke.helper.script.Script.a.n();
                                kotlin.ranges.IntRange v7_1 = new StringBuilder();
                                v7_1.append("查看数量");
                                v7_1.append(com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.d);
                                com.yunke.util.j.a(v1_6, v7_1.toString());
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                v2_1.a = 0;
                                v2_1.e = 4;
                                String v1_10 = v4_0.b(v2_1);
                                if (v1_10 != v3_1) {
                                    return v1_10;
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                    return "未找到主界面";
                }
            }
        } else {
            if (v4_2 == 1) {
                v4_3 = v2_1.b;
                v9_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
            } else {
                if (v4_2 == 2) {
                    v4_3 = v2_1.b;
                    v9_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_11);
                } else {
                    if (v4_2 == 3) {
                        v4_0 = ((com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_11);
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_11);
                            return v1_11;
                        }
                    }
                }
            }
        }
        return v3_1;
    }
}
