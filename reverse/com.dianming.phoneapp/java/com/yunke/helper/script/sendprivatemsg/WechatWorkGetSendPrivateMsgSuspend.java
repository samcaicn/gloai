package com.yunke.helper.script.sendprivatemsg;
public final class WechatWorkGetSendPrivateMsgSuspend {
    public static final com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static int e;
    private static long f;
    private static boolean g;
    private static boolean h;
    private static int i;
    private static int j;
    public static final int k;

    static WechatWorkGetSendPrivateMsgSuspend()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend();
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e = 1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.h = 1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.k = 8;
        return;
    }

    private WechatWorkGetSendPrivateMsgSuspend()
    {
        return;
    }

    private final int A(String p5)
    {
        String v3_1 = 0;
        int v5_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d+)条未读"), p5, 0, 2, 0);
        if (v5_5 != 0) {
            int v5_1 = v5_5.getGroupValues();
            if (v5_1 != 0) {
                v3_1 = ((String) kotlin.collections.CollectionsKt.getOrNull(v5_1, 1));
            }
        }
        if (v3_1 != null) {
            int v5_3 = kotlin.text.StringsKt.toIntOrNull(v3_1);
            if (v5_3 != 0) {
                return v5_3.intValue();
            }
        }
        return 0;
    }

    private final Object B(java.util.List p7, kotlin.coroutines.Continuation p8)
    {
        if (!p7.isEmpty()) {
            int v1_1;
            com.yunke.rpa.uni.UiObject v0_0 = ((com.yunke.rpa.uni.UiObject) p7.get(0));
            int v1_3 = ((com.yunke.rpa.uni.UiObject) p7.get(0));
            if (v1_3 == 0) {
                v1_1 = 0;
            } else {
                int v1_0 = v1_3.l();
                if (v1_0 == 0) {
                } else {
                    v1_1 = v1_0.bottom;
                }
            }
            int v2 = p7.size();
            int v3 = 1;
            while (v3 < v2) {
                int v5_1;
                com.yunke.rpa.uni.UiObject v4_1 = ((com.yunke.rpa.uni.UiObject) p7.get(v3));
                if (v4_1 == null) {
                    v5_1 = 0;
                } else {
                    int v5_0 = v4_1.l();
                    if (v5_0 == 0) {
                    } else {
                        v5_1 = v5_0.bottom;
                    }
                }
                if (v5_1 > v1_1) {
                    v0_0 = v4_1;
                    v1_1 = v5_1;
                }
                v3++;
            }
            return v0_0;
        } else {
            return 0;
        }
    }

    private final Object C(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$f)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$f(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$f) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$f) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$f) p7).c = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_8 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            Object v1_5;
            java.util.Iterator v7_9 = v7_8.iterator();
            if (v7_9.hasNext()) {
                v1_5 = v7_9.next();
                if (v7_9.hasNext()) {
                    int v2_6 = ((com.yunke.rpa.uni.UiObject) v1_5).l().bottom;
                    do {
                        boolean v3_2 = v7_9.next();
                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v3_2).l().bottom;
                        if (v2_6 < v4_4) {
                            v1_5 = v3_2;
                            v2_6 = v4_4;
                        }
                    } while(v7_9.hasNext());
                }
            } else {
                v1_5 = 0;
            }
            Object v1_6 = ((com.yunke.rpa.uni.UiObject) v1_5);
            if (v1_6 != null) {
                return v1_6;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object E(String p42, int p43, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p44, int p45, kotlin.coroutines.Continuation p46)
    {
        boolean v1_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_0;
        if (!(p46 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$h)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$h(this, p46);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$h) p46);
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_17 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$h) p46).r;
            if ((v2_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$h) p46).r = (v2_17 - -2147483648);
                v2_0 = this;
            }
        }
        boolean v3_40;
        String v11_24;
        com.yunke.helper.script.Script v5_23;
        String v14_0;
        boolean v13_3;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_22;
        boolean v15_0;
        boolean v15_11;
        int v42_0;
        boolean v13_0;
        Object v0_115;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_4;
        boolean v1_10;
        int v16;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_9;
        String v11_18;
        boolean v3_4;
        String v8_20;
        boolean v13_6;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_10;
        com.yunke.rpa.uni.BySelector v20;
        String v11_1;
        Object v0_141;
        Object v0_139;
        Object v0_179;
        com.yunke.helper.script.Script v5_0;
        boolean v15_9;
        boolean v3_36;
        int v12_8;
        boolean v10_0;
        int v12_0;
        boolean v3_15;
        Object v0_108;
        String v14_18;
        Object v0_71;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_17;
        boolean v10_16;
        String v8_34;
        String v8_35;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_12;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_3;
        String v11_14;
        Object v0_118;
        boolean v15_32;
        int v19_0;
        int v18_0;
        boolean v21_6;
        StringBuilder v6_1;
        Object v0_175;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v22_5;
        int v12_5;
        StringBuilder v6_4;
        boolean v15_16;
        boolean v10_6;
        boolean v10_4;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_3;
        boolean v13_1;
        com.yunke.helper.script.Script v9_0;
        StringBuilder v6_10;
        Object v0_121;
        Object v0_52;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_11;
        StringBuilder v6_12;
        StringBuilder v6_13;
        com.yunke.helper.script.Script v9_3;
        Object v0_134;
        Object v0_98;
        boolean v3_22;
        com.yunke.helper.script.Script v5_1;
        int v12_1;
        com.yunke.helper.script.Script v5_2;
        boolean v1_7;
        String v43_6;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_1;
        com.yunke.helper.script.Script v9_6;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_1;
        String v14_15;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_2;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_0;
        boolean v13_2;
        boolean v1_4;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_13;
        boolean v15_19;
        int v12_2;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_8;
        Object v0_90;
        boolean v3_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_9;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_1;
        boolean v15_2;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_2;
        String v43_2;
        boolean v13_16;
        com.yunke.helper.script.Script v9_17;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_15;
        String v8_2;
        String v8_3;
        String v14_5;
        boolean v1_2;
        boolean v3_16;
        Object v0_60 = v1_1.p;
        boolean v3_14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.Script v5_22 = "android.widget.TextView";
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_0 = "";
        switch (v1_1.r) {
            case 0:
                v42_0 = 0;
                kotlin.ResultKt.throwOnFailure(v0_60);
                v0_121 = 0;
                v4_2 = p44;
                v6_4 = p45;
                v8_35 = v1_1;
                v10_0 = v2_0;
                v9_0 = 1;
                v1_2 = p43;
                String v11_21 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                v8_35.a = v10_0;
                v8_35.b = v4_2;
                v8_35.c = 0;
                v8_35.d = 0;
                v8_35.e = 0;
                v8_35.f = 0;
                v8_35.g = 0;
                v8_35.h = 0;
                v8_35.i = v6_4;
                v8_35.j = v1_2;
                v8_35.k = v9_0;
                v8_35.l = v0_121;
                v8_35.r = 1;
                String v11_22 = v11_21.l0(1000, v8_35);
                if (v11_22 != v3_14) {
                    v1_10 = v0_121;
                    v0_141 = v11_22;
                    v11_18 = v10_0;
                    v10_6 = v4_2;
                    v4_13 = v9_0;
                    v9_6 = v6_4;
                    v6_10 = v1_2;
                    Object v0_142 = ((com.yunke.rpa.uni.UiObject) v0_141);
                    if (v0_142 != null) {
                        int v12_16 = v0_142.p();
                        boolean v13_10 = com.yunke.helper.script.Script.a.n();
                        String v14_21 = new StringBuilder();
                        v14_21.append("getPrivateMsgAll---count--");
                        v14_21.append(v12_16);
                        com.yunke.util.j.a(v13_10, v14_21.toString());
                        v11_14 = v0_142;
                        v0_115 = (v12_16 - 1);
                        v12_5 = v11_18;
                        v6_1 = v1_10;
                        v1_7 = v8_35;
                        v8_34 = v6_10;
                        v13_6 = -1;
                        if (v13_6 >= v0_115) {
                            v2_1 = v3_14;
                            v18_0 = v5_22;
                            v20 = v7_0;
                            Object v0 = 0;
                            int v17 = 1;
                            v5_1 = v42_0;
                            v3_4 = v1_7;
                            v1_2 = v8_34;
                            v8_3 = v9_6;
                            v9_0 = v4_13;
                            v4_2 = v10_6;
                            v10_0 = v12_5;
                            v42_0 = v5_1;
                            v0_121 = v6_1;
                            v6_4 = v8_3;
                            v5_22 = v18_0;
                            v7_0 = v20;
                            v8_35 = v3_4;
                            v3_14 = v2_1;
                        } else {
                            v1_7.a = v12_5;
                            v1_7.b = v10_6;
                            v1_7.c = v11_14;
                            v1_7.d = 0;
                            v1_7.e = 0;
                            v1_7.f = 0;
                            v1_7.g = 0;
                            v1_7.h = 0;
                            v1_7.i = v9_6;
                            v1_7.j = v8_34;
                            v1_7.k = v4_13;
                            v1_7.l = v6_1;
                            v1_7.m = v0_115;
                            v1_7.r = 2;
                            boolean v13_15 = v12_5.u(v1_7);
                            if (v13_15 != v3_14) {
                                v1_4 = v0_115;
                                v0_139 = v13_15;
                                v13_1 = v12_5;
                                v12_0 = v11_14;
                                v11_1 = v10_6;
                                v10_4 = v9_6;
                                v9_3 = v8_34;
                                v8_20 = v4_13;
                                v4_3 = v1_7;
                                if (!((Boolean) v0_139).booleanValue()) {
                                    if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.j(v11_1, v6_1)) {
                                        Object v0_147 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.a(v0_147.n(), "getPrivateMsgAll---111");
                                        v6_1++;
                                        v14_0 = v12_0.o(v1_4);
                                        if (v14_0 != null) {
                                            if (v14_0.isVisibleToUser()) {
                                                boolean v15_25 = v0_147.n();
                                                String v43_5 = v0_147;
                                                Object v0_149 = new StringBuilder();
                                                v0_149.append("getPrivateMsgAll---444--index--");
                                                v0_149.append(v1_4);
                                                com.yunke.util.j.a(v15_25, v0_149.toString());
                                                Object v0_151 = com.yunke.rpa.api.By.a;
                                                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_16 = v14_0.I(v0_151.q(v5_22).w0(1));
                                                v18_0 = v5_22;
                                                com.yunke.util.j.a(v43_5.n(), "getPrivateMsgAll---666");
                                                Object v0_154 = v14_0.I(v0_151.q("ImageView").w0(1));
                                                if ((v0_154.isEmpty()) || (((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v0_154)).l().left >= 200)) {
                                                    v5_23 = v42_0;
                                                } else {
                                                    v5_23 = 1;
                                                }
                                                boolean v15_30 = v43_5.n();
                                                v20 = v7_0;
                                                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_3 = (v0_154.isEmpty() ^ 1);
                                                String v44_4 = v0_154;
                                                Object v0_156 = new StringBuilder();
                                                boolean v45_4 = v2_16;
                                                v0_156.append("getPrivateMsgAll---imageViewList---");
                                                v0_156.append(v7_3);
                                                v0_156.append("---isLeft---");
                                                v0_156.append(v5_23);
                                                com.yunke.util.j.a(v15_30, v0_156.toString());
                                                Object v0_159 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                v0_159.element = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                if ((v10_4 == 1) && ((v45_4.isEmpty()) && ((!v44_4.isEmpty()) && (v44_4.size() == 2)))) {
                                                    v43_6 = v44_4;
                                                    v15_32 = v1_4;
                                                    v1_1 = v4_3;
                                                    v2_11 = v20;
                                                    v4_17 = v0_159;
                                                    v0_71 = v3_14;
                                                    v3_16 = v45_4;
                                                    String v8_38;
                                                    if (v5_23 == null) {
                                                        v8_38 = v42_0;
                                                    } else {
                                                        v8_38 = 1;
                                                    }
                                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v7_7;
                                                    if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.i(v8_38, v11_1, v9_3)) {
                                                        v7_7 = v8_20;
                                                    } else {
                                                        v7_7 = v42_0;
                                                    }
                                                    String v44_8 = com.yunke.helper.script.Script.a;
                                                    String v8_40 = v44_8.n();
                                                    boolean v45_6 = v5_23;
                                                    com.yunke.helper.script.Script v5_34 = new StringBuilder();
                                                    int v19_5 = v15_32;
                                                    v5_34.append("getPrivateMsgAll---msgStr--");
                                                    v5_34.append(v2_11);
                                                    com.yunke.util.j.a(v8_40, v5_34.toString());
                                                    com.yunke.helper.script.Script v5_36 = com.yunke.rpa.api.By.a;
                                                    String v8_44 = v14_0.N(v5_36.X("com.tencent.wework:id/ju0").w0(1));
                                                    if (v8_44 == null) {
                                                        v8_44 = v14_0.N(v5_36.X("com.tencent.wework:id/ik5").w0(1));
                                                    }
                                                    boolean v15_39;
                                                    com.yunke.helper.script.Script v5_39 = v44_8.n();
                                                    if (v8_44 != null) {
                                                        v15_39 = v42_0;
                                                    } else {
                                                        v15_39 = 1;
                                                    }
                                                    String v44_10;
                                                    String v44_9 = v8_44;
                                                    String v8_47 = new StringBuilder();
                                                    boolean v21_5 = v2_11;
                                                    v8_47.append("图片、视频内容");
                                                    v8_47.append(v15_39);
                                                    com.yunke.util.j.a(v5_39, v8_47.toString());
                                                    if ((v10_4 != 1) || ((v43_6.isEmpty()) || ((v43_6.size() != 2) || ((!v3_16.isEmpty()) && ((v3_16.size() != 1) && (v44_9 == null)))))) {
                                                        v15_0 = v45_6;
                                                        v2_1 = v0_71;
                                                        v44_10 = v3_16;
                                                        v8_2 = v19_5;
                                                        v5_2 = v21_5;
                                                    } else {
                                                        String v8_50;
                                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_33 = com.yunke.helper.autoTask.AiGetAppSettingUtil.n(com.yunke.helper.autoTask.AiGetAppSettingUtil.a, v42_0, 1, 0);
                                                        if (v44_9 != null) {
                                                            v8_50 = v44_9;
                                                        } else {
                                                            String v8_52;
                                                            com.yunke.helper.script.Script v5_42 = v43_6.iterator();
                                                            if (v5_42.hasNext()) {
                                                                v8_52 = v5_42.next();
                                                                if (v5_42.hasNext()) {
                                                                    boolean v15_45 = ((com.yunke.rpa.uni.UiObject) v8_52).l().bottom;
                                                                    while(true) {
                                                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v22_2 = v5_42.next();
                                                                        String v43_11 = v5_42;
                                                                        com.yunke.helper.script.Script v5_44 = ((com.yunke.rpa.uni.UiObject) v22_2).l().bottom;
                                                                        if (v15_45 < v5_44) {
                                                                            v15_45 = v5_44;
                                                                            v8_52 = v22_2;
                                                                        }
                                                                        if (!v43_11.hasNext()) {
                                                                            break;
                                                                        }
                                                                        v5_42 = v43_11;
                                                                    }
                                                                }
                                                            } else {
                                                                v8_52 = 0;
                                                            }
                                                            v8_50 = ((com.yunke.rpa.uni.UiObject) v8_52);
                                                        }
                                                        String v8_32;
                                                        if (v8_50 != null) {
                                                            com.yunke.helper.script.Script v5_49;
                                                            Object v0_163;
                                                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v22_3;
                                                            int v23_7;
                                                            if (!v3_16.isEmpty()) {
                                                                if (v3_16.size() != 1) {
                                                                    v22_3 = v0_71;
                                                                    v23_7 = v8_50;
                                                                    if (v44_9 == null) {
                                                                        v0_163 = 0;
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第三个判断");
                                                                        v0_163 = 1;
                                                                    }
                                                                    v5_49 = 0;
                                                                } else {
                                                                    boolean v15_51;
                                                                    if (((com.yunke.rpa.uni.UiObject) v3_16.get(0)).l().bottom >= v8_50.l().top) {
                                                                        v5_49 = 0;
                                                                        v15_51 = 1;
                                                                    } else {
                                                                        v5_49 = 1;
                                                                        v15_51 = 0;
                                                                    }
                                                                    String v43_13 = v15_51;
                                                                    boolean v15_52 = com.yunke.helper.script.Script.a.n();
                                                                    v22_3 = v0_71;
                                                                    Object v0_169 = new StringBuilder();
                                                                    v23_7 = v8_50;
                                                                    v0_169.append("第二个判断imageMsg==");
                                                                    v0_169.append(v5_49);
                                                                    com.yunke.util.j.a(v15_52, v0_169.toString());
                                                                    v0_163 = v43_13;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一个判断");
                                                                v22_3 = v0_71;
                                                                v23_7 = v8_50;
                                                                v0_163 = 0;
                                                                v5_49 = 1;
                                                            }
                                                            if ((v5_49 == null) && (v0_163 == null)) {
                                                                v15_0 = v45_6;
                                                                v44_10 = v3_16;
                                                                v8_2 = v19_5;
                                                                v5_2 = v21_5;
                                                                v2_1 = v22_3;
                                                                v13_16 = v6_1;
                                                                v6_13 = v12_0;
                                                                v12_8 = v7_7;
                                                                v7_8 = v9_3;
                                                                v9_17 = v13_1;
                                                                v3_36 = v44_10;
                                                                v22_5 = v11_1;
                                                                v21_6 = v20;
                                                                v0_175 = 0;
                                                                String v44_1;
                                                                String v43_1;
                                                                if (v0_175 == null) {
                                                                    String v11_25 = v20;
                                                                    if ((!android.text.TextUtils.isEmpty(v5_2)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_2, "无内容"))) {
                                                                        v43_1 = v8_2;
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---777");
                                                                        v20 = v11_25;
                                                                        v44_1 = v15_0;
                                                                        if (!kotlin.text.StringsKt.contains$default(v5_2, "现在可以开始聊天了", 0, 2, 0)) {
                                                                            if ((kotlin.text.StringsKt.contains$default(v5_2, "你们已成为朋友", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "和朋友打个招呼吧", 0, 2, 0)) || ((v9_17.P(v5_2)) || ((kotlin.text.StringsKt.contains$default(v5_2, "回车键发送消息上线啦", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "并向你发起聊天", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "撤回了一条消息", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "你修改群名为", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "你邀请微信的", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "填写群名称", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "此群为外部群", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "移出了外部群", 0, 2, 0)) || ((kotlin.jvm.internal.Intrinsics.areEqual(v5_2, "个人名片")) || ((kotlin.text.StringsKt.contains$default(v5_2, "你关注或回复对方之前", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_2, "消息发出2分钟后无法撤回", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v5_2, "加入了外部群", 0, 2, 0)))))))))))))))) {
                                                                                v5_1 = 0;
                                                                                v11_1 = v22_5;
                                                                            } else {
                                                                                if (!kotlin.text.StringsKt.endsWith$default(v5_2, "加入了群聊", 0, 2, 0)) {
                                                                                    Object v0_44 = com.yunke.helper.script.Script.a;
                                                                                    com.yunke.util.j.a(v0_44.n(), "getPrivateMsgAll---888");
                                                                                    ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element).setContent(v5_2);
                                                                                    com.yunke.helper.script.Script v5_3 = com.yunke.rpa.api.By.a;
                                                                                    String v8_10 = v14_0.N(v5_3.q("android.widget.LinearLayout").w0(1));
                                                                                    if (v8_10 != null) {
                                                                                        String v8_11 = v8_10.N(v5_3.q("android.widget.RelativeLayout").w0(1));
                                                                                        if (v8_11 != null) {
                                                                                            String v11_7 = v18_0;
                                                                                            com.yunke.helper.script.Script v5_6 = v8_11.I(v5_3.q(v11_7).w0(1));
                                                                                            if ((v5_6 == null) || (v5_6.isEmpty())) {
                                                                                                v18_0 = v11_7;
                                                                                            } else {
                                                                                                boolean v45_1;
                                                                                                String v14_3 = ((com.yunke.rpa.uni.UiObject) v5_6.get(0)).getText();
                                                                                                if ((v14_3 == null) || (android.text.TextUtils.isEmpty(v14_3))) {
                                                                                                    v45_1 = v0_44;
                                                                                                    v18_0 = v11_7;
                                                                                                } else {
                                                                                                    v45_1 = v0_44;
                                                                                                    v18_0 = v11_7;
                                                                                                    if (kotlin.text.StringsKt.contains$default(v14_3, "：", 0, 2, 0)) {
                                                                                                        ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element).setQuoteMessageNickName(v14_3.toString());
                                                                                                        if (v5_6.size() < 2) {
                                                                                                            if ((v10_4 == 2) && (v3_36.size() > 2)) {
                                                                                                                Object v0_50 = v3_36.size();
                                                                                                                com.yunke.helper.script.Script v5_13 = 0;
                                                                                                                while (v5_13 < v0_50) {
                                                                                                                    String v11_11;
                                                                                                                    String v8_22 = ((com.yunke.rpa.uni.UiObject) v3_36.get(v5_13));
                                                                                                                    if (v8_22 == null) {
                                                                                                                        v11_11 = v20;
                                                                                                                    } else {
                                                                                                                        String v11_10 = v8_22.getText();
                                                                                                                        if (v11_10 == null) {
                                                                                                                        } else {
                                                                                                                            v11_11 = v11_10.toString();
                                                                                                                            if (v11_11 == null) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if ((v8_22 == null) || (v11_11.length() <= 0)) {
                                                                                                                        boolean v45_2 = v0_50;
                                                                                                                    } else {
                                                                                                                        v45_2 = v0_50;
                                                                                                                        if (kotlin.text.StringsKt.startsWith$default(v11_11, "＠", 0, 2, 0)) {
                                                                                                                            ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element).setGroupMemberCompanyName(v11_11);
                                                                                                                            if (v5_13 > null) {
                                                                                                                                String v8_30;
                                                                                                                                Object v0_70 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element);
                                                                                                                                String v8_28 = ((com.yunke.rpa.uni.UiObject) v3_36.get((v5_13 - 1)));
                                                                                                                                if (v8_28 == null) {
                                                                                                                                    v8_30 = v20;
                                                                                                                                } else {
                                                                                                                                    String v8_29 = v8_28.getText();
                                                                                                                                    if (v8_29 == null) {
                                                                                                                                    } else {
                                                                                                                                        v8_30 = v8_29.toString();
                                                                                                                                        if (v8_30 == null) {
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v0_70.setGroupMemberNickName(v8_30);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v5_13++;
                                                                                                                    v0_50 = v45_2;
                                                                                                                }
                                                                                                            }
                                                                                                            boolean v3_5;
                                                                                                            Object v0_51 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                                                                                            if (v44_1 == null) {
                                                                                                                v3_5 = 0;
                                                                                                            } else {
                                                                                                                v3_5 = 1;
                                                                                                            }
                                                                                                            com.yunke.helper.script.Script v5_14;
                                                                                                            if (v12_8 == 0) {
                                                                                                                v5_14 = 0;
                                                                                                            } else {
                                                                                                                v5_14 = 1;
                                                                                                            }
                                                                                                            if (!v0_51.k(v3_5, v5_14)) {
                                                                                                                boolean v26_0 = v10_4;
                                                                                                                v11_1 = v22_5;
                                                                                                                boolean v3_7 = com.yunke.helper.script.Script.a;
                                                                                                                com.yunke.helper.script.Script v5_15 = v3_7.n();
                                                                                                                String v8_18 = com.yunke.util.GsonUtils.a.d(v11_1);
                                                                                                                boolean v10_3 = new StringBuilder();
                                                                                                                v10_3.append("getPrivateMsgAll---101010----historyModel--");
                                                                                                                v10_3.append(v8_18);
                                                                                                                com.yunke.util.j.a(v5_15, v10_3.toString());
                                                                                                                if (!v0_51.l(v11_1)) {
                                                                                                                    int v24_0;
                                                                                                                    v5_1 = 0;
                                                                                                                    if (v44_1 == null) {
                                                                                                                        v24_0 = 0;
                                                                                                                    } else {
                                                                                                                        v24_0 = 1;
                                                                                                                    }
                                                                                                                    v0_51.a(v11_1, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element), v24_0, 1, v26_0);
                                                                                                                    v10_4 = v26_0;
                                                                                                                } else {
                                                                                                                    com.yunke.util.j.a(v3_7.n(), "getPrivateMsgAll---ss--11");
                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                }
                                                                                                            } else {
                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---999");
                                                                                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v0_51, v22_5, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element), 0, 0, v10_4, 12, 0);
                                                                                                                v5_1 = 0;
                                                                                                                v11_1 = v22_5;
                                                                                                            }
                                                                                                            if (v43_1 == null) {
                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---ss--22");
                                                                                                                v1_1.a = v9_17;
                                                                                                                v1_1.b = v11_1;
                                                                                                                v1_1.c = 0;
                                                                                                                v1_1.d = 0;
                                                                                                                v1_1.e = 0;
                                                                                                                v1_1.f = 0;
                                                                                                                v1_1.g = 0;
                                                                                                                v1_1.h = 0;
                                                                                                                v1_1.i = v10_4;
                                                                                                                v1_1.j = v7_8;
                                                                                                                v1_1.k = v12_8;
                                                                                                                v1_1.l = v13_16;
                                                                                                                v1_1.r = 14;
                                                                                                                v0_60 = v9_17.R(v6_13, v1_1);
                                                                                                                if (v0_60 != v2_1) {
                                                                                                                    v15_9 = v11_1;
                                                                                                                    v4_4 = v13_16;
                                                                                                                    v13_2 = v7_8;
                                                                                                                    if (((Boolean) v0_60).booleanValue()) {
                                                                                                                        v3_4 = v1_1;
                                                                                                                        v6_1 = v4_4;
                                                                                                                        v8_3 = v10_4;
                                                                                                                        v1_2 = v13_2;
                                                                                                                        v4_2 = v15_9;
                                                                                                                        v16 = -1;
                                                                                                                        v10_0 = v9_17;
                                                                                                                        v9_0 = v12_8;
                                                                                                                    } else {
                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---ss--33");
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                }
                                                                                                            }
                                                                                                            v17 = 1;
                                                                                                            v4_3 = v1_1;
                                                                                                            v8_20 = v12_8;
                                                                                                            v16 = -1;
                                                                                                            v1_4 = v43_1;
                                                                                                            v12_0 = v6_13;
                                                                                                            v6_1 = v13_16;
                                                                                                            v13_1 = v9_17;
                                                                                                            v9_3 = v7_8;
                                                                                                            v0_115 = (v1_4 - 1);
                                                                                                            v3_14 = v2_1;
                                                                                                            v1_7 = v4_3;
                                                                                                            v42_0 = v5_1;
                                                                                                            v4_13 = v8_20;
                                                                                                            v8_34 = v9_3;
                                                                                                            v9_6 = v10_4;
                                                                                                            v10_6 = v11_1;
                                                                                                            v11_14 = v12_0;
                                                                                                            v12_5 = v13_1;
                                                                                                            v13_6 = v16;
                                                                                                            v5_22 = v18_0;
                                                                                                            v7_0 = v20;
                                                                                                        } else {
                                                                                                            ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element).setQuoteInfo(String.valueOf(((com.yunke.rpa.uni.UiObject) v5_6.get(1)).getText()));
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                com.yunke.util.j.a(v45_1.n(), "其它内容，不是引用");
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v11_1 = v22_5;
                                                                                    v5_1 = 0;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        v43_1 = v8_2;
                                                                        v20 = v11_25;
                                                                        v11_1 = v22_5;
                                                                        v5_1 = 0;
                                                                        if (v43_1 == null) {
                                                                            v1_1.a = v9_17;
                                                                            v1_1.b = v11_1;
                                                                            v1_1.c = 0;
                                                                            v1_1.d = 0;
                                                                            v1_1.e = 0;
                                                                            v1_1.f = 0;
                                                                            v1_1.g = 0;
                                                                            v1_1.h = 0;
                                                                            v1_1.i = v10_4;
                                                                            v1_1.j = v7_8;
                                                                            v1_1.k = v12_8;
                                                                            v1_1.l = v13_16;
                                                                            v1_1.r = 13;
                                                                            v3_1 = v9_17.R(v6_13, v1_1);
                                                                            if (v3_1 != v2_1) {
                                                                                v15_2 = v9_17;
                                                                                v9_0 = v12_8;
                                                                                v4_1 = v13_16;
                                                                                v12_1 = v7_8;
                                                                                v13_0 = v10_4;
                                                                                if (((Boolean) v3_1).booleanValue()) {
                                                                                    v3_4 = v1_1;
                                                                                    v6_1 = v4_1;
                                                                                    v4_2 = v11_1;
                                                                                    v1_2 = v12_1;
                                                                                    v8_3 = v13_0;
                                                                                    v10_0 = v15_2;
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_17.element).setType(v20);
                                                                    v43_1 = v8_2;
                                                                    v44_1 = v15_0;
                                                                    v5_2 = v21_6;
                                                                }
                                                            } else {
                                                                Object v0_176;
                                                                if (v5_49 == null) {
                                                                    if (v0_163 == null) {
                                                                        v0_176 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.e;
                                                                    } else {
                                                                        v0_176 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.f;
                                                                    }
                                                                } else {
                                                                    v0_176 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.e;
                                                                }
                                                                com.yunke.helper.script.Script v5_55 = com.yunke.helper.script.Script.a;
                                                                String v8_54 = v5_55.n();
                                                                boolean v15_55 = new StringBuilder();
                                                                String v43_14 = v5_55;
                                                                v15_55.append("mediaType===");
                                                                v15_55.append(v0_176);
                                                                v15_55.append("--settingList===");
                                                                v15_55.append(v2_33);
                                                                com.yunke.util.j.a(v8_54, v15_55.toString());
                                                                if ((v7_7 != null) && (v13_1.O(v0_176, v2_33))) {
                                                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_35;
                                                                    if (v7_7 == null) {
                                                                        v2_35 = 0;
                                                                    } else {
                                                                        v2_35 = 1;
                                                                    }
                                                                    v1_1.a = v13_1;
                                                                    v1_1.b = v11_1;
                                                                    v1_1.c = v12_0;
                                                                    v1_1.d = v14_0;
                                                                    v1_1.e = v3_16;
                                                                    v1_1.f = v4_17;
                                                                    com.yunke.helper.script.Script v5_59 = v21_5;
                                                                    v1_1.g = v5_59;
                                                                    v1_1.h = 0;
                                                                    v1_1.i = v10_4;
                                                                    v1_1.j = v9_3;
                                                                    v1_1.k = v7_7;
                                                                    v1_1.l = v6_1;
                                                                    v8_2 = v19_5;
                                                                    v1_1.m = v8_2;
                                                                    v15_0 = v45_6;
                                                                    v1_1.n = v15_0;
                                                                    String v44_12 = v3_16;
                                                                    v1_1.o = 1;
                                                                    v1_1.r = 11;
                                                                    Object v0_180 = v13_1.V(v23_7, v2_35, v0_176, v1_1);
                                                                    v2_1 = v22_3;
                                                                    if (v0_180 != v2_1) {
                                                                        v43_2 = v0_180;
                                                                        v3_40 = v9_3;
                                                                        v0_179 = v13_1;
                                                                        v13_16 = v6_1;
                                                                        v9_0 = v7_7;
                                                                        v7_9 = v11_1;
                                                                        v11_24 = v4_17;
                                                                        v6_12 = v5_59;
                                                                        v5_0 = v10_4;
                                                                        v4_22 = 1;
                                                                        v10_16 = v44_12;
                                                                        int v19_7 = ((kotlin.Pair) v43_2);
                                                                        v21_6 = ((String) v19_7.component1());
                                                                        String v43_15 = v4_22;
                                                                        String v44_13 = v6_12;
                                                                        ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v11_24.element).setType(((String) v19_7.component2()));
                                                                        if ((v9_0 != null) && (!android.text.TextUtils.isEmpty(v21_6))) {
                                                                            v22_5 = v7_9;
                                                                            v4_17 = v11_24;
                                                                            v6_13 = v12_0;
                                                                            v7_8 = v3_40;
                                                                            v12_8 = v9_0;
                                                                            v3_36 = v10_16;
                                                                            v9_17 = v0_179;
                                                                            v10_4 = v5_0;
                                                                            v0_175 = v43_15;
                                                                            v5_2 = v44_13;
                                                                        } else {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "22222222222233333333");
                                                                            if (v8_2 != null) {
                                                                                v4_3 = v1_1;
                                                                                v10_4 = v5_0;
                                                                                v11_1 = v7_9;
                                                                                v1_4 = v8_2;
                                                                                v8_20 = v9_0;
                                                                                v6_1 = v13_16;
                                                                                v5_1 = 0;
                                                                                v16 = -1;
                                                                                v13_1 = v0_179;
                                                                                v9_3 = v3_40;
                                                                            } else {
                                                                                v1_1.a = v0_179;
                                                                                v1_1.b = v7_9;
                                                                                v1_1.c = 0;
                                                                                v1_1.d = 0;
                                                                                v1_1.e = 0;
                                                                                v1_1.f = 0;
                                                                                v1_1.g = 0;
                                                                                v1_1.i = v5_0;
                                                                                v1_1.j = v3_40;
                                                                                v1_1.k = v9_0;
                                                                                v1_1.l = v13_16;
                                                                                v1_1.r = 12;
                                                                                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_8 = v0_179.R(v12_0, v1_1);
                                                                                if (v4_8 != v2_1) {
                                                                                    v15_11 = v0_179;
                                                                                    v12_2 = v3_40;
                                                                                    v0_60 = v4_8;
                                                                                    v14_5 = v7_9;
                                                                                    v4_9 = v13_16;
                                                                                    v13_3 = v5_0;
                                                                                    if (((Boolean) v0_60).booleanValue()) {
                                                                                        v3_4 = v1_1;
                                                                                        v6_1 = v4_9;
                                                                                        v1_2 = v12_2;
                                                                                        v8_3 = v13_3;
                                                                                        v4_2 = v14_5;
                                                                                        v10_0 = v15_11;
                                                                                        v5_1 = 0;
                                                                                        v16 = -1;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_11;
                                                                    v8_32 = v19_5;
                                                                    v2_1 = v22_3;
                                                                    boolean v3_13 = v43_14.n();
                                                                    if (v7_7 == null) {
                                                                        v4_11 = 0;
                                                                    } else {
                                                                        v4_11 = 1;
                                                                    }
                                                                    Object v0_76 = v0_176.d();
                                                                    com.yunke.helper.script.Script v5_20 = new StringBuilder();
                                                                    v5_20.append("isFromLeft==");
                                                                    v5_20.append(v4_11);
                                                                    v5_20.append("--媒体类型");
                                                                    v5_20.append(v0_76);
                                                                    v5_20.append("不在接收配置中，跳过处理");
                                                                    com.yunke.util.j.a(v3_13, v5_20.toString());
                                                                    if (v8_32 == null) {
                                                                        v1_1.a = v13_1;
                                                                        v1_1.b = v11_1;
                                                                        v1_1.c = 0;
                                                                        v1_1.d = 0;
                                                                        v1_1.e = 0;
                                                                        v1_1.f = 0;
                                                                        v1_1.g = 0;
                                                                        v1_1.h = 0;
                                                                        v1_1.i = v10_4;
                                                                        v1_1.j = v9_3;
                                                                        v1_1.k = v7_7;
                                                                        v1_1.l = v6_1;
                                                                        v1_1.r = 10;
                                                                        v0_52 = v13_1.R(v12_0, v1_1);
                                                                        if (v0_52 != v2_1) {
                                                                            v4_0 = v7_7;
                                                                            v8_3 = v10_4;
                                                                            v10_0 = v13_1;
                                                                            if (((Boolean) v0_52).booleanValue()) {
                                                                                v3_4 = v1_1;
                                                                                v1_2 = v9_3;
                                                                                v5_1 = 0;
                                                                                v16 = -1;
                                                                                v9_0 = v4_0;
                                                                                v4_2 = v11_1;
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (v19_5 != 0) {
                                                                v2_1 = v0_71;
                                                                v8_32 = v19_5;
                                                            } else {
                                                                v1_1.a = v13_1;
                                                                v1_1.b = v11_1;
                                                                v1_1.c = 0;
                                                                v1_1.d = 0;
                                                                v1_1.e = 0;
                                                                v1_1.f = 0;
                                                                v1_1.g = 0;
                                                                v1_1.h = 0;
                                                                v1_1.i = v10_4;
                                                                v1_1.j = v9_3;
                                                                v1_1.k = v7_7;
                                                                v1_1.l = v6_1;
                                                                v1_1.r = 9;
                                                                v2_3 = v13_1.R(v12_0, v1_1);
                                                                if (v2_3 != v0_71) {
                                                                    v4_0 = v7_7;
                                                                    v8_3 = v10_4;
                                                                    v10_0 = v13_1;
                                                                    if (((Boolean) v2_3).booleanValue()) {
                                                                        v2_1 = v0_71;
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                } else {
                                                                    v2_1 = v0_71;
                                                                }
                                                            }
                                                        }
                                                        v4_3 = v1_1;
                                                        v1_4 = v8_32;
                                                        v5_1 = 0;
                                                        v16 = -1;
                                                        v8_20 = v7_7;
                                                    }
                                                } else {
                                                    if (!v45_4.isEmpty()) {
                                                        v4_3.a = v13_1;
                                                        v4_3.b = v11_1;
                                                        v4_3.c = v12_0;
                                                        v4_3.d = v14_0;
                                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_25 = v45_4;
                                                        v4_3.e = v2_25;
                                                        v7_2 = v44_4;
                                                        v4_3.f = v7_2;
                                                        v4_3.g = v0_159;
                                                        v4_3.i = v10_4;
                                                        v4_3.j = v9_3;
                                                        v4_3.k = v8_20;
                                                        v4_3.l = v6_1;
                                                        v4_3.m = v1_4;
                                                        v4_3.n = v5_23;
                                                        v4_3.r = 6;
                                                        boolean v15_34 = v13_1.B(v2_25, v4_3);
                                                        if (v15_34 != v3_14) {
                                                            v2_12 = v0_159;
                                                            v0_134 = v15_34;
                                                            v15_19 = v14_0;
                                                            v14_18 = v2_25;
                                                            v4_15 = v1_4;
                                                            v1_1 = v4_3;
                                                            Object v0_160 = ((com.yunke.rpa.uni.UiObject) v0_134);
                                                            if (v0_160 != null) {
                                                                String v43_7 = v0_160;
                                                                Object v0_161 = com.yunke.helper.script.Script.a.n();
                                                                int v19_3 = v3_14;
                                                                boolean v3_18 = v43_7.Q0();
                                                                boolean v21_4 = v5_23;
                                                                com.yunke.helper.script.Script v5_32 = new StringBuilder();
                                                                String v44_5 = v4_15;
                                                                v5_32.append("getPrivateMsgAll---messageView--");
                                                                v5_32.append(v3_18);
                                                                com.yunke.util.j.a(v0_161, v5_32.toString());
                                                                Object v0_162 = v43_7.Q0();
                                                                if ((android.text.TextUtils.isEmpty(v0_162)) || (v14_18.size() < 2)) {
                                                                    v4_10 = v44_5;
                                                                    v0_71 = v19_3;
                                                                    v5_23 = v21_4;
                                                                    v3_22 = v2_12;
                                                                    v2_11 = v0_162;
                                                                    String v43_10 = v1_1;
                                                                    boolean v1_11 = com.yunke.helper.script.Script.a.n();
                                                                    String v44_6 = v3_22;
                                                                    boolean v3_34 = new StringBuilder();
                                                                    boolean v45_5 = v4_10;
                                                                    v3_34.append("getPrivateMsgAll---msgStr222--");
                                                                    v3_34.append(v2_11);
                                                                    com.yunke.util.j.a(v1_11, v3_34.toString());
                                                                    v1_1 = v43_10;
                                                                    v4_17 = v44_6;
                                                                    v43_6 = v7_2;
                                                                    v3_16 = v14_18;
                                                                    v14_0 = v15_19;
                                                                    v15_32 = v45_5;
                                                                } else {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual("转换完成", v0_162)) {
                                                                        v4_10 = v44_5;
                                                                        v0_71 = v19_3;
                                                                        v5_23 = v21_4;
                                                                        v3_22 = v2_12;
                                                                        v2_11 = ((com.yunke.rpa.uni.UiObject) v14_18.get((v14_18.size() - 2))).Q0();
                                                                    } else {
                                                                        v1_1.a = v13_1;
                                                                        v1_1.b = v11_1;
                                                                        v1_1.c = v12_0;
                                                                        v1_1.d = v15_19;
                                                                        v1_1.e = v14_18;
                                                                        v1_1.f = v7_2;
                                                                        v1_1.g = v2_12;
                                                                        v1_1.h = v0_162;
                                                                        v1_1.i = v10_4;
                                                                        v1_1.j = v9_3;
                                                                        v1_1.k = v8_20;
                                                                        v1_1.l = v6_1;
                                                                        v4_10 = v44_5;
                                                                        v1_1.m = v4_10;
                                                                        v5_23 = v21_4;
                                                                        v1_1.n = v5_23;
                                                                        v1_1.r = 8;
                                                                        v3_15 = v13_1.K(v0_162, v1_1);
                                                                        v0_71 = v19_3;
                                                                        if (v3_15 != v0_71) {
                                                                            v19_0 = v15_19;
                                                                            v15_16 = v14_18;
                                                                            v14_15 = v7_2;
                                                                            v7_1 = v2_12;
                                                                            v2_11 = v0_162;
                                                                            if (!((Boolean) v3_15).booleanValue()) {
                                                                                v3_22 = v7_1;
                                                                                v7_2 = v14_15;
                                                                                v14_18 = v15_16;
                                                                                v15_19 = v19_0;
                                                                            } else {
                                                                                v2_12 = v7_1;
                                                                                v7_2 = v14_15;
                                                                                v14_18 = v15_16;
                                                                                v15_19 = v19_0;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---messageView is null");
                                                                if (v4_15 != null) {
                                                                    v4_3 = v1_1;
                                                                    v1_4 = v4_15;
                                                                    v5_1 = v42_0;
                                                                    v2_1 = v3_14;
                                                                    String v14 = 2;
                                                                    v16 = -1;
                                                                } else {
                                                                    v1_1.a = v13_1;
                                                                    v1_1.b = v11_1;
                                                                    v1_1.c = 0;
                                                                    v1_1.d = 0;
                                                                    v1_1.e = 0;
                                                                    v1_1.f = 0;
                                                                    v1_1.g = 0;
                                                                    v1_1.i = v10_4;
                                                                    v1_1.j = v9_3;
                                                                    v1_1.k = v8_20;
                                                                    v1_1.l = v6_1;
                                                                    v1_1.r = 7;
                                                                    v0_90 = v13_1.R(v12_0, v1_1);
                                                                    if (v0_90 != v3_14) {
                                                                        v4_0 = v8_20;
                                                                        v8_3 = v10_4;
                                                                        v10_0 = v13_1;
                                                                        if (((Boolean) v0_90).booleanValue()) {
                                                                            v5_1 = v42_0;
                                                                            v2_1 = v3_14;
                                                                            v14 = 2;
                                                                            v17 = 1;
                                                                            v3_4 = v1_1;
                                                                            v1_2 = v9_3;
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        }
                                                                    } else {
                                                                        v2_1 = v3_14;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        Object v0_94 = v43_5.n();
                                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v2_9 = new StringBuilder();
                                                        v2_9.append("getPrivateMsgAll---555--index--");
                                                        v2_9.append(v1_4);
                                                        com.yunke.util.j.a(v0_94, v2_9.toString());
                                                        if (v1_4) {
                                                        } else {
                                                            v4_3.a = v13_1;
                                                            v4_3.b = v11_1;
                                                            v4_3.c = 0;
                                                            v4_3.i = v10_4;
                                                            v4_3.j = v9_3;
                                                            v4_3.k = v8_20;
                                                            v4_3.l = v6_1;
                                                            v4_3.r = 5;
                                                            v0_98 = v13_1.R(v12_0, v4_3);
                                                            if (v0_98 != v3_14) {
                                                                v1_1 = v4_3;
                                                                v4_0 = v8_20;
                                                                v8_3 = v10_4;
                                                                v10_0 = v13_1;
                                                                if (((Boolean) v0_98).booleanValue()) {
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                Object v0_103 = v0_147.n();
                                                String v14_10 = new StringBuilder();
                                                v14_10.append("getPrivateMsgAll---333--index--");
                                                v14_10.append(v1_4);
                                                com.yunke.util.j.a(v0_103, v14_10.toString());
                                                if (!v1_4) {
                                                    v4_3.a = v13_1;
                                                    v4_3.b = v11_1;
                                                    v4_3.c = 0;
                                                    v4_3.i = v10_4;
                                                    v4_3.j = v9_3;
                                                    v4_3.k = v8_20;
                                                    v4_3.l = v6_1;
                                                    v4_3.r = 4;
                                                    v0_108 = v13_1.R(v12_0, v4_3);
                                                    if (v0_108 != v3_14) {
                                                        v1_1 = v4_3;
                                                        v4_0 = v8_20;
                                                        v8_3 = v10_4;
                                                        v10_0 = v13_1;
                                                        if (((Boolean) v0_108).booleanValue()) {
                                                            v2_1 = v3_14;
                                                            v18_0 = v5_22;
                                                            v20 = v7_0;
                                                            v14 = 2;
                                                            v17 = 1;
                                                            v5_1 = v42_0;
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            Object v0_112 = v0_147.n();
                                            String v14_13 = new StringBuilder();
                                            v14_13.append("getPrivateMsgAll---222--index--");
                                            v14_13.append(v1_4);
                                            com.yunke.util.j.a(v0_112, v14_13.toString());
                                            if (!v1_4) {
                                                v4_3.a = v13_1;
                                                v4_3.b = v11_1;
                                                v4_3.c = 0;
                                                v4_3.i = v10_4;
                                                v4_3.j = v9_3;
                                                v4_3.k = v8_20;
                                                v4_3.l = v6_1;
                                                v4_3.r = 3;
                                                v0_118 = v13_1.R(v12_0, v4_3);
                                                if (v0_118 != v3_14) {
                                                    v1_1 = v4_3;
                                                    v4_0 = v8_20;
                                                    v8_3 = v10_4;
                                                    v10_0 = v13_1;
                                                    if (((Boolean) v0_118).booleanValue()) {
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    }
                                                }
                                            }
                                        }
                                        v18_0 = v5_22;
                                        v20 = v7_0;
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v42_0);
                                }
                            } else {
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v42_0);
                    }
                } else {
                }
            case 1:
                int v18_10 = v0_60;
                v42_0 = 0;
                Object v0_140 = v1_1.l;
                v4_13 = v1_1.k;
                v6_10 = v1_1.j;
                String v8_37 = v1_1.i;
                com.yunke.helper.script.Script v9_19 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                boolean v10_14 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_10);
                v11_18 = v10_14;
                v10_6 = v9_19;
                v9_6 = v8_37;
                v8_35 = v1_1;
                v1_10 = v0_140;
                v0_141 = v18_10;
                break;
            case 2:
                int v18_9 = v0_60;
                v42_0 = 0;
                Object v0_138 = v1_1.m;
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a v4_16 = v1_1.l;
                StringBuilder v6_9 = v1_1.k;
                String v8_36 = v1_1.j;
                com.yunke.helper.script.Script v9_16 = v1_1.i;
                boolean v10_12 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v11_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                int v12_10 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_9);
                v13_1 = v12_10;
                v12_0 = v10_12;
                v10_4 = v9_16;
                v9_3 = v8_36;
                v8_20 = v6_9;
                v6_1 = v4_16;
                v4_3 = v1_1;
                v1_4 = v0_138;
                v0_139 = v18_9;
                break;
            case 3:
                int v18_8 = v0_60;
                v42_0 = 0;
                Object v0_137 = v1_1.l;
                v4_0 = v1_1.k;
                StringBuilder v6_8 = v1_1.j;
                v8_3 = v1_1.i;
                com.yunke.helper.script.Script v9_14 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_8);
                v11_1 = v9_14;
                v9_3 = v6_8;
                v6_1 = v0_137;
                v0_118 = v18_8;
                break;
            case 4:
                int v18_7 = v0_60;
                v42_0 = 0;
                Object v0_136 = v1_1.l;
                v4_0 = v1_1.k;
                StringBuilder v6_7 = v1_1.j;
                v8_3 = v1_1.i;
                com.yunke.helper.script.Script v9_12 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_7);
                v11_1 = v9_12;
                v9_3 = v6_7;
                v6_1 = v0_136;
                v0_108 = v18_7;
                break;
            case 5:
                int v18_6 = v0_60;
                v42_0 = 0;
                Object v0_135 = v1_1.l;
                v4_0 = v1_1.k;
                StringBuilder v6_6 = v1_1.j;
                v8_3 = v1_1.i;
                com.yunke.helper.script.Script v9_10 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_6);
                v20 = "";
                v11_1 = v9_10;
                v9_3 = v6_6;
                v6_1 = v0_135;
                v0_98 = v18_6;
                v18_0 = "android.widget.TextView";
                break;
            case 6:
                int v18_5 = v0_60;
                v42_0 = 0;
                v4_15 = v1_1.m;
                v6_1 = v1_1.l;
                v8_20 = v1_1.k;
                v9_3 = v1_1.j;
                v10_4 = v1_1.i;
                String v11_16 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.g);
                int v12_7 = ((java.util.List) v1_1.f);
                boolean v13_8 = ((java.util.List) v1_1.e);
                String v14_17 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                boolean v15_18 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                String v43_4 = v1_1.n;
                String v44_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                Object v0_133 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_5);
                v20 = "";
                v2_12 = v11_16;
                v7_2 = v12_7;
                v12_0 = v15_18;
                v11_1 = v44_3;
                v15_19 = v14_17;
                v14_18 = v13_8;
                v13_1 = v0_133;
                v0_134 = v18_5;
                v18_0 = "android.widget.TextView";
                v5_23 = v43_4;
                break;
            case 7:
                int v18_4 = v0_60;
                v42_0 = 0;
                Object v0_128 = v1_1.l;
                v4_0 = v1_1.k;
                StringBuilder v6_5 = v1_1.j;
                v8_3 = v1_1.i;
                com.yunke.helper.script.Script v9_8 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_4);
                v20 = "";
                v11_1 = v9_8;
                v9_3 = v6_5;
                v6_1 = v0_128;
                v0_90 = v18_4;
                v18_0 = "android.widget.TextView";
                break;
            case 8:
                int v18_3 = v0_60;
                v42_0 = 0;
                v4_10 = v1_1.m;
                v6_1 = v1_1.l;
                v8_20 = v1_1.k;
                v9_3 = v1_1.j;
                v10_4 = v1_1.i;
                String v11_13 = ((String) v1_1.h);
                int v12_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.g);
                boolean v13_5 = ((java.util.List) v1_1.f);
                String v14_8 = ((java.util.List) v1_1.e);
                boolean v15_13 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                String v43_3 = v1_1.n;
                String v44_2 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                boolean v45_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                Object v0_114 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_3);
                v20 = "";
                v2_11 = v11_13;
                v7_1 = v12_4;
                v19_0 = v15_13;
                v12_0 = v44_2;
                v11_1 = v45_3;
                v15_16 = v14_8;
                v14_15 = v13_5;
                v13_1 = v0_114;
                v0_71 = v3_14;
                v3_15 = v18_3;
                v18_0 = "android.widget.TextView";
                v5_23 = v43_3;
                break;
            case 9:
                int v18_2 = v0_60;
                Object v0_53 = v1_1.l;
                v4_0 = v1_1.k;
                StringBuilder v6_2 = v1_1.j;
                v8_3 = v1_1.i;
                com.yunke.helper.script.Script v9_5 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_2);
                v20 = "";
                v11_1 = v9_5;
                v2_3 = v18_2;
                v18_0 = "android.widget.TextView";
                v9_3 = v6_2;
                v6_1 = v0_53;
                v0_71 = v3_14;
                break;
            case 10:
                int v18_1 = v0_60;
                Object v0_39 = v1_1.l;
                v4_0 = v1_1.k;
                StringBuilder v6_0 = v1_1.j;
                v8_3 = v1_1.i;
                com.yunke.helper.script.Script v9_2 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_1);
                v2_1 = v3_14;
                v20 = "";
                v11_1 = v9_2;
                v9_3 = v6_0;
                v6_1 = v0_39;
                v0_52 = v18_1;
                v18_0 = "android.widget.TextView";
                break;
            case 11:
                v4_22 = v1_1.o;
                com.yunke.helper.script.Script v9_20 = v1_1.n;
                int v12_18 = v1_1.m;
                v13_16 = v1_1.l;
                String v14_27 = v1_1.k;
                boolean v15_38 = v1_1.j;
                String v8_48 = v1_1.i;
                v6_12 = ((String) v1_1.g);
                v11_24 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.f);
                v10_16 = ((java.util.List) v1_1.e);
                int v18_12 = v0_60;
                String v43_12 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                String v44_11 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                boolean v45_7 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v0_179 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v18_12);
                v2_1 = v3_14;
                v20 = "";
                v3_40 = v15_38;
                v7_9 = v45_7;
                v15_0 = v9_20;
                v9_0 = v14_27;
                v14_0 = v43_12;
                v43_2 = v18_12;
                v18_0 = "android.widget.TextView";
                v5_0 = v8_48;
                v8_2 = v12_18;
                v12_0 = v44_11;
                break;
            case 12:
                v4_9 = v1_1.l;
                v9_0 = v1_1.k;
                v12_2 = v1_1.j;
                v13_3 = v1_1.i;
                v14_5 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v15_11 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_60);
                v2_1 = v3_14;
                v18_0 = "android.widget.TextView";
                v20 = "";
                break;
            case 13:
                v4_1 = v1_1.l;
                v9_0 = v1_1.k;
                v12_1 = v1_1.j;
                v13_0 = v1_1.i;
                String v14_24 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v15_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_60);
                v2_1 = v3_14;
                v18_0 = "android.widget.TextView";
                v20 = "";
                v11_1 = v14_24;
                v5_1 = 0;
                v3_1 = v0_60;
                break;
            case 14:
                v4_4 = v1_1.l;
                v12_8 = v1_1.k;
                v13_2 = v1_1.j;
                String v14_19 = v1_1.i;
                v15_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                v9_17 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_60);
                v2_1 = v3_14;
                v18_0 = "android.widget.TextView";
                v20 = "";
                v10_4 = v14_19;
                v5_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_1;
    }

    static synthetic Object F(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p6, String p7, int p8, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p9, int p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 1;
        }
        return p6.E(p7, p8, p9, p10, p11);
    }

    private final com.yunke.rpa.uni.UiObject G()
    {
        com.yunke.rpa.uni.UiObject v0_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_7 != null) && (!v0_7.isEmpty())) {
            int v3_1 = v0_7.size();
            if (v3_1 == 1) {
                return ((com.yunke.rpa.uni.UiObject) v0_7.get(0));
            } else {
                if (v3_1 == 2) {
                    return ((com.yunke.rpa.uni.UiObject) v0_7.get(1));
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final Object H(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$i)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$i(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$i) p5);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$i) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$i) p5).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            com.yunke.helper.script.util.WeworkScriptUtil.a.l();
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil.a.s();
        return kotlin.Unit.INSTANCE;
    }

    private final Object I(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p9, kotlin.coroutines.Continuation p10)
    {
        String v0_4;
        if (!(p10 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$j)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$j(this, p10);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$j) p10);
            IllegalStateException v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$j) p10).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$j) p10).f = (v1_2 - -2147483648);
            }
        }
        String v10_5;
        Boolean v9_15;
        IllegalStateException v1_3;
        String v10_2 = v0_4.d;
        IllegalStateException v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_4.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_2);
            v10_5 = new kotlin.jvm.internal.Ref$ObjectRef();
            v10_5.element = p9.getThirdFriendNickName();
            if (android.text.TextUtils.isEmpty(p9.getThirdFriendNickName())) {
                String v2_6 = com.yunke.rpa.api.By.a.X("com.smile.gifmaker:id/navi_title_view").w0(1);
                v0_4.a = this;
                v0_4.b = p9;
                v0_4.c = v10_5;
                v0_4.f = 1;
                String v0_5 = v2_6.l0(2000, v0_4);
                if (v0_5 != v1_1) {
                    v1_3 = p9;
                    v9_15 = v10_5;
                    v10_2 = v0_5;
                    String v10_8;
                    String v10_7 = ((com.yunke.rpa.uni.UiObject) v10_2);
                    if (v10_7 == null) {
                        v10_8 = 0;
                    } else {
                        String v10_12 = ((com.yunke.rpa.uni.UiObject) v10_7.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1)).get(0)).Q0();
                        v9_15.element = v10_12;
                        v1_3.setThirdFriendNickName(v10_12);
                        v10_8 = kotlin.Unit.INSTANCE;
                    }
                    if (v10_8 != null) {
                        v10_5 = v9_15;
                        p9 = v1_3;
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "title没找到");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v9_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_4.c);
                v1_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_4.b);
                kotlin.ResultKt.throwOnFailure(v10_2);
            }
        }
        if ((!kotlin.text.StringsKt.contains$default(((CharSequence) v10_5.element), "新增粉丝", 0, 2, 0)) && ((!android.text.TextUtils.isEmpty(p9.getThirdFriendNickName())) && ((!kotlin.text.StringsKt.contains$default(((CharSequence) v10_5.element), "互动消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(((CharSequence) v10_5.element), "朋友再看", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(((CharSequence) v10_5.element), "快手平台消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(((CharSequence) v10_5.element), "购物消息", 0, 2, 0))))))) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object K(String p2, kotlin.coroutines.Continuation p3)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(new kotlin.text.Regex("^\\d+(\\.\\d+)?[MKG]+$").matches(p2));
    }

    private final Object M(java.util.List p9, kotlin.coroutines.Continuation p10)
    {
        String v10_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v10_0.n(), "isLeftTextView--111");
        int v1_1 = 0;
        if (!p9.isEmpty()) {
            com.yunke.util.j.a(v10_0.n(), "isLeftTextView--222");
            String v0_2 = (com.blankj.utilcode.util.g1.i() / 7);
            String v10_1 = v10_0.n();
            int v2_2 = new StringBuilder();
            v2_2.append("isLeftTextView--333--left--");
            v2_2.append(v0_2);
            com.yunke.util.j.a(v10_1, v2_2.toString());
            String v10_2 = p9.size();
            int v2_4 = 0;
            while (v2_4 < v10_2) {
                com.yunke.helper.script.Script v3_1 = com.yunke.helper.script.Script.a;
                int v4_0 = v3_1.n();
                String v5_3 = ((com.yunke.rpa.uni.UiObject) p9.get(v2_4)).l().left;
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("isLeftTextView--index--");
                v6_1.append(v2_4);
                v6_1.append("---view[index].bounds().left--");
                v6_1.append(v5_3);
                com.yunke.util.j.a(v4_0, v6_1.toString());
                if (((com.yunke.rpa.uni.UiObject) p9.get(v2_4)).l().left >= v0_2) {
                    v2_4++;
                } else {
                    com.yunke.util.j.a(v3_1.n(), "isLeftTextView--444");
                    v1_1 = 1;
                    break;
                }
            }
            String v9_3 = com.yunke.helper.script.Script.a.n();
            String v10_5 = new StringBuilder();
            v10_5.append("isLeftTextView--555---");
            v10_5.append(v1_1);
            com.yunke.util.j.a(v9_3, v10_5.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object N(com.yunke.rpa.uni.UiObject p2, kotlin.coroutines.Continuation p3)
    {
        p3 = 1;
        if (p2 != null) {
            if (p2.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                p3 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p3);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final boolean O(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a p11, String p12)
    {
        if ((p12) && (p12.length() != 0)) {
            if (p11 != com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.f) {
                boolean v12_1 = kotlin.text.StringsKt.split$default(p12, new String[] {","}), 0, 0, 6, 0);
                String v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_1, 10));
                boolean v12_2 = v12_1.iterator();
                while (v12_2.hasNext()) {
                    v0_2.add(kotlin.text.StringsKt.trim(((String) v12_2.next())).toString());
                }
                String v4_1;
                boolean v12_4 = kotlin.collections.CollectionsKt.toSet(v0_2).contains(p11.c());
                String v0_5 = com.yunke.helper.script.Script.a.n();
                String v1_4 = p11.d();
                String v11_1 = p11.c();
                if (!v12_4) {
                    v4_1 = "跳过";
                } else {
                    v4_1 = "允许";
                }
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("媒体类型检查 - ");
                v5_2.append(v1_4);
                v5_2.append("(");
                v5_2.append(v11_1);
                v5_2.append("): ");
                v5_2.append(v4_1);
                com.yunke.util.j.a(v0_5, v5_2.toString());
                return v12_4;
            } else {
                boolean v12_6 = com.yunke.helper.script.Script.a.n();
                String v1_10 = p11.d();
                String v11_4 = p11.c();
                String v4_3 = new StringBuilder();
                v4_3.append("媒体类型检查 - ");
                v4_3.append(v1_10);
                v4_3.append("(");
                v4_3.append(v11_4);
                v4_3.append("): 企微脚本不采集视频，跳过");
                com.yunke.util.j.a(v12_6, v4_3.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean P(String p3)
    {
        return new kotlin.text.Regex("^\\d+\"$").matches(p3);
    }

    private final Object R(com.yunke.rpa.uni.UiObject p2, kotlin.coroutines.Continuation p3)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p2.A0(0, 1));
    }

    private final Object T(com.yunke.repository.db.table.AppInstanceModel p40, kotlin.coroutines.Continuation p41)
    {
        String v4_2;
        Object v5_0;
        String v1_0 = 2;
        int v3_0 = 1;
        if (!(p41 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$m)) {
            v5_0 = this;
            v4_2 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$m(this, p41);
        } else {
            v4_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$m) p41);
            Object v5_60 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$m) p41).j;
            if ((v5_60 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$m) p41).j = (v5_60 - -2147483648);
                v5_0 = this;
            }
        }
        String v2_11;
        int v17_0;
        String v13_20;
        int v16;
        String v13_21;
        String v13_3;
        int v9_2;
        int v18_0;
        StringBuilder v14_16;
        int v9_3;
        int v18_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_12;
        StringBuilder v14_17;
        int v9_5;
        Object v15_0;
        String v2_1;
        String v12_2;
        int v8_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_0;
        String v4_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_2;
        Object v0_18;
        String v12_6;
        Object v15_6;
        StringBuilder v14_8;
        String v13_15;
        String v12_7;
        int v8_6;
        Object v15_7;
        String v2_8;
        Object v0_3;
        Object v0_22;
        String v2_9;
        int v10_6;
        Object v0_4 = v4_2.h;
        Object v6_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_0 = "---";
        int v10_0 = 1000;
        switch (v4_2.j) {
            case 0:
                v16 = 0;
                kotlin.ResultKt.throwOnFailure(v0_4);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.i = 0;
                v0_3 = p40;
                v2_8 = v5_0;
                v4_2.a = v2_8;
                v4_2.b = v0_3;
                v4_2.j = v3_0;
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_8 = v2_8.u(v4_2);
                if (v7_8 != v6_0) {
                    v2_1 = v0_3;
                    v0_4 = v7_8;
                    v7_2 = v2_8;
                    if (!((Boolean) v0_4).booleanValue()) {
                        v4_2.a = v7_2;
                        v4_2.b = v2_1;
                        v4_2.j = v1_0;
                        v0_4 = v7_2.Z(v4_2);
                        if (v0_4 != v6_0) {
                            if (!((Boolean) v0_4).booleanValue()) {
                                v4_2.a = v7_2;
                                v4_2.b = v2_1;
                                v4_2.j = 3;
                                if (kotlinx.coroutines.DelayKt.delay(v10_0, v4_2) != v6_0) {
                                    if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.h) {
                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g = v3_0;
                                    }
                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.h = v16;
                                    v4_2.a = v7_2;
                                    v4_2.b = v2_1;
                                    v4_2.j = 4;
                                    v0_4 = v7_2.z(v4_2);
                                    if (v0_4 != v6_0) {
                                        if (((Boolean) v0_4).booleanValue()) {
                                            v4_2.a = v7_2;
                                            v4_2.b = v2_1;
                                            v4_2.j = 5;
                                            if (v7_2.v(v4_2) != v6_0) {
                                                v4_2.a = v7_2;
                                                v4_2.b = v2_1;
                                                v4_2.j = 6;
                                                v0_4 = v7_2.C(v4_2);
                                                if (v0_4 != v6_0) {
                                                    v0_18 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                    if (v0_18 != null) {
                                                        v9_3 = v0_18.p();
                                                        String v12_4 = com.yunke.helper.script.Script.a.n();
                                                        Object v15_2 = new StringBuilder();
                                                        v15_2.append("进入消息列表---");
                                                        v15_2.append(v9_3);
                                                        v15_2.append("--");
                                                        v15_2.append(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g);
                                                        v15_2.append(v8_0);
                                                        v15_2.append(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.h);
                                                        com.yunke.util.j.a(v12_4, v15_2.toString());
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                                                        v10_6 = v16;
                                                        if (v10_6 >= v9_3) {
                                                            v17_0 = v3_0;
                                                            v18_0 = v8_0;
                                                            v8_1 = v1_0;
                                                            v13_3 = v7_2;
                                                            v4_2.a = v13_3;
                                                            v4_2.b = v2_1;
                                                            v4_2.c = 0;
                                                            v4_2.j = 12;
                                                            v0_22 = 1000;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v4_2) != v6_0) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                v10_0 = v0_22;
                                                                v0_3 = v2_1;
                                                                v1_0 = v8_1;
                                                                v2_8 = v13_3;
                                                                v3_0 = v17_0;
                                                                v8_0 = v18_0;
                                                            } else {
                                                            }
                                                        } else {
                                                            v4_2.a = v7_2;
                                                            v4_2.b = v2_1;
                                                            v4_2.c = v0_18;
                                                            v4_2.f = v9_3;
                                                            v4_2.g = v10_6;
                                                            v4_2.j = 7;
                                                            int v11_2 = v7_2.u(v4_2);
                                                            if (v11_2 != v6_0) {
                                                                v9_2 = v7_2;
                                                                v7_0 = v9_3;
                                                                v15_0 = v2_1;
                                                                v12_2 = v4_2;
                                                                v2_9 = v10_6;
                                                                v4_1 = v0_18;
                                                                v0_4 = v11_2;
                                                                if (!((Boolean) v0_4).booleanValue()) {
                                                                    Object v0_21 = v4_1.o(v2_9);
                                                                    if (v0_21 != null) {
                                                                        if (v0_21.isVisibleToUser()) {
                                                                            int v10_8 = com.yunke.helper.script.Script.a;
                                                                            int v11_3 = v10_8.n();
                                                                            String v13_6 = new StringBuilder();
                                                                            v13_6.append("进入消息列表---index---");
                                                                            v13_6.append(v2_9);
                                                                            com.yunke.util.j.a(v11_3, v13_6.toString());
                                                                            int v11_4 = com.yunke.rpa.api.By.a;
                                                                            if (v0_21.N(v11_4.q("android.widget.RelativeLayout")) != null) {
                                                                                String v13_14 = v0_21.I(v11_4.q("android.widget.TextView").w0(v3_0));
                                                                                StringBuilder v14_2 = v10_8.n();
                                                                                String v1_1 = v13_14.size();
                                                                                v17_0 = v3_0;
                                                                                int v3_2 = new StringBuilder();
                                                                                v3_2.append("---allTextView--");
                                                                                v3_2.append(v1_1);
                                                                                com.yunke.util.j.a(v14_2, v3_2.toString());
                                                                                if (v13_14.size() >= 4) {
                                                                                    String v1_5 = new kotlin.jvm.internal.Ref$IntRef();
                                                                                    Object v5_6 = v0_21.N(v11_4.X("com.tencent.wework:id/kxa").w0(v17_0));
                                                                                    if (v5_6 != null) {
                                                                                        Object v5_9;
                                                                                        Object v5_8 = kotlin.text.StringsKt.toIntOrNull(v5_6.Q0());
                                                                                        if (v5_8 == null) {
                                                                                            v5_9 = v16;
                                                                                        } else {
                                                                                            v5_9 = v5_8.intValue();
                                                                                        }
                                                                                        v1_5.element = v5_9;
                                                                                    }
                                                                                    if (v1_5.element == 0) {
                                                                                        Object v5_14 = v0_21.N(v11_4.X("com.tencent.wework:id/kxt").w0(1));
                                                                                        if (v5_14 != null) {
                                                                                            Object v5_17;
                                                                                            Object v5_16 = kotlin.text.StringsKt.toIntOrNull(v5_14.Q0());
                                                                                            if (v5_16 == null) {
                                                                                                v5_17 = v16;
                                                                                            } else {
                                                                                                v5_17 = v5_16.intValue();
                                                                                            }
                                                                                            v1_5.element = v5_17;
                                                                                        }
                                                                                    }
                                                                                    if (v1_5.element == 0) {
                                                                                        Object v5_22 = v0_21.N(v11_4.X("com.tencent.wework:id/klr").w0(1));
                                                                                        if (v5_22 != null) {
                                                                                            Object v5_25;
                                                                                            Object v5_24 = kotlin.text.StringsKt.toIntOrNull(v5_22.Q0());
                                                                                            if (v5_24 == null) {
                                                                                                v5_25 = v16;
                                                                                            } else {
                                                                                                v5_25 = v5_24.intValue();
                                                                                            }
                                                                                            v1_5.element = v5_25;
                                                                                        }
                                                                                    }
                                                                                    if (v1_5.element == 0) {
                                                                                        Object v5_30 = v0_21.N(v11_4.X("com.tencent.wework:id/k8t").w0(1));
                                                                                        if (v5_30 == null) {
                                                                                            Object v5_34 = v0_21.N(v11_4.X("com.tencent.wework:id/kb7").w0(1));
                                                                                            if (v5_34 != null) {
                                                                                                Object v5_37;
                                                                                                Object v5_36 = kotlin.text.StringsKt.toIntOrNull(v5_34.Q0());
                                                                                                if (v5_36 == null) {
                                                                                                    v5_37 = 1;
                                                                                                } else {
                                                                                                    v5_37 = v5_36.intValue();
                                                                                                }
                                                                                                v1_5.element = v5_37;
                                                                                            }
                                                                                        } else {
                                                                                            Object v5_40;
                                                                                            Object v5_39 = kotlin.text.StringsKt.toIntOrNull(v5_30.Q0());
                                                                                            if (v5_39 == null) {
                                                                                                v5_40 = 1;
                                                                                            } else {
                                                                                                v5_40 = v5_39.intValue();
                                                                                            }
                                                                                            v1_5.element = v5_40;
                                                                                        }
                                                                                    }
                                                                                    Object v5_41 = v10_8.n();
                                                                                    StringBuilder v14_10 = v1_5.element;
                                                                                    int v3_5 = new StringBuilder();
                                                                                    v18_1 = v8_0;
                                                                                    v3_5.append("---number--");
                                                                                    v3_5.append(v14_10);
                                                                                    com.yunke.util.j.a(v5_41, v3_5.toString());
                                                                                    if (v1_5.element == 0) {
                                                                                        int v3_14;
                                                                                        Object v5_42 = new kotlin.jvm.functions.Function1[2];
                                                                                        v5_42[v16] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$p.a;
                                                                                        v5_42[1] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$q.a;
                                                                                        int v3_13 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.minWithOrNull(v13_14, kotlin.comparisons.ComparisonsKt.compareBy(v5_42)));
                                                                                        if (v3_13 == 0) {
                                                                                            v3_14 = 0;
                                                                                        } else {
                                                                                            v3_14 = v3_13.Q0();
                                                                                        }
                                                                                        int v3_16;
                                                                                        Object v5_43 = v10_8.n();
                                                                                        int v8_4 = new StringBuilder();
                                                                                        v8_4.append("---numberView--");
                                                                                        v8_4.append(v3_14);
                                                                                        com.yunke.util.j.a(v5_43, v8_4.toString());
                                                                                        if (v3_14 == 0) {
                                                                                            v3_16 = v16;
                                                                                        } else {
                                                                                            int v3_15 = kotlin.text.StringsKt.toIntOrNull(v3_14);
                                                                                            if (v3_15 == 0) {
                                                                                            } else {
                                                                                                v3_16 = v3_15.intValue();
                                                                                            }
                                                                                        }
                                                                                        v1_5.element = v3_16;
                                                                                    }
                                                                                    StringBuilder v14_12;
                                                                                    int v3_17 = v10_8.n();
                                                                                    Object v5_44 = v1_5.element;
                                                                                    int v8_8 = new StringBuilder();
                                                                                    v8_8.append("---number666--");
                                                                                    v8_8.append(v5_44);
                                                                                    com.yunke.util.j.a(v3_17, v8_8.toString());
                                                                                    if (v1_5.element <= 0) {
                                                                                        v14_12 = v16;
                                                                                    } else {
                                                                                        v14_12 = 1;
                                                                                    }
                                                                                    int v3_22 = v0_21.N(v11_4.X("com.tencent.wework:id/hz6").w0(1));
                                                                                    if (v3_22 == 0) {
                                                                                        v3_22 = v0_21.N(v11_4.X("com.tencent.wework:id/hrm").w0(1));
                                                                                    }
                                                                                    if (v3_22 != 0) {
                                                                                        v8_6 = 2;
                                                                                    } else {
                                                                                        int v3_27 = new java.util.ArrayList();
                                                                                        Object v5_47 = v13_14.iterator();
                                                                                        while (v5_47.hasNext()) {
                                                                                            int v8_10 = v5_47.next();
                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v8_10).Q0(), String.valueOf(v1_5.element))) {
                                                                                                v3_27.add(v8_10);
                                                                                            }
                                                                                        }
                                                                                        v8_6 = 2;
                                                                                        Object v5_48 = new kotlin.jvm.functions.Function1[2];
                                                                                        v5_48[v16] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$n.a;
                                                                                        v5_48[1] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$o.a;
                                                                                        v3_22 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.minWithOrNull(v3_27, kotlin.comparisons.ComparisonsKt.compareBy(v5_48)));
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---nameView11111--");
                                                                                    }
                                                                                    int v3_29;
                                                                                    if (v3_22 == 0) {
                                                                                        v3_29 = 0;
                                                                                    } else {
                                                                                        v3_29 = v3_22.Q0();
                                                                                    }
                                                                                    if (android.text.TextUtils.isEmpty(v3_29)) {
                                                                                        v14_12 = v16;
                                                                                    }
                                                                                    Object v5_54 = com.yunke.helper.script.Script.a.n();
                                                                                    int v10_13 = v1_5.element;
                                                                                    int v11_6 = new StringBuilder();
                                                                                    v11_6.append("进入消息列表---number--");
                                                                                    v11_6.append(v10_13);
                                                                                    v11_6.append("---isTo--");
                                                                                    v11_6.append(v14_12);
                                                                                    v11_6.append("--name--");
                                                                                    v11_6.append(v3_29);
                                                                                    com.yunke.util.j.a(v5_54, v11_6.toString());
                                                                                    if (v14_12 == null) {
                                                                                        v17_0 = 1;
                                                                                        if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g) {
                                                                                            v9_3 = v7_0;
                                                                                            v7_2 = v9_2;
                                                                                            v0_18 = v4_1;
                                                                                            v4_2 = v12_2;
                                                                                            v10_6 = (v2_9 + 1);
                                                                                            v1_0 = v8_6;
                                                                                            v2_1 = v15_0;
                                                                                            v3_0 = v17_0;
                                                                                            v8_0 = v18_1;
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                        }
                                                                                    } else {
                                                                                        if ((!v0_21.isClickable()) || (!v0_21.isEnabled())) {
                                                                                            v12_2.a = v9_2;
                                                                                            v12_2.b = v15_0;
                                                                                            v12_2.c = v4_1;
                                                                                            v12_2.d = v1_5;
                                                                                            v12_2.e = v3_29;
                                                                                            v12_2.f = v7_0;
                                                                                            v12_2.g = v2_9;
                                                                                            v12_2.j = 8;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v0_21, 0, 0, v12_2, 3, 0) != v6_0) {
                                                                                                v9_5 = v3_29;
                                                                                                v13_20 = v4_1;
                                                                                                v4_2 = v12_2;
                                                                                                v14_16 = v15_0;
                                                                                                v15_6 = v9_2;
                                                                                                v12_6 = v1_5;
                                                                                                v13_21 = v9_5;
                                                                                                v9_2 = v15_6;
                                                                                                v15_7 = v13_20;
                                                                                                v14_17 = v12_6;
                                                                                                v12_7 = v14_16;
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了消息列表--的子项-");
                                                                                                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g = v16;
                                                                                                v4_2.a = v9_2;
                                                                                                v4_2.b = v12_7;
                                                                                                v4_2.c = v15_7;
                                                                                                v4_2.d = v14_17;
                                                                                                v4_2.e = v13_21;
                                                                                                v4_2.f = v7_0;
                                                                                                v4_2.g = v2_9;
                                                                                                v4_2.j = 9;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4_2) != v6_0) {
                                                                                                    Object v0_28 = v14_17.element;
                                                                                                    String v1_7 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                                                    v1_7.setType("message_reply_qw");
                                                                                                    int v3_32 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                                                                    if (v3_32 == 0) {
                                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                        v3_32 = 0;
                                                                                                    }
                                                                                                    v1_7.setThirdUserId(v3_32.getId());
                                                                                                    int v3_34 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                                                                    if (v3_34 == 0) {
                                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                        v3_34 = 0;
                                                                                                    }
                                                                                                    v1_7.setThirdUserNickName(v3_34.getName());
                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_21);
                                                                                                    v1_7.setThirdFriendNickName(v13_21);
                                                                                                    v4_2.a = v9_2;
                                                                                                    v4_2.b = v12_7;
                                                                                                    v4_2.c = v15_7;
                                                                                                    v4_2.d = 0;
                                                                                                    v4_2.e = 0;
                                                                                                    v4_2.f = v7_0;
                                                                                                    v4_2.g = v2_9;
                                                                                                    v4_2.j = 10;
                                                                                                    if (v9_2.h0(v0_28, v12_7, v1_7, v4_2) != v6_0) {
                                                                                                        v13_15 = v7_0;
                                                                                                        v14_8 = v15_7;
                                                                                                        v7_12 = v2_9;
                                                                                                        v2_11 = v9_2;
                                                                                                        v15_0 = v12_7;
                                                                                                        v4_2.a = v2_11;
                                                                                                        v4_2.b = v15_0;
                                                                                                        v4_2.c = v14_8;
                                                                                                        v4_2.f = v13_15;
                                                                                                        v4_2.g = v7_12;
                                                                                                        v4_2.j = 11;
                                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_2) != v6_0) {
                                                                                                            v9_2 = v2_11;
                                                                                                            v12_2 = v4_2;
                                                                                                            v2_9 = v7_12;
                                                                                                            v7_0 = v13_15;
                                                                                                            v4_1 = v14_8;
                                                                                                        } else {
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                            v0_21.s();
                                                                                            v15_7 = v4_1;
                                                                                            v4_2 = v12_2;
                                                                                            v12_7 = v15_0;
                                                                                            v14_17 = v1_5;
                                                                                            v13_21 = v3_29;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (v2_9 != (v7_0 - 1)) {
                                                                                        v18_1 = v8_0;
                                                                                        v8_6 = 2;
                                                                                    } else {
                                                                                        com.yunke.util.j.a(v10_8.n(), "111");
                                                                                        if (com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g) {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if (v2_9 != (v7_0 - 1)) {
                                                                                    v17_0 = v3_0;
                                                                                } else {
                                                                                    if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g) {
                                                                                        Object v0_40 = v10_8.n();
                                                                                        String v4_6 = new StringBuilder();
                                                                                        v4_6.append("000");
                                                                                        v4_6.append(v2_9);
                                                                                        v4_6.append(v8_0);
                                                                                        v4_6.append(v7_0);
                                                                                        com.yunke.util.j.a(v0_40, v4_6.toString());
                                                                                        v17_0 = v3_0;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v2_9 != (v7_0 - 1)) {
                                                                            } else {
                                                                                if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g) {
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (v2_9 != (v7_0 - 1)) {
                                                                        } else {
                                                                            if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
                                                                            }
                                                                        }
                                                                    }
                                                                    v18_0 = v8_0;
                                                                    v13_3 = v9_2;
                                                                    v4_2 = v12_2;
                                                                    v2_1 = v15_0;
                                                                    v8_1 = 2;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "-----sendMaxMsg---");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                    }
                } else {
                }
            case 1:
                v16 = 0;
                v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v16 = 0;
                v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v16 = 0;
                v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v16 = 0;
                v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v16 = 0;
                v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v16 = 0;
                v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 7:
                v16 = 0;
                v2_9 = v4_2.g;
                v7_0 = v4_2.f;
                int v9_1 = ((com.yunke.rpa.uni.UiObject) v4_2.c);
                String v12_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                String v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v15_0 = v12_1;
                v12_2 = v4_2;
                v4_1 = v9_1;
                v9_2 = v13_1;
                break;
            case 8:
                v16 = 0;
                v2_9 = v4_2.g;
                v7_0 = v4_2.f;
                v9_5 = ((String) v4_2.e);
                v12_6 = ((kotlin.jvm.internal.Ref$IntRef) v4_2.d);
                v13_20 = ((com.yunke.rpa.uni.UiObject) v4_2.c);
                v14_16 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v15_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v18_1 = "---";
                v8_6 = 2;
                break;
            case 9:
                v16 = 0;
                v2_9 = v4_2.g;
                v7_0 = v4_2.f;
                v13_21 = ((String) v4_2.e);
                v14_17 = ((kotlin.jvm.internal.Ref$IntRef) v4_2.d);
                v15_7 = ((com.yunke.rpa.uni.UiObject) v4_2.c);
                v12_7 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v9_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v18_1 = "---";
                v8_6 = 2;
                break;
            case 10:
                v16 = 0;
                String v2_12 = v4_2.g;
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_13 = v4_2.f;
                String v13_17 = ((com.yunke.rpa.uni.UiObject) v4_2.c);
                StringBuilder v14_14 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                Object v15_5 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v7_12 = v2_12;
                v2_11 = v15_5;
                v15_0 = v14_14;
                v14_8 = v13_17;
                v13_15 = v7_13;
                v18_1 = "---";
                v8_6 = 2;
                break;
            case 11:
                v7_12 = v4_2.g;
                v13_15 = v4_2.f;
                v14_8 = ((com.yunke.rpa.uni.UiObject) v4_2.c);
                v15_0 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v16 = 0;
                v2_11 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v18_1 = "---";
                v8_6 = 2;
                break;
            case 12:
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_11 = ((com.yunke.repository.db.table.AppInstanceModel) v4_2.b);
                v13_3 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v17_0 = 1;
                v2_1 = v7_11;
                v18_0 = "---";
                v16 = 0;
                v8_1 = 2;
                v0_22 = 1000;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v6_0;
    }

    static synthetic Object U(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.T(p1, p2);
    }

    private final Object V(com.yunke.rpa.uni.UiObject p17, boolean p18, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a p19, kotlin.coroutines.Continuation p20)
    {
        StringBuilder v4_1;
        String v2_0 = p19;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$r)) {
            v4_1 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$r(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$r) p20);
            StringBuilder v5_35 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$r) p20).g;
            if ((v5_35 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$r) p20).g = (v5_35 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$r v8 = v4_1;
        try {
            StringBuilder v5_15;
            int v11_4;
            kotlin.NoWhenBranchMatchedException v0_10;
            kotlin.NoWhenBranchMatchedException v0_1;
            StringBuilder v5_21;
            Object v3_22;
            String v12;
            kotlin.NoWhenBranchMatchedException v0_7;
            Object v3_4;
            boolean v13_0;
            kotlin.NoWhenBranchMatchedException v0_4;
            Object v3_2 = v8.e;
            StringBuilder v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            long v6_0 = "失败";
            switch (v8.g) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    if (p18) {
                        Object v3_40 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v5_36 = p19.d();
                        boolean v13_2 = p19.b();
                        int v11_6 = new StringBuilder();
                        v12 = "开始处理";
                        v11_6.append("开始处理");
                        v11_6.append(v5_36);
                        v11_6.append("，类型代码: ");
                        v11_6.append(v13_2);
                        com.yunke.util.j.a(v3_40, v11_6.toString());
                        Object v3_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$WhenMappings.a[p19.ordinal()];
                        if (v3_1 == 1) {
                            v8.a = this;
                            v8.b = p19;
                            v8.g = 1;
                            v3_2 = this.x(p17, 1, v8);
                            if (v3_2 != v4_2) {
                                v0_1 = this;
                                StringBuilder v5_4 = ((Boolean) v3_2).booleanValue();
                                int v11_1 = com.yunke.helper.script.Script.a.n();
                                if (v5_4 != null) {
                                    v6_0 = "成功";
                                }
                                StringBuilder v5_6 = new StringBuilder();
                                v5_6.append("图片保存操作");
                                v5_6.append(v6_0);
                                com.yunke.util.j.a(v11_1, v5_6.toString());
                                v3_4 = ((Boolean) v3_2).booleanValue();
                                v5_15 = v0_1;
                                v0_4 = v3_4;
                                v8.a = v5_15;
                                v8.b = v2_0;
                                v8.d = v0_4;
                                v8.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v4_2) {
                                    Object v3_10 = v5_15;
                                    StringBuilder v5_18 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                    v8.a = v3_10;
                                    v8.b = v2_0;
                                    v8.d = v0_4;
                                    v8.g = 5;
                                    v11_4 = 1;
                                    v12 = "";
                                    StringBuilder v5_20 = com.yunke.rpa.uni.BySelector.m0(v5_18, 0, v8, 1, 0);
                                    if (v5_20 != v4_2) {
                                        v13_0 = v3_10;
                                        v3_2 = v5_20;
                                        if (((com.yunke.rpa.uni.UiObject) v3_2) != null) {
                                            v5_21 = v13_0;
                                            if (v0_4 != null) {
                                                kotlin.NoWhenBranchMatchedException v0_6 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$WhenMappings.a[v2_0.ordinal()];
                                                if (v0_6 == v11_4) {
                                                    v0_7 = com.yunke.util.WechatFileUtil$FileType.a;
                                                } else {
                                                    if (v0_6 == 2) {
                                                        v0_7 = com.yunke.util.WechatFileUtil$FileType.b;
                                                    } else {
                                                        if (v0_6 != 3) {
                                                            throw new kotlin.NoWhenBranchMatchedException();
                                                        } else {
                                                            v0_7 = com.yunke.util.WechatFileUtil$FileType.c;
                                                        }
                                                    }
                                                }
                                                v8.a = v5_21;
                                                v8.b = v2_0;
                                                v8.c = v0_7;
                                                v8.g = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v4_2) {
                                                    v8.a = v2_0;
                                                    v3_22 = 0;
                                                    v8.b = 0;
                                                    v8.c = 0;
                                                    v8.g = 8;
                                                    v0_10 = v5_21.S(v0_7, v8);
                                                    if (v0_10 != v4_2) {
                                                        kotlin.NoWhenBranchMatchedException v0_11 = ((kotlin.Pair) v0_10);
                                                        if (v0_11 == null) {
                                                            kotlin.NoWhenBranchMatchedException v0_13 = com.yunke.helper.script.Script.a.n();
                                                            Object v3_23 = v2_0.d();
                                                            StringBuilder v4_4 = new StringBuilder();
                                                            v4_4.append(v3_23);
                                                            v4_4.append("上传失败");
                                                            com.yunke.util.j.a(v0_13, v4_4.toString());
                                                            return new kotlin.Pair(v12, v2_0.e());
                                                        } else {
                                                            boolean v10_3;
                                                            StringBuilder v4_6 = ((String) v0_11.component1());
                                                            kotlin.NoWhenBranchMatchedException v0_18 = ((String) v0_11.component2());
                                                            if (v0_18 == null) {
                                                                v10_3 = v12;
                                                            } else {
                                                                boolean v13_1;
                                                                if (android.text.TextUtils.isEmpty(v0_18)) {
                                                                    v13_1 = v3_22;
                                                                } else {
                                                                    v13_1 = v0_18;
                                                                }
                                                                if (v13_1) {
                                                                    v10_3 = v13_1;
                                                                } else {
                                                                }
                                                            }
                                                            kotlin.NoWhenBranchMatchedException v0_20 = com.yunke.helper.script.Script.a.n();
                                                            Object v3_28 = v2_0.d();
                                                            StringBuilder v5_27 = new StringBuilder();
                                                            v5_27.append(v3_28);
                                                            v5_27.append("上传完成 - 文件类型: ");
                                                            v5_27.append(v4_6);
                                                            v5_27.append(", 路径: ");
                                                            v5_27.append(v10_3);
                                                            com.yunke.util.j.a(v0_20, v5_27.toString());
                                                            return new kotlin.Pair(v10_3, v2_0.e());
                                                        }
                                                    } else {
                                                        return v4_2;
                                                    }
                                                } else {
                                                    return v4_2;
                                                }
                                            } else {
                                                kotlin.NoWhenBranchMatchedException v0_24 = com.yunke.helper.script.Script.a.n();
                                                Object v3_33 = v2_0.d();
                                                StringBuilder v4_8 = new StringBuilder();
                                                v4_8.append(v3_33);
                                                v4_8.append("保存失败");
                                                com.yunke.util.j.a(v0_24, v4_8.toString());
                                                return new kotlin.Pair(v12, v2_0.e());
                                            }
                                        } else {
                                            StringBuilder v5_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("按住 说话").w0(v11_4);
                                            v8.a = v13_0;
                                            v8.b = v2_0;
                                            v8.d = v0_4;
                                            v8.g = 6;
                                            v3_2 = com.yunke.rpa.uni.BySelector.m0(v5_24, 0, v8, 1, 0);
                                            if (v3_2 != v4_2) {
                                                v5_21 = v13_0;
                                                if (((com.yunke.rpa.uni.UiObject) v3_2) != null) {
                                                } else {
                                                    kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.a.f());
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
                        } else {
                            if (v3_1 == 2) {
                                v8.a = this;
                                v8.b = p19;
                                v8.g = 2;
                                v3_2 = this.x(p17, 0, v8);
                                if (v3_2 != v4_2) {
                                    v0_1 = this;
                                    StringBuilder v5_11 = ((Boolean) v3_2).booleanValue();
                                    int v11_3 = com.yunke.helper.script.Script.a.n();
                                    if (v5_11 != null) {
                                        v6_0 = "成功";
                                    }
                                    StringBuilder v5_13 = new StringBuilder();
                                    v5_13.append("视频保存操作");
                                    v5_13.append(v6_0);
                                    com.yunke.util.j.a(v11_3, v5_13.toString());
                                    v3_4 = ((Boolean) v3_2).booleanValue();
                                } else {
                                    return v4_2;
                                }
                            } else {
                                if (v3_1 != 3) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                } else {
                                    v8.a = this;
                                    v8.b = p19;
                                    v8.g = 3;
                                    v3_2 = this.w(v8);
                                    if (v3_2 != v4_2) {
                                        v0_1 = this;
                                        v3_4 = ((Boolean) v3_2).booleanValue();
                                    } else {
                                        return v4_2;
                                    }
                                }
                            }
                        }
                    } else {
                        return new kotlin.Pair("", "");
                    }
                case 1:
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    v0_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    break;
                case 2:
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    v0_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    break;
                case 3:
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    v0_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    break;
                case 4:
                    v0_4 = v8.d;
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    break;
                case 5:
                    v0_4 = v8.d;
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    StringBuilder v5_33 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    v13_0 = v5_33;
                    v11_4 = 1;
                    v12 = "";
                    break;
                case 6:
                    v0_4 = v8.d;
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    v5_21 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    v11_4 = 1;
                    v12 = "";
                    break;
                case 7:
                    v0_7 = ((com.yunke.util.WechatFileUtil$FileType) v8.c);
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.b);
                    v5_21 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    v12 = "";
                    break;
                case 8:
                    v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) v8.a);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                    v0_10 = v3_2;
                    v12 = "";
                    v3_22 = 0;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (kotlin.NoWhenBranchMatchedException v0_27) {
            v12 = "";
        }
        Object v3_38 = com.yunke.helper.script.Script.a.n();
        StringBuilder v4_9 = v2_0.d();
        kotlin.NoWhenBranchMatchedException v0_29 = v0_27.getMessage();
        StringBuilder v5_29 = new StringBuilder();
        v5_29.append(v4_9);
        v5_29.append("处理异常: ");
        v5_29.append(v0_29);
        com.yunke.util.j.a(v3_38, v5_29.toString());
        return new kotlin.Pair(v12, v2_0.e());
    }

    private final void W(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.f) > 1000) {
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.f = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final void X()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final Object Y(com.yunke.rpa.uni.UiObject p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p2.C0());
    }

    private final Object Z(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$s)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$s(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$s) p8);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$s) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$s) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b.isEmpty()) || (com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b.size() < com.yunke.helper.autoTask.AiTaskAutoUtil.a.h0())) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                Boolean v8_8 = new java.util.ArrayList();
                v8_8.addAll(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v8_8, 0, 2, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(5000, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Boolean v8_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.E1("message_reply_qw");
        if (v8_13 != null) {
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.d = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_13);
    }

    public static final synthetic Object a(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B(p1, p2);
    }

    public static final synthetic Object d(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, String p1, int p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, int p4, kotlin.coroutines.Continuation p5)
    {
        return p0.E(p1, p2, p3, p4, p5);
    }

    public static synthetic Object e0(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 1;
        }
        return p0.d0(p1, p2, p3, p4);
    }

    public static final synthetic Object f(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    private final Object f0(String p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$u v0_2;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$u)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$u(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$u) p13);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$u) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$u) p13).e = (v1_2 - -2147483648);
            }
        }
        Boolean v12_1;
        String v11_26;
        String v11_1;
        Object v13_3 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_3);
                this.X();
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p11);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b.clear();
                v0_2.a = this;
                v0_2.b = p12;
                v0_2.e = 1;
                v13_3 = this.u(v0_2);
                if (v13_3 != v1_1) {
                    v11_26 = this;
                    if (!((Boolean) v13_3).booleanValue()) {
                        if (com.blankj.utilcode.util.h.R("com.tencent.wework")) {
                            Object v13_35 = kotlinx.coroutines.Dispatchers.getMain();
                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$v v2_7 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$v(p12, 0);
                            v0_2.a = v11_26;
                            v0_2.b = p12;
                            v0_2.e = 2;
                            if (kotlinx.coroutines.BuildersKt.withContext(v13_35, v2_7, v0_2) != v1_1) {
                                v12_1 = v11_26;
                                v11_1 = p12;
                                v0_2.a = v12_1;
                                v0_2.b = v11_1;
                                v0_2.e = 3;
                                v13_3 = v12_1.u(v0_2);
                                if (v13_3 != v1_1) {
                                    if (!((Boolean) v13_3).booleanValue()) {
                                        v0_2.a = v12_1;
                                        v0_2.b = v11_1;
                                        v0_2.e = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                                            v0_2.a = v12_1;
                                            v0_2.b = v11_1;
                                            v0_2.e = 5;
                                            v13_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.b0(v11_1, v0_2);
                                            if (v13_3 != v1_1) {
                                                if (((Boolean) v13_3).booleanValue()) {
                                                    v0_2.a = v12_1;
                                                    v0_2.b = v11_1;
                                                    v0_2.e = 6;
                                                    v13_3 = v12_1.u(v0_2);
                                                    if (v13_3 != v1_1) {
                                                        if (!((Boolean) v13_3).booleanValue()) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                            v0_2.a = v12_1;
                                                            v0_2.b = v11_1;
                                                            v0_2.e = 7;
                                                            v13_3 = v12_1.D(v0_2);
                                                            if (v13_3 != v1_1) {
                                                                Object v13_17 = ((com.yunke.repository.model.TiktokSendActionModel) v13_3);
                                                                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$v v2_4 = com.yunke.helper.script.Script.a.n();
                                                                int v6_3 = com.yunke.util.GsonUtils.a.d(v13_17);
                                                                StringBuilder v7_1 = new StringBuilder();
                                                                v7_1.append("---获取到的我的信息---");
                                                                v7_1.append(v6_3);
                                                                com.yunke.util.j.a(v2_4, v7_1.toString());
                                                                if (!android.text.TextUtils.isEmpty(v13_17.getName())) {
                                                                    v0_2.a = v12_1;
                                                                    v0_2.b = v11_1;
                                                                    v0_2.e = 8;
                                                                    if (v12_1.v(v0_2) != v1_1) {
                                                                        v0_2.a = v12_1;
                                                                        v0_2.b = v11_1;
                                                                        v0_2.e = 9;
                                                                        v13_3 = v12_1.u(v0_2);
                                                                        if (v13_3 != v1_1) {
                                                                            if (!((Boolean) v13_3).booleanValue()) {
                                                                                v0_2.a = v12_1;
                                                                                v0_2.b = v11_1;
                                                                                v0_2.e = 10;
                                                                                v13_3 = v12_1.C(v0_2);
                                                                                if (v13_3 != v1_1) {
                                                                                    Object v13_26 = ((com.yunke.rpa.uni.UiObject) v13_3);
                                                                                    if (v13_26 != null) {
                                                                                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_26.z0());
                                                                                    }
                                                                                    v0_2.a = 0;
                                                                                    v0_2.b = 0;
                                                                                    v0_2.e = 11;
                                                                                    if (v12_1.T(v11_1, v0_2) != v1_1) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装企业微信");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v11_26 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 2:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 3:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 4:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 5:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 6:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 7:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 8:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 9:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 10:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v13_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object g(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.I(p1, p2);
    }

    static synthetic Object g0(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.f0(p1, p2, p3);
    }

    public static final synthetic Object h(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K(p1, p2);
    }

    private final Object h0(int p21, com.yunke.repository.db.table.AppInstanceModel p22, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p23, kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$w)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$w(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$w) p24);
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_20 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$w) p24).h;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$w) p24).h = (v3_20 - -2147483648);
            }
        }
        String v6_0 = v2_1;
        Object v9_2;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_2;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_4;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_5;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_6;
        int v1_2;
        int v4_24;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_10;
        int v1_5;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_5;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_14;
        Object v5_12;
        int v10_4;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_16;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_16;
        int v24_1;
        int v10_6;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_0;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v13_0;
        int v10_7;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_2;
        int v1_15;
        int v1_1 = v6_0.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v15 = 1;
        switch (v6_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.a = this;
                v1_2 = p23;
                v6_0.b = p23;
                v3_0 = p21;
                v6_0.e = p21;
                v6_0.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                    v10_6 = this;
                    v7_1 = new kotlin.jvm.internal.Ref$IntRef();
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_13 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                    v6_0.a = v10_6;
                    v6_0.b = v1_2;
                    v6_0.c = v7_1;
                    v6_0.e = v3_0;
                    v6_0.h = 2;
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_14 = v8_13.l0(1000, v6_0);
                    if (v8_14 != v2_2) {
                        v8_1 = v1_2;
                        v1_1 = v8_14;
                        int v1_4;
                        int v1_3 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_3 == 0) {
                            v1_4 = v10_6;
                            v9_2 = 1000;
                        } else {
                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_6 = com.yunke.rpa.api.By.a;
                            v24_1 = 5;
                            if (com.yunke.rpa.uni.BySelector.G(v11_6.n(0, 0, com.blankj.utilcode.util.g1.d(), v1_3.l().top).m("TextView").w0(v15), 0, v15, 0) == null) {
                                v1_4 = v10_6;
                                v9_2 = 1000;
                            } else {
                                Object v9_15 = v11_6.X("com.tencent.wework:id/n8v").w0(1);
                                v6_0.a = v10_6;
                                v6_0.b = v8_1;
                                v6_0.c = v7_1;
                                v6_0.d = v1_3;
                                v6_0.e = v3_0;
                                v6_0.h = 3;
                                Object v9_16 = v9_15.l0(1000, v6_0);
                                if (v9_16 != v2_2) {
                                    v11_2 = v8_1;
                                    v13_0 = v10_6;
                                    v10_4 = v7_1;
                                    v7_6 = v1_3;
                                    v1_1 = v9_16;
                                    Object v9_17 = v3_0;
                                    v3_5 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    if (v3_5 == null) {
                                        v1_5 = v9_17;
                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v21_1 = v10_4;
                                        v9_2 = 1000;
                                        com.yunke.helper.accessibility.n.S0(((float) (v7_6.l().right - 5)), ((float) (v7_6.l().top - 5)));
                                        v8_5 = v21_1;
                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_7;
                                        int v4_8 = com.yunke.helper.script.Script.a.n();
                                        if (v3_5 == null) {
                                            v3_7 = 0;
                                        } else {
                                            v3_7 = 1;
                                        }
                                        Object v5_6 = new StringBuilder();
                                        v5_6.append("点击更多按钮");
                                        v5_6.append(v3_7);
                                        com.yunke.util.j.a(v4_8, v5_6.toString());
                                        v6_0.a = v13_0;
                                        v6_0.b = v11_2;
                                        v6_0.c = v8_5;
                                        v6_0.d = 0;
                                        v6_0.e = v1_5;
                                        v6_0.h = v24_1;
                                        if (kotlinx.coroutines.DelayKt.delay(v9_2, v6_0) != v2_2) {
                                            v3_0 = v1_5;
                                            v7_1 = v8_5;
                                            v8_1 = v11_2;
                                            int v1_10 = com.yunke.rpa.api.By.a.R0("查找聊天记录").w0(1);
                                            v6_0.a = v13_0;
                                            v6_0.b = v8_1;
                                            v6_0.c = v7_1;
                                            v6_0.e = v3_0;
                                            v6_0.h = 6;
                                            v1_1 = v1_10.l0(v9_2, v6_0);
                                            if (v1_1 != v2_2) {
                                                if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                                    int v1_38 = com.yunke.helper.script.Script.a;
                                                    com.yunke.util.j.a(v1_38.n(), v8_1.getThirdFriendNickName());
                                                    if (!android.text.TextUtils.isEmpty(v8_1.getThirdFriendNickName())) {
                                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_9 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e;
                                                        if ((v7_1.element == v11_9) || (v11_9 == null)) {
                                                            int v1_39 = v1_38.n();
                                                            Object v5_11 = v8_1.getThirdFriendNickName();
                                                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_10 = v7_1.element;
                                                            StringBuilder v12_2 = new StringBuilder();
                                                            v12_2.append("进入消息列表---historyModel.thirdFriendNickName---");
                                                            v12_2.append(v5_11);
                                                            v12_2.append("---");
                                                            v12_2.append(v11_10);
                                                            com.yunke.util.j.a(v1_39, v12_2.toString());
                                                            int v1_40 = v7_1.element;
                                                            if (v1_40 != 0) {
                                                                int v1_41;
                                                                if (v1_40 != 1) {
                                                                    v1_41 = 2;
                                                                } else {
                                                                    v1_41 = 1;
                                                                }
                                                                v8_1.setDialogType(v1_41);
                                                                v6_0.a = v13_0;
                                                                v6_0.b = v8_1;
                                                                v6_0.c = v7_1;
                                                                v6_0.e = v3_0;
                                                                v6_0.h = 12;
                                                                if (kotlinx.coroutines.DelayKt.delay(v9_2, v6_0) != v2_2) {
                                                                    v5_12 = v3_0;
                                                                    v3_16 = v13_0;
                                                                    v8_1.setType("message_reply_qw");
                                                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_20 = v7_1.element;
                                                                    v6_0.a = v3_16;
                                                                    v6_0.b = v8_1;
                                                                    v6_0.c = 0;
                                                                    v6_0.h = 13;
                                                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_17 = v6_0;
                                                                    String v6_1 = v8_1;
                                                                    v1_1 = v3_16.E("", v5_12, v6_1, v7_20, v8_17);
                                                                    v7_16 = v8_17;
                                                                    if (v1_1 != v2_2) {
                                                                        v4_24 = v3_16;
                                                                        v3_14 = v6_1;
                                                                        ((Boolean) v1_1).getClass();
                                                                        int v1_47 = com.yunke.helper.script.Script.a;
                                                                        Object v5_13 = v1_47.n();
                                                                        String v6_3 = v3_14.getUnreads().size();
                                                                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_19 = new StringBuilder();
                                                                        v8_19.append("--historyModel.unreads.size--");
                                                                        v8_19.append(v6_3);
                                                                        com.yunke.util.j.a(v5_13, v8_19.toString());
                                                                        if (v3_14.getUnreads().size() > 0) {
                                                                            Object v5_17 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                            String v6_5 = v3_14.getThirdFriendNickName();
                                                                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_21 = new StringBuilder();
                                                                            v8_21.append(v6_5);
                                                                            v8_21.append("获取消息完成");
                                                                            v5_17.f(v8_21.toString());
                                                                            Object v5_18 = v1_47.n();
                                                                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_23 = v3_14.getThirdFriendNickName();
                                                                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_13 = new StringBuilder();
                                                                            v11_13.append(v8_23);
                                                                            v11_13.append("获取消息完成");
                                                                            com.yunke.util.j.a(v5_18, v11_13.toString());
                                                                            v4_24 = v4_24.t(v3_14);
                                                                            int v1_48 = v1_47.n();
                                                                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_17 = com.yunke.util.GsonUtils.a.d(v3_14);
                                                                            Object v5_21 = new StringBuilder();
                                                                            v5_21.append("获取内容实体---");
                                                                            v5_21.append(v3_17);
                                                                            com.yunke.util.j.a(v1_48, v5_21.toString());
                                                                        }
                                                                        v3_10 = v4_24;
                                                                        com.yunke.rpa.api.By.a.f();
                                                                        v7_16.a = v3_10;
                                                                        v7_16.b = 0;
                                                                        v7_16.c = 0;
                                                                        v7_16.h = 14;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v7_16) != v2_2) {
                                                                            v7_16.a = v3_10;
                                                                            v7_16.h = 15;
                                                                            v10_7 = v9_2;
                                                                            v1_1 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v7_16, 2, 0);
                                                                            v6_0 = v7_16;
                                                                            if (v1_1 != v2_2) {
                                                                                if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                                                                                } else {
                                                                                    com.yunke.rpa.api.By.a.f();
                                                                                    v6_0.a = 0;
                                                                                    v6_0.h = 16;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(v10_7, v6_0) != v2_2) {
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
                                                                }
                                                            }
                                                        }
                                                    }
                                                    v7_16 = v6_0;
                                                    v3_10 = v13_0;
                                                } else {
                                                    int v1_14 = com.yunke.rpa.api.By.a.R0("查看全部群成员").w0(1);
                                                    v6_0.a = v13_0;
                                                    v6_0.b = v8_1;
                                                    v6_0.c = v7_1;
                                                    v6_0.e = v3_0;
                                                    v6_0.h = 7;
                                                    v1_1 = v1_14.l0(500, v6_0);
                                                    if (v1_1 != v2_2) {
                                                        v1_15 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                        if (v1_15 != 0) {
                                                            if (v1_15 != 0) {
                                                                if (v1_15 != 0) {
                                                                    if (v1_15 == 0) {
                                                                        int v1_28 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(1000);
                                                                        if (v1_28 != 0) {
                                                                            int v1_29;
                                                                            if (v1_28.size() != 1) {
                                                                                if (v1_28.size() <= 1) {
                                                                                    v1_29 = 0;
                                                                                } else {
                                                                                    v1_29 = ((com.yunke.rpa.uni.UiObject) v1_28.get(1));
                                                                                }
                                                                            } else {
                                                                                v1_29 = ((com.yunke.rpa.uni.UiObject) v1_28.get(0));
                                                                            }
                                                                            if (v1_29 != 0) {
                                                                                int v1_33;
                                                                                if (v1_29.p() > 2) {
                                                                                    v1_33 = 2;
                                                                                } else {
                                                                                    v1_33 = 1;
                                                                                }
                                                                                v7_1.element = v1_33;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v7_1.element = 2;
                                                                    }
                                                                    com.yunke.rpa.api.By.a.f();
                                                                    v6_0.a = v13_0;
                                                                    v6_0.b = v8_1;
                                                                    v6_0.c = v7_1;
                                                                    v6_0.e = v3_0;
                                                                    v6_0.h = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v9_2, v6_0) != v2_2) {
                                                                    }
                                                                } else {
                                                                    int v1_24 = com.yunke.rpa.api.By.a.R0("群二维码").w0(1);
                                                                    v6_0.a = v13_0;
                                                                    v6_0.b = v8_1;
                                                                    v6_0.c = v7_1;
                                                                    v6_0.e = v3_0;
                                                                    v6_0.h = 10;
                                                                    v1_1 = v1_24.l0(500, v6_0);
                                                                    if (v1_1 != v2_2) {
                                                                        v1_15 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    }
                                                                }
                                                            } else {
                                                                int v1_21 = com.yunke.rpa.api.By.a.R0("群聊名称").w0(1);
                                                                v6_0.a = v13_0;
                                                                v6_0.b = v8_1;
                                                                v6_0.c = v7_1;
                                                                v6_0.e = v3_0;
                                                                v6_0.h = 9;
                                                                v1_1 = v1_21.l0(500, v6_0);
                                                                if (v1_1 != v2_2) {
                                                                    v1_15 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                }
                                                            }
                                                        } else {
                                                            int v1_18 = com.yunke.rpa.api.By.a.R0("群公告").w0(1);
                                                            v6_0.a = v13_0;
                                                            v6_0.b = v8_1;
                                                            v6_0.c = v7_1;
                                                            v6_0.e = v3_0;
                                                            v6_0.h = 8;
                                                            v1_1 = v1_18.l0(500, v6_0);
                                                            if (v1_1 != v2_2) {
                                                                v1_15 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        v6_0.a = v13_0;
                                        v6_0.b = v11_2;
                                        v6_0.c = v10_4;
                                        v6_0.d = v3_5;
                                        v6_0.e = v9_17;
                                        v6_0.h = 4;
                                        v9_2 = 1000;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6_0, 3, 0) != v2_2) {
                                            v8_5 = v10_4;
                                            v7_4 = v3_5;
                                            v3_2 = v9_17;
                                            v1_5 = v3_2;
                                            v3_5 = v7_4;
                                        }
                                    }
                                }
                            }
                        }
                        v13_0 = v1_4;
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_0 = v6_0.e;
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_10 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v7_9;
                v10_6 = v8_10;
                break;
            case 2:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                v10_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_0 = v6_0.e;
                v7_6 = ((com.yunke.rpa.uni.UiObject) v6_0.d);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v8_7 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                int v10_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_4 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v11_4;
                v24_1 = 5;
                v11_2 = v10_3;
                v10_4 = v8_7;
                break;
            case 4:
                v3_2 = v6_0.e;
                v7_4 = ((com.yunke.rpa.uni.UiObject) v6_0.d);
                v8_5 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                int v10_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v11_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v11_1;
                v24_1 = 5;
                v11_2 = v10_1;
                v9_2 = 1000;
                break;
            case 5:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_6;
                v9_2 = 1000;
                break;
            case 6:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_4 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_4;
                v9_2 = 1000;
                break;
            case 7:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_1;
                v9_2 = 1000;
                break;
            case 8:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_28 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_28;
                v9_2 = 1000;
                break;
            case 9:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_26 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_26;
                v9_2 = 1000;
                break;
            case 10:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_24 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_24;
                v9_2 = 1000;
                break;
            case 11:
                v3_0 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_22 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v9_22;
                v9_2 = 1000;
                break;
            case 12:
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v3_15 = v6_0.e;
                v7_1 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                Object v9_19 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_12 = v3_15;
                v3_16 = v9_19;
                v9_2 = 1000;
                break;
            case 13:
                v3_14 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6_0.b);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v7_18 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_2 = 1000;
                v4_24 = v7_18;
                v7_16 = v6_0;
                break;
            case 14:
                v3_10 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_2 = 1000;
                v7_16 = v6_0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_7 = 1000;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object i(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.M(p1, p2);
    }

    static synthetic Object i0(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.h0(p1, p2, p3, p4);
    }

    public static final synthetic Object j(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.N(p1, p2);
    }

    private final Object j0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$x)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$x(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$x) p12);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$x) p12).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$x) p12).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$x v4 = v0_3;
        Boolean v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
            Boolean v12_9 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("消息").w0(1);
            v4.c = 1;
            v12_1 = v12_9.l0(1000, v4);
            if (v12_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_7 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object k(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.R(p1, p2);
    }

    public static final synthetic Object l(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.T(p1, p2);
    }

    public static final synthetic Object m(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.rpa.uni.UiObject p1, boolean p2, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a p3, kotlin.coroutines.Continuation p4)
    {
        return p0.V(p1, p2, p3, p4);
    }

    public static final synthetic void n(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, String p1)
    {
        p0.W(p1);
        return;
    }

    public static final synthetic Object o(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Y(p1, p2);
    }

    public static final synthetic Object p(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z(p1);
    }

    public static final synthetic Object q(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.f0(p1, p2, p3);
    }

    public static final synthetic Object r(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.h0(p1, p2, p3, p4);
    }

    public static final synthetic Object s(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    private final void t(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4)
    {
        java.util.List v0_0 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next()).getThirdFriendNickName(), p4.getThirdFriendNickName())) {
                    return;
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b.add(p4);
        return;
    }

    private final Object u(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.j;
            if (v1_1 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.j = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object z(kotlin.coroutines.Continuation p14)
    {
        Boolean v0_6;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$e)) {
            v0_6 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$e(this, p14);
        } else {
            v0_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$e) p14);
            int v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$e) p14).f;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$e) p14).f = (v1_5 - -2147483648);
            }
        }
        int v1_6;
        Boolean v0_1;
        int v1_2;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$e v5 = v0_6;
        Boolean v14_4 = v5.d;
        Boolean v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_3 = v5.f;
        if (v1_3 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_4);
            v5.f = 1;
            v14_4 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v5, 2, 0);
            if (v14_4 != v0_4) {
                Boolean v14_9 = ((com.yunke.rpa.uni.UiObject) v14_4);
                if (v14_9 == null) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "-----clickWxHome---false");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    v1_6 = v14_9.u0();
                    if (v1_6 != 0) {
                        Boolean v14_18 = com.yunke.rpa.api.By.a.n(v1_6.l().left, v1_6.l().top, v1_6.l().right, v14_9.l().top).m("android.widget.TextView").w0(1);
                        v5.a = v1_6;
                        v5.f = 2;
                        v14_4 = v14_18.l0(1000, v5);
                        if (v14_4 != v0_4) {
                            Boolean v14_20 = ((com.yunke.rpa.uni.UiObject) v14_4);
                            if (v14_20 == null) {
                                Boolean v14_21 = com.yunke.rpa.api.By.a;
                                v14_21.v(v1_6.unwrap());
                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_21.v(v1_6.unwrap()));
                            } else {
                                int v2_0 = (v14_20.l().left + ((v14_20.l().right - v14_20.l().left) / 2));
                                Boolean v14_3 = (v14_20.l().top + ((v14_20.l().bottom - v14_20.l().top) / 2));
                                com.yunke.helper.accessibility.n.T0(((float) v2_0), ((float) v14_3), 30);
                                v5.a = v1_6;
                                v5.b = v2_0;
                                v5.c = v14_3;
                                v5.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(200, v5) != v0_4) {
                                    v0_1 = v14_3;
                                    v1_2 = v2_0;
                                    com.yunke.helper.accessibility.n.T0(((float) v1_2), ((float) v0_1), 30);
                                } else {
                                    return v0_4;
                                }
                            }
                        }
                    } else {
                        Boolean v0_8 = com.yunke.rpa.api.By.a;
                        v0_8.v(v14_9.unwrap());
                        v0_8.v(v14_9.unwrap());
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_4);
            } else {
                if (v1_3 == 2) {
                    v1_6 = ((com.yunke.rpa.uni.UiObject) v5.a);
                    kotlin.ResultKt.throwOnFailure(v14_4);
                } else {
                    if (v1_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_1 = v5.c;
                        v1_2 = v5.b;
                        kotlin.ResultKt.throwOnFailure(v14_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object D(kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$g)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$g(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$g) p25);
            String v3_56 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$g) p25).g;
            if ((v3_56 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$g) p25).g = (v3_56 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$g v6 = v2_1;
        String v3_27;
        Object v4_20;
        String v3_46;
        String v3_47;
        int v9_6;
        long v5_17;
        String v3_31;
        int v25_1;
        long v5_21;
        String v3_17;
        long v15;
        String v10_0;
        String v3_2;
        Object v4_32;
        int v8_15;
        String v3_41;
        String v3_5;
        Object v4_35;
        Object v4_0;
        String v1_1;
        int v9_2;
        String v1_4 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v10_1 = "";
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                v6.a = this;
                v6.g = 1;
                v1_1 = 1;
                int v7_0 = v6;
                v15 = 0;
                v25_1 = 0;
                v3_5 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "我", 0, v7_0, 2, 0);
                v6 = v7_0;
                if (v3_5 != v2_2) {
                    v4_0 = this;
                    String v3_9 = ((com.yunke.rpa.uni.UiObject) v3_5);
                    if (v3_9 != null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---getMineContent--222");
                        v6.a = v15;
                        v6.g = 10;
                        if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6, 3, 0) != v2_2) {
                            v6.g = 11;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                String v3_16 = com.yunke.rpa.api.By.a.q("TextView").n0("对外名片");
                                v6.g = 12;
                                v3_17 = com.yunke.rpa.uni.BySelector.m0(v3_16, 0, v6, 1, 0);
                                if (v3_17 != v2_2) {
                                    String v3_18 = ((com.yunke.rpa.uni.UiObject) v3_17);
                                    if (v3_18 == null) {
                                        v6.a = v15;
                                        v6.g = 16;
                                        int v7_9 = v6;
                                        v1_4 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v7_9, 2, 0);
                                        v6 = v7_9;
                                        if (v1_4 != v2_2) {
                                            String v3_34 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                            if (v3_34 == null) {
                                                v6.g = 18;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                    String v1_30 = com.yunke.helper.script.Script.a.n();
                                                    long v5_25 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                    if (v5_25 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                        v5_25 = v15;
                                                    }
                                                    com.yunke.util.j.a(v1_30, com.yunke.util.GsonUtils.a.d(v5_25));
                                                    String v1_31 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                    if (v1_31 != null) {
                                                        return v1_31;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                        return v15;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v6.g = 17;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_34, 0, 0, v6, 3, 0) != v2_2) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---getMineContent--333");
                                        v9_2 = v3_18.l();
                                        String v3_22 = com.yunke.rpa.api.By.a.q("ImageView").h((com.blankj.utilcode.util.g1.i() / 2), v25_1, com.blankj.utilcode.util.g1.i(), v9_2.top).w0(v1_1);
                                        v6.a = v9_2;
                                        v6.g = 13;
                                        v1_4 = com.yunke.rpa.uni.BySelector.m0(v3_22, 0, v6, 1, 0);
                                        if (v1_4 != v2_2) {
                                            String v1_6 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                            if (v1_6 == null) {
                                            } else {
                                                String v1_7 = v1_6.l();
                                                String v3_25 = com.yunke.rpa.api.By.a.q("TextView").h(0, (v1_7.top - 100), v1_7.left, v1_7.centerX());
                                                v6.a = v9_2;
                                                v6.b = v1_7;
                                                v6.g = 14;
                                                String v3_26 = com.yunke.rpa.uni.BySelector.m0(v3_25, 0, v6, 1, 0);
                                                if (v3_26 != v2_2) {
                                                    v3_27 = v1_7;
                                                    v1_4 = v3_26;
                                                    v4_20 = v9_2;
                                                    String v1_9;
                                                    String v1_8 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                    if (v1_8 == null) {
                                                        v1_9 = "";
                                                    } else {
                                                        v1_9 = String.valueOf(v1_8.getText());
                                                    }
                                                    String v3_29 = com.yunke.rpa.api.By.a.q("TextView").h(0, v3_27.bottom, v3_27.left, v4_20.top);
                                                    v6.a = v1_9;
                                                    v6.b = v15;
                                                    v6.g = 15;
                                                    String v3_30 = com.yunke.rpa.uni.BySelector.m0(v3_29, 0, v6, 1, 0);
                                                    if (v3_30 != v2_2) {
                                                        v3_31 = v1_9;
                                                        v1_4 = v3_30;
                                                        String v1_11 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                        if (v1_11 != null) {
                                                            v10_1 = String.valueOf(v1_11.getText());
                                                        }
                                                        if ((android.text.TextUtils.isEmpty(v3_31)) || (android.text.TextUtils.isEmpty(v10_1))) {
                                                        } else {
                                                            long v5_10 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                            if (v5_10 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                v5_10 = v15;
                                                            }
                                                            v5_10.setName(v10_1);
                                                            long v5_11 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                            if (v5_11 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                v5_11 = v15;
                                                            }
                                                            v5_11.setEnterprise(v3_31);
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
                        } else {
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---getMineContent--111");
                        v6.a = v4_0;
                        v6.g = 2;
                        int v7_11 = v6;
                        v10_0 = v4_0;
                        v3_2 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v7_11, 2, 0);
                        v6 = v7_11;
                        if (v3_2 != v2_2) {
                            String v3_39 = ((com.yunke.rpa.uni.UiObject) v3_2);
                            if (v3_39 == null) {
                                v5_17 = v15;
                                if (v5_17 != 0) {
                                    v6.a = v10_0;
                                    v6.g = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                        v3_46 = v10_0;
                                        Object v4_31 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v1_1);
                                        v6.a = v3_46;
                                        v6.g = 5;
                                        v4_32 = v4_31.l0(2000, v6);
                                        if (v4_32 != v2_2) {
                                            Object v4_33 = ((com.yunke.rpa.uni.UiObject) v4_32);
                                            if (v4_33 == null) {
                                                v5_21 = v15;
                                                if (v5_21 != 0) {
                                                    v6.a = v3_46;
                                                    v6.b = v15;
                                                    v6.g = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                        String v1_18 = com.yunke.rpa.api.By.a.R0("高级功能").w0(v1_1);
                                                        v6.a = v3_46;
                                                        v6.g = 8;
                                                        v1_4 = v1_18.l0(5000, v6);
                                                        if (v1_4 != v2_2) {
                                                            if (((com.yunke.rpa.uni.UiObject) v1_4) != null) {
                                                                v6.a = v15;
                                                                v6.g = 9;
                                                                v1_4 = com.yunke.helper.script.util.WeworkScriptUtil.a.D(v6);
                                                                if (v1_4 != v2_2) {
                                                                    String v1_21 = ((kotlin.Pair) v1_4);
                                                                    if (v1_21 != null) {
                                                                        String v3_53 = ((com.yunke.rpa.uni.UiObject) v1_21.component1());
                                                                        String v1_23 = ((com.yunke.rpa.uni.UiObject) v1_21.component2());
                                                                        if (v1_23 != null) {
                                                                            long v5_23 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                                            if (v5_23 == 0) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                v5_23 = v15;
                                                                            }
                                                                            v5_23.setId(v1_23.Q0());
                                                                            long v5_24 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                                            if (v5_24 == 0) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                v5_24 = v15;
                                                                            }
                                                                            v5_24.setName(v3_53.Q0());
                                                                        } else {
                                                                            String v1_32 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                                            if (v1_32 != null) {
                                                                                return v1_32;
                                                                            } else {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                return v15;
                                                                            }
                                                                        }
                                                                    }
                                                                    com.yunke.rpa.api.By.a.f();
                                                                } else {
                                                                }
                                                            } else {
                                                                String v1_33 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                                if (v1_33 != null) {
                                                                    return v1_33;
                                                                } else {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                    return v15;
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    String v1_34 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                                    if (v1_34 != null) {
                                                        return v1_34;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                        return v15;
                                                    }
                                                }
                                            } else {
                                                v9_6 = v3_46;
                                                v8_15 = v4_33;
                                                v3_47 = v25_1;
                                                v4_35 = v1_1;
                                                if (v3_47 >= v4_35) {
                                                    v5_21 = kotlin.Unit.INSTANCE;
                                                    v3_46 = v9_6;
                                                } else {
                                                    com.yunke.helper.accessibility.n.w1(v8_15, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v25_1), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1));
                                                    v6.a = v9_6;
                                                    v6.b = v8_15;
                                                    v6.c = v4_35;
                                                    v6.d = v3_47;
                                                    v6.g = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                                                        v3_47 += v1_1;
                                                    } else {
                                                    }
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    String v1_35 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.c;
                                    if (v1_35 != null) {
                                        return v1_35;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                        return v15;
                                    }
                                }
                            } else {
                                v6.a = v10_0;
                                v6.g = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v3_39, 0, 0, v6, 3, 0) != v2_2) {
                                    v3_41 = v10_0;
                                    v5_17 = kotlin.Unit.INSTANCE;
                                    v10_0 = v3_41;
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                String v3_4 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_5 = v1_4;
                v1_1 = 1;
                v4_0 = v3_4;
                v15 = 0;
                v25_1 = 0;
                break;
            case 2:
                String v3_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10_0 = v3_1;
                v15 = 0;
                v25_1 = 0;
                v3_2 = v1_4;
                v1_1 = 1;
                break;
            case 3:
                v3_41 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = 1;
                v15 = 0;
                v25_1 = 0;
                break;
            case 4:
                v3_46 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = 1;
                v15 = 0;
                v25_1 = 0;
                break;
            case 5:
                v3_46 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_32 = v1_4;
                v1_1 = 1;
                v15 = 0;
                v25_1 = 0;
                break;
            case 6:
                v3_47 = v6.d;
                int v7_15 = v6.c;
                v8_15 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v9_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = 1;
                v15 = 0;
                v4_35 = v7_15;
                v25_1 = 0;
                break;
            case 7:
                v3_46 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = 1;
                v15 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = 1;
                v15 = 0;
                v25_1 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = 1;
                v15 = 0;
                v25_1 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_17 = v1_4;
                v1_1 = 1;
                v15 = 0;
                v25_1 = 0;
                break;
            case 13:
                String v3_54 = ((android.graphics.Rect) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v9_2 = v3_54;
                v15 = 0;
                break;
            case 14:
                v3_27 = ((android.graphics.Rect) v6.b);
                v4_20 = ((android.graphics.Rect) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            case 15:
                v3_31 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final boolean J()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g;
    }

    public final int L()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e;
    }

    public final boolean Q()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.d;
    }

    public final Object S(com.yunke.util.WechatFileUtil$FileType p12, kotlin.coroutines.Continuation p13)
    {
        retrofit2.Response v0_6;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$k)) {
            v0_6 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$k(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$k) p13);
            String v1_8 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$k) p13).f;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$k) p13).f = (v1_8 - -2147483648);
            }
        }
        retrofit2.Response v0_7;
        kotlin.Pair v13_10;
        Object v12_5;
        StringBuilder v2_6;
        kotlin.Pair v13_1 = v0_6.d;
        String v1_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_4 = v0_6.f;
        String v5 = "";
        String v6 = 0;
        if (v2_4 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v13_10 = new kotlin.jvm.internal.Ref$ObjectRef();
            v13_10.element = "";
            v2_6 = new kotlin.jvm.internal.Ref$ObjectRef();
            v2_6.element = "";
            v0_6.a = p12;
            v0_6.b = v13_10;
            v0_6.c = v2_6;
            v0_6.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(2500, v0_6) != v1_6) {
                okhttp3.MultipartBody$Part$Companion v4_5 = kotlinx.coroutines.Dispatchers.getMain();
                String v7_3 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$l(p12, v13_10, v2_6, 0);
                v0_6.a = v13_10;
                v0_6.b = v2_6;
                v0_6.c = 0;
                v0_6.f = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v4_5, v7_3, v0_6) != v1_6) {
                    v0_7 = v13_10;
                    v12_5 = v2_6;
                } else {
                    return v1_6;
                }
            }
        } else {
            if (v2_4 == 1) {
                Object v12_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_6.c);
                StringBuilder v2_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_6.b);
                okhttp3.MultipartBody$Part$Companion v4_4 = ((com.yunke.util.WechatFileUtil$FileType) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v13_10 = v2_8;
                v2_6 = v12_3;
                p12 = v4_4;
            } else {
                if (v2_4 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v12_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_6.b);
                    v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_6.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        kotlin.Pair v13_12 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v13_12.n(), "结束");
        String v1_10 = v13_12.n();
        StringBuilder v2_11 = v0_7.element;
        String v3_6 = new StringBuilder();
        v3_6.append("上传内容");
        v3_6.append(v2_11);
        com.yunke.util.j.a(v1_10, v3_6.toString());
        if (!android.text.TextUtils.isEmpty(((CharSequence) v0_7.element))) {
            String v1_15 = new java.io.File(((String) v0_7.element));
            retrofit2.Response v0_4 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v1_15.getName(), okhttp3.RequestBody.Companion.create(v1_15, okhttp3.MediaType.Companion.parse("*/*")))).execute();
            kotlin.Pair v13_2 = v13_12.n();
            String v1_4 = com.blankj.utilcode.util.k0.v(v0_4.body());
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("uploadAvatar ");
            v2_3.append(v1_4);
            v2_3.append(" ");
            com.yunke.util.j.a(v13_2, v2_3.toString());
            kotlin.Pair v13_4 = ((com.yunke.entity.YunkeDataEntity) v0_4.body());
            if (v13_4 != null) {
                kotlin.Pair v13_6 = ((com.yunke.common.net.entity.FileEntity) v13_4.getData());
                if (v13_6 != null) {
                    v6 = v13_6.getFilePath();
                }
            }
            if (v6 != null) {
                v5 = v6;
            }
            return new kotlin.Pair(v12_5.element, v5);
        } else {
            return 0;
        }
    }

    public final void a0(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g = p1;
        return;
    }

    public final void b0(int p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e = p1;
        return;
    }

    public final void c0(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.d = p1;
        return;
    }

    public final Object d0(String p9, com.yunke.repository.db.table.AppInstanceModel p10, int p11, kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$t)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$t(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$t) p12);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$t) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$t) p12).d = (v1_2 - -2147483648);
            }
        }
        boolean v12_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.d = 0;
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e = p11;
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.h = 1;
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.g = 0;
            boolean v11_2 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.i();
            if ((v11_2) && (!android.text.TextUtils.isEmpty(v11_2.getMsgType()))) {
                if ((!kotlin.text.StringsKt.contains$default(v11_2.getMsgType(), "1", 0, 2, 0)) || (!kotlin.text.StringsKt.contains$default(v11_2.getMsgType(), "2", 0, 2, 0))) {
                    if (!kotlin.text.StringsKt.contains$default(v11_2.getMsgType(), "1", 0, 2, 0)) {
                        if (kotlin.text.StringsKt.contains$default(v11_2.getMsgType(), "2", 0, 2, 0)) {
                            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e = 2;
                        }
                    } else {
                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e = 1;
                    }
                } else {
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e = 0;
                }
            }
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WE_WORK_GET_MSG");
            v0_2.a = p10;
            v0_2.d = 1;
            v12_1 = this.f0(p9, p10, v0_2);
            if (v12_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            }
        }
        String v9_4 = ((Boolean) v12_1).booleanValue();
        if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b.isEmpty()) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.b, 0, 2, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.d, "qw", p10);
        if (v9_4 == null) {
            return "失败";
        } else {
            return "";
        }
    }

    public final Object v(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$b)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$b(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$b) p18);
            Object v3_18 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$b) p18).d;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$b) p18).d = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$b v6 = v2_1;
        Object v3_17;
        int v14;
        Boolean v1_3;
        String v13_2;
        Boolean v1_7 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v10 = "群聊";
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v6.a = this;
                v6.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                    v3_17 = this;
                    v6.a = 0;
                    v6.d = 2;
                    v1_7 = v3_17.C(v6);
                    if (v1_7 != v2_2) {
                        Boolean v1_30 = ((com.yunke.rpa.uni.UiObject) v1_7);
                        if (v1_30 != null) {
                            if (v1_30.p() <= 0) {
                                v14 = 0;
                            } else {
                                Boolean v1_31 = v1_30.o(0);
                                if (v1_31 != null) {
                                    Object v3_20 = com.yunke.rpa.api.By.a;
                                    com.yunke.rpa.uni.UiObject v8_0 = v1_31.N(v3_20.q("android.widget.TextView").n0("全部"));
                                    if ((v8_0 == null) || (com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e != 0)) {
                                        if (v8_0 == null) {
                                            v8_0 = v1_31.N(v3_20.q("android.widget.TextView").n0("单聊"));
                                            if ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e == 1) && (v8_0 != null)) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        }
                                        if (v8_0 == null) {
                                            v8_0 = v1_31.N(v3_20.q("android.widget.TextView").n0("群聊"));
                                            if ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e == 2) && (v8_0 != null)) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        }
                                        if (v8_0 == null) {
                                            if (v1_31.getChildCount() == 3) {
                                                v8_0 = v1_31.o(0);
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到单聊or群聊按钮");
                                            }
                                            if (v8_0 == null) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到单聊or群聊按钮");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        }
                                        v6.d = 3;
                                        v1_3 = "android.widget.TextView";
                                        v13_2 = 1;
                                        v14 = 0;
                                        if (com.yunke.rpa.uni.UiObject.B(v8_0, 0, 0, v6, 3, 0) != v2_2) {
                                            v6.d = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                Object v3_8 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.e;
                                                if (v3_8 != 2) {
                                                    if (v3_8 != v13_2) {
                                                        v10 = "全部";
                                                    } else {
                                                        v10 = "单聊";
                                                    }
                                                }
                                                Boolean v1_6 = com.yunke.rpa.api.By.a.q(v1_3).n0(v10).w0(v13_2);
                                                v6.d = 5;
                                                v1_7 = v1_6.l0(1000, v6);
                                                if (v1_7 != v2_2) {
                                                    Object v3_13 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                    if (v3_13 == null) {
                                                    } else {
                                                        v6.d = 6;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_13, 0, 0, v6, 3, 0) != v2_2) {
                                                            v6.d = 7;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到切换按钮");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_2);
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
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_17 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v1_3 = "android.widget.TextView";
                v14 = 0;
                v13_2 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v1_3 = "android.widget.TextView";
                v14 = 0;
                v13_2 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 0;
                v13_2 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_2 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_2 = 1;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到切换按钮");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_2);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到单聊or群聊按钮");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14);
    }

    public final Object w(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object x(com.yunke.rpa.uni.UiObject p12, boolean p13, kotlin.coroutines.Continuation p14)
    {
        String v13_6;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$c)) {
            v13_6 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$c(this, p14);
        } else {
            v13_6 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$c) p14);
            Object v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$c) p14).c;
            if ((v0_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$c) p14).c = (v0_3 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$c v3 = v13_6;
        String v13_12;
        String v13_3 = v3.a;
        Object v14_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_3);
                v3.c = 1;
                if (com.yunke.rpa.uni.UiObject.B(p12, 0, 0, v3, 3, 0) != v14_1) {
                    v3.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2500, v3) != v14_1) {
                        Object v12_20 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
                        v3.c = 3;
                        v13_3 = v12_20.l0(1000, v3);
                        if (v13_3 != v14_1) {
                            String v13_9 = ((com.yunke.rpa.uni.UiObject) v13_3);
                            if (v13_9 != null) {
                                com.yunke.helper.accessibility.n.b1(v13_9, 1500);
                                v3.c = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v3) != v14_1) {
                                    Object v12_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("保存图片").w0(1);
                                    v3.c = 5;
                                    v13_3 = v12_26.l0(1000, v3);
                                    if (v13_3 != v14_1) {
                                        v13_12 = ((com.yunke.rpa.uni.UiObject) v13_3);
                                        if (v13_12 != null) {
                                            Object v0_5 = v13_12;
                                            if (v0_5 != null) {
                                                v3.c = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v0_5, 0, 0, v3, 3, 0) != v14_1) {
                                                    v3.c = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3) != v14_1) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击保存");
                                                        com.yunke.rpa.api.By.a.f();
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到保存按钮");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            Object v12_30 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("保存到手机").w0(1);
                                            v3.c = 6;
                                            v13_3 = v12_30.l0(1000, v3);
                                            if (v13_3 != v14_1) {
                                                v13_12 = ((com.yunke.rpa.uni.UiObject) v13_3);
                                            } else {
                                            }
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
            case 1:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_3);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击保存");
                com.yunke.rpa.api.By.a.f();
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v14_1;
    }

    public final Object y(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$d)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$d(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$d) p12);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$d) p12).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$d) p12).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$d v4 = v0_3;
        Object v12_2 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_2);
            com.yunke.rpa.uni.UiObject v1_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
            v4.c = 1;
            v12_2 = com.yunke.rpa.uni.BySelector.m0(v1_3, 0, v4, 1, 0);
            if (v12_2 != v0_1) {
                Object v12_5 = ((com.yunke.rpa.uni.UiObject) v12_2);
                if (v12_5 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---222---");
                    com.yunke.rpa.uni.UiObject v1_7 = com.blankj.utilcode.util.g1.i();
                    com.yunke.rpa.uni.UiObject v1_8 = com.yunke.rpa.api.By.a.q("TextView").h((v1_7 - (v1_7 / 3)), 0, v1_7, v12_5.l().top);
                    v4.c = 2;
                    v12_2 = com.yunke.rpa.uni.BySelector.m0(v1_8, 0, v4, 1, 0);
                    if (v12_2 != v0_1) {
                        com.yunke.rpa.uni.UiObject v1_10 = ((com.yunke.rpa.uni.UiObject) v12_2);
                        if (v1_10 == null) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---333---");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            if (com.yunke.helper.script.Script.a.v()) {
                                v4.c = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 3, 0) == v0_1) {
                                    return v0_1;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_2);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_2);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_2);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }
}
