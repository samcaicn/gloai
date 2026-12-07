package com.yunke.helper.script.growupnew;
public final class TiktokGrowHomeTJVideoScript {
    public static final com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript a;
    private static java.util.List b;
    private static int c;
    private static int d;
    private static String e;
    private static int f;
    public static final int g;

    static TiktokGrowHomeTJVideoScript()
    {
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.a = new com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript();
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.b = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.e = "";
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.g = 8;
        return;
    }

    private TiktokGrowHomeTJVideoScript()
    {
        return;
    }

    private final boolean c()
    {
        return 0;
    }

    public final Object a(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$a)) {
            v0_3 = new com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$a(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$a) p9);
            long v1_6 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$a) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$a) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$a v4 = v0_3;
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

    public final Object b(kotlin.coroutines.Continuation p34)
    {
        Object v2_0;
        Object v1_3;
        if (!(p34 instanceof com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$b)) {
            v2_0 = this;
            v1_3 = new com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$b(this, p34);
        } else {
            v1_3 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$b) p34);
            Object v2_94 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$b) p34).k;
            if ((v2_94 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$b) p34).k = (v2_94 - -2147483648);
                v2_0 = this;
            }
        }
        boolean v0_22;
        int v4_1;
        boolean v0_32;
        int v4_2;
        boolean v0_4;
        boolean v0_31;
        int v4_3;
        Object v1_7;
        boolean v0_21;
        StringBuilder v13_9;
        boolean v5_49;
        boolean v5_50;
        int v14_14;
        int v4_8;
        StringBuilder v13_29;
        int v4_9;
        Object v2_34;
        boolean v0_102;
        int v4_10;
        int v14_16;
        boolean v0_123;
        boolean v0_103;
        boolean v23_1;
        Object v2_30;
        boolean v0_1;
        int v8_8;
        StringBuilder v13_22;
        boolean v0_40;
        int v4_13;
        Object v1_2;
        int v4_14;
        boolean v0_51;
        com.yunke.rpa.uni.BySelector v26_5;
        int v4_19;
        int v9_0;
        StringBuilder v13_14;
        Object v22_0;
        boolean v0_11;
        StringBuilder v13_7;
        boolean v0_180;
        Object v1_16;
        Object v2_24;
        int v4_21;
        boolean v0_10;
        int v25_0;
        Object v2_39;
        boolean v0_104;
        int v4_22;
        Object v2_1;
        int v4_24;
        Object v2_23;
        Object v1_11;
        boolean v0_7;
        int v9_6;
        int v4_25;
        Object v1_15;
        Object v2_40;
        int v4_26;
        boolean v0_59;
        int v10_12;
        boolean v0_172;
        int v9_8;
        boolean v0_76;
        int v4_28;
        int v9_9;
        boolean v0_116;
        int v4_29;
        int v4_31;
        int v9_13;
        int v9_15;
        int v4_34;
        int v9_16;
        StringBuilder v13_24;
        boolean v0_136;
        Object v1_1;
        boolean v0_42;
        StringBuilder v13_31;
        int v4_41;
        int v9_23;
        int v4_42;
        int v11_7;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v24_0;
        int v4_43;
        boolean v0_38;
        int v9_25;
        StringBuilder v13_1;
        boolean v0_23;
        int v9_26;
        boolean v0_62;
        boolean v0_122;
        Object v1_25;
        int v9_28;
        long v21_4;
        boolean v23_0;
        Object v2_46;
        int v9_29;
        Object v2_49;
        Object v2_38;
        int v9_32;
        int v9_33;
        Object v1_28;
        boolean v5_25;
        int v14_3;
        int v9_35;
        boolean v0_95;
        int v20;
        int v9_38;
        boolean v0_92;
        StringBuilder v13_19;
        boolean v0_143;
        boolean v0_98;
        boolean v0_64;
        Object v1_29;
        StringBuilder v13_20;
        boolean v0_131;
        boolean v5_35;
        boolean v0_130;
        StringBuilder v13_25;
        boolean v0_88;
        boolean v0_128;
        long v7_20;
        boolean v0_67;
        boolean v0_85;
        Object v1_4;
        Object v2_21;
        boolean v0_96;
        Object v1_27;
        Object v1_5;
        Object v1_13;
        boolean v0_82;
        boolean v0_144;
        StringBuilder v13_28;
        boolean v5_44;
        boolean v0_86;
        boolean v0_72 = v1_3.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v5_58 = "到时间了";
        long v7_27 = "@";
        int v8_13 = "TextView";
        int v10_20 = "点击进入直播间";
        int v11_9 = "到数量了";
        switch (v1_3.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_72);
                v0_11 = v2_0;
                int v4_4 = com.yunke.helper.script.Script.a;
                if (!v4_4.h()) {
                    v1_3.a = v0_11;
                    v1_3.k = 1;
                    int v4_6 = v0_11.d(v1_3);
                    if (v4_6 != v3_0) {
                        v1_2 = v0_11;
                        v0_10 = v4_6;
                        v4_3 = v1_3;
                        if (!((Boolean) v0_10).booleanValue()) {
                            v4_3.a = v1_2;
                            v4_3.k = 2;
                            v0_7 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.D(v4_3);
                            if (v0_7 != v3_0) {
                                if (!((Boolean) v0_7).booleanValue()) {
                                    v4_3.a = v1_2;
                                    v4_3.k = 3;
                                    v0_4 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.B(v4_3);
                                    if (v0_4 != v3_0) {
                                        v4_2 = v1_2;
                                        v1_3 = v4_3;
                                        boolean v0_18 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_4);
                                        v1_3.a = v4_2;
                                        v1_3.b = v0_18;
                                        v1_3.k = 4;
                                        int v9_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.A(v1_3);
                                        if (v9_5 != v3_0) {
                                            v1_1 = v0_18;
                                            v0_1 = v9_5;
                                            v9_0 = v4_2;
                                            v4_1 = v1_3;
                                            boolean v0_19 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v0_1);
                                            StringBuilder v13_5 = com.yunke.rpa.api.By.a.S0(v10_20).w0(1);
                                            v4_1.a = v9_0;
                                            v4_1.b = v1_1;
                                            v4_1.c = v0_19;
                                            v4_1.k = 5;
                                            long v21_5 = v0_19;
                                            int v14_2 = v1_1;
                                            StringBuilder v13_6 = v13_5.l0(3000, v4_1);
                                            if (v13_6 != v3_0) {
                                                v1_3 = v4_1;
                                                v0_21 = v13_6;
                                                v4_8 = v21_5;
                                                v13_7 = v9_0;
                                                v9_6 = v14_2;
                                                v0_22 = ((com.yunke.rpa.uni.UiObject) v0_21);
                                                if (v0_22) {
                                                    v14_3 = v5_58;
                                                    v2_1 = v1_3;
                                                    v4_10 = v9_6;
                                                    v1_4 = v4_8;
                                                    int v9_10;
                                                    boolean v5_3 = com.yunke.helper.script.Script.a.n();
                                                    if (!v0_22) {
                                                        v9_10 = 0;
                                                    } else {
                                                        v9_10 = v0_22.Q0();
                                                    }
                                                    v21_4 = v10_20;
                                                    int v10_1 = new StringBuilder();
                                                    v22_0 = v14_3;
                                                    v10_1.append("advNode！=null  liveNode !=null  liveNode text=");
                                                    v10_1.append(v9_10);
                                                    com.yunke.util.j.a(v5_3, v10_1.toString());
                                                    if (!v0_22) {
                                                        boolean v0_37 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m(v8_13).r0(v7_27).w0(1);
                                                        v2_1.a = v13_7;
                                                        v2_1.b = v4_10;
                                                        v2_1.c = v1_4;
                                                        v2_1.d = 0;
                                                        v2_1.k = 20;
                                                        v0_38 = v0_37.l0(1500, v2_1);
                                                        if (v0_38 != v3_0) {
                                                            v9_13 = v13_7;
                                                            int v10_2;
                                                            boolean v0_39 = ((com.yunke.rpa.uni.UiObject) v0_38);
                                                            boolean v5_8 = com.yunke.helper.script.Script.a.n();
                                                            if (!v0_39) {
                                                                v10_2 = 0;
                                                            } else {
                                                                v10_2 = 1;
                                                            }
                                                            StringBuilder v13_11;
                                                            if (!v0_39) {
                                                                v13_11 = 0;
                                                            } else {
                                                                v13_11 = v0_39.Q0();
                                                            }
                                                            int v14_11 = new StringBuilder();
                                                            v23_0 = v11_9;
                                                            v14_11.append("titleNode ");
                                                            v14_11.append(v10_2);
                                                            v14_11.append("  text=");
                                                            v14_11.append(v13_11);
                                                            com.yunke.util.j.a(v5_8, v14_11.toString());
                                                            if (v0_39) {
                                                                int v10_4 = v0_39.Q0();
                                                                if (kotlin.text.StringsKt.contains$default(v10_4, v7_27, 0, 2, 0)) {
                                                                    v10_4 = v10_4.substring(1);
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "this as java.lang.String).substring(startIndex)");
                                                                }
                                                                v1_4.setThirdUserNickname(v10_4);
                                                                v2_1.a = v9_13;
                                                                v2_1.b = v4_10;
                                                                v2_1.c = v1_4;
                                                                v2_1.d = v0_39;
                                                                v2_1.e = v10_4;
                                                                v2_1.k = 22;
                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v2_1) != v3_0) {
                                                                    v13_14 = v4_10;
                                                                    v14_14 = v9_13;
                                                                    v4_19 = v0_39;
                                                                    v9_16 = v1_4;
                                                                    v1_3 = v2_1;
                                                                    v0_40 = v10_4;
                                                                    boolean v5_14 = new StringBuilder();
                                                                    v5_14.append("进入");
                                                                    v5_14.append(v0_40);
                                                                    v5_14.append("的视频");
                                                                    boolean v5_15 = v5_14.toString();
                                                                    v1_3.a = v14_14;
                                                                    v1_3.b = v13_14;
                                                                    v1_3.c = v9_16;
                                                                    v1_3.d = v4_19;
                                                                    v1_3.e = v0_40;
                                                                    v1_3.k = 23;
                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v5_15, v1_3) != v3_0) {
                                                                        v1_3.a = v14_14;
                                                                        v1_3.b = v13_14;
                                                                        v1_3.c = v9_16;
                                                                        v1_3.d = v4_19;
                                                                        v1_3.e = v0_40;
                                                                        v1_3.k = 24;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_3) != v3_0) {
                                                                            Object v2_19 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/desc").m(v8_13).w0(1);
                                                                            v1_3.a = v14_14;
                                                                            v1_3.b = v13_14;
                                                                            v1_3.c = v9_16;
                                                                            v1_3.d = v4_19;
                                                                            v1_3.e = v0_40;
                                                                            v1_3.k = 25;
                                                                            Object v2_20 = v2_19.l0(1000, v1_3);
                                                                            if (v2_20 != v3_0) {
                                                                                v1_7 = v0_40;
                                                                                v0_42 = v2_20;
                                                                                v2_21 = v1_3;
                                                                                boolean v5_20;
                                                                                boolean v0_44 = ((com.yunke.rpa.uni.UiObject) v0_42);
                                                                                if (!v0_44) {
                                                                                    v5_20 = "";
                                                                                } else {
                                                                                    v5_20 = v0_44.Q0();
                                                                                    if (!v5_20) {
                                                                                    }
                                                                                }
                                                                                boolean v0_45;
                                                                                int v10_10 = com.yunke.helper.script.Script.a;
                                                                                int v11_3 = v10_10.n();
                                                                                if (!v0_44) {
                                                                                    v0_45 = 0;
                                                                                } else {
                                                                                    v0_45 = 1;
                                                                                }
                                                                                v24_0 = v7_27;
                                                                                long v7_1 = new StringBuilder();
                                                                                v25_0 = v8_13;
                                                                                v7_1.append("descNode ");
                                                                                v7_1.append(v0_45);
                                                                                v7_1.append("  text=");
                                                                                v7_1.append(v5_20);
                                                                                com.yunke.util.j.a(v11_3, v7_1.toString());
                                                                                if (!kotlin.text.StringsKt.contains$default(v5_20, "广告", 0, 2, 0)) {
                                                                                    boolean v0_50;
                                                                                    v9_16.setTitle(v5_20);
                                                                                    if (v5_20.length() != 0) {
                                                                                        v0_50 = v5_20;
                                                                                    } else {
                                                                                        v0_50 = "暂无标题内容";
                                                                                    }
                                                                                    boolean v5_22 = new StringBuilder();
                                                                                    v5_22.append(v1_7);
                                                                                    v5_22.append(v0_50);
                                                                                    Object v1_8 = v5_22.toString();
                                                                                    if (com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.b.contains(v1_8)) {
                                                                                        v5_25 = v23_0;
                                                                                        int v11 = 2;
                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_8, com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.e)) {
                                                                                            com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.f = 0;
                                                                                        } else {
                                                                                            boolean v0_54 = com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.f;
                                                                                            if (v0_54 <= 10) {
                                                                                                com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.f = (v0_54 + 1);
                                                                                            } else {
                                                                                                return "到底了";
                                                                                            }
                                                                                        }
                                                                                        boolean v0_56 = v10_10.n();
                                                                                        StringBuilder v13_18 = new StringBuilder();
                                                                                        v13_18.append(com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.e);
                                                                                        v13_18.append("---");
                                                                                        v13_18.append(com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.f);
                                                                                        com.yunke.util.j.a(v0_56, v13_18.toString());
                                                                                        v2_21.a = v14_14;
                                                                                        v2_21.b = v1_8;
                                                                                        v10_12 = 0;
                                                                                        v2_21.c = 0;
                                                                                        v2_21.d = 0;
                                                                                        v2_21.e = 0;
                                                                                        v2_21.k = 28;
                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.c(v2_21) != v3_0) {
                                                                                            v0_59 = v1_8;
                                                                                            v1_3 = v2_21;
                                                                                            com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.e = v0_59;
                                                                                            v1_3.a = v14_14;
                                                                                            v1_3.b = v10_12;
                                                                                            v1_3.h = 1;
                                                                                            v1_3.k = 29;
                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("视频浏览过，准备匹配下一条视频", v1_3) != v3_0) {
                                                                                                v0_62 = 1;
                                                                                                v20 = v0_62;
                                                                                                v0_11 = v14_14;
                                                                                            } else {
                                                                                                return v3_0;
                                                                                            }
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.b.add(v1_8);
                                                                                        v2_21.a = v14_14;
                                                                                        v2_21.b = v13_14;
                                                                                        v2_21.c = v9_16;
                                                                                        v2_21.d = v4_19;
                                                                                        v2_21.e = v0_50;
                                                                                        v2_21.k = 30;
                                                                                        Object v1_10 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.G(v2_21);
                                                                                        if (v1_10 != v3_0) {
                                                                                            v1_11 = v0_50;
                                                                                            v0_64 = v1_10;
                                                                                            v9_23 = v4_19;
                                                                                            v4_21 = v13_14;
                                                                                            v13_19 = v9_16;
                                                                                            v0_67 = (((Number) v0_64).intValue() * 1000);
                                                                                            long v7_3 = ((long) v0_67);
                                                                                            v2_21.a = v14_14;
                                                                                            v2_21.b = v4_21;
                                                                                            v2_21.c = v13_19;
                                                                                            v2_21.d = v9_23;
                                                                                            v2_21.e = v1_11;
                                                                                            v2_21.h = v0_67;
                                                                                            v2_21.k = 31;
                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v7_3, v2_21) != v3_0) {
                                                                                                v4_22 = v1_11;
                                                                                                v1_3 = v2_21;
                                                                                                v2_23 = v4_21;
                                                                                                boolean v5_31 = com.yunke.helper.script.Script.a.n();
                                                                                                long v7_5 = new StringBuilder();
                                                                                                v7_5.append("查看时间");
                                                                                                v7_5.append(v0_67);
                                                                                                com.yunke.util.j.a(v5_31, v7_5.toString());
                                                                                                com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.c = (com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.c + 1);
                                                                                                boolean v0_75 = new kotlin.jvm.internal.Ref$BooleanRef();
                                                                                                com.yunke.rpa.uni.BySelector v26_0 = com.yunke.rpa.api.By.a.q("LinearLayout").r(1).w("评论").w0(1);
                                                                                                v1_3.a = v14_14;
                                                                                                v1_3.b = v2_23;
                                                                                                v1_3.c = v13_19;
                                                                                                v1_3.d = v9_23;
                                                                                                v1_3.e = v4_22;
                                                                                                v1_3.f = v0_75;
                                                                                                v1_3.k = 32;
                                                                                                Object v29_0 = v1_3;
                                                                                                Object v1_12 = com.yunke.rpa.uni.BySelector.m0(v26_0, 0, v29_0, 1, 0);
                                                                                                if (v1_12 != v3_0) {
                                                                                                    v1_13 = v0_75;
                                                                                                    v0_76 = v1_12;
                                                                                                    v5_35 = v4_22;
                                                                                                    v4_25 = v9_23;
                                                                                                    v9_25 = v13_19;
                                                                                                    v13_20 = v2_23;
                                                                                                    v2_24 = v29_0;
                                                                                                    boolean v0_77 = ((com.yunke.rpa.uni.UiObject) v0_76);
                                                                                                    if ((!v0_77) || ((android.text.TextUtils.isEmpty(v0_77.F())) || (android.text.TextUtils.isEmpty(v5_35)))) {
                                                                                                        v0_85 = v1_13;
                                                                                                        v1_3 = v2_24;
                                                                                                        v1_3.a = v14_14;
                                                                                                        v1_3.b = v13_20;
                                                                                                        v1_3.c = v9_25;
                                                                                                        v1_3.d = v4_25;
                                                                                                        v1_3.e = v0_85;
                                                                                                        v1_3.f = 0;
                                                                                                        v1_3.k = 34;
                                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_3) != v3_0) {
                                                                                                            com.yunke.rpa.uni.BySelector v26_1 = com.yunke.rpa.api.By.a.q("LinearLayout").r(1).w("未点赞").w0(1);
                                                                                                            v1_3.a = v14_14;
                                                                                                            v1_3.b = v13_20;
                                                                                                            v1_3.c = v9_25;
                                                                                                            v1_3.d = v4_25;
                                                                                                            v1_3.e = v0_85;
                                                                                                            v1_3.k = 35;
                                                                                                            Object v29_1 = v1_3;
                                                                                                            Object v1_14 = com.yunke.rpa.uni.BySelector.m0(v26_1, 0, v29_1, 1, 0);
                                                                                                            if (v1_14 != v3_0) {
                                                                                                                v1_15 = v0_85;
                                                                                                                v0_86 = v1_14;
                                                                                                                v2_34 = v29_1;
                                                                                                                boolean v0_87 = ((com.yunke.rpa.uni.UiObject) v0_86);
                                                                                                                if (!v0_87) {
                                                                                                                    boolean v0_101 = v1_15;
                                                                                                                    com.yunke.rpa.uni.BySelector v26_3 = com.yunke.rpa.api.By.a.q("LinearLayout").r(1).w("收藏").w0(1);
                                                                                                                    v2_34.a = v14_14;
                                                                                                                    v2_34.b = v13_20;
                                                                                                                    v2_34.c = v9_25;
                                                                                                                    v2_34.d = v4_25;
                                                                                                                    v2_34.e = v0_101;
                                                                                                                    v2_34.f = 0;
                                                                                                                    v2_34.k = 39;
                                                                                                                    Object v29_2 = v2_34;
                                                                                                                    Object v1_24 = com.yunke.rpa.uni.BySelector.m0(v26_3, 0, v29_2, 1, 0);
                                                                                                                    if (v1_24 != v3_0) {
                                                                                                                        v1_25 = v0_101;
                                                                                                                        v0_102 = v1_24;
                                                                                                                        v2_38 = v29_2;
                                                                                                                        v0_103 = ((com.yunke.rpa.uni.UiObject) v0_102);
                                                                                                                        if (!v0_103) {
                                                                                                                            boolean v0_115 = v1_25;
                                                                                                                            Object v1_26 = v2_38;
                                                                                                                            if (!v14_14.c()) {
                                                                                                                                v1_26.a = v14_14;
                                                                                                                                v1_26.b = v13_20;
                                                                                                                                v1_26.c = v9_25;
                                                                                                                                v1_26.d = v4_25;
                                                                                                                                v1_26.e = v0_115;
                                                                                                                                v1_26.f = 0;
                                                                                                                                v1_26.g = 0;
                                                                                                                                v1_26.k = 43;
                                                                                                                                Object v2_45 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.p(v1_26);
                                                                                                                                if (v2_45 != v3_0) {
                                                                                                                                    v1_27 = v0_115;
                                                                                                                                    v0_116 = v2_45;
                                                                                                                                    v2_46 = v1_26;
                                                                                                                                    if (((Boolean) v0_116).booleanValue()) {
                                                                                                                                        v2_46.a = v14_14;
                                                                                                                                        v2_46.b = v13_20;
                                                                                                                                        v2_46.c = v9_25;
                                                                                                                                        v2_46.d = v4_25;
                                                                                                                                        v2_46.e = v1_27;
                                                                                                                                        v2_46.k = 44;
                                                                                                                                        if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.t(v9_25, v4_25, v2_46) == v3_0) {
                                                                                                                                            return v3_0;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v0_122 = v1_27;
                                                                                                                                    v1_3 = v2_46;
                                                                                                                                    v1_3.a = v14_14;
                                                                                                                                    v1_3.b = v13_20;
                                                                                                                                    v1_3.c = v9_25;
                                                                                                                                    v1_3.d = v4_25;
                                                                                                                                    v1_3.e = v0_122;
                                                                                                                                    v1_3.k = 45;
                                                                                                                                    Object v2_48 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.H(v1_3);
                                                                                                                                    if (v2_48 != v3_0) {
                                                                                                                                        v1_29 = v0_122;
                                                                                                                                        v0_123 = v2_48;
                                                                                                                                        v2_49 = v1_3;
                                                                                                                                        if (!((Boolean) v0_123).booleanValue()) {
                                                                                                                                            if (!v14_14.c()) {
                                                                                                                                                com.yunke.rpa.uni.BySelector v26_6 = com.yunke.rpa.api.By.a.q("LinearLayout").r(1).w("评论").w0(1);
                                                                                                                                                v2_49.a = v14_14;
                                                                                                                                                v2_49.b = v13_20;
                                                                                                                                                v2_49.c = v9_25;
                                                                                                                                                v2_49.d = v1_29;
                                                                                                                                                v2_49.e = 0;
                                                                                                                                                v2_49.k = 52;
                                                                                                                                                Object v29_5 = v2_49;
                                                                                                                                                v0_143 = com.yunke.rpa.uni.BySelector.m0(v26_6, 0, v29_5, 1, 0);
                                                                                                                                                if (v0_143 != v3_0) {
                                                                                                                                                    v4_24 = v1_29;
                                                                                                                                                    v1_3 = v29_5;
                                                                                                                                                    v0_144 = ((com.yunke.rpa.uni.UiObject) v0_143);
                                                                                                                                                    if ((!v0_144) || (android.text.TextUtils.isEmpty(v0_144.F()))) {
                                                                                                                                                        v4_41 = v9_25;
                                                                                                                                                        v9_33 = v13_20;
                                                                                                                                                        v13_1 = v14_14;
                                                                                                                                                        v1_3.a = v13_1;
                                                                                                                                                        v1_3.b = v9_33;
                                                                                                                                                        v1_3.c = v4_41;
                                                                                                                                                        v1_3.d = 0;
                                                                                                                                                        v1_3.e = 0;
                                                                                                                                                        v1_3.k = 57;
                                                                                                                                                        v0_72 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.N(v1_3);
                                                                                                                                                        if (v0_72 != v3_0) {
                                                                                                                                                            if (!((Boolean) v0_72).booleanValue()) {
                                                                                                                                                                v13_29 = v9_33;
                                                                                                                                                                v9_35 = v13_1;
                                                                                                                                                                boolean v0_157 = new java.util.ArrayList();
                                                                                                                                                                v0_157.add(v4_41);
                                                                                                                                                                v13_29.setLogs(v0_157);
                                                                                                                                                                v1_3.a = v9_35;
                                                                                                                                                                v1_3.b = 0;
                                                                                                                                                                v1_3.c = 0;
                                                                                                                                                                v1_3.k = 60;
                                                                                                                                                                if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.I(v13_29, v1_3) != v3_0) {
                                                                                                                                                                    v4_42 = v9_35;
                                                                                                                                                                    v1_3.a = v4_42;
                                                                                                                                                                    v1_3.k = 61;
                                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.c(v1_3) != v3_0) {
                                                                                                                                                                        v13_31 = v4_42;
                                                                                                                                                                        v1_3.a = v13_31;
                                                                                                                                                                        v1_3.h = 1;
                                                                                                                                                                        v1_3.k = 62;
                                                                                                                                                                        v0_72 = v13_31.d(v1_3);
                                                                                                                                                                        if (v0_72 != v3_0) {
                                                                                                                                                                            v4_43 = 1;
                                                                                                                                                                            if (!((Boolean) v0_72).booleanValue()) {
                                                                                                                                                                                v5_25 = v23_0;
                                                                                                                                                                                v20 = v4_43;
                                                                                                                                                                                v0_11 = v13_31;
                                                                                                                                                                                int v4 = 10;
                                                                                                                                                                                int v19 = 0;
                                                                                                                                                                            } else {
                                                                                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v23_0);
                                                                                                                                                                                return "";
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            return v3_0;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        return v3_0;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    return v3_0;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                v1_3.a = v13_1;
                                                                                                                                                                v1_3.b = v9_33;
                                                                                                                                                                v1_3.c = v4_41;
                                                                                                                                                                v1_3.k = 58;
                                                                                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_3) != v3_0) {
                                                                                                                                                                    v13_29 = v9_33;
                                                                                                                                                                    v9_35 = v13_1;
                                                                                                                                                                    v1_3.a = v9_35;
                                                                                                                                                                    v1_3.b = v13_29;
                                                                                                                                                                    v1_3.c = v4_41;
                                                                                                                                                                    v1_3.k = 59;
                                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.O(v4_41, v1_3) != v3_0) {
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
                                                                                                                                                        Object v2_65 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "按钮", "评论"}));
                                                                                                                                                        boolean v5_70 = v0_144.F();
                                                                                                                                                        if (!v5_70) {
                                                                                                                                                            v1_3.a = v14_14;
                                                                                                                                                            v1_3.b = v13_20;
                                                                                                                                                            v1_3.c = v9_25;
                                                                                                                                                            v1_3.d = v4_24;
                                                                                                                                                            v1_3.e = v0_144;
                                                                                                                                                            v1_3.k = 54;
                                                                                                                                                            Object v2_68 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.u(1, v1_3);
                                                                                                                                                            if (v2_68 != v3_0) {
                                                                                                                                                                v2_30 = v0_144;
                                                                                                                                                                v0_92 = v2_68;
                                                                                                                                                                v0_51 = ((String) v0_92);
                                                                                                                                                                boolean v5_74 = com.yunke.helper.script.Script.a.n();
                                                                                                                                                                long v7_29 = new StringBuilder();
                                                                                                                                                                v7_29.append("评论发送内容");
                                                                                                                                                                v7_29.append(v0_51);
                                                                                                                                                                com.yunke.util.j.a(v5_74, v7_29.toString());
                                                                                                                                                                if ((!v4_24.element) || (android.text.TextUtils.isEmpty(v0_51))) {
                                                                                                                                                                } else {
                                                                                                                                                                    v1_3.a = v14_14;
                                                                                                                                                                    v1_3.b = v13_20;
                                                                                                                                                                    v1_3.c = v9_25;
                                                                                                                                                                    v1_3.d = v2_30;
                                                                                                                                                                    v1_3.e = v0_51;
                                                                                                                                                                    v1_3.k = 55;
                                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备去发评论", v1_3) != v3_0) {
                                                                                                                                                                        v14_16 = v13_20;
                                                                                                                                                                        v13_9 = v14_14;
                                                                                                                                                                        v4_9 = v9_25;
                                                                                                                                                                        v9_15 = v2_30;
                                                                                                                                                                        v1_3.a = v13_9;
                                                                                                                                                                        v1_3.b = v14_16;
                                                                                                                                                                        v1_3.c = v4_9;
                                                                                                                                                                        v1_3.d = 0;
                                                                                                                                                                        v1_3.e = 0;
                                                                                                                                                                        v1_3.k = 56;
                                                                                                                                                                        v0_72 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.M(v4_9, v0_51, v9_15, v1_3);
                                                                                                                                                                        if (v0_72 != v3_0) {
                                                                                                                                                                            v9_8 = v14_16;
                                                                                                                                                                            if (!((Boolean) v0_72).booleanValue()) {
                                                                                                                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                                                                            }
                                                                                                                                                                            v14_14 = v13_9;
                                                                                                                                                                            v13_20 = v9_8;
                                                                                                                                                                            v9_25 = v4_9;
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
                                                                                                                                                            v1_3.a = v14_14;
                                                                                                                                                            v1_3.b = v13_20;
                                                                                                                                                            v1_3.c = v9_25;
                                                                                                                                                            v1_3.d = v4_24;
                                                                                                                                                            v1_3.e = v0_144;
                                                                                                                                                            v1_3.k = 53;
                                                                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.b(v5_70, v2_65, v1_3) != v3_0) {
                                                                                                                                                                v1_28 = v0_144;
                                                                                                                                                                v2_40 = v1_3;
                                                                                                                                                                v0_144 = v1_28;
                                                                                                                                                                v1_3 = v2_40;
                                                                                                                                                            } else {
                                                                                                                                                                return v3_0;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    return v3_0;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                return v22_0;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            v2_49.a = v14_14;
                                                                                                                                            v2_49.b = v13_20;
                                                                                                                                            v2_49.c = v9_25;
                                                                                                                                            v2_49.d = v4_25;
                                                                                                                                            v2_49.e = v1_29;
                                                                                                                                            v2_49.k = 46;
                                                                                                                                            v0_128 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.u(0, v2_49);
                                                                                                                                            if (v0_128 != v3_0) {
                                                                                                                                                v26_5 = v4_25;
                                                                                                                                                v4_31 = v1_29;
                                                                                                                                                v1_3 = v2_49;
                                                                                                                                                v0_130 = ((String) v0_128);
                                                                                                                                                Object v2_51 = com.yunke.helper.script.Script.a.n();
                                                                                                                                                boolean v5_61 = new StringBuilder();
                                                                                                                                                v5_61.append("私信发送内容");
                                                                                                                                                v5_61.append(v0_130);
                                                                                                                                                com.yunke.util.j.a(v2_51, v5_61.toString());
                                                                                                                                                if (android.text.TextUtils.isEmpty(v0_130)) {
                                                                                                                                                    v1_29 = v4_31;
                                                                                                                                                    v2_49 = v1_3;
                                                                                                                                                } else {
                                                                                                                                                    v1_3.a = v14_14;
                                                                                                                                                    v1_3.b = v13_20;
                                                                                                                                                    v1_3.c = v9_25;
                                                                                                                                                    v1_3.d = v4_31;
                                                                                                                                                    v1_3.e = v0_130;
                                                                                                                                                    v1_3.k = 47;
                                                                                                                                                    Object v29_4 = v1_3;
                                                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v26_5, 0, 0, v29_4, 2, 0) != v3_0) {
                                                                                                                                                        v1_3 = v29_4;
                                                                                                                                                        v1_3.a = v14_14;
                                                                                                                                                        v1_3.b = v13_20;
                                                                                                                                                        v1_3.c = v9_25;
                                                                                                                                                        v1_3.d = v4_31;
                                                                                                                                                        v1_3.e = v0_130;
                                                                                                                                                        v1_3.k = 48;
                                                                                                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_0) {
                                                                                                                                                            v1_3.a = v14_14;
                                                                                                                                                            v1_3.b = v13_20;
                                                                                                                                                            v1_3.c = v9_25;
                                                                                                                                                            v1_3.d = v4_31;
                                                                                                                                                            v1_3.e = 0;
                                                                                                                                                            v1_3.k = 49;
                                                                                                                                                            v0_131 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.m(v0_130, v9_25, v1_3);
                                                                                                                                                            if (v0_131 != v3_0) {
                                                                                                                                                                if (((Boolean) v0_131).booleanValue()) {
                                                                                                                                                                    v2_49 = v1_3;
                                                                                                                                                                    v1_29 = v4_31;
                                                                                                                                                                } else {
                                                                                                                                                                    v1_3.a = v14_14;
                                                                                                                                                                    v1_3.b = v13_20;
                                                                                                                                                                    v1_3.c = v9_25;
                                                                                                                                                                    v1_3.d = v4_31;
                                                                                                                                                                    v1_3.k = 50;
                                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_3) != v3_0) {
                                                                                                                                                                        v0_136 = v4_31;
                                                                                                                                                                        v4_34 = v9_25;
                                                                                                                                                                        v9_32 = v13_20;
                                                                                                                                                                        v13_28 = v14_14;
                                                                                                                                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                                                                                                                        v1_3.a = v13_28;
                                                                                                                                                                        v1_3.b = v9_32;
                                                                                                                                                                        v1_3.c = v4_34;
                                                                                                                                                                        v1_3.d = v0_136;
                                                                                                                                                                        v1_3.k = 51;
                                                                                                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_3) != v3_0) {
                                                                                                                                                                            v2_49 = v1_3;
                                                                                                                                                                            v14_14 = v13_28;
                                                                                                                                                                            v1_29 = v0_136;
                                                                                                                                                                            v13_20 = v9_32;
                                                                                                                                                                            v9_25 = v4_34;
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
                                                                                                                                                    } else {
                                                                                                                                                        return v3_0;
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
                                                                                                                                return v22_0;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            v5_49 = v0_103.F();
                                                                                                                            if ((v5_49) && (v5_49.length() != 0)) {
                                                                                                                                v2_38.a = v14_14;
                                                                                                                                v2_38.b = v13_20;
                                                                                                                                v2_38.c = v9_25;
                                                                                                                                v2_38.d = v4_25;
                                                                                                                                v2_38.e = v1_25;
                                                                                                                                v2_38.f = v0_103;
                                                                                                                                v2_38.g = v5_49;
                                                                                                                                v2_38.k = 40;
                                                                                                                                long v7_19 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.k(v2_38);
                                                                                                                                if (v7_19 != v3_0) {
                                                                                                                                    v4_28 = v0_103;
                                                                                                                                    v0_104 = v7_19;
                                                                                                                                    v7_20 = v13_20;
                                                                                                                                    v13_24 = v4_25;
                                                                                                                                    v9_28 = v1_25;
                                                                                                                                    v1_3 = v2_38;
                                                                                                                                    v2_39 = v9_25;
                                                                                                                                    if ((!((Boolean) v0_104).booleanValue()) || (!kotlin.text.StringsKt.contains$default(v5_49, "未选中", 0, 2, 0))) {
                                                                                                                                        v2_38 = v1_3;
                                                                                                                                        v1_25 = v9_28;
                                                                                                                                        v9_25 = v2_39;
                                                                                                                                        v0_103 = v4_28;
                                                                                                                                        v4_25 = v13_24;
                                                                                                                                        v13_20 = v7_20;
                                                                                                                                        String v28 = "未";
                                                                                                                                        boolean v5_53 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                                                                                                                                        boolean v0_113 = v0_103.F();
                                                                                                                                        if (!v0_113) {
                                                                                                                                        } else {
                                                                                                                                            v2_38.a = v14_14;
                                                                                                                                            v2_38.b = v13_20;
                                                                                                                                            v2_38.c = v9_25;
                                                                                                                                            v2_38.d = v4_25;
                                                                                                                                            v2_38.e = v1_25;
                                                                                                                                            v2_38.f = 0;
                                                                                                                                            v2_38.g = 0;
                                                                                                                                            v2_38.k = 42;
                                                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.b(v0_113, v5_53, v2_38) != v3_0) {
                                                                                                                                            } else {
                                                                                                                                                return v3_0;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                                                                        v1_3.a = v14_14;
                                                                                                                                        v1_3.b = v7_20;
                                                                                                                                        v1_3.c = v2_39;
                                                                                                                                        v1_3.d = v13_24;
                                                                                                                                        v1_3.e = v9_28;
                                                                                                                                        v1_3.f = v4_28;
                                                                                                                                        v1_3.g = 0;
                                                                                                                                        v1_3.k = 41;
                                                                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_3) != v3_0) {
                                                                                                                                            v0_103 = v4_28;
                                                                                                                                            v4_29 = v9_28;
                                                                                                                                            v9_29 = v13_24;
                                                                                                                                            v13_25 = v2_39;
                                                                                                                                            v5_50 = 0;
                                                                                                                                            v8_8 = 0;
                                                                                                                                            v11_7 = 2;
                                                                                                                                            com.yunke.rpa.uni.UiObject.u(v0_103, v8_8, v8_8, v11_7, v5_50);
                                                                                                                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                                            v13_25.setCollect(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                                                                                            v2_38 = v1_3;
                                                                                                                                            v1_25 = v4_29;
                                                                                                                                            v4_25 = v9_29;
                                                                                                                                            v9_25 = v13_25;
                                                                                                                                        } else {
                                                                                                                                            return v3_0;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return v3_0;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return v3_0;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v2_34.a = v14_14;
                                                                                                                    v2_34.b = v13_20;
                                                                                                                    v2_34.c = v9_25;
                                                                                                                    v2_34.d = v4_25;
                                                                                                                    v2_34.e = v1_15;
                                                                                                                    v2_34.f = v0_87;
                                                                                                                    v2_34.k = 36;
                                                                                                                    boolean v5_43 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.E(v2_34);
                                                                                                                    if (v5_43 != v3_0) {
                                                                                                                        v1_16 = v0_87;
                                                                                                                        v0_88 = v5_43;
                                                                                                                        v5_44 = v13_20;
                                                                                                                        v13_22 = v9_25;
                                                                                                                        v9_26 = v4_25;
                                                                                                                        v4_26 = v1_15;
                                                                                                                        if (!((Boolean) v0_88).booleanValue()) {
                                                                                                                            v0_96 = v4_26;
                                                                                                                            v4_25 = v9_26;
                                                                                                                            v9_25 = v13_22;
                                                                                                                            v13_20 = v5_44;
                                                                                                                            v28 = "未";
                                                                                                                            boolean v5_46 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                                                                                                                            Object v1_17 = v1_16.F();
                                                                                                                            if (v1_17 == null) {
                                                                                                                                v1_15 = v0_96;
                                                                                                                            } else {
                                                                                                                                v2_34.a = v14_14;
                                                                                                                                v2_34.b = v13_20;
                                                                                                                                v2_34.c = v9_25;
                                                                                                                                v2_34.d = v4_25;
                                                                                                                                v2_34.e = v0_96;
                                                                                                                                v2_34.f = 0;
                                                                                                                                v2_34.k = 38;
                                                                                                                                Object v1_18 = com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.b(v1_17, v5_46, v2_34);
                                                                                                                                if (v1_18 != v3_0) {
                                                                                                                                    v1_15 = v0_96;
                                                                                                                                    v0_98 = v1_18;
                                                                                                                                    if (((String) v0_98) != null) {
                                                                                                                                    } else {
                                                                                                                                        v0_96 = v1_15;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return v3_0;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                                                            v2_34.a = v14_14;
                                                                                                                            v2_34.b = v5_44;
                                                                                                                            v2_34.c = v13_22;
                                                                                                                            v2_34.d = v9_26;
                                                                                                                            v2_34.e = v4_26;
                                                                                                                            v2_34.f = v1_16;
                                                                                                                            v2_34.k = 37;
                                                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_34) != v3_0) {
                                                                                                                                v0_95 = v1_16;
                                                                                                                                v1_3 = v2_34;
                                                                                                                                com.yunke.rpa.uni.UiObject.u(v0_95, 0, 0, 2, 0);
                                                                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                                v13_22.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                                                                                v2_34 = v1_3;
                                                                                                                                v1_16 = v0_95;
                                                                                                                            } else {
                                                                                                                                return v3_0;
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
                                                                                                        v2_24.a = v14_14;
                                                                                                        v2_24.b = v13_20;
                                                                                                        v2_24.c = v9_25;
                                                                                                        v2_24.d = v4_25;
                                                                                                        v2_24.e = v1_13;
                                                                                                        v2_24.f = 0;
                                                                                                        v2_24.k = 33;
                                                                                                        v0_82 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.l(v2_24);
                                                                                                        if (v0_82 != v3_0) {
                                                                                                            if (!((Boolean) v0_82).booleanValue()) {
                                                                                                            } else {
                                                                                                                v1_13.element = 1;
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
                                                                                            return v3_0;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v2_21.a = v14_14;
                                                                                    v2_21.b = 0;
                                                                                    v2_21.c = 0;
                                                                                    v2_21.d = 0;
                                                                                    v2_21.e = 0;
                                                                                    v2_21.k = 26;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("出现广告准备匹配下一条视频", v2_21) != v3_0) {
                                                                                        v1_3 = v2_21;
                                                                                        v0_11 = v14_14;
                                                                                        v1_3.a = v0_11;
                                                                                        v1_3.k = 27;
                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.c(v1_3) != v3_0) {
                                                                                            v5_25 = v23_0;
                                                                                            v4 = 10;
                                                                                            int v10 = 0;
                                                                                            v19 = 0;
                                                                                            v20 = 1;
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
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            } else {
                                                                v2_1.a = v9_13;
                                                                v2_1.b = 0;
                                                                v2_1.c = 0;
                                                                v2_1.k = 21;
                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.c(v2_1) != v3_0) {
                                                                    v1_3 = v2_1;
                                                                    v0_11 = v9_13;
                                                                    v24_0 = v7_27;
                                                                    v25_0 = v8_13;
                                                                    v5_25 = v23_0;
                                                                    v4 = 10;
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        v2_1.a = v13_7;
                                                        v2_1.b = v4_10;
                                                        v2_1.c = v1_4;
                                                        v2_1.d = v0_22;
                                                        v2_1.k = 9;
                                                        boolean v5_86 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.C(v2_1);
                                                        if (v5_86 != v3_0) {
                                                            v23_1 = v0_22;
                                                            v0_172 = v5_86;
                                                            if (!((Boolean) v0_172).booleanValue()) {
                                                                v2_1.a = v13_7;
                                                                v2_1.b = 0;
                                                                v2_1.c = 0;
                                                                v2_1.d = 0;
                                                                v2_1.k = 18;
                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("出现直播间准备匹配下一条视频", v2_1) != v3_0) {
                                                                    v1_3 = v2_1;
                                                                    v0_11 = v13_7;
                                                                    v1_3.a = v0_11;
                                                                    v1_3.k = 19;
                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.c(v1_3) != v3_0) {
                                                                        v24_0 = v7_27;
                                                                        v25_0 = v8_13;
                                                                        v5_25 = v11_9;
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            } else {
                                                                v2_1.a = v13_7;
                                                                v2_1.b = v4_10;
                                                                v2_1.c = v1_4;
                                                                v2_1.d = 0;
                                                                v2_1.k = 10;
                                                                if (com.yunke.rpa.uni.UiObject.B(v23_1, 0, 0, v2_1, 2, 0) != v3_0) {
                                                                    v0_180 = v1_4;
                                                                    v1_3 = v2_1;
                                                                    v9_38 = v13_7;
                                                                    v1_3.a = v9_38;
                                                                    v1_3.b = v4_10;
                                                                    v1_3.c = v0_180;
                                                                    v1_3.k = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v1_3) != v3_0) {
                                                                        v1_3.a = v9_38;
                                                                        v1_3.b = v4_10;
                                                                        v1_3.c = v0_180;
                                                                        v1_3.k = 12;
                                                                        if (v9_38.f(v0_180, v1_3) != v3_0) {
                                                                            v1_3.a = v9_38;
                                                                            v1_3.b = v4_10;
                                                                            v1_3.c = v0_180;
                                                                            v1_3.k = 13;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_0) {
                                                                                v1_3.a = v9_38;
                                                                                v1_3.b = v4_10;
                                                                                v1_3.c = v0_180;
                                                                                v1_3.k = 14;
                                                                                if (v9_38.a(v1_3) != v3_0) {
                                                                                    v1_3.a = v9_38;
                                                                                    v1_3.b = v4_10;
                                                                                    v1_3.c = v0_180;
                                                                                    v1_3.k = 15;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_3) != v3_0) {
                                                                                        v1_3.a = v9_38;
                                                                                        v1_3.b = v4_10;
                                                                                        v1_3.c = v0_180;
                                                                                        v1_3.k = 16;
                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.c(v1_3) != v3_0) {
                                                                                            Object v2_91 = new java.util.ArrayList();
                                                                                            v2_91.add(v0_180);
                                                                                            v4_10.setLogs(v2_91);
                                                                                            v1_3.a = v9_38;
                                                                                            v1_3.b = 0;
                                                                                            v1_3.c = 0;
                                                                                            v1_3.k = 17;
                                                                                            if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.I(v4_10, v1_3) != v3_0) {
                                                                                                v0_11 = v9_38;
                                                                                            } else {
                                                                                                return v3_0;
                                                                                            }
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    } else {
                                                                                        return v3_0;
                                                                                    }
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        } else {
                                                                            return v3_0;
                                                                        }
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
                                                    }
                                                } else {
                                                    Object v2_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").x("直播中，按钮").w0(1);
                                                    v1_3.a = v13_7;
                                                    v1_3.b = v9_6;
                                                    v1_3.c = v4_8;
                                                    v1_3.d = v0_22;
                                                    v1_3.k = 6;
                                                    long v21_7 = v4_8;
                                                    v14_3 = v5_58;
                                                    Object v2_6 = v2_5.l0(500, v1_3);
                                                    if (v2_6 != v3_0) {
                                                        v1_5 = v0_22;
                                                        v0_23 = v2_6;
                                                        v2_1 = v1_3;
                                                        v4_13 = v21_7;
                                                        if (((com.yunke.rpa.uni.UiObject) v0_23) == null) {
                                                            v0_22 = v1_5;
                                                            v1_4 = v4_13;
                                                            v4_10 = v9_6;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到直播中按钮");
                                                            v2_1.a = v13_7;
                                                            v2_1.b = v9_6;
                                                            v2_1.c = v4_13;
                                                            v2_1.d = 0;
                                                            v2_1.k = 7;
                                                            if (kotlinx.coroutines.DelayKt.delay(7000, v2_1) != v3_0) {
                                                                v1_3 = v2_1;
                                                                v0_31 = v4_13;
                                                                v4_14 = v9_6;
                                                                v9_9 = v13_7;
                                                                Object v2_9 = com.yunke.rpa.api.By.a.S0(v10_20).w0(1);
                                                                v1_3.a = v9_9;
                                                                v1_3.b = v4_14;
                                                                v1_3.c = v0_31;
                                                                v1_3.k = 8;
                                                                StringBuilder v13_10 = v4_14;
                                                                Object v2_10 = v2_9.l0(3000, v1_3);
                                                                if (v2_10 != v3_0) {
                                                                    v1_4 = v0_31;
                                                                    v0_32 = v2_10;
                                                                    v2_1 = v1_3;
                                                                    v4_10 = v13_10;
                                                                    v0_22 = ((com.yunke.rpa.uni.UiObject) v0_32);
                                                                    v13_7 = v9_9;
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
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有点数了");
                                    return "";
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v11_9);
                            return "";
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    com.yunke.util.j.a(v4_4.n(), "任务被中断，停止执行");
                    return "任务被中断";
                }
            case 1:
                long v21_2 = v0_72;
                boolean v0_9 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_2);
                v4_3 = v1_3;
                v1_2 = v0_9;
                v0_10 = v21_2;
                break;
            case 2:
                long v21_1 = v0_72;
                boolean v0_6 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_1);
                v4_3 = v1_3;
                v1_2 = v0_6;
                v0_7 = v21_1;
                break;
            case 3:
                long v21_0 = v0_72;
                boolean v0_3 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_0);
                v4_2 = v0_3;
                v0_4 = v21_0;
                break;
            case 4:
                long v21_59 = v0_72;
                boolean v0_271 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                int v4_0 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_59);
                v9_0 = v4_0;
                v4_1 = v1_3;
                v1_1 = v0_271;
                v0_1 = v21_59;
                break;
            case 5:
                long v21_58 = v0_72;
                boolean v0_269 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v4_99 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                int v9_84 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_58);
                v13_7 = v9_84;
                v9_6 = v4_99;
                v4_8 = v0_269;
                v0_21 = v21_58;
                break;
            case 6:
                long v21_57 = v0_72;
                boolean v0_267 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v4_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v13_7 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_57);
                v2_1 = v1_3;
                v14_3 = "到时间了";
                v1_5 = v0_267;
                v0_23 = v21_57;
                break;
            case 7:
                v0_31 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_9 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v14_3 = "到时间了";
                break;
            case 8:
                long v21_55 = v0_72;
                boolean v0_264 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_9 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_55);
                v2_1 = v1_3;
                v14_3 = "到时间了";
                v1_4 = v0_264;
                v0_32 = v21_55;
                break;
            case 9:
                long v21_54 = v0_72;
                boolean v0_262 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                int v4_93 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v9_78 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v13_7 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_54);
                v23_1 = v0_262;
                v2_1 = v1_3;
                v1_4 = v4_93;
                v22_0 = "到时间了";
                v4_10 = v9_78;
                v0_172 = v21_54;
                v21_4 = "点击进入直播间";
                break;
            case 10:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 11:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 12:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 13:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 14:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 15:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 16:
                v0_180 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_38 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 17:
                v0_11 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 18:
                v0_11 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 19:
                v0_11 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                break;
            case 20:
                long v21_43 = v0_72;
                boolean v0_250 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_13 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_43);
                v2_1 = v1_3;
                v22_0 = "到时间了";
                v1_4 = v0_250;
                v0_38 = v21_43;
                v21_4 = "点击进入直播间";
                break;
            case 21:
                v0_11 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 22:
                v0_40 = ((String) v1_3.e);
                v4_19 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 23:
                v0_40 = ((String) v1_3.e);
                v4_19 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 24:
                v0_40 = ((String) v1_3.e);
                v4_19 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 25:
                long v21_38 = v0_72;
                boolean v0_244 = ((String) v1_3.e);
                v4_19 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_38);
                v2_21 = v1_3;
                v22_0 = "到时间了";
                v23_0 = "到数量了";
                v1_7 = v0_244;
                v0_42 = v21_38;
                v21_4 = "点击进入直播间";
                break;
            case 26:
                v0_11 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 27:
                v0_11 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 28:
                v0_59 = ((String) v1_3.b);
                int v4_78 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v14_14 = v4_78;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v5_25 = "到数量了";
                long v7 = 1000;
                v10_12 = 0;
                long v17 = 3000;
                break;
            case 29:
                v0_62 = v1_3.h;
                int v4_75 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v14_14 = v4_75;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v5_25 = "到数量了";
                v4 = 10;
                v10 = 0;
                v17 = 3000;
                break;
            case 30:
                long v21_33 = v0_72;
                boolean v0_239 = ((String) v1_3.e);
                int v4_73 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                int v9_62 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                StringBuilder v13_60 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_33);
                v9_23 = v4_73;
                v4_21 = v13_60;
                v13_19 = v9_62;
                v2_21 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_11 = v0_239;
                v0_64 = v21_33;
                v21_4 = "点击进入直播间";
                break;
            case 31:
                v4_22 = ((String) v1_3.e);
                v9_23 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v13_19 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v14_42 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                Object v22_6 = v1_3.h;
                boolean v0_237 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v2_23 = v14_42;
                v14_14 = v0_237;
                v0_67 = v22_6;
                v22_0 = "到时间了";
                break;
            case 32:
                long v21_31 = v0_72;
                int v4_69 = ((String) v1_3.e);
                int v9_58 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                StringBuilder v13_56 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v14_40 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                Object v22_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.f);
                boolean v0_234 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_31);
                v2_24 = v1_3;
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_13 = v22_5;
                v22_0 = "到时间了";
                v5_35 = v4_69;
                v4_25 = v9_58;
                v9_25 = v13_56;
                v13_20 = v14_40;
                v14_14 = v0_234;
                v0_76 = v21_31;
                v21_4 = "点击进入直播间";
                break;
            case 33:
                long v21_30 = v0_72;
                boolean v0_230 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_30);
                v2_24 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_13 = v0_230;
                v0_82 = v21_30;
                v21_4 = "点击进入直播间";
                break;
            case 34:
                v0_85 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 35:
                long v21_28 = v0_72;
                boolean v0_227 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_28);
                v2_34 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_15 = v0_227;
                v0_86 = v21_28;
                v21_4 = "点击进入直播间";
                break;
            case 36:
                long v21_27 = v0_72;
                v4_26 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v9_26 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v13_22 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v14_35 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                Object v22_4 = ((com.yunke.rpa.uni.UiObject) v1_3.f);
                boolean v0_225 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_27);
                v2_34 = v1_3;
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_16 = v22_4;
                v22_0 = "到时间了";
                v5_44 = v14_35;
                v14_14 = v0_225;
                v0_88 = v21_27;
                v21_4 = "点击进入直播间";
                break;
            case 37:
                v4_26 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v9_26 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v13_22 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v14_33 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                Object v22_3 = ((com.yunke.rpa.uni.UiObject) v1_3.f);
                boolean v0_221 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v14_14 = v0_221;
                v0_95 = v22_3;
                v22_0 = "到时间了";
                v5_44 = v14_33;
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 38:
                long v21_25 = v0_72;
                boolean v0_217 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_25);
                v2_34 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_15 = v0_217;
                v0_98 = v21_25;
                v21_4 = "点击进入直播间";
                break;
            case 39:
                long v21_24 = v0_72;
                boolean v0_215 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_24);
                v2_38 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_25 = v0_215;
                v0_102 = v21_24;
                v21_4 = "点击进入直播间";
                break;
            case 40:
                long v21_23 = v0_72;
                v4_28 = ((com.yunke.rpa.uni.UiObject) v1_3.f);
                v9_28 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v13_24 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                int v14_29 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                Object v22_2 = ((String) v1_3.g);
                boolean v23_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                boolean v0_213 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_23);
                v22_0 = "到时间了";
                v5_49 = v22_2;
                v24_0 = "@";
                v25_0 = "TextView";
                v2_39 = v14_29;
                v7_20 = v23_2;
                v14_14 = v0_213;
                v23_0 = "到数量了";
                v0_104 = v21_23;
                v21_4 = "点击进入直播间";
                break;
            case 41:
                v4_29 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v9_29 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v13_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v14_27 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                Object v22_1 = ((com.yunke.rpa.uni.UiObject) v1_3.f);
                boolean v0_207 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v7_20 = v14_27;
                v14_14 = v0_207;
                v0_103 = v22_1;
                v22_0 = "到时间了";
                v8_8 = 0;
                v11_7 = 2;
                v5_50 = 0;
                break;
            case 42:
                boolean v0_203 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v2_38 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_25 = v0_203;
                v21_4 = "点击进入直播间";
                break;
            case 43:
                long v21_20 = v0_72;
                boolean v0_201 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_20);
                v2_46 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_27 = v0_201;
                v0_116 = v21_20;
                v21_4 = "点击进入直播间";
                break;
            case 44:
                v0_122 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 45:
                long v21_18 = v0_72;
                boolean v0_198 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                v4_25 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_18);
                v2_49 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v1_29 = v0_198;
                v0_123 = v21_18;
                v21_4 = "点击进入直播间";
                break;
            case 46:
                long v21_17 = v0_72;
                boolean v0_196 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.e);
                int v4_52 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_17);
                v26_5 = v4_52;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v4_31 = v0_196;
                v0_128 = v21_17;
                v21_4 = "点击进入直播间";
                break;
            case 47:
                v0_130 = ((String) v1_3.e);
                v4_31 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                break;
            case 48:
                v0_130 = ((String) v1_3.e);
                v4_31 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v17 = 3000;
                break;
            case 49:
                long v21_14 = v0_72;
                boolean v0_192 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                int v4_48 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v9_40 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                StringBuilder v13_37 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_14);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v14_14 = v13_37;
                v17 = 3000;
                v13_20 = v9_40;
                v9_25 = v4_48;
                v4_31 = v0_192;
                v0_131 = v21_14;
                v21_4 = "点击进入直播间";
                break;
            case 50:
                v0_136 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                v4_34 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v9_32 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v13_28 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v17 = 3000;
                break;
            case 51:
                v0_136 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                v4_34 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v9_32 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v13_28 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v17 = 3000;
                break;
            case 52:
                long v21_11 = v0_72;
                boolean v0_129 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                int v4_33 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v9_31 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                StringBuilder v13_27 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_11);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v14_14 = v13_27;
                v17 = 3000;
                v13_20 = v9_31;
                v9_25 = v4_33;
                v4_24 = v0_129;
                v0_143 = v21_11;
                v21_4 = "点击进入直播间";
                break;
            case 53:
                boolean v0_100 = ((com.yunke.rpa.uni.UiObject) v1_3.e);
                v4_24 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v2_40 = v1_3;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v17 = 3000;
                v1_28 = v0_100;
                v21_4 = "点击进入直播间";
                break;
            case 54:
                long v21_9 = v0_72;
                boolean v0_69 = ((com.yunke.rpa.uni.UiObject) v1_3.e);
                v4_24 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_3.d);
                v9_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v14_14 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v21_9);
                v2_30 = v0_69;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v23_0 = "到数量了";
                v0_92 = v21_9;
                v17 = 3000;
                v21_4 = "点击进入直播间";
                break;
            case 55:
                int v4_18 = ((String) v1_3.e);
                v9_15 = ((com.yunke.rpa.uni.UiObject) v1_3.d);
                StringBuilder v13_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v14_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                boolean v0_43 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v13_9 = v0_43;
                v0_51 = v4_18;
                v4_9 = v13_16;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v17 = 3000;
                break;
            case 56:
                v4_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v9_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v13_9 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v17 = 3000;
                break;
            case 57:
                v4_41 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v9_33 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v13_1 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v17 = 3000;
                break;
            case 58:
                v4_41 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                int v9_68 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                StringBuilder v13_66 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v13_29 = v9_68;
                v9_35 = v13_66;
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v11 = 2;
                break;
            case 59:
                v4_41 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_3.c);
                v13_29 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_3.b);
                v9_35 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v11 = 2;
                break;
            case 60:
                v4_42 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v11 = 2;
                break;
            case 61:
                v4_42 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v11 = 2;
                break;
            case 62:
                v4_43 = v1_3.h;
                v13_31 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_72);
                v22_0 = "到时间了";
                v24_0 = "@";
                v25_0 = "TextView";
                v21_4 = "点击进入直播间";
                v23_0 = "到数量了";
                v11 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v20 != 0) {
            v11_9 = v5_25;
            v10_20 = v21_4;
            v5_58 = v22_0;
            v7_27 = v24_0;
            v8_13 = v25_0;
        } else {
            return "";
        }
    }

    public final Object d(kotlin.coroutines.Continuation p2)
    {
        if (com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.d > com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.c) {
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

    public final Object f(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$c)) {
            v0_3 = new com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$c(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$c) p15);
            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_22 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$c) p15).i;
            if ((v1_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$c) p15).i = (v1_22 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$c v4 = v0_3;
        int v5_10;
        String v9_2;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_30;
        long v14_3;
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript v3_2;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_21;
        long v2_10;
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript v3_3;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_14;
        long v2_11;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_14;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_15;
        com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript v3_0;
        long v14_1;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_7;
        long v14_2;
        int v6_5;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_7 = v4.g;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_7);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了直播间");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入了直播间...");
                p14.setContentType("2");
                v4.a = this;
                v4.b = p14;
                v4.i = 1;
                v15_7 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.r(v4);
                if (v15_7 != v0_1) {
                    v3_0 = this;
                    com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_9 = ((Number) v15_7).intValue();
                    v4.a = v3_0;
                    v4.b = p14;
                    v4.c = v15_9;
                    v4.i = 2;
                    com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_6 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.F(v4);
                    if (v1_6 != v0_1) {
                        v1_7 = p14;
                        v14_1 = v15_9;
                        v15_7 = v1_6;
                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_13 = ((((Number) v15_7).intValue() * 1000) / 2);
                        int v5_0 = ((long) v15_13);
                        v4.a = v3_0;
                        v4.b = v1_7;
                        v4.c = v14_1;
                        v4.d = v15_13;
                        v4.i = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v5_0, v4) != v0_1) {
                            v15_14 = v14_1;
                            v14_2 = v15_13;
                            v9_2 = v1_7;
                            long v10_0 = v3_0;
                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_10 = com.yunke.helper.script.Script.a.n();
                            long v2_3 = new StringBuilder();
                            v2_3.append("直播间停留时间");
                            v2_3.append(v14_2);
                            com.yunke.util.j.a(v1_10, v2_3.toString());
                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_12 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/user_name");
                            v4.a = v10_0;
                            v4.b = v9_2;
                            v4.c = v15_14;
                            v4.d = v14_2;
                            v4.i = 4;
                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_13 = com.yunke.rpa.uni.BySelector.m0(v1_12, 0, v4, 1, 0);
                            if (v1_13 != v0_1) {
                                v1_14 = v15_14;
                                v15_7 = v1_13;
                                v2_10 = v9_2;
                                v3_2 = v10_0;
                                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_15 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                if (v15_15 != null) {
                                    v2_10.setThirdUserNickname(v15_15.Q0());
                                    com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_18 = com.yunke.helper.script.Script.a.n();
                                    int v5_2 = v2_10.getThirdUserNickname();
                                    int v6_2 = new StringBuilder();
                                    v6_2.append("直播间主播名称");
                                    v6_2.append(v5_2);
                                    com.yunke.util.j.a(v15_18, v6_2.toString());
                                }
                                v4.a = v3_2;
                                v4.b = v2_10;
                                v4.c = v1_14;
                                v4.d = v14_2;
                                v4.i = 5;
                                v15_7 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.q(v4);
                                if (v15_7 != v0_1) {
                                    if (!((Boolean) v15_7).booleanValue()) {
                                        v15_30 = 0;
                                        if (v1_14 <= null) {
                                            long v14_6 = (v14_2 - v15_30);
                                            if (v14_6 <= 1000) {
                                                v14_6 = 1500;
                                            }
                                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_18 = ((long) v14_6);
                                            v4.a = 0;
                                            v4.b = 0;
                                            v4.i = 12;
                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v1_18, v4) != v0_1) {
                                                return "";
                                            } else {
                                            }
                                        } else {
                                            v5_10 = v2_10;
                                            v6_5 = v3_2;
                                            v2_11 = v14_2;
                                            v14_3 = 0;
                                            v3_3 = v1_14;
                                            if (v14_3 >= v3_3) {
                                                v5_10.setLiveLikeCount(kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_3));
                                                v5_10.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                v14_2 = v2_11;
                                            } else {
                                                v4.a = v6_5;
                                                v4.b = v5_10;
                                                v4.c = v3_3;
                                                v4.d = v2_11;
                                                v4.e = v15_30;
                                                v4.f = v14_3;
                                                v4.i = 9;
                                                if (v6_5.e(v4) != v0_1) {
                                                    v1_21 = v15_30;
                                                    v4.a = v6_5;
                                                    v4.b = v5_10;
                                                    v4.c = v3_3;
                                                    v4.d = v2_11;
                                                    v4.e = v1_21;
                                                    v4.f = v14_3;
                                                    v4.i = 10;
                                                    v15_7 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.s(v4);
                                                    if (v15_7 != v0_1) {
                                                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_35 = (((Number) v15_7).intValue() * 1000);
                                                        v1_15 = (v1_21 + v15_35);
                                                        long v10_2 = ((long) v15_35);
                                                        v4.a = v6_5;
                                                        v4.b = v5_10;
                                                        v4.c = v3_3;
                                                        v4.d = v2_11;
                                                        v4.e = v1_15;
                                                        v4.f = v14_3;
                                                        v4.i = 11;
                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v10_2, v4) != v0_1) {
                                                            v15_30 = v1_15;
                                                            v14_3++;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                    } else {
                                        v4.a = v3_2;
                                        v4.b = v2_10;
                                        v4.c = v1_14;
                                        v4.d = v14_2;
                                        v4.i = 6;
                                        v15_7 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("关注", v4);
                                        if (v15_7 != v0_1) {
                                            String v9_4 = v1_14;
                                            long v10_1 = v2_10;
                                            com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript v11 = v3_2;
                                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_17 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                            if (v1_17 == null) {
                                                v1_14 = v9_4;
                                                v2_10 = v10_1;
                                                v3_2 = v11;
                                            } else {
                                                v4.a = v11;
                                                v4.b = v10_1;
                                                v4.c = v9_4;
                                                v4.d = v14_2;
                                                v4.i = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_17, 0, 0, v4, 2, 0) != v0_1) {
                                                    v1_14 = v9_4;
                                                    v2_10 = v10_1;
                                                    v3_2 = v11;
                                                    v4.a = v3_2;
                                                    v4.b = v2_10;
                                                    v4.c = v1_14;
                                                    v4.d = v14_2;
                                                    v4.i = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "关注成功");
                                                        v2_10.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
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
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                v3_0 = v1_2;
                break;
            case 2:
                v14_1 = v4.c;
                v1_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_0 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 3:
                v14_2 = v4.d;
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_23 = v4.c;
                long v2_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_0 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                v15_14 = v1_23;
                v9_2 = v2_20;
                break;
            case 4:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 5:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 6:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 7:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 8:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 9:
                v14_3 = v4.f;
                v1_21 = v4.e;
                v2_11 = v4.d;
                v3_3 = v4.c;
                v5_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v6_5 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 10:
                v14_3 = v4.f;
                v1_21 = v4.e;
                v2_11 = v4.d;
                v3_3 = v4.c;
                v5_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v6_5 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 11:
                v14_3 = v4.f;
                v1_15 = v4.e;
                v2_11 = v4.d;
                v3_3 = v4.c;
                v5_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v6_5 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v15_7);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object g(com.yunke.repository.db.table.AppInstanceModel p12, int p13, kotlin.coroutines.Continuation p14)
    {
        Object v12_5;
        if (!(p14 instanceof com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$d)) {
            v12_5 = new com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$d(this, p14);
        } else {
            v12_5 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$d) p14);
            Object v0_2 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$d) p14).e;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript$d) p14).e = (v0_2 - -2147483648);
            }
        }
        String v1_4;
        String v13_8;
        com.yunke.helper.utils.WindowConsoleLogUtils v14_4 = v12_5.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = v12_5.e;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v14_4);
            v12_5.a = this;
            v12_5.b = p13;
            v12_5.e = 1;
            v14_4 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v12_5);
            if (v14_4 != v0_1) {
                v1_4 = this;
                if (((Boolean) v14_4).booleanValue()) {
                    v12_5.a = v1_4;
                    v12_5.b = p13;
                    v12_5.e = 2;
                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.m(v12_5) != v0_1) {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v12_5.a = v1_4;
                        v12_5.b = p13;
                        v12_5.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v12_5) != v0_1) {
                            com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.d = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(kotlin.ranges.RangesKt.coerceAtLeast((p13 - 2), 1), (p13 + 2)), kotlin.random.Random.Default);
                            com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.c = 0;
                            v12_5.a = v1_4;
                            v12_5.e = 4;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v12_5) != v0_1) {
                                v13_8 = v1_4;
                                com.yunke.helper.utils.WindowConsoleLogUtils v14_1 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v4_1 = new StringBuilder();
                                v4_1.append("查看数量");
                                v4_1.append(com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.d);
                                com.yunke.util.j.a(v14_1, v4_1.toString());
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                v12_5.a = 0;
                                v12_5.e = 5;
                                Object v12_1 = v13_8.b(v12_5);
                                if (v12_1 != v0_1) {
                                    return v12_1;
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
            if (v1_3 == 1) {
                p13 = v12_5.b;
                v1_4 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v12_5.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
            } else {
                if (v1_3 == 2) {
                    p13 = v12_5.b;
                    v1_4 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v12_5.a);
                    kotlin.ResultKt.throwOnFailure(v14_4);
                } else {
                    if (v1_3 == 3) {
                        p13 = v12_5.b;
                        v1_4 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v12_5.a);
                        kotlin.ResultKt.throwOnFailure(v14_4);
                    } else {
                        if (v1_3 == 4) {
                            v13_8 = ((com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript) v12_5.a);
                            kotlin.ResultKt.throwOnFailure(v14_4);
                        } else {
                            if (v1_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_4);
                                return v14_4;
                            }
                        }
                    }
                }
            }
        }
        return v0_1;
    }
}
