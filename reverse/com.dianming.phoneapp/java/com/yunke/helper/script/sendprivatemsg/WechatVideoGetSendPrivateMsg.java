package com.yunke.helper.script.sendprivatemsg;
public final class WechatVideoGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState c;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState d;
    private static java.util.List e;
    private static com.yunke.repository.model.TiktokSendActionModel f;
    private static boolean g;
    private static int h;
    private static int i;
    public static final int j;

    static WechatVideoGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.c = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.d = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.j = 8;
        return;
    }

    private WechatVideoGetSendPrivateMsg()
    {
        return;
    }

    static synthetic boolean A(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        return p0.z(p1, p2, p3, p4);
    }

    private final boolean B()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入发现列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入发现列表页");
        int v0_5 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_5.q("TextView").n0("发现").w0(1).P(1000);
        if (v1_4 != null) {
            v1_4.q0();
            v0_5.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean C()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入打招呼消息列表");
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.c);
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h = 0;
        while (!this.b()) {
            com.yunke.rpa.api.By.a.P0(1000);
            String v5_3 = 1;
            if (!this.t()) {
                boolean v2_3 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v2_3.n(), "进入");
                com.yunke.rpa.uni.UiObject v6_1 = this.c();
                if (v6_1 != null) {
                    int v7_1 = v6_1.p();
                    boolean v2_16 = v2_3.n();
                    int v8_4 = new StringBuilder();
                    v8_4.append("进入消息列表---");
                    v8_4.append(v7_1);
                    com.yunke.util.j.a(v2_16, v8_4.toString());
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                    boolean v2_10 = 0;
                    while (v2_10 < v7_1) {
                        if (!this.b()) {
                            int v17_0;
                            int v8_8 = v6_1.o(v2_10);
                            if (v8_8 != 0) {
                                if (v8_8.isVisibleToUser()) {
                                    com.yunke.helper.script.Script v9_2 = com.yunke.helper.script.Script.a;
                                    com.yunke.rpa.api.By v10_0 = v9_2.n();
                                    java.util.List v11_1 = new StringBuilder();
                                    v11_1.append("进入打招呼消息列表---index---");
                                    v11_1.append(v2_10);
                                    v11_1.append("---");
                                    v11_1.append(v7_1);
                                    v11_1.append("---");
                                    com.yunke.util.j.a(v10_0, v11_1.toString());
                                    com.yunke.rpa.api.By v10_1 = com.yunke.rpa.api.By.a;
                                    java.util.List v11_6 = v8_8.I(v10_1.q("android.widget.TextView").w0(v5_3));
                                    if ((v11_6 != null) && (!v11_6.isEmpty())) {
                                        String v13_0;
                                        String v13_5 = v8_8.N(v10_1.X("com.tencent.mm:id/civ").w0(v5_3));
                                        String v14 = "";
                                        if (v13_5 == null) {
                                            v13_0 = "";
                                        } else {
                                            v13_0 = v13_5.Q0();
                                        }
                                        int v15_4;
                                        int v15_1 = v8_8.N(v10_1.X("com.tencent.mm:id/o_4").w0(v5_3));
                                        if (v15_1 == 0) {
                                            v15_4 = 0;
                                        } else {
                                            int v15_3 = kotlin.text.StringsKt.toIntOrNull(v15_1.Q0());
                                            if (v15_3 == 0) {
                                            } else {
                                                v15_4 = v15_3.intValue();
                                            }
                                        }
                                        if (android.text.TextUtils.isEmpty(v13_0)) {
                                            if (v11_6.size() < 4) {
                                                if (v11_6.size() < 2) {
                                                    if (v11_6.size() == 1) {
                                                        v13_0 = ((com.yunke.rpa.uni.UiObject) v11_6.get(0)).Q0();
                                                    }
                                                } else {
                                                    v13_0 = ((com.yunke.rpa.uni.UiObject) v11_6.get(0)).Q0();
                                                    v14 = ((com.yunke.rpa.uni.UiObject) v11_6.get(1)).Q0();
                                                }
                                            } else {
                                                int v3_11 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v11_6.get(0)).Q0());
                                                if (v3_11 == 0) {
                                                    v15_4 = 0;
                                                } else {
                                                    v15_4 = v3_11.intValue();
                                                }
                                                v13_0 = ((com.yunke.rpa.uni.UiObject) v11_6.get(1)).Q0();
                                                v14 = ((com.yunke.rpa.uni.UiObject) v11_6.get(2)).Q0();
                                            }
                                        }
                                        int v3_17 = v9_2.n();
                                        String v4_7 = new StringBuilder();
                                        v4_7.append("进入打招呼消息列表---nameStr==---");
                                        v4_7.append(v13_0);
                                        v4_7.append("---");
                                        v4_7.append(v14);
                                        v4_7.append("---");
                                        com.yunke.util.j.a(v3_17, v4_7.toString());
                                        if ((v15_4 > 0) && (!android.text.TextUtils.isEmpty(v13_0))) {
                                            com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h = 0;
                                            int v3_19 = v9_2.n();
                                            String v4_10 = new StringBuilder();
                                            v4_10.append("进入消息列表---==--");
                                            v4_10.append(v2_10);
                                            v4_10.append("--");
                                            v4_10.append(v15_4);
                                            v4_10.append("--");
                                            v4_10.append(v13_0);
                                            com.yunke.util.j.a(v3_19, v4_10.toString());
                                            v8_8.p0();
                                            v10_1.P0(1000);
                                            int v3_21 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                            v3_21.setType("message_reply_wechat_video");
                                            String v4_13 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
                                            if (v4_13 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                v4_13 = 0;
                                            }
                                            v3_21.setThirdUserId(v4_13.getId());
                                            String v4_15 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
                                            if (v4_15 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                v4_15 = 0;
                                            }
                                            v3_21.setThirdUserNickName(v4_15.getName());
                                            this.z(0, v3_21, v15_4, v13_0);
                                            if (!this.b()) {
                                                this.l();
                                                if (v2_10 != (v7_1 - 1)) {
                                                    v17_0 = 1;
                                                } else {
                                                    if (this.r(v6_1)) {
                                                        break;
                                                    }
                                                    return 1;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            int v3_24 = (v7_1 - 1);
                                            if ((v2_10 != v3_24) && (v2_10 < v3_24)) {
                                                int v3_25 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h;
                                                if (v3_25 <= 20) {
                                                    v17_0 = 1;
                                                    com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h = (v3_25 + 1);
                                                } else {
                                                    com.yunke.util.j.a(v9_2.n(), "进入消息列表---退出");
                                                    return 1;
                                                }
                                            } else {
                                                if (this.r(v6_1)) {
                                                    break;
                                                }
                                                com.yunke.util.j.a(v9_2.n(), "进入消息列表---没有需要获取的好友");
                                                return 1;
                                            }
                                        }
                                    } else {
                                        v17_0 = v5_3;
                                        if (v2_10 == (v7_1 - 1)) {
                                            if (this.r(v6_1)) {
                                                break;
                                            }
                                            return v17_0;
                                        }
                                    }
                                } else {
                                    if (v2_10 != (v7_1 - 1)) {
                                        v17_0 = v5_3;
                                    } else {
                                        if (this.r(v6_1)) {
                                            break;
                                        }
                                        return v5_3;
                                    }
                                }
                            } else {
                                if (v2_10 != (v7_1 - 1)) {
                                } else {
                                    if (this.r(v6_1)) {
                                        break;
                                    }
                                    return v5_3;
                                }
                            }
                            v2_10++;
                            v5_3 = v17_0;
                        } else {
                            return 0;
                        }
                    }
                    if (!this.b()) {
                        com.yunke.rpa.api.By.a.P0(1000);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final boolean D()
    {
        com.yunke.rpa.uni.UiObject v1_2;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0.q("android.widget.TextView").n0("视频号").w0(1).P(1000);
        kotlin.Unit v5 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_1.p0();
            v1_2 = kotlin.Unit.INSTANCE;
        }
        if (v1_2 != null) {
            v0.P0(2000);
            com.yunke.rpa.uni.UiObject v1_8 = v0.q("android.widget.ImageView").v("个人中心").w0(1).P(1000);
            if (v1_8 != null) {
                v1_8.p0();
                v5 = kotlin.Unit.INSTANCE;
            }
            if (v5 != null) {
                v0.P0(1000);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4)
    {
        java.util.List v0_0 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next()).getThirdFriendNickName(), p4.getThirdFriendNickName())) {
                    return;
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.add(p4);
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.i;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.i = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final com.yunke.rpa.uni.UiObject c()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        com.yunke.rpa.uni.UiObject v0_1 = v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            com.yunke.rpa.uni.UiObject v0_3;
            int v3_1 = v0_1.size();
            if (v3_1 == 1) {
                v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(0));
            } else {
                if (v3_1 == 2) {
                    v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(1));
                } else {
                    v0_3 = 0;
                }
            }
            if (v0_3 != null) {
                return v0_3;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel d()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v0_1 = com.yunke.rpa.api.By.a;
        String v2_9 = v0_1.q("TextView").n0("我").w0(1).P(200);
        if (v2_9 != null) {
            v2_9.q0();
        }
        v0_1.P0(1000);
        String v2_10 = com.blankj.utilcode.util.g1.i();
        String v1_14 = v0_1.q("TextView").r0("微信号").P(1000);
        if ((v1_14 != null) && (!android.text.TextUtils.isEmpty(v1_14.getText()))) {
            String v8_5 = com.yunke.helper.script.Script.a;
            StringBuilder v9_2 = v8_5.n();
            String v10_1 = v1_14.Q0();
            String v11_1 = new StringBuilder();
            v11_1.append("----微信号：");
            v11_1.append(v10_1);
            com.yunke.util.j.a(v9_2, v11_1.toString());
            StringBuilder v9_5 = String.valueOf(v1_14.getText()).substring(4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "this as java.lang.String).substring(startIndex)");
            String v10_5 = v8_5.n();
            String v11_3 = new StringBuilder();
            v11_3.append("substring---");
            v11_3.append(v9_5);
            com.yunke.util.j.a(v10_5, v11_3.toString());
            String v10_6 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
            if (v10_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v10_6 = 0;
            }
            v10_6.setId(v9_5);
            String v1_18 = v0_1.q("android.view.View").h(0, 0, v2_10, v1_14.l().top).P(100);
            if (v1_18 != null) {
                String v2_12 = v8_5.n();
                String v8_0 = v1_18.getText();
                StringBuilder v9_1 = new StringBuilder();
                v9_1.append("---text---");
                v9_1.append(v8_0);
                com.yunke.util.j.a(v2_12, v9_1.toString());
                String v2_0 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
                if (v2_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_0 = 0;
                }
                v2_0.setName(v1_18.Q0());
            }
        }
        String v1_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v1_1 = 0;
        }
        if (android.text.TextUtils.isEmpty(v1_1.getName())) {
            String v1_4 = com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "ID_MY_PAGE_REMARK_8056");
            String v1_7 = v0_1.X(v1_4).w0(1).P(1000);
            if (v1_7 != null) {
                String v2_3 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
                if (v2_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_3 = 0;
                }
                v2_3.setName(v1_7.Q0());
                String v2_5 = com.yunke.helper.script.Script.a.n();
                String v1_9 = v1_7.getText();
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("---text--id===");
                v3_2.append(v1_9);
                com.yunke.util.j.a(v2_5, v3_2.toString());
            }
        }
        v0_1.P0(1000);
        com.yunke.repository.model.TiktokSendActionModel v0_2 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
        if (v0_2 != null) {
            return v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final String e(String p3)
    {
        if ((p3 != null) && (!android.text.TextUtils.isEmpty(p3))) {
            switch (p3.hashCode()) {
                case -1096412348:
                    if (!p3.equals("文件传输助手")) {
                    }
                    break;
                case -766542363:
                    if (!p3.equals("QQ邮箱提醒")) {
                    }
                    break;
                case -602220983:
                    if (!p3.equals("视频号团队")) {
                    }
                    break;
                case 20680236:
                    if (!p3.equals("公众号")) {
                    }
                    break;
                case 26029379:
                    if (!p3.equals("服务号")) {
                    }
                    break;
                case 750080176:
                    if (!p3.equals("微信团队")) {
                    }
                    break;
                case 750175420:
                    if (!p3.equals("微信支付")) {
                    }
                    break;
                case 750252042:
                    if (!p3.equals("微信游戏")) {
                    }
                    break;
                case 1022781436:
                    if (!p3.equals("腾讯新闻")) {
                    }
                    break;
                default:
            }
            return p3;
        }
        return "";
    }

    private final boolean f(com.yunke.repository.db.table.AppInstanceModel p7)
    {
        int v3_2;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        int v3_1 = v0.q("android.widget.TextView").n0("私信").w0(1).P(1000);
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_1.p0();
            v3_2 = kotlin.Unit.INSTANCE;
        }
        if (v3_2 != 0) {
            v0.P0(1000);
            this.o(p7, 1);
            this.m(0);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean g(String p36, int p37, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p38)
    {
        int v9;
        int v2_0 = p38;
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.w(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.d);
        if (p37 <= 10) {
            v9 = p37;
        } else {
            v9 = 10;
        }
        int v10_0 = 0;
        int v11_0 = 1;
        boolean v1_0 = 0;
        int v3_4 = 1;
        while(true) {
            int v4_1 = com.yunke.rpa.api.By.a;
            int v5_8 = v4_1.X("com.tencent.mm:id/bp0").w0(v11_0).P(2000);
            if (v5_8 == 0) {
                int v4_18 = v4_1.q("androidx.recyclerview.widget.RecyclerView").w0(v11_0).F(2000);
                if ((v4_18 == 0) || (v4_18.isEmpty())) {
                    break;
                }
                v5_8 = ((com.yunke.rpa.uni.UiObject) v4_18.get((v4_18.size() - v11_0)));
                int v6_5 = com.yunke.helper.script.Script.a.n();
                int v4_19 = v4_18.size();
                int v7_11 = new StringBuilder();
                v7_11.append("详情页聊天列表=");
                v7_11.append(v4_19);
                v7_11.append("==");
                com.yunke.util.j.a(v6_5, v7_11.toString());
            }
            int v12 = v5_8;
            int v13 = (v12.p() - v11_0);
            while (-1 < v13) {
                if (!this.b()) {
                    int v4_26 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                    if (!v4_26.j(v2_0, v1_0)) {
                        int v11_6;
                        int v2_1;
                        int v14 = (v1_0 + 1);
                        boolean v1_21 = v12.o(v13);
                        if (v1_21) {
                            if (v1_21.isVisibleToUser()) {
                                int v5_22 = com.yunke.rpa.api.By.a;
                                if (v1_21.N(v5_22.q("android.widget.ImageView").v("图片")) == null) {
                                    int v8_0;
                                    int v6_10 = v1_21.N(v5_22.q("android.widget.ImageView").x("头像").w0(v11_0));
                                    int v7_0 = com.yunke.helper.script.Script.a.n();
                                    if (v6_10 != 0) {
                                        v8_0 = v10_0;
                                    } else {
                                        v8_0 = v11_0;
                                    }
                                    int v10_2;
                                    String v15_1 = new StringBuilder();
                                    v15_1.append("photoView===");
                                    v15_1.append(v8_0);
                                    com.yunke.util.j.a(v7_0, v15_1.toString());
                                    int v6_0 = this.i(v6_10);
                                    if (v4_26.i(v6_0, v2_0, v9)) {
                                        v10_2 = v3_4;
                                    } else {
                                        v10_2 = 0;
                                    }
                                    boolean v1_1 = v1_21.I(v5_22.q("android.widget.TextView"));
                                    if ((v1_1) && (!v1_1.isEmpty())) {
                                        int v3_3 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel;
                                        v3_3(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                        int v4_2 = v1_1.size();
                                        int v5_2 = new java.util.ArrayList();
                                        int v7_1 = 0;
                                        while (v7_1 < v4_2) {
                                            v5_2.add(((com.yunke.rpa.uni.UiObject) v1_1.get(v7_1)).Q0());
                                            v7_1++;
                                        }
                                        if (!v5_2.isEmpty()) {
                                            v5_2.remove(v2_0.getThirdFriendNickName());
                                        }
                                        boolean v1_6;
                                        int v4_5 = com.yunke.helper.script.Script.a;
                                        int v7_2 = v4_5.n();
                                        int v8_2 = v2_0.getThirdFriendNickName();
                                        String v15_4 = com.yunke.util.GsonUtils.a.d(v5_2);
                                        int v11_2 = new StringBuilder();
                                        int v16_1 = v1_1;
                                        v11_2.append("移除之后----");
                                        v11_2.append(v8_2);
                                        v11_2.append("--getMsgList--");
                                        v11_2.append(v15_4);
                                        com.yunke.util.j.a(v7_2, v11_2.toString());
                                        int v7_3 = "";
                                        if (v5_2.isEmpty()) {
                                            v1_6 = "";
                                        } else {
                                            int v5_6;
                                            if (v5_2.size() != 1) {
                                                if (v5_2.size() != 3) {
                                                    v7_3 = ((String) v5_2.get(1));
                                                    v1_6 = ((String) v5_2.get(0));
                                                    int v4_6 = v4_5.n();
                                                    int v5_9 = v16_1.size();
                                                    int v11_5 = new StringBuilder();
                                                    v11_5.append("getPrivateMsgAll---4444444----");
                                                    v11_5.append(v7_3);
                                                    v11_5.append("--");
                                                    v11_5.append(v1_6);
                                                    v11_5.append("---");
                                                    v11_5.append(v5_9);
                                                    v11_5.append("---");
                                                    com.yunke.util.j.a(v4_6, v11_5.toString());
                                                    if (android.text.TextUtils.isEmpty(v7_3)) {
                                                        v2_1 = 1;
                                                        v11_6 = 0;
                                                    } else {
                                                        v11_6 = 0;
                                                        if (kotlin.text.StringsKt.contains$default(v7_3, "撤回了一条消息", 0, 2, 0)) {
                                                            v2_1 = 1;
                                                        } else {
                                                            if (!kotlin.text.StringsKt.contains$default(v7_3, "请注意核实对方身份", 0, 2, 0)) {
                                                                v3_3.setContent(v7_3);
                                                                v3_3.setTime(v1_6);
                                                                boolean v1_13 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                                                if (!v1_13.k(v6_0, v10_2)) {
                                                                    if (!v1_13.l(v2_0)) {
                                                                        v11_6 = 0;
                                                                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_13, v2_0, v3_3, v6_0, 1, 0, 16, 0);
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_13, v2_0, v3_3, 0, 0, 0, 28, 0);
                                                                    v11_6 = 0;
                                                                }
                                                                if (v13 != 0) {
                                                                    v2_1 = 1;
                                                                    v3_4 = v10_2;
                                                                    v13--;
                                                                    v10_0 = v11_6;
                                                                    v1_0 = v14;
                                                                    v11_0 = v2_1;
                                                                    v2_0 = p38;
                                                                } else {
                                                                    if (this.k(v12)) {
                                                                        v2_1 = 1;
                                                                        v3_4 = v10_2;
                                                                        v1_0 = v14;
                                                                        v10_0 = v11_6;
                                                                        v11_0 = v2_1;
                                                                        v2_0 = p38;
                                                                    } else {
                                                                        return 1;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (v13 != 0) {
                                                    } else {
                                                        if (!this.k(v12)) {
                                                            return v2_1;
                                                        }
                                                    }
                                                } else {
                                                    v7_3 = ((String) v5_2.get(1));
                                                    v5_6 = ((String) v5_2.get(2));
                                                }
                                            } else {
                                                v5_6 = ((String) v5_2.get(0));
                                            }
                                            v1_6 = v7_3;
                                            v7_3 = v5_6;
                                        }
                                    } else {
                                        v2_1 = v11_0;
                                        v11_6 = 0;
                                        if (v13 != 0) {
                                        } else {
                                            if (!this.k(v12)) {
                                                return v2_1;
                                            }
                                        }
                                    }
                                } else {
                                    if (v13 != 0) {
                                        v2_1 = v11_0;
                                        v11_6 = v10_0;
                                    } else {
                                        if (!this.k(v12)) {
                                            return v11_0;
                                        }
                                    }
                                }
                            } else {
                                if (v13 != 0) {
                                } else {
                                    if (!this.k(v12)) {
                                        return v11_0;
                                    }
                                }
                            }
                        } else {
                            if (v13 != 0) {
                            } else {
                                if (!this.k(v12)) {
                                    return v11_0;
                                }
                            }
                        }
                        v2_1 = v11_0;
                        v1_0 = v14;
                        v11_6 = v10_0;
                    } else {
                        return v11_0;
                    }
                } else {
                    return v10_0;
                }
            }
            v2_1 = v11_0;
        }
        return v10_0;
    }

    private final boolean h(com.yunke.repository.db.table.AppInstanceModel p7)
    {
        int v1_2;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        int v1_1 = v0.q("android.widget.TextView").n0("视频号私信").w0(1).P(1000);
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_1.p0();
            v1_2 = kotlin.Unit.INSTANCE;
        }
        if (v1_2 != 0) {
            v0.P0(1000);
            this.o(p7, 0);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean i(com.yunke.rpa.uni.UiObject p3)
    {
        if (p3 != 0) {
            if (p3.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean k(com.yunke.rpa.uni.UiObject p7)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.r(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a, p7, com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.d, 0, 4, 0);
    }

    private final boolean l()
    {
        int v1 = 0;
        while (!this.b()) {
            int v2_2 = com.yunke.rpa.api.By.a;
            v2_2.P0(1000);
            if (v2_2.q("android.widget.TextView").n0("打招呼消息").w0(1).P(1000) == null) {
                v1++;
                v2_2.f();
                v2_2.P0(1000);
                if (v1 >= 10) {
                    return 0;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final boolean m(boolean p8)
    {
        int v1 = 0;
        do {
            int v2_0 = com.yunke.rpa.api.By.a;
            v2_0.P0(1000);
            if (!this.b()) {
                int v6_0;
                com.yunke.rpa.uni.BySelector vtmp2 = v2_0.q("android.widget.TextView");
                if (!p8) {
                    v6_0 = "视频号私信";
                } else {
                    v6_0 = "私信";
                }
                if (vtmp2.n0(v6_0).w0(1).P(1000) == null) {
                    v1++;
                    v2_0.f();
                    v2_0.P0(1000);
                    int v2_2 = com.yunke.helper.script.Script.a.n();
                    String v3_1 = new StringBuilder();
                    v3_1.append("返回次数");
                    v3_1.append(v1);
                    com.yunke.util.j.a(v2_2, v3_1.toString());
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } while(v1 < 10);
        return 0;
    }

    private final void n(java.util.List p5)
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, p5, 0, 2, 0);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        String v5_1 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("发送内容实体---");
        v1_2.append(v5_1);
        com.yunke.util.j.a(v0_2, v1_2.toString());
        return;
    }

    private final boolean o(com.yunke.repository.db.table.AppInstanceModel p39, boolean p40)
    {
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.b);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
        boolean v2_0 = 0;
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h = 0;
        com.yunke.repository.db.table.AppInstanceModel v3_0 = 0;
        while (!this.b()) {
            com.yunke.rpa.api.By.a.P0(1700);
            int v5_19 = 1;
            if (!this.t()) {
                boolean v4_3 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v4_3.n(), "进入");
                com.yunke.rpa.uni.UiObject v6_1 = this.c();
                if (v6_1 != null) {
                    int v7_1 = v6_1.p();
                    boolean v4_4 = v4_3.n();
                    String v8_10 = new StringBuilder();
                    v8_10.append("进入消息列表---");
                    v8_10.append(v7_1);
                    com.yunke.util.j.a(v4_4, v8_10.toString());
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                    boolean v4_6 = v2_0;
                    while (v4_6 < v7_1) {
                        if (!this.b()) {
                            int v18;
                            int v17_0;
                            long v10_5 = v6_1.o(v4_6);
                            if (v10_5 != 0) {
                                if (v10_5.isVisibleToUser()) {
                                    StringBuilder v11_12 = v10_5.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v5_19));
                                    if ((v11_12 != null) && (!v11_12.isEmpty())) {
                                        boolean v12_6 = v11_12.size();
                                        String v13_2 = v2_0;
                                        while (v13_2 < v12_6) {
                                            int v14_6 = com.yunke.helper.script.Script.a.n();
                                            int v15_7 = v11_12.size();
                                            String v8_11 = ((com.yunke.rpa.uni.UiObject) v11_12.get(v13_2)).Q0();
                                            com.yunke.repository.model.TiktokSendActionModel v9_11 = new StringBuilder();
                                            v9_11.append("baseTextView====");
                                            v9_11.append(v15_7);
                                            v9_11.append("----");
                                            v9_11.append(v13_2);
                                            v9_11.append("----");
                                            v9_11.append(v8_11);
                                            com.yunke.util.j.a(v14_6, v9_11.toString());
                                            v13_2++;
                                        }
                                        String v8_2;
                                        boolean v2_27 = com.yunke.rpa.api.By.a;
                                        String v8_17 = v10_5.N(v2_27.X("com.tencent.mm:id/civ").w0(v5_19));
                                        com.yunke.repository.model.TiktokSendActionModel v9_2 = "";
                                        if (v8_17 == null) {
                                            v8_2 = "";
                                        } else {
                                            v8_2 = v8_17.Q0();
                                        }
                                        boolean v12_0;
                                        boolean v12_10 = v10_5.N(v2_27.X("com.tencent.mm:id/o_4").w0(v5_19));
                                        if (!v12_10) {
                                            v12_0 = 0;
                                        } else {
                                            boolean v12_12 = kotlin.text.StringsKt.toIntOrNull(v12_10.Q0());
                                            if (!v12_12) {
                                            } else {
                                                v12_0 = v12_12.intValue();
                                            }
                                        }
                                        StringBuilder v11_0;
                                        String v13_0 = com.yunke.helper.script.Script.a;
                                        int v14_0 = v13_0.n();
                                        int v15_1 = new StringBuilder();
                                        v15_1.append("id===-----");
                                        v15_1.append(v8_2);
                                        v15_1.append("=====");
                                        v15_1.append(v12_0);
                                        com.yunke.util.j.a(v14_0, v15_1.toString());
                                        if (!android.text.TextUtils.isEmpty(v8_2)) {
                                            int v5_5 = new StringBuilder();
                                            v5_5.append(v8_2);
                                            v5_5.append("");
                                            v11_0 = v5_5.toString();
                                        } else {
                                            if (v11_12.size() < 4) {
                                                if (v11_12.size() < 2) {
                                                    if (v11_12.size() != 1) {
                                                        v11_0 = "";
                                                    } else {
                                                        v8_2 = ((com.yunke.rpa.uni.UiObject) v11_12.get(0)).Q0();
                                                        v11_0 = v8_2;
                                                    }
                                                } else {
                                                    v8_2 = ((com.yunke.rpa.uni.UiObject) v11_12.get(0)).Q0();
                                                    v9_2 = ((com.yunke.rpa.uni.UiObject) v11_12.get(1)).Q0();
                                                    StringBuilder v11_2 = new StringBuilder();
                                                    v11_2.append(v8_2);
                                                    v11_2.append(v9_2);
                                                    v11_0 = v11_2.toString();
                                                }
                                            } else {
                                                int v5_17;
                                                int v5_16 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v11_12.get(0)).Q0());
                                                if (v5_16 == 0) {
                                                    v5_17 = 0;
                                                } else {
                                                    v5_17 = v5_16.intValue();
                                                }
                                                v8_2 = ((com.yunke.rpa.uni.UiObject) v11_12.get(1)).Q0();
                                                v9_2 = ((com.yunke.rpa.uni.UiObject) v11_12.get(2)).Q0();
                                                StringBuilder v11_5 = ((com.yunke.rpa.uni.UiObject) v11_12.get(0)).Q0();
                                                boolean v12_3 = new StringBuilder();
                                                v12_3.append(v11_5);
                                                v12_3.append(v8_2);
                                                v12_3.append(v9_2);
                                                v11_0 = v12_3.toString();
                                                v12_0 = v5_17;
                                            }
                                        }
                                        int v5_18 = v13_0.n();
                                        int v15_5 = new StringBuilder();
                                        v15_5.append("进入消息列表---index---");
                                        v15_5.append(v4_6);
                                        v15_5.append("---");
                                        v15_5.append(v7_1);
                                        v18 = v3_0;
                                        v15_5.append("--number==");
                                        v15_5.append(v12_0);
                                        v15_5.append("-");
                                        v15_5.append(v8_2);
                                        v15_5.append("---");
                                        v15_5.append(v9_2);
                                        v15_5.append("--");
                                        v15_5.append(v11_0);
                                        com.yunke.util.j.a(v5_18, v15_5.toString());
                                        com.yunke.repository.model.TiktokSendActionModel v9_8 = 0;
                                        if ((!kotlin.text.StringsKt.contains$default(v11_0, "打招呼消息", 0, 2, 0)) || (v18 != 0)) {
                                            if ((v12_0) && ((!android.text.TextUtils.isEmpty(v8_2)) && (!android.text.TextUtils.isEmpty(this.e(v8_2))))) {
                                                com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h = 0;
                                                int v5_25 = v13_0.n();
                                                StringBuilder v11_7 = new StringBuilder();
                                                v11_7.append("进入消息列表---==--");
                                                v11_7.append(v4_6);
                                                v11_7.append("--");
                                                v11_7.append(v12_0);
                                                v11_7.append("--");
                                                v11_7.append(v8_2);
                                                com.yunke.util.j.a(v5_25, v11_7.toString());
                                                v10_5.p0();
                                                v2_27.P0(1000);
                                                boolean v2_2 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                v2_2.setType("message_reply_wechat_video");
                                                com.yunke.repository.db.table.AppInstanceModel v3_6 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
                                                if (v3_6 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                    v3_6 = 0;
                                                }
                                                v2_2.setThirdUserId(v3_6.getId());
                                                com.yunke.repository.db.table.AppInstanceModel v3_8 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.f;
                                                if (v3_8 != null) {
                                                    v9_8 = v3_8;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                }
                                                v2_2.setThirdUserNickName(v9_8.getName());
                                                this.z(p39, v2_2, v12_0, v8_2);
                                                if (!this.b()) {
                                                    this.m(p40);
                                                    if (v4_6 != (v7_1 - 1)) {
                                                        v17_0 = 1;
                                                        v4_6++;
                                                        v5_19 = v17_0;
                                                        v3_0 = v18;
                                                        v2_0 = 0;
                                                    } else {
                                                        if (this.s(v6_1)) {
                                                            int v17_3 = v18;
                                                            if (!this.b()) {
                                                                com.yunke.rpa.api.By.a.P0(1000);
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                v2_0 = 0;
                                                                v3_0 = v17_3;
                                                            } else {
                                                                return 0;
                                                            }
                                                            return v2_0;
                                                        } else {
                                                            return 1;
                                                        }
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                boolean v2_6 = (v7_1 - 1);
                                                if ((v4_6 != v2_6) && (v4_6 < v2_6)) {
                                                    boolean v2_7 = com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h;
                                                    if (v2_7 <= 20) {
                                                        v17_0 = 1;
                                                        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.h = (v2_7 + 1);
                                                    } else {
                                                        com.yunke.util.j.a(v13_0.n(), "进入消息列表---退出");
                                                    }
                                                } else {
                                                    if (this.s(v6_1)) {
                                                    } else {
                                                        return 1;
                                                    }
                                                }
                                            }
                                        } else {
                                            v10_5.p0();
                                            v2_27.P0(2000);
                                            this.C();
                                            if (!this.t()) {
                                                com.yunke.util.j.a(v13_0.n(), "从打招呼列表返回");
                                                this.m(p40);
                                                if (v4_6 != (v7_1 - 1)) {
                                                    v17_0 = 1;
                                                    v18 = 1;
                                                } else {
                                                    if (this.s(v6_1)) {
                                                        v17_3 = 1;
                                                    } else {
                                                        com.yunke.util.j.a(v13_0.n(), "从打招呼列表返回-----11111");
                                                    }
                                                }
                                            } else {
                                                return 1;
                                            }
                                        }
                                        return 1;
                                    } else {
                                        v18 = v3_0;
                                        v17_0 = v5_19;
                                        if (v4_6 == (v7_1 - 1)) {
                                            if (this.s(v6_1)) {
                                            } else {
                                                return v17_0;
                                            }
                                        }
                                    }
                                } else {
                                    if (v4_6 != (v7_1 - 1)) {
                                        v18 = v3_0;
                                        v17_0 = v5_19;
                                    } else {
                                        if (this.s(v6_1)) {
                                            break;
                                        }
                                        return v5_19;
                                    }
                                }
                            } else {
                                if (v4_6 != (v7_1 - 1)) {
                                } else {
                                    if (this.s(v6_1)) {
                                        break;
                                    }
                                    return v5_19;
                                }
                            }
                        } else {
                            return v2_0;
                        }
                    }
                    v18 = v3_0;
                } else {
                    return v2_0;
                }
            } else {
                return 1;
            }
        }
        return v2_0;
    }

    static synthetic boolean p(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.o(p1, p2);
    }

    private final void q()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean r(com.yunke.rpa.uni.UiObject p4)
    {
        boolean v4_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.x(p4, com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.c);
        com.yunke.rpa.api.By.a.P0(1300);
        return v4_1;
    }

    private final boolean s(com.yunke.rpa.uni.UiObject p4)
    {
        boolean v4_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.x(p4, com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.b);
        com.yunke.rpa.api.By.a.P0(1300);
        return v4_1;
    }

    private final boolean t()
    {
        if (!com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.isEmpty()) {
            int v1_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.size() >= v1_1.h0()) {
                boolean v0_3 = new java.util.ArrayList();
                v0_3.addAll(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e);
                com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.clear();
                this.n(v0_3);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_7 = v1_1.E1("message_reply_wechat_video");
                if (v0_7) {
                    com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.g = 1;
                }
                return v0_7;
            }
        }
        return 0;
    }

    public static synthetic boolean w(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.v(p1, p2);
    }

    private final boolean x(String p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        this.q();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p8);
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.clear();
        if (!this.b()) {
            if (p9 == null) {
                com.yunke.helper.util.g.Q(com.yunke.helper.UiApp.mContext);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
                boolean v8_8 = com.yunke.rpa.api.By.a;
                v8_8.P0(2000);
                if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                    v8_8.P0(2000);
                }
            }
            boolean v8_9 = com.yunke.helper.script.util.WechatScriptUtil.a;
            if (v8_9.Z()) {
                if (!this.b()) {
                    int v1_4 = com.yunke.rpa.api.By.a;
                    v1_4.P0(3000);
                    if (!this.b()) {
                        String v4_2;
                        if (p9 == null) {
                            v4_2 = 0;
                        } else {
                            v4_2 = p9.getIndex();
                        }
                        if (com.yunke.helper.script.util.WechatScriptUtil.j0(v8_9, v4_2, 0, 2, 0)) {
                            if (!this.b()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                if (!android.text.TextUtils.isEmpty(this.d().getId())) {
                                    if (!this.b()) {
                                        if ((this.B()) || (this.B())) {
                                            if (!this.b()) {
                                                if (this.D()) {
                                                    if (v1_4.q("android.widget.TextView").n0("私信").w0(1).P(1000) != null) {
                                                        this.f(p9);
                                                        if (!this.b()) {
                                                            if (!this.t()) {
                                                                this.h(p9);
                                                            } else {
                                                                return 1;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        this.h(p9);
                                                    }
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
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                boolean v8_5 = com.yunke.rpa.api.By.a;
                v8_5.U();
                v8_5.P0(1000);
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean y(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.x(p1, p2);
    }

    private final boolean z(com.yunke.repository.db.table.AppInstanceModel p6, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p7, int p8, String p9)
    {
        String v6_0 = com.yunke.helper.script.Script.a;
        long v0_1 = v6_0.n();
        String v1_2 = new StringBuilder();
        v1_2.append("进入详情页-");
        v1_2.append(p8);
        v1_2.append("--");
        v1_2.append(p9);
        com.yunke.util.j.a(v0_1, v1_2.toString());
        p7.setThirdFriendNickName(p9);
        com.yunke.rpa.api.By v9_1 = com.yunke.rpa.api.By.a;
        v9_1.P0(1000);
        this.g("", p8, p7);
        if (p7.getUnreads().size() > 0) {
            this.a(p7);
            int v8_3 = v6_0.n();
            String v2_2 = com.yunke.util.GsonUtils.a.d(p7);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("获取内容实体---");
            v3_1.append(v2_2);
            com.yunke.util.j.a(v8_3, v3_1.toString());
            int v8_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v2_4 = p7.getThirdFriendNickName();
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append(v2_4);
            v3_3.append("获取消息完成");
            v8_5.f(v3_3.toString());
            int v8_6 = v6_0.n();
            String v7_1 = p7.getThirdFriendNickName();
            StringBuilder v3_6 = new StringBuilder();
            v3_6.append(v7_1);
            v3_6.append("获取消息完成");
            com.yunke.util.j.a(v8_6, v3_6.toString());
        }
        v9_1.f();
        v9_1.P0(1500);
        if (v9_1.q("EditText").w0(1).P(1000) != null) {
            v9_1.f();
            v9_1.P0(1000);
            com.yunke.util.j.a(v6_0.n(), "有输入框，在返回下");
        }
        return 1;
    }

    public final boolean j()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.g;
    }

    public final void u(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.g = p1;
        return;
    }

    public final boolean v(String p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskConfig");
        if (com.yunke.helper.util.g.P()) {
            com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.g = 0;
            com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.clear();
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WHATS_VIDEO_GET_MSG");
            boolean v4_1 = this.x(p4, p5);
            if (!com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e.isEmpty()) {
                this.n(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.e);
            }
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.g, "wechatv", p5);
            return v4_1;
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return 0;
        }
    }
}
