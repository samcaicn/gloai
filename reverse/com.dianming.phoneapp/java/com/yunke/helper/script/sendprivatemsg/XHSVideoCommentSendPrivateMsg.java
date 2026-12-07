package com.yunke.helper.script.sendprivatemsg;
public final class XHSVideoCommentSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg a;
    private static String b;
    private static java.util.List c;
    private static boolean d;
    private static int e;
    private static int f;
    public static final int g;

    static XHSVideoCommentSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.b = "";
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.g = 8;
        return;
    }

    private XHSVideoCommentSendPrivateMsg()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.D0(p1, p2, p3);
    }

    private final Object A0(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$w)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$w(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$w) p11);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$w) p11).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$w) p11).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$w v4 = v0_3;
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
                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(1000, v4) == v0_1) {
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

    public static final synthetic Object B(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.F0(p1, p2);
    }

    private final Object B0(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object C(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G0(p1);
    }

    private final void C0(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p5)
    {
        if (!android.text.TextUtils.isEmpty(p5.getTaskKey())) {
            int v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            if (com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao$DefaultImpls.selectPrivateSendMessageInteractionByTaskKeyOne$default(com.yunke.repository.db.AppDB.Companion.get(v1_2).getXhsVideoCommentAggregateChatDao(), 0, p5.getTaskKey(), 1, 0) == null) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsgKt.postLogNetType$default(p5, 0, 2, 0);
            }
        }
        return;
    }

    public static final synthetic Object D(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.H0(p1, p2, p3);
    }

    private final Object D0(com.yunke.repository.db.table.AppInstanceModel p31, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p32, kotlin.coroutines.Continuation p33)
    {
        int v1_9;
        Object v2_0;
        if (!(p33 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$x)) {
            v2_0 = this;
            v1_9 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$x(this, p33);
        } else {
            v1_9 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$x) p33);
            Object v2_33 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$x) p33).n;
            if ((v2_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$x) p33).n = (v2_33 - -2147483648);
                v2_0 = this;
            }
        }
        int v12_12;
        int v33_1;
        int v15_11;
        String v4_1;
        int v7_0;
        int v12_16;
        String v4_3;
        int v7_1;
        int v7_2;
        int v7_3;
        String v4_5;
        int v13_0;
        int v7_4;
        String v4_6;
        int v13_1;
        int v7_5;
        int v13_2;
        String v4_7;
        int v7_6;
        String v4_8;
        String v11_0;
        int v7_7;
        String v11_1;
        int v7_8;
        String v11_2;
        String v4_10;
        int v7_9;
        String v4_11;
        String v4_15;
        int v13_12;
        String v11_9;
        Object v0_84;
        int v13_14;
        int v13_16;
        long v20_0;
        String v11_15;
        String v4_24;
        int v1_1;
        String v11_17;
        Object v2_5;
        String v11_19;
        Object v2_8;
        int v1_6;
        String v11_23;
        String v9_1;
        Object v0_6;
        Object v2_14;
        String v9_2;
        String v9_3;
        int v1_12;
        String v9_7;
        Object v2_19;
        Object v0_5;
        int v1_17;
        long v19;
        Object v14_0;
        Object v0_41;
        String v9_12;
        Object v2_24;
        Object v14_4;
        String v9_14;
        Object v14_6;
        String v9_18;
        Object v5_1;
        String v10_2;
        Object v2_31;
        Object v2_32;
        String v10_4;
        Object v5_4;
        Object v0_45;
        String v9_23;
        Object v5_6;
        Object v0_53;
        String v10_8;
        int v31_2;
        String v10_9;
        int v12_0;
        String v10_11;
        int v12_1;
        int v15_0;
        String v10_13;
        int v15_4;
        int v12_8;
        int v15_7;
        long v6_1;
        long v6_2;
        int v12_10;
        Object v0_16 = v1_9.l;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v5_3 = "---y==";
        long v6_3 = "点击列表坐标---index---x==";
        switch (v1_9.n) {
            case 0:
                v31_2 = 20;
                v33_1 = 0;
                kotlin.ResultKt.throwOnFailure(v0_16);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
                v0_45 = p32;
                v7_6 = v2_0;
                v1_9.a = v7_6;
                v1_9.b = v0_45;
                v1_9.n = 1;
                String v4_30 = v7_6.T(v1_9);
                if (v4_30 != v3_0) {
                    v4_24 = v0_45;
                    v0_16 = v4_30;
                    if (!((Boolean) v0_16).booleanValue()) {
                        v1_9.a = v7_6;
                        v1_9.b = v4_24;
                        v1_9.n = 2;
                        if (v7_6.T0(1000, v1_9) != v3_0) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                            v1_9.a = v7_6;
                            v1_9.b = v4_24;
                            v1_9.n = 3;
                            v0_16 = v7_6.Y(v1_9);
                            if (v0_16 != v3_0) {
                                Object v0_63 = ((com.yunke.rpa.uni.UiObject) v0_16);
                                if (v0_63 != null) {
                                    String v9_26 = v0_63.p();
                                    String v10_20 = com.yunke.helper.script.Script.a.n();
                                    String v11_29 = new StringBuilder();
                                    v11_29.append("进入消息列表---");
                                    v11_29.append(v9_26);
                                    com.yunke.util.j.a(v10_20, v11_29.toString());
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进行互动");
                                    v10_2 = v9_26;
                                    v9_3 = v7_6;
                                    v7_1 = v4_24;
                                    v4_7 = v1_9;
                                    v1_12 = v0_63;
                                    v0_41 = v33_1;
                                    if (v0_41 >= v10_2) {
                                        v0_5 = v31_2;
                                        v20_0 = v6_3;
                                        int v17 = 1;
                                        v6_2 = v5_3;
                                        v1_9 = v4_7;
                                        v4_6 = v7_1;
                                        v1_9.a = v9_3;
                                        v1_9.b = v4_6;
                                        v1_9.c = 0;
                                        v1_9.d = 0;
                                        v1_9.e = 0;
                                        v1_9.f = 0;
                                        v1_9.g = 0;
                                        v1_9.n = 29;
                                        v2_24 = v9_3.T(v1_9);
                                        if (v2_24 != v3_0) {
                                            v7_6 = v9_3;
                                            if (!((Boolean) v2_24).booleanValue()) {
                                                v5_4 = 0;
                                                v1_9.a = v7_6;
                                                v1_9.b = v4_6;
                                                v1_9.n = 30;
                                                if (v7_6.T0(1000, v1_9) != v3_0) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "回复中");
                                                    v31_2 = v0_5;
                                                    v0_45 = v4_6;
                                                    v33_1 = v5_4;
                                                    v5_3 = v6_2;
                                                    v6_3 = v20_0;
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        v4_7.a = v9_3;
                                        v4_7.b = v7_1;
                                        v4_7.c = v1_12;
                                        v4_7.d = 0;
                                        v4_7.e = 0;
                                        v4_7.f = 0;
                                        v4_7.g = 0;
                                        v4_7.h = v10_2;
                                        v4_7.i = v0_41;
                                        v4_7.n = 4;
                                        String v11_34 = v9_3.T(v4_7);
                                        if (v11_34 != v3_0) {
                                            v15_11 = v1_12;
                                            v12_1 = v4_7;
                                            v1_17 = v9_3;
                                            v4_5 = v0_41;
                                            v9_23 = v7_1;
                                            v7_0 = v10_2;
                                            v0_16 = v11_34;
                                            if (!((Boolean) v0_16).booleanValue()) {
                                                String v10_6;
                                                Object v0_66 = v15_11.o(v4_5);
                                                if (v0_66 != null) {
                                                    if (v0_66.isVisibleToUser()) {
                                                        String v11_35 = com.yunke.rpa.api.By.a;
                                                        String v10_25 = v0_66.N(v11_35.q("android.widget.TextView").n0("查看历史消息").w0(1));
                                                        if (v10_25 == null) {
                                                            v10_6 = v9_23;
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表继续");
                                                            String v9_30 = v0_66.I(v11_35.q("android.widget.TextView"));
                                                            if ((v9_30 != null) && ((!v9_30.isEmpty()) && (v9_30.size() >= 3))) {
                                                                String v11_39 = new java.util.ArrayList();
                                                                String v9_31 = v9_30.iterator();
                                                                while (v9_31.hasNext()) {
                                                                    int v13_6 = ((com.yunke.rpa.uni.UiObject) v9_31.next()).Q0();
                                                                    if (!android.text.TextUtils.isEmpty(v13_6)) {
                                                                        v11_39.add(v13_6);
                                                                    }
                                                                }
                                                                if ((!v11_39.isEmpty()) && (v11_39.size() >= 3)) {
                                                                    String v9_36 = ((String) v11_39.get(v33_1));
                                                                    Object v14_11 = v11_39.size();
                                                                    int v13_25 = 0;
                                                                    while (v13_25 < v14_11) {
                                                                        Object v2_35 = ((String) v11_39.get(v13_25));
                                                                        int v18_1 = v13_25;
                                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_35, "评论了你的笔记")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_35, "回复了你的评论"))) {
                                                                            v13_25 = (v18_1 + 1);
                                                                        } else {
                                                                            int v13_26 = v18_1;
                                                                        }
                                                                        if (v13_26 == -1) {
                                                                            v0_5 = v31_2;
                                                                            v20_0 = v6_3;
                                                                            v6_2 = v5_3;
                                                                            if (v4_5 == (v7_0 - 1)) {
                                                                                v12_1.a = v1_17;
                                                                                v12_1.b = v10_6;
                                                                                v12_1.c = 0;
                                                                                v12_1.n = 12;
                                                                                v2_32 = v1_17.K0(v15_11, v12_1);
                                                                                if (v2_32 != v3_0) {
                                                                                    v7_2 = v1_17;
                                                                                    v4_6 = v10_6;
                                                                                    v1_9 = v12_1;
                                                                                    if (((Boolean) v2_32).booleanValue()) {
                                                                                        v9_3 = v7_2;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            Object v2_42 = (v13_26 + 1);
                                                                            Object v14_12 = v11_39.size();
                                                                            v19 = v5_3;
                                                                            int v13_30 = v2_42;
                                                                            while (v13_30 < v14_12) {
                                                                                int v13_31 = ((String) v11_39.get(v13_30));
                                                                                if (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a.s(v13_31)) {
                                                                                    v13_30++;
                                                                                }
                                                                                if (v2_42 < v11_39.size()) {
                                                                                    v13_31 = ((String) v11_39.get(v2_42));
                                                                                }
                                                                                Object v2_45;
                                                                                Object v2_44 = (v13_26 + 2);
                                                                                if (v2_44 >= v11_39.size()) {
                                                                                    v2_45 = "";
                                                                                } else {
                                                                                    v2_45 = ((String) v11_39.get(v2_44));
                                                                                }
                                                                                if (v2_45.length() > 0) {
                                                                                    v2_45 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\[视频\\]").replace(new kotlin.text.Regex("\\[表情\\]").replace(new kotlin.text.Regex("\\[图片\\]").replace(v2_45, ""), ""), "")).toString();
                                                                                }
                                                                                if (!android.text.TextUtils.isEmpty(v2_45)) {
                                                                                    v12_1.a = v1_17;
                                                                                    v12_1.b = v10_6;
                                                                                    v12_1.c = v15_11;
                                                                                    v12_1.d = v0_66;
                                                                                    v12_1.e = v9_36;
                                                                                    v12_1.f = v13_31;
                                                                                    v12_1.g = v2_45;
                                                                                    v12_1.h = v7_0;
                                                                                    v12_1.i = v4_5;
                                                                                    v12_1.n = 14;
                                                                                    Object v5_10 = v1_17.T(v12_1);
                                                                                    if (v5_10 != v3_0) {
                                                                                        v11_23 = v9_36;
                                                                                        v14_0 = v10_6;
                                                                                        v10_13 = v13_31;
                                                                                        v13_2 = v15_11;
                                                                                        v9_18 = v2_45;
                                                                                        v2_31 = v4_5;
                                                                                        v4_15 = v1_17;
                                                                                        v1_9 = v12_1;
                                                                                        v12_16 = v0_66;
                                                                                        v0_16 = v5_10;
                                                                                        if (!((Boolean) v0_16).booleanValue()) {
                                                                                            Object v0_71 = kotlin.jvm.internal.Intrinsics.areEqual(v11_23, v14_0.getThirdFriendNickName());
                                                                                            Object v5_12 = kotlin.jvm.internal.Intrinsics.areEqual(v9_18, v14_0.getComment());
                                                                                            int v32_2 = com.yunke.helper.script.Script.a;
                                                                                            int v15_14 = v32_2.n();
                                                                                            int v18_3 = v11_23;
                                                                                            String v11_49 = new StringBuilder();
                                                                                            v20_0 = v6_3;
                                                                                            v11_49.append("匹配检查: 用户名匹配=");
                                                                                            v11_49.append(v0_71);
                                                                                            v11_49.append(", 内容匹配=");
                                                                                            v11_49.append(v5_12);
                                                                                            com.yunke.util.j.a(v15_14, v11_49.toString());
                                                                                            if ((v0_71 == null) || (v5_12 == null)) {
                                                                                                v0_5 = v31_2;
                                                                                                v6_2 = v19;
                                                                                                Object v5_13 = v32_2.n();
                                                                                                String v9_38 = v14_0.getThirdFriendNickName();
                                                                                                String v10_27 = new StringBuilder();
                                                                                                v10_27.append("发送内容不一致");
                                                                                                v10_27.append(v9_38);
                                                                                                v10_27.append("---name");
                                                                                                v10_27.append(v18_3);
                                                                                                com.yunke.util.j.a(v5_13, v10_27.toString());
                                                                                                v9_3 = v4_15;
                                                                                                v4_5 = v2_31;
                                                                                                if (v4_5 != (v7_0 - 1)) {
                                                                                                    v12_1 = v1_9;
                                                                                                    v10_2 = v7_0;
                                                                                                    v1_12 = v13_2;
                                                                                                    v7_1 = v14_0;
                                                                                                    v31_2 = v0_5;
                                                                                                    v0_41 = (v4_5 + 1);
                                                                                                    v5_3 = v6_2;
                                                                                                    v4_7 = v12_1;
                                                                                                    v6_3 = v20_0;
                                                                                                    v33_1 = 0;
                                                                                                } else {
                                                                                                    v1_9.a = v9_3;
                                                                                                    v1_9.b = v14_0;
                                                                                                    v1_9.c = 0;
                                                                                                    v1_9.d = 0;
                                                                                                    v1_9.e = 0;
                                                                                                    v1_9.f = 0;
                                                                                                    v1_9.g = 0;
                                                                                                    v1_9.n = 28;
                                                                                                    v2_8 = v9_3.K0(v13_2, v1_9);
                                                                                                    if (v2_8 != v3_0) {
                                                                                                        v7_2 = v9_3;
                                                                                                        v4_6 = v14_0;
                                                                                                        if (((Boolean) v2_8).booleanValue()) {
                                                                                                        } else {
                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                if (android.text.TextUtils.isEmpty(v14_0.getVideoName())) {
                                                                                                    v1_9.a = v4_15;
                                                                                                    v11_0 = 0;
                                                                                                    v1_9.b = 0;
                                                                                                    v1_9.c = 0;
                                                                                                    v1_9.d = 0;
                                                                                                    v1_9.e = 0;
                                                                                                    v1_9.f = 0;
                                                                                                    v1_9.g = 0;
                                                                                                    v1_9.n = 24;
                                                                                                    if (v4_15.c1(v12_16, v14_0, v1_9) != v3_0) {
                                                                                                        v1_9.a = v11_0;
                                                                                                        v1_9.n = 25;
                                                                                                        if (v4_15.w0(v1_9) != v3_0) {
                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                        } else {
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                                    v1_9.a = v4_15;
                                                                                                    v1_9.b = v14_0;
                                                                                                    v1_9.c = v13_2;
                                                                                                    v1_9.d = v12_16;
                                                                                                    v1_9.e = v10_13;
                                                                                                    v1_9.f = v9_18;
                                                                                                    v1_9.g = 0;
                                                                                                    v1_9.h = v7_0;
                                                                                                    v1_9.i = v2_31;
                                                                                                    v1_9.n = 15;
                                                                                                    if (v4_15.T0(1000, v1_9) != v3_0) {
                                                                                                        v0_53 = v12_16;
                                                                                                        v15_7 = v13_2;
                                                                                                        v13_16 = v14_0;
                                                                                                        v14_4 = v4_15;
                                                                                                        v12_8 = v9_18;
                                                                                                        v9_12 = v2_31;
                                                                                                        v11_15 = v7_0;
                                                                                                        if (android.text.TextUtils.isEmpty(v10_13)) {
                                                                                                            Object v2_52 = v1_9;
                                                                                                            v6_2 = v19;
                                                                                                            v5_6 = v20_0;
                                                                                                            int v1_20 = (v0_53.l().right - ((v0_53.l().right - v0_53.l().left) / 20));
                                                                                                            String v4_39 = (v0_53.l().top + ((v0_53.l().bottom - v0_53.l().top) / 2));
                                                                                                            v2_52.a = v14_4;
                                                                                                            v2_52.b = v13_16;
                                                                                                            v2_52.c = v15_7;
                                                                                                            v2_52.d = v0_53;
                                                                                                            v2_52.e = v12_8;
                                                                                                            v2_52.f = 0;
                                                                                                            v2_52.h = v11_15;
                                                                                                            v2_52.i = v9_12;
                                                                                                            v2_52.j = v1_20;
                                                                                                            v2_52.k = v4_39;
                                                                                                            v2_52.n = 18;
                                                                                                            int v22_1 = v1_20;
                                                                                                            int v26_1 = v2_52;
                                                                                                            int v23_1 = v4_39;
                                                                                                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v22_1, v23_1, 0, 0, v26_1, 8, 0) != v3_0) {
                                                                                                                v10_8 = v13_16;
                                                                                                                v7_7 = v22_1;
                                                                                                                v4_8 = v23_1;
                                                                                                                v1_9 = v26_1;
                                                                                                                v13_0 = v0_53;
                                                                                                                Object v0_83 = com.yunke.helper.script.Script.a.n();
                                                                                                                Object v2_54 = new StringBuilder();
                                                                                                                v2_54.append(v5_6);
                                                                                                                v2_54.append(v7_7);
                                                                                                                v2_54.append(v6_2);
                                                                                                                v2_54.append(v4_8);
                                                                                                                com.yunke.util.j.a(v0_83, v2_54.toString());
                                                                                                                v4_1 = v9_12;
                                                                                                                v7_0 = v11_15;
                                                                                                                v11_17 = v12_8;
                                                                                                                v12_0 = v15_7;
                                                                                                                v15_4 = v14_4;
                                                                                                                v14_6 = v10_8;
                                                                                                                v1_9.a = v15_4;
                                                                                                                v1_9.b = v14_6;
                                                                                                                v1_9.c = v12_0;
                                                                                                                v1_9.d = v13_0;
                                                                                                                v1_9.e = v11_17;
                                                                                                                v1_9.f = 0;
                                                                                                                v1_9.h = v7_0;
                                                                                                                v1_9.i = v4_1;
                                                                                                                v1_9.n = 19;
                                                                                                                if (v15_4.T0(1000, v1_9) != v3_0) {
                                                                                                                    v9_1 = v11_17;
                                                                                                                    v11_1 = v13_0;
                                                                                                                    v13_1 = v14_6;
                                                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                    v1_9.a = v15_4;
                                                                                                                    v1_9.b = v13_1;
                                                                                                                    v1_9.c = v12_0;
                                                                                                                    v1_9.d = v11_1;
                                                                                                                    v1_9.e = v9_1;
                                                                                                                    v1_9.h = v7_0;
                                                                                                                    v1_9.i = v4_1;
                                                                                                                    v0_5 = v31_2;
                                                                                                                    v1_9.n = v0_5;
                                                                                                                    v20_0 = v5_6;
                                                                                                                    if (v15_4.T0(1000, v1_9) != v3_0) {
                                                                                                                        v4_5 = v4_1;
                                                                                                                        int v25_0 = v9_1;
                                                                                                                        int v22_0 = v13_1.getVideoName();
                                                                                                                        int v23_0 = v13_1.getThirdUserNickName();
                                                                                                                        Boolean v24_0 = v13_1.getComment();
                                                                                                                        int v26_0 = v13_1.getThirdFriendNickName();
                                                                                                                        v1_9.a = v15_4;
                                                                                                                        v1_9.b = v13_1;
                                                                                                                        v1_9.c = v12_0;
                                                                                                                        v1_9.d = v11_1;
                                                                                                                        v1_9.e = 0;
                                                                                                                        v1_9.h = v7_0;
                                                                                                                        v1_9.i = v4_5;
                                                                                                                        v1_9.n = 21;
                                                                                                                        int v27_0 = v1_9;
                                                                                                                        com.yunke.rpa.api.By v21_0 = v15_4;
                                                                                                                        v1_1 = v21_0.Y0(v22_0, v23_0, v24_0, v25_0, v26_0, v27_0);
                                                                                                                        if (v1_1 != v3_0) {
                                                                                                                            v9_2 = v11_1;
                                                                                                                            v5_1 = v13_1;
                                                                                                                            v11_2 = v21_0;
                                                                                                                            v2_5 = v27_0;
                                                                                                                            v13_2 = v12_0;
                                                                                                                            if (!((Boolean) v1_1).booleanValue()) {
                                                                                                                                v2_5.a = v11_2;
                                                                                                                                v2_5.b = v5_1;
                                                                                                                                v2_5.c = v13_2;
                                                                                                                                v2_5.d = 0;
                                                                                                                                v2_5.h = v7_0;
                                                                                                                                v2_5.i = v4_5;
                                                                                                                                v2_5.n = 26;
                                                                                                                                v1_6 = v11_2.T(v2_5);
                                                                                                                                if (v1_6 != v3_0) {
                                                                                                                                    v15_0 = v5_1;
                                                                                                                                    v9_3 = v11_2;
                                                                                                                                    if (!((Boolean) v1_6).booleanValue()) {
                                                                                                                                        v2_5.a = v9_3;
                                                                                                                                        v2_5.b = v15_0;
                                                                                                                                        v2_5.c = v13_2;
                                                                                                                                        v2_5.h = v7_0;
                                                                                                                                        v2_5.i = v4_5;
                                                                                                                                        v2_5.n = 27;
                                                                                                                                        if (v9_3.w0(v2_5) != v3_0) {
                                                                                                                                            v1_9 = v2_5;
                                                                                                                                            v14_0 = v15_0;
                                                                                                                                        } else {
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v2_5.a = v11_2;
                                                                                                                                v2_5.b = v5_1;
                                                                                                                                v2_5.c = v9_2;
                                                                                                                                v0_6 = 0;
                                                                                                                                v2_5.d = 0;
                                                                                                                                v2_5.n = 22;
                                                                                                                                if (v11_2.w0(v2_5) != v3_0) {
                                                                                                                                    v1_9 = v2_5;
                                                                                                                                    v4_3 = v9_2;
                                                                                                                                    v6_1 = v11_2;
                                                                                                                                    v1_9.a = v0_6;
                                                                                                                                    v1_9.b = v0_6;
                                                                                                                                    v1_9.c = v0_6;
                                                                                                                                    v1_9.n = 23;
                                                                                                                                    if (v6_1.c1(v4_3, v5_1, v1_9) != v3_0) {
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
                                                                                                            com.yunke.rpa.api.By v21_2 = v0_53.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").o0(v10_13).w0(1));
                                                                                                            if (v21_2 == null) {
                                                                                                                v14_6 = v13_16;
                                                                                                                v13_12 = v15_7;
                                                                                                                v15_4 = v14_4;
                                                                                                                v10_9 = v11_15;
                                                                                                                v11_17 = v12_8;
                                                                                                                v12_10 = v0_53;
                                                                                                                v0_84 = 0;
                                                                                                                if (v0_84 != null) {
                                                                                                                    v6_2 = v19;
                                                                                                                    v5_6 = v20_0;
                                                                                                                    v13_0 = v12_10;
                                                                                                                    v12_0 = v13_12;
                                                                                                                    v4_1 = v9_12;
                                                                                                                    v7_0 = v10_9;
                                                                                                                } else {
                                                                                                                    Object v0_87 = (v12_10.l().right - ((v12_10.l().right - v12_10.l().left) / 20));
                                                                                                                    Object v2_71 = (v12_10.l().top + ((v12_10.l().bottom - v12_10.l().top) / 2));
                                                                                                                    v1_9.a = v15_4;
                                                                                                                    v1_9.b = v14_6;
                                                                                                                    v1_9.c = v13_12;
                                                                                                                    v1_9.d = v12_10;
                                                                                                                    v1_9.e = v11_17;
                                                                                                                    v1_9.f = 0;
                                                                                                                    v1_9.h = v10_9;
                                                                                                                    v1_9.i = v9_12;
                                                                                                                    v1_9.j = v0_87;
                                                                                                                    v1_9.k = v2_71;
                                                                                                                    v1_9.n = 17;
                                                                                                                    int v22_3 = v0_87;
                                                                                                                    int v26_4 = v1_9;
                                                                                                                    int v23_3 = v2_71;
                                                                                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v22_3, v23_3, 0, 0, v26_4, 8, 0) != v3_0) {
                                                                                                                        v7_8 = v22_3;
                                                                                                                        v4_10 = v23_3;
                                                                                                                        v1_9 = v26_4;
                                                                                                                        Object v0_90 = com.yunke.helper.script.Script.a.n();
                                                                                                                        Object v2_73 = new StringBuilder();
                                                                                                                        v5_6 = v20_0;
                                                                                                                        v2_73.append(v5_6);
                                                                                                                        v2_73.append(v7_8);
                                                                                                                        v6_2 = v19;
                                                                                                                        v2_73.append(v6_2);
                                                                                                                        v2_73.append(v4_10);
                                                                                                                        com.yunke.util.j.a(v0_90, v2_73.toString());
                                                                                                                        v13_0 = v12_10;
                                                                                                                        v12_0 = v13_12;
                                                                                                                        v4_1 = v9_12;
                                                                                                                        v7_0 = v10_9;
                                                                                                                    } else {
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                v1_9.a = v14_4;
                                                                                                                v1_9.b = v13_16;
                                                                                                                v1_9.c = v15_7;
                                                                                                                v1_9.d = v0_53;
                                                                                                                v1_9.e = v12_8;
                                                                                                                v1_9.f = 0;
                                                                                                                v1_9.h = v11_15;
                                                                                                                v1_9.i = v9_12;
                                                                                                                v1_9.n = 16;
                                                                                                                Boolean v24_3 = v1_9;
                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v21_2, 0, 0, v24_3, 2, 0) != v3_0) {
                                                                                                                    v10_11 = v0_53;
                                                                                                                    v1_9 = v24_3;
                                                                                                                    v4_11 = v9_12;
                                                                                                                    v7_9 = v11_15;
                                                                                                                    v9_14 = v12_8;
                                                                                                                    v12_12 = v13_16;
                                                                                                                    v13_14 = v14_4;
                                                                                                                    v11_19 = v15_7;
                                                                                                                    v0_84 = kotlin.Unit.INSTANCE;
                                                                                                                    v14_6 = v12_12;
                                                                                                                    v15_4 = v13_14;
                                                                                                                    v12_10 = v10_11;
                                                                                                                    v13_12 = v11_19;
                                                                                                                    v10_9 = v7_9;
                                                                                                                    v11_17 = v9_14;
                                                                                                                    v9_12 = v4_11;
                                                                                                                } else {
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    if (v4_5 != (v7_0 - 1)) {
                                                                                        v0_5 = v31_2;
                                                                                        v20_0 = v6_3;
                                                                                        v6_2 = v19;
                                                                                    } else {
                                                                                        v12_1.a = v1_17;
                                                                                        v12_1.b = v10_6;
                                                                                        v12_1.c = 0;
                                                                                        v12_1.n = 13;
                                                                                        v0_16 = v1_17.K0(v15_11, v12_1);
                                                                                        if (v0_16 != v3_0) {
                                                                                            v7_3 = v1_17;
                                                                                            v4_6 = v10_6;
                                                                                            v1_9 = v12_1;
                                                                                            if (((Boolean) v0_16).booleanValue()) {
                                                                                                v0_5 = v31_2;
                                                                                                v20_0 = v6_3;
                                                                                                v9_3 = v7_3;
                                                                                                v6_2 = v19;
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            v13_31 = "";
                                                                        }
                                                                    }
                                                                    v13_26 = -1;
                                                                } else {
                                                                    v0_5 = v31_2;
                                                                    v20_0 = v6_3;
                                                                    v6_2 = v5_3;
                                                                    if (v4_5 == (v7_0 - 1)) {
                                                                        v12_1.a = v1_17;
                                                                        v12_1.b = v10_6;
                                                                        v12_1.c = 0;
                                                                        v12_1.n = 11;
                                                                        v2_14 = v1_17.K0(v15_11, v12_1);
                                                                        if (v2_14 != v3_0) {
                                                                            v7_2 = v1_17;
                                                                            v4_6 = v10_6;
                                                                            v1_9 = v12_1;
                                                                            if (((Boolean) v2_14).booleanValue()) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v0_5 = v31_2;
                                                                v20_0 = v6_3;
                                                                v6_2 = v5_3;
                                                                if (v4_5 == (v7_0 - 1)) {
                                                                    v12_1.a = v1_17;
                                                                    v12_1.b = v10_6;
                                                                    v12_1.c = 0;
                                                                    v12_1.n = 10;
                                                                    v2_19 = v1_17.K0(v15_11, v12_1);
                                                                    if (v2_19 != v3_0) {
                                                                        v7_4 = v1_17;
                                                                        v4_6 = v10_6;
                                                                        v1_9 = v12_1;
                                                                        if (((Boolean) v2_19).booleanValue()) {
                                                                            v9_3 = v7_4;
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            v12_1.a = v1_17;
                                                            v12_1.b = v9_23;
                                                            v12_1.c = v15_11;
                                                            v12_1.h = v7_0;
                                                            v12_1.i = v4_5;
                                                            v12_1.n = 7;
                                                            if (com.yunke.rpa.uni.UiObject.B(v10_25, 0, 0, v12_1, 2, 0) != v3_0) {
                                                                v10_4 = v9_23;
                                                                v11_9 = v1_17;
                                                                v1_9 = v12_1;
                                                                v9_7 = v15_11;
                                                                v1_9.a = v11_9;
                                                                v1_9.b = v10_4;
                                                                v1_9.c = v9_7;
                                                                v1_9.h = v7_0;
                                                                v1_9.i = v4_5;
                                                                v1_9.n = 8;
                                                                if (v11_9.T0(1500, v1_9) != v3_0) {
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表点击查看历史消息");
                                                                    if (v4_5 != (v7_0 - 1)) {
                                                                        v10_2 = v7_0;
                                                                        v7_1 = v10_4;
                                                                        v0_5 = v31_2;
                                                                        v12_1 = v1_9;
                                                                        v20_0 = v6_3;
                                                                        v1_12 = v9_7;
                                                                        v9_3 = v11_9;
                                                                        v17 = 1;
                                                                        v6_2 = v5_3;
                                                                    } else {
                                                                        v1_9.a = v11_9;
                                                                        v1_9.b = v10_4;
                                                                        v1_9.c = 0;
                                                                        v1_9.n = 9;
                                                                        v0_16 = v11_9.K0(v9_7, v1_9);
                                                                        if (v0_16 != v3_0) {
                                                                            v4_6 = v10_4;
                                                                            v7_5 = v11_9;
                                                                            if (((Boolean) v0_16).booleanValue()) {
                                                                                v0_5 = v31_2;
                                                                                v20_0 = v6_3;
                                                                                v9_3 = v7_5;
                                                                                v17 = 1;
                                                                                v6_2 = v5_3;
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                        if (v4_5 != (v7_0 - 1)) {
                                                            v0_5 = v31_2;
                                                            v20_0 = v6_3;
                                                            v10_6 = v9_23;
                                                            v17 = 1;
                                                            v6_2 = v5_3;
                                                        } else {
                                                            v12_1.a = v1_17;
                                                            v12_1.b = v9_23;
                                                            v12_1.c = 0;
                                                            v12_1.n = 6;
                                                            v0_16 = v1_17.K0(v15_11, v12_1);
                                                            if (v0_16 != v3_0) {
                                                                v7_5 = v1_17;
                                                                v4_6 = v9_23;
                                                                v1_9 = v12_1;
                                                                if (((Boolean) v0_16).booleanValue()) {
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (v4_5 != (v7_0 - 1)) {
                                                    } else {
                                                        v12_1.a = v1_17;
                                                        v12_1.b = v9_23;
                                                        v12_1.c = 0;
                                                        v12_1.n = 5;
                                                        v0_16 = v1_17.K0(v15_11, v12_1);
                                                        if (v0_16 != v3_0) {
                                                            v7_5 = v1_17;
                                                            v4_6 = v9_23;
                                                            v1_9 = v12_1;
                                                            if (((Boolean) v0_16).booleanValue()) {
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                }
                                                v10_2 = v7_0;
                                                v7_1 = v10_6;
                                                v9_3 = v1_17;
                                                v1_12 = v15_11;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v33_1);
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v33_1);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v33_1);
                    }
                } else {
                }
            case 1:
                v31_2 = 20;
                v33_1 = 0;
                v4_24 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 2:
                v31_2 = 20;
                v33_1 = 0;
                v4_24 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 3:
                v31_2 = 20;
                v33_1 = 0;
                v4_24 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 4:
                v31_2 = 20;
                v33_1 = 0;
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                String v9_22 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                String v10_18 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                String v11_27 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v12_1 = v1_9;
                v15_11 = v9_22;
                v9_23 = v10_18;
                v1_17 = v11_27;
                break;
            case 5:
                v31_2 = 20;
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_5 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 6:
                v31_2 = 20;
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_5 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 7:
                v31_2 = 20;
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                v9_7 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v10_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v11_9 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 8:
                v31_2 = 20;
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                v9_7 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v10_4 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v11_9 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 9:
                v31_2 = 20;
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_5 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                break;
            case 10:
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_19 = v0_16;
                v20_0 = "点击列表坐标---index---x==";
                v0_5 = 20;
                v6_2 = "---y==";
                break;
            case 11:
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_14 = v0_16;
                v20_0 = "点击列表坐标---index---x==";
                v0_5 = 20;
                v6_2 = "---y==";
                break;
            case 12:
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_32 = v0_16;
                v20_0 = "点击列表坐标---index---x==";
                v0_5 = 20;
                v6_2 = "---y==";
                break;
            case 13:
                v31_2 = 20;
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v19 = "---y==";
                break;
            case 14:
                v31_2 = 20;
                String v4_14 = v1_9.i;
                v7_0 = v1_9.h;
                v9_18 = ((String) v1_9.g);
                v10_13 = ((String) v1_9.f);
                v11_23 = ((String) v1_9.e);
                v12_16 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v14_0 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                int v15_10 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_31 = v4_14;
                v19 = "---y==";
                v4_15 = v15_10;
                break;
            case 15:
                v31_2 = 20;
                String v4_12 = v1_9.i;
                v7_0 = v1_9.h;
                String v9_16 = ((String) v1_9.f);
                v10_13 = ((String) v1_9.e);
                String v11_21 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                int v12_14 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v13_16 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v14_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v19 = "---y==";
                v20_0 = "点击列表坐标---index---x==";
                v0_53 = v11_21;
                v15_7 = v12_14;
                v12_8 = v9_16;
                v9_12 = v4_12;
                break;
            case 16:
                v31_2 = 20;
                v4_11 = v1_9.i;
                v7_9 = v1_9.h;
                v9_14 = ((String) v1_9.e);
                v10_11 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v11_19 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v12_12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v13_14 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v19 = "---y==";
                v20_0 = "点击列表坐标---index---x==";
                break;
            case 17:
                v31_2 = 20;
                v4_10 = v1_9.k;
                v7_8 = v1_9.j;
                v9_12 = v1_9.i;
                v10_9 = v1_9.h;
                v11_17 = ((String) v1_9.e);
                v12_10 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v13_12 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v14_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v15_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v19 = "---y==";
                v20_0 = "点击列表坐标---index---x==";
                break;
            case 18:
                v31_2 = 20;
                v4_8 = v1_9.k;
                v7_7 = v1_9.j;
                v9_12 = v1_9.i;
                v11_15 = v1_9.h;
                v12_8 = ((String) v1_9.e);
                v13_0 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v15_7 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v10_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v14_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v6_2 = "---y==";
                v5_6 = "点击列表坐标---index---x==";
                break;
            case 19:
                v31_2 = 20;
                v4_1 = v1_9.i;
                v7_0 = v1_9.h;
                v9_1 = ((String) v1_9.e);
                v11_1 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v12_0 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v13_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v15_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v6_2 = "---y==";
                v5_6 = "点击列表坐标---index---x==";
                break;
            case 20:
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                v9_1 = ((String) v1_9.e);
                v11_1 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v12_0 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v13_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v15_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v0_5 = 20;
                v20_0 = "点击列表坐标---index---x==";
                v6_2 = "---y==";
                break;
            case 21:
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                v9_2 = ((com.yunke.rpa.uni.UiObject) v1_9.d);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                int v15_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v11_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_5 = v1_9;
                v20_0 = "点击列表坐标---index---x==";
                v1_1 = v0_16;
                v6_2 = "---y==";
                v5_1 = v15_2;
                v0_5 = 20;
                break;
            case 22:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v5_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v6_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v0_6 = 0;
                break;
            case 23:
                kotlin.ResultKt.throwOnFailure(v0_16);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 24:
                v4_15 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v11_0 = 0;
                break;
            case 25:
                kotlin.ResultKt.throwOnFailure(v0_16);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 26:
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                String v9_43 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                int v13_36 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                int v15_16 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v13_2 = v9_43;
                v9_3 = v15_16;
                v15_0 = v13_36;
                v2_5 = v1_9;
                v20_0 = "点击列表坐标---index---x==";
                v1_6 = v0_16;
                v6_2 = "---y==";
                v0_5 = 20;
                break;
            case 27:
                v4_5 = v1_9.i;
                v7_0 = v1_9.h;
                v13_2 = ((com.yunke.rpa.uni.UiObject) v1_9.c);
                v15_0 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v9_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v0_5 = 20;
                v20_0 = "点击列表坐标---index---x==";
                v6_2 = "---y==";
                break;
            case 28:
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_8 = v0_16;
                v20_0 = "点击列表坐标---index---x==";
                v0_5 = 20;
                v6_2 = "---y==";
                break;
            case 29:
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v2_24 = v0_16;
                v20_0 = "点击列表坐标---index---x==";
                int v16 = 2;
                v0_5 = 20;
                v6_2 = "---y==";
                break;
            case 30:
                v4_6 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_9.b);
                v7_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_9.a);
                kotlin.ResultKt.throwOnFailure(v0_16);
                v0_5 = 20;
                v20_0 = "点击列表坐标---index---x==";
                String v11 = 0;
                v17 = 1;
                v6_2 = "---y==";
                v5_4 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public static final synthetic Object E(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.J0(p1);
    }

    static synthetic Object E0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.D0(p1, p2, p3);
    }

    public static final synthetic Object F(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K0(p1, p2);
    }

    private final Object F0(String p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object G(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.N0(p1, p2, p3);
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

    public static final synthetic Object H(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.O0(p1, p2, p3);
    }

    private final Object H0(com.yunke.rpa.uni.UiObject p6, Boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$y v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$y)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$y(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$y) p8);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$y) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$y) p8).e = (v1_2 - -2147483648);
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
                if (this.T0(500, v0_2) != v1_1) {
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

    public static final synthetic Object I(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.P0(p1, p2);
    }

    static synthetic Object I0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        return p0.H0(p1, p2, p3);
    }

    public static final synthetic Object J(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.T0(p1, p3);
    }

    private final Object J0(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$z)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$z(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$z) p13);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$z) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$z) p13).f = (v1_2 - -2147483648);
            }
        }
        String v2_0;
        String v6_3;
        Object v7_1;
        String v2_6;
        Object v13_2;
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
                String v6_6 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T(v0_2);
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
                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(2000, v0_2) != v1_1) {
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

    public static final synthetic Object K(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.W0(p1, p2, p3);
    }

    private final Object K0(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public static final synthetic Object L(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, String p2, String p3, String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return p0.Y0(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic Object M(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p3, kotlin.coroutines.Continuation p4)
    {
        return p0.Z0(p1, p2, p3, p4);
    }

    public static final synthetic Object N(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a1(p1);
    }

    private final Object N0(String p26, java.util.List p27, kotlin.coroutines.Continuation p28)
    {
        int v1_1;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0;
        if (!(p28 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c0)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c0(this, p28);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c0) p28);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c0) p28).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c0) p28).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v5_10;
        Object v0_26;
        Boolean v4_4;
        String v6_17;
        Boolean v4_9;
        Object v5_7;
        Object v5_3;
        Object v12_4;
        Object v5_8;
        Boolean v4_6;
        int v10_4;
        Boolean v4_7;
        long v11_3;
        Boolean v4_3;
        String v6_7;
        Object v0_7 = v1_1.e;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v12_1 = 2;
        Object v14_2 = 1;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                Object v0_2 = new java.util.ArrayList();
                v0_2.addAll(p27);
                Boolean v4_2 = com.yunke.helper.script.Script.a.n();
                Object v5_1 = new StringBuilder();
                v5_1.append("发送内容");
                v5_1.append(v0_2);
                com.yunke.util.j.a(v4_2, v5_1.toString());
                v4_3 = v0_2;
                v5_3 = v2_0;
                v1_1.a = v5_3;
                v1_1.b = v4_3;
                v1_1.c = 0;
                v1_1.g = v14_2;
                if (v5_3.T0(500, v1_1) != v3_0) {
                    if (v4_3.size() != 0) {
                        Object v0_6 = ((com.yunke.repository.db.model.MsgContent) v4_3.get(0));
                        v4_3.remove(v0_6);
                        if (!android.text.TextUtils.isEmpty(v0_6.getAnswer())) {
                            String v6_5 = com.yunke.rpa.api.By.a.q("EditText").w0(v14_2);
                            v1_1.a = v5_3;
                            v1_1.b = v4_3;
                            v1_1.c = v0_6;
                            v1_1.g = v12_1;
                            String v6_6 = v6_5.l0(3000, v1_1);
                            if (v6_6 != v3_0) {
                                v4_4 = v0_6;
                                v0_7 = v6_6;
                                v6_7 = v4_3;
                                v10_4 = v5_3;
                                long v11_0;
                                Object v0_8 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                Object v5_5 = com.yunke.helper.script.Script.a.n();
                                if (v0_8 == null) {
                                    v11_0 = 0;
                                } else {
                                    v11_0 = v14_2;
                                }
                                Object v14_1 = new StringBuilder();
                                v14_1.append("checkContacts eitNode =");
                                v14_1.append(v11_0);
                                v14_1.append(" ");
                                com.yunke.util.j.a(v5_5, v14_1.toString());
                                if (v0_8 != null) {
                                    v1_1.a = v10_4;
                                    v1_1.b = v6_7;
                                    v1_1.c = v4_4;
                                    v1_1.d = v0_8;
                                    v1_1.g = 3;
                                    Boolean v17 = v0_8;
                                    int v20_0 = v1_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v17, 0, 0, v20_0, 2, 0) != v3_0) {
                                        v5_7 = v4_4;
                                        v4_6 = v17;
                                        v1_1 = v20_0;
                                        v1_1.a = v10_4;
                                        v1_1.b = v6_7;
                                        v1_1.c = v5_7;
                                        v1_1.d = v4_6;
                                        v1_1.g = 4;
                                        if (v10_4.T0(1000, v1_1) != v3_0) {
                                            v4_6.K0(String.valueOf(v5_7.getAnswer()), 0);
                                            v1_1.a = v10_4;
                                            v1_1.b = v6_7;
                                            v1_1.c = 0;
                                            v1_1.d = 0;
                                            v1_1.g = 5;
                                            v11_3 = 1000;
                                            if (v10_4.T0(1000, v1_1) != v3_0) {
                                                v4_7 = v6_7;
                                                v5_8 = v10_4;
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                v1_1.a = v5_8;
                                                v1_1.b = v4_7;
                                                v1_1.g = 6;
                                                if (v5_8.T0(v11_3, v1_1) != v3_0) {
                                                    Object v0_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).F(2000);
                                                    if ((v0_24 != null) && (!v0_24.isEmpty())) {
                                                        if (v0_24.size() <= 1) {
                                                            v0_26 = ((com.yunke.rpa.uni.UiObject) v0_24.get(0));
                                                        } else {
                                                            Object v0_28;
                                                            String v6_10 = v0_24.iterator();
                                                            if (v6_10.hasNext()) {
                                                                v0_28 = v6_10.next();
                                                                if (v6_10.hasNext()) {
                                                                    int v10_12 = ((com.yunke.rpa.uni.UiObject) v0_28).l().bottom;
                                                                    do {
                                                                        Object v14_3 = v6_10.next();
                                                                        long v11_5 = ((com.yunke.rpa.uni.UiObject) v14_3).l().bottom;
                                                                        if (v10_12 < v11_5) {
                                                                            v10_12 = v11_5;
                                                                            v0_28 = v14_3;
                                                                        }
                                                                    } while(v6_10.hasNext());
                                                                }
                                                            } else {
                                                                v0_28 = 0;
                                                            }
                                                            v0_26 = ((com.yunke.rpa.uni.UiObject) v0_28);
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到多个发送按钮，选择最下面的按钮");
                                                        }
                                                    } else {
                                                        v0_26 = 0;
                                                    }
                                                    if (v0_26 != null) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "checkContacts eitNode 777 ");
                                                        if (v0_26 != null) {
                                                            int v10 = 2000;
                                                            v4_9 = v0_26;
                                                            Object v0_39 = v4_7;
                                                            if (v4_9 != null) {
                                                                v1_1.a = v5_8;
                                                                v1_1.b = v0_39;
                                                                v1_1.c = v4_9;
                                                                v1_1.g = 9;
                                                                Object v12_3 = v5_8.T(v1_1);
                                                                if (v12_3 != v3_0) {
                                                                    v5_10 = v0_39;
                                                                    v0_7 = v12_3;
                                                                    v12_4 = v5_8;
                                                                    if (!((Boolean) v0_7).booleanValue()) {
                                                                        Object v0_42 = com.yunke.helper.script.Script.a;
                                                                        com.yunke.util.j.a(v0_42.n(), "checkContacts eitNode 888 ");
                                                                        if ((!v4_9.isClickable()) || (!v4_9.isEnabled())) {
                                                                            v6_17 = 2;
                                                                            v1_1.a = v12_4;
                                                                            v1_1.b = v5_10;
                                                                            v1_1.c = 0;
                                                                            v1_1.g = 10;
                                                                            int v21_1 = v1_1;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v4_9, 0, 0, v21_1, 2, 0) != v3_0) {
                                                                                v4_3 = v5_10;
                                                                                v5_3 = v12_4;
                                                                                v1_1 = v21_1;
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode clicks=");
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        } else {
                                                                            v6_17 = 2;
                                                                            com.yunke.rpa.uni.UiObject.u(v4_9, 0, 0, 2, 0);
                                                                            com.yunke.util.j.a(v0_42.n(), "sendNode click=");
                                                                            v4_3 = v5_10;
                                                                            v5_3 = v12_4;
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    }
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            } else {
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                Object v0_51 = com.yunke.helper.script.Script.a.n();
                                                                int v1_5 = new StringBuilder();
                                                                v1_5.append("privateLetterSendNode =");
                                                                v1_5.append(0);
                                                                v1_5.append(" ");
                                                                com.yunke.util.j.a(v0_51, v1_5.toString());
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            Object v0_38 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                            v1_1.a = v5_8;
                                                            v1_1.b = v4_7;
                                                            v1_1.g = 8;
                                                            v0_7 = v0_38.l0(2000, v1_1);
                                                            if (v0_7 != v3_0) {
                                                                v0_26 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        }
                                                    } else {
                                                        Object v0_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                        v1_1.a = v5_8;
                                                        v1_1.b = v4_7;
                                                        v1_1.g = 7;
                                                        v0_7 = v0_33.l0(2000, v1_1);
                                                        if (v0_7 != v3_0) {
                                                            v0_26 = ((com.yunke.rpa.uni.UiObject) v0_7);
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
                v4_3 = ((java.util.List) v1_1.b);
                v5_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 2:
                v4_4 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                Object v5_19 = ((java.util.List) v1_1.b);
                String v6_27 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v10_4 = v6_27;
                v6_7 = v5_19;
                break;
            case 3:
                v4_6 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v5_7 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v6_7 = ((java.util.List) v1_1.b);
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
                v4_6 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v5_7 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v6_7 = ((java.util.List) v1_1.b);
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 5:
                v4_7 = ((java.util.List) v1_1.b);
                v5_8 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v11_3 = 1000;
                break;
            case 6:
                v4_7 = ((java.util.List) v1_1.b);
                v5_8 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 7:
                v4_7 = ((java.util.List) v1_1.b);
                v5_8 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 8:
                v4_7 = ((java.util.List) v1_1.b);
                v5_8 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v10 = 2000;
                break;
            case 9:
                v4_9 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_10 = ((java.util.List) v1_1.b);
                String v6_23 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v12_4 = v6_23;
                v10 = 2000;
                break;
            case 10:
                v4_3 = ((java.util.List) v1_1.b);
                v5_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v6_17 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v12_1 = v6_17;
        v14_2 = 1;
    }

    public static final synthetic Object O(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.b1(p1, p2, p3);
    }

    private final Object O0(String p18, int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d0)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d0(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d0) p20);
            Object v3_15 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d0) p20).g;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d0) p20).g = (v3_15 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d0 v6 = v2_1;
        String v5_2;
        int v7_10;
        Object v1_39;
        Object v3_5;
        int v8_15;
        int v7_11;
        int v8_16;
        int v7_12;
        String v5_5;
        Object v3_12;
        Object v3_3;
        String v5_1;
        Object v1_24;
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
                if (this.T0(1500, v6) != v2_2) {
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
                                v1_3 = v8_16.V(v7_12, v6);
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
                                    if (v5_1.T0(2000, v6) != v2_2) {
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
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_39 = v3_16;
                break;
            case 2:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_5 = v6.d;
                v5_2 = v6.c;
                v7_10 = v6.b;
                v8_15 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                p18 = 2;
                break;
            case 5:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 2;
                break;
            case 6:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_11 = 2000;
                v13_0 = 2;
                break;
            case 7:
                v3_3 = v6.b;
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 2;
                break;
            case 8:
                v3_12 = v6.d;
                v5_5 = v6.c;
                v7_12 = v6.b;
                v8_16 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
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

    public static final synthetic Object P(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.c1(p1, p2, p3);
    }

    private final Object P0(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object Q(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.d1(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f1(p1);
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
            String v1_1 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.f;
            if (v1_1 == null) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.f = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object T0(long p7, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e0 v0_2;
        if (!(p9 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e0) p9);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e0) p9).c = (v1_2 - -2147483648);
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

    private final void U(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p8, boolean p9, boolean p10)
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v3 = v0_1;
        if (p9 == null) {
            com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v1_1).getXhsVideoCommentAggregateChatDao().updateAggregateChatSend(p10, v3, p8.getId(), 0, (p8.getFailuresNumber() + 1));
            return;
        } else {
            String v10_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v10_1).getXhsVideoCommentAggregateChatDao().deleteTask(v3, p8.getId());
            this.C0(p8);
            return;
        }
    }

    private final Object V(int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a) p20);
            Boolean v3_16 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a) p20).g;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a) p20).g = (v3_16 - -2147483648);
            }
        }
        Boolean v6_0 = v2_1;
        int v4_4;
        int v4_9;
        int v5_6;
        Boolean v3_6;
        int v8_15;
        Boolean v7_19;
        Boolean v1_1;
        Boolean v1_18;
        Boolean v7_12;
        int v4_3;
        Boolean v3_12;
        int v5_0;
        int v9_0;
        int v11_2;
        Boolean v1_2 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_0.a = this;
                v1_1 = p19;
                v6_0.c = p19;
                v6_0.g = 1;
                if (this.T0(2000, v6_0) != v2_2) {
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
                                                                    if (v3_12.T0(3000, v6_0) != v2_2) {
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
                                                                if (v8_15.T0(1000, v6_0) != v2_2) {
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
                                if (v4_3.T0(v9_0, v6_0) != v2_2) {
                                    v6_0.a = v4_3;
                                    v6_0.c = v3_6;
                                    v6_0.g = 5;
                                    if (v4_3.j0(v6_0) != v2_2) {
                                        v6_0.a = v4_3;
                                        v6_0.c = v3_6;
                                        v6_0.g = 6;
                                        if (v4_3.T0(1000, v6_0) != v2_2) {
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
                v5_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_17;
                break;
            case 2:
                v3_6 = v6_0.c;
                v5_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 4:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 5:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 6:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 7:
                v3_6 = v6_0.c;
                v4_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 8:
                v3_6 = v6_0.c;
                v4_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 9:
                v3_6 = v6_0.d;
                v4_9 = v6_0.c;
                v7_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_15 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 10:
                v3_6 = v6_0.d;
                v4_9 = v6_0.c;
                v7_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_15 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 11:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 12:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 13:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6_0.a);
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

    public static synthetic Object V0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.U0(p1, p2, p3);
    }

    private final Object W(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b) p9);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b) p9).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b) p9).f = (v1_2 - -2147483648);
            }
        }
        int v4_1;
        int v2_3;
        kotlin.Unit v5_0;
        kotlin.Unit v9_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            int v2_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
            kotlin.Unit v9_5 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getXhsVideoCommentAggregateChatDao().getTasksWithFailuresAndDistinctTaskKey();
            if ((v9_5 != null) && (!v9_5.isEmpty())) {
                v2_3 = v9_5.size();
                v4_1 = 0;
                v5_0 = v9_5;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_3 = v0_2.c;
                v4_1 = v0_2.b;
                v5_0 = ((java.util.List) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
                v4_1++;
            }
        }
        if (v4_1 >= v2_3) {
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsgKt.access$postLogNetType(((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v5_0.get(v4_1)), -1);
            v0_2.a = v5_0;
            v0_2.b = v4_1;
            v0_2.c = v2_3;
            v0_2.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    private final Object W0(String p10, com.yunke.repository.db.table.AppInstanceModel p11, kotlin.coroutines.Continuation p12)
    {
        String v11_2;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g0)) {
            v11_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g0(this, p12);
        } else {
            v11_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g0) p12);
            Object v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g0) p12).f;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g0) p12).f = (v0_2 - -2147483648);
            }
        }
        Boolean v10_2;
        Object v12_2;
        int v1_1;
        void v5_4;
        Boolean v10_5;
        Boolean v10_13;
        void v5_1;
        int v1_4;
        Object v12_1 = v11_2.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v11_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                v12_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) new com.google.gson.Gson().fromJson(p10, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel));
                if (v12_2 != null) {
                    v11_2.a = this;
                    v11_2.b = p10;
                    v11_2.c = v12_2;
                    v11_2.f = 1;
                    if (this.G0(v11_2) != v0_1) {
                        v5_4 = this;
                        int v1_12 = com.yunke.helper.script.Script.a.n();
                        String v6_1 = new StringBuilder();
                        v6_1.append("小红书评论互动回复实体---");
                        v6_1.append(p10);
                        com.yunke.util.j.a(v1_12, v6_1.toString());
                        v11_2.a = v5_4;
                        v11_2.b = v12_2;
                        v11_2.c = 0;
                        v11_2.f = 2;
                        Boolean v10_11 = v5_4.T(v11_2);
                        if (v10_11 != v0_1) {
                            v12_1 = v10_11;
                            v10_5 = v12_2;
                            v1_4 = v5_4;
                            if (!((Boolean) v12_1).booleanValue()) {
                                v11_2.a = v1_4;
                                v11_2.b = v10_5;
                                v11_2.f = 3;
                                v12_1 = v1_4.Z(v10_5, v11_2);
                                if (v12_1 != v0_1) {
                                    Object v12_9 = ((com.yunke.repository.db.table.AppInstanceModel) v12_1);
                                    void v5_5 = kotlinx.coroutines.Dispatchers.getMain();
                                    String v6_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h0(v12_9, 0);
                                    v11_2.a = v1_4;
                                    v11_2.b = v10_5;
                                    v11_2.c = v12_9;
                                    v11_2.f = 4;
                                    if (kotlinx.coroutines.BuildersKt.withContext(v5_5, v6_3, v11_2) != v0_1) {
                                        v5_1 = v1_4;
                                        v1_1 = v10_5;
                                        v10_2 = v12_9;
                                        v11_2.a = v5_1;
                                        v11_2.b = v1_1;
                                        v11_2.c = v10_2;
                                        v11_2.f = 5;
                                        if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v11_2) != v0_1) {
                                            v11_2.a = v5_1;
                                            v11_2.b = v1_1;
                                            v11_2.c = v10_2;
                                            v11_2.f = 6;
                                            v12_1 = v5_1.T(v11_2);
                                            if (v12_1 != v0_1) {
                                                if (!((Boolean) v12_1).booleanValue()) {
                                                    v11_2.a = v5_1;
                                                    v11_2.b = v1_1;
                                                    v11_2.c = v10_2;
                                                    v11_2.f = 7;
                                                    v12_1 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v11_2);
                                                    if (v12_1 != v0_1) {
                                                        if (((Boolean) v12_1).booleanValue()) {
                                                            v11_2.a = v5_1;
                                                            v11_2.b = v1_1;
                                                            v11_2.c = v10_2;
                                                            v11_2.f = 8;
                                                            v12_1 = v5_1.T(v11_2);
                                                            if (v12_1 != v0_1) {
                                                                if (!((Boolean) v12_1).booleanValue()) {
                                                                    v11_2.a = v5_1;
                                                                    v11_2.b = v1_1;
                                                                    v11_2.c = v10_2;
                                                                    v11_2.f = 9;
                                                                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v11_2) != v0_1) {
                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                        v11_2.a = v5_1;
                                                                        v11_2.b = v1_1;
                                                                        v11_2.c = v10_2;
                                                                        v11_2.f = 10;
                                                                        v12_1 = v5_1.d0(v11_2);
                                                                        if (v12_1 != v0_1) {
                                                                            Object v12_26 = ((com.yunke.repository.model.TiktokSendActionModel) v12_1);
                                                                            if (!android.text.TextUtils.isEmpty(v12_26.getId())) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getThirdUserId(), v12_26.getId())) {
                                                                                    v11_2.a = v5_1;
                                                                                    v11_2.b = v1_1;
                                                                                    v11_2.c = v10_2;
                                                                                    v11_2.f = 11;
                                                                                    v12_1 = v5_1.T(v11_2);
                                                                                    if (v12_1 != v0_1) {
                                                                                        if (!((Boolean) v12_1).booleanValue()) {
                                                                                            v11_2.a = v5_1;
                                                                                            v11_2.b = v1_1;
                                                                                            v11_2.c = v10_2;
                                                                                            v11_2.f = 12;
                                                                                            v12_1 = v5_1.a1(v11_2);
                                                                                            if (v12_1 != v0_1) {
                                                                                                if (((Boolean) v12_1).booleanValue()) {
                                                                                                    v11_2.a = v5_1;
                                                                                                    v11_2.b = v1_1;
                                                                                                    v11_2.c = v10_2;
                                                                                                    v11_2.f = 14;
                                                                                                    v12_1 = v5_1.T(v11_2);
                                                                                                    if (v12_1 != v0_1) {
                                                                                                        if (!((Boolean) v12_1).booleanValue()) {
                                                                                                            v11_2.a = v5_1;
                                                                                                            v11_2.b = v1_1;
                                                                                                            v11_2.c = v10_2;
                                                                                                            v11_2.f = 15;
                                                                                                            v12_1 = v5_1.f1(v11_2);
                                                                                                            if (v12_1 != v0_1) {
                                                                                                                if (((Boolean) v12_1).booleanValue()) {
                                                                                                                    v11_2.a = v5_1;
                                                                                                                    v11_2.b = v1_1;
                                                                                                                    v11_2.c = v10_2;
                                                                                                                    v11_2.f = 16;
                                                                                                                    v12_1 = v5_1.T(v11_2);
                                                                                                                    if (v12_1 != v0_1) {
                                                                                                                        Object v12_45 = v10_2;
                                                                                                                        v10_13 = v5_1;
                                                                                                                        void v5_9 = v1_1;
                                                                                                                        if (!((Boolean) v12_1).booleanValue()) {
                                                                                                                            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e = 0;
                                                                                                                            v11_2.a = v10_13;
                                                                                                                            v11_2.b = 0;
                                                                                                                            v11_2.c = 0;
                                                                                                                            v11_2.f = 17;
                                                                                                                            if (v10_13.b1(v12_45, v5_9, v11_2) != v0_1) {
                                                                                                                                v11_2.a = 0;
                                                                                                                                v11_2.f = 18;
                                                                                                                                if (v10_13.W(v11_2) != v0_1) {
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
                                                                                                    v11_2.a = v5_1;
                                                                                                    v11_2.b = v1_1;
                                                                                                    v11_2.c = v10_2;
                                                                                                    v11_2.f = 13;
                                                                                                    v12_1 = v5_1.a1(v11_2);
                                                                                                    if (v12_1 != v0_1) {
                                                                                                        if (((Boolean) v12_1).booleanValue()) {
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
                                                                                    v5_1.U(v1_1, 0, 0);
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
                Boolean v10_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.c);
                int v1_7 = ((String) v11_2.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v12_2 = v10_8;
                p10 = v1_7;
                break;
            case 2:
                v10_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v1_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                v10_5 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v1_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 7:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 8:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 9:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 10:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 11:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 12:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 13:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 14:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 15:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 16:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 17:
                v10_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v12_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object X(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$c) p7).c = (v1_2 - -2147483648);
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

    static synthetic Object X0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.W0(p1, p2, p3);
    }

    private final Object Y(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d) p7);
            int v1_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$d) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.T0(2000, v0_3) == v1_1) {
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

    private final Object Y0(String p9, String p10, String p11, String p12, String p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i0 v11_2;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i0)) {
            v11_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i0(this, p14);
        } else {
            v11_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i0) p14);
            String v12_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i0) p14).f;
            if ((v12_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i0) p14).f = (v12_3 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v14_2;
        boolean v10_2;
        Boolean v9_5;
        Boolean v9_3;
        String v12_1 = v11_2.d;
        Object v13_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v14_1 = v11_2.f;
        int v0_0 = 0;
        if (v14_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v11_2.a = this;
            v11_2.b = p9;
            v11_2.c = p10;
            v11_2.f = 1;
            if (this.T0(2500, v11_2) != v13_0) {
                v14_2 = this;
                v11_2.a = v14_2;
                v11_2.b = p9;
                v11_2.c = p10;
                v11_2.f = 2;
                if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.z0(v14_2, 0, v11_2, 1, 0) != v13_0) {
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
                v14_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v14_1 == 2) {
                    v9_3 = ((String) v11_2.c);
                    v10_2 = ((String) v11_2.b);
                    v14_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v11_2.a);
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

    private final Object Z(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$e(p4, 0), p5);
    }

    private final Object Z0(com.yunke.rpa.uni.UiObject p11, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p12, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j0)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j0(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j0) p14);
            Boolean v1_10 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j0) p14).h;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j0) p14).h = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j0 v4 = v0_3;
        Boolean v1_13;
        Boolean v11_2;
        Boolean v1_6;
        boolean v13_2;
        Boolean v11_9;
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
                if (this.w0(v4) != v0_1) {
                    v1_13 = this;
                    v4.a = v1_13;
                    v4.b = p11;
                    v4.c = p12;
                    v4.d = p13;
                    v4.h = 2;
                    if (v1_13.T0(500, v4) != v0_1) {
                        v13_2 = p11;
                        v11_9 = p13;
                        Boolean v14_16 = v1_13;
                        Boolean v1_4 = v13_2.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p12.getThirdFriendNickName()).w0(1));
                        if (v1_4 != null) {
                            v4.a = v14_16;
                            v4.b = v13_2;
                            v4.c = p12;
                            v4.d = v11_9;
                            v4.h = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 2, 0) != v0_1) {
                                v1_6 = v14_16;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到的头像控件");
                                v4.a = v1_6;
                                v4.b = v13_2;
                                v4.c = p12;
                                v4.d = v11_9;
                                v4.h = 4;
                                if (v1_6.T0(2000, v4) != v0_1) {
                                    v4.a = v1_6;
                                    v4.b = v13_2;
                                    v4.c = p12;
                                    v4.d = v11_9;
                                    v4.h = 5;
                                    v14_3 = v1_6.n0(v13_2, p12, v4);
                                    if (v14_3 != v0_1) {
                                        Boolean v14_8 = ((Boolean) v14_3).booleanValue();
                                        v11_9.setFollowStatus(v14_8);
                                        if (!android.text.TextUtils.isEmpty(p12.getPrivateReply())) {
                                            v4.a = 0;
                                            v4.b = 0;
                                            v4.c = 0;
                                            v4.d = 0;
                                            v4.e = v14_8;
                                            v4.h = 6;
                                            Boolean v11_1 = v1_6.q0(v13_2, p12, v11_9, v4);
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
                v1_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 2:
                v11_9 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 3:
                v11_9 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 4:
                v11_9 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
                break;
            case 5:
                v11_9 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4.d);
                p12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4.c);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v1_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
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

    public static final synthetic Object a(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S(p1);
    }

    private final Object a1(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k0)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k0) p13);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_5 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k0) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k0) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v11;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_10;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k0 v4 = v0_3;
        Boolean v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_1 = v4.d;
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
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_9 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_9 != null) {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) != v0_1) {
                        v1_10 = v11;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_10.T0(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_7 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_10 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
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

    public static final synthetic Object b(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.T(p1);
    }

    private final Object b0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f) p7);
            boolean v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f) p7).c = (v1_2 - -2147483648);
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

    private final Object b1(com.yunke.repository.db.table.AppInstanceModel p13, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l0 v0_2;
        if (!(p15 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l0(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l0) p15);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l0) p15).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l0) p15).f = (v1_2 - -2147483648);
            }
        }
        void v2_2;
        String v14_5;
        String v7_2;
        void v2_9;
        String v9_1;
        kotlin.Unit v13_8;
        String v6_0;
        Object v15_3 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_3);
                v6_0 = this;
                v7_2 = p14;
                v9_1 = v0_2;
                v9_1.a = v6_0;
                v9_1.b = p13;
                v9_1.c = v7_2;
                v9_1.f = 1;
                v15_3 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.f0(v6_0, v7_2, 0, v9_1, 2, 0);
                if (v15_3 != v1_1) {
                    v14_5 = p13;
                    v2_9 = v6_0;
                    v13_8 = v7_2;
                    v0_2 = v9_1;
                    Object v15_12 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v15_3);
                    if (v15_12 != null) {
                        if ((!android.text.TextUtils.isEmpty(v15_12.getCommentReply())) || (!android.text.TextUtils.isEmpty(v15_12.getPrivateReply()))) {
                            String v6_5 = 0;
                        } else {
                            v6_5 = 1;
                        }
                        v2_2 = v2_9.U(v15_12, v6_5, 0);
                        String v6_7 = com.yunke.helper.script.Script.a.n();
                        String v7_0 = com.yunke.util.GsonUtils.a.d(v15_12);
                        StringBuilder v8_1 = new StringBuilder();
                        v8_1.append("发送内容");
                        v8_1.append(v7_0);
                        com.yunke.util.j.a(v6_7, v8_1.toString());
                        v0_2.a = v2_2;
                        v0_2.b = v14_5;
                        v0_2.c = v13_8;
                        v0_2.f = 2;
                        if (v2_2.D0(v14_5, v15_12, v0_2) != v1_1) {
                            v0_2.a = v2_2;
                            v0_2.b = v14_5;
                            v0_2.c = v13_8;
                            v0_2.f = 3;
                            if (v2_2.A0(v0_2) != v1_1) {
                                v0_2.a = v2_2;
                                v0_2.b = v14_5;
                                v0_2.c = v13_8;
                                v0_2.f = 4;
                                if (v2_2.w0(v0_2) != v1_1) {
                                    v0_2.a = v2_2;
                                    v0_2.b = v14_5;
                                    v0_2.c = v13_8;
                                    v0_2.f = 5;
                                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.z0(v2_2, 0, v0_2, 1, 0) != v1_1) {
                                        v0_2.a = v2_2;
                                        v0_2.b = v14_5;
                                        v0_2.c = v13_8;
                                        v0_2.f = 6;
                                        if (v2_2.t0(v0_2) != v1_1) {
                                            v7_2 = v13_8;
                                            p13 = v14_5;
                                            v9_1 = v0_2;
                                            v6_0 = v2_2;
                                            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.d = 0;
                                            if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e <= 2) {
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "多次限制，下次在处理");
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
                        } else {
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                }
            case 1:
                v13_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_9 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 2:
                v13_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 3:
                v13_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 4:
                v13_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 5:
                v13_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 6:
                v13_8 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_2.c);
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object c(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.V(p1, p2);
    }

    private final Object c0(kotlin.coroutines.Continuation p19)
    {
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g)) {
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g) p19);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g) p19).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$g) p19).d = (v2_2 - -2147483648);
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

    private final Object c1(com.yunke.rpa.uni.UiObject p26, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p27, kotlin.coroutines.Continuation p28)
    {
        void v4_1;
        Boolean v1_0 = p26;
        Boolean v2_3 = p27;
        if (!(p28 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m0)) {
            v4_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m0(this, p28);
        } else {
            v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m0) p28);
            Boolean v5_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m0) p28).j;
            if ((v5_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m0) p28).j = (v5_3 - -2147483648);
            }
        }
        Boolean v2_0;
        boolean v9_0;
        Boolean v2_1;
        boolean v9_1;
        Boolean v5_2;
        Boolean v2_2;
        boolean v9_2;
        int v10_0;
        int v10_1;
        int v10_2;
        boolean v6_2;
        boolean v6_3;
        int v10_4;
        Boolean v1_1;
        Boolean v1_2;
        Boolean v1_3;
        Boolean v1_4;
        int v11_0;
        void v4_3;
        String v3_1 = v4_1.h;
        Boolean v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8 = 0;
        switch (v4_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_1);
                v10_0 = new com.yunke.common.net.entity.WechatVideoCommentMessageStatus(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                v10_0.setId(p27.getId());
                v4_1.a = this;
                v4_1.b = p26;
                v4_1.c = p27;
                v4_1.d = v10_0;
                v4_1.j = 1;
                v3_1 = this.Z0(p26, p27, v10_0, v4_1);
                if (v3_1 != v5_1) {
                    v9_0 = this;
                    String v3_3 = ((Boolean) v3_1).booleanValue();
                    v4_1.a = v9_0;
                    v4_1.b = v1_0;
                    v4_1.c = v2_3;
                    v4_1.d = v10_0;
                    v4_1.e = v3_3;
                    v4_1.j = 2;
                    boolean v6_1 = v9_0.T(v4_1);
                    if (v6_1 != v5_1) {
                        v9_1 = v1_0;
                        v1_1 = v3_3;
                        v3_1 = v6_1;
                        v6_2 = v2_3;
                        v2_0 = v10_0;
                        v10_1 = v9_0;
                        if (!((Boolean) v3_1).booleanValue()) {
                            v4_1.a = v10_1;
                            v4_1.b = v9_1;
                            v4_1.c = v6_2;
                            v4_1.d = v2_0;
                            v4_1.e = v1_1;
                            v4_1.j = 3;
                            v3_1 = v10_1.o0(v9_1, v6_2, v4_1);
                            if (v3_1 != v5_1) {
                                v11_0 = v10_1;
                                v10_2 = v9_1;
                                v9_2 = v6_2;
                                v6_3 = v2_0;
                                v2_1 = v1_1;
                                v1_2 = ((Boolean) v3_1).booleanValue();
                                v4_1.a = v11_0;
                                v4_1.b = v10_2;
                                v4_1.c = v9_2;
                                v4_1.d = v6_3;
                                v4_1.e = v2_1;
                                v4_1.f = v1_2;
                                v4_1.j = 4;
                                v3_1 = v11_0.T(v4_1);
                                if (v3_1 != v5_1) {
                                    if (!((Boolean) v3_1).booleanValue()) {
                                        v4_1.a = v11_0;
                                        v4_1.b = v9_2;
                                        v4_1.c = v6_3;
                                        v4_1.d = 0;
                                        v4_1.e = v2_1;
                                        v4_1.f = v1_2;
                                        v4_1.j = 5;
                                        v3_1 = v11_0.r0(v10_2, v9_2, v4_1);
                                        if (v3_1 != v5_1) {
                                            v2_2 = v1_2;
                                            v1_3 = v2_1;
                                            v10_4 = v11_0;
                                            String v3_14 = ((Boolean) v3_1).booleanValue();
                                            v4_1.a = v10_4;
                                            v4_1.b = v9_2;
                                            v4_1.c = v6_3;
                                            v4_1.e = v1_3;
                                            v4_1.f = v2_2;
                                            v4_1.g = v3_14;
                                            v4_1.j = 6;
                                            void v4_2 = v10_4.T(v4_1);
                                            if (v4_2 != v5_1) {
                                                v5_2 = v1_3;
                                                v1_4 = v3_14;
                                                v3_1 = v4_2;
                                                v4_3 = v10_4;
                                                if (!((Boolean) v3_1).booleanValue()) {
                                                    if ((v5_2 != null) || ((v2_2 != null) || (v1_4 != null))) {
                                                        v8 = 1;
                                                    }
                                                    String v3_17;
                                                    v4_3.U(v9_2, v8, 1);
                                                    if (v8 == 0) {
                                                        v3_17 = "3";
                                                    } else {
                                                        v3_17 = "2";
                                                    }
                                                    v6_3.setReplyStatus(v3_17);
                                                    v6_3.setCommentReplyStatus(v1_4);
                                                    v6_3.setLikeStatus(v2_2);
                                                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.A(v6_3);
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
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
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Boolean v1_14 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v2_3 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4_1.c);
                boolean v6_11 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v10_0 = v1_14;
                v1_0 = v6_11;
                break;
            case 2:
                v1_1 = v4_1.e;
                v2_0 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v6_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4_1.c);
                v9_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 3:
                v1_1 = v4_1.e;
                v2_0 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v6_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4_1.c);
                v9_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 4:
                v1_2 = v4_1.f;
                v2_1 = v4_1.e;
                v6_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v9_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4_1.c);
                v10_2 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v11_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 5:
                Boolean v1_12 = v4_1.f;
                Boolean v2_5 = v4_1.e;
                v6_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.c);
                v9_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4_1.b);
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v2_2 = v1_12;
                v1_3 = v2_5;
                break;
            case 6:
                v1_4 = v4_1.g;
                v2_2 = v4_1.f;
                v5_2 = v4_1.e;
                v6_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.c);
                v9_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v4_1.b);
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public static final synthetic Object d(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.W(p1);
    }

    private final Object d1(com.yunke.rpa.uni.UiObject p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n0 v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n0(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n0) p11);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n0) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n0) p11).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v2_3;
        Boolean v10_4;
        Object v11_2;
        int v5_1;
        Boolean v10_1;
        com.yunke.rpa.uni.UiObject v2_1;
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
            int v5_4 = v2_1.u0(p10, v0_2);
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
                    if (v5_1.T0(500, v0_2) == v1_1) {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v10_1 = v0_2.c;
                v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_4 = v0_2.c;
                    v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                    v5_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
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

    public static final synthetic Object e(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    private final Object e0(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$i(p4, p5, 0), p6);
    }

    public static final synthetic Object f(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    static synthetic Object f0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        return p0.e0(p1, p2, p3);
    }

    private final Object f1(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p0)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p0(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p0) p11);
            Boolean v1_17 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p0) p11).d;
            if ((v1_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p0) p11).d = (v1_17 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p0 v4 = v0_4;
        Boolean v11_15;
        Boolean v1_12;
        Boolean v1_8;
        Boolean v1_14;
        Boolean v1_2;
        Boolean v11_5 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_5);
                v4.a = this;
                v4.d = 1;
                if (this.T0(1500, v4) != v0_2) {
                    v1_14 = this;
                    Boolean v11_12 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v4.a = v1_14;
                    v4.d = 2;
                    v11_5 = v11_12.l0(1000, v4);
                    if (v11_5 != v0_2) {
                        Boolean v11_13 = ((com.yunke.rpa.uni.UiObject) v11_5);
                        if (v11_13 != null) {
                            v4.a = v1_14;
                            v4.d = 3;
                            if (v1_14.d1(v11_13, v4) != v0_2) {
                                v11_15 = v1_14;
                                Boolean v1_21 = com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout").z("评论和@").P(3000);
                                if (v1_21 == null) {
                                    v1_2 = 0;
                                    if (v1_2 != null) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了评论和@按钮页面");
                                        v4.a = v11_15;
                                        v4.d = 5;
                                        if (v11_15.T0(2000, v4) != v0_2) {
                                            v1_8 = v11_15;
                                            v4.a = 0;
                                            v4.d = 6;
                                            if (v1_8.A0(v4) != v0_2) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    if ((!v1_21.isClickable()) || (!v1_21.isEnabled())) {
                                        v4.a = v11_15;
                                        v4.d = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_21, 0, 0, v4, 2, 0) != v0_2) {
                                            v1_12 = v11_15;
                                            v11_15 = v1_12;
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击评论和@按钮");
                                            v1_2 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v1_21, 0, 0, 2, 0);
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
                v1_14 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 2:
                v1_14 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 3:
                v1_14 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 4:
                v1_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 5:
                v1_8 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_5);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public static final synthetic Object g(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Z(p1, p2);
    }

    private final java.util.List g0(String p5)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p5)) {
                boolean v5_4 = ((java.util.List) com.blankj.utilcode.util.k0.i(p5, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                if (v5_4) {
                    java.util.ArrayList v1_1 = new java.util.ArrayList();
                    boolean v5_1 = v5_4.iterator();
                    while (v5_1.hasNext()) {
                        int v3_4;
                        Object v2_1 = v5_1.next();
                        int v3_2 = ((com.yunke.repository.db.model.MsgContent) v2_1).getAnswer();
                        if (v3_2 == 0) {
                            v3_4 = 1;
                        } else {
                            if (!kotlin.text.StringsKt.isBlank(v3_2)) {
                                v3_4 = 0;
                            } else {
                            }
                        }
                        if (v3_4 == 0) {
                            v1_1.add(v2_1);
                        }
                    }
                    if (!v1_1.isEmpty()) {
                        return v1_1;
                    }
                }
            } else {
                return 0;
            }
        } catch (Exception) {
        }
        return 0;
    }

    public static final synthetic Object h(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    private final Object h0(String p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j v3_1;
        if (!(p18 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j)) {
            v3_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j(this, p18);
        } else {
            v3_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j) p18);
            Object v4_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j) p18).f;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$j) p18).f = (v4_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_3;
        String v5_1;
        IllegalStateException v8_0;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_9;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_5;
        String v5_3;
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
                        if (this.m0(v3_1) != v4_1) {
                            v1_5 = this;
                            v3_1.a = v1_5;
                            v3_1.b = 0;
                            v3_1.c = v11;
                            v3_1.f = 4;
                            v5_1 = v1_5.b0(v3_1);
                            if (v5_1 != v4_1) {
                                v8_0 = v1_5;
                                v1_3 = v11;
                                v5_3 = ((String) v5_1);
                                if (android.text.TextUtils.isEmpty(v5_3)) {
                                    v3_1.a = v8_0;
                                    v3_1.b = v5_3;
                                    v3_1.c = v1_3;
                                    v3_1.f = 5;
                                    if (v8_0.T0(500, v3_1) == v4_1) {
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
                    if (v1_9.s0(v3_1) != v4_1) {
                        return v2_8;
                    }
                }
            }
        } else {
            if (v5_4 == 1) {
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
            } else {
                if (v5_4 == 2) {
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v1_13 = ((String) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    return v1_13;
                } else {
                    if (v5_4 == 3) {
                        v1_5 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_2);
                    } else {
                        if (v5_4 == 4) {
                            v1_3 = v3_1.c;
                            String v5_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                            kotlin.ResultKt.throwOnFailure(v2_2);
                            v8_0 = v5_0;
                            v5_1 = v2_2;
                        } else {
                            if (v5_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_3 = v3_1.c;
                                v5_3 = ((String) v3_1.b);
                                v8_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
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

    public static final synthetic Object i(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.c0(p1);
    }

    private final Object i0(String p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0;
        boolean v1_1;
        if (!(p18 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k) p18);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k) p18).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$k) p18).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v14_1;
        String v0_11;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v4_0;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v12_0;
        String v11_3;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v12_1;
        int v15_2;
        String v11_0;
        String v13_2;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v4_3;
        String v11_1;
        String v0_1 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v4_4 = v1_1.h;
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
            if (v12_1.T0(2500, v1_1) != v3_0) {
                v11_3 = v0_11;
                v4_3.element = (v4_3.element + 1);
                String v0_25 = new kotlin.jvm.internal.Ref$BooleanRef();
                String v13_6 = com.yunke.rpa.api.By.a.q("android.widget.Button");
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v14_5 = new StringBuilder();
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
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v4_1 = v11_0.element;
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
                        if (v14_1.T0(1000, v1_1) != v3_0) {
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
                v12_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_4 == 2) {
                    v4_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.e);
                    v11_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.d);
                    v12_0 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                    v13_2 = ((String) v1_1.b);
                    v14_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_4 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_3 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.c);
                        v11_1 = ((String) v1_1.b);
                        v12_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    }
                }
            }
        }
        return v3_0;
    }

    public static final synthetic Object j(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.e0(p1, p2, p3);
    }

    private final Object j0(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0;
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l) p19);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$l) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v1_5;
        long v13_0;
        Boolean v0_4;
        int v4_2;
        int v1_2;
        int v4_7;
        int v19_1;
        Boolean v0_10;
        int v4_0;
        int v15_0;
        Object v12_1;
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
                    if (v12_1.T0(500, v0_4) == v3_0) {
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
                        if (v4_2.T0(1000, v15_0) != v3_0) {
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
                long v13_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v15_0 = v1_1;
                v1_5 = v4_8;
                v4_2 = v13_2;
            } else {
                if (v4_6 == 2) {
                    v4_0 = v1_1.c;
                    v12_2 = v1_1.b;
                    v13_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_8);
                    v19_1 = 1;
                } else {
                    if (v4_6 == 3) {
                        v4_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v1_1.a);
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

    public static final synthetic Object k(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    public static final synthetic Object l(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    private final Object l0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$m) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_1;
        kotlin.Unit v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = 0;
                v0_2.d = 2;
                if (v2_1.T0(2000, v0_2) != v1_1) {
                    v0_2.d = 3;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object m(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    private final Object m0(kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n) p12);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$n) p12).e = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v7_1;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v12_3;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v12_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v2_1 = 0;
            v12_3 = this;
            v0_2.a = v12_3;
            v0_2.b = v2_1;
            v0_2.e = 1;
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v7_5 = v12_3.T(v0_2);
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
                        if (v7_1.T0(700, v0_2) != v1_1) {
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
                v7_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.b;
                    v7_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = v0_2.b;
                        v7_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_1 = v0_2.b;
                            v7_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object n(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    private final Object n0(com.yunke.rpa.uni.UiObject p18, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o) p20);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v3_20 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o) p20).e;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o) p20).e = (v3_20 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o v6 = v2_1;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v3_6;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v3_7;
        int v7_2;
        long v10_3;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v3_13;
        int v11;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v3_0;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v3_24;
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
                            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v12_0;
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
                                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v12_1 = v7_2;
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
                                        if (v3_13.T0(500, v6) != v2_2) {
                                            Object v1_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("不再提醒");
                                            v6.a = v3_13;
                                            v6.e = 10;
                                            v1_1 = v1_33.l0(2000, v6);
                                            if (v1_1 != v2_2) {
                                                if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                                    v6.a = v10_3;
                                                    v6.e = 12;
                                                    if (v3_13.T0(1500, v6) != v2_2) {
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v11, v11, 2, v10_3);
                                                    v6.a = v3_13;
                                                    v6.e = 11;
                                                    if (v3_13.T0(1000, v6) != v2_2) {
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
                v3_24 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_0 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 4:
            case 6:
                v3_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 5:
                v3_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 7:
                v3_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_7 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_7);
            case 9:
                v3_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 10:
                v3_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_3 = 0;
                v11 = 0;
                p18 = 1;
                break;
            case 11:
                v3_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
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

    public static final synthetic Object o(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    private final Object o0(com.yunke.rpa.uni.UiObject p9, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$p v4 = v0_3;
        String v11_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10.isLike() != 0) {
                v4.a = p9;
                v4.d = 1;
                if (this.w0(v4) != v0_1) {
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

    public static final synthetic Object p(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.n0(p1, p2, p3);
    }

    private final Object p0(kotlin.coroutines.Continuation p5)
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

    public static final synthetic Object q(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.o0(p1, p2, p3);
    }

    private final Object q0(com.yunke.rpa.uni.UiObject p18, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p19, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p20, kotlin.coroutines.Continuation p21)
    {
        StringBuilder v3_1;
        Object v1_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$q)) {
            v3_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$q(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$q) p21);
            String v4_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$q) p21).g;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$q) p21).g = (v4_3 - -2147483648);
            }
        }
        Object v1_9;
        StringBuilder v3_2;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v5_4;
        Object v1_1;
        Object v1_6;
        Object v1_11;
        String v2_10;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v5_6;
        String v2_25;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v13_1;
        String v2_21;
        String v2_0 = v3_1.e;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                p20.setPrivateReplyStatus(0);
                if (!android.text.TextUtils.isEmpty(p19.getPrivateReply())) {
                    v2_25 = this.g0(p19.getPrivateReply());
                    if ((v2_25 != null) && (!v2_25.isEmpty())) {
                        if ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.c.isEmpty()) || (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.c.contains(p19.getThirdFriendNickName()))) {
                            v3_1.a = this;
                            v3_1.b = p20;
                            v3_1.c = v2_25;
                            v3_1.g = 1;
                            if (this.T0(1000, v3_1) != v4_1) {
                                v13_1 = this;
                                v3_1.a = v13_1;
                                v3_1.b = v1_0;
                                v3_1.c = v2_25;
                                v3_1.g = 2;
                                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v5_3 = com.yunke.helper.script.util.XhsScriptUtil.a.d(v3_1);
                                if (v5_3 != v4_1) {
                                    v5_4 = v1_0;
                                    v1_1 = v2_25;
                                    v2_0 = v5_3;
                                    String v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    if (v2_1 != null) {
                                        if (com.yunke.rpa.uni.UiObject.u(v2_1, 0, 0, 2, 0)) {
                                            v3_1.a = v13_1;
                                            v3_1.b = v5_4;
                                            v3_1.c = v1_1;
                                            v3_1.g = 3;
                                            if (v13_1.T0(2000, v3_1) != v4_1) {
                                                v3_1.a = v13_1;
                                                v3_1.b = v5_4;
                                                v3_1.c = v1_1;
                                                v3_1.g = 4;
                                                v2_0 = v13_1.p0(v3_1);
                                                if (v2_0 != v4_1) {
                                                    if (!((Boolean) v2_0).booleanValue()) {
                                                        String v2_8 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a;
                                                        java.util.List v14 = v2_8.j(v1_1);
                                                        v2_10 = v2_8.k(v1_1).size();
                                                        String v15_1 = com.yunke.helper.script.Script.a.n();
                                                        Object v1_2 = v1_1.size();
                                                        int v10_0 = v14.size();
                                                        String v7_1 = new StringBuilder();
                                                        v7_1.append("size===");
                                                        v7_1.append(v1_2);
                                                        v7_1.append("---");
                                                        v7_1.append(v10_0);
                                                        com.yunke.util.j.a(v15_1, v7_1.toString());
                                                        if (v14.isEmpty()) {
                                                            v1_6 = 0;
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "文本发送完成");
                                                            if (v2_10 <= null) {
                                                                v3_1.a = v5_4;
                                                                v3_1.b = 0;
                                                                v3_1.c = 0;
                                                                v3_1.d = v1_6;
                                                                v3_1.g = 9;
                                                                if (v13_1.F0("发送私信成功", v3_1) != v4_1) {
                                                                    v3_2 = v5_4;
                                                                    v2_21 = 1;
                                                                    int v10_2;
                                                                    v3_2.setPrivateReplyStatus(v2_21);
                                                                    if (v1_6 == null) {
                                                                        v10_2 = 0;
                                                                    } else {
                                                                        v10_2 = v2_21;
                                                                    }
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_2);
                                                                } else {
                                                                }
                                                            } else {
                                                                v3_1.a = v13_1;
                                                                v3_1.b = v5_4;
                                                                v3_1.c = 0;
                                                                v3_1.g = 7;
                                                                v2_0 = v13_1.O0("", v2_10, v3_1);
                                                                if (v2_0 != v4_1) {
                                                                    v1_11 = v5_4;
                                                                    v5_6 = v13_1;
                                                                    if (((Boolean) v2_0).booleanValue()) {
                                                                        v3_1.a = v5_6;
                                                                        v3_1.b = v1_11;
                                                                        v3_1.g = 8;
                                                                        if (v5_6.T0(5000, v3_1) != v4_1) {
                                                                            v13_1 = v5_6;
                                                                            v5_4 = v1_11;
                                                                            v1_6 = 1;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            v3_1.a = v13_1;
                                                            v3_1.b = v5_4;
                                                            v3_1.c = 0;
                                                            v3_1.d = v2_10;
                                                            v3_1.g = 5;
                                                            Object v1_8 = v13_1.N0("", v14, v3_1);
                                                            if (v1_8 != v4_1) {
                                                                v2_0 = v1_8;
                                                                v1_9 = v2_10;
                                                                if (((Boolean) v2_0).booleanValue()) {
                                                                    v2_10 = v1_9;
                                                                    v1_6 = 1;
                                                                } else {
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                    v3_1.a = 0;
                                                                    v3_1.b = 0;
                                                                    v3_1.g = 6;
                                                                    if (v13_1.T0(2000, v3_1) != v4_1) {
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
                            Object v1_23 = com.yunke.helper.script.Script.a.n();
                            String v2_22 = p19.getThirdFriendNickName();
                            StringBuilder v3_5 = new StringBuilder();
                            v3_5.append("本次发送过私信");
                            v3_5.append(v2_22);
                            com.yunke.util.j.a(v1_23, v3_5.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                Object v1_35 = ((java.util.List) v3_1.c);
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v5_14 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_25 = v1_35;
                v1_0 = v5_14;
                break;
            case 2:
                v1_1 = ((java.util.List) v3_1.c);
                v5_4 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_1 = ((java.util.List) v3_1.c);
                v5_4 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                v1_1 = ((java.util.List) v3_1.c);
                v5_4 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 5:
                v1_9 = v3_1.d;
                v5_4 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v2_0);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 7:
                v1_11 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v5_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 8:
                v1_11 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v5_6 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 9:
                v1_6 = v3_1.d;
                v3_2 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_21 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_1;
    }

    public static final synthetic Object r(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    private final Object r0(com.yunke.rpa.uni.UiObject p19, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p20, kotlin.coroutines.Continuation p21)
    {
        Object v2_1;
        if (!(p21 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$r)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$r(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$r) p21);
            String v3_25 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$r) p21).f;
            if ((v3_25 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$r) p21).f = (v3_25 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$r v6 = v2_1;
        String v3_3;
        String v3_28;
        String v0_44;
        String v0_14;
        int v4_19;
        int v4_1;
        String v0_8 = v6.d;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_8);
                if (!android.text.TextUtils.isEmpty(p20.getCommentReply())) {
                    v6.a = this;
                    v0_44 = p19;
                    v6.b = p19;
                    v3_28 = p20;
                    v6.c = p20;
                    v6.f = 1;
                    if (this.w0(v6) != v2_2) {
                        v4_19 = this;
                        String v3_30 = v4_19.g0(v3_28.getCommentReply());
                        if (v3_30 != null) {
                            if (!v3_30.isEmpty()) {
                                String v0_1 = v0_44.N(com.yunke.rpa.api.By.a.R0("回复").w0(1));
                                if (v0_1 != null) {
                                    v6.a = v4_19;
                                    v6.b = v3_30;
                                    v6.c = 0;
                                    v6.f = 2;
                                    if (com.yunke.rpa.uni.UiObject.B(v0_1, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_3 = v3_30;
                                        v4_1 = v4_19;
                                        v6.a = v4_1;
                                        v6.b = v3_3;
                                        v6.f = 3;
                                        if (com.yunke.helper.ui.windows.Windows.a.e0(0, v6) != v2_2) {
                                            v6.a = v4_1;
                                            v6.b = v3_3;
                                            v6.f = 4;
                                            if (v4_1.T0(1500, v6) != v2_2) {
                                                v6.a = v4_1;
                                                v6.b = v3_3;
                                                v6.f = 5;
                                                if (v4_1.T0(1000, v6) != v2_2) {
                                                    String v0_13 = com.yunke.rpa.api.By.a.q("android.widget.EditText").r0("回复").w0(1);
                                                    v6.a = v4_1;
                                                    v6.b = v3_3;
                                                    v6.f = 6;
                                                    v0_8 = v0_13.l0(1000, v6);
                                                    if (v0_8 != v2_2) {
                                                        v0_14 = ((com.yunke.rpa.uni.UiObject) v0_8);
                                                        if (v0_14 != null) {
                                                            if (v0_14 != null) {
                                                                v0_14.K0(String.valueOf(((com.yunke.repository.db.model.MsgContent) v3_3.get(0)).getAnswer()), 0);
                                                                String v0_19 = com.yunke.helper.script.Script.a.n();
                                                                int v5_15 = ((com.yunke.repository.db.model.MsgContent) v3_3.get(0)).getAnswer();
                                                                int v7_5 = new StringBuilder();
                                                                v7_5.append("回复输入框");
                                                                v7_5.append(v5_15);
                                                                com.yunke.util.j.a(v0_19, v7_5.toString());
                                                                v6.a = v3_3;
                                                                v6.b = 0;
                                                                v6.f = 8;
                                                                if (v4_1.T0(2000, v6) != v2_2) {
                                                                    String v0_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(1);
                                                                    v6.a = v3_3;
                                                                    v6.f = 9;
                                                                    v0_8 = v0_25.l0(1000, v6);
                                                                    if (v0_8 != v2_2) {
                                                                        String v0_26 = ((com.yunke.rpa.uni.UiObject) v0_8);
                                                                        if (v0_26 == null) {
                                                                            v6.a = 0;
                                                                            v6.f = 12;
                                                                            if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6) != v2_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            int v4_6 = com.yunke.helper.script.Script.a.n();
                                                                            String v3_7 = ((com.yunke.repository.db.model.MsgContent) v3_3.get(0)).getAnswer();
                                                                            int v5_18 = new StringBuilder();
                                                                            v5_18.append("点击发送按钮===回复内容为===");
                                                                            v5_18.append(v3_7);
                                                                            com.yunke.util.j.a(v4_6, v5_18.toString());
                                                                            v6.a = 0;
                                                                            v6.f = 10;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v0_26, 0, 0, v6, 2, 0) != v2_2) {
                                                                                v6.f = 11;
                                                                                if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(1000, v6) != v2_2) {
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
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到回复输入框");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            String v0_17 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                            v6.a = v4_1;
                                                            v6.b = v3_3;
                                                            v6.f = 7;
                                                            v0_8 = v0_17.l0(-1, v6);
                                                            if (v0_8 != v2_2) {
                                                                v0_14 = ((com.yunke.rpa.uni.UiObject) v0_8);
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
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v3_28 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v6.c);
                int v4_18 = ((com.yunke.rpa.uni.UiObject) v6.b);
                int v5_21 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v0_44 = v4_18;
                v4_19 = v5_21;
                break;
            case 2:
                v3_3 = ((java.util.List) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 3:
                v3_3 = ((java.util.List) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 4:
                v3_3 = ((java.util.List) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 5:
                v3_3 = ((java.util.List) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 6:
                v3_3 = ((java.util.List) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 7:
                v3_3 = ((java.util.List) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 8:
                v3_3 = ((java.util.List) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 9:
                v3_3 = ((java.util.List) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_8);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 13:
                Object v2_5 = ((Exception) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                String v0_40 = com.yunke.helper.script.Script.a.n();
                Object v2_6 = v2_5.getMessage();
                String v3_17 = new StringBuilder();
                v3_17.append("错误");
                v3_17.append(v2_6);
                com.yunke.util.j.a(v0_40, v3_17.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object s(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p3, kotlin.coroutines.Continuation p4)
    {
        return p0.q0(p1, p2, p3, p4);
    }

    private final Object s0(kotlin.coroutines.Continuation p4)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.b, "motorola")) {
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

    public static final synthetic Object t(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.r0(p1, p2, p3);
    }

    private final Object t0(kotlin.coroutines.Continuation p38)
    {
        String v2_1;
        if (!(p38 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$s)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$s(this, p38);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$s) p38);
            com.yunke.helper.script.aiimg.ByAi v3_33 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$s) p38).d;
            if ((v3_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$s) p38).d = (v3_33 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$s v6 = v2_1;
        com.yunke.helper.script.aiimg.ByAi v3_1;
        com.yunke.helper.script.aiimg.ByAi v12_2;
        com.yunke.helper.script.aiimg.ByAi v3_12;
        Object v1_12 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_12);
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.b, "motorola")) {
                    if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), kotlin.random.Random.Default) >= 40) {
                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.d) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                            v6.a = this;
                            v6.d = 1;
                            if (this.T0(2000, v6) != v2_2) {
                                v3_1 = this;
                                v6.a = v3_1;
                                v6.d = 2;
                                v1_12 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v6);
                                if (v1_12 != v2_2) {
                                    if (((Boolean) v1_12).booleanValue()) {
                                        v6.a = v3_1;
                                        v6.d = 3;
                                        v1_12 = v3_1.a1(v6);
                                        if (v1_12 != v2_2) {
                                            if (((Boolean) v1_12).booleanValue()) {
                                                v6.a = 0;
                                                v6.d = 5;
                                                v1_12 = v3_1.f1(v6);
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
                                                v1_12 = v3_1.a1(v6);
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
                        if (this.T0(1500, v6) != v2_2) {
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
                                        if (v3_12.T0(2000, v6) != v2_2) {
                                            v6.a = v3_12;
                                            v6.d = 24;
                                            if (v3_12.J0(v6) != v2_2) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了我");
                                                v6.a = v3_12;
                                                v6.d = 27;
                                                v1_12 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v6);
                                                if (v1_12 != v2_2) {
                                                    if (((Boolean) v1_12).booleanValue()) {
                                                        v6.a = v3_12;
                                                        v6.d = 28;
                                                        v1_12 = v3_12.a1(v6);
                                                        if (v1_12 != v2_2) {
                                                            if (((Boolean) v1_12).booleanValue()) {
                                                                v6.a = 0;
                                                                v6.d = 30;
                                                                v1_12 = v3_12.f1(v6);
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
                                                                v1_12 = v3_12.a1(v6);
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
                                        if (v3_12.T0(2000, v6) != v2_2) {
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
                                                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 14;
                                                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.J0(v6) != v2_2) {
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
                                                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 18;
                                                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.J0(v6) != v2_2) {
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
                                                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 22;
                                                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.J0(v6) != v2_2) {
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
                                                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(2000, v6) != v2_2) {
                                                        v6.a = v3_12;
                                                        v6.d = 10;
                                                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.J0(v6) != v2_2) {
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
                v3_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 2:
                v3_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 3:
                v3_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 4:
                v3_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 6:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 7:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 8:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 9:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 10:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 11:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 12:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 13:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 14:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 15:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 16:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 17:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 18:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 19:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 20:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 21:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 22:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 23:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 24:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 25:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 26:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 27:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 28:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 29:
                v3_12 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.a);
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

    public static final synthetic Object u(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    private final Object u0(com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return this.v0(p1, p2);
    }

    public static final synthetic Object v(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object w(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u0(p1, p2);
    }

    private final Object w0(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$u)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$u(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$u) p14);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$u) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$u) p14).e = (v1_2 - -2147483648);
            }
        }
        Boolean v14_8;
        int v10_4;
        int v2_1;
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
                if (v14_8.T0(1000, v0_3) != v1_1) {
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
                                            if (v10_4.T0(1000, v0_3) != v1_1) {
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
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 2:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 3:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 4:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 5:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 6:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object x(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic Object y(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A0(p1);
    }

    public static final synthetic Object z(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B0(p1);
    }

    public static synthetic Object z0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.x0(p1, p2);
    }

    public final Object L0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a0) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a0) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$a0) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0 = v0_2.d;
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
                    if (v2_1.T0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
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
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b0) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b0) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$b0) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0 = v0_2.d;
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
                    if (v2_1.T0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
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

    public final void Q0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.b = p2;
        return;
    }

    public final void R0(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.d = p1;
        return;
    }

    public final void S0(int p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e = p1;
        return;
    }

    public final Object U0(String p7, com.yunke.repository.db.table.AppInstanceModel p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f0 v0_2;
        if (!(p9 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f0) p9);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f0) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$f0) p9).e = (v1_2 - -2147483648);
            }
        }
        String v7_3;
        String v7_1;
        Boolean v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (!android.text.TextUtils.isEmpty(p7)) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.c.clear();
                v0_2.a = this;
                v0_2.e = 1;
                v9_1 = this.W0(p7, p8, v0_2);
                if (v9_1 != v1_1) {
                    v7_1 = this;
                    boolean v8_1 = ((Boolean) v9_1).booleanValue();
                    v0_2.a = 0;
                    v0_2.b = v8_1;
                    v0_2.e = 2;
                    v9_1 = v7_1.T(v0_2);
                    if (v9_1 != v1_1) {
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
                v7_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v7_3 = v0_2.b;
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        if (!((Boolean) v9_1).booleanValue()) {
            if (v7_3 == null) {
                return "失败";
            } else {
                return "";
            }
        } else {
            return "失败";
        }
    }

    public final String a0()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.b;
    }

    public final Object d0(kotlin.coroutines.Continuation p36)
    {
        com.yunke.repository.model.TiktokSendActionModel v2_1;
        if (!(p36 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h(this, p36);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h) p36);
            Object v3_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h) p36).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h) p36).i = (v3_2 - -2147483648);
            }
        }
        int v4_2;
        String v11_4;
        Object v10_8;
        int v1_14;
        int v4_7;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v9_0;
        String v7_2;
        int v6_1;
        String v7_3;
        int v4_0;
        String v7_4;
        int v5_12;
        int v5_8;
        int v12_0;
        int v1_7 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v7_0 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v9_7 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                int v1_34 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                if ((v1_34 != 0) && (v1_34.length() != 0)) {
                    return v9_7;
                } else {
                    v2_1.a = this;
                    v2_1.b = v9_7;
                    v2_1.i = 1;
                    if (this.T0(2500, v2_1) != v3_1) {
                        v4_0 = v9_7;
                        v9_0 = this;
                        v2_1.a = v9_0;
                        v2_1.b = v4_0;
                        v2_1.i = 2;
                        if (com.yunke.helper.script.XhsExtensionGuestScript.a.X(v2_1) != v3_1) {
                            int v1_6 = com.yunke.rpa.api.By.a.D("头像,");
                            v2_1.a = v9_0;
                            v2_1.b = v4_0;
                            v2_1.i = 3;
                            v1_7 = v1_6.l0(3000, v2_1);
                            if (v1_7 != v3_1) {
                                int v13_0;
                                int v1_8 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                Object v10_5 = com.yunke.helper.script.Script.a;
                                String v11_0 = v10_5.n();
                                v12_0 = 0;
                                if (v1_8 == 0) {
                                    v13_0 = 0;
                                } else {
                                    v13_0 = 1;
                                }
                                int v14_0;
                                if (v1_8 == 0) {
                                    v14_0 = 0;
                                } else {
                                    v14_0 = v1_8.l();
                                }
                                StringBuilder v15_1 = new StringBuilder();
                                v15_1.append("userAvatarNode!=null ");
                                v15_1.append(v13_0);
                                v15_1.append(" bounds=");
                                v15_1.append(v14_0);
                                com.yunke.util.j.a(v11_0, v15_1.toString());
                                if (v1_8 != 0) {
                                    int v1_13 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v1_8.l().right, v1_8.l().top, com.blankj.utilcode.util.g1.d(), v1_8.l().bottom).m("TextView"), 0, 1, 0);
                                    int v5_4 = v10_5.n();
                                    if (v1_13 == 0) {
                                        v7_0 = 0;
                                    }
                                    Object v10_7 = new StringBuilder();
                                    v10_7.append("tvArray!=null ");
                                    v10_7.append(v7_0);
                                    com.yunke.util.j.a(v5_4, v10_7.toString());
                                    if ((v1_13 != 0) && (!v1_13.isEmpty())) {
                                        v7_2 = "";
                                        v10_8 = v1_13;
                                        v1_14 = v4_0;
                                        v4_2 = v1_13.size();
                                        if (v12_0 >= v4_2) {
                                            int v4_5 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                            v2_1.a = v9_0;
                                            v2_1.b = v1_14;
                                            v2_1.c = v7_2;
                                            v2_1.d = 0;
                                            v5_8 = 5;
                                            v2_1.i = 5;
                                            int v4_6 = v4_5.l0(2000, v2_1);
                                            if (v4_6 != v3_1) {
                                                v6_1 = v1_14;
                                                v1_7 = v4_6;
                                                v4_7 = v7_2;
                                                v7_3 = v9_0;
                                                int v1_18;
                                                int v1_15 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                if (v1_15 == 0) {
                                                    v1_18 = 0;
                                                } else {
                                                    int v1_16 = v1_15.Q0();
                                                    if (v1_16 == 0) {
                                                    } else {
                                                        int v1_17 = v1_16.substring(v5_8);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "this as java.lang.String).substring(startIndex)");
                                                        if (v1_17 == 0) {
                                                        } else {
                                                            v1_18 = kotlin.text.StringsKt.trim(v1_17).toString();
                                                        }
                                                    }
                                                }
                                                v6_1.setId(String.valueOf(v1_18));
                                                v6_1.setName(v4_7);
                                                v2_1.a = v6_1;
                                                v2_1.b = 0;
                                                v2_1.c = 0;
                                                v2_1.i = 6;
                                                if (v7_3.T0(1000, v2_1) != v3_1) {
                                                    return v6_1;
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            v2_1.a = v9_0;
                                            v2_1.b = v1_14;
                                            v2_1.c = v10_8;
                                            v2_1.d = v7_2;
                                            v2_1.e = v12_0;
                                            v2_1.f = v4_2;
                                            v2_1.i = 4;
                                            int v5_11 = v9_0.T(v2_1);
                                            if (v5_11 != v3_1) {
                                                v11_4 = v1_14;
                                                v1_7 = v5_11;
                                                v5_12 = v7_2;
                                                v7_4 = v12_0;
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v4_0;
                                    }
                                } else {
                                    return v4_0;
                                }
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        return v3_1;
                    }
                }
            case 1:
                v4_0 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                v4_0 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v4_0 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v4_2 = v2_1.f;
                v7_4 = v2_1.e;
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v9_2 = ((String) v2_1.d);
                v10_8 = ((java.util.List) v2_1.c);
                v11_4 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                int v12_7 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v5_12 = v9_2;
                v9_0 = v12_7;
                break;
            case 5:
                v4_7 = ((String) v2_1.c);
                v6_1 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.b);
                v7_3 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v5_8 = 5;
                break;
            case 6:
                com.yunke.repository.model.TiktokSendActionModel v2_4 = ((com.yunke.repository.model.TiktokSendActionModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                return v2_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (!((Boolean) v1_7).booleanValue()) {
            int v1_27;
            int v1_26 = com.yunke.helper.script.Script.a.n();
            int v12_3 = ((com.yunke.rpa.uni.UiObject) v10_8.get(v7_4)).Q0();
            int v13_4 = new StringBuilder();
            v13_4.append("tvArray[");
            v13_4.append(v7_4);
            v13_4.append("] ");
            v13_4.append(v12_3);
            v13_4.append(" ");
            com.yunke.util.j.a(v1_26, v13_4.toString());
            if (v7_4 != null) {
                v1_27 = v5_12;
            } else {
                v1_27 = ((com.yunke.rpa.uni.UiObject) v10_8.get(v7_4)).Q0();
            }
            v12_0 = (v7_4 + 1);
            v7_2 = v1_27;
            v1_14 = v11_4;
        } else {
            return v11_4;
        }
    }

    public final Object e1(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o0(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o0) p10);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o0) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$o0) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_1;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg v2_0 = v0_2.d;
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
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v0_2.a);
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
        return com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e;
    }

    public final Object v0(com.yunke.rpa.uni.UiObject p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$t)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$t(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$t) p7);
            String v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$t) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$t) p7).d = (v1_2 - -2147483648);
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

    public final Object x0(boolean p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$v)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$v(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$v) p22);
            int v3_11 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$v) p22).e;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$v) p22).e = (v3_11 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$v v6 = v2_1;
        int v3_9;
        String v4_13;
        int v22_1;
        int v10_0;
        int v7_8;
        String v1_14;
        String v1_5;
        String v4_10;
        int v5_5;
        int v3_2;
        int v3_12;
        int v7_6;
        String v1_4 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_2 = 0;
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = p21;
                v6.a = p21;
                v6.e = 1;
                if (this.T0(500, v6) != v2_2) {
                    int v3_17 = com.yunke.rpa.api.By.a.R0("安全限制").w0(1);
                    v6.a = v1_14;
                    v6.e = 2;
                    int v3_18 = v3_17.l0(1000, v6);
                    if (v3_18 != v2_2) {
                        v3_12 = v1_14;
                        v1_4 = v3_18;
                        if (((com.yunke.rpa.uni.UiObject) v1_4) == null) {
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到，安全限制");
                            String v1_3 = com.yunke.rpa.api.By.a.R0("知道了").w0(1);
                            v6.a = v3_12;
                            v6.e = 3;
                            v1_4 = v1_3.l0(500, v6);
                            if (v1_4 != v2_2) {
                                int v11_1 = v3_12;
                                int v3_1 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                if (v3_1 == 0) {
                                    v1_5 = 0;
                                    v22_1 = 1;
                                    v10_0 = 0;
                                    v3_2 = v11_1;
                                    if (v7_2 != 0) {
                                    } else {
                                        v4_10 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a;
                                        int v5_4 = com.yunke.rpa.api.By.a.z("知道了").w0(v22_1);
                                        v6.b = v4_10;
                                        v6.a = v3_2;
                                        v6.e = 7;
                                        v5_5 = v5_4.l0(500, v6);
                                        if (v5_5 != v2_2) {
                                            int v11_2 = v3_2;
                                            String v12_0 = v4_10;
                                            int v3_7 = ((com.yunke.rpa.uni.UiObject) v5_5);
                                            if (v3_7 == 0) {
                                                v7_6 = v1_5;
                                                if (v7_6 != 0) {
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到，知道了按钮");
                                                }
                                            } else {
                                                v6.b = v12_0;
                                                v6.a = v11_2;
                                                v6.e = 8;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 2, 0) != v2_2) {
                                                    v3_9 = v11_2;
                                                    v4_13 = v12_0;
                                                    v7_8 = 1;
                                                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.d = v7_8;
                                                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e = (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e + v7_8);
                                                    v6.b = v4_13;
                                                    v6.a = v3_9;
                                                    v6.e = 9;
                                                    if (v4_13.T0(10000, v6) != v2_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有限制，闲置10秒");
                                                        if (v3_9 == 0) {
                                                            v7_6 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v10_0, v10_0, 2, v1_5);
                                                            v6.b = v4_13;
                                                            v6.e = 10;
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
                                    v6.a = v11_1;
                                    v6.e = 4;
                                    v1_5 = 0;
                                    v22_1 = 1;
                                    v10_0 = 0;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_2 = v11_1;
                                        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.d = v22_1;
                                        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e = (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.e + 1);
                                        v6.a = v3_2;
                                        v6.e = 5;
                                        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.T0(10000, v6) != v2_2) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有限制，闲置10秒");
                                            if (v3_2 == 0) {
                                                v7_2 = kotlin.Unit.INSTANCE;
                                            } else {
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v10_0, v10_0, 2, v1_5);
                                                v6.a = v3_2;
                                                v6.e = 6;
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
                int v3_13 = v6.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = v3_13;
                break;
            case 2:
                v3_12 = v6.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_12 = v6.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_2 = v6.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_5 = 0;
                v22_1 = 1;
                v10_0 = 0;
                break;
            case 5:
                v3_2 = v6.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_5 = 0;
                v22_1 = 1;
                v10_0 = 0;
                break;
            case 6:
                v3_2 = v6.a;
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_5 = 0;
                v22_1 = 1;
                v10_0 = 0;
                break;
            case 7:
                v3_2 = v6.a;
                v4_10 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v5_5 = v1_4;
                v1_5 = 0;
                v10_0 = 0;
                break;
            case 8:
                v3_9 = v6.a;
                v4_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_5 = 0;
                v7_8 = 1;
                v10_0 = 0;
                break;
            case 9:
                v3_9 = v6.a;
                v4_13 = ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_5 = 0;
                v10_0 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final boolean y0()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.d;
    }
}
