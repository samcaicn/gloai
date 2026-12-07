package com.yunke.helper.script.xhs;
public final class XhsCombinedVideoCommentSendStage {
    public static final com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage a = None;
    private static String b = "";
    private static java.util.List c = None;
    private static int d = 0;
    private static final int e = 60;
    private static final java.util.List f;
    private static boolean g;
    private static int h;
    private static int i;
    public static final int j;

    static XhsCombinedVideoCommentSendStage()
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.b = "";
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.c = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.d = 4;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.f = kotlin.collections.CollectionsKt.listOf(new String[] {"今天的招呼次数已经用完啦", "由于对方隐私设置，你无法发送消息", "由于对方的权限设置，你无法向 TA 发送消息", "对方关注或者回复你之前，每天只能发1条消息～", "对方账号异常，已被限制登录，消息无法送达"}));
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.j = 8;
        return;
    }

    private XhsCombinedVideoCommentSendStage()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.D0(p1, p2, p3);
    }

    public static synthetic Object A0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.y0(p1, p2);
    }

    public static final synthetic Object B(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.F0(p1, p2);
    }

    private final Object B0(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$t)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$t(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$t) p11);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$t) p11).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$t) p11).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$t v4 = v0_3;
        Object v11_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("查看历史消息").w0(1);
            v4.c = 1;
            v11_1 = v11_5.l0(1000, v4);
            if (v11_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_5 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) != v0_1) {
                        v4.c = 3;
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(1000, v4) == v0_1) {
                            return v0_1;
                        }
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
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object C(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G0(p1);
    }

    private final Object C0(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object D(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.H0(p1, p2, p3);
    }

    private final Object D0(com.yunke.repository.db.table.AppInstanceModel p37, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p38, kotlin.coroutines.Continuation p39)
    {
        int v2_0;
        Object v1_2;
        if (!(p39 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$u)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$u(this, p39);
        } else {
            v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$u) p39);
            int v2_41 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$u) p39).t;
            if ((v2_41 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$u) p39).t = (v2_41 - -2147483648);
                v2_0 = this;
            }
        }
        int v3_20;
        int v10_34;
        int v5_13;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_1;
        Object v20_8;
        Object v4_24;
        boolean v0_27;
        kotlin.text.Regex v8_38;
        boolean v0_32;
        boolean v0_45;
        int v9_0;
        int v2_9;
        Object v4_22;
        Object v21_5;
        Object v13_0;
        Object v7_24;
        int v9_58;
        Object v7_3;
        boolean v0_54;
        Object v11_15;
        int v22_4;
        boolean v0_147;
        Object v14_6;
        Object v1_41;
        int v2_34;
        Object v1_42;
        boolean v0_19;
        Object v13_2;
        Object v7_5;
        Object v21_6;
        Object v1_8;
        int v9_20;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_3;
        Object v4_28;
        Object v7_10;
        int v5_21;
        kotlin.text.Regex v8_18;
        Object v4_33;
        Object v21_1;
        Object v4_32;
        Object v1_47;
        Object v4_31;
        Object v11_19;
        Object v14_8;
        Object v7_11;
        int v24_1;
        Object v21_0;
        Object v4_35;
        Object v11_20;
        boolean v0_152;
        Object v4_34;
        Object v11_17;
        boolean v0_10;
        boolean v0_149;
        int v2_1;
        Object v1_14;
        boolean v0_12;
        Object v11_14;
        Object v7_18;
        int v2_6;
        boolean v0_29;
        boolean v0_6;
        Object v1_9;
        int v5_31;
        int v2_42;
        Object v1_1;
        Object v11_38;
        Object v7_22;
        Object v14_4;
        Object v7_21;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_13;
        int v23_2;
        int v15_20;
        int v9_16;
        boolean v0_5;
        Object v11_0;
        boolean v0_57;
        Object v20_0;
        Object v1_12;
        int v10_18;
        boolean v0_2;
        Object v1_11;
        Object v13_9;
        Object v7_58;
        int v10_10;
        Object v6_0;
        int v31_2;
        Object v7_25;
        int v9_18;
        kotlin.text.Regex v16_0;
        Object v14_1;
        int v10_43;
        boolean v25_1;
        int v10_13;
        Object v6_2;
        Object v4_13;
        kotlin.text.Regex v8_1;
        Object v7_31;
        kotlin.text.Regex v8_0;
        int v9_55;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_0;
        boolean v0_150;
        int v3_15;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_12;
        Object v13_1;
        boolean v0_64;
        Object v14_10;
        int v24_0;
        Object v4_54;
        int v39_1;
        int v10_1;
        int v9_9;
        int v10_2;
        Object v11_7;
        boolean v0_69;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_9;
        int v5_0;
        int v10_4;
        Object v4_2;
        int v3_12;
        int v5_1;
        Object v4_1;
        Object v1_33;
        int v9_7;
        Object v4_0;
        Object v14_0;
        boolean v0_74;
        Object v1_37;
        int v3_10;
        int v2_7;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_8;
        boolean v0_77;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_15;
        int v15_2;
        Object v7_43;
        int v15_0;
        int v3_13;
        int v9_21;
        Object v32_0;
        int v5_10;
        Object v4_6;
        int v5_11;
        int v9_15;
        int v15_4;
        int v2_37;
        Object v4_11;
        int v3_9;
        Object v4_10;
        Object v11_6;
        int v5_12;
        int v9_11;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_18;
        int v15_5;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_7;
        Object v4_12;
        int v9_24;
        int v2_24;
        Object v26_0;
        Object v4_15;
        Object v4_17;
        Object v1_23;
        Object v4_18;
        int v2_4;
        boolean v0_28 = v1_2.r;
        int v3_17 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_26 = "---y==";
        Object v6_14 = "点击列表坐标---index---x==";
        kotlin.text.Regex v8_37 = "android.widget.TextView";
        Object v13_10 = "";
        p37 = 20;
        switch (v1_2.t) {
            case 0:
                v39_1 = 0;
                kotlin.ResultKt.throwOnFailure(v0_28);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
                v0_77 = p38;
                v4_35 = v1_2;
                v9_24 = v2_0;
                v7_31 = "";
                v1_42 = 0;
                v4_35.a = v9_24;
                v4_35.b = v0_77;
                v4_35.c = v7_31;
                v4_35.l = v1_42;
                v10_43 = 1;
                v4_35.t = 1;
                Object v11_40 = v9_24.T(v4_35);
                if (v11_40 != v3_17) {
                    v9_58 = v0_77;
                    v0_152 = v11_40;
                    v11_38 = v9_24;
                    if (!((Boolean) v0_152).booleanValue()) {
                        Object v1_48 = (v1_42 + v10_43);
                        if (v1_48 <= 60) {
                            v4_35.a = v11_38;
                            v4_35.b = v9_58;
                            v4_35.c = v7_31;
                            v4_35.l = v1_48;
                            v4_35.t = 2;
                            if (v11_38.V0(1000, v4_35) != v3_17) {
                                v0_150 = v1_48;
                                v1_2 = v4_35;
                                v4_54 = v7_31;
                                v7_58 = v9_58;
                                v9_55 = v11_38;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                                v1_2.a = v9_55;
                                v1_2.b = v7_58;
                                v1_2.c = v4_54;
                                v1_2.l = v0_150;
                                v1_2.t = 3;
                                int v10_47 = v9_55.Y(v1_2);
                                if (v10_47 != v3_17) {
                                    v1_41 = v0_150;
                                    v0_149 = v10_47;
                                    v10_1 = v9_55;
                                    v9_21 = v7_58;
                                    v7_24 = v4_54;
                                    v4_2 = v1_2;
                                    boolean v0_160 = ((com.yunke.rpa.uni.UiObject) v0_149);
                                    if (v0_160) {
                                        v11_19 = v0_160.p();
                                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_32 = com.yunke.helper.script.Script.a.n();
                                        Object v14_30 = new StringBuilder();
                                        v14_30.append("进入消息列表---");
                                        v14_30.append(v11_19);
                                        com.yunke.util.j.a(v12_32, v14_30.toString());
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进行互动");
                                        v14_1 = new StringBuilder();
                                        v12_18 = v0_160;
                                        v0_69 = v39_1;
                                        if (v0_69 >= v11_19) {
                                            v0_5 = v5_26;
                                            v26_0 = v6_14;
                                            v16_0 = v8_37;
                                            v20_0 = v13_10;
                                            v6_0 = v3_17;
                                            v3_10 = p37;
                                            v12_1 = v9_21;
                                            v9_16 = v7_24;
                                            v7_22 = v1_41;
                                            v1_2 = v4_2;
                                            v1_2.a = v10_1;
                                            v1_2.b = v12_1;
                                            v1_2.c = v9_16;
                                            v1_2.d = v14_1;
                                            v1_2.e = 0;
                                            v1_2.f = 0;
                                            v1_2.g = 0;
                                            v1_2.h = 0;
                                            v1_2.i = 0;
                                            v1_2.j = 0;
                                            v1_2.k = 0;
                                            v1_2.l = v7_22;
                                            v1_2.t = 30;
                                            v2_34 = v10_1.T(v1_2);
                                            if (v2_34 != v6_0) {
                                                v4_34 = v7_22;
                                                v7_25 = v14_1;
                                                v14_10 = v12_1;
                                                if (!((Boolean) v2_34).booleanValue()) {
                                                    v2_37 = 0;
                                                    v5_31 = v7_25.toString();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_31, "roundSignature.toString()");
                                                    if ((v5_31.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v5_31, v9_16))) {
                                                        v1_2.a = v10_1;
                                                        v1_2.b = v14_10;
                                                        v1_2.c = v5_31;
                                                        v1_2.d = 0;
                                                        v1_2.l = v4_34;
                                                        v1_2.t = 31;
                                                        if (v10_1.V0(1000, v1_2) != v6_0) {
                                                            v4_35 = v1_2;
                                                            v1_42 = v4_34;
                                                            v9_24 = v10_1;
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "回复中");
                                                            v39_1 = v2_37;
                                                            p37 = v3_10;
                                                            v7_31 = v5_31;
                                                            v3_17 = v6_0;
                                                            v8_37 = v16_0;
                                                            v13_10 = v20_0;
                                                            v6_14 = v26_0;
                                                            v5_26 = v0_5;
                                                            v0_77 = v14_10;
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "连续两轮扫描内容一致，滚动无进展，放弃本条");
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        } else {
                                            v4_2.a = v10_1;
                                            v4_2.b = v9_21;
                                            v4_2.c = v7_24;
                                            v4_2.d = v12_18;
                                            v4_2.e = v14_1;
                                            v4_2.f = 0;
                                            v4_2.g = 0;
                                            v4_2.h = 0;
                                            v4_2.i = 0;
                                            v4_2.j = 0;
                                            v4_2.k = 0;
                                            v4_2.l = v1_41;
                                            v4_2.m = v11_19;
                                            v4_2.n = v0_69;
                                            v4_2.t = 4;
                                            int v15_24 = v10_1.T(v4_2);
                                            if (v15_24 != v3_17) {
                                                v1_9 = v0_69;
                                                v0_147 = v15_24;
                                                v15_20 = v10_1;
                                                v10_34 = v12_18;
                                                v12_1 = v9_21;
                                                v9_16 = v7_24;
                                                v7_22 = v1_41;
                                                if (!((Boolean) v0_147).booleanValue()) {
                                                    boolean v0_163 = v10_34.o(v1_9);
                                                    if (v0_163) {
                                                        if (v0_163.isVisibleToUser()) {
                                                            int v2_43 = com.yunke.rpa.api.By.a;
                                                            v25_1 = v5_26;
                                                            v26_0 = v6_14;
                                                            boolean v19_25 = v0_163.N(v2_43.q(v8_37).n0("查看历史消息").w0(1));
                                                            if (!v19_25) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表继续");
                                                                int v2_45 = v0_163.I(v2_43.q(v8_37));
                                                                if ((v2_45 != 0) && ((!v2_45.isEmpty()) && (v2_45.size() >= 3))) {
                                                                    v5_1 = new java.util.ArrayList();
                                                                    int v2_46 = v2_45.iterator();
                                                                    while (v2_46.hasNext()) {
                                                                        Object v6_12 = ((com.yunke.rpa.uni.UiObject) v2_46.next()).Q0();
                                                                        if (!android.text.TextUtils.isEmpty(v6_12)) {
                                                                            v5_1.add(v6_12);
                                                                        }
                                                                    }
                                                                    if ((!v5_1.isEmpty()) && (v5_1.size() >= 3)) {
                                                                        kotlin.text.Regex v16_2 = ((String) v5_1.get(v39_1));
                                                                        int v2_50 = v5_1.size();
                                                                        Object v6_21 = 0;
                                                                        while (v6_21 < v2_50) {
                                                                            boolean v0_165 = ((String) v5_1.get(v6_21));
                                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_165, "评论了你的笔记")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_165, "回复了你的评论"))) {
                                                                                v6_21++;
                                                                            }
                                                                            if (v6_21 == -1) {
                                                                                v6_0 = v3_17;
                                                                                v16_0 = v8_37;
                                                                                v20_0 = v13_10;
                                                                                v0_5 = v25_1;
                                                                                v3_10 = p37;
                                                                                if (v1_9 == (v11_19 - 1)) {
                                                                                    v4_2.a = v15_20;
                                                                                    v4_2.b = v12_1;
                                                                                    v4_2.c = v9_16;
                                                                                    v4_2.d = v14_1;
                                                                                    v4_2.e = 0;
                                                                                    v4_2.l = v7_22;
                                                                                    v4_2.t = 13;
                                                                                    v1_47 = v15_20.K0(v10_34, v4_2);
                                                                                    if (v1_47 != v6_0) {
                                                                                        v10_1 = v15_20;
                                                                                        if (((Boolean) v1_47).booleanValue()) {
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v21_1 = v3_17;
                                                                                v22_4 = v6_21;
                                                                                v3_20 = v13_10;
                                                                                v20_8 = v3_20;
                                                                                v6_2 = (v6_21 + 1);
                                                                                v0_10 = v5_1.size();
                                                                                v13_1 = v7_22;
                                                                                v7_43 = v20_8;
                                                                                v2_42 = v16_2;
                                                                                v16_0 = v8_37;
                                                                                v8_38 = v11_19;
                                                                                v11_0 = v1_9;
                                                                                v1_1 = v0_163;
                                                                                if (v6_2 >= v0_10) {
                                                                                    v6_0 = v21_1;
                                                                                    v15_0 = v10_34;
                                                                                    v10_1 = v15_20;
                                                                                    v1_2 = v4_2;
                                                                                    v4_0 = v8_38;
                                                                                    v0_2 = v12_1;
                                                                                    v8_0 = v1_1;
                                                                                    v12_0 = v7_43;
                                                                                    Object v7_0 = v22_4;
                                                                                    int v3_0 = (v7_0 + 1);
                                                                                    if (v3_0 < v5_1.size()) {
                                                                                        v12_0 = ((String) v5_1.get(v3_0));
                                                                                    }
                                                                                    int v3_3;
                                                                                    Object v7_2 = (v7_0 + 2);
                                                                                    if (v7_2 >= v5_1.size()) {
                                                                                        v3_3 = v3_20;
                                                                                    } else {
                                                                                        v3_3 = ((String) v5_1.get(v7_2));
                                                                                    }
                                                                                    Object v38_4;
                                                                                    if (v3_3.length() <= 0) {
                                                                                        v38_4 = v4_0;
                                                                                        v7_3 = v20_8;
                                                                                    } else {
                                                                                        v7_3 = v20_8;
                                                                                        v38_4 = v4_0;
                                                                                        v3_3 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\[视频\\]").replace(new kotlin.text.Regex("\\[表情\\]").replace(new kotlin.text.Regex("\\[图片\\]").replace(v3_3, v7_3), v7_3), v7_3)).toString();
                                                                                    }
                                                                                    if (!android.text.TextUtils.isEmpty(v3_3)) {
                                                                                        v1_2.a = v10_1;
                                                                                        v1_2.b = v0_2;
                                                                                        v1_2.c = v9_16;
                                                                                        v1_2.d = v15_0;
                                                                                        v1_2.e = v14_1;
                                                                                        v1_2.f = v8_0;
                                                                                        v1_2.g = v2_42;
                                                                                        v1_2.h = v12_0;
                                                                                        v1_2.i = v3_3;
                                                                                        v1_2.j = 0;
                                                                                        v1_2.k = 0;
                                                                                        v1_2.l = v13_1;
                                                                                        Object v4_9 = v38_4;
                                                                                        v1_2.m = v4_9;
                                                                                        v1_2.n = v11_0;
                                                                                        v1_2.t = 15;
                                                                                        int v5_9 = v10_1.T(v1_2);
                                                                                        if (v5_9 != v6_0) {
                                                                                            v1_8 = v0_2;
                                                                                            v0_12 = v5_9;
                                                                                            v5_10 = v3_3;
                                                                                            v3_9 = v4_9;
                                                                                            v4_10 = v10_1;
                                                                                            v10_4 = v12_0;
                                                                                            v12_3 = v8_0;
                                                                                            v8_1 = v2_42;
                                                                                            v2_1 = v1_2;
                                                                                            if (!((Boolean) v0_12).booleanValue()) {
                                                                                                boolean v0_16 = kotlin.jvm.internal.Intrinsics.areEqual(v8_1, v1_8.getThirdFriendNickName());
                                                                                                v20_0 = v7_3;
                                                                                                Object v7_7 = kotlin.jvm.internal.Intrinsics.areEqual(v5_10, v1_8.getComment());
                                                                                                v14_1.append(v8_1);
                                                                                                Object v21_3 = v8_1;
                                                                                                v14_1.append("|");
                                                                                                if (!v4_10.p0(v10_4)) {
                                                                                                    Object v38_5 = com.yunke.helper.script.Script.a;
                                                                                                    kotlin.text.Regex v8_5 = v38_5.n();
                                                                                                    int v22_0 = v6_0;
                                                                                                    Object v6_4 = new StringBuilder();
                                                                                                    int v23_3 = v11_0;
                                                                                                    v6_4.append("匹配检查: 用户名匹配=");
                                                                                                    v6_4.append(v0_16);
                                                                                                    v6_4.append(", 内容匹配=");
                                                                                                    v6_4.append(v7_7);
                                                                                                    com.yunke.util.j.a(v8_5, v6_4.toString());
                                                                                                    if ((!v0_16) || (v7_7 == null)) {
                                                                                                        v5_11 = v3_9;
                                                                                                        v6_0 = v22_0;
                                                                                                        Object v11_5 = v23_3;
                                                                                                        v0_5 = v25_1;
                                                                                                        v3_10 = p37;
                                                                                                        Object v7_8 = v38_5.n();
                                                                                                        kotlin.text.Regex v8_6 = v1_8.getThirdFriendNickName();
                                                                                                        int v10_7 = new StringBuilder();
                                                                                                        v10_7.append("发送内容不一致");
                                                                                                        v10_7.append(v8_6);
                                                                                                        v10_7.append("---name");
                                                                                                        v10_7.append(v21_3);
                                                                                                        com.yunke.util.j.a(v7_8, v10_7.toString());
                                                                                                        v11_6 = v1_8;
                                                                                                        v1_9 = v11_5;
                                                                                                        v12_7 = v4_10;
                                                                                                        v4_11 = v13_1;
                                                                                                        v7_10 = v14_1;
                                                                                                        if (v1_9 != (v5_11 - 1)) {
                                                                                                            v14_1 = v7_10;
                                                                                                            v10_1 = v12_7;
                                                                                                            v7_22 = v4_11;
                                                                                                            v12_1 = v11_6;
                                                                                                            v4_2 = v2_1;
                                                                                                            v11_19 = v5_11;
                                                                                                            v5_26 = v0_5;
                                                                                                            v0_69 = (v1_9 + 1);
                                                                                                            p37 = v3_10;
                                                                                                            v3_17 = v6_0;
                                                                                                            v1_41 = v7_22;
                                                                                                            v7_24 = v9_16;
                                                                                                            v9_21 = v12_1;
                                                                                                            v12_18 = v15_0;
                                                                                                            v8_37 = v16_0;
                                                                                                            v13_10 = v20_0;
                                                                                                            v6_14 = v26_0;
                                                                                                            v39_1 = 0;
                                                                                                        } else {
                                                                                                            v2_1.a = v12_7;
                                                                                                            v2_1.b = v11_6;
                                                                                                            v2_1.c = v9_16;
                                                                                                            v2_1.d = v7_10;
                                                                                                            v2_1.e = 0;
                                                                                                            v2_1.f = 0;
                                                                                                            v2_1.g = 0;
                                                                                                            v2_1.h = 0;
                                                                                                            v2_1.i = 0;
                                                                                                            v2_1.l = v4_11;
                                                                                                            v2_1.t = 29;
                                                                                                            v1_23 = v12_7.K0(v15_0, v2_1);
                                                                                                            if (v1_23 != v6_0) {
                                                                                                                if (((Boolean) v1_23).booleanValue()) {
                                                                                                                    v1_2 = v2_1;
                                                                                                                    v14_1 = v7_10;
                                                                                                                    v10_1 = v12_7;
                                                                                                                    v7_22 = v4_11;
                                                                                                                    v12_1 = v11_6;
                                                                                                                } else {
                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (android.text.TextUtils.isEmpty(v1_8.getVideoName())) {
                                                                                                            v6_0 = v22_0;
                                                                                                            v2_1.a = v4_10;
                                                                                                            v0_19 = 0;
                                                                                                            v2_1.b = 0;
                                                                                                            v2_1.c = 0;
                                                                                                            v2_1.d = 0;
                                                                                                            v2_1.e = 0;
                                                                                                            v2_1.f = 0;
                                                                                                            v2_1.g = 0;
                                                                                                            v2_1.h = 0;
                                                                                                            v2_1.i = 0;
                                                                                                            v2_1.t = 25;
                                                                                                            if (v4_10.e1(v12_3, v1_8, v2_1) != v6_0) {
                                                                                                                v1_2 = v2_1;
                                                                                                                v1_2.a = v0_19;
                                                                                                                v1_2.t = 26;
                                                                                                                if (v4_10.x0(v1_2) != v6_0) {
                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                } else {
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        } else {
                                                                                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                                            v2_1.a = v4_10;
                                                                                                            v2_1.b = v1_8;
                                                                                                            v2_1.c = v9_16;
                                                                                                            v2_1.d = v15_0;
                                                                                                            v2_1.e = v14_1;
                                                                                                            v2_1.f = v12_3;
                                                                                                            v2_1.g = v10_4;
                                                                                                            v2_1.h = v5_10;
                                                                                                            v2_1.i = 0;
                                                                                                            v2_1.l = v13_1;
                                                                                                            v2_1.m = v3_9;
                                                                                                            Object v11_8 = v23_3;
                                                                                                            v2_1.n = v11_8;
                                                                                                            v2_1.t = 16;
                                                                                                            v6_0 = v22_0;
                                                                                                            if (v4_10.V0(1000, v2_1) != v6_0) {
                                                                                                                v0_27 = v4_10;
                                                                                                                v4_12 = v13_1;
                                                                                                                v7_11 = v15_0;
                                                                                                                v15_4 = v9_16;
                                                                                                                v13_2 = v12_3;
                                                                                                                v12_8 = v2_1;
                                                                                                                v2_4 = v11_8;
                                                                                                                if (android.text.TextUtils.isEmpty(v10_4)) {
                                                                                                                    Object v21_4 = v2_4;
                                                                                                                    int v2_5 = v7_11;
                                                                                                                    int v10_8 = v12_8;
                                                                                                                    kotlin.text.Regex v8_15 = (v13_2.l().right - ((v13_2.l().right - v13_2.l().left) / 20));
                                                                                                                    v9_7 = (((v13_2.l().bottom - v13_2.l().top) / 2) + v13_2.l().top);
                                                                                                                    v10_8.a = v0_27;
                                                                                                                    v10_8.b = v1_8;
                                                                                                                    v10_8.c = v15_4;
                                                                                                                    v10_8.d = v2_5;
                                                                                                                    v10_8.e = v14_1;
                                                                                                                    v10_8.f = v13_2;
                                                                                                                    v10_8.g = v5_10;
                                                                                                                    v10_8.h = 0;
                                                                                                                    v10_8.l = v4_12;
                                                                                                                    v10_8.m = v3_9;
                                                                                                                    v10_8.n = v21_4;
                                                                                                                    v10_8.o = v8_15;
                                                                                                                    v10_8.p = v9_7;
                                                                                                                    v10_8.t = 19;
                                                                                                                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_11 = v10_8;
                                                                                                                    v24_1 = v0_27;
                                                                                                                    v0_5 = v25_1;
                                                                                                                    v21_5 = v3_9;
                                                                                                                    v3_12 = v26_0;
                                                                                                                    v10_10 = v12_11;
                                                                                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v8_15, v9_7, 0, 0, v12_11, 8, 0) != v6_0) {
                                                                                                                        v11_14 = v5_10;
                                                                                                                        v12_12 = v13_2;
                                                                                                                        v14_6 = v14_1;
                                                                                                                        v7_18 = v21_4;
                                                                                                                        v5_12 = v2_5;
                                                                                                                        v2_7 = v4_12;
                                                                                                                        v4_13 = v8_15;
                                                                                                                        kotlin.text.Regex v8_17 = com.yunke.helper.script.Script.a.n();
                                                                                                                        Object v13_5 = new StringBuilder();
                                                                                                                        v13_5.append(v3_12);
                                                                                                                        v13_5.append(v4_13);
                                                                                                                        v13_5.append(v0_5);
                                                                                                                        v13_5.append(v9_7);
                                                                                                                        com.yunke.util.j.a(v8_17, v13_5.toString());
                                                                                                                        v8_18 = v12_12;
                                                                                                                        v4_15 = v21_5;
                                                                                                                        v12_9 = v5_12;
                                                                                                                        v5_13 = v11_14;
                                                                                                                        v11_7 = v14_6;
                                                                                                                        v14_4 = v15_4;
                                                                                                                        v15_5 = v1_8;
                                                                                                                        v1_12 = v24_1;
                                                                                                                        v10_10.a = v1_12;
                                                                                                                        v10_10.b = v15_5;
                                                                                                                        v10_10.c = v14_4;
                                                                                                                        v10_10.d = v12_9;
                                                                                                                        v10_10.e = v11_7;
                                                                                                                        v10_10.f = v8_18;
                                                                                                                        v10_10.g = v5_13;
                                                                                                                        v10_10.h = 0;
                                                                                                                        v10_10.l = v2_7;
                                                                                                                        v10_10.m = v4_15;
                                                                                                                        v10_10.n = v7_18;
                                                                                                                        v10_10.t = p37;
                                                                                                                        v13_9 = v2_7;
                                                                                                                        v26_0 = v3_12;
                                                                                                                        if (v1_12.V0(1000, v10_10) != v6_0) {
                                                                                                                            v9_15 = v5_13;
                                                                                                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                            v10_10.a = v1_12;
                                                                                                                            v10_10.b = v15_5;
                                                                                                                            v10_10.c = v14_4;
                                                                                                                            v10_10.d = v12_9;
                                                                                                                            v10_10.e = v11_7;
                                                                                                                            v10_10.f = v8_18;
                                                                                                                            v10_10.g = v9_15;
                                                                                                                            v10_10.l = v13_9;
                                                                                                                            v10_10.m = v4_15;
                                                                                                                            v10_10.n = v7_18;
                                                                                                                            v10_10.t = 21;
                                                                                                                            if (v1_12.V0(1000, v10_10) != v6_0) {
                                                                                                                                v7_5 = v4_15;
                                                                                                                                v4_6 = v7_18;
                                                                                                                                v31_2 = v9_15;
                                                                                                                                v9_0 = v13_9;
                                                                                                                                int v28_1 = v15_5.getVideoName();
                                                                                                                                int v29_1 = v15_5.getThirdUserNickName();
                                                                                                                                int v30_1 = v15_5.getComment();
                                                                                                                                Object v32_1 = v15_5.getThirdFriendNickName();
                                                                                                                                v10_10.a = v1_12;
                                                                                                                                v10_10.b = v15_5;
                                                                                                                                v10_10.c = v14_4;
                                                                                                                                v10_10.d = v12_9;
                                                                                                                                v10_10.e = v11_7;
                                                                                                                                v10_10.f = v8_18;
                                                                                                                                v10_10.g = 0;
                                                                                                                                v10_10.l = v9_0;
                                                                                                                                v10_10.m = v7_5;
                                                                                                                                v10_10.n = v4_6;
                                                                                                                                v10_10.t = 22;
                                                                                                                                com.yunke.rpa.api.By v27_1 = v1_12;
                                                                                                                                int v33_1 = v10_10;
                                                                                                                                v1_14 = v27_1.a1(v28_1, v29_1, v30_1, v31_2, v32_1, v33_1);
                                                                                                                                if (v1_14 != v6_0) {
                                                                                                                                    v3_15 = v27_1;
                                                                                                                                    v2_6 = v33_1;
                                                                                                                                    v5_21 = v15_5;
                                                                                                                                    if (!((Boolean) v1_14).booleanValue()) {
                                                                                                                                        v2_6.a = v3_15;
                                                                                                                                        v2_6.b = v5_21;
                                                                                                                                        v2_6.c = v14_4;
                                                                                                                                        v2_6.d = v12_9;
                                                                                                                                        v2_6.e = v11_7;
                                                                                                                                        v2_6.f = 0;
                                                                                                                                        v2_6.l = v9_0;
                                                                                                                                        v2_6.m = v7_5;
                                                                                                                                        v2_6.n = v4_6;
                                                                                                                                        v2_6.t = 27;
                                                                                                                                        v1_11 = v3_15.T(v2_6);
                                                                                                                                        if (v1_11 != v6_0) {
                                                                                                                                            v15_2 = v3_15;
                                                                                                                                            v10_2 = v5_21;
                                                                                                                                            if (!((Boolean) v1_11).booleanValue()) {
                                                                                                                                                v2_6.a = v15_2;
                                                                                                                                                v2_6.b = v10_2;
                                                                                                                                                v2_6.c = v14_4;
                                                                                                                                                v2_6.d = v12_9;
                                                                                                                                                v2_6.e = v11_7;
                                                                                                                                                v2_6.l = v9_0;
                                                                                                                                                v2_6.m = v7_5;
                                                                                                                                                v2_6.n = v4_6;
                                                                                                                                                v2_6.t = 28;
                                                                                                                                                if (v15_2.x0(v2_6) != v6_0) {
                                                                                                                                                    v1_2 = v2_6;
                                                                                                                                                    v15_0 = v12_9;
                                                                                                                                                    v12_7 = v15_2;
                                                                                                                                                    v2_1 = v1_2;
                                                                                                                                                    v1_9 = v4_6;
                                                                                                                                                    v5_11 = v7_5;
                                                                                                                                                    v4_11 = v9_0;
                                                                                                                                                    v7_10 = v11_7;
                                                                                                                                                    v9_16 = v14_4;
                                                                                                                                                    v3_10 = 20;
                                                                                                                                                    v11_6 = v10_2;
                                                                                                                                                } else {
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        v2_6.a = v3_15;
                                                                                                                                        v2_6.b = v5_21;
                                                                                                                                        v2_6.c = v8_18;
                                                                                                                                        v0_32 = 0;
                                                                                                                                        v2_6.d = 0;
                                                                                                                                        v2_6.e = 0;
                                                                                                                                        v2_6.f = 0;
                                                                                                                                        v2_6.t = 23;
                                                                                                                                        if (v3_15.x0(v2_6) != v6_0) {
                                                                                                                                            v1_2 = v2_6;
                                                                                                                                            v4_22 = v8_18;
                                                                                                                                            v1_2.a = v0_32;
                                                                                                                                            v1_2.b = v0_32;
                                                                                                                                            v1_2.c = v0_32;
                                                                                                                                            v1_2.t = 24;
                                                                                                                                            if (v3_15.e1(v4_22, v5_21, v1_2) != v6_0) {
                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                                                                                    int v9_8 = v16_0;
                                                                                                                    kotlin.text.Regex v8_23 = v13_2.N(com.yunke.rpa.api.By.a.q(v9_8).o0(v10_4).w0(1));
                                                                                                                    if (v8_23 == null) {
                                                                                                                        v21_6 = v2_4;
                                                                                                                        v16_0 = v9_8;
                                                                                                                        v9_9 = v3_9;
                                                                                                                        v11_15 = v5_10;
                                                                                                                        v12_13 = v13_2;
                                                                                                                        v3_13 = v7_11;
                                                                                                                        v2_9 = v14_1;
                                                                                                                        v14_4 = v15_4;
                                                                                                                        v15_5 = v1_8;
                                                                                                                        v1_2 = v12_8;
                                                                                                                        v10_13 = v4_12;
                                                                                                                        v4_17 = 0;
                                                                                                                        v7_18 = v21_6;
                                                                                                                        if (v4_17 != null) {
                                                                                                                            v32_0 = v1_2;
                                                                                                                            v1_12 = v0_27;
                                                                                                                            v4_15 = v9_9;
                                                                                                                            v5_13 = v11_15;
                                                                                                                            v8_18 = v12_13;
                                                                                                                            v0_5 = v25_1;
                                                                                                                            v11_7 = v2_9;
                                                                                                                            v12_9 = v3_13;
                                                                                                                            v2_7 = v10_13;
                                                                                                                            v3_12 = v26_0;
                                                                                                                            v10_10 = v32_0;
                                                                                                                        } else {
                                                                                                                            Object v4_23 = (v12_13.l().right - ((v12_13.l().right - v12_13.l().left) / 20));
                                                                                                                            int v5_22 = (v12_13.l().top + ((v12_13.l().bottom - v12_13.l().top) / 2));
                                                                                                                            v1_2.a = v0_27;
                                                                                                                            v1_2.b = v15_5;
                                                                                                                            v1_2.c = v14_4;
                                                                                                                            v1_2.d = v3_13;
                                                                                                                            v1_2.e = v2_9;
                                                                                                                            v1_2.f = v12_13;
                                                                                                                            v1_2.g = v11_15;
                                                                                                                            v1_2.h = 0;
                                                                                                                            v1_2.l = v10_13;
                                                                                                                            v1_2.m = v9_9;
                                                                                                                            v1_2.n = v7_18;
                                                                                                                            v1_2.o = v4_23;
                                                                                                                            v1_2.p = v5_22;
                                                                                                                            v1_2.t = 18;
                                                                                                                            v32_0 = v1_2;
                                                                                                                            int v28_0 = v4_23;
                                                                                                                            int v29_0 = v5_22;
                                                                                                                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v28_0, v29_0, 0, 0, v32_0, 8, 0) != v6_0) {
                                                                                                                                v1_12 = v0_27;
                                                                                                                                v4_24 = v28_0;
                                                                                                                                v0_29 = v29_0;
                                                                                                                                int v5_24 = com.yunke.helper.script.Script.a.n();
                                                                                                                                kotlin.text.Regex v8_34 = new StringBuilder();
                                                                                                                                Object v13_8 = v26_0;
                                                                                                                                v8_34.append(v13_8);
                                                                                                                                v8_34.append(v4_24);
                                                                                                                                Object v4_25 = v25_1;
                                                                                                                                v8_34.append(v4_25);
                                                                                                                                v8_34.append(v0_29);
                                                                                                                                com.yunke.util.j.a(v5_24, v8_34.toString());
                                                                                                                                v0_5 = v4_25;
                                                                                                                                v4_15 = v9_9;
                                                                                                                                v5_13 = v11_15;
                                                                                                                                v8_18 = v12_13;
                                                                                                                                v11_7 = v2_9;
                                                                                                                                v12_9 = v3_13;
                                                                                                                                v2_7 = v10_13;
                                                                                                                                v3_12 = v13_8;
                                                                                                                            } else {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v12_8.a = v0_27;
                                                                                                                        v12_8.b = v1_8;
                                                                                                                        v12_8.c = v15_4;
                                                                                                                        v12_8.d = v7_11;
                                                                                                                        v12_8.e = v14_1;
                                                                                                                        v12_8.f = v13_2;
                                                                                                                        v12_8.g = v5_10;
                                                                                                                        v12_8.h = 0;
                                                                                                                        v12_8.l = v4_12;
                                                                                                                        v12_8.m = v3_9;
                                                                                                                        v12_8.n = v2_4;
                                                                                                                        v12_8.t = 17;
                                                                                                                        v16_0 = v9_8;
                                                                                                                        int v10_17 = v12_8;
                                                                                                                        v21_6 = v2_4;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v8_23, 0, 0, v10_17, 2, 0) != v6_0) {
                                                                                                                            v12_15 = v7_11;
                                                                                                                            v7_21 = v4_12;
                                                                                                                            v9_11 = v5_10;
                                                                                                                            v11_17 = v14_1;
                                                                                                                            v14_4 = v15_4;
                                                                                                                            v15_5 = v1_8;
                                                                                                                            v4_18 = v3_9;
                                                                                                                            v1_2 = v10_17;
                                                                                                                            v10_18 = v13_2;
                                                                                                                            v4_17 = kotlin.Unit.INSTANCE;
                                                                                                                            v2_9 = v11_17;
                                                                                                                            v11_15 = v9_11;
                                                                                                                            v9_9 = v4_18;
                                                                                                                            v3_13 = v12_15;
                                                                                                                            v12_13 = v10_18;
                                                                                                                            v10_13 = v7_21;
                                                                                                                        } else {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    boolean v0_41 = com.yunke.helper.script.Script.a.n();
                                                                                                    int v2_20 = new StringBuilder();
                                                                                                    v2_20.append("列表时间超限(");
                                                                                                    v2_20.append(v10_4);
                                                                                                    v2_20.append("超");
                                                                                                    v2_20.append(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.d);
                                                                                                    v2_20.append("天)，放弃本条");
                                                                                                    com.yunke.util.j.a(v0_41, v2_20.toString());
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                }
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        if (v11_0 != (v38_4 - 1)) {
                                                                                            v3_10 = p37;
                                                                                            v12_1 = v0_2;
                                                                                            v4_2 = v1_2;
                                                                                            v20_0 = v7_3;
                                                                                            v1_9 = v11_0;
                                                                                            v7_22 = v13_1;
                                                                                            v0_5 = v25_1;
                                                                                            int v18 = 1;
                                                                                            v11_19 = v38_4;
                                                                                        } else {
                                                                                            v1_2.a = v10_1;
                                                                                            v1_2.b = v0_2;
                                                                                            v1_2.c = v9_16;
                                                                                            v1_2.d = v14_1;
                                                                                            v1_2.e = 0;
                                                                                            v1_2.f = 0;
                                                                                            v1_2.g = 0;
                                                                                            v1_2.h = 0;
                                                                                            v1_2.i = 0;
                                                                                            v1_2.j = 0;
                                                                                            v1_2.k = 0;
                                                                                            v1_2.l = v13_1;
                                                                                            v1_2.t = 14;
                                                                                            int v2_23 = v10_1.K0(v15_0, v1_2);
                                                                                            if (v2_23 != v6_0) {
                                                                                                v2_24 = v0_2;
                                                                                                v0_45 = v2_23;
                                                                                                v4_28 = v14_1;
                                                                                                if (((Boolean) v0_45).booleanValue()) {
                                                                                                    v3_10 = p37;
                                                                                                    v12_1 = v2_24;
                                                                                                    v14_1 = v4_28;
                                                                                                    v20_0 = v7_3;
                                                                                                    v7_22 = v13_1;
                                                                                                    v0_5 = v25_1;
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v24_0 = v0_10;
                                                                                    boolean v0_4 = ((String) v5_1.get(v6_2));
                                                                                    int v23_1 = v6_2;
                                                                                    v4_2.a = v15_20;
                                                                                    v4_2.b = v12_1;
                                                                                    v4_2.c = v9_16;
                                                                                    v4_2.d = v10_34;
                                                                                    v4_2.e = v14_1;
                                                                                    v4_2.f = v1_1;
                                                                                    v4_2.g = v5_1;
                                                                                    v4_2.h = v2_42;
                                                                                    v4_2.i = v7_43;
                                                                                    v4_2.j = v3_20;
                                                                                    v4_2.k = v0_4;
                                                                                    v4_2.l = v13_1;
                                                                                    v4_2.m = v8_38;
                                                                                    v4_2.n = v11_0;
                                                                                    Object v38_2 = v1_1;
                                                                                    v4_2.o = v22_4;
                                                                                    v4_2.p = v23_1;
                                                                                    v4_2.q = v24_0;
                                                                                    v4_2.t = 12;
                                                                                    Object v1_7 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a.W(v0_4, v4_2);
                                                                                    v6_0 = v21_1;
                                                                                    if (v1_7 != v6_0) {
                                                                                        v21_0 = v5_1;
                                                                                        v5_0 = v4_2;
                                                                                        v4_1 = v23_1;
                                                                                        v23_2 = v14_1;
                                                                                        v14_0 = v13_1;
                                                                                        v13_0 = v12_1;
                                                                                        v12_0 = v0_4;
                                                                                        v0_6 = v1_7;
                                                                                        v1_1 = v38_2;
                                                                                        if (!((Boolean) v0_6).booleanValue()) {
                                                                                            v4_2 = v5_0;
                                                                                            v12_1 = v13_0;
                                                                                            v13_1 = v14_0;
                                                                                            v5_1 = v21_0;
                                                                                            v14_1 = v23_2;
                                                                                            v21_1 = v6_0;
                                                                                            v6_2 = (v4_1 + 1);
                                                                                            v0_10 = v24_0;
                                                                                        } else {
                                                                                            v15_0 = v10_34;
                                                                                            v10_1 = v15_20;
                                                                                            v4_0 = v8_38;
                                                                                            v0_2 = v13_0;
                                                                                            v13_1 = v14_0;
                                                                                            v14_1 = v23_2;
                                                                                            v8_0 = v1_1;
                                                                                            v1_2 = v5_0;
                                                                                            v5_1 = v21_0;
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        v6_21 = -1;
                                                                    } else {
                                                                        v6_0 = v3_17;
                                                                        v16_0 = v8_37;
                                                                        v20_0 = v13_10;
                                                                        v0_5 = v25_1;
                                                                        v3_10 = p37;
                                                                        if (v1_9 == (v11_19 - 1)) {
                                                                            v4_2.a = v15_20;
                                                                            v4_2.b = v12_1;
                                                                            v4_2.c = v9_16;
                                                                            v4_2.d = v14_1;
                                                                            v4_2.e = 0;
                                                                            v4_2.l = v7_22;
                                                                            v4_2.t = 11;
                                                                            v1_33 = v15_20.K0(v10_34, v4_2);
                                                                            if (v1_33 != v6_0) {
                                                                                v10_1 = v15_20;
                                                                                if (((Boolean) v1_33).booleanValue()) {
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    v6_0 = v3_17;
                                                                    v16_0 = v8_37;
                                                                    v20_0 = v13_10;
                                                                    v0_5 = v25_1;
                                                                    v3_10 = p37;
                                                                    if (v1_9 == (v11_19 - 1)) {
                                                                        v4_2.a = v15_20;
                                                                        v4_2.b = v12_1;
                                                                        v4_2.c = v9_16;
                                                                        v4_2.d = v14_1;
                                                                        v4_2.e = 0;
                                                                        v4_2.l = v7_22;
                                                                        v4_2.t = 10;
                                                                        v1_37 = v15_20.K0(v10_34, v4_2);
                                                                        if (v1_37 != v6_0) {
                                                                            v10_1 = v15_20;
                                                                            if (((Boolean) v1_37).booleanValue()) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v4_2.a = v15_20;
                                                                v4_2.b = v12_1;
                                                                v4_2.c = v9_16;
                                                                v4_2.d = v10_34;
                                                                v4_2.e = v14_1;
                                                                v4_2.l = v7_22;
                                                                v4_2.m = v11_19;
                                                                v4_2.n = v1_9;
                                                                v4_2.t = 7;
                                                                if (com.yunke.rpa.uni.UiObject.B(v19_25, 0, 0, v4_2, 2, 0) != v3_17) {
                                                                    v0_54 = v1_9;
                                                                    v1_2 = v4_2;
                                                                    v4_31 = v11_19;
                                                                    v11_20 = v9_16;
                                                                    v9_18 = v14_1;
                                                                    v14_8 = v15_20;
                                                                    v1_2.a = v14_8;
                                                                    v1_2.b = v12_1;
                                                                    v1_2.c = v11_20;
                                                                    v1_2.d = v10_34;
                                                                    v1_2.e = v9_18;
                                                                    v1_2.l = v7_22;
                                                                    v1_2.m = v4_31;
                                                                    v1_2.n = v0_54;
                                                                    v1_2.t = 8;
                                                                    if (v14_8.V0(1500, v1_2) != v3_17) {
                                                                        int v2_31 = v10_34;
                                                                        v10_1 = v14_8;
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表点击查看历史消息");
                                                                        if (v0_54 != (v4_31 - 1)) {
                                                                            v15_0 = v2_31;
                                                                            v6_0 = v3_17;
                                                                            v16_0 = v8_37;
                                                                            v14_1 = v9_18;
                                                                            v9_16 = v11_20;
                                                                            v20_0 = v13_10;
                                                                            v18 = 1;
                                                                            v3_10 = p37;
                                                                            v11_19 = v4_31;
                                                                            v4_2 = v1_2;
                                                                            v1_9 = v0_54;
                                                                            v0_5 = v25_1;
                                                                        } else {
                                                                            v1_2.a = v10_1;
                                                                            v1_2.b = v12_1;
                                                                            v1_2.c = v11_20;
                                                                            v1_2.d = v9_18;
                                                                            v1_2.e = 0;
                                                                            v1_2.l = v7_22;
                                                                            v1_2.t = 9;
                                                                            v0_57 = v10_1.K0(v2_31, v1_2);
                                                                            if (v0_57 != v3_17) {
                                                                                v4_32 = v9_18;
                                                                                v9_20 = v12_1;
                                                                                if (((Boolean) v0_57).booleanValue()) {
                                                                                    v6_0 = v3_17;
                                                                                    v14_1 = v4_32;
                                                                                    v16_0 = v8_37;
                                                                                    v12_1 = v9_20;
                                                                                    v9_16 = v11_20;
                                                                                    v20_0 = v13_10;
                                                                                    v0_5 = v25_1;
                                                                                    v3_10 = p37;
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                                v6_0 = v3_17;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (v1_9 != (v11_19 - 1)) {
                                                                v0_5 = v5_26;
                                                                v26_0 = v6_14;
                                                                v16_0 = v8_37;
                                                                v20_0 = v13_10;
                                                                v6_0 = v3_17;
                                                                v3_10 = p37;
                                                            } else {
                                                                v4_2.a = v15_20;
                                                                v4_2.b = v12_1;
                                                                v4_2.c = v9_16;
                                                                v4_2.d = v14_1;
                                                                v4_2.e = 0;
                                                                v4_2.l = v7_22;
                                                                v4_2.t = 6;
                                                                v0_64 = v15_20.K0(v10_34, v4_2);
                                                                if (v0_64 != v3_17) {
                                                                    v1_2 = v4_2;
                                                                    v4_33 = v14_1;
                                                                    v10_1 = v15_20;
                                                                    if (((Boolean) v0_64).booleanValue()) {
                                                                        v14_1 = v4_33;
                                                                        v0_5 = v5_26;
                                                                        v26_0 = v6_14;
                                                                        v16_0 = v8_37;
                                                                        v20_0 = v13_10;
                                                                        v6_0 = v3_17;
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (v1_9 != (v11_19 - 1)) {
                                                            v0_5 = v5_26;
                                                            v26_0 = v6_14;
                                                            v16_0 = v8_37;
                                                            v20_0 = v13_10;
                                                            v18 = 1;
                                                        } else {
                                                            v4_2.a = v15_20;
                                                            v4_2.b = v12_1;
                                                            v4_2.c = v9_16;
                                                            v4_2.d = v14_1;
                                                            v4_2.e = 0;
                                                            v4_2.l = v7_22;
                                                            v4_2.t = 5;
                                                            v0_74 = v15_20.K0(v10_34, v4_2);
                                                            if (v0_74 != v3_17) {
                                                                v1_2 = v4_2;
                                                                v4_33 = v14_1;
                                                                v10_1 = v15_20;
                                                                if (((Boolean) v0_74).booleanValue()) {
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    v15_0 = v10_34;
                                                    v10_1 = v15_20;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v39_1);
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v39_1);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "扫描60轮未匹配到目标，放弃本条");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_43);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v39_1);
                    }
                } else {
                }
            case 1:
                boolean v19_22 = v0_28;
                v39_1 = 0;
                boolean v0_151 = v1_2.l;
                Object v4_56 = ((String) v1_2.c);
                Object v7_60 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                int v9_57 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_22);
                v11_38 = v9_57;
                v10_43 = 1;
                v9_58 = v7_60;
                v7_31 = v4_56;
                v4_35 = v1_2;
                v1_42 = v0_151;
                v0_152 = v19_22;
                break;
            case 2:
                v39_1 = 0;
                v0_150 = v1_2.l;
                v4_54 = ((String) v1_2.c);
                v7_58 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v9_55 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                break;
            case 3:
                boolean v19_20 = v0_28;
                v39_1 = 0;
                boolean v0_148 = v1_2.l;
                Object v4_52 = ((String) v1_2.c);
                Object v7_55 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                int v9_53 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_20);
                v10_1 = v9_53;
                v9_21 = v7_55;
                v7_24 = v4_52;
                v4_2 = v1_2;
                v1_41 = v0_148;
                v0_149 = v19_20;
                break;
            case 4:
                boolean v19_19 = v0_28;
                v39_1 = 0;
                boolean v0_146 = v1_2.n;
                Object v4_49 = v1_2.m;
                v7_22 = v1_2.l;
                int v9_51 = ((StringBuilder) v1_2.e);
                v10_34 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                Object v11_37 = ((String) v1_2.c);
                v12_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                Object v14_27 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_19);
                v15_20 = v14_27;
                v14_1 = v9_51;
                v9_16 = v11_37;
                v11_19 = v4_49;
                v4_2 = v1_2;
                v1_9 = v0_146;
                v0_147 = v19_19;
                break;
            case 5:
                boolean v19_18 = v0_28;
                boolean v0_145 = v1_2.l;
                v4_33 = ((StringBuilder) v1_2.d);
                Object v7_53 = ((String) v1_2.c);
                int v9_49 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_18);
                v12_1 = v9_49;
                v9_16 = v7_53;
                v7_22 = v0_145;
                v0_74 = v19_18;
                break;
            case 6:
                boolean v19_17 = v0_28;
                boolean v0_144 = v1_2.l;
                v4_33 = ((StringBuilder) v1_2.d);
                Object v7_51 = ((String) v1_2.c);
                int v9_47 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_17);
                v12_1 = v9_47;
                v9_16 = v7_51;
                v7_22 = v0_144;
                v0_64 = v19_17;
                break;
            case 7:
                v0_54 = v1_2.n;
                v4_31 = v1_2.m;
                v7_22 = v1_2.l;
                v9_18 = ((StringBuilder) v1_2.e);
                v10_34 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v11_20 = ((String) v1_2.c);
                v12_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v14_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                break;
            case 8:
                v0_54 = v1_2.n;
                v4_31 = v1_2.m;
                v7_22 = v1_2.l;
                v9_18 = ((StringBuilder) v1_2.e);
                v10_34 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v11_20 = ((String) v1_2.c);
                v12_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v14_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                break;
            case 9:
                boolean v19_14 = v0_28;
                boolean v0_143 = v1_2.l;
                v4_32 = ((StringBuilder) v1_2.d);
                Object v7_49 = ((String) v1_2.c);
                v9_20 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_14);
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v11_20 = v7_49;
                v7_22 = v0_143;
                v0_57 = v19_14;
                break;
            case 10:
                boolean v19_13 = v0_28;
                boolean v0_142 = v1_2.l;
                Object v4_45 = ((StringBuilder) v1_2.d);
                Object v7_47 = ((String) v1_2.c);
                int v9_42 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_13);
                v14_1 = v4_45;
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v12_1 = v9_42;
                v20_0 = "";
                v4_2 = v1_2;
                v6_0 = v3_17;
                v9_16 = v7_47;
                v1_37 = v19_13;
                v3_10 = 20;
                v7_22 = v0_142;
                v0_5 = "---y==";
                break;
            case 11:
                boolean v19_12 = v0_28;
                boolean v0_141 = v1_2.l;
                Object v4_43 = ((StringBuilder) v1_2.d);
                Object v7_45 = ((String) v1_2.c);
                int v9_40 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_12);
                v14_1 = v4_43;
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v12_1 = v9_40;
                v20_0 = "";
                v4_2 = v1_2;
                v6_0 = v3_17;
                v9_16 = v7_45;
                v1_33 = v19_12;
                v3_10 = 20;
                v7_22 = v0_141;
                v0_5 = "---y==";
                break;
            case 12:
                boolean v19_11 = v0_28;
                v4_1 = v1_2.p;
                Object v7_41 = v1_2.o;
                int v9_37 = v1_2.n;
                int v10_33 = v1_2.m;
                Object v11_31 = v1_2.l;
                v12_0 = ((String) v1_2.k);
                Object v14_22 = ((String) v1_2.j);
                int v15_19 = ((String) v1_2.i);
                Object v20_7 = v1_2.q;
                Object v38_12 = ((String) v1_2.h);
                v21_0 = ((java.util.List) v1_2.g);
                int v22_3 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v23_2 = ((StringBuilder) v1_2.e);
                int v24_3 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                boolean v25_2 = ((String) v1_2.c);
                Object v26_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                boolean v0_140 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_11);
                v2_42 = v38_12;
                v16_0 = "android.widget.TextView";
                v8_38 = v10_33;
                v10_34 = v24_3;
                v24_0 = v20_7;
                v20_8 = "";
                v13_0 = v26_1;
                v26_0 = "点击列表坐标---index---x==";
                v6_0 = v3_17;
                v3_20 = v14_22;
                v14_0 = v11_31;
                v11_0 = v9_37;
                v9_16 = v25_2;
                v25_1 = "---y==";
                v5_0 = v1_2;
                v1_1 = v22_3;
                v22_4 = v7_41;
                v7_43 = v15_19;
                v15_20 = v0_140;
                v0_6 = v19_11;
                break;
            case 13:
                boolean v19_10 = v0_28;
                boolean v0_123 = v1_2.l;
                Object v4_41 = ((StringBuilder) v1_2.d);
                Object v7_40 = ((String) v1_2.c);
                int v9_36 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_10);
                v14_1 = v4_41;
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v12_1 = v9_36;
                v20_0 = "";
                v4_2 = v1_2;
                v6_0 = v3_17;
                v9_16 = v7_40;
                v1_47 = v19_10;
                v3_10 = 20;
                v7_22 = v0_123;
                v0_5 = "---y==";
                break;
            case 14:
                boolean v19_9 = v0_28;
                boolean v0_122 = v1_2.l;
                v4_28 = ((StringBuilder) v1_2.d);
                Object v7_38 = ((String) v1_2.c);
                int v9_34 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_9);
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v2_24 = v9_34;
                v6_0 = v3_17;
                v9_16 = v7_38;
                v7_3 = "";
                v13_1 = v0_122;
                v0_45 = v19_9;
                break;
            case 15:
                boolean v19_8 = v0_28;
                Object v4_38 = v1_2.m;
                Object v7_36 = v1_2.l;
                int v9_32 = ((String) v1_2.i);
                v10_4 = ((String) v1_2.h);
                Object v11_30 = ((String) v1_2.g);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v14_1 = ((StringBuilder) v1_2.e);
                v15_0 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                Object v20_6 = v1_2.n;
                Object v38_11 = ((String) v1_2.c);
                Object v21_11 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                boolean v0_121 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_8);
                v13_1 = v7_36;
                v7_3 = "";
                v2_1 = v1_2;
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v5_10 = v9_32;
                v8_1 = v11_30;
                v11_0 = v20_6;
                v1_8 = v21_11;
                v9_16 = v38_11;
                v6_0 = v3_17;
                v3_9 = v4_38;
                v4_10 = v0_121;
                v0_12 = v19_8;
                break;
            case 16:
                Object v4_37 = v1_2.m;
                Object v7_35 = v1_2.l;
                int v9_30 = ((String) v1_2.h);
                v10_4 = ((String) v1_2.g);
                Object v11_28 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_24 = ((StringBuilder) v1_2.e);
                Object v14_19 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v15_4 = ((String) v1_2.c);
                Object v20_5 = v1_2.n;
                Object v38_10 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v0_27 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v5_10 = v9_30;
                v2_4 = v20_5;
                v6_0 = v3_17;
                v3_9 = v4_37;
                v4_12 = v7_35;
                v20_0 = "";
                v7_11 = v14_19;
                v13_2 = v11_28;
                v14_1 = v12_24;
                v12_8 = v1_2;
                v1_8 = v38_10;
                break;
            case 17:
                v4_18 = v1_2.m;
                v7_21 = v1_2.l;
                v9_11 = ((String) v1_2.g);
                v10_18 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v11_17 = ((StringBuilder) v1_2.e);
                v12_15 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_4 = ((String) v1_2.c);
                v15_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                Object v20_4 = v1_2.n;
                v0_27 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v21_6 = v20_4;
                v6_0 = v3_17;
                v20_0 = "";
                break;
            case 18:
                v4_24 = v1_2.o;
                v7_18 = v1_2.n;
                v9_9 = v1_2.m;
                v10_13 = v1_2.l;
                v11_15 = ((String) v1_2.g);
                v12_13 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                Object v14_16 = ((StringBuilder) v1_2.e);
                int v15_14 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                Object v20_3 = v1_2.p;
                Object v38_9 = ((String) v1_2.c);
                Object v21_10 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                boolean v0_107 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v32_0 = v1_2;
                v25_1 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v2_9 = v14_16;
                v14_4 = v38_9;
                v1_12 = v0_107;
                v6_0 = v3_17;
                v3_13 = v15_14;
                v0_29 = v20_3;
                v15_5 = v21_10;
                v20_0 = "";
                break;
            case 19:
                v4_13 = v1_2.o;
                v7_18 = v1_2.n;
                int v9_26 = v1_2.m;
                int v10_27 = v1_2.l;
                v11_14 = ((String) v1_2.g);
                v12_12 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v14_6 = ((StringBuilder) v1_2.e);
                int v15_12 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                Object v38_8 = v1_2.p;
                Object v20_2 = ((String) v1_2.c);
                Object v21_9 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                boolean v0_100 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v6_0 = v3_17;
                v3_12 = "点击列表坐标---index---x==";
                v24_1 = v0_100;
                v0_5 = "---y==";
                v16_0 = "android.widget.TextView";
                v2_7 = v10_27;
                v5_12 = v15_12;
                v15_4 = v20_2;
                v10_10 = v1_2;
                v20_0 = "";
                v1_8 = v21_9;
                v21_5 = v9_26;
                v9_7 = v38_8;
                break;
            case 20:
                v4_15 = v1_2.m;
                Object v7_32 = v1_2.l;
                v9_15 = ((String) v1_2.g);
                int v10_26 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v11_7 = ((StringBuilder) v1_2.e);
                v12_9 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_4 = ((String) v1_2.c);
                v15_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                Object v38_7 = v1_2.n;
                boolean v0_93 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v8_18 = v10_26;
                v20_0 = "";
                v10_10 = v1_2;
                v6_0 = v3_17;
                v13_9 = v7_32;
                v7_18 = v38_7;
                v1_12 = v0_93;
                v0_5 = "---y==";
                break;
            case 21:
                Object v4_30 = v1_2.m;
                Object v7_23 = v1_2.l;
                int v9_19 = ((String) v1_2.g);
                int v10_22 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v11_7 = ((StringBuilder) v1_2.e);
                v12_9 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_4 = ((String) v1_2.c);
                v15_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                Object v38_6 = v1_2.n;
                boolean v0_73 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v31_2 = v9_19;
                v8_18 = v10_22;
                v20_0 = "";
                v10_10 = v1_2;
                v6_0 = v3_17;
                v9_0 = v7_23;
                v1_12 = v0_73;
                v7_5 = v4_30;
                v0_5 = "---y==";
                v4_6 = v38_6;
                break;
            case 22:
                v4_6 = v1_2.n;
                v7_5 = v1_2.m;
                v9_0 = v1_2.l;
                int v10_20 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v11_7 = ((StringBuilder) v1_2.e);
                v12_9 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_4 = ((String) v1_2.c);
                v15_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                boolean v19_0 = v0_28;
                boolean v0_37 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_0);
                v2_6 = v1_2;
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v8_18 = v10_20;
                v20_0 = "";
                v1_14 = v19_0;
                v6_0 = v3_17;
                v3_15 = v0_37;
                v0_5 = "---y==";
                break;
            case 23:
                v4_22 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v5_21 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                Object v6_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v6_0 = v3_17;
                v3_15 = v6_9;
                v0_32 = 0;
                break;
            case 24:
                kotlin.ResultKt.throwOnFailure(v0_28);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 25:
                v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v6_0 = v3_17;
                v0_19 = 0;
                break;
            case 26:
                kotlin.ResultKt.throwOnFailure(v0_28);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 27:
                v4_6 = v1_2.n;
                v7_5 = v1_2.m;
                v9_0 = v1_2.l;
                int v10_5 = ((StringBuilder) v1_2.e);
                Object v11_2 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_5 = ((String) v1_2.c);
                Object v14_3 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v15_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v11_7 = v10_5;
                v10_2 = v14_3;
                v14_4 = v12_5;
                v12_9 = v11_2;
                v2_6 = v1_2;
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v20_0 = "";
                v1_11 = v0_28;
                v6_0 = v3_17;
                v0_5 = "---y==";
                break;
            case 28:
                v4_6 = v1_2.n;
                v7_5 = v1_2.m;
                v9_0 = v1_2.l;
                v11_7 = ((StringBuilder) v1_2.e);
                v12_9 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_4 = ((String) v1_2.c);
                v10_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v15_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v0_5 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v20_0 = "";
                v6_0 = v3_17;
                break;
            case 29:
                v4_11 = v1_2.l;
                v7_10 = ((StringBuilder) v1_2.d);
                v9_16 = ((String) v1_2.c);
                v11_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v12_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v2_1 = v1_2;
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v20_0 = "";
                v1_23 = v0_28;
                v6_0 = v3_17;
                v0_5 = "---y==";
                v3_10 = 20;
                break;
            case 30:
                v4_34 = v1_2.l;
                v7_25 = ((StringBuilder) v1_2.d);
                v9_16 = ((String) v1_2.c);
                v14_10 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                Object v11_33 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v2_34 = v0_28;
                v0_5 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v10_1 = v11_33;
                v20_0 = "";
                v6_0 = v3_17;
                v3_10 = 20;
                break;
            case 31:
                Object v4_36 = v1_2.l;
                Object v14_14 = ((String) v1_2.c);
                Object v7_34 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2.b);
                v9_24 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_28);
                v4_35 = v1_2;
                v1_42 = v4_36;
                v2_37 = 0;
                v0_5 = "---y==";
                v26_0 = "点击列表坐标---index---x==";
                v16_0 = "android.widget.TextView";
                v20_0 = "";
                v5_31 = v14_14;
                int v17 = 2;
                v6_0 = v3_17;
                v14_10 = v7_34;
                v3_10 = 20;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v6_0;
    }

    public static final synthetic Object E(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.J0(p1);
    }

    static synthetic Object E0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.D0(p1, p2, p3);
    }

    public static final synthetic Object F(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K0(p1, p2);
    }

    private final Object F0(String p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object G(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.O0(p1, p2, p3);
    }

    private final Object G0(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object H(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.P0(p1, p2, p3);
    }

    private final Object H0(com.yunke.rpa.uni.UiObject p6, Boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$v v0_2;
        if (!(p8 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$v)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$v(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$v) p8);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$v) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$v) p8).e = (v1_2 - -2147483648);
            }
        }
        boolean v8_3;
        boolean v8_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v8_3 = com.yunke.rpa.uni.UiObject.E0(p6, 0, 0, 2, 0);
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
                v0_2.a = p6;
                v0_2.b = v8_3;
                v0_2.e = 1;
                if (this.V0(500, v0_2) != v1_1) {
                    p6.refresh();
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                Boolean v6_3 = v0_2.b;
                Object v7_7 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                v8_3 = v6_3;
                p6 = v7_7;
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_3);
    }

    public static final synthetic Object I(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Q0(p1, p2);
    }

    static synthetic Object I0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        return p0.H0(p1, p2, p3);
    }

    public static final synthetic Object J(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.V0(p1, p3);
    }

    private final Object J0(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$w)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$w(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$w) p13);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$w) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$w) p13).f = (v1_2 - -2147483648);
            }
        }
        Object v7_1;
        String v6_3;
        Object v13_2;
        String v2_6;
        String v2_0;
        Object v13_4 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_2.f;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            v13_2 = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(1, 5), kotlin.random.Random.Default);
            String v2_5 = com.yunke.helper.script.Script.a.n();
            String v6_1 = new StringBuilder();
            v6_1.append("随机滑动次数: ");
            v6_1.append(v13_2);
            com.yunke.util.j.a(v2_5, v6_1.toString());
            v2_6 = 0;
            if (v2_6 >= v13_2) {
                return kotlin.Unit.INSTANCE;
            } else {
                v0_2.a = v13_2;
                v0_2.b = v2_6;
                v0_2.c = v2_6;
                v0_2.f = 1;
                String v6_6 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.T(v0_2);
                if (v6_6 != v1_1) {
                    v7_1 = v13_2;
                    v13_4 = v6_6;
                    v6_3 = v2_6;
                    if (!((Boolean) v13_4).booleanValue()) {
                        com.yunke.helper.accessibility.n.k1(500, (com.blankj.utilcode.util.g1.g() + -400), 300, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                        Object v13_15 = com.yunke.helper.script.Script.a.n();
                        String v2_8 = (v2_6 + 1);
                        long v8_3 = new StringBuilder();
                        v8_3.append("完成第 ");
                        v8_3.append(v2_8);
                        v8_3.append(" 次滑动");
                        com.yunke.util.j.a(v13_15, v8_3.toString());
                        v0_2.a = v7_1;
                        v0_2.b = v6_3;
                        v0_2.f = 2;
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(2000, v0_2) != v1_1) {
                            v2_0 = v6_3;
                            v13_2 = v7_1;
                            v2_6 = (v2_0 + 1);
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                v2_6 = v0_2.c;
                v6_3 = v0_2.b;
                v7_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v13_4);
            } else {
                if (v2_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_0 = v0_2.b;
                    String v6_4 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v13_4);
                    v13_2 = v6_4;
                }
            }
        }
        return v1_1;
    }

    public static final synthetic Object K(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokSendActionModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.Y0(p1, p2, p3, p4);
    }

    private final Object K0(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public static final synthetic Object L(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, String p2, String p3, String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return p0.a1(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic Object M(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p3, kotlin.coroutines.Continuation p4)
    {
        return p0.b1(p1, p2, p3, p4);
    }

    public static final synthetic Object N(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.c1(p1);
    }

    public static final synthetic Object O(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.d1(p1, p2, p3);
    }

    private final Object O0(String p26, java.util.List p27, kotlin.coroutines.Continuation p28)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0;
        int v1_1;
        if (!(p28 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a0)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a0(this, p28);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a0) p28);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a0) p28).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a0) p28).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v5_11;
        Object v0_30;
        long v12_4;
        Object v5_13;
        String v6_10;
        Boolean v4_3;
        Boolean v4_5;
        Boolean v4_7;
        Boolean v4_8;
        Object v0_2;
        Object v5_2;
        Boolean v4_10;
        String v6_0;
        int v10_5;
        long v11_3;
        Boolean v4_12;
        String v6_2;
        Object v5_8;
        Object v5_9;
        Object v0_9 = v1_1.e;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v12_1 = 2;
        Object v14_2 = 1;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v0_2 = new java.util.ArrayList();
                v0_2.addAll(p27);
                Boolean v4_2 = com.yunke.helper.script.Script.a.n();
                Object v5_4 = new StringBuilder();
                v5_4.append("发送内容");
                v5_4.append(v0_2);
                com.yunke.util.j.a(v4_2, v5_4.toString());
                v4_3 = v2_0;
                v1_1.a = v4_3;
                v1_1.b = v0_2;
                v1_1.c = 0;
                v1_1.g = v14_2;
                if (v4_3.V0(500, v1_1) != v3_0) {
                    v5_2 = v0_2;
                    v6_0 = v4_3;
                    if (v5_2.size() != 0) {
                        v4_5 = ((com.yunke.repository.db.model.MsgContent) v5_2.get(0));
                        v5_2.remove(v4_5);
                        if (!android.text.TextUtils.isEmpty(v4_5.getAnswer())) {
                            Object v0_10 = com.yunke.rpa.api.By.a.q("EditText").w0(v14_2);
                            v1_1.a = v6_0;
                            v1_1.b = v5_2;
                            v1_1.c = v4_5;
                            v1_1.g = v12_1;
                            v0_9 = v0_10.l0(3000, v1_1);
                            if (v0_9 != v3_0) {
                                long v11_0;
                                Object v0_11 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                int v10_3 = com.yunke.helper.script.Script.a.n();
                                if (v0_11 == null) {
                                    v11_0 = 0;
                                } else {
                                    v11_0 = v14_2;
                                }
                                Object v14_1 = new StringBuilder();
                                v14_1.append("checkContacts eitNode =");
                                v14_1.append(v11_0);
                                v14_1.append(" ");
                                com.yunke.util.j.a(v10_3, v14_1.toString());
                                if (v0_11 != null) {
                                    v1_1.a = v6_0;
                                    v1_1.b = v5_2;
                                    v1_1.c = v4_5;
                                    v1_1.d = v0_11;
                                    v1_1.g = 3;
                                    Boolean v17_0 = v0_11;
                                    int v20_0 = v1_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v17_0, 0, 0, v20_0, 2, 0) != v3_0) {
                                        v10_5 = v6_0;
                                        v1_1 = v20_0;
                                        v6_2 = v5_2;
                                        v5_8 = v4_5;
                                        v4_7 = v17_0;
                                        v1_1.a = v10_5;
                                        v1_1.b = v6_2;
                                        v1_1.c = v5_8;
                                        v1_1.d = v4_7;
                                        v1_1.g = 4;
                                        if (v10_5.V0(1000, v1_1) != v3_0) {
                                            Boolean v17_1 = v4_7;
                                            int v18_1 = String.valueOf(v5_8.getAnswer());
                                            v1_1.a = v10_5;
                                            v1_1.b = v6_2;
                                            v1_1.c = 0;
                                            v1_1.d = 0;
                                            v1_1.g = 5;
                                            int v21_1 = v1_1;
                                            if (com.yunke.rpa.uni.UiObject.P0(v17_1, v18_1, 0, 0, v21_1, 4, 0) != v3_0) {
                                                v4_8 = v6_2;
                                                v5_9 = v10_5;
                                                v1_1 = v21_1;
                                                v1_1.a = v5_9;
                                                v1_1.b = v4_8;
                                                v1_1.g = 6;
                                                v11_3 = 1000;
                                                if (v5_9.V0(1000, v1_1) != v3_0) {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                    v1_1.a = v5_9;
                                                    v1_1.b = v4_8;
                                                    v1_1.g = 7;
                                                    if (v5_9.V0(v11_3, v1_1) != v3_0) {
                                                        Object v0_28 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).F(2000);
                                                        if ((v0_28 != null) && (!v0_28.isEmpty())) {
                                                            if (v0_28.size() <= 1) {
                                                                v0_30 = ((com.yunke.rpa.uni.UiObject) v0_28.get(0));
                                                            } else {
                                                                Object v0_32;
                                                                String v6_5 = v0_28.iterator();
                                                                if (v6_5.hasNext()) {
                                                                    v0_32 = v6_5.next();
                                                                    if (v6_5.hasNext()) {
                                                                        int v10_13 = ((com.yunke.rpa.uni.UiObject) v0_32).l().bottom;
                                                                        do {
                                                                            Object v14_3 = v6_5.next();
                                                                            long v11_5 = ((com.yunke.rpa.uni.UiObject) v14_3).l().bottom;
                                                                            if (v10_13 < v11_5) {
                                                                                v10_13 = v11_5;
                                                                                v0_32 = v14_3;
                                                                            }
                                                                        } while(v6_5.hasNext());
                                                                    }
                                                                } else {
                                                                    v0_32 = 0;
                                                                }
                                                                v0_30 = ((com.yunke.rpa.uni.UiObject) v0_32);
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到多个发送按钮，选择最下面的按钮");
                                                            }
                                                        } else {
                                                            v0_30 = 0;
                                                        }
                                                        if (v0_30 != null) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "checkContacts eitNode 777 ");
                                                            if (v0_30 != null) {
                                                                int v10 = 2000;
                                                                v4_12 = v0_30;
                                                                Object v0_43 = v4_8;
                                                                if (v4_12 != null) {
                                                                    v1_1.a = v5_9;
                                                                    v1_1.b = v0_43;
                                                                    v1_1.c = v4_12;
                                                                    v1_1.g = 10;
                                                                    long v12_3 = v5_9.T(v1_1);
                                                                    if (v12_3 != v3_0) {
                                                                        v5_13 = v0_43;
                                                                        v0_9 = v12_3;
                                                                        v12_4 = v5_9;
                                                                        if (!((Boolean) v0_9).booleanValue()) {
                                                                            Object v0_46 = com.yunke.helper.script.Script.a;
                                                                            com.yunke.util.j.a(v0_46.n(), "checkContacts eitNode 888 ");
                                                                            if ((!v4_12.isClickable()) || (!v4_12.isEnabled())) {
                                                                                v6_10 = 2;
                                                                                v1_1.a = v12_4;
                                                                                v1_1.b = v5_13;
                                                                                v1_1.c = 0;
                                                                                v1_1.g = 11;
                                                                                int v21_2 = v1_1;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v4_12, 0, 0, v21_2, 2, 0) != v3_0) {
                                                                                    v4_10 = v5_13;
                                                                                    v5_11 = v12_4;
                                                                                    v1_1 = v21_2;
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode clicks=");
                                                                                    v0_2 = v4_10;
                                                                                    v4_3 = v5_11;
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                v6_10 = 2;
                                                                                com.yunke.rpa.uni.UiObject.u(v4_12, 0, 0, 2, 0);
                                                                                com.yunke.util.j.a(v0_46.n(), "sendNode click=");
                                                                                v0_2 = v5_13;
                                                                                v4_3 = v12_4;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                    Object v0_55 = com.yunke.helper.script.Script.a.n();
                                                                    int v1_5 = new StringBuilder();
                                                                    v1_5.append("privateLetterSendNode =");
                                                                    v1_5.append(0);
                                                                    v1_5.append(" ");
                                                                    com.yunke.util.j.a(v0_55, v1_5.toString());
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                Object v0_42 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                                v1_1.a = v5_9;
                                                                v1_1.b = v4_8;
                                                                v1_1.g = 9;
                                                                v0_9 = v0_42.l0(2000, v1_1);
                                                                if (v0_9 != v3_0) {
                                                                    v0_30 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            }
                                                        } else {
                                                            Object v0_37 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                            v1_1.a = v5_9;
                                                            v1_1.b = v4_8;
                                                            v1_1.g = 8;
                                                            v0_9 = v0_37.l0(2000, v1_1);
                                                            if (v0_9 != v3_0) {
                                                                v0_30 = ((com.yunke.rpa.uni.UiObject) v0_9);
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
                                        return v3_0;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_2);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_2);
                    }
                } else {
                    return v3_0;
                }
            case 1:
                Boolean v4_24 = ((java.util.List) v1_1.b);
                Object v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v6_0 = v5_1;
                v5_2 = v4_24;
                break;
            case 2:
                v4_5 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v5_2 = ((java.util.List) v1_1.b);
                v6_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 3:
                v4_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v5_8 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v6_2 = ((java.util.List) v1_1.b);
                v10_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 4:
                v4_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v5_8 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v6_2 = ((java.util.List) v1_1.b);
                v10_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 5:
                v4_8 = ((java.util.List) v1_1.b);
                v5_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 6:
                v4_8 = ((java.util.List) v1_1.b);
                v5_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v11_3 = 1000;
                break;
            case 7:
                v4_8 = ((java.util.List) v1_1.b);
                v5_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 8:
                v4_8 = ((java.util.List) v1_1.b);
                v5_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 9:
                v4_8 = ((java.util.List) v1_1.b);
                v5_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10 = 2000;
                break;
            case 10:
                v4_12 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_13 = ((java.util.List) v1_1.b);
                String v6_18 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12_4 = v6_18;
                v10 = 2000;
                break;
            case 11:
                v4_10 = ((java.util.List) v1_1.b);
                v5_11 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v6_10 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v12_1 = v6_10;
        v14_2 = 1;
    }

    public static final synthetic Object P(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.e1(p1, p2, p3);
    }

    private final Object P0(String p18, int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b0)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b0(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b0) p20);
            Object v3_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b0) p20).g;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b0) p20).g = (v3_15 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b0 v6 = v2_1;
        int v8_15;
        String v5_2;
        int v7_11;
        Object v1_39;
        Object v3_5;
        int v8_16;
        int v7_12;
        Object v1_24;
        String v5_5;
        Object v3_12;
        Object v3_3;
        String v5_1;
        int v7_10;
        StringBuilder v13_0;
        Object v1_3 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6.a = this;
                v1_39 = p19;
                v6.b = p19;
                v6.g = 1;
                if (this.V0(1500, v6) != v2_2) {
                    v5_1 = this;
                    Object v3_20 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                    v6.a = v5_1;
                    v6.b = v1_39;
                    v6.g = 2;
                    Object v3_21 = v3_20.l0(2000, v6);
                    if (v3_21 != v2_2) {
                        v3_3 = v1_39;
                        v1_3 = v3_21;
                        v1_24 = ((com.yunke.rpa.uni.UiObject) v1_3);
                        if (v1_24 != null) {
                            v13_0 = 2;
                            v7_12 = v3_3;
                            v8_16 = v5_1;
                            v5_5 = (v1_24.l().left + ((v1_24.l().right - v1_24.l().left) / v13_0));
                            v3_12 = (v1_24.l().top - ((v1_24.l().bottom - v1_24.l().top) * v13_0));
                            v6.a = v8_16;
                            v6.b = v7_12;
                            v6.c = v5_5;
                            v6.d = v3_12;
                            v6.g = 8;
                            if (com.yunke.rpa.api.By.a.P(v5_5, v3_12, v6) != v2_2) {
                                Object v1_30 = com.yunke.helper.script.Script.a.n();
                                int v4_24 = new StringBuilder();
                                v4_24.append("x==");
                                v4_24.append(v5_5);
                                v4_24.append("-----y==");
                                v4_24.append(v3_12);
                                v4_24.append("--");
                                com.yunke.util.j.a(v1_30, v4_24.toString());
                                v6.a = 0;
                                v6.g = 9;
                                v1_3 = v8_16.W(v7_12, v6);
                                if (v1_3 != v2_2) {
                                    if (!((Boolean) v1_3).booleanValue()) {
                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v13_0, 0);
                                    }
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                } else {
                                }
                            } else {
                            }
                        } else {
                            Object v1_2 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            v6.a = v5_1;
                            v6.b = v3_3;
                            v6.g = 3;
                            v1_3 = v1_2.l0(1000, v6);
                            if (v1_3 != v2_2) {
                                Object v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                if (v1_4 == null) {
                                    v13_0 = 2;
                                    v6.a = v5_1;
                                    v6.b = v3_3;
                                    v6.g = 6;
                                    v7_11 = 2000;
                                    if (v5_1.V0(2000, v6) != v2_2) {
                                        Object v1_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                                        v6.a = v5_1;
                                        v6.b = v3_3;
                                        v6.g = 7;
                                        v1_3 = v1_23.l0(v7_11, v6);
                                        if (v1_3 != v2_2) {
                                            v1_24 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                            if (v1_24 != null) {
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    int v7_3 = com.yunke.rpa.api.By.a;
                                    p18 = 2;
                                    int v4_4 = com.yunke.rpa.uni.BySelector.G(v7_3.n(v1_4.l().right, v1_4.l().top, com.blankj.utilcode.util.g1.d(), v1_4.l().bottom).m("android.widget.ImageView"), 0, 1, 0);
                                    if (v4_4 != 0) {
                                        Object v1_6 = com.yunke.helper.script.Script.a.n();
                                        int v7_4 = v4_4.size();
                                        int v8_4 = new StringBuilder();
                                        v8_4.append(v7_4);
                                        v8_4.append("-------imageview点击");
                                        com.yunke.util.j.a(v1_6, v8_4.toString());
                                        Object v1_10 = ((com.yunke.rpa.uni.UiObject) v4_4.get((v4_4.size() - 1)));
                                        v6.a = v5_1;
                                        v6.b = v3_3;
                                        v6.g = 5;
                                        v13_0 = 2;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v6, 2, 0) != v2_2) {
                                        } else {
                                        }
                                    } else {
                                        int v4_9 = (v1_4.l().top + ((v1_4.l().bottom - v1_4.l().top) / 2));
                                        int v8_12 = com.yunke.common.utils.e0.b(com.yunke.helper.UiApp.mContext);
                                        Object v1_16 = ((v8_12 - ((v8_12 - v1_4.l().right) / 2)) - 10);
                                        v6.a = v5_1;
                                        v6.b = v3_3;
                                        v6.c = v4_9;
                                        v6.d = v1_16;
                                        v6.g = 4;
                                        if (v7_3.P(v1_16, v4_9, v6) != v2_2) {
                                            v7_10 = v3_3;
                                            v8_15 = v5_1;
                                            v3_5 = v1_16;
                                            v5_2 = v4_9;
                                            Object v1_18 = com.yunke.helper.script.Script.a.n();
                                            int v4_11 = new StringBuilder();
                                            v4_11.append("x=");
                                            v4_11.append(v3_5);
                                            v4_11.append("---y=");
                                            v4_11.append(v5_2);
                                            com.yunke.util.j.a(v1_18, v4_11.toString());
                                            v13_0 = p18;
                                            v3_3 = v7_10;
                                            v5_1 = v8_15;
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
                }
            case 1:
                Object v3_16 = v6.b;
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_39 = v3_16;
                break;
            case 2:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_5 = v6.d;
                v5_2 = v6.c;
                v7_10 = v6.b;
                v8_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                p18 = 2;
                break;
            case 5:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 2;
                break;
            case 6:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_11 = 2000;
                v13_0 = 2;
                break;
            case 7:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 2;
                break;
            case 8:
                v3_12 = v6.d;
                v5_5 = v6.c;
                v7_12 = v6.b;
                v8_16 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 2;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object Q(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f1(p1, p2);
    }

    private final Object Q0(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object R(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h1(p1);
    }

    private final Object S(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object T(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.i;
            if (v1_1 == null) {
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.i = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object U(java.util.List p11, kotlin.coroutines.Continuation p12)
    {
        int v11_5 = ((com.yunke.repository.db.model.MsgContent) kotlin.collections.CollectionsKt.lastOrNull(p11));
        if (v11_5 != 0) {
            int v11_4 = v11_5.getAnswer();
            if (v11_4 != 0) {
                if (kotlin.text.StringsKt.isBlank(v11_4)) {
                    v11_4 = 0;
                }
                if (v11_4 != 0) {
                    String v0_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1), 0, 1, 0);
                    if ((v0_4 != null) && (!v0_4.isEmpty())) {
                        Object v1_4 = new java.util.ArrayList();
                        Object v3_0 = v0_4.iterator();
                        while (v3_0.hasNext()) {
                            String v4_0 = v3_0.next();
                            java.util.Iterator v6_2 = ((com.yunke.rpa.uni.UiObject) v4_0).Q0();
                            if ((v6_2 != null) && ((v6_2.length() != 0) && ((kotlin.jvm.internal.Intrinsics.areEqual(v6_2, v11_4)) || (kotlin.text.StringsKt.contains$default(v6_2, v11_4, 0, 2, 0))))) {
                                v1_4.add(v4_0);
                            }
                        }
                        Object v1_6;
                        int v11_6 = v1_4.iterator();
                        if (v11_6.hasNext()) {
                            v1_6 = v11_6.next();
                            if (v11_6.hasNext()) {
                                Object v3_5 = ((com.yunke.rpa.uni.UiObject) v1_6).l().bottom;
                                do {
                                    String v4_2 = v11_6.next();
                                    java.util.Iterator v6_6 = ((com.yunke.rpa.uni.UiObject) v4_2).l().bottom;
                                    if (v3_5 < v6_6) {
                                        v1_6 = v4_2;
                                        v3_5 = v6_6;
                                    }
                                } while(v11_6.hasNext());
                            }
                        } else {
                            v1_6 = 0;
                        }
                        Object v1_7 = ((com.yunke.rpa.uni.UiObject) v1_6);
                        if (v1_7 != null) {
                            int v11_8 = v1_7.l().bottom;
                            Object v1_9 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.f.iterator();
                            while (v1_9.hasNext()) {
                                Object v3_7 = v1_9.next();
                                String v4_5 = ((String) v3_7);
                                if ((v0_4 == null) || (!v0_4.isEmpty())) {
                                    java.util.Iterator v6_8 = v0_4.iterator();
                                    while (v6_8.hasNext()) {
                                        int v7_6 = ((com.yunke.rpa.uni.UiObject) v6_8.next());
                                        boolean v8_0 = v7_6.Q0();
                                        if ((v8_0) && ((v8_0.length() != 0) && ((kotlin.text.StringsKt.contains$default(v8_0, v4_5, 0, 2, 0)) && (v7_6.l().top >= v11_8)))) {
                                            return v3_7;
                                        }
                                    }
                                }
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送失败提示检测: 未找到最后发送文本的节点");
                            return 0;
                        }
                    }
                }
            }
        }
        return 0;
    }

    private final Object V(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p7, boolean p8, boolean p9, kotlin.coroutines.Continuation p10)
    {
        String v10_1 = com.yunke.login.l0.C().userId;
        if (v10_1 == null) {
            v10_1 = "";
        }
        String v2 = v10_1;
        if (p8 == null) {
            com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao v0_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v0_1).getXhsVideoCommentAggregateChatDao().updateAggregateChatSend(p9, v2, p7.getId(), 0, (p7.getFailuresNumber() + 1));
        } else {
            android.app.Application v9_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v9_1).getXhsVideoCommentAggregateChatDao().deleteTask(v2, p7.getId());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object V0(long p7, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c0 v0_2;
        if (!(p9 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c0)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c0) p9);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c0) p9).c = (v1_2 - -2147483648);
            }
        }
        int v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.random.Random$Default v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v9_1);
                kotlin.Unit v7_2 = kotlin.ranges.RangesKt.coerceAtLeast((p7 + ((long) kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 3500), kotlin.random.Random.Default))), 500);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(v7_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object W(int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a) p20);
            Boolean v3_16 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a) p20).g;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$a) p20).g = (v3_16 - -2147483648);
            }
        }
        Boolean v6_0 = v2_1;
        int v4_4;
        int v4_9;
        int v5_6;
        int v8_15;
        int v11_2;
        Boolean v7_19;
        Boolean v1_1;
        Boolean v3_6;
        Boolean v7_12;
        int v4_3;
        Boolean v3_12;
        int v5_0;
        int v9_0;
        Boolean v1_18;
        Boolean v1_2 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_0.a = this;
                v1_1 = p19;
                v6_0.c = p19;
                v6_0.g = 1;
                if (this.V0(2000, v6_0) != v2_2) {
                    v5_0 = this;
                    Boolean v3_3 = com.yunke.rpa.api.By.a.q("TextView").n0("全部");
                    v6_0.a = v5_0;
                    v6_0.c = v1_1;
                    v6_0.g = 2;
                    Boolean v3_4 = v3_3.l0(1000, v6_0);
                    if (v3_4 != v2_2) {
                        v3_6 = v1_1;
                        v1_2 = v3_4;
                        int v8_0;
                        Boolean v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        Boolean v7_2 = com.yunke.helper.script.Script.a.n();
                        if (v1_3 == null) {
                            v8_0 = 0;
                        } else {
                            v8_0 = 1;
                        }
                        int v11_1 = new StringBuilder();
                        v11_1.append("全部");
                        v11_1.append(v8_0);
                        com.yunke.util.j.a(v7_2, v11_1.toString());
                        if (v1_3 == null) {
                            int v16 = v5_0;
                            v9_0 = 2000;
                            v11_2 = 0;
                            v6_0.a = v5_0;
                            v6_0.c = v3_6;
                            v6_0.g = 7;
                            v1_2 = v5_0.T(v6_0);
                            if (v1_2 != v2_2) {
                                v4_4 = v5_0;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    Boolean v1_16 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
                                    v6_0.a = v4_4;
                                    v6_0.c = v3_6;
                                    v6_0.g = 8;
                                    v1_2 = v1_16.l0(v9_0, v6_0);
                                    if (v1_2 != v2_2) {
                                        int v8_3;
                                        Boolean v1_17 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        int v5_4 = com.yunke.helper.script.Script.a;
                                        Boolean v7_5 = v5_4.n();
                                        if (v1_17 != null) {
                                            v8_3 = v11_2;
                                        } else {
                                            v8_3 = 1;
                                        }
                                        int v9_3 = new StringBuilder();
                                        v9_3.append("vpNode");
                                        v9_3.append(v8_3);
                                        com.yunke.util.j.a(v7_5, v9_3.toString());
                                        if (v1_17 != null) {
                                            v1_18 = v1_17.N(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                            if (v1_18 != null) {
                                                Boolean v7_10 = v1_18.p();
                                                int v5_5 = v5_4.n();
                                                int v8_7 = new StringBuilder();
                                                v8_7.append("recyclerView");
                                                v8_7.append(v11_2);
                                                v8_7.append("---size");
                                                v8_7.append(v7_10);
                                                com.yunke.util.j.a(v5_5, v8_7.toString());
                                                if (v7_10 != null) {
                                                    if (v3_6 > v7_10) {
                                                        v3_6 = v7_10;
                                                    }
                                                    v5_6 = v11_2;
                                                    if (v5_6 >= v3_6) {
                                                        Boolean v1_21 = com.yunke.rpa.api.By.a.S0("发送").w0(1);
                                                        v6_0.a = v4_4;
                                                        v6_0.b = 0;
                                                        v6_0.g = 11;
                                                        v1_2 = v1_21.l0(3000, v6_0);
                                                        if (v1_2 != v2_2) {
                                                            v3_12 = v4_4;
                                                            int v5_7;
                                                            v7_12 = v6_0;
                                                            int v4_7 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                            Boolean v1_23 = com.yunke.helper.script.Script.a.n();
                                                            if (v4_7 != 0) {
                                                                v5_7 = v11_2;
                                                            } else {
                                                                v5_7 = 1;
                                                            }
                                                            com.yunke.util.j.a(v1_23, String.valueOf(v5_7));
                                                            if (v4_7 == 0) {
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v11_2, v11_2, 2, 0);
                                                                v7_12.a = 0;
                                                                v7_12.g = 14;
                                                                v1_2 = v3_12.T(v7_12);
                                                                if (v1_2 != v2_2) {
                                                                    if (!((Boolean) v1_2).booleanValue()) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                v7_12.a = v3_12;
                                                                v7_12.g = 12;
                                                                if (com.yunke.rpa.uni.UiObject.B(v4_7, 0, 0, v7_12, 2, 0) != v2_2) {
                                                                    v6_0 = v7_12;
                                                                    v6_0.a = v3_12;
                                                                    v6_0.g = 13;
                                                                    if (v3_12.V0(3000, v6_0) != v2_2) {
                                                                        v7_12 = v6_0;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        Boolean v7_14 = v1_18.o(v5_6);
                                                        if (v7_14 != null) {
                                                            int v10_5 = (v7_14.l().right - ((v7_14.l().right - v7_14.l().left) / 25));
                                                            Boolean v7_17 = (v7_14.l().top + ((v7_14.l().bottom - v7_14.l().top) / 25));
                                                            v6_0.a = v4_4;
                                                            v6_0.b = v1_18;
                                                            v6_0.c = v5_6;
                                                            v6_0.d = v3_6;
                                                            v6_0.g = 9;
                                                            if (com.yunke.rpa.api.By.a.P(v10_5, v7_17, v6_0) != v2_2) {
                                                                v7_19 = v1_18;
                                                                v8_15 = v4_4;
                                                                v4_9 = v5_6;
                                                                v6_0.a = v8_15;
                                                                v6_0.b = v7_19;
                                                                v6_0.c = v4_9;
                                                                v6_0.d = v3_6;
                                                                v6_0.g = 10;
                                                                if (v8_15.V0(1000, v6_0) != v2_2) {
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                        }
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                }
                                            }
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            v6_0.a = v5_0;
                            v6_0.c = v3_6;
                            v6_0.g = 3;
                            v9_0 = 2000;
                            v11_2 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v6_0, 2, 0) != v2_2) {
                                v4_3 = v5_0;
                                v6_0.a = v4_3;
                                v6_0.c = v3_6;
                                v6_0.g = 4;
                                if (v4_3.V0(v9_0, v6_0) != v2_2) {
                                    v6_0.a = v4_3;
                                    v6_0.c = v3_6;
                                    v6_0.g = 5;
                                    if (v4_3.j0(v6_0) != v2_2) {
                                        v6_0.a = v4_3;
                                        v6_0.c = v3_6;
                                        v6_0.g = 6;
                                        if (v4_3.V0(1000, v6_0) != v2_2) {
                                            v5_0 = v4_3;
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
            case 1:
                Boolean v3_17 = v6_0.c;
                v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_17;
                break;
            case 2:
                v3_6 = v6_0.c;
                v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 4:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 5:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 6:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 7:
                v3_6 = v6_0.c;
                v4_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 8:
                v3_6 = v6_0.c;
                v4_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 9:
                v3_6 = v6_0.d;
                v4_9 = v6_0.c;
                v7_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 10:
                v3_6 = v6_0.d;
                v4_9 = v6_0.c;
                v7_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 11:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 12:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 13:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_18 = v7_19;
        v5_6 = (v4_9 + 1);
        v4_4 = v8_15;
    }

    private final Object X(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$b) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_5 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("图片,第").w0(1);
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
        if (v7_1 == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public static synthetic Object X0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.TiktokSendActionModel p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.W0(p2, p3, p4, p5);
    }

    private final Object Y(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c) p7);
            int v1_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$c) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.V0(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            com.yunke.rpa.uni.UiObject v7_10;
            int v2_2 = v7_8.size();
            if (v2_2 == 1) {
                v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            } else {
                if (v2_2 == 2) {
                    v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
                } else {
                    v7_10 = 0;
                }
            }
            if (v7_10 != null) {
                return v7_10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object Y0(String p11, com.yunke.repository.db.table.AppInstanceModel p12, com.yunke.repository.model.TiktokSendActionModel p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e0 v0_2;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e0)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e0(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e0) p14);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e0) p14).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e0) p14).i = (v1_2 - -2147483648);
            }
        }
        String v6_1;
        Object v14_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_8;
        Object v11_7;
        Object v12_3;
        Object v12_4;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_9;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_11;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_15;
        Object v11_1;
        Object v14_3 = v0_2.g;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = 1;
        switch (v0_2.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_3);
                v14_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) new com.google.gson.Gson().fromJson(p11, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel));
                if (v14_1 != null) {
                    v0_2.a = this;
                    v0_2.b = p11;
                    v0_2.c = p12;
                    v0_2.d = p13;
                    v0_2.e = v14_1;
                    v0_2.i = 1;
                    if (this.G0(v0_2) != v1_1) {
                        v6_1 = this;
                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_5 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v7_1 = new StringBuilder();
                        v7_1.append("小红书评论互动回复实体---");
                        v7_1.append(p11);
                        com.yunke.util.j.a(v2_5, v7_1.toString());
                        v0_2.a = v6_1;
                        v0_2.b = p12;
                        v0_2.c = p13;
                        v0_2.d = v14_1;
                        v0_2.e = 0;
                        v0_2.i = 2;
                        Object v11_6 = v6_1.T(v0_2);
                        if (v11_6 != v1_1) {
                            v13_1 = v11_6;
                            v11_1 = p12;
                            v12_3 = p13;
                            v2_8 = v6_1;
                            if (!((Boolean) v13_1).booleanValue()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入小红书，请稍等...");
                                v0_2.a = v2_8;
                                v0_2.b = v12_3;
                                v0_2.c = v14_1;
                                v0_2.d = v11_1;
                                v0_2.i = 3;
                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_8 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v0_2);
                                if (v13_8 != v1_1) {
                                    v13_9 = v12_3;
                                    v12_4 = v14_1;
                                    v14_3 = v13_8;
                                    if (((Boolean) v14_3).booleanValue()) {
                                        v0_2.a = v2_8;
                                        v0_2.b = v13_9;
                                        v0_2.c = v12_4;
                                        v0_2.d = v11_1;
                                        v0_2.i = 4;
                                        v14_3 = v2_8.T(v0_2);
                                        if (v14_3 != v1_1) {
                                            if (!((Boolean) v14_3).booleanValue()) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                if (v13_9 != null) {
                                                    if ((android.text.TextUtils.isEmpty(v13_9.getId())) || (!kotlin.jvm.internal.Intrinsics.areEqual(v12_4.getThirdUserId(), v13_9.getId()))) {
                                                        Object v14_18 = 0;
                                                    } else {
                                                        v14_18 = 1;
                                                    }
                                                    if ((android.text.TextUtils.isEmpty(v13_9.getName())) || (!kotlin.jvm.internal.Intrinsics.areEqual(v12_4.getThirdUserNickName(), v13_9.getName()))) {
                                                        v3_0 = 0;
                                                    }
                                                    if ((v14_18 != null) || (v3_0 != 0)) {
                                                        v0_2.a = v2_8;
                                                        v0_2.b = v12_4;
                                                        v0_2.c = v11_1;
                                                        v0_2.d = 0;
                                                        v0_2.i = 7;
                                                        v14_3 = v2_8.T(v0_2);
                                                        if (v14_3 != v1_1) {
                                                            v13_15 = v2_8;
                                                            if (!((Boolean) v14_3).booleanValue()) {
                                                                v0_2.a = v13_15;
                                                                v0_2.b = v12_4;
                                                                v0_2.c = v11_1;
                                                                v0_2.i = 8;
                                                                v14_3 = v13_15.c1(v0_2);
                                                                if (v14_3 != v1_1) {
                                                                    if (((Boolean) v14_3).booleanValue()) {
                                                                        v0_2.a = v13_15;
                                                                        v0_2.b = v12_4;
                                                                        v0_2.c = v11_1;
                                                                        v0_2.i = 10;
                                                                        v14_3 = v13_15.T(v0_2);
                                                                        if (v14_3 != v1_1) {
                                                                            if (!((Boolean) v14_3).booleanValue()) {
                                                                                v0_2.a = v13_15;
                                                                                v0_2.b = v12_4;
                                                                                v0_2.c = v11_1;
                                                                                v0_2.i = 11;
                                                                                v14_3 = v13_15.h1(v0_2);
                                                                                if (v14_3 != v1_1) {
                                                                                    if (((Boolean) v14_3).booleanValue()) {
                                                                                        v0_2.a = v13_15;
                                                                                        v0_2.b = v12_4;
                                                                                        v0_2.c = v11_1;
                                                                                        v0_2.i = 12;
                                                                                        v14_3 = v13_15.T(v0_2);
                                                                                        if (v14_3 != v1_1) {
                                                                                            if (!((Boolean) v14_3).booleanValue()) {
                                                                                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h = 0;
                                                                                                v0_2.a = 0;
                                                                                                v0_2.b = 0;
                                                                                                v0_2.c = 0;
                                                                                                v0_2.i = 13;
                                                                                                v14_3 = v13_15.d1(v11_1, v12_4, v0_2);
                                                                                                if (v14_3 != v1_1) {
                                                                                                    v11_7 = ((Boolean) v14_3).booleanValue();
                                                                                                    v0_2.f = v11_7;
                                                                                                    v0_2.i = 14;
                                                                                                    if (com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v0_2) != v1_1) {
                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_7);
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
                                                                        v0_2.a = v13_15;
                                                                        v0_2.b = v12_4;
                                                                        v0_2.c = v11_1;
                                                                        v0_2.i = 9;
                                                                        v14_3 = v13_15.c1(v0_2);
                                                                        if (v14_3 != v1_1) {
                                                                            if (((Boolean) v14_3).booleanValue()) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不一致");
                                                        v0_2.a = 0;
                                                        v0_2.b = 0;
                                                        v0_2.c = 0;
                                                        v0_2.d = 0;
                                                        v0_2.i = 6;
                                                        if (v2_8.V(v12_4, 0, 0, v0_2) != v1_1) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    v0_2.a = v2_8;
                                                    v0_2.b = v12_4;
                                                    v0_2.c = v11_1;
                                                    v0_2.d = 0;
                                                    v0_2.i = 5;
                                                    v14_3 = v2_8.c0(v0_2);
                                                    if (v14_3 != v1_1) {
                                                        v13_11 = v2_8;
                                                        v2_8 = v13_11;
                                                        v13_9 = ((com.yunke.repository.model.TiktokSendActionModel) v14_3);
                                                    } else {
                                                    }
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
            case 1:
                Object v11_3 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.e);
                p13 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.d);
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_1 = ((String) v0_2.b);
                v6_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                v14_1 = v11_3;
                p11 = v2_1;
                break;
            case 2:
                Object v11_35 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.d);
                v12_3 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_28 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                v14_1 = v11_35;
                v11_1 = v13_28;
                v13_1 = v14_3;
                break;
            case 3:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.d);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v13_9 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.b);
                v2_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 4:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.d);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v13_9 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.b);
                v2_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 5:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_11 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 7:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 8:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 9:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 10:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 11:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 12:
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v12_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.b);
                v13_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 14:
                v11_7 = v0_2.f;
                kotlin.ResultKt.throwOnFailure(v14_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_7);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    static synthetic Object Z0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.TiktokSendActionModel p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.Y0(p2, p3, p4, p5);
    }

    public static final synthetic Object a(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S(p1);
    }

    private final Object a0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d) p7);
            boolean v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d) p7).c = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.a;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            String v7_5 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("图片,第").w0(1);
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
        String v7_8 = ((com.yunke.rpa.uni.UiObject) v7_1);
        if (v7_8 != null) {
            String v7_13 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, v7_8.l().bottom, com.blankj.utilcode.util.g1.d(), com.blankj.utilcode.util.g1.c()).m("TextView"), 0, 1, 0);
            if ((v7_13 != null) && (!v7_13.isEmpty())) {
                String v7_16 = ((com.yunke.rpa.uni.UiObject) v7_13.get(0)).getText();
                if (!android.text.TextUtils.isEmpty(v7_16)) {
                    return String.valueOf(v7_16);
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final Object a1(String p9, String p10, String p11, String p12, String p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f0 v11_2;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f0)) {
            v11_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f0(this, p14);
        } else {
            v11_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f0) p14);
            String v12_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f0) p14).f;
            if ((v12_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f0) p14).f = (v12_3 - -2147483648);
            }
        }
        Boolean v9_5;
        boolean v10_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v14_2;
        Boolean v9_3;
        String v12_1 = v11_2.d;
        Object v13_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v14_1 = v11_2.f;
        int v0_0 = 0;
        if (v14_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v11_2.a = this;
            v11_2.b = p9;
            v11_2.c = p10;
            v11_2.f = 1;
            if (this.V0(2500, v11_2) != v13_0) {
                v14_2 = this;
                v11_2.a = v14_2;
                v11_2.b = p9;
                v11_2.c = p10;
                v11_2.f = 2;
                if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.A0(v14_2, 0, v11_2, 1, 0) != v13_0) {
                    v10_2 = p9;
                    v9_3 = p10;
                    v11_2.a = v10_2;
                    v11_2.b = 0;
                    v11_2.c = 0;
                    v11_2.f = 3;
                    v12_1 = v14_2.h0(v9_3, v11_2);
                    if (v12_1 != v13_0) {
                        v9_5 = v10_2;
                    } else {
                        return v13_0;
                    }
                }
            }
        } else {
            if (v14_1 == 1) {
                p10 = ((String) v11_2.c);
                p9 = ((String) v11_2.b);
                v14_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v14_1 == 2) {
                    v9_3 = ((String) v11_2.c);
                    v10_2 = ((String) v11_2.b);
                    v14_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v11_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v14_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v9_5 = ((String) v11_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        String v12_5 = ((String) v12_1);
        if ((!android.text.TextUtils.isEmpty(v12_5)) && (kotlin.jvm.internal.Intrinsics.areEqual(v9_5, v12_5))) {
            v0_0 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_0);
    }

    public static final synthetic Object b(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.T(p1);
    }

    private final Object b0(kotlin.coroutines.Continuation p19)
    {
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e)) {
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e) p19);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e) p19).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$e) p19).d = (v2_2 - -2147483648);
            }
        }
        Object v0_2;
        int v4_1;
        Object v0_1 = v1_1.b;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.d;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v0_2 = 0;
            int v4_4 = com.yunke.rpa.api.By.a.q("android.widget.GridView").w0(1);
            v1_1.a = v0_2;
            v1_1.d = 1;
            int v4_5 = v4_4.l0(2000, v1_1);
            if (v4_5 != v3_0) {
                v4_1 = v0_2;
                v0_1 = v4_5;
                int v15_1 = v1_1;
                Object v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1);
                if (v0_3 != null) {
                    com.yunke.rpa.uni.UiObject v12_2 = v0_3.N(com.yunke.rpa.api.By.a.R0("经营工具").w0(1));
                    if (v12_2 != null) {
                        v15_1.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v12_2, 0, 0, v15_1, 2, 0) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) == v3_0) {
                                return v3_0;
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.o1(v0_3);
                        v15_1.a = v4_1;
                        v15_1.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v0_2 = (v4_1 + 1);
                            if (v0_2 < 4) {
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.a;
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v0_1);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object b1(com.yunke.rpa.uni.UiObject p11, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p12, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g0)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g0(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g0) p14);
            com.yunke.rpa.uni.UiObject v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g0) p14).h;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g0) p14).h = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g0 v4 = v0_3;
        boolean v13_2;
        com.yunke.rpa.uni.UiObject v1_13;
        com.yunke.rpa.uni.UiObject v11_2;
        com.yunke.rpa.uni.UiObject v1_6;
        com.yunke.rpa.uni.UiObject v11_12;
        Boolean v14_3 = v4.f;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7 = 0;
        switch (v4.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_3);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备进入个人信息页，进行点赞等操作");
                v4.a = this;
                v4.b = p11;
                v4.c = p12;
                v4.d = p13;
                v4.h = 1;
                if (this.x0(v4) != v0_1) {
                    v1_13 = this;
                    v4.a = v1_13;
                    v4.b = p11;
                    v4.c = p12;
                    v4.d = p13;
                    v4.h = 2;
                    if (v1_13.V0(500, v4) != v0_1) {
                        v13_2 = p11;
                        v11_12 = p13;
                        Boolean v14_16 = v1_13;
                        com.yunke.rpa.uni.UiObject v1_4 = v13_2.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p12.getThirdFriendNickName()).w0(1));
                        if (v1_4 != null) {
                            v4.a = v14_16;
                            v4.b = v13_2;
                            v4.c = p12;
                            v4.d = v11_12;
                            v4.h = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 2, 0) != v0_1) {
                                v1_6 = v14_16;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到的头像控件");
                                v4.a = v1_6;
                                v4.b = v13_2;
                                v4.c = p12;
                                v4.d = v11_12;
                                v4.h = 4;
                                if (v1_6.V0(2000, v4) != v0_1) {
                                    v4.a = v1_6;
                                    v4.b = v13_2;
                                    v4.c = p12;
                                    v4.d = v11_12;
                                    v4.h = 5;
                                    v14_3 = v1_6.m0(v13_2, p12, v4);
                                    if (v14_3 != v0_1) {
                                        Boolean v14_8 = ((Boolean) v14_3).booleanValue();
                                        v11_12.setFollowStatus(v14_8);
                                        if (!android.text.TextUtils.isEmpty(p12.getPrivateReply())) {
                                            if (p12.getReplyCommentPmEnabled() == 1) {
                                                v4.a = 0;
                                                v4.b = 0;
                                                v4.c = 0;
                                                v4.d = 0;
                                                v4.e = v14_8;
                                                v4.h = 6;
                                                com.yunke.rpa.uni.UiObject v11_1 = v1_6.q0(v13_2, p12, v11_12, v4);
                                                if (v11_1 != v0_1) {
                                                    v14_3 = v11_1;
                                                    v11_2 = v14_8;
                                                    if ((((Boolean) v14_3).booleanValue()) || (v11_2 != null)) {
                                                        v7 = 1;
                                                    }
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "联动私信未开启，跳过私信回复");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_8);
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_8);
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
            case 1:
                p13 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                p11 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 2:
                v11_12 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 3:
                v11_12 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 4:
                v11_12 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 5:
                v11_12 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 6:
                v11_2 = v4.e;
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public static final synthetic Object c(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.U(p1, p2);
    }

    private final Object c1(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h0)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h0) p13);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h0) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h0) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v11;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_10;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h0 v4 = v0_3;
        Boolean v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
            Boolean v13_9 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_9.l0(1000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_9 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_9 != null) {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) != v0_1) {
                        v1_10 = v11;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_10.V0(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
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
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object d(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        return p0.V(p1, p2, p3, p4);
    }

    private final Object d0(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$g(p4, p5, 0), p6);
    }

    private final Object d1(com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i0)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i0(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i0) p20);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i0) p20).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i0) p20).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.repository.db.table.AppInstanceModel v10_2;
        boolean v11_6;
        Boolean v0_13;
        Boolean v9_9;
        Boolean v9_0;
        int v12_0;
        boolean v11_7;
        Boolean v9_1;
        int v4_0;
        com.yunke.repository.db.table.AppInstanceModel v10_0;
        com.yunke.repository.db.table.AppInstanceModel v10_9;
        Boolean v9_2;
        int v12_2;
        com.yunke.repository.db.table.AppInstanceModel v10_1;
        Boolean v0_4 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7 = 1;
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_13 = p18;
                v10_2 = p19;
                v12_0 = v1_1;
                v9_2 = v2_0;
                v4_0 = 0;
                v12_0.a = v9_2;
                v12_0.b = v0_13;
                v12_0.c = v10_2;
                v12_0.e = v4_0;
                v12_0.h = 1;
                String v1_7 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.e0(v9_2, v10_2, 0, v12_0, 2, 0);
                if (v1_7 != v3_0) {
                    v10_9 = v0_13;
                    v0_4 = v1_7;
                    v1_1 = v12_0;
                    v12_2 = v9_2;
                    v9_9 = v10_2;
                    Boolean v0_20 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_4);
                    if (v0_20 != null) {
                        if ((!android.text.TextUtils.isEmpty(v0_20.getCommentReply())) || (!android.text.TextUtils.isEmpty(v0_20.getPrivateReply()))) {
                            boolean v11_4 = 0;
                        } else {
                            v4_0 = 1;
                            v11_4 = 1;
                        }
                        v1_1.a = v12_2;
                        v1_1.b = v10_9;
                        v1_1.c = v9_9;
                        v1_1.d = v0_20;
                        v1_1.e = v4_0;
                        v1_1.h = 2;
                        if (v12_2.V(v0_20, v11_4, 0, v1_1) != v3_0) {
                            v11_6 = v10_9;
                            v10_0 = v9_9;
                            v9_0 = v0_20;
                            Boolean v0_2 = com.yunke.helper.script.Script.a.n();
                            String v13_1 = com.yunke.util.GsonUtils.a.d(v9_0);
                            StringBuilder v14_1 = new StringBuilder();
                            v14_1.append("发送内容");
                            v14_1.append(v13_1);
                            com.yunke.util.j.a(v0_2, v14_1.toString());
                            v1_1.a = v12_2;
                            v1_1.b = v11_6;
                            v1_1.c = v10_0;
                            v1_1.d = 0;
                            v1_1.e = v4_0;
                            v1_1.h = 3;
                            v0_4 = v12_2.D0(v11_6, v9_0, v1_1);
                            if (v0_4 != v3_0) {
                                v9_1 = v10_0;
                                v10_1 = v11_6;
                                v11_7 = v12_2;
                                if (((Boolean) v0_4).booleanValue()) {
                                    v4_0 = 1;
                                }
                                v1_1.a = v11_7;
                                v1_1.b = v10_1;
                                v1_1.c = v9_1;
                                v1_1.e = v4_0;
                                v1_1.h = 4;
                                if (v11_7.B0(v1_1) != v3_0) {
                                    v1_1.a = v11_7;
                                    v1_1.b = v10_1;
                                    v1_1.c = v9_1;
                                    v1_1.e = v4_0;
                                    v1_1.h = 5;
                                    if (v11_7.x0(v1_1) != v3_0) {
                                        v1_1.a = v11_7;
                                        v1_1.b = v10_1;
                                        v1_1.c = v9_1;
                                        v1_1.e = v4_0;
                                        v1_1.h = 6;
                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.A0(v11_7, 0, v1_1, 1, 0) != v3_0) {
                                            v12_0 = v1_1;
                                            v0_13 = v10_1;
                                            v10_2 = v9_1;
                                            v9_2 = v11_7;
                                            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.g = 0;
                                            if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h <= 2) {
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "多次限制，下次在处理");
                                                if (v4_0 == 0) {
                                                    v7 = 0;
                                                }
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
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
                        if (v4_0 == 0) {
                            v7 = 0;
                        }
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
                    }
                } else {
                }
            case 1:
                v4_0 = v1_1.e;
                v9_9 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v10_9 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                boolean v11_14 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v12_2 = v11_14;
                break;
            case 2:
                v4_0 = v1_1.e;
                v9_0 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.d);
                v10_0 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v11_6 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v12_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v4_0 = v1_1.e;
                v9_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v11_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v4_0 = v1_1.e;
                v9_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v11_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v4_0 = v1_1.e;
                v9_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v11_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v4_0 = v1_1.e;
                v9_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v11_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public static final synthetic Object e(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.W(p1, p2);
    }

    static synthetic Object e0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        return p0.d0(p1, p2, p3);
    }

    private final Object e1(com.yunke.rpa.uni.UiObject p31, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p32, kotlin.coroutines.Continuation p33)
    {
        Boolean v4_1;
        int v1_0 = p31;
        Object v2_1 = p32;
        if (!(p33 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j0)) {
            v4_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j0(this, p33);
        } else {
            v4_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j0) p33);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_18 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j0) p33).k;
            if ((v5_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j0) p33).k = (v5_18 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j0 v9 = v4_1;
        com.yunke.common.net.entity.WechatVideoCommentMessageStatus v15_0;
        int v3_15;
        com.yunke.common.net.entity.WechatVideoCommentMessageStatus v15_3;
        Object v7_3;
        Boolean v4_3;
        int v1_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_6;
        int v8_5;
        Object v2_4;
        Object v7_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v6_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_8;
        Object v7_2;
        int v1_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v6_2;
        int v1_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v6_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_9;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v6_6;
        Object v2_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_13;
        Object v2_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_5;
        Object v7_4;
        int v3_1 = v9.i;
        Boolean v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v13 = 0;
        switch (v9.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_1);
                v15_0 = new com.yunke.common.net.entity.WechatVideoCommentMessageStatus(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                v15_0.setId(p32.getId());
                v9.a = this;
                v9.b = p31;
                v9.c = p32;
                v9.d = v15_0;
                v9.k = 1;
                v3_1 = this.b1(p31, p32, v15_0, v9);
                if (v3_1 != v4_2) {
                    v6_1 = this;
                    int v3_3 = ((Boolean) v3_1).booleanValue();
                    v9.a = v6_1;
                    v9.b = v1_0;
                    v9.c = v2_1;
                    v9.d = v15_0;
                    v9.e = v3_3;
                    v9.k = 2;
                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_4 = v6_1.T(v9);
                    if (v5_4 != v4_2) {
                        v7_1 = v6_1;
                        v6_2 = v1_0;
                        v1_1 = v3_3;
                        v3_1 = v5_4;
                        v5_5 = v2_1;
                        v2_2 = v15_0;
                        if (!((Boolean) v3_1).booleanValue()) {
                            v9.a = v7_1;
                            v9.b = v6_2;
                            v9.c = v5_5;
                            v9.d = v2_2;
                            v9.e = v1_1;
                            v9.k = 3;
                            v3_1 = v7_1.n0(v6_2, v5_5, v9);
                            if (v3_1 != v4_2) {
                                int v3_8 = ((Boolean) v3_1).booleanValue();
                                v9.a = v7_1;
                                v9.b = v6_2;
                                v9.c = v5_5;
                                v9.d = v2_2;
                                v9.e = v1_1;
                                v9.f = v3_8;
                                v9.k = 4;
                                int v8_1 = v7_1.T(v9);
                                if (v8_1 != v4_2) {
                                    v7_2 = v5_5;
                                    v5_6 = v7_1;
                                    v15_3 = v2_2;
                                    v2_3 = v1_1;
                                    v1_2 = v3_8;
                                    v3_1 = v8_1;
                                    if (!((Boolean) v3_1).booleanValue()) {
                                        if ((!v5_6.i1(v7_2)) || (v15_3.getPrivateMsgSendableStatus() == 1)) {
                                            v9.a = v5_6;
                                            v9.b = v7_2;
                                            v9.c = v15_3;
                                            v9.d = 0;
                                            v9.e = v2_3;
                                            v9.f = v1_2;
                                            v9.k = 6;
                                            v3_1 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.s0(v5_6, v6_2, v7_2, 0, v9, 4, 0);
                                            if (v3_1 != v4_2) {
                                                v6_3 = v7_2;
                                                v7_3 = v5_6;
                                                v5_8 = v15_3;
                                                v3_15 = ((Boolean) v3_1).booleanValue();
                                                v8_5 = v7_3;
                                                v7_4 = v6_3;
                                                v9.a = v8_5;
                                                v9.b = v7_4;
                                                v9.c = v5_8;
                                                v9.e = v2_3;
                                                v9.f = v1_2;
                                                v9.g = v3_15;
                                                v9.k = 7;
                                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v6_5 = v8_5.T(v9);
                                                if (v6_5 != v4_2) {
                                                    v5_9 = v2_3;
                                                    v2_4 = v3_15;
                                                    v3_1 = v6_5;
                                                    v6_6 = v5_8;
                                                    if (!((Boolean) v3_1).booleanValue()) {
                                                        if ((v5_9 == null) && ((v1_2 == 0) && (v2_4 == null))) {
                                                            int v3_22 = 0;
                                                        } else {
                                                            v3_22 = 1;
                                                        }
                                                        v9.a = v6_6;
                                                        v9.b = 0;
                                                        v9.c = 0;
                                                        v9.e = v1_2;
                                                        v9.f = v2_4;
                                                        v9.h = v3_22;
                                                        v9.k = 8;
                                                        if (v8_5.V(v7_4, v3_22, 1, v9) != v4_2) {
                                                            v4_3 = v1_2;
                                                            v1_3 = v3_22;
                                                            v5_13 = v6_6;
                                                            int v3_23;
                                                            if (v1_3 == 0) {
                                                                v3_23 = "3";
                                                            } else {
                                                                v3_23 = "2";
                                                            }
                                                            v5_13.setReplyStatus(v3_23);
                                                            v5_13.setCommentReplyStatus(v2_4);
                                                            v5_13.setLikeStatus(v4_3);
                                                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.A(v5_13);
                                                            if (v1_3 != 0) {
                                                                v13 = 1;
                                                            }
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13);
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
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "私信未正常送达，评论改用联动私信话术兜底");
                                            int v3_18 = v7_2.getReplyCommentPmContent();
                                            v9.a = v5_6;
                                            v9.b = v7_2;
                                            v9.c = v15_3;
                                            v9.d = 0;
                                            v9.e = v2_3;
                                            v9.f = v1_2;
                                            v9.k = 5;
                                            v3_1 = v5_6.r0(v6_2, v7_2, v3_18, v9);
                                            if (v3_1 != v4_2) {
                                                v6_3 = v7_2;
                                                v7_3 = v5_6;
                                                v5_8 = v15_3;
                                                v3_15 = ((Boolean) v3_1).booleanValue();
                                            } else {
                                            }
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
            case 1:
                int v1_12 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.d);
                v2_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.c);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_1 = ((com.yunke.rpa.uni.UiObject) v9.b);
                v6_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v15_0 = v1_12;
                v1_0 = v5_1;
                break;
            case 2:
                v1_1 = v9.e;
                v2_2 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.d);
                v5_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.c);
                v6_2 = ((com.yunke.rpa.uni.UiObject) v9.b);
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 3:
                v1_1 = v9.e;
                v2_2 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.d);
                v5_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.c);
                v6_2 = ((com.yunke.rpa.uni.UiObject) v9.b);
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 4:
                v1_2 = v9.f;
                v2_3 = v9.e;
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v5_17 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.d);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v6_11 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.c);
                Object v7_9 = ((com.yunke.rpa.uni.UiObject) v9.b);
                int v8_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v7_2 = v6_11;
                v6_2 = v7_9;
                v15_3 = v5_17;
                v5_6 = v8_8;
                break;
            case 5:
                v1_2 = v9.f;
                v2_3 = v9.e;
                v5_8 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.c);
                v6_3 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.b);
                v7_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 6:
                v1_2 = v9.f;
                v2_3 = v9.e;
                v5_8 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.c);
                v6_3 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.b);
                v7_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 7:
                int v1_9 = v9.g;
                Object v2_7 = v9.f;
                v5_9 = v9.e;
                v6_6 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.c);
                v7_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v9.b);
                v8_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v2_4 = v1_9;
                v1_2 = v2_7;
                break;
            case 8:
                v1_3 = v9.h;
                v2_4 = v9.f;
                v4_3 = v9.e;
                v5_13 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v9.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_2;
    }

    public static final synthetic Object f(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    private final Object f0(String p4, kotlin.coroutines.Continuation p5)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p4)) {
                boolean v4_4 = ((java.util.List) com.blankj.utilcode.util.k0.i(p4, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                if (v4_4) {
                    java.util.ArrayList v0_1 = new java.util.ArrayList();
                    boolean v4_1 = v4_4.iterator();
                    while (v4_1.hasNext()) {
                        int v2_4;
                        Object v1_1 = v4_1.next();
                        int v2_2 = ((com.yunke.repository.db.model.MsgContent) v1_1).getAnswer();
                        if (v2_2 == 0) {
                            v2_4 = 1;
                        } else {
                            if (!kotlin.text.StringsKt.isBlank(v2_2)) {
                                v2_4 = 0;
                            } else {
                            }
                        }
                        if (v2_4 == 0) {
                            v0_1.add(v1_1);
                        }
                    }
                    if (!v0_1.isEmpty()) {
                        return v0_1;
                    }
                }
            } else {
                return 0;
            }
        } catch (Exception) {
        }
        return 0;
    }

    private final Object f1(com.yunke.rpa.uni.UiObject p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k0 v0_2;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k0)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k0(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k0) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k0) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k0) p11).f = (v1_2 - -2147483648);
            }
        }
        Boolean v10_1;
        com.yunke.rpa.uni.UiObject v2_1;
        com.yunke.rpa.uni.UiObject v2_3;
        Boolean v10_4;
        Object v11_2;
        int v5_1;
        Object v11_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = 0;
            v2_1 = this;
            v0_2.a = v2_1;
            v0_2.b = p10;
            v0_2.c = v11_2;
            v0_2.f = 1;
            int v5_4 = v2_1.v0(p10, v0_2);
            if (v5_4 != v1_1) {
                v2_3 = p10;
                v10_1 = v11_2;
                v11_1 = v5_4;
                v5_1 = v2_1;
                if (((Boolean) v11_1).booleanValue()) {
                    v10_4 = (v10_1 + 1);
                    v0_2.a = v5_1;
                    v0_2.b = v2_3;
                    v0_2.c = v10_4;
                    v0_2.f = 2;
                    if (v5_1.V0(500, v0_2) == v1_1) {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v10_1 = v0_2.c;
                v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_4 = v0_2.c;
                    v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                    v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v11_2 = v10_4;
                    p10 = v2_3;
                    v2_1 = v5_1;
                    if (v11_2 < 10) {
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        }
        return v1_1;
    }

    public static final synthetic Object g(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object h(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    private final Object h0(String p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h v3_1;
        if (!(p18 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h)) {
            v3_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h(this, p18);
        } else {
            v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h) p18);
            Object v4_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h) p18).f;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$h) p18).f = (v4_2 - -2147483648);
            }
        }
        IllegalStateException v8_0;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_5;
        String v5_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_3;
        String v5_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_9;
        CharSequence v2_2 = v3_1.d;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_4 = v3_1.f;
        int v11 = 0;
        if (v5_4 == null) {
            int v14;
            kotlin.ResultKt.throwOnFailure(v2_2);
            CharSequence v2_5 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/nickNameTV");
            String v5_6 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/moreOperateIV");
            long v13_2 = com.yunke.helper.script.Script.a.n();
            if (v2_5 != null) {
                v14 = 0;
            } else {
                v14 = 1;
            }
            int v15;
            if (v5_6 != null) {
                v15 = 0;
            } else {
                v15 = 1;
            }
            int v6_4 = new StringBuilder();
            v6_4.append("getVideoName----");
            v6_4.append(v14);
            v6_4.append("--====--");
            v6_4.append(v15);
            com.yunke.util.j.a(v13_2, v6_4.toString());
            if ((v2_5 != null) || (v5_6 != null)) {
                if (v2_5 == null) {
                    return 0;
                } else {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p17, v2_5.getText())) {
                        v3_1.a = this;
                        v3_1.f = 3;
                        if (this.l0(v3_1) != v4_1) {
                            v1_5 = this;
                            v3_1.a = v1_5;
                            v3_1.b = 0;
                            v3_1.c = v11;
                            v3_1.f = 4;
                            v5_1 = v1_5.a0(v3_1);
                            if (v5_1 != v4_1) {
                                v8_0 = v1_5;
                                v1_3 = v11;
                                v5_3 = ((String) v5_1);
                                if (android.text.TextUtils.isEmpty(v5_3)) {
                                    v3_1.a = v8_0;
                                    v3_1.b = v5_3;
                                    v3_1.c = v1_3;
                                    v3_1.f = 5;
                                    if (v8_0.V0(500, v3_1) == v4_1) {
                                    }
                                } else {
                                    return v5_3;
                                }
                            }
                        }
                    } else {
                        return 0;
                    }
                }
            } else {
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                v3_1.a = this;
                v3_1.f = 1;
                v2_2 = this.i0(p17, v3_1);
                if (v2_2 != v4_1) {
                    v1_9 = this;
                    CharSequence v2_8 = ((String) v2_2);
                    v3_1.a = v2_8;
                    v3_1.f = 2;
                    if (v1_9.t0(v3_1) != v4_1) {
                        return v2_8;
                    }
                }
            }
        } else {
            if (v5_4 == 1) {
                v1_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
            } else {
                if (v5_4 == 2) {
                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_13 = ((String) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    return v1_13;
                } else {
                    if (v5_4 == 3) {
                        v1_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_2);
                    } else {
                        if (v5_4 == 4) {
                            v1_3 = v3_1.c;
                            String v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                            kotlin.ResultKt.throwOnFailure(v2_2);
                            v8_0 = v5_0;
                            v5_1 = v2_2;
                        } else {
                            if (v5_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_3 = v3_1.c;
                                v5_3 = ((String) v3_1.b);
                                v8_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                                kotlin.ResultKt.throwOnFailure(v2_2);
                                v11 = (v1_3 + 1);
                                if ((v11 != 1) || (!android.text.TextUtils.isEmpty(v5_3))) {
                                    if (v11 < 2) {
                                        v1_5 = v8_0;
                                    }
                                } else {
                                    return "";
                                }
                            }
                        }
                    }
                }
            }
        }
        return v4_1;
    }

    private final Object h1(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m0)) {
            v0_4 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m0(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m0) p12);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m0) p12).d;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m0) p12).d = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m0 v4 = v0_4;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v10;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_8;
        Object v12_4;
        Object v12_10 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_10);
                v4.a = this;
                v4.d = 1;
                if (this.V0(1500, v4) != v0_2) {
                    v1_8 = this;
                    Object v12_20 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v4.a = v1_8;
                    v4.d = 2;
                    v12_10 = v12_20.l0(1000, v4);
                    if (v12_10 != v0_2) {
                        Object v12_21 = ((com.yunke.rpa.uni.UiObject) v12_10);
                        if (v12_21 != null) {
                            v4.a = v1_8;
                            v4.d = 3;
                            if (v1_8.f1(v12_21, v4) != v0_2) {
                                Object v12_25 = com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout").z("评论和@");
                                v4.a = v1_8;
                                v4.d = 4;
                                v12_10 = v12_25.l0(3000, v4);
                                if (v12_10 != v0_2) {
                                    v10 = v1_8;
                                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v1_14 = ((com.yunke.rpa.uni.UiObject) v12_10);
                                    if (v1_14 == null) {
                                        v12_4 = 0;
                                        v1_3 = v10;
                                        if (v12_4 != null) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了评论和@按钮页面");
                                            v4.a = v1_3;
                                            v4.d = 6;
                                            if (v1_3.V0(2000, v4) != v0_2) {
                                                v4.a = 0;
                                                v4.d = 7;
                                                if (v1_3.B0(v4) != v0_2) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        if ((!v1_14.isClickable()) || (!v1_14.isEnabled())) {
                                            v4.a = v10;
                                            v4.d = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 2, 0) != v0_2) {
                                                v1_1 = v10;
                                                v10 = v1_1;
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击评论和@按钮");
                                                v12_4 = kotlin.Unit.INSTANCE;
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0);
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
            case 1:
                v1_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 2:
                v1_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 3:
                v1_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 4:
                v1_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 5:
                v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 6:
                v1_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_10);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public static final synthetic Object i(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    private final Object i0(String p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0;
        boolean v1_1;
        if (!(p18 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i) p18);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i) p18).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$i) p18).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v11_0;
        String v13_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v4_3;
        String v11_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v14_1;
        String v0_11;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v4_0;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_0;
        String v11_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_1;
        int v15_2;
        String v0_1 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v4_4 = v1_1.h;
        int v8_1 = 2;
        if (v4_4 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v4_3 = new kotlin.jvm.internal.Ref$IntRef();
            v12_1 = v2_0;
            v0_11 = p17;
            v1_1.a = v12_1;
            v1_1.b = v0_11;
            v1_1.c = v4_3;
            v1_1.d = 0;
            v1_1.e = 0;
            v1_1.h = 1;
            if (v12_1.V0(2500, v1_1) != v3_0) {
                v11_3 = v0_11;
                v4_3.element = (v4_3.element + 1);
                String v0_25 = new kotlin.jvm.internal.Ref$BooleanRef();
                String v13_6 = com.yunke.rpa.api.By.a.q("android.widget.Button");
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v14_5 = new StringBuilder();
                v14_5.append("作者");
                v14_5.append(v11_3);
                String v13_0 = v13_6.z(v14_5.toString());
                v1_1.a = v12_1;
                v1_1.b = v11_3;
                v1_1.c = v4_3;
                v1_1.d = v0_25;
                v1_1.e = v0_25;
                v1_1.h = v8_1;
                String v13_1 = v13_0.l0(1000, v1_1);
                if (v13_1 != v3_0) {
                    v14_1 = v12_1;
                    v12_0 = v4_3;
                    v4_0 = v0_25;
                    v0_1 = v13_1;
                    v13_2 = v11_3;
                    v11_0 = v4_0;
                    String v0_2;
                    if (v0_1 == null) {
                        v0_2 = 0;
                    } else {
                        v0_2 = 1;
                    }
                    v4_0.element = v0_2;
                    String v0_4 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v4_1 = v11_0.element;
                    int v15_1 = new StringBuilder();
                    v15_1.append("getVideoTitle----type===");
                    v15_1.append(v4_1);
                    com.yunke.util.j.a(v0_4, v15_1.toString());
                    if (!v11_0.element) {
                        String v0_7 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/matrixNickNameView");
                        if ((v0_7 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v13_2, v0_7.getText()))) {
                            v11_0.element = 1;
                        }
                    }
                    if (!v11_0.element) {
                        v15_2 = 2;
                        v4_3 = v12_0;
                        v0_11 = v13_2;
                        v12_1 = v14_1;
                        if (v4_3.element < 3) {
                            v8_1 = v15_2;
                        } else {
                            return 0;
                        }
                    } else {
                        v1_1.a = v14_1;
                        v1_1.b = v13_2;
                        v1_1.c = v12_0;
                        v1_1.d = 0;
                        v1_1.e = 0;
                        v1_1.h = 3;
                        if (v14_1.V0(1000, v1_1) != v3_0) {
                            v4_3 = v12_0;
                            v11_1 = v13_2;
                            v12_1 = v14_1;
                            String v0_20 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/noteContentText");
                            if (v0_20 == null) {
                                v15_2 = 2;
                                if (v4_3.element != 2) {
                                    v0_11 = v11_1;
                                } else {
                                    return "";
                                }
                            } else {
                                String v0_13 = v0_20.getText();
                                if (!android.text.TextUtils.isEmpty(v0_13)) {
                                    return v0_13.toString();
                                } else {
                                    return "";
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_4 == 1) {
                v4_3 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                v11_3 = ((String) v1_1.b);
                v12_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_4 == 2) {
                    v4_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.e);
                    v11_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.d);
                    v12_0 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                    v13_2 = ((String) v1_1.b);
                    v14_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_4 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_3 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                        v11_1 = ((String) v1_1.b);
                        v12_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    }
                }
            }
        }
        return v3_0;
    }

    private final boolean i1(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2)
    {
        if ((p2.getReplyCommentPmType() != 0) || (kotlin.text.StringsKt.isBlank(p2.getReplyCommentPmContent()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Object j(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.d0(p1, p2, p3);
    }

    private final Object j0(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0;
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j) p19);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$j) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v1_5;
        long v13_0;
        Boolean v0_4;
        int v4_2;
        int v1_2;
        int v4_7;
        Boolean v0_10;
        int v15_0;
        Object v12_1;
        int v19_1;
        int v4_0;
        Object v12_2;
        Boolean v0_8 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_6 = v1_1.f;
        int v10 = 0;
        int v11 = 1;
        if (v4_6 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            v12_1 = v2_0;
            v0_10 = 0;
            v4_7 = 0;
            if (v0_10 >= 5) {
                v19_1 = v11;
                v0_4 = v1_1;
                v1_2 = v4_7;
                if (v1_2 == 0) {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_4.a = 0;
                    v0_4.b = v1_2;
                    v0_4.f = 4;
                    if (v12_1.V0(500, v0_4) == v3_0) {
                        return v3_0;
                    }
                }
            } else {
                int v14_0 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_0, "getSaveDownFile()");
                long v13_7 = com.yunke.rpa.api.By.a.R0(v14_0).m("TextView");
                v1_1.a = v12_1;
                v1_1.b = v4_7;
                v1_1.c = v0_10;
                v1_1.f = v11;
                long v13_8 = v13_7.l0(1000, v1_1);
                if (v13_8 != v3_0) {
                    v12_2 = v4_7;
                    v4_2 = v12_1;
                    v15_0 = v1_1;
                    v1_5 = v0_10;
                    v0_8 = v13_8;
                    Boolean v0_11 = ((com.yunke.rpa.uni.UiObject) v0_8);
                    long v13_10 = com.yunke.helper.script.Script.a.n();
                    int v14_2 = com.yunke.common.b.b();
                    v19_1 = v11;
                    if (v0_11 != null) {
                        v11 = 0;
                    }
                    String v7_2 = new StringBuilder();
                    v7_2.append(v14_2);
                    v7_2.append(v11);
                    com.yunke.util.j.a(v13_10, v7_2.toString());
                    if (v0_11 != null) {
                        v15_0.a = v4_2;
                        v15_0.f = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v0_11, 0, 0, v15_0, 2, 0) != v3_0) {
                            v1_1 = v15_0;
                            v0_4 = v1_1;
                            v12_1 = v4_2;
                            v1_2 = v19_1;
                        }
                    } else {
                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.s();
                        v15_0.a = v4_2;
                        v15_0.b = v12_2;
                        v15_0.c = v1_5;
                        v15_0.f = 2;
                        if (v4_2.V0(1000, v15_0) != v3_0) {
                            v13_0 = v4_2;
                            v4_0 = v1_5;
                            v1_1 = v15_0;
                            v0_10 = (v4_0 + 1);
                            v11 = v19_1;
                            v4_7 = v12_2;
                            v12_1 = v13_0;
                        }
                    }
                }
            }
        } else {
            if (v4_6 == 1) {
                int v4_8 = v1_1.c;
                v12_2 = v1_1.b;
                long v13_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v15_0 = v1_1;
                v1_5 = v4_8;
                v4_2 = v13_2;
            } else {
                if (v4_6 == 2) {
                    v4_0 = v1_1.c;
                    v12_2 = v1_1.b;
                    v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_8);
                    v19_1 = 1;
                } else {
                    if (v4_6 == 3) {
                        v4_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_8);
                        v19_1 = 1;
                    } else {
                        if (v4_6 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_2 = v1_1.b;
                            kotlin.ResultKt.throwOnFailure(v0_8);
                            v19_1 = 1;
                        }
                    }
                }
            }
        }
        if (v1_2 != 0) {
            v10 = v19_1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
    }

    public static final synthetic Object k(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f0(p1, p2);
    }

    public static final synthetic Object l(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    private final Object l0(kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k) p12);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$k) p12).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_3;
        int v2_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v7_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v2_1 = 0;
            v12_3 = this;
            v0_2.a = v12_3;
            v0_2.b = v2_1;
            v0_2.e = 1;
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v7_5 = v12_3.T(v0_2);
            if (v7_5 != v1_1) {
                v7_1 = v12_3;
                v12_1 = v7_5;
                if (!((Boolean) v12_1).booleanValue()) {
                    v2_1++;
                    v0_2.a = v7_1;
                    v0_2.b = v2_1;
                    v0_2.e = 2;
                    if (v7_1.M0(v0_2) != v1_1) {
                        v0_2.a = v7_1;
                        v0_2.b = v2_1;
                        v0_2.e = 3;
                        if (v7_1.V0(700, v0_2) != v1_1) {
                            v0_2.a = v7_1;
                            v0_2.b = v2_1;
                            v0_2.e = 4;
                            v12_1 = v7_1.X(v0_2);
                            if (v12_1 == v1_1) {
                                return v1_1;
                            } else {
                                if (!((Boolean) v12_1).booleanValue()) {
                                    if (v2_1 < 8) {
                                        v12_3 = v7_1;
                                    }
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.b;
                    v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = v0_2.b;
                        v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_1 = v0_2.b;
                            v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object m(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    private final Object m0(com.yunke.rpa.uni.UiObject p18, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l) p20);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v3_20 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l) p20).e;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l) p20).e = (v3_20 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l v6 = v2_1;
        int v7_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v3_0;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v3_13;
        int v11;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v3_6;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v3_7;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v3_24;
        long v10_3;
        Object v1_1 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v15 = 1;
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                if (p19.isFollow() != 0) {
                    Object v1_49 = com.yunke.rpa.api.By.a.R0("关注").r(1);
                    v6.a = this;
                    v6.e = 1;
                    v1_1 = v1_49.l0(1000, v6);
                    if (v1_1 != v2_2) {
                        v3_24 = this;
                        Object v1_50 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        int v7_0 = com.yunke.rpa.api.By.a.R0("回关").r(1);
                        v6.a = v3_24;
                        v6.b = v1_50;
                        v6.e = 2;
                        int v7_1 = v7_0.l0(1000, v6);
                        if (v7_1 != v2_2) {
                            v3_0 = v1_50;
                            v1_1 = v7_1;
                            v7_2 = v3_24;
                            Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            int v8_1 = com.yunke.helper.script.Script.a.n();
                            p18 = 1;
                            if (v3_0 == null) {
                                v15 = 0;
                            }
                            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_0;
                            if (v1_2 == null) {
                                v12_0 = 0;
                            } else {
                                v12_0 = 1;
                            }
                            StringBuilder v13_1 = new StringBuilder();
                            v13_1.append("个人信息页，关注按钮followNode =");
                            v13_1.append(v15);
                            v13_1.append(" follow1Node =");
                            v13_1.append(v12_0);
                            com.yunke.util.j.a(v8_1, v13_1.toString());
                            if (v3_0 == null) {
                                v10_3 = 0;
                                v11 = 0;
                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v12_1 = v7_2;
                                if (v1_2 == null) {
                                    Object v1_6 = com.yunke.rpa.api.By.a.q("TextView").n0("已关注").r(1);
                                    v6.a = v12_1;
                                    v6.b = 0;
                                    v6.e = 7;
                                    v1_1 = v1_6.l0(500, v6);
                                    if (v1_1 != v2_2) {
                                        v3_6 = v12_1;
                                        if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                                            v6.a = v10_3;
                                            v6.e = 8;
                                            if (v3_6.F0("已关注联系人", v6) != v2_2) {
                                                v3_7 = 1;
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_7);
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "个人信息，关注按钮没有识别");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11);
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    if ((!v1_2.isClickable()) || (!v1_2.isEnabled())) {
                                        v6.a = v12_1;
                                        v6.b = 0;
                                        v6.e = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v6, 2, 0) == v2_2) {
                                            return v2_2;
                                        }
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v1_2, 0, 0, 2, 0);
                                    }
                                    v3_13 = v12_1;
                                    v6.a = v3_13;
                                    v6.b = v10_3;
                                    v6.e = 6;
                                    if (v3_13.F0("已回关联系人", v6) != v2_2) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "followNode click=");
                                        v6.a = v3_13;
                                        v6.e = 9;
                                        if (v3_13.V0(500, v6) != v2_2) {
                                            Object v1_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("不再提醒");
                                            v6.a = v3_13;
                                            v6.e = 10;
                                            v1_1 = v1_33.l0(2000, v6);
                                            if (v1_1 != v2_2) {
                                                if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                                    v6.a = v10_3;
                                                    v6.e = 12;
                                                    if (v3_13.V0(1500, v6) != v2_2) {
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v11, v11, 2, v10_3);
                                                    v6.a = v3_13;
                                                    v6.e = 11;
                                                    if (v3_13.V0(1000, v6) != v2_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不再提醒");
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
                                if ((!v3_0.isClickable()) || (!v3_0.isEnabled())) {
                                    v6.a = v7_2;
                                    v6.b = 0;
                                    v6.e = 3;
                                    v11 = 0;
                                    v10_3 = 0;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_13 = v7_2;
                                        v6.a = v3_13;
                                        v6.b = v10_3;
                                        v6.e = 4;
                                        if (v3_13.F0("关注联系人", v6) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v3_0, 0, 0, 2, 0);
                                    v10_3 = 0;
                                    v11 = 0;
                                    v3_13 = v7_2;
                                }
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v3_24 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_0 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v7_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 4:
            case 6:
                v3_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 5:
                v3_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 7:
                v3_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_7 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_7);
            case 9:
                v3_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 10:
                v3_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 11:
                v3_13 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                p18 = 1;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_1);
                p18 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p18);
    }

    public static final synthetic Object n(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    private final Object n0(com.yunke.rpa.uni.UiObject p9, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$m v4 = v0_3;
        String v11_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10.isLike() != 0) {
                v4.a = p9;
                v4.d = 1;
                if (this.x0(v4) != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_3 = p9.N(com.yunke.rpa.api.By.a.R0("赞").w0(1));
                    if (v1_3 != null) {
                        v4.a = 0;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_1 == 1) {
                p9 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点赞");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object o(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    private final Object o0(kotlin.coroutines.Continuation p5)
    {
        Boolean v5_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v0_6 = v5_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(500);
        if ((v0_6 != null) && (!v0_6.isEmpty())) {
            com.yunke.rpa.uni.UiObject v0_2 = ((com.yunke.rpa.uni.UiObject) v0_6.get(0));
            String v3_1 = v0_2.p();
            if (v3_1 > null) {
                com.yunke.rpa.uni.UiObject v0_3 = v0_2.o((v3_1 - 1));
                if (v0_3 != null) {
                    if (v0_3.N(v5_0.q("android.widget.TextView").r0("你今天已经发送1条文字消息，请耐心等待回复～")) != null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "你今天已经发送1条文字消息，请耐心等待回复～");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static final synthetic Object p(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.m0(p1, p2, p3);
    }

    private final boolean p0(String p7)
    {
        int v0 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.d;
        try {
            if ((v0 > 0) && (!android.text.TextUtils.isEmpty(p7))) {
                long v2_0 = com.blankj.utilcode.util.p1.X0(com.yunke.common.util.DateUtils.a.b(p7));
                if ((v2_0 > 0) && (((System.currentTimeMillis() - v2_0) / ((long) 86400000)) >= ((long) v0))) {
                    return 1;
                }
            }
        } catch (Exception) {
        }
        return 0;
    }

    public static final synthetic Object q(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.n0(p1, p2, p3);
    }

    private final Object q0(com.yunke.rpa.uni.UiObject p18, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p19, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p20, kotlin.coroutines.Continuation p21)
    {
        String v3_1;
        Boolean v1_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$n)) {
            v3_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$n(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$n) p21);
            String v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$n) p21).g;
            if ((v4_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$n) p21).g = (v4_6 - -2147483648);
            }
        }
        String v5_5;
        long v14_7;
        String v5_1;
        Boolean v1_10;
        String v5_6;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_2;
        StringBuilder v6_1;
        Boolean v1_2;
        String v2_15;
        StringBuilder v6_2;
        Boolean v1_7;
        String v7_6;
        String v5_3;
        Boolean v1_12;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v13_0;
        String v3_5;
        String v2_26;
        String v2_3 = v3_1.e;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_3);
                p20.setPrivateReplyStatus(0);
                if (!android.text.TextUtils.isEmpty(p19.getPrivateReply())) {
                    String v2_2 = p19.getPrivateReply();
                    v3_1.a = this;
                    v5_1 = p19;
                    v3_1.b = p19;
                    v3_1.c = p20;
                    v3_1.g = 1;
                    v2_3 = this.f0(v2_2, v3_1);
                    if (v2_3 != v4_1) {
                        v13_0 = this;
                        String v2_4 = ((java.util.List) v2_3);
                        if ((v2_4 != null) && (!v2_4.isEmpty())) {
                            if ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.c.isEmpty()) || (!com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.c.contains(v5_1.getThirdFriendNickName()))) {
                                v3_1.a = v13_0;
                                v3_1.b = v1_0;
                                v3_1.c = v2_4;
                                v3_1.g = 2;
                                if (v13_0.V0(1000, v3_1) != v4_1) {
                                    v5_3 = v1_0;
                                    v1_2 = v2_4;
                                    v3_1.a = v13_0;
                                    v3_1.b = v5_3;
                                    v3_1.c = v1_2;
                                    v3_1.g = 3;
                                    v2_3 = com.yunke.helper.script.util.XhsScriptUtil.a.d(v3_1);
                                    if (v2_3 != v4_1) {
                                        String v2_6 = ((com.yunke.rpa.uni.UiObject) v2_3);
                                        if (v2_6 != null) {
                                            if (com.yunke.rpa.uni.UiObject.u(v2_6, 0, 0, 2, 0)) {
                                                v3_1.a = v13_0;
                                                v3_1.b = v5_3;
                                                v3_1.c = v1_2;
                                                v3_1.g = 4;
                                                if (v13_0.V0(2000, v3_1) != v4_1) {
                                                    v3_1.a = v13_0;
                                                    v3_1.b = v5_3;
                                                    v3_1.c = v1_2;
                                                    v3_1.g = 5;
                                                    v2_3 = v13_0.o0(v3_1);
                                                    if (v2_3 != v4_1) {
                                                        v14_7 = v13_0;
                                                        v13_2 = v5_3;
                                                        if (!((Boolean) v2_3).booleanValue()) {
                                                            String v2_13 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a;
                                                            v5_5 = v2_13.j(v1_2);
                                                            v2_15 = v2_13.k(v1_2).size();
                                                            String v15_2 = com.yunke.helper.script.Script.a.n();
                                                            Boolean v1_3 = v1_2.size();
                                                            int v11_0 = v5_5.size();
                                                            String v7_2 = new StringBuilder();
                                                            v7_2.append("size===");
                                                            v7_2.append(v1_3);
                                                            v7_2.append("---");
                                                            v7_2.append(v11_0);
                                                            com.yunke.util.j.a(v15_2, v7_2.toString());
                                                            if (v5_5.isEmpty()) {
                                                                v1_7 = 0;
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "文本发送完成");
                                                                if (v2_15 <= null) {
                                                                    v6_1 = v13_2;
                                                                    v3_1.a = v14_7;
                                                                    v3_1.b = v6_1;
                                                                    v3_1.c = v5_5;
                                                                    v3_1.d = v1_7;
                                                                    v3_1.g = 10;
                                                                    if (v14_7.F0("发送私信成功", v3_1) != v4_1) {
                                                                        v7_6 = v14_7;
                                                                        v2_26 = 1;
                                                                        v6_1.setPrivateReplyStatus(v2_26);
                                                                        v3_1.a = v7_6;
                                                                        v3_1.b = v6_1;
                                                                        v3_1.c = v5_5;
                                                                        v3_1.d = v1_7;
                                                                        v3_1.g = 11;
                                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v3_1) != v4_1) {
                                                                            v3_1.a = v6_1;
                                                                            v3_1.b = 0;
                                                                            v3_1.c = 0;
                                                                            v3_1.d = v1_7;
                                                                            v3_1.g = 12;
                                                                            v3_5 = v7_6.U(v5_5, v3_1);
                                                                            if (v3_5 != v4_1) {
                                                                                String v4_2;
                                                                                String v3_6 = ((String) v3_5);
                                                                                if (v3_6 != null) {
                                                                                    v4_2 = 0;
                                                                                } else {
                                                                                    v4_2 = v2_26;
                                                                                }
                                                                                String v5_7;
                                                                                v6_1.setPrivateMsgSendableStatus(v4_2);
                                                                                String v4_4 = com.yunke.helper.script.Script.a.n();
                                                                                if (v3_6 != null) {
                                                                                    v5_7 = v3_6;
                                                                                } else {
                                                                                    v5_7 = "无";
                                                                                }
                                                                                String v3_7;
                                                                                if (v3_6 != null) {
                                                                                    v3_7 = 0;
                                                                                } else {
                                                                                    v3_7 = v2_26;
                                                                                }
                                                                                int v11_2;
                                                                                StringBuilder v6_4 = new StringBuilder();
                                                                                v6_4.append("私信发送失败提示检测: 命中=");
                                                                                v6_4.append(v5_7);
                                                                                v6_4.append(", 可正常发送=");
                                                                                v6_4.append(v3_7);
                                                                                com.yunke.util.j.a(v4_4, v6_4.toString());
                                                                                if (v1_7 == null) {
                                                                                    v11_2 = 0;
                                                                                } else {
                                                                                    v11_2 = v2_26;
                                                                                }
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v3_1.a = v14_7;
                                                                    v3_1.b = v13_2;
                                                                    v3_1.c = v5_5;
                                                                    v3_1.g = 8;
                                                                    v2_3 = v14_7.P0("", v2_15, v3_1);
                                                                    if (v2_3 != v4_1) {
                                                                        v1_12 = v5_5;
                                                                        v5_6 = v13_2;
                                                                        v6_2 = v14_7;
                                                                        if (((Boolean) v2_3).booleanValue()) {
                                                                            v3_1.a = v6_2;
                                                                            v3_1.b = v5_6;
                                                                            v3_1.c = v1_12;
                                                                            v3_1.g = 9;
                                                                            if (v6_2.V0(5000, v3_1) != v4_1) {
                                                                                v14_7 = v6_2;
                                                                                v6_1 = v5_6;
                                                                                v5_5 = v1_12;
                                                                                v1_7 = 1;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                v3_1.a = v14_7;
                                                                v3_1.b = v13_2;
                                                                v3_1.c = v5_5;
                                                                v3_1.d = v2_15;
                                                                v3_1.g = 6;
                                                                Boolean v1_9 = v14_7.O0("", v5_5, v3_1);
                                                                if (v1_9 != v4_1) {
                                                                    v2_3 = v1_9;
                                                                    v1_10 = v2_15;
                                                                    if (((Boolean) v2_3).booleanValue()) {
                                                                        v2_15 = v1_10;
                                                                        v1_7 = 1;
                                                                    } else {
                                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                        v3_1.a = 0;
                                                                        v3_1.b = 0;
                                                                        v3_1.c = 0;
                                                                        v3_1.g = 7;
                                                                        if (v14_7.V0(2000, v3_1) != v4_1) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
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
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                Boolean v1_24 = com.yunke.helper.script.Script.a.n();
                                String v2_27 = v5_1.getThirdFriendNickName();
                                String v3_10 = new StringBuilder();
                                v3_10.append("本次发送过私信");
                                v3_10.append(v2_27);
                                com.yunke.util.j.a(v1_24, v3_10.toString());
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v1_0 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.c);
                v5_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v3_1.b);
                v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 2:
                v1_2 = ((java.util.List) v3_1.c);
                v5_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 3:
                v1_2 = ((java.util.List) v3_1.c);
                v5_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 4:
                v1_2 = ((java.util.List) v3_1.c);
                v5_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 5:
                v1_2 = ((java.util.List) v3_1.c);
                v5_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 6:
                v1_10 = v3_1.d;
                v5_5 = ((java.util.List) v3_1.c);
                v13_2 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v14_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 8:
                v1_12 = ((java.util.List) v3_1.c);
                v5_6 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v6_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 9:
                v1_12 = ((java.util.List) v3_1.c);
                v5_6 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v6_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 10:
                v1_7 = v3_1.d;
                v5_5 = ((java.util.List) v3_1.c);
                v6_1 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v7_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_26 = 1;
                break;
            case 11:
                v1_7 = v3_1.d;
                v5_5 = ((java.util.List) v3_1.c);
                v6_1 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v7_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_26 = 1;
                break;
            case 12:
                v1_7 = v3_1.d;
                String v3_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v6_1 = v3_3;
                v3_5 = v2_3;
                v2_26 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_1;
    }

    public static final synthetic Object r(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    private final Object r0(com.yunke.rpa.uni.UiObject p25, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p26, String p27, kotlin.coroutines.Continuation p28)
    {
        Object v2_1;
        if (!(p28 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$o)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$o(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$o) p28);
            Exception v3_30 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$o) p28).f;
            if ((v3_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$o) p28).f = (v3_30 - -2147483648);
            }
        }
        int v6_0 = v2_1;
        Exception v0_1;
        Exception v3_9;
        Exception v3_5;
        Object v4_6;
        Exception v0_16;
        Object v4_11;
        int v5_0;
        Object v4_3;
        Exception v3_0;
        Object v4_0;
        Exception v0_5 = v6_0.d;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                if (p27 != null) {
                    if (!kotlin.text.StringsKt.isBlank(p27)) {
                        v0_1 = kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.db.model.MsgContent(p27, 0, 0, 0, 0, 30, 0));
                        v3_0 = p25;
                        v5_0 = this;
                        v6_0.a = v5_0;
                        v6_0.b = v3_0;
                        v6_0.c = v0_1;
                        v6_0.f = 2;
                        if (v5_0.x0(v6_0) != v2_2) {
                            v4_3 = v3_0;
                            Exception v3_2 = v5_0;
                            if (v0_1 != null) {
                                if (!v0_1.isEmpty()) {
                                    Object v4_4 = v4_3.N(com.yunke.rpa.api.By.a.R0("回复").w0(1));
                                    if (v4_4 != null) {
                                        v6_0.a = v3_2;
                                        v6_0.b = v0_1;
                                        v6_0.c = 0;
                                        v6_0.f = 3;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_4, 0, 0, v6_0, 2, 0) != v2_2) {
                                            v3_5 = v0_1;
                                            v4_6 = v3_2;
                                            v6_0.a = v4_6;
                                            v6_0.b = v3_5;
                                            v6_0.f = 4;
                                            if (com.yunke.helper.ui.windows.Windows.a.e0(0, v6_0) != v2_2) {
                                                v6_0.a = v4_6;
                                                v6_0.b = v3_5;
                                                v6_0.f = 5;
                                                if (v4_6.V0(1500, v6_0) != v2_2) {
                                                    v6_0.a = v4_6;
                                                    v6_0.b = v3_5;
                                                    v6_0.f = 6;
                                                    if (v4_6.V0(1000, v6_0) != v2_2) {
                                                        Exception v0_15 = com.yunke.rpa.api.By.a.q("android.widget.EditText").r0("回复").w0(1);
                                                        v6_0.a = v4_6;
                                                        v6_0.b = v3_5;
                                                        v6_0.f = 7;
                                                        v0_5 = v0_15.l0(1000, v6_0);
                                                        if (v0_5 != v2_2) {
                                                            v0_16 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                            if (v0_16 != null) {
                                                                Exception v3_7 = v0_16;
                                                                Exception v0_20 = v3_5;
                                                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v10_2 = v4_6;
                                                                if (v3_7 != null) {
                                                                    Object v4_10 = String.valueOf(((com.yunke.repository.db.model.MsgContent) v0_20.get(0)).getAnswer());
                                                                    v6_0.a = v10_2;
                                                                    v6_0.b = v0_20;
                                                                    v6_0.f = 9;
                                                                    int v7_4 = v6_0;
                                                                    v6_0 = v7_4;
                                                                    if (com.yunke.rpa.uni.UiObject.P0(v3_7, v4_10, 0, 0, v7_4, 4, 0) != v2_2) {
                                                                        v3_9 = v0_20;
                                                                        v4_11 = v10_2;
                                                                        Exception v0_23 = com.yunke.helper.script.Script.a.n();
                                                                        int v5_15 = ((com.yunke.repository.db.model.MsgContent) v3_9.get(0)).getAnswer();
                                                                        int v7_6 = new StringBuilder();
                                                                        v7_6.append("回复输入框");
                                                                        v7_6.append(v5_15);
                                                                        com.yunke.util.j.a(v0_23, v7_6.toString());
                                                                        v6_0.a = v3_9;
                                                                        v6_0.b = 0;
                                                                        v6_0.f = 10;
                                                                        if (v4_11.V0(2000, v6_0) != v2_2) {
                                                                            Exception v0_29 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(1);
                                                                            v6_0.a = v3_9;
                                                                            v6_0.f = 11;
                                                                            v0_5 = v0_29.l0(1000, v6_0);
                                                                            if (v0_5 != v2_2) {
                                                                                Exception v0_30 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                                                if (v0_30 == null) {
                                                                                    v6_0.a = 0;
                                                                                    v6_0.f = 14;
                                                                                    if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6_0) != v2_2) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    Object v4_16 = com.yunke.helper.script.Script.a.n();
                                                                                    Exception v3_12 = ((com.yunke.repository.db.model.MsgContent) v3_9.get(0)).getAnswer();
                                                                                    int v5_18 = new StringBuilder();
                                                                                    v5_18.append("点击发送按钮===回复内容为===");
                                                                                    v5_18.append(v3_12);
                                                                                    com.yunke.util.j.a(v4_16, v5_18.toString());
                                                                                    v6_0.a = 0;
                                                                                    v6_0.f = 12;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v0_30, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                        v6_0.f = 13;
                                                                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(1000, v6_0) != v2_2) {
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
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到回复输入框");
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                Exception v0_19 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                v6_0.a = v4_6;
                                                                v6_0.b = v3_5;
                                                                v6_0.f = 8;
                                                                v0_5 = v0_19.l0(-1, v6_0);
                                                                if (v0_5 != v2_2) {
                                                                    v0_16 = ((com.yunke.rpa.uni.UiObject) v0_5);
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
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                }
                            }
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                        }
                    } else {
                    }
                }
                if (!android.text.TextUtils.isEmpty(p26.getCommentReply())) {
                    Exception v0_4 = p26.getCommentReply();
                    v6_0.a = this;
                    v3_0 = p25;
                    v6_0.b = p25;
                    v6_0.f = 1;
                    v0_5 = this.f0(v0_4, v6_0);
                    if (v0_5 != v2_2) {
                        v4_0 = this;
                        v0_1 = ((java.util.List) v0_5);
                        v5_0 = v4_0;
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v3_0 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v4_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                Exception v3_34 = ((java.util.List) v6_0.c);
                v4_3 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = v3_34;
                break;
            case 3:
                v3_5 = ((java.util.List) v6_0.b);
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                v3_5 = ((java.util.List) v6_0.b);
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                v3_5 = ((java.util.List) v6_0.b);
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 6:
                v3_5 = ((java.util.List) v6_0.b);
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 7:
                v3_5 = ((java.util.List) v6_0.b);
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 8:
                v3_5 = ((java.util.List) v6_0.b);
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 9:
                v3_9 = ((java.util.List) v6_0.b);
                v4_11 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 10:
                v3_9 = ((java.util.List) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 11:
                v3_9 = ((java.util.List) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_5);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 15:
                Object v2_5 = ((Exception) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                Exception v0_43 = com.yunke.helper.script.Script.a.n();
                Object v2_6 = v2_5.getMessage();
                Exception v3_24 = new StringBuilder();
                v3_24.append("错误");
                v3_24.append(v2_6);
                com.yunke.util.j.a(v0_43, v3_24.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object s(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p3, kotlin.coroutines.Continuation p4)
    {
        return p0.q0(p1, p2, p3, p4);
    }

    static synthetic Object s0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.r0(p1, p2, p3, p4);
    }

    public static final synthetic Object t(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.r0(p1, p2, p3, p4);
    }

    private final Object t0(kotlin.coroutines.Continuation p4)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.b, "motorola")) {
            if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), kotlin.random.Random.Default) >= 30) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                return kotlin.Unit.INSTANCE;
            } else {
                kotlin.Unit v4_4 = this.J0(p4);
                if (v4_4 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v4_4;
                }
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic Object u(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    private final Object u0(kotlin.coroutines.Continuation p38)
    {
        String v2_1;
        if (!(p38 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$p)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$p(this, p38);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$p) p38);
            com.yunke.helper.script.aiimg.ByAi v3_33 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$p) p38).d;
            if ((v3_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$p) p38).d = (v3_33 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$p v6 = v2_1;
        com.yunke.helper.script.aiimg.ByAi v3_12;
        com.yunke.helper.script.aiimg.ByAi v3_1;
        com.yunke.helper.script.aiimg.ByAi v12_2;
        Object v1_12 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_12);
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.b, "motorola")) {
                    if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), kotlin.random.Random.Default) >= 40) {
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.g) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                            v6.a = this;
                            v6.d = 1;
                            if (this.V0(2000, v6) != v2_2) {
                                v3_1 = this;
                                v6.a = v3_1;
                                v6.d = 2;
                                v1_12 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v6);
                                if (v1_12 != v2_2) {
                                    if (((Boolean) v1_12).booleanValue()) {
                                        v6.a = v3_1;
                                        v6.d = 3;
                                        v1_12 = v3_1.c1(v6);
                                        if (v1_12 != v2_2) {
                                            if (((Boolean) v1_12).booleanValue()) {
                                                v6.a = 0;
                                                v6.d = 5;
                                                v1_12 = v3_1.h1(v6);
                                                if (v1_12 != v2_2) {
                                                    if (((Boolean) v1_12).booleanValue()) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有限制，重新进入");
                                                        return kotlin.Unit.INSTANCE;
                                                    } else {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v6.a = v3_1;
                                                v6.d = 4;
                                                v1_12 = v3_1.c1(v6);
                                                if (v1_12 != v2_2) {
                                                    if (((Boolean) v1_12).booleanValue()) {
                                                    } else {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                } else {
                                                }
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
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v6.a = this;
                        v6.d = 6;
                        if (this.V0(1500, v6) != v2_2) {
                            v3_12 = this;
                            int v14 = "活动消息";
                            Object v1_37 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.listOf(new String[] {"赞和收藏", "首页"})), kotlin.random.Random.Default));
                            int v4_3 = com.yunke.helper.script.Script.a.n();
                            int v7_2 = new StringBuilder();
                            v7_2.append("执行随机操作: ");
                            v7_2.append(v1_37);
                            com.yunke.util.j.a(v4_3, v7_2.toString());
                            switch (v1_37.hashCode()) {
                                case 25105:
                                    if (v1_37.equals("我")) {
                                        com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                                        v6.a = v3_12;
                                        v6.d = 23;
                                        if (v3_12.V0(2000, v6) != v2_2) {
                                            v6.a = v3_12;
                                            v6.d = 24;
                                            if (v3_12.J0(v6) != v2_2) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了我");
                                                v6.a = v3_12;
                                                v6.d = 27;
                                                v1_12 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v6);
                                                if (v1_12 != v2_2) {
                                                    if (((Boolean) v1_12).booleanValue()) {
                                                        v6.a = v3_12;
                                                        v6.d = 28;
                                                        v1_12 = v3_12.c1(v6);
                                                        if (v1_12 != v2_2) {
                                                            if (((Boolean) v1_12).booleanValue()) {
                                                                v6.a = 0;
                                                                v6.d = 30;
                                                                v1_12 = v3_12.h1(v6);
                                                                if (v1_12 != v2_2) {
                                                                    if (((Boolean) v1_12).booleanValue()) {
                                                                        return kotlin.Unit.INSTANCE;
                                                                    } else {
                                                                        return kotlin.Unit.INSTANCE;
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v6.a = v3_12;
                                                                v6.d = 29;
                                                                v1_12 = v3_12.c1(v6);
                                                                if (v1_12 != v2_2) {
                                                                    if (((Boolean) v1_12).booleanValue()) {
                                                                    } else {
                                                                        return kotlin.Unit.INSTANCE;
                                                                    }
                                                                } else {
                                                                }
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
                                        } else {
                                        }
                                    } else {
                                    }
                                case 1257887:
                                    if (v1_37.equals("首页")) {
                                        com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "首页", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                                        v6.a = v3_12;
                                        v6.d = 25;
                                        if (v3_12.V0(2000, v6) != v2_2) {
                                            v6.a = v3_12;
                                            v6.d = 26;
                                            if (v3_12.J0(v6) != v2_2) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了首页");
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                    break;
                                case 797994819:
                                    if (v1_37.equals("新增关注")) {
                                        Object v1_81 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("新增关注").w0(1);
                                        v6.a = v3_12;
                                        v6.d = 11;
                                        v1_12 = v1_81.l0(1000, v6);
                                        if (v1_12 != v2_2) {
                                            v12_2 = v3_12;
                                            com.yunke.helper.script.aiimg.ByAi v3_26 = ((com.yunke.rpa.uni.UiObject) v1_12);
                                            if (v3_26 == null) {
                                                v3_12 = v12_2;
                                            } else {
                                                v6.a = v12_2;
                                                v6.d = 12;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_26, 0, 0, v6, 2, 0) != v2_2) {
                                                    v3_12 = v12_2;
                                                    v6.a = v3_12;
                                                    v6.d = 13;
                                                    if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 14;
                                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.J0(v6) != v2_2) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了新增关注");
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
                                    break;
                                case 854274420:
                                    if (v1_37.equals("活动消息")) {
                                        Object v1_68 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("活动消息").w0(1);
                                        v6.a = v3_12;
                                        v6.d = 15;
                                        v1_12 = v1_68.l0(1000, v6);
                                        if (v1_12 != v2_2) {
                                            v12_2 = v3_12;
                                            com.yunke.helper.script.aiimg.ByAi v3_22 = ((com.yunke.rpa.uni.UiObject) v1_12);
                                            if (v3_22 == null) {
                                            } else {
                                                v6.a = v12_2;
                                                v6.d = 16;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6, 2, 0) != v2_2) {
                                                    v3_12 = v12_2;
                                                    v6.a = v3_12;
                                                    v6.d = 17;
                                                    if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 18;
                                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.J0(v6) != v2_2) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了活动消息");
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
                                    break;
                                case 985269291:
                                    if (v1_37.equals("系统消息")) {
                                        Object v1_55 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("系统消息").w0(1);
                                        v6.a = v3_12;
                                        v6.d = 19;
                                        v1_12 = v1_55.l0(1000, v6);
                                        if (v1_12 != v2_2) {
                                            v12_2 = v3_12;
                                            com.yunke.helper.script.aiimg.ByAi v3_18 = ((com.yunke.rpa.uni.UiObject) v1_12);
                                            if (v3_18 == null) {
                                            } else {
                                                v6.a = v12_2;
                                                v6.d = 20;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_18, 0, 0, v6, 2, 0) != v2_2) {
                                                    v3_12 = v12_2;
                                                    v6.a = v3_12;
                                                    v6.d = 21;
                                                    if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 22;
                                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.J0(v6) != v2_2) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了系统消息");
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
                                    break;
                                case 1099773639:
                                    if (v1_37.equals("赞和收藏")) {
                                        Object v1_42 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("赞和收藏").w0(1);
                                        v6.a = v3_12;
                                        v6.d = 7;
                                        v1_12 = v1_42.l0(1000, v6);
                                        if (v1_12 != v2_2) {
                                            v12_2 = v3_12;
                                            com.yunke.helper.script.aiimg.ByAi v3_15 = ((com.yunke.rpa.uni.UiObject) v1_12);
                                            if (v3_15 == null) {
                                            } else {
                                                v6.a = v12_2;
                                                v6.d = 8;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6, 2, 0) != v2_2) {
                                                    v3_12 = v12_2;
                                                    v6.a = v3_12;
                                                    v6.d = 9;
                                                    if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 10;
                                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.J0(v6) != v2_2) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了赞和收藏");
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
                                    break;
                                default:
                            }
                        } else {
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 2:
                v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 3:
                v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 4:
                v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 6:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 7:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 8:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 9:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 10:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 11:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 12:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 13:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 14:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 15:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 16:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 17:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 18:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 19:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 20:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 21:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 22:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 23:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 24:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 25:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 26:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 27:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 28:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 29:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 30:
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object v(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u0(p1);
    }

    private final Object v0(com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return this.w0(p1, p2);
    }

    public static final synthetic Object w(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v0(p1, p2);
    }

    public static final synthetic Object x(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x0(p1);
    }

    private final Object x0(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$r)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$r(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$r) p14);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$r) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$r) p14).e = (v1_2 - -2147483648);
            }
        }
        int v10_4;
        int v2_1;
        Boolean v14_8;
        Boolean v14_2 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_2);
                v14_8 = this;
                v2_1 = 0;
                v0_3.a = v14_8;
                v0_3.b = v2_1;
                v0_3.e = 1;
                if (v14_8.V0(1000, v0_3) != v1_1) {
                    v10_4 = v14_8;
                    v0_3.a = v10_4;
                    v0_3.b = v2_1;
                    v0_3.e = 2;
                    v14_2 = v10_4.T(v0_3);
                    if (v14_2 != v1_1) {
                        if (!((Boolean) v14_2).booleanValue()) {
                            Boolean v14_19 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                            v0_3.a = v10_4;
                            v0_3.b = v2_1;
                            v0_3.e = 3;
                            v14_2 = v14_19.l0(500, v0_3);
                            if (v14_2 != v1_1) {
                                if (((com.yunke.rpa.uni.UiObject) v14_2) == null) {
                                    v2_1++;
                                    v0_3.a = v10_4;
                                    v0_3.b = v2_1;
                                    v0_3.e = 5;
                                    v14_2 = com.yunke.helper.script.util.XhsScriptUtil.a.f(v0_3);
                                    if (v14_2 != v1_1) {
                                        if (!((Boolean) v14_2).booleanValue()) {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                            v0_3.a = v10_4;
                                            v0_3.b = v2_1;
                                            v0_3.e = 6;
                                            if (v10_4.V0(1000, v0_3) != v1_1) {
                                                v14_8 = v10_4;
                                                int v10_1 = com.yunke.helper.script.Script.a.n();
                                                String v11_3 = new StringBuilder();
                                                v11_3.append("返回次数");
                                                v11_3.append(v2_1);
                                                com.yunke.util.j.a(v10_1, v11_3.toString());
                                                if (v2_1 < 10) {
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
                                    Boolean v14_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("收到的评论和@").w0(1);
                                    v0_3.a = v10_4;
                                    v0_3.b = v2_1;
                                    v0_3.e = 4;
                                    v14_2 = v14_24.l0(500, v0_3);
                                    if (v14_2 != v1_1) {
                                        if (((com.yunke.rpa.uni.UiObject) v14_2) == null) {
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        }
                                    } else {
                                    }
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
            case 1:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 2:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 3:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 4:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 5:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 6:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object y(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B0(p1);
    }

    public static final synthetic Object z(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C0(p1);
    }

    public final Object L0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$x)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$x(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$x) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$x) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$x) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.T(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v7_1).booleanValue()) {
                    com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.V0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object M0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$y)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$y(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$y) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$y) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$y) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.T(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v7_1).booleanValue()) {
                    com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.V0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object N0(com.yunke.repository.db.table.AggregateChatModel p35, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p36, kotlin.coroutines.Continuation p37)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0;
        com.yunke.helper.script.util.WechatChattingManager v1_1;
        if (!(p37 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$z)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$z(this, p37);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$z) p37);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$z) p37).l;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$z) p37).l = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v15_1;
        Object v5_8;
        boolean v14_4;
        String v4_1;
        com.yunke.helper.script.util.WechatChattingManager v1_3;
        int v12_3;
        String v4_2;
        int v13_7;
        int v12_5;
        String v4_4;
        int v15_5;
        int v13_9;
        Object v5_13;
        int v13_10;
        int v12_8;
        int v13_11;
        int v12_9;
        int v12_10;
        String v10_3;
        boolean v14_12;
        String v8_0;
        String v11_0;
        String v8_1;
        String v11_1;
        int v20_0;
        String v8_2;
        int v0_1;
        String v33_0;
        int v23_0;
        String v8_4;
        String v11_4;
        int v0_3;
        int v23_1;
        String v11_5;
        int v13_1;
        String v8_6;
        int v37_1;
        boolean v14_1;
        String v4_0;
        int v12_1;
        com.yunke.helper.script.util.WechatChattingManager v1_2;
        int v13_4;
        int v0_2 = v1_1.j;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v9_0 = 0;
        String v10_0 = 1;
        switch (v1_1.l) {
            case 0:
                v37_1 = 0;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_3 = p35;
                v11_4 = 0;
                v13_10 = 0;
                v8_4 = v1_1;
                v12_8 = v2_0;
                v4_2 = 1;
                v1_2 = p36;
                boolean v14_8 = v0_3.getMsgContentList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v14_8);
                if (v11_4 >= v14_8.size()) {
                    v23_1 = v10_0;
                    if (v4_2 == null) {
                        String v8_5;
                        if (v4_2 == null) {
                            v8_5 = v37_1;
                        } else {
                            v8_5 = v23_1;
                        }
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_5);
                    } else {
                        v8_4.a = 0;
                        v8_4.b = 0;
                        v8_4.c = 0;
                        v8_4.d = 0;
                        v8_4.e = v4_2;
                        v8_4.l = 12;
                        if (v12_8.Q0(v1_2, v8_4) != v3_0) {
                            v1_3 = v4_2;
                            v4_2 = v1_3;
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    v8_4.a = v12_8;
                    v8_4.b = v0_3;
                    v8_4.c = v1_2;
                    v8_4.d = v9_0;
                    v8_4.e = v11_4;
                    v8_4.f = v13_10;
                    v8_4.g = v4_2;
                    v8_4.l = v10_0;
                    boolean v14_10 = v12_8.T(v8_4);
                    if (v14_10 != v3_0) {
                        v33_0 = v13_10;
                        v13_9 = v0_3;
                        v0_2 = v14_10;
                        boolean v14_11 = v33_0;
                        if (!((Boolean) v0_2).booleanValue()) {
                            int v0_10 = v13_9.getMsgContentList();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
                            int v0_12 = ((com.yunke.repository.db.model.MsgContent) v0_10.get(v11_4));
                            int v15_3 = v0_12.getAnswerType();
                            v23_0 = v10_0;
                            switch (v15_3.hashCode()) {
                                case 49:
                                    if (v15_3.equals("1")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                        int v15_11 = String.valueOf(v0_12.getAnswer());
                                        v8_4.a = v12_8;
                                        v8_4.b = v13_9;
                                        v8_4.c = v1_2;
                                        v8_4.e = v11_4;
                                        v8_4.f = v14_11;
                                        v8_4.l = 2;
                                        v20_0 = v8_4;
                                        String v8_7 = v14_11;
                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v15_11, 0, 0, 0, 0, v20_0, 30, 0);
                                        if (v0_2 != v3_0) {
                                            v13_7 = v12_8;
                                            v12_5 = v13_9;
                                            v4_1 = v8_7;
                                            v8_2 = v11_4;
                                            v11_4 = (v8_2 + 1);
                                            v4_2 = ((Boolean) v0_2).booleanValue();
                                            v0_3 = v12_5;
                                            v12_8 = v13_7;
                                            v13_10 = v4_1;
                                            v8_4 = v20_0;
                                            v10_0 = v23_0;
                                            v9_0 = 0;
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                case 50:
                                    if (v15_3.equals("2")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                        int v0_26 = v23_0;
                                        while(true) {
                                            int v15_8 = (v11_4 + v0_26);
                                            java.util.List v16_2 = v13_9.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v16_2);
                                            if ((v15_8 >= v16_2.size()) || (v0_26 >= 5)) {
                                                break;
                                            }
                                            int v9_3 = v13_9.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_3);
                                            int v9_5 = ((com.yunke.repository.db.model.MsgContent) v9_3.get(v15_8));
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getAnswerType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getAnswerType(), "3"))) {
                                                break;
                                            }
                                            v0_26++;
                                        }
                                        v8_4.a = v12_8;
                                        v8_4.b = v13_9;
                                        v8_4.c = v1_2;
                                        v8_4.e = v11_4;
                                        v8_4.f = v14_11;
                                        v8_4.g = v4_2;
                                        v8_4.h = v0_26;
                                        v8_4.l = 3;
                                        if (v12_8.V0(1500, v8_4) != v3_0) {
                                            v15_1 = v12_8;
                                            v12_3 = v11_4;
                                            v11_1 = v14_11;
                                            v14_4 = v13_9;
                                            v13_4 = v1_2;
                                            v1_1 = v8_4;
                                            v8_1 = v4_2;
                                            v4_0 = v0_26;
                                            v1_1.a = v15_1;
                                            v1_1.b = v14_4;
                                            v1_1.c = v13_4;
                                            v1_1.e = v12_3;
                                            v1_1.f = v11_1;
                                            v1_1.g = v8_1;
                                            v1_1.h = v4_0;
                                            v1_1.l = 4;
                                            v0_2 = com.yunke.helper.script.util.WechatChattingManager.a.u("相册", v1_1);
                                            if (v0_2 != v3_0) {
                                                v5_13 = v8_1;
                                                v8_0 = v11_1;
                                                if (!((Boolean) v0_2).booleanValue()) {
                                                    v10_3 = v1_1;
                                                    v1_2 = v13_4;
                                                    v0_3 = v14_4;
                                                    v14_1 = v15_1;
                                                    v11_4 = (v12_3 + v4_0);
                                                    v13_10 = (v8_0 + v4_0);
                                                    v4_2 = v5_13;
                                                    v8_4 = v10_3;
                                                    v12_8 = v14_1;
                                                } else {
                                                    v1_1.a = v15_1;
                                                    v1_1.b = v14_4;
                                                    v1_1.c = v13_4;
                                                    v1_1.e = v12_3;
                                                    v1_1.f = v8_0;
                                                    v1_1.g = v4_0;
                                                    v1_1.l = 5;
                                                    if (v15_1.V0(1500, v1_1) != v3_0) {
                                                        v11_0 = v12_3;
                                                        v12_1 = v13_4;
                                                        v13_1 = v14_4;
                                                        v14_1 = v15_1;
                                                        v1_1.a = v14_1;
                                                        v1_1.b = v13_1;
                                                        v1_1.c = v12_1;
                                                        v1_1.e = v11_0;
                                                        v1_1.f = v8_0;
                                                        v1_1.g = v4_0;
                                                        v1_1.l = 6;
                                                        boolean v30_1 = v1_1;
                                                        int v27_1 = v4_0;
                                                        int v26_1 = v8_0;
                                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v26_1, v27_1, 0, 0, v30_1, 12, 0);
                                                        if (v0_2 != v3_0) {
                                                            v8_0 = v26_1;
                                                            v4_0 = v27_1;
                                                            v1_1 = v30_1;
                                                            int v0_32;
                                                            if (v0_2 != 0) {
                                                                v0_32 = v37_1;
                                                            } else {
                                                                v0_32 = v23_0;
                                                            }
                                                            v5_13 = v0_32;
                                                            v10_3 = v1_1;
                                                            v1_2 = v12_1;
                                                            v0_3 = v13_1;
                                                            v12_3 = v11_0;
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
                                    }
                                case 51:
                                    if (v15_3.equals("3")) {
                                    } else {
                                    }
                                    break;
                                case 53:
                                    if (v15_3.equals("5")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                        v8_4.a = v12_8;
                                        v8_4.b = v13_9;
                                        v8_4.c = v1_2;
                                        v8_4.d = v0_12;
                                        v8_4.e = v11_4;
                                        v8_4.f = v14_11;
                                        v8_4.g = v4_2;
                                        v8_4.l = 7;
                                        if (v12_8.V0(1500, v8_4) != v3_0) {
                                            v12_9 = v0_12;
                                            v0_1 = v12_8;
                                            v13_11 = v1_2;
                                            v1_1 = v8_4;
                                            v8_6 = v14_11;
                                            v14_12 = v13_9;
                                            v1_1.a = v0_1;
                                            v1_1.b = v14_12;
                                            v1_1.c = v13_11;
                                            v1_1.d = v12_9;
                                            v1_1.e = v11_4;
                                            v1_1.f = v8_6;
                                            v1_1.g = v4_2;
                                            v1_1.l = 8;
                                            int v18_0 = v1_1;
                                            com.yunke.helper.script.util.WechatChattingManager v1_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v18_0, 2, 0);
                                            if (v1_4 != v3_0) {
                                                v15_5 = v0_1;
                                                v0_2 = v1_4;
                                                v5_8 = v4_2;
                                                v4_4 = v8_6;
                                                v1_1 = v18_0;
                                                if (!((Boolean) v0_2).booleanValue()) {
                                                    v8_4 = v1_1;
                                                    v1_2 = v13_11;
                                                    v13_10 = v4_4;
                                                    v4_2 = v5_8;
                                                    v0_3 = v14_12;
                                                    v12_8 = v15_5;
                                                    v11_4++;
                                                    v10_0 = v23_0;
                                                } else {
                                                    v1_1.a = v15_5;
                                                    v1_1.b = v14_12;
                                                    v1_1.c = v13_11;
                                                    v1_1.d = v12_9;
                                                    v1_1.e = v11_4;
                                                    v1_1.f = v4_4;
                                                    v1_1.l = 9;
                                                    if (v15_5.V0(1500, v1_1) != v3_0) {
                                                        int v0_17 = v12_9.getRemark();
                                                        if (v0_17 == 0) {
                                                            v0_17 = "";
                                                        }
                                                        String v25_0 = v0_17;
                                                        v1_1.a = v15_5;
                                                        v1_1.b = v14_12;
                                                        v1_1.c = v13_11;
                                                        v1_1.d = v9_0;
                                                        v1_1.e = v11_4;
                                                        v1_1.f = v4_4;
                                                        v1_1.l = 10;
                                                        boolean v30_0 = v1_1;
                                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v25_0, 0, 0, 0, 0, v30_0, 30, 0);
                                                        if (v0_2 != v3_0) {
                                                            v1_1 = v30_0;
                                                            v12_10 = v11_4;
                                                            v11_5 = v4_4;
                                                            v4_2 = ((Boolean) v0_2).booleanValue();
                                                            v1_1.a = v15_5;
                                                            v1_1.b = v14_12;
                                                            v1_1.c = v13_11;
                                                            v1_1.e = v12_10;
                                                            v1_1.f = v11_5;
                                                            v1_1.i = v4_2;
                                                            v1_1.l = 11;
                                                            if (v15_5.V0(1500, v1_1) != v3_0) {
                                                                v8_4 = v1_1;
                                                                v1_2 = v13_11;
                                                                v13_10 = v11_5;
                                                                v11_4 = v12_10;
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
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                default:
                            }
                            v11_4++;
                            v0_3 = v13_9;
                            v13_10 = v14_11;
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v37_1);
                        }
                    } else {
                        return v3_0;
                    }
                }
            case 1:
                v37_1 = 0;
                v4_2 = v1_1.g;
                String v8_3 = v1_1.f;
                v11_4 = v1_1.e;
                int v12_7 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v13_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                boolean v14_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v33_0 = v8_3;
                v8_4 = v1_1;
                v1_2 = v12_7;
                v12_8 = v14_7;
                break;
            case 2:
                v37_1 = 0;
                v4_1 = v1_1.f;
                v8_2 = v1_1.e;
                String v11_3 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v12_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_0 = v1_1;
                v23_0 = 1;
                v1_2 = v11_3;
                break;
            case 3:
                v37_1 = 0;
                v4_0 = v1_1.h;
                v8_1 = v1_1.g;
                v11_1 = v1_1.f;
                v12_3 = v1_1.e;
                v13_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v14_4 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 4:
                v37_1 = 0;
                v4_0 = v1_1.h;
                v8_1 = v1_1.g;
                v11_1 = v1_1.f;
                v12_3 = v1_1.e;
                v13_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v14_4 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 5:
                v37_1 = 0;
                v4_0 = v1_1.g;
                v8_0 = v1_1.f;
                v11_0 = v1_1.e;
                v12_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 6:
                v37_1 = 0;
                v4_0 = v1_1.g;
                v8_0 = v1_1.f;
                v11_0 = v1_1.e;
                v12_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 7:
                v37_1 = 0;
                v4_2 = v1_1.g;
                v8_6 = v1_1.f;
                v11_4 = v1_1.e;
                v12_9 = ((com.yunke.repository.db.model.MsgContent) v1_1.d);
                v13_11 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v14_12 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                int v15_16 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v0_1 = v15_16;
                break;
            case 8:
                String v4_9 = v1_1.g;
                String v11_6 = v1_1.f;
                int v12_14 = v1_1.e;
                int v13_17 = ((com.yunke.repository.db.model.MsgContent) v1_1.d);
                boolean v14_19 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                int v15_14 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v37_1 = 0;
                String v8_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v5_8 = v4_9;
                v23_0 = 1;
                v4_4 = v11_6;
                v11_4 = v12_14;
                v12_9 = v13_17;
                v13_11 = v14_19;
                v14_12 = v15_14;
                v15_5 = v8_10;
                break;
            case 9:
                v4_4 = v1_1.f;
                v11_4 = v1_1.e;
                v12_9 = ((com.yunke.repository.db.model.MsgContent) v1_1.d);
                v13_11 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v14_12 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v37_1 = 0;
                break;
            case 10:
                v4_4 = v1_1.f;
                v11_4 = v1_1.e;
                int v12_12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                int v13_14 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                boolean v14_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v15_5 = v14_15;
                v37_1 = 0;
                v14_12 = v13_14;
                v13_11 = v12_12;
                break;
            case 11:
                v4_2 = v1_1.i;
                v11_5 = v1_1.f;
                v12_10 = v1_1.e;
                v13_11 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_1.c);
                v14_12 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v37_1 = 0;
                break;
            case 12:
                v1_3 = v1_1.e;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_1 = 1;
                v37_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final void R0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.b = p2;
        return;
    }

    public final void S0(int p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.d = p1;
        return;
    }

    public final void T0(boolean p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.g = p1;
        return;
    }

    public final void U0(int p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h = p1;
        return;
    }

    public final Object W0(String p7, com.yunke.repository.db.table.AppInstanceModel p8, com.yunke.repository.model.TiktokSendActionModel p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d0 v0_2;
        if (!(p10 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d0)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d0(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d0) p10);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d0) p10).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$d0) p10).e = (v1_2 - -2147483648);
            }
        }
        String v7_3;
        String v7_1;
        Boolean v10_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            if (!android.text.TextUtils.isEmpty(p7)) {
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.c.clear();
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.i = 0;
                v0_2.a = this;
                v0_2.e = 1;
                v10_1 = this.Y0(p7, p8, p9, v0_2);
                if (v10_1 != v1_1) {
                    v7_1 = this;
                    boolean v8_1 = ((Boolean) v10_1).booleanValue();
                    v0_2.a = 0;
                    v0_2.b = v8_1;
                    v0_2.e = 2;
                    v10_1 = v7_1.T(v0_2);
                    if (v10_1 != v1_1) {
                        v7_3 = v8_1;
                    } else {
                        return v1_1;
                    }
                }
            } else {
                return "失败";
            }
        } else {
            if (v2_0 == 1) {
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v7_3 = v0_2.b;
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (!((Boolean) v10_1).booleanValue()) {
            if (v7_3 == null) {
                return "失败";
            } else {
                return "";
            }
        } else {
            return "失败";
        }
    }

    public final String Z()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.b;
    }

    public final Object c0(kotlin.coroutines.Continuation p39)
    {
        String v2_1;
        if (!(p39 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f(this, p39);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f) p39);
            Object v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f) p39).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$f) p39).i = (v3_2 - -2147483648);
            }
        }
        StringBuilder v8_0;
        long v6_7;
        int v1_8;
        StringBuilder v8_1;
        Object v12_5;
        java.util.List v13_3;
        Object v12_1;
        int v4_0;
        String v7_7;
        int v4_10;
        int v4_6;
        int v11_2;
        StringBuilder v5_3;
        int v1_4 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.i;
        int v11_0 = 1;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_4);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
            Object v12_4 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
            int v1_27 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
            if ((v1_27 != 0) && (v1_27.length() != 0)) {
                return v12_4;
            } else {
                v2_1.a = this;
                v2_1.b = v12_4;
                v2_1.i = 1;
                if (this.V0(2500, v2_1) != v3_1) {
                    v4_10 = v12_4;
                    v12_5 = this;
                    int v1_31 = com.yunke.rpa.api.By.a.D("头像,");
                    v2_1.a = v12_5;
                    v2_1.b = v4_10;
                    v2_1.i = 2;
                    v1_4 = v1_31.l0(3000, v2_1);
                    if (v1_4 != v3_1) {
                        v8_0 = v12_5;
                        String v15_0;
                        int v1_1 = ((com.yunke.rpa.uni.UiObject) v1_4);
                        Object v12_0 = com.yunke.helper.script.Script.a;
                        java.util.List v13_0 = v12_0.n();
                        if (v1_1 == 0) {
                            v15_0 = 0;
                        } else {
                            v15_0 = 1;
                        }
                        String v9_0;
                        if (v1_1 == 0) {
                            v9_0 = 0;
                        } else {
                            v9_0 = v1_1.l();
                        }
                        long v6_1 = new StringBuilder();
                        v6_1.append("userAvatarNode!=null ");
                        v6_1.append(v15_0);
                        v6_1.append(" bounds=");
                        v6_1.append(v9_0);
                        com.yunke.util.j.a(v13_0, v6_1.toString());
                        if (v1_1 != 0) {
                            int v1_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v1_1.l().right, v1_1.l().top, com.blankj.utilcode.util.g1.d(), v1_1.l().bottom).m("TextView"), 0, 1, 0);
                            long v6_4 = v12_0.n();
                            if (v1_7 == 0) {
                                v11_0 = 0;
                            }
                            String v7_5 = new StringBuilder();
                            v7_5.append("tvArray!=null ");
                            v7_5.append(v11_0);
                            com.yunke.util.j.a(v6_4, v7_5.toString());
                            if ((v1_7 != 0) && (!v1_7.isEmpty())) {
                                v7_7 = "";
                                v12_1 = v1_7;
                                v1_8 = v4_10;
                                v4_0 = v1_7.size();
                                v6_7 = v8_0;
                                v8_1 = 0;
                                if (v8_1 >= v4_0) {
                                    int v4_4 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                    v2_1.a = v6_7;
                                    v2_1.b = v1_8;
                                    v2_1.c = v7_7;
                                    v2_1.d = 0;
                                    v2_1.i = 4;
                                    int v4_5 = v4_4.l0(2000, v2_1);
                                    if (v4_5 != v3_1) {
                                        v5_3 = v1_8;
                                        v1_4 = v4_5;
                                        v4_6 = v7_7;
                                        int v1_20;
                                        int v1_16 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                        if (v1_16 == 0) {
                                            v1_20 = 0;
                                        } else {
                                            int v1_17 = v1_16.Q0();
                                            if (v1_17 == 0) {
                                            } else {
                                                int v1_19 = v1_17.substring(5);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "this as java.lang.String).substring(startIndex)");
                                                if (v1_19 == 0) {
                                                } else {
                                                    v1_20 = kotlin.text.StringsKt.trim(v1_19).toString();
                                                }
                                            }
                                        }
                                        v5_3.setId(String.valueOf(v1_20));
                                        v5_3.setName(v4_6);
                                        v2_1.a = v5_3;
                                        v2_1.b = 0;
                                        v2_1.c = 0;
                                        v2_1.i = 5;
                                        if (v6_7.V0(1000, v2_1) != v3_1) {
                                            return v5_3;
                                        }
                                    }
                                } else {
                                    v2_1.a = v6_7;
                                    v2_1.b = v1_8;
                                    v2_1.c = v12_1;
                                    v2_1.d = v7_7;
                                    v2_1.e = v8_1;
                                    v2_1.f = v4_0;
                                    v2_1.i = 3;
                                    int v11_3 = v6_7.T(v2_1);
                                    if (v11_3 != v3_1) {
                                        v13_3 = v1_8;
                                        v1_4 = v11_3;
                                        v11_2 = v7_7;
                                        if (!((Boolean) v1_4).booleanValue()) {
                                            int v1_12 = com.yunke.helper.script.Script.a.n();
                                            String v7_10 = ((com.yunke.rpa.uni.UiObject) v12_1.get(v8_1)).Q0();
                                            StringBuilder v14_4 = new StringBuilder();
                                            v14_4.append("tvArray[");
                                            v14_4.append(v8_1);
                                            v14_4.append("] ");
                                            v14_4.append(v7_10);
                                            v14_4.append(" ");
                                            com.yunke.util.j.a(v1_12, v14_4.toString());
                                            if (v8_1 != null) {
                                                v7_7 = v11_2;
                                            } else {
                                                v7_7 = ((com.yunke.rpa.uni.UiObject) v12_1.get(v8_1)).Q0();
                                            }
                                            v8_1++;
                                            v1_8 = v13_3;
                                        } else {
                                            return v13_3;
                                        }
                                    }
                                }
                            } else {
                                return v4_10;
                            }
                        } else {
                            return v4_10;
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_10 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                v12_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
            } else {
                if (v4_1 == 2) {
                    v4_10 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                    v8_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_4);
                } else {
                    if (v4_1 == 3) {
                        v4_0 = v2_1.f;
                        v8_1 = v2_1.e;
                        v11_2 = ((String) v2_1.d);
                        v12_1 = ((java.util.List) v2_1.c);
                        v13_3 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                        StringBuilder v14_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_4);
                        v6_7 = v14_2;
                    } else {
                        if (v4_1 == 4) {
                            v4_6 = ((String) v2_1.c);
                            v5_3 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                            v6_7 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v1_4);
                        } else {
                            if (v4_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                String v2_5 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.a);
                                kotlin.ResultKt.throwOnFailure(v1_4);
                                return v2_5;
                            }
                        }
                    }
                }
            }
        }
        return v3_1;
    }

    public final int g0()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.d;
    }

    public final Object g1(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l0)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l0(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l0) p10);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l0) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$l0) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_1;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v0_2.a = this;
            v0_2.d = 1;
            v10_1 = this.Y(v0_2);
            if (v10_1 != v1_1) {
                v2_1 = this;
                Boolean v10_2 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v10_2 != null) {
                    Boolean v8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (v2_1.H0(v10_2, v8, v0_2) != v1_1) {
                        v0_2.a = v2_1;
                        v0_2.d = 3;
                        v10_1 = v2_1.T(v0_2);
                        if (v10_1 != v1_1) {
                            if (!((Boolean) v10_1).booleanValue()) {
                                v0_2.a = v2_1;
                                v0_2.d = 4;
                                v10_1 = v2_1.Y(v0_2);
                                if (v10_1 == v1_1) {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v10_1);
                            Boolean v10_7 = ((com.yunke.rpa.uni.UiObject) v10_1);
                            if (v10_7 != null) {
                                if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v10_7)) {
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final int k0()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h;
    }

    public final Object w0(com.yunke.rpa.uni.UiObject p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$q)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$q) p7);
            String v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$q) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$q) p7).d = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1;
        String v7_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v6_1 = com.yunke.rpa.uni.UiObject.B0(p6, 0, 0, 2, 0);
            if (v6_1 != null) {
                v0_2.a = v6_1;
                v0_2.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v6_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        String v7_6 = com.yunke.helper.script.Script.a.n();
        String v0_4 = new StringBuilder();
        v0_4.append("index==0----滚动-");
        v0_4.append(v6_1);
        com.yunke.util.j.a(v7_6, v0_4.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_1);
    }

    public final Object y0(boolean p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$s)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$s(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$s) p22);
            Object v3_11 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$s) p22).f;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$s) p22).f = (v3_11 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage$s v6 = v2_1;
        int v5_6;
        String v1_11;
        int v7_8;
        Object v11_2;
        Object v3_12;
        String v2_4;
        Object v11_3;
        Object v3_8;
        Object v3_4;
        int v15;
        int v14_0;
        String v4_10;
        String v4_6;
        Object v3_1;
        Object v11_1;
        int v7_3;
        String v1_3 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                String v1_38 = new kotlin.jvm.internal.Ref$BooleanRef();
                v6.b = v1_38;
                v3_12 = p21;
                v6.a = p21;
                v6.f = 1;
                if (this.V0(500, v6) != v2_2) {
                    v11_3 = v1_38;
                    String v1_2 = com.yunke.rpa.api.By.a.R0("安全限制").w0(1);
                    v6.b = v11_3;
                    v6.a = v3_12;
                    v6.f = 2;
                    v1_3 = v1_2.l0(1000, v6);
                    if (v1_3 != v2_2) {
                        if (((com.yunke.rpa.uni.UiObject) v1_3) == null) {
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到，安全限制");
                            String v1_9 = com.yunke.rpa.api.By.a.R0("知道了").w0(1);
                            v6.b = v11_3;
                            v6.a = v3_12;
                            v6.f = 3;
                            v1_3 = v1_9.l0(500, v6);
                            if (v1_3 != v2_2) {
                                Object v11_0 = v3_12;
                                v3_1 = v11_3;
                                String v1_10 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                if (v1_10 == null) {
                                    v15 = 0;
                                    v14_0 = 0;
                                    v1_11 = v11_0;
                                    v7_3 = 0;
                                    if (v7_3 != 0) {
                                        v11_3 = v3_1;
                                    } else {
                                        v4_6 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a;
                                        int v5_3 = com.yunke.rpa.api.By.a.z("知道了").w0(1);
                                        v6.b = v3_1;
                                        v6.c = v4_6;
                                        v6.a = v1_11;
                                        v6.f = 7;
                                        int v5_4 = v5_3.l0(500, v6);
                                        if (v5_4 != v2_2) {
                                            v11_2 = v1_11;
                                            v1_3 = v5_4;
                                            String v12_1 = v4_6;
                                            String v1_20 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                            if (v1_20 == null) {
                                                v7_8 = v14_0;
                                                if (v7_8 != 0) {
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到，知道了按钮");
                                                }
                                            } else {
                                                v6.b = v3_1;
                                                v6.c = v12_1;
                                                v6.a = v11_2;
                                                v6.f = 8;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_20, 0, 0, v6, 2, 0) != v2_2) {
                                                    v5_6 = v3_1;
                                                    v3_8 = v11_2;
                                                    v4_10 = v12_1;
                                                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.g = 1;
                                                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h = (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h + 1);
                                                    v6.b = v5_6;
                                                    v6.c = v4_10;
                                                    v6.a = v3_8;
                                                    v6.f = 9;
                                                    if (v4_10.V0(10000, v6) != v2_2) {
                                                        v5_6.element = 1;
                                                        if (v3_8 == null) {
                                                            v3_1 = v5_6;
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有限制，闲置10秒");
                                                            v7_8 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v15, v15, 2, v14_0);
                                                            v6.b = v5_6;
                                                            v6.c = v4_10;
                                                            v6.f = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                v2_4 = v5_6;
                                                                v3_1 = v2_4;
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
                                    }
                                } else {
                                    v6.b = v3_1;
                                    v6.a = v11_0;
                                    v6.f = 4;
                                    v15 = 0;
                                    v14_0 = 0;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_4 = v11_0;
                                        v11_1 = v3_1;
                                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.g = 1;
                                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h = (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.h + 1);
                                        v6.b = v11_1;
                                        v6.a = v3_4;
                                        v6.f = 5;
                                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.V0(10000, v6) != v2_2) {
                                            v11_1.element = 1;
                                            if (v3_4 == null) {
                                                v1_11 = v3_4;
                                                v3_1 = v11_1;
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有限制，闲置10秒");
                                                v7_3 = kotlin.Unit.INSTANCE;
                                            } else {
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v15, v15, 2, v14_0);
                                                v6.b = v11_1;
                                                v6.a = v3_4;
                                                v6.f = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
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
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_12 = v6.a;
                v11_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                v3_12 = v6.a;
                v11_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_12 = v6.a;
                v11_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_4 = v6.a;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15 = 0;
                v14_0 = 0;
                break;
            case 5:
                v3_4 = v6.a;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15 = 0;
                v14_0 = 0;
                break;
            case 6:
                v3_4 = v6.a;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15 = 0;
                v14_0 = 0;
                break;
            case 7:
                Object v3_10 = v6.a;
                v4_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.c);
                int v5_10 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v11_2 = v3_10;
                v3_1 = v5_10;
                v15 = 0;
                v14_0 = 0;
                break;
            case 8:
                v3_8 = v6.a;
                v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.c);
                v5_6 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15 = 0;
                v14_0 = 0;
                break;
            case 9:
                v3_8 = v6.a;
                v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage) v6.c);
                v5_6 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15 = 0;
                v14_0 = 0;
                break;
            case 10:
                v2_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_3.element);
    }

    public final boolean z0()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.g;
    }
}
