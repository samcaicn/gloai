package com.yunke.helper.script.sendprivatemsg;
public final class WechatGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static int e;
    private static boolean f;
    private static int g;
    private static int h;
    private static java.util.Set i;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState j;
    private static int k;
    public static final int l;

    static WechatGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e = 1;
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.i = new java.util.LinkedHashSet();
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.j = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.l = 8;
        return;
    }

    private WechatGetSendPrivateMsg()
    {
        return;
    }

    private final void A(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p10)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取群名称==");
        String v0_9 = com.yunke.rpa.api.By.a;
        int v2_2 = v0_9.q("android.widget.TextView").n0("群聊名称").w0(1).P(1000);
        if (v2_2 != 0) {
            String v0_4 = v0_9.q("android.widget.TextView").w0(1).F(2000);
            if (v0_4 != null) {
                boolean v1_5 = new java.util.ArrayList();
                String v0_5 = v0_4.iterator();
                while (v0_5.hasNext()) {
                    boolean v4_2 = v0_5.next();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v4_2), v2_2)) {
                        v1_5.add(v4_2);
                    }
                }
                String v0_7 = new java.util.ArrayList();
                boolean v1_7 = v1_5.iterator();
                while(true) {
                    int v5_0 = 0;
                    if (!v1_7.hasNext()) {
                        break;
                    }
                    boolean v7_2;
                    boolean v4_1 = v1_7.next();
                    int v6_2 = ((com.yunke.rpa.uni.UiObject) v4_1).l();
                    if ((v6_2.top >= v2_2.l().bottom) || (v6_2.bottom <= v2_2.l().top)) {
                        v7_2 = 0;
                    } else {
                        v7_2 = 1;
                    }
                    if (v6_2.left >= v2_2.l().right) {
                        v5_0 = 1;
                    }
                    if ((v7_2) && (v5_0 != 0)) {
                        v0_7.add(v4_1);
                    }
                }
                boolean v1_9;
                String v0_8 = v0_7.iterator();
                if (v0_8.hasNext()) {
                    v1_9 = v0_8.next();
                    if (v0_8.hasNext()) {
                        int v3_6 = ((com.yunke.rpa.uni.UiObject) v1_9).l().left;
                        do {
                            boolean v4_6 = v0_8.next();
                            int v6_7 = ((com.yunke.rpa.uni.UiObject) v4_6).l().left;
                            if (v3_6 > v6_7) {
                                v1_9 = v4_6;
                                v3_6 = v6_7;
                            }
                        } while(v0_8.hasNext());
                    }
                } else {
                    v1_9 = 0;
                }
                String v0_11;
                boolean v1_11 = ((com.yunke.rpa.uni.UiObject) v1_9);
                if (!v1_11) {
                    v0_11 = 0;
                } else {
                    String v0_10 = v1_11.Q0();
                    if (v0_10 == null) {
                    } else {
                        v0_11 = kotlin.text.StringsKt.trim(v0_10).toString();
                    }
                }
                if (v0_11 == null) {
                    v0_11 = "";
                }
                boolean v1_13 = com.yunke.helper.script.Script.a.n();
                int v3_8 = new StringBuilder();
                v3_8.append("获取群昵称==");
                v3_8.append(v0_11);
                com.yunke.util.j.a(v1_13, v3_8.toString());
                if ((!android.text.TextUtils.isEmpty(v0_11)) && (!android.text.TextUtils.isEmpty(p10.getThirdFriendNickName()))) {
                    boolean v1_1 = p10.getThirdFriendNickName();
                    if ((kotlin.text.StringsKt.startsWith$default(v0_11, v1_1, 0, 2, 0)) || (kotlin.text.StringsKt.startsWith$default(v1_1, v0_11, 0, 2, 0))) {
                        p10.setThirdFriendNickName(v0_11);
                        p10.setRoomNameInfo(v0_11);
                        p10.setDialogType(2);
                    }
                }
            }
        }
        return;
    }

    private final boolean B(com.yunke.rpa.uni.UiObject p7)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.r(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a, p7, com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.j, 0, 4, 0);
    }

    private final boolean D(com.yunke.repository.db.table.AppInstanceModel p40)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
        int v0_22 = 0;
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.h = 0;
        int v1_11 = 1;
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_23 = 1;
        while (!this.b()) {
            boolean v3_1 = com.yunke.rpa.api.By.a;
            v3_1.P0(1000);
            if (v2_23 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f = v1_11;
                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g = v0_22;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "首次进入");
            }
            if (!this.J()) {
                if (this.e()) {
                    v3_1.P0(2000);
                    com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_21 = com.yunke.helper.script.Script.a;
                    com.yunke.util.j.a(v2_21.n(), "进入");
                    boolean v3_5 = this.g();
                    if (v3_5) {
                        int v6_3 = v3_5.getChildCount();
                        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_24 = v2_21.n();
                        String v7_3 = new StringBuilder();
                        v7_3.append("进入消息列表---");
                        v7_3.append(v6_3);
                        com.yunke.util.j.a(v2_24, v7_3.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_22 = v0_22;
                        while (v2_22 < v6_3) {
                            if (!this.b()) {
                                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v19;
                                int v9_0;
                                int v16;
                                boolean v8_9 = v3_5.getChild(v2_22);
                                int v9_3 = com.yunke.rpa.api.By.a;
                                com.yunke.repository.db.table.AppInstanceModel v10_1 = v9_3.y(v8_9);
                                if (v10_1 != null) {
                                    if (v10_1.isVisibleToUser()) {
                                        StringBuilder v11_3 = com.yunke.helper.script.Script.a;
                                        String v12_3 = v11_3.n();
                                        String v14_6 = new StringBuilder();
                                        v14_6.append("进入消息列表---index---");
                                        v14_6.append(v2_22);
                                        v16 = v0_22;
                                        v14_6.append("---");
                                        v14_6.append(v6_3);
                                        v14_6.append("---");
                                        v14_6.append(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f);
                                        com.yunke.util.j.a(v12_3, v14_6.toString());
                                        String v12_4 = com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "ID_CLEA_NUNREAD_MESSAGE_READ");
                                        String v12_7 = v10_1.N(v9_3.X(v12_4).w0(v1_11));
                                        StringBuilder v13_9 = com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ_;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_9, "ID_CLEA_NUNREAD_MESSAGE_READ_");
                                        StringBuilder v13_2 = v10_1.N(v9_3.X(v13_9).w0(v1_11));
                                        if (v13_2 == null) {
                                            boolean v8_0 = com.yunke.helper.accessibility.n.N(v8_9, "com.tencent.mm:id/a_h");
                                            if (v8_0) {
                                                com.yunke.util.j.a(v11_3.n(), "进入消息列表---index---itemAllViewBase--");
                                                v13_2 = v9_3.y(v8_0);
                                            }
                                        }
                                        String v14_2;
                                        boolean v8_1 = v11_3.n();
                                        if (v12_7 != null) {
                                            v14_2 = v16;
                                        } else {
                                            v14_2 = v1_11;
                                        }
                                        String v7_0;
                                        com.yunke.rpa.api.By v18;
                                        if (v13_2 != null) {
                                            v18 = v1_11;
                                            v7_0 = v16;
                                        } else {
                                            v7_0 = v1_11;
                                            v18 = v7_0;
                                        }
                                        int v1_1 = new StringBuilder();
                                        v1_1.append("进入消息列表---index---");
                                        v1_1.append(v14_2);
                                        v1_1.append("---");
                                        v1_1.append(v7_0);
                                        com.yunke.util.j.a(v8_1, v1_1.toString());
                                        if ((v12_7 != null) || (v13_2 != null)) {
                                            String v14_4;
                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.h = v16;
                                            boolean v8_2 = "";
                                            if (v12_7 == null) {
                                                v14_4 = "";
                                            } else {
                                                String v14_3 = v12_7.getText();
                                                if (v14_3 == null) {
                                                } else {
                                                    v14_4 = v14_3.toString();
                                                    if (v14_4 == null) {
                                                    }
                                                }
                                            }
                                            long v4_1;
                                            String v15_0 = v11_3.n();
                                            if (v12_7 != null) {
                                                v4_1 = v16;
                                            } else {
                                                v4_1 = v18;
                                            }
                                            int v5_0;
                                            if (v13_2 != null) {
                                                v5_0 = v16;
                                            } else {
                                                v5_0 = v18;
                                            }
                                            String v12_0;
                                            if (v12_7 == null) {
                                                v12_0 = 0;
                                            } else {
                                                v12_0 = v12_7.Q0();
                                            }
                                            StringBuilder v13_5 = new StringBuilder();
                                            v19 = v2_22;
                                            v13_5.append("进入消息列表---WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ==---");
                                            v13_5.append(com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ);
                                            v13_5.append("-");
                                            v13_5.append(v4_1);
                                            v13_5.append("-");
                                            v13_5.append(v5_0);
                                            v13_5.append("-");
                                            v13_5.append(v12_0);
                                            com.yunke.util.j.a(v15_0, v13_5.toString());
                                            if ((!v10_1.isClickable()) || (!v10_1.isEnabled())) {
                                                com.yunke.util.j.a(v11_3.n(), "----点击22222---");
                                                v10_1.q0();
                                            } else {
                                                com.yunke.util.j.a(v11_3.n(), "----点击11111---");
                                                v10_1.s();
                                            }
                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.i.clear();
                                            v9_3.P0(1000);
                                            int v0_12 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                            v0_12.setType("message_reply_wechat");
                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_6 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
                                            if (v2_6 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                v2_6 = 0;
                                            }
                                            com.yunke.repository.model.TiktokSendActionModel v17;
                                            v0_12.setThirdUserId(v2_6.getId());
                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_8 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
                                            if (v2_8 != null) {
                                                v17 = v2_8;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                v17 = 0;
                                            }
                                            v0_12.setThirdUserNickName(v17.getName());
                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_10 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "ID_FROM_BOOK_FRIENG");
                                            v9_0 = v18;
                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_14 = v10_1.N(v9_3.X(v2_10).w0(v9_0));
                                            if (v2_14 != null) {
                                                v8_2 = v2_14.Q0();
                                            }
                                            this.S(p40, v0_12, v14_4, v8_2);
                                            if (!com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f) {
                                                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g = v16;
                                            } else {
                                                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g = (com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g + v9_0);
                                                int v0_16 = v11_3.n();
                                                StringBuilder v11_1 = new StringBuilder();
                                                v11_1.append("isEnd====");
                                                v11_1.append(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f);
                                                v11_1.append("--");
                                                v11_1.append(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g);
                                                com.yunke.util.j.a(v0_16, v11_1.toString());
                                                v9_0 = 1;
                                                if (com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g > 3) {
                                                    return 1;
                                                }
                                            }
                                        } else {
                                            boolean v8_4 = (v6_3 - 1);
                                            if ((v2_22 != v8_4) && (v2_22 < v8_4)) {
                                                int v0_18 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.h;
                                                if ((v0_18 <= 20) || (!com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f)) {
                                                    com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.h = (v0_18 + 1);
                                                    v19 = v2_22;
                                                    v9_0 = v18;
                                                } else {
                                                    com.yunke.util.j.a(v11_3.n(), "进入消息列表---退出");
                                                    return v18;
                                                }
                                            } else {
                                                if (com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f) {
                                                    com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g = (com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g + 1);
                                                    com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_20 = v11_3.n();
                                                    int v5_2 = new StringBuilder();
                                                    v5_2.append("isEnd====");
                                                    v5_2.append(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f);
                                                    v5_2.append("--");
                                                    v5_2.append(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g);
                                                    com.yunke.util.j.a(v2_20, v5_2.toString());
                                                    if (com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g > 3) {
                                                        return v18;
                                                    }
                                                }
                                                com.yunke.repository.db.table.AppInstanceModel v10 = p40;
                                                int v9_2 = v18;
                                                com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v9_2, 0);
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                v1_11 = v9_2;
                                                v0_22 = v16;
                                                v2_23 = v0_22;
                                            }
                                        }
                                    } else {
                                        if (v2_22 == (v6_3 - 1)) {
                                            break;
                                        }
                                        v16 = v0_22;
                                        v9_0 = v1_11;
                                        v19 = v2_22;
                                    }
                                } else {
                                    if (v2_22 == (v6_3 - 1)) {
                                        break;
                                    }
                                }
                                v2_22 = (v19 + 1);
                                v1_11 = v9_0;
                                v0_22 = v16;
                            } else {
                                return v0_22;
                            }
                        }
                        v10 = p40;
                        v16 = v0_22;
                        v9_2 = v1_11;
                    } else {
                        return v0_22;
                    }
                } else {
                    return v0_22;
                }
            } else {
                return v1_11;
            }
        }
        return v0_22;
    }

    static synthetic boolean E(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.D(p1);
    }

    private final kotlin.Pair F(com.yunke.rpa.uni.UiObject p9, boolean p10, com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a p11, com.yunke.rpa.uni.UiObject p12, com.yunke.rpa.uni.UiObject p13)
    {
        if (p10 != null) {
            String v10_5 = com.yunke.helper.script.Script.a.n();
            Exception v0_3 = p11.d();
            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1 v2_2 = p11.b();
            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a v3_0 = new StringBuilder();
            v3_0.append("开始处理");
            v3_0.append(v0_3);
            v3_0.append("，类型代码: ");
            v3_0.append(v2_2);
            com.yunke.util.j.a(v10_5, v3_0.toString());
            try {
                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a v3_1 = p11;
                try {
                    return ((kotlin.Pair) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1(p11, p9, p12, p13, 0), 1, 0));
                } catch (Exception v0_2) {
                    kotlin.Pair v9_4 = v0_2;
                    String v10_4 = com.yunke.helper.script.Script.a.n();
                    String v11_1 = v3_1.d();
                    kotlin.Pair v9_5 = v9_4.getMessage();
                    StringBuilder v12_2 = new StringBuilder();
                    v12_2.append(v11_1);
                    v12_2.append("处理异常: ");
                    v12_2.append(v9_5);
                    com.yunke.util.j.a(v10_4, v12_2.toString());
                    return new kotlin.Pair("", v3_1.e());
                }
            } catch (Exception v0_2) {
                v3_1 = p11;
            }
            return ((kotlin.Pair) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1(p11, p9, p12, p13, 0), 1, 0));
        } else {
            return new kotlin.Pair("", "");
        }
    }

    private final void G()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void H(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p6)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        v0_0.f();
        v0_0.P0(1000);
        if ((p6.getUnreads().size() > 0) && ((!com.yunke.helper.autoTask.AutoTaskQueueService.m.c()) || (!com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.n(p6)))) {
            this.a(p6);
            String v0_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v1_1 = p6.getThirdFriendNickName();
            String v2_1 = new StringBuilder();
            v2_1.append(v1_1);
            v2_1.append("获取消息完成");
            v0_5.f(v2_1.toString());
            String v0_6 = com.yunke.helper.script.Script.a;
            String v2_3 = v0_6.n();
            String v3 = p6.getThirdFriendNickName();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append(v3);
            v4_1.append("获取消息完成");
            com.yunke.util.j.a(v2_3, v4_1.toString());
            String v0_7 = v0_6.n();
            String v6_1 = com.yunke.util.GsonUtils.a.d(p6);
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("获取内容实体---");
            v1_6.append(v6_1);
            com.yunke.util.j.a(v0_7, v1_6.toString());
        }
        return;
    }

    private final void I(int p6, com.yunke.rpa.uni.UiObject p7, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p8, String p9)
    {
        if ((this.z(1, p6)) && ((p6 == 1) || (p6 == 2))) {
            int v2_0;
            String v6_12 = com.yunke.rpa.api.By.a;
            int v1_2 = p7.N(v6_12.X("com.tencent.mm:id/lgx").w0(1));
            if (v1_2 != 0) {
                v2_0 = 1;
            } else {
                v1_2 = p7.N(v6_12.X("com.tencent.mm:id/bjp").w0(1));
                v2_0 = 0;
            }
            if (v1_2 == 0) {
                v1_2 = p7.N(v6_12.q("android.widget.ImageView").w("：").w0(1));
                v2_0 = 1;
            }
            String v7_3;
            String v6_10 = com.yunke.helper.script.Script.a.n();
            if (v1_2 != 0) {
                v7_3 = 0;
            } else {
                v7_3 = 1;
            }
            String v3_1 = new StringBuilder();
            v3_1.append("yyView");
            v3_1.append(v7_3);
            com.yunke.util.j.a(v6_10, v3_1.toString());
            if (v1_2 != 0) {
                String v6_11 = v1_2.Q0();
                if (android.text.TextUtils.isEmpty(v6_11)) {
                    v6_11 = v1_2.F();
                }
                if ((!android.text.TextUtils.isEmpty(v6_11)) && (v6_11 != null)) {
                    String v7_7 = v6_11.length();
                    int v1_10 = 0;
                    while (v1_10 < v7_7) {
                        String v3_2 = v6_11.charAt(v1_10);
                        if ((v3_2 != 58) && (v3_2 != 65306)) {
                            v1_10++;
                        }
                        if ((v1_10 >= 0) && (v1_10 < (v6_11.length() - 1))) {
                            String v7_11 = v6_11.substring((v1_10 + 1));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "this as java.lang.String).substring(startIndex)");
                            String v7_13 = kotlin.text.StringsKt.trim(v7_11).toString();
                            if (v2_0 != 0) {
                                String v0_2 = new char[1];
                                v0_2[0] = 44;
                                v7_13 = kotlin.text.StringsKt.trimEnd(v7_13, v0_2);
                            }
                            if (!android.text.TextUtils.isEmpty(v7_13)) {
                                p8.setQuoteInfo(v7_13);
                                String v6_1 = v6_11.substring(0, v1_10);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "this as java.lang.String…ing(startIndex, endIndex)");
                                p8.setQuoteMessageNickName(kotlin.text.StringsKt.trim(v6_1).toString());
                                String v6_5 = com.yunke.helper.script.Script.a.n();
                                String v8_1 = p8.getQuoteMessageNickName();
                                StringBuilder v9_3 = new StringBuilder();
                                v9_3.append("quoteInfo====");
                                v9_3.append(v7_13);
                                v9_3.append("---model.quoteMessageNickName====");
                                v9_3.append(v8_1);
                                com.yunke.util.j.a(v6_5, v9_3.toString());
                            }
                        }
                    }
                    v1_10 = -1;
                }
            }
        }
        return;
    }

    private final boolean J()
    {
        if (!com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b);
                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.v(v0_2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_wechat");
                if (v0_6) {
                    com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.d = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    public static synthetic boolean P(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        return p0.O(p1, p2, p3);
    }

    private final boolean Q(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        this.G();
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), p6);
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.clear();
        if (!this.b()) {
            if (p7 == null) {
                com.yunke.helper.util.g.Q(com.yunke.helper.UiApp.mContext);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
                int v6_8 = com.yunke.rpa.api.By.a;
                v6_8.P0(2000);
                if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                    v6_8.P0(2000);
                }
            }
            int v6_9 = com.yunke.helper.script.util.WechatScriptUtil.a;
            if (v6_9.Z()) {
                if (!this.b()) {
                    com.yunke.rpa.api.By.a.P0(3000);
                    if (!this.b()) {
                        String v0_2;
                        int v3_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                        int v2_8 = com.yunke.helper.utils.AppUtils.a.j(v3_1);
                        String v0_1 = v0_0.n();
                        int v3_3 = new StringBuilder();
                        v3_3.append("已装版本：微信V");
                        v3_3.append(v2_8);
                        com.yunke.util.j.a(v0_1, v3_3.toString());
                        if (p7 == null) {
                            v0_2 = 0;
                        } else {
                            v0_2 = p7.getIndex();
                        }
                        if (com.yunke.helper.script.util.WechatScriptUtil.j0(v6_9, v0_2, 0, 2, 0)) {
                            if (!this.b()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                if (!android.text.TextUtils.isEmpty(this.i().getId())) {
                                    if (!this.b()) {
                                        if ((this.U()) || (this.U())) {
                                            if (!this.b()) {
                                                this.D(p7);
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
                int v6_4 = com.yunke.rpa.api.By.a;
                v6_4.U();
                v6_4.P0(1000);
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean R(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.Q(p1, p2);
    }

    private final boolean S(com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p19, String p20, String p21)
    {
        com.yunke.helper.script.Script v8 = com.yunke.helper.script.Script.a;
        int v2_14 = v8.n();
        int v5_5 = p19.getThirdFriendNickName();
        kotlin.text.Regex v6_0 = new StringBuilder();
        v6_0.append("标题id=");
        v6_0.append(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        v6_0.append("---");
        v6_0.append(v5_5);
        com.yunke.util.j.a(v2_14, v6_0.toString());
        com.yunke.rpa.api.By v9 = com.yunke.rpa.api.By.a;
        v9.P0(1000);
        int v2_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        int v4_4 = "";
        if ((v2_10 == 0) || (v2_10.getText() == null)) {
            com.yunke.util.j.a(v8.n(), "标题另一个");
            int v2_13 = this.p(p19);
            int v7_15 = v8.n();
            boolean v10_8 = p19.getThirdFriendNickName();
            boolean v11_4 = new StringBuilder();
            v11_4.append("标题---");
            v11_4.append(v10_8);
            com.yunke.util.j.a(v7_15, v11_4.toString());
            v9.f();
            com.yunke.rpa.api.By.Q0(v9, 0, 1, 0);
            if ((!android.text.TextUtils.isEmpty(v2_13)) && (!android.text.TextUtils.isEmpty(p19.getThirdFriendNickName()))) {
                boolean v10_13 = this.o(v2_13);
                if (!v10_13) {
                    if (!v10_13) {
                        int v7_17 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e;
                        if ((v7_17 == 0) || (v7_17 == 2)) {
                            int v7_19;
                            p19.setDialogType(2);
                            if (!this.z(0, 2)) {
                                v7_19 = 0;
                            } else {
                                v7_19 = this.y(p19);
                            }
                            if ((v7_19 != 0) && (!android.text.TextUtils.isEmpty(v7_19))) {
                                v4_4 = v7_19;
                            }
                            p19.setMineGroupNickName(v4_4);
                            if (p21.length() > 0) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p19.getRoomNameInfo(), "未命名")) {
                                    if (new kotlin.text.Regex("群聊\\(\\d+\\)").matches(v2_13)) {
                                        p19.setRoomNameInfo(p21);
                                    }
                                } else {
                                    p19.setRoomNameInfo(p21);
                                }
                            }
                            int v2_0;
                            if (p20 == null) {
                                v2_0 = -1;
                            } else {
                                String v1_0 = kotlin.text.StringsKt.toIntOrNull(p20);
                                if (v1_0 == null) {
                                } else {
                                    v2_0 = v1_0.intValue();
                                }
                            }
                            this.k("", v2_0, p19, 2, v7_19);
                            this.H(p19);
                        }
                    }
                } else {
                    if (this.m(p19, p19.getThirdFriendNickName())) {
                        int v2_1;
                        com.yunke.rpa.api.By.Q0(v9, 0, 1, 0);
                        if (p20 == null) {
                            v2_1 = -1;
                        } else {
                            String v1_5 = kotlin.text.StringsKt.toIntOrNull(p20);
                            if (v1_5 == null) {
                            } else {
                                v2_1 = v1_5.intValue();
                            }
                        }
                        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.l(this, "", v2_1, p19, 1, 0, 16, 0);
                        this.H(p19);
                    }
                }
            }
        } else {
            int v2_3 = v2_10.getText().toString();
            p19.setThirdFriendNickName(this.j(v2_3));
            if (!android.text.TextUtils.isEmpty(p19.getThirdFriendNickName())) {
                int v7_6 = this.o(v2_3);
                String v14_0 = v8.n();
                boolean v10_1 = new StringBuilder();
                v10_1.append("name====");
                v10_1.append(v2_3);
                v10_1.append("--type===");
                v10_1.append(v7_6);
                com.yunke.util.j.a(v14_0, v10_1.toString());
                if (v7_6 == 0) {
                    if (v7_6 == 0) {
                        int v7_7 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e;
                        if ((v7_7 == 0) || (v7_7 == 2)) {
                            int v7_10;
                            p19.setDialogType(2);
                            p19.setThirdFriendNickName(this.j(v2_3));
                            if (!this.z(0, 2)) {
                                v7_10 = 0;
                            } else {
                                v7_10 = this.y(p19);
                            }
                            if (p21.length() > 0) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p19.getRoomNameInfo(), "未命名")) {
                                    if (new kotlin.text.Regex("群聊\\(\\d+\\)").matches(v2_3)) {
                                        p19.setRoomNameInfo(p21);
                                    }
                                } else {
                                    p19.setRoomNameInfo(p21);
                                }
                            }
                            if ((v7_10 != 0) && (!android.text.TextUtils.isEmpty(v7_10))) {
                                v4_4 = v7_10;
                            }
                            int v2_5;
                            p19.setMineGroupNickName(v4_4);
                            if (p20 == null) {
                                v2_5 = -1;
                            } else {
                                String v1_9 = kotlin.text.StringsKt.toIntOrNull(p20);
                                if (v1_9 == null) {
                                } else {
                                    v2_5 = v1_9.intValue();
                                }
                            }
                            this.k("", v2_5, p19, 2, v7_10);
                            this.H(p19);
                        }
                    }
                } else {
                    if (this.m(p19, p19.getThirdFriendNickName())) {
                        int v2_6;
                        com.yunke.rpa.api.By.Q0(v9, 0, 1, 0);
                        if (p20 == null) {
                            v2_6 = -1;
                        } else {
                            String v1_15 = kotlin.text.StringsKt.toIntOrNull(p20);
                            if (v1_15 == null) {
                            } else {
                                v2_6 = v1_15.intValue();
                            }
                        }
                        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.l(this, "", v2_6, p19, 1, 0, 16, 0);
                        this.H(p19);
                    }
                }
            }
        }
        com.yunke.util.j.a(v8.n(), "退出聊天页面");
        String v1_21 = v9.z("返回").w0(1).P(1000);
        if (v1_21 != null) {
            v1_21.q0();
        }
        int v7_13;
        v9.P0(1000);
        if (p18 == null) {
            v7_13 = 0;
        } else {
            v7_13 = p18.getIndex();
        }
        if (com.yunke.helper.script.util.WechatScriptUtil.j0(com.yunke.helper.script.util.WechatScriptUtil.a, v7_13, 0, 2, 0)) {
            com.yunke.rpa.api.By.Q0(v9, 0, 1, 0);
            return 1;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return 0;
        }
    }

    static synthetic boolean T(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        return p0.S(p1, p2, p3, p4);
    }

    private final boolean U()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        int v0_2 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "微信", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096122, 0);
        if ((v0_2 != 0) && (v0_2.length() != 0)) {
            return 0;
        } else {
            com.yunke.rpa.api.By.a.P0(1000);
            return 1;
        }
    }

    private final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p5)
    {
        if (p5.getThirdFriendId().length() <= 0) {
            if (p5.getRoomNameInfo().length() <= 0) {
                java.util.List v0_1 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b;
                if ((v0_1 == null) || (!v0_1.isEmpty())) {
                    java.util.List v0_2 = v0_1.iterator();
                    while (v0_2.hasNext()) {
                        int v1_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getThirdFriendNickName(), p5.getThirdFriendNickName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getThirdUserId(), p5.getThirdUserId())) && (v1_3.getThirdFriendNickName().length() > 0))) {
                            return;
                        }
                    }
                }
            } else {
                java.util.List v0_4 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b;
                if ((v0_4 == null) || (!v0_4.isEmpty())) {
                    java.util.List v0_5 = v0_4.iterator();
                    while (v0_5.hasNext()) {
                        int v1_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_5.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_9.getRoomNameInfo(), p5.getRoomNameInfo())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_9.getThirdUserId(), p5.getThirdUserId()))) {
                            return;
                        }
                    }
                }
            }
        } else {
            java.util.List v0_7 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b;
            if ((v0_7 == null) || (!v0_7.isEmpty())) {
                java.util.List v0_8 = v0_7.iterator();
                while (v0_8.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_8.next()).getThirdFriendId(), p5.getThirdFriendId())) {
                        return;
                    }
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.add(p5);
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.k;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.k = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final com.yunke.rpa.uni.UiObject f(com.yunke.rpa.uni.UiObject p3, java.util.List p4)
    {
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            com.yunke.rpa.uni.UiObject v0_2 = p3.N(com.yunke.rpa.api.By.a.X(((String) v4_1.next())).w0(1));
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return 0;
    }

    private final android.view.accessibility.AccessibilityNodeInfo g()
    {
        com.yunke.rpa.api.By.a.P0(3000);
        return com.yunke.helper.util.h.q();
    }

    private final com.yunke.repository.model.TiktokSendActionModel i()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v0_1 = com.yunke.rpa.api.By.a;
        String v2_10 = v0_1.q("TextView").n0("我").w0(1).P(200);
        if (v2_10 == null) {
            com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2095098, 0);
        } else {
            v2_10.q0();
        }
        v0_1.P0(1000);
        String v2_12 = com.blankj.utilcode.util.g1.i();
        String v1_18 = v0_1.q("TextView").r0("微信号").P(1000);
        if ((v1_18 != null) && (!android.text.TextUtils.isEmpty(v1_18.getText()))) {
            String v8_6 = com.yunke.helper.script.Script.a;
            StringBuilder v9_6 = v8_6.n();
            String v10_3 = v1_18.Q0();
            String v11_3 = new StringBuilder();
            v11_3.append("----微信号：");
            v11_3.append(v10_3);
            com.yunke.util.j.a(v9_6, v11_3.toString());
            StringBuilder v9_9 = String.valueOf(v1_18.getText()).substring(4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "this as java.lang.String).substring(startIndex)");
            String v10_7 = v8_6.n();
            String v11_5 = new StringBuilder();
            v11_5.append("substring---");
            v11_5.append(v9_9);
            com.yunke.util.j.a(v10_7, v11_5.toString());
            String v10_0 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
            if (v10_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v10_0 = 0;
            }
            v10_0.setId(v9_9);
            String v1_3 = v0_1.q("android.view.View").h(0, 0, v2_12, v1_18.l().top).P(100);
            if (v1_3 != null) {
                String v2_1 = v8_6.n();
                String v8_0 = v1_3.getText();
                StringBuilder v9_4 = new StringBuilder();
                v9_4.append("---text---");
                v9_4.append(v8_0);
                com.yunke.util.j.a(v2_1, v9_4.toString());
                String v2_2 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
                if (v2_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_2 = 0;
                }
                v2_2.setName(v1_3.Q0());
            }
        }
        String v1_6 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v1_6 = 0;
        }
        if (android.text.TextUtils.isEmpty(v1_6.getName())) {
            String v1_9 = com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "ID_MY_PAGE_REMARK_8056");
            String v1_12 = v0_1.X(v1_9).w0(1).P(1000);
            if (v1_12 != null) {
                String v2_5 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
                if (v2_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_5 = 0;
                }
                v2_5.setName(v1_12.Q0());
                String v2_7 = com.yunke.helper.script.Script.a.n();
                String v1_13 = v1_12.getText();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("---text--id===");
                v3_3.append(v1_13);
                com.yunke.util.j.a(v2_7, v3_3.toString());
            }
        }
        v0_1.P0(1000);
        com.yunke.repository.model.TiktokSendActionModel v0_2 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.c;
        if (v0_2 != null) {
            return v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final String j(String p3)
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
            return kotlin.text.StringsKt.trimEnd(p3).toString();
        }
        return "";
    }

    private final boolean k(String p41, int p42, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p43, int p44, String p45)
    {
        java.util.List v13_0;
        boolean v0_0 = this;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_0 = p43;
        int v8_3 = p44;
        Object v9_3 = p45;
        void v10_3 = 0;
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f = 0;
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.w(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.j);
        String v12_9 = -1;
        if (p42 != -1) {
            v13_0 = p42;
        } else {
            v13_0 = 10;
        }
        String v14 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.s(0);
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v15_2 = 1;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_2 = 0;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_6 = 1;
        while(true) {
            int v4_17;
            int v3_11 = com.yunke.rpa.api.By.a;
            v3_11.P0(2500);
            int v3_18 = v3_11.q("androidx.recyclerview.widget.RecyclerView").w0(v15_2).F(2000);
            if (v3_18 == 0) {
                break;
            }
            if (!v3_18.isEmpty()) {
                int v7_1 = ((com.yunke.rpa.uni.UiObject) v3_18.get(v10_3));
                int v3_28 = v7_1.p();
                int v4_32 = com.yunke.helper.script.Script.a.n();
                int v5_14 = new StringBuilder();
                int v41_0 = v10_3;
                v5_14.append("count==");
                v5_14.append(v3_28);
                v5_14.append("---nickname");
                v5_14.append(v9_3);
                v5_14.append("---isGrow");
                v5_14.append(v8_3);
                com.yunke.util.j.a(v4_32, v5_14.toString());
                void v10_7 = (v3_28 - v15_2);
                while (v12_9 < v10_7) {
                    if (!v0_0.b()) {
                        int v3_48 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                        if (!v3_48.j(v6_0, v1_2)) {
                            int v17_0;
                            int v23_1;
                            void v10_2;
                            String v12_7;
                            int v24_1;
                            int v11_1;
                            String v42_3;
                            int v16 = (v1_2 + 1);
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_27 = v7_1.o(v10_7);
                            if (v1_27 != null) {
                                if (v1_27.isVisibleToUser()) {
                                    int v4_45 = com.yunke.rpa.api.By.a;
                                    String v12_11 = v1_27.I(v4_45.q("android.widget.ImageView"));
                                    v42_3 = v2_6;
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_53 = v1_27.N(v4_45.q("android.widget.ImageView").x("头像").w0(v15_2));
                                    if (v2_53 != null) {
                                        String v12_0;
                                        int v11_0 = v0_0.s(v2_53);
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_0 = com.yunke.helper.script.Script.a;
                                        v17_0 = v15_2;
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v15_0 = v2_0.n();
                                        boolean v19_0 = v2_0;
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_1 = v6_0.getUnreads().size();
                                        Integer v18_1 = v12_11;
                                        if (v18_1 == null) {
                                            v12_0 = 0;
                                        } else {
                                            v12_0 = Integer.valueOf(v18_1.size());
                                        }
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_5;
                                        Object v9_1 = new StringBuilder();
                                        v9_1.append("isLeft===");
                                        v9_1.append(v11_0);
                                        v9_1.append("---size=");
                                        v9_1.append(v13_0);
                                        v9_1.append("---");
                                        v9_1.append(v2_1);
                                        v9_1.append("---imageViewAll=");
                                        v9_1.append(v12_0);
                                        com.yunke.util.j.a(v15_0, v9_1.toString());
                                        if (v3_48.i(v11_0, v6_0, v13_0)) {
                                            v2_5 = v42_3;
                                        } else {
                                            v2_5 = v41_0;
                                        }
                                        String v12_1 = v1_27.I(v4_45.q("android.widget.TextView"));
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v15_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                        int v3_3 = v1_27.N(v4_45.q("android.widget.ImageView").v("图片"));
                                        if (v3_3 == 0) {
                                            v3_3 = v1_27.N(v4_45.q("android.widget.FrameLayout").v("图片"));
                                        }
                                        int v3_10;
                                        int v5_1 = v3_3;
                                        int v3_7 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$b.a;
                                        int v4_1 = v0_0.f(v1_27, v3_7.c());
                                        int v3_9 = v0_0.f(v1_27, v3_7.a());
                                        int v20_2 = v1_27;
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_3 = v19_0.n();
                                        String v42_1 = v3_9;
                                        if (v3_9 != 0) {
                                            v3_10 = v41_0;
                                        } else {
                                            v3_10 = v17_0;
                                        }
                                        int v4_2;
                                        com.yunke.rpa.uni.UiObject v21_1 = v4_1;
                                        if (v5_1 != 0) {
                                            v4_2 = v41_0;
                                        } else {
                                            v4_2 = v17_0;
                                        }
                                        int v5_2;
                                        com.yunke.rpa.uni.UiObject v22_1 = v5_1;
                                        if (v21_1 != null) {
                                            v5_2 = v41_0;
                                        } else {
                                            v5_2 = v17_0;
                                        }
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_7;
                                        java.util.List v13_3;
                                        boolean v0_1;
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_4;
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_1 = v12_1.size();
                                        v23_1 = v13_0;
                                        java.util.List v13_2 = new StringBuilder();
                                        v13_2.append(v10_7);
                                        v24_1 = v10_7;
                                        v13_2.append("---isFromLeft=");
                                        v13_2.append(v2_5);
                                        v13_2.append("--fileView=");
                                        v13_2.append(v3_10);
                                        v13_2.append("---imageView=");
                                        v13_2.append(v4_2);
                                        v13_2.append("---videoView=");
                                        v13_2.append(v5_2);
                                        v13_2.append("---");
                                        v13_2.append(v6_1);
                                        com.yunke.util.j.a(v1_3, v13_2.toString());
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_2 = "";
                                        if ((v22_1 == null) && ((v21_1 == null) && (v42_1 == null))) {
                                            v10_2 = v0_0;
                                            v13_3 = v2_5;
                                            v2_7 = "";
                                            v1_4 = v20_2;
                                            v0_1 = v41_0;
                                            int v3_20 = com.yunke.rpa.api.By.a;
                                            int v5_7 = v17_0;
                                            int v4_20 = v1_4.N(v3_20.X("com.tencent.mm:id/brp").w0(v5_7));
                                            if (v4_20 == 0) {
                                                v4_20 = v1_4.N(v3_20.q("android.widget.TextView").x("未播放").w0(v5_7));
                                            }
                                            Object v9_5;
                                            int v5_9 = com.yunke.helper.script.Script.a.n();
                                            if (v4_20 != 0) {
                                                v9_5 = v41_0;
                                            } else {
                                                v9_5 = 1;
                                            }
                                            int v3_24;
                                            int v8_6 = new StringBuilder();
                                            String v42_2 = v0_1;
                                            v8_6.append("hasYPView====");
                                            v8_6.append(v9_5);
                                            com.yunke.util.j.a(v5_9, v8_6.toString());
                                            v8_3 = p44;
                                            if (p44 != 2) {
                                                v3_24 = "";
                                            } else {
                                                int v3_23 = v1_4.N(v3_20.X("com.tencent.mm:id/brc").w0(1));
                                                if (v3_23 == 0) {
                                                } else {
                                                    v3_24 = v3_23.Q0();
                                                    v15_1.setGroupMemberNickName(v3_24);
                                                }
                                            }
                                            int v3_37;
                                            if (v42_2 == null) {
                                                if ((v14 == null) || ((v14.length() == 0) || (kotlin.text.StringsKt.contains$default(v14, "1", v41_0, 2, 0)))) {
                                                    if (!v12_1.isEmpty()) {
                                                        if (v4_20 == 0) {
                                                            if ((p44 == 2) && (v3_24.length() > 0)) {
                                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_16 = new java.util.ArrayList();
                                                                int v4_25 = v12_1.iterator();
                                                                while (v4_25.hasNext()) {
                                                                    Object v9_10 = v4_25.next();
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v9_10).Q0(), v3_24)) {
                                                                        v2_16.add(v9_10);
                                                                    }
                                                                }
                                                                v12_1 = v2_16;
                                                            }
                                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_19 = kotlin.collections.CollectionsKt.sortedWith(v12_1, new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$getPrivateMsgAll$$inlined$sortedBy$1());
                                                            int v3_27 = com.yunke.helper.script.Script.a.n();
                                                            int v4_26 = v2_19.size();
                                                            Object v9_9 = new StringBuilder();
                                                            v9_9.append("textList====");
                                                            v9_9.append(v4_26);
                                                            com.yunke.util.j.a(v3_27, v9_9.toString());
                                                            if (v2_19.size() != 1) {
                                                                if (v2_19.size() >= 2) {
                                                                    int v3_34;
                                                                    int v3_33 = v10_2.f(v1_4, com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$b.a.b());
                                                                    if (v3_33 == 0) {
                                                                        v3_34 = ((com.yunke.rpa.uni.UiObject) v2_19.get(1)).Q0();
                                                                    } else {
                                                                        v3_34 = v3_33.Q0();
                                                                        if (v3_34 == 0) {
                                                                        }
                                                                    }
                                                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_22 = ((com.yunke.rpa.uni.UiObject) v2_19.get(0)).Q0();
                                                                    if (!v10_2.x(v2_22)) {
                                                                        v2_22 = "";
                                                                    }
                                                                    v3_37 = v2_22;
                                                                    v2_7 = v3_34;
                                                                    if ((v42_2 != null) || (v10_2.w(v14))) {
                                                                        v6_2 = v2_7;
                                                                    }
                                                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_26 = com.yunke.helper.script.Script.a.n();
                                                                    int v4_36 = new StringBuilder();
                                                                    v4_36.append("msgStr====");
                                                                    v4_36.append(v6_2);
                                                                    com.yunke.util.j.a(v2_26, v4_36.toString());
                                                                    if ((!android.text.TextUtils.isEmpty(v6_2)) && ((!kotlin.text.StringsKt.contains$default(v6_2, "，以上是打招呼的消息。", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v6_2, "将图片 添加到备注", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v6_2, "将图片添加到备注 添加", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v6_2, "微信红包", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v6_2, "撤回了一条消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v6_2, "你通过群发助手，向他发出了一条消息", 0, 2, 0)))))))) {
                                                                        if (android.text.TextUtils.isEmpty(p45)) {
                                                                            v12_7 = p45;
                                                                        } else {
                                                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_42 = new StringBuilder();
                                                                            v2_42.append("@");
                                                                            v12_7 = p45;
                                                                            v2_42.append(p45);
                                                                            if (kotlin.text.StringsKt.contains$default(v6_2, v2_42.toString(), 0, 2, 0)) {
                                                                                v15_1.setIstoSend("1");
                                                                            }
                                                                        }
                                                                        v15_1.setContent(v6_2);
                                                                        v15_1.setTime(v3_37);
                                                                        v10_2 = v10_2.I(p44, v1_4, v15_1, v12_7);
                                                                        boolean v0_9 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                                                        if (!v0_9.k(v11_0, v13_3)) {
                                                                            v6_0 = p43;
                                                                            v11_1 = v7_1;
                                                                            if (!v0_9.l(p43)) {
                                                                                if (v24_1 == 0) {
                                                                                    if (v10_2.B(v11_1)) {
                                                                                        v17_0 = 1;
                                                                                        v2_6 = v13_3;
                                                                                        v1_2 = v16;
                                                                                        v0_0 = v10_2;
                                                                                        v9_3 = v12_7;
                                                                                        v15_2 = v17_0;
                                                                                        v13_0 = v23_1;
                                                                                        v10_3 = 0;
                                                                                        v12_9 = -1;
                                                                                    } else {
                                                                                        return 1;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            v11_1 = v7_1;
                                                                            com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v0_9, p43, v15_1, 0, 0, 0, 28, 0);
                                                                            v6_0 = p43;
                                                                        }
                                                                        if (v24_1 != 0) {
                                                                            v17_0 = 1;
                                                                            v2_6 = v13_3;
                                                                            v10_7 = (v24_1 - 1);
                                                                            v0_0 = v10_2;
                                                                            v7_1 = v11_1;
                                                                            v9_3 = v12_7;
                                                                            v1_2 = v16;
                                                                            v15_2 = v17_0;
                                                                            v13_0 = v23_1;
                                                                            v41_0 = 0;
                                                                            v12_9 = -1;
                                                                        } else {
                                                                            if (v10_2.B(v11_1)) {
                                                                            } else {
                                                                                return 1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v6_0 = p43;
                                                                        v12_7 = p45;
                                                                        v11_1 = v7_1;
                                                                        if (v24_1 != 0) {
                                                                        } else {
                                                                            if (v10_2.B(v11_1)) {
                                                                            } else {
                                                                                return 1;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v2_7 = ((com.yunke.rpa.uni.UiObject) v2_19.get(0)).Q0();
                                                                v3_37 = "";
                                                            }
                                                        }
                                                    } else {
                                                        if (v24_1 != 0) {
                                                            v6_0 = p43;
                                                            v12_7 = p45;
                                                            v11_1 = v7_1;
                                                        } else {
                                                            if (v10_2.B(v7_1)) {
                                                                v6_0 = p43;
                                                                v12_7 = p45;
                                                            } else {
                                                                return 1;
                                                            }
                                                        }
                                                    }
                                                }
                                                v2_7 = "";
                                                v3_37 = "";
                                            }
                                        } else {
                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_5;
                                            int v3_15;
                                            if (v22_1 == null) {
                                                if (v21_1 == null) {
                                                    v3_15 = 0;
                                                } else {
                                                    v1_5 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a.f;
                                                    v3_15 = v1_5;
                                                }
                                            } else {
                                                v1_5 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a.e;
                                            }
                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_6 = v19_0.n();
                                            int v4_6 = new StringBuilder();
                                            v4_6.append("mediaType===");
                                            v4_6.append(v3_15);
                                            v4_6.append("--settingList===");
                                            v4_6.append(v14);
                                            com.yunke.util.j.a(v1_6, v4_6.toString());
                                            if ((v2_5 != null) && ((v3_15 != 0) && (v0_0.t(v3_15, v14)))) {
                                                if (!v12_1.isEmpty()) {
                                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_1, 10));
                                                    int v4_9 = v12_1.iterator();
                                                    while (v4_9.hasNext()) {
                                                        v1_10.add(((com.yunke.rpa.uni.UiObject) v4_9.next()).Q0());
                                                    }
                                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_11 = kotlin.collections.CollectionsKt.joinToString$default(v1_10, "|", 0, 0, 0, 0, 0, 62, 0);
                                                    if (!android.text.TextUtils.isEmpty(v1_11)) {
                                                        if (!com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.i.contains(v1_11)) {
                                                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.i.add(v1_11);
                                                        } else {
                                                            int v3_43 = com.yunke.helper.script.Script.a.n();
                                                            int v4_42 = new StringBuilder();
                                                            v4_42.append("消息已处理过，跳过: ");
                                                            v4_42.append(v1_11);
                                                            com.yunke.util.j.a(v3_43, v4_42.toString());
                                                            if (v24_1 != 0) {
                                                                v6_0 = p43;
                                                                v8_3 = p44;
                                                                v12_7 = p45;
                                                                v10_2 = v0_0;
                                                                v13_3 = v2_5;
                                                                v11_1 = v7_1;
                                                            } else {
                                                                if (v0_0.B(v7_1)) {
                                                                    v6_0 = p43;
                                                                    v8_3 = p44;
                                                                    v12_7 = p45;
                                                                    v10_2 = v0_0;
                                                                    v13_3 = v2_5;
                                                                } else {
                                                                    return v17_0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                v1_4 = v20_2;
                                                int v3_19 = v0_0.F(v1_4, v2_5, v3_15, v21_1, v22_1);
                                                v10_2 = v0_0;
                                                v13_3 = v2_5;
                                                boolean v0_3 = ((String) v3_19.component1());
                                                v15_1.setType(((String) v3_19.component2()));
                                                if ((v13_3 != null) && (!android.text.TextUtils.isEmpty(v0_3))) {
                                                    v2_7 = v0_3;
                                                    v0_1 = v17_0;
                                                } else {
                                                    v6_0 = p43;
                                                    v8_3 = p44;
                                                    v12_7 = p45;
                                                    v11_1 = v7_1;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "22222222222233333333");
                                                    if (v24_1 != 0) {
                                                    } else {
                                                        if (v10_2.B(v11_1)) {
                                                        } else {
                                                            return v17_0;
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_19;
                                                v6_0 = p43;
                                                v8_3 = p44;
                                                v12_7 = p45;
                                                v10_2 = v0_0;
                                                v13_3 = v2_5;
                                                v11_1 = v7_1;
                                                boolean v0_17 = v19_0.n();
                                                if (v3_15 == 0) {
                                                    v1_19 = 0;
                                                } else {
                                                    v1_19 = v3_15.d();
                                                }
                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_46 = new StringBuilder();
                                                v2_46.append("isFromLeft==");
                                                v2_46.append(v13_3);
                                                v2_46.append("--媒体类型");
                                                v2_46.append(v1_19);
                                                v2_46.append("不在接收配置中，跳过处理");
                                                com.yunke.util.j.a(v0_17, v2_46.toString());
                                                if (v24_1 != 0) {
                                                } else {
                                                    if (v10_2.B(v11_1)) {
                                                    } else {
                                                        return 1;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_22 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.a(v1_22.n(), "photoView获取到");
                                        if (v10_7 != 0) {
                                            v2_6 = v42_3;
                                            v11_1 = v7_1;
                                            v12_7 = v9_3;
                                            v24_1 = v10_7;
                                            v23_1 = v13_0;
                                            v17_0 = v15_2;
                                            v10_2 = v0_0;
                                        } else {
                                            com.yunke.util.j.a(v1_22.n(), "photoView获取到---index==0");
                                            if (v0_0.B(v7_1)) {
                                                v2_6 = v42_3;
                                                v10_2 = v0_0;
                                                v12_7 = v9_3;
                                                v23_1 = v13_0;
                                                v17_0 = v15_2;
                                            } else {
                                                return v15_2;
                                            }
                                        }
                                    }
                                } else {
                                    if (v10_7 != 0) {
                                        v42_3 = v2_6;
                                    } else {
                                        if (v0_0.B(v7_1)) {
                                            v42_3 = v2_6;
                                        } else {
                                            return v15_2;
                                        }
                                    }
                                }
                            } else {
                                if (v10_7 != 0) {
                                } else {
                                    if (v0_0.B(v7_1)) {
                                    } else {
                                        return v15_2;
                                    }
                                }
                            }
                        } else {
                            return v15_2;
                        }
                    } else {
                        return v41_0;
                    }
                }
                v10_2 = v0_0;
                v12_7 = v9_3;
                v23_1 = v13_0;
                v17_0 = v15_2;
            } else {
                v4_17 = v10_3;
            }
            return v4_17;
        }
        v4_17 = 0;
        return v4_17;
    }

    static synthetic boolean l(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg p6, String p7, int p8, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p9, int p10, String p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.k(p7, p8, p9, p10, p11);
    }

    private final boolean m(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p12, String p13)
    {
        StringBuilder v0_0 = com.yunke.rpa.api.By.a;
        String v1_4 = v0_0.z("更多信息").m("ImageView").P(-1);
        if (v1_4 == null) {
            String v1_1 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.c(v1_1.n(), "点击更多----000");
            String v5_15 = v0_0.z("聊天信息").m("ImageView").P(-1);
            if (v5_15 != null) {
                v1_4 = v5_15;
            } else {
                com.yunke.util.j.c(v1_1.n(), "点击更多----000---111");
                String v1_6 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "ID_CHATTING_MORE");
                v1_4 = v0_0.X(v1_6).m("ImageView").P(-1);
            }
        }
        if (v1_4 != null) {
            v1_4.p0();
            v0_0.P0(2000);
            String v1_10 = com.yunke.helper.script.Script.a;
            String v5_18 = v1_10.n();
            int v6_2 = new StringBuilder();
            v6_2.append("查询名称==");
            v6_2.append(p13);
            com.yunke.util.j.a(v5_18, v6_2.toString());
            String v5_21 = v0_0.R0(p13).w0(1).P(2000);
            if (v5_21 == null) {
                v5_21 = com.yunke.rpa.uni.BySelector.Q(v0_0.V0(p13).w0(int v6_4), 0, 1, 0);
            }
            if (v5_21 == null) {
                v0_0.f();
                v0_0.P0(2000);
                String v12_6 = v1_10.n();
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("查询名称==333");
                v0_2.append(p13);
                v0_2.append("---失败");
                com.yunke.util.j.a(v12_6, v0_2.toString());
                return 0;
            } else {
                String v13_15 = v5_21.u0();
                if (v13_15 != null) {
                    if ((!v13_15.isEnabled()) || (!v13_15.isClickable())) {
                        v5_21.p0();
                    } else {
                        v13_15.p0();
                    }
                    com.yunke.util.j.a(v1_10.n(), "查询名称==点击");
                }
                v0_0.P0(2000);
                String v13_4 = v0_0.q("TextView").r0("微信号").P(1000);
                if ((v13_4 == null) || (android.text.TextUtils.isEmpty(v13_4.Q0()))) {
                    String v8_0;
                    String v5_7 = v0_0.q("android.widget.TextView").n0("企业信息").w0(1).P(1000);
                    String v7_1 = v1_10.n();
                    if (v5_7 != null) {
                        v8_0 = 0;
                    } else {
                        v8_0 = 1;
                    }
                    StringBuilder v9_2 = new StringBuilder();
                    v9_2.append("个人信息内容获取企业信息");
                    v9_2.append(v8_0);
                    com.yunke.util.j.a(v7_1, v9_2.toString());
                    if (v5_7 != null) {
                        com.yunke.util.j.a(v1_10.n(), "个人信息内容获取moreNode 企业用户");
                        v0_0.f();
                        v0_0.P0(2000);
                        v0_0.f();
                        v0_0.P0(2000);
                        return 1;
                    }
                }
                if ((v13_4 != null) && (!android.text.TextUtils.isEmpty(v13_4.Q0()))) {
                    String v13_7 = String.valueOf(v13_4.getText()).substring(4);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_7, "this as java.lang.String).substring(startIndex)");
                    p12.setThirdFriendId(kotlin.text.StringsKt.trim(v13_7).toString());
                    String v13_10 = v1_10.n();
                    String v1_2 = p12.getThirdFriendNickName();
                    String v12_1 = p12.getThirdFriendId();
                    StringBuilder v2_3 = new StringBuilder();
                    v2_3.append("个人信息内容获取moreNode !=");
                    v2_3.append(v1_2);
                    v2_3.append("  historyModel.sendId ----");
                    v2_3.append(v12_1);
                    com.yunke.util.j.a(v13_10, v2_3.toString());
                    v0_0.f();
                    v0_0.P0(2000);
                    v0_0.f();
                    v0_0.P0(2000);
                    return 1;
                } else {
                    com.yunke.util.j.a(v1_10.n(), "个人信息内容获取失败");
                    v0_0.f();
                    v0_0.P0(2500);
                    v0_0.f();
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final boolean n(com.yunke.rpa.uni.UiObject p3)
    {
        if ((p3.getText() != null) && (new kotlin.text.Regex(".*?(\\(\\d+\\))$").matches(kotlin.text.StringsKt.trim(String.valueOf(p3.getText())).toString()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean o(String p3)
    {
        return (new kotlin.text.Regex(".*?(\\(\\d+\\))$").matches(kotlin.text.StringsKt.trim(p3).toString()) ^ 1);
    }

    private final String p(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p13)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        String v2_0 = v0_0.q("android.widget.ImageView").v("聊天信息").w0(1).P(2000);
        if (v2_0 == null) {
            v0_0.q("android.widget.ImageView").v("更多信息").w0(1).P(2000);
        }
        if (v2_0 == null) {
            String v8_3 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "ID_CHATTING_MORE");
            v0_0.X(v8_3).P(500);
        }
        if (v2_0 != null) {
            String v2_7;
            v2_0.q0();
            v0_0.P0(2000);
            String v2_6 = v0_0.q("android.widget.ImageView").v("聊天信息").w0(1).P(2000);
            java.util.List v11 = 0;
            if (v2_6 == null) {
                v2_7 = 0;
            } else {
                v2_6.s();
                v0_0.P0(1500);
                v2_7 = kotlin.Unit.INSTANCE;
            }
            if (v2_7 == null) {
                StringBuilder v1_15;
                StringBuilder v1_14 = v0_0.q("android.widget.ImageView").v("更多信息").w0(1).P(2000);
                if (v1_14 == null) {
                    v1_15 = 0;
                } else {
                    v1_14.s();
                    v0_0.P0(1500);
                    v1_15 = kotlin.Unit.INSTANCE;
                }
                if (v1_15 == null) {
                    return "";
                }
            }
            StringBuilder v1_16 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v1_16.n(), "进入页面");
            com.yunke.rpa.uni.UiObject v3_3 = v0_0.q("android.widget.TextView").o0("聊天信息").w0(1).P(2000);
            if (v3_3 == null) {
                return "";
            } else {
                if (android.text.TextUtils.isEmpty(p13.getThirdFriendNickName())) {
                    StringBuilder v1_17 = v1_16.n();
                    int v5_5 = v3_3.getText();
                    int v6_2 = new StringBuilder();
                    v6_2.append("查询到--");
                    v6_2.append(v5_5);
                    com.yunke.util.j.a(v1_17, v6_2.toString());
                    v0_0.P0(1000);
                    StringBuilder v1_3 = v0_0.q("android.widget.ListView").w0(1).P(1500);
                    if (v1_3 != null) {
                        if (v1_3.p() > 2) {
                            int v5_2 = 0;
                            StringBuilder v1_4 = v1_3.o(0);
                            if (v1_4 != null) {
                                v11 = v1_4.I(v0_0.q("android.widget.TextView").w0(1));
                            }
                            if (v11 != null) {
                                String v0_3 = v11.size();
                                while (v5_2 < v0_3) {
                                    if (android.text.TextUtils.isEmpty(((com.yunke.rpa.uni.UiObject) v11.get(v5_2)).Q0())) {
                                        v5_2++;
                                    } else {
                                        p13.setThirdFriendNickName(((com.yunke.rpa.uni.UiObject) v11.get(v5_2)).Q0());
                                        String v13_2 = com.yunke.helper.script.Script.a.n();
                                        String v0_9 = ((com.yunke.rpa.uni.UiObject) v11.get(v5_2)).Q0();
                                        StringBuilder v1_10 = new StringBuilder();
                                        v1_10.append("name=");
                                        v1_10.append(v0_9);
                                        com.yunke.util.j.a(v13_2, v1_10.toString());
                                        break;
                                    }
                                }
                            }
                        }
                        v11 = kotlin.Unit.INSTANCE;
                    }
                    if (v11 == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有查到---");
                    }
                }
                return v3_3.Q0();
            }
        } else {
            return "";
        }
    }

    private final boolean s(com.yunke.rpa.uni.UiObject p3)
    {
        if (p3 != 0) {
            if (p3.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean t(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a p8, String p9)
    {
        if ((p8 != null) && ((p9) && (p9.length() != 0))) {
            boolean v9_1 = kotlin.text.StringsKt.split$default(p9, new String[] {","}), 0, 0, 6, 0);
            String v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_1, 10));
            boolean v9_2 = v9_1.iterator();
            while (v9_2.hasNext()) {
                v0_1.add(kotlin.text.StringsKt.trim(((String) v9_2.next())).toString());
            }
            String v2_0;
            boolean v9_4 = kotlin.collections.CollectionsKt.toSet(v0_1).contains(p8.c());
            String v0_5 = com.yunke.helper.script.Script.a.n();
            String v1_4 = p8.d();
            String v8_1 = p8.c();
            if (!v9_4) {
                v2_0 = "跳过";
            } else {
                v2_0 = "允许";
            }
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("媒体类型检查 - ");
            v3_2.append(v1_4);
            v3_2.append("(");
            v3_2.append(v8_1);
            v3_2.append("): ");
            v3_2.append(v2_0);
            com.yunke.util.j.a(v0_5, v3_2.toString());
            return v9_4;
        } else {
            return 0;
        }
    }

    private final void u()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_4 = v0.z("聊天信息").m("ImageView").P(-1);
        if (v1_4 != 0) {
            v1_4.p0();
            v0.P0(2000);
        }
        return;
    }

    private final boolean w(String p6)
    {
        if ((p6) && (!android.text.TextUtils.isEmpty(p6))) {
            if (!kotlin.text.StringsKt.contains$default(p6, "1", 0, 2, 0)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean x(String p6)
    {
        if ((p6) && (p6.length() != 0)) {
            boolean v6_3 = kotlin.text.StringsKt.trim(p6).toString();
            if (!new kotlin.text.Regex(".*\\d{1,2}:\\d{2}.*").matches(v6_3)) {
                if ((!kotlin.text.StringsKt.startsWith$default(v6_3, "昨天", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v6_3, "前天", 0, 2, 0))) {
                    if (!new kotlin.text.Regex("(星期|周)[一二三四五六日天].*").matches(v6_3)) {
                        if (!new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日.*").matches(v6_3)) {
                            if (!new kotlin.text.Regex("\\d{4}年.*").matches(v6_3)) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final String y(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p20)
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.rpa.api.By.a;
        Object v1_8 = v0_0.z("更多信息").m("ImageView").P(-1);
        if (v1_8 == null) {
            Object v1_3 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.c(v1_3.n(), "点击更多----000");
            String v6_4 = v0_0.z("聊天信息").m("ImageView").P(-1);
            if (v6_4 != null) {
                v1_8 = v6_4;
            } else {
                com.yunke.util.j.c(v1_3.n(), "点击更多----000---111");
                Object v1_10 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "ID_CHATTING_MORE");
                v1_8 = v0_0.X(v1_10).m("ImageView").P(-1);
            }
        }
        String v6_0 = 0;
        if (v1_8 != null) {
            v1_8.p0();
            v0_0.P0(2000);
            this.u().A(p20);
            Object v1_7 = "获取群昵称==";
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取群昵称==");
            int v9_4 = 0;
            while(true) {
                com.yunke.rpa.api.By v10 = com.yunke.rpa.api.By.a;
                v10.P0(1000);
                long v11_7 = v10.q("android.widget.TextView").n0("我在群里的昵称").w0(1).P(1000);
                if (v11_7 != 0) {
                    break;
                }
                String v20_1 = v1_7;
                v10.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4603579539098121011)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), 1500);
                v10.P0(2500);
                v9_4++;
                if (v9_4 < 8) {
                    v1_7 = v20_1;
                } else {
                    if (v10.z("聊天信息").m("ImageView").P(-1) == null) {
                        v10.f();
                    }
                    v10.P0(2000);
                    return 0;
                }
            }
            String v20_2 = v1_7;
            Object v1_17 = v10.q("android.widget.TextView").w0(1).F(2000);
            if (v1_17 != null) {
                int v2_7 = new java.util.ArrayList();
                Object v1_18 = v1_17.iterator();
                while (v1_18.hasNext()) {
                    boolean v3_4 = v1_18.next();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v3_4), v11_7)) {
                        v2_7.add(v3_4);
                    }
                }
                Object v1_20 = new java.util.ArrayList();
                int v2_8 = v2_7.iterator();
                while (v2_8.hasNext()) {
                    java.util.Iterator v15_0;
                    boolean v3_3 = v2_8.next();
                    int v4_6 = ((com.yunke.rpa.uni.UiObject) v3_3).l();
                    if ((v4_6.top >= v11_7.l().bottom) || (v4_6.bottom <= v11_7.l().top)) {
                        v15_0 = 0;
                    } else {
                        v15_0 = 1;
                    }
                    int v4_8;
                    if (v4_6.left < v11_7.l().right) {
                        v4_8 = 0;
                    } else {
                        v4_8 = 1;
                    }
                    if ((v15_0 != null) && (v4_8 != 0)) {
                        v1_20.add(v3_3);
                    }
                }
                Object v1_1;
                com.yunke.rpa.api.By v0_14 = v1_20.iterator();
                if (v0_14.hasNext()) {
                    v1_1 = v0_14.next();
                    if (v0_14.hasNext()) {
                        int v2_3 = ((com.yunke.rpa.uni.UiObject) v1_1).l().left;
                        do {
                            boolean v3_0 = v0_14.next();
                            int v4_3 = ((com.yunke.rpa.uni.UiObject) v3_0).l().left;
                            if (v2_3 > v4_3) {
                                v1_1 = v3_0;
                                v2_3 = v4_3;
                            }
                        } while(v0_14.hasNext());
                    }
                } else {
                    v1_1 = 0;
                }
                Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                if (v1_2 != null) {
                    v6_0 = v1_2.Q0();
                }
                com.yunke.rpa.api.By v0_2 = com.yunke.helper.script.Script.a.n();
                Object v1_5 = new StringBuilder();
                v1_5.append(v20_2);
                v1_5.append(v6_0);
                com.yunke.util.j.a(v0_2, v1_5.toString());
                com.yunke.rpa.api.By v0_3 = com.yunke.rpa.api.By.a;
                v0_3.f();
                v0_3.P0(2000);
                return v6_0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean z(boolean p1, int p2)
    {
        return 1;
    }

    public final Object C(com.yunke.util.WechatFileUtil$FileType p13, kotlin.coroutines.Continuation p14)
    {
        String v0_8;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$e)) {
            v0_8 = new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$e(this, p14);
        } else {
            v0_8 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$e) p14);
            StringBuilder v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$e) p14).h;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$e) p14).h = (v1_5 - -2147483648);
            }
        }
        kotlin.jvm.internal.Ref$ObjectRef v7_2;
        retrofit2.Response v8_3;
        String v2_1;
        Object v14_8;
        retrofit2.Response v8_4;
        com.yunke.entity.YunkeDataEntity v9_7;
        kotlin.jvm.internal.Ref$ObjectRef v7_1;
        kotlin.Pair v13_8;
        String v2_3;
        Object v14_2 = v0_8.f;
        StringBuilder v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_8.h;
        String v4 = 0;
        String v5 = "";
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            v14_8 = new kotlin.jvm.internal.Ref$ObjectRef();
            v14_8.element = "";
            v2_3 = new kotlin.jvm.internal.Ref$ObjectRef();
            v2_3.element = "";
            v7_2 = 4;
            v8_4 = 0;
            if ((v8_4 >= v7_2) || (!android.text.TextUtils.isEmpty(((CharSequence) v14_8.element)))) {
                kotlin.Pair v13_11 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v13_11.n(), "结束");
                String v0_10 = v13_11.n();
                StringBuilder v1_7 = v14_8.element;
                String v3_6 = new StringBuilder();
                v3_6.append("上传内容");
                v3_6.append(v1_7);
                com.yunke.util.j.a(v0_10, v3_6.toString());
                if (!android.text.TextUtils.isEmpty(((CharSequence) v14_8.element))) {
                    String v0_16 = new java.io.File(((String) v14_8.element));
                    Object v14_3 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v0_16.getName(), okhttp3.RequestBody.Companion.create(v0_16, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                    kotlin.Pair v13_1 = v13_11.n();
                    String v0_4 = com.blankj.utilcode.util.k0.v(v14_3.body());
                    StringBuilder v1_3 = new StringBuilder();
                    v1_3.append("uploadAvatar ");
                    v1_3.append(v0_4);
                    v1_3.append(" ");
                    com.yunke.util.j.a(v13_1, v1_3.toString());
                    kotlin.Pair v13_3 = ((com.yunke.entity.YunkeDataEntity) v14_3.body());
                    if (v13_3 != null) {
                        kotlin.Pair v13_5 = ((com.yunke.common.net.entity.FileEntity) v13_3.getData());
                        if (v13_5 != null) {
                            v4 = v13_5.getFilePath();
                        }
                    }
                    if (v4 != null) {
                        v5 = v4;
                    }
                    return new kotlin.Pair(v2_3.element, v5);
                } else {
                    return 0;
                }
            } else {
                retrofit2.Response v8_2 = (v8_4 + 1);
                com.yunke.entity.YunkeDataEntity v9_3 = com.yunke.helper.script.Script.a.n();
                String v10_2 = new StringBuilder();
                v10_2.append("准备获取公共内容，第");
                v10_2.append(v8_2);
                v10_2.append("次尝试");
                com.yunke.util.j.a(v9_3, v10_2.toString());
                v0_8.a = p13;
                v0_8.b = v14_8;
                v0_8.c = v2_3;
                v0_8.d = v7_2;
                v0_8.e = v8_2;
                v0_8.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(5000, v0_8) != v1_4) {
                    v7_1 = v2_3;
                    v2_1 = v7_2;
                    v9_7 = p13;
                    v13_8 = v8_2;
                    v8_3 = v14_8;
                    Object v14_5 = kotlinx.coroutines.Dispatchers.getMain();
                    String v10_5 = new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$f(v9_7, v8_3, v7_1, 0);
                    v0_8.a = v9_7;
                    v0_8.b = v8_3;
                    v0_8.c = v7_1;
                    v0_8.d = v2_1;
                    v0_8.e = v13_8;
                    v0_8.h = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v14_5, v10_5, v0_8) == v1_4) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v13_8 = v0_8.e;
                v2_1 = v0_8.d;
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_8.c);
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_8.b);
                v9_7 = ((com.yunke.util.WechatFileUtil$FileType) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v13_8 = v0_8.e;
                    v2_1 = v0_8.d;
                    v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_8.c);
                    v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_8.b);
                    v9_7 = ((com.yunke.util.WechatFileUtil$FileType) v0_8.a);
                    kotlin.ResultKt.throwOnFailure(v14_2);
                    v7_2 = v2_1;
                    v2_3 = v7_1;
                    v14_8 = v8_3;
                    v8_4 = v13_8;
                    p13 = v9_7;
                }
            }
        }
        return v1_4;
    }

    public final void K(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f = p1;
        return;
    }

    public final void L(int p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e = p1;
        return;
    }

    public final void M(int p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g = p1;
        return;
    }

    public final void N(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.d = p1;
        return;
    }

    public final boolean O(String p7, com.yunke.repository.db.table.AppInstanceModel p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        if (com.yunke.helper.util.g.P()) {
            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.d = 0;
            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.clear();
            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e = p9;
            String v9_2 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.p();
            if ((v9_2 != null) && (!android.text.TextUtils.isEmpty(v9_2.getMsgType()))) {
                if ((!kotlin.text.StringsKt.contains$default(v9_2.getMsgType(), "1", 0, 2, 0)) || (!kotlin.text.StringsKt.contains$default(v9_2.getMsgType(), "2", 0, 2, 0))) {
                    if (!kotlin.text.StringsKt.contains$default(v9_2.getMsgType(), "1", 0, 2, 0)) {
                        if (kotlin.text.StringsKt.contains$default(v9_2.getMsgType(), "2", 0, 2, 0)) {
                            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e = 2;
                        }
                    } else {
                        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e = 1;
                    }
                } else {
                    com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e = 0;
                }
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), com.yunke.util.GsonUtils.a.d(v9_2));
            }
            if (com.yunke.helper.util.g.P()) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_GET_MSG");
                boolean v7_1 = this.Q(p7, p8);
                if (!com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b.isEmpty()) {
                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.v(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.b, 0);
                }
                com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.d, "wechat", p8);
                return v7_1;
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object c(com.yunke.rpa.uni.UiObject p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.rpa.api.By v2_1;
        if (!(p18 instanceof com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$c)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$c(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$c) p18);
            kotlin.Unit v3_50 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$c) p18).d;
            if ((v3_50 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$c) p18).d = (v3_50 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$c v6 = v2_1;
        kotlin.Unit v3_39;
        com.yunke.rpa.uni.UiObject v11_0;
        kotlin.Unit v3_21;
        kotlin.Unit v3_3;
        kotlin.Unit v3_8;
        kotlin.Unit v3_31;
        long v12;
        kotlin.Unit v3_13;
        kotlin.Unit v3_55;
        kotlin.Unit v3_19;
        kotlin.Unit v3_33;
        int v18_1;
        Boolean v1_4;
        Boolean v1_2 = v6.b;
        com.yunke.rpa.api.By v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v15 = 0;
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                p17.q0();
                v6.a = this;
                v6.d = 1;
                v18_1 = 0;
                if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v2_2) {
                    v3_55 = this;
                    Boolean v1_1 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("更多信息").w0(1);
                    v6.a = v3_55;
                    v6.d = 2;
                    v1_2 = v1_1.l0(1000, v6);
                    if (v1_2 != v2_2) {
                        v11_0 = v3_55;
                        if (((com.yunke.rpa.uni.UiObject) v1_2) != null) {
                            v12 = 1000;
                            v1_4 = 1;
                            kotlin.Unit v3_12 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("更多信息").w0(v1_4);
                            v6.a = v11_0;
                            v6.d = 5;
                            v3_13 = v3_12.l0(v12, v6);
                            if (v3_13 != v2_2) {
                                kotlin.Unit v3_14 = ((com.yunke.rpa.uni.UiObject) v3_13);
                                if (v3_14 == null) {
                                    kotlin.Unit v3_18 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("更多").w0(v1_4);
                                    v6.a = 0;
                                    v6.d = 8;
                                    v3_19 = v3_18.l0(v12, v6);
                                    if (v3_19 != v2_2) {
                                        kotlin.Unit v3_20 = ((com.yunke.rpa.uni.UiObject) v3_19);
                                        if (v3_20 == null) {
                                            v3_21 = 0;
                                            if (v3_21 != null) {
                                                kotlin.Unit v3_38 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("保存").w0(v1_4);
                                                v6.a = 0;
                                                v6.d = 10;
                                                v3_39 = v3_38.l0(v12, v6);
                                                if (v3_39 != v2_2) {
                                                    kotlin.Unit v3_40 = ((com.yunke.rpa.uni.UiObject) v3_39);
                                                    if (v3_40 == null) {
                                                    } else {
                                                        v3_40.q0();
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击文件保存");
                                                        v6.d = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                            v15 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
                                            }
                                        } else {
                                            v3_20.q0();
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击文件更多信息2");
                                            v6.d = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                v3_21 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v3_14.q0();
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击文件更多信息");
                                    v6.a = v11_0;
                                    v6.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                        v3_31 = v11_0;
                                        long v4_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("文件大小:").w0(v1_4);
                                        v6.a = v3_31;
                                        v6.d = 7;
                                        v3_33 = v4_10.l0(v12, v6);
                                        if (v3_33 != v2_2) {
                                            if (((com.yunke.rpa.uni.UiObject) v3_33) != null) {
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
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
                            kotlin.Unit v3_2 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("用其他应用打开").w0(1);
                            v6.a = v11_0;
                            v6.d = 3;
                            v12 = 1000;
                            v1_4 = 1;
                            v3_3 = com.yunke.rpa.uni.BySelector.m0(v3_2, 0, v6, 1, 0);
                            if (v3_3 != v2_2) {
                                if (((com.yunke.rpa.uni.UiObject) v3_3) == null) {
                                } else {
                                    com.yunke.rpa.api.By.a.f();
                                    v6.a = v11_0;
                                    v6.d = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(v12, v6) != v2_2) {
                                        v3_8 = v11_0;
                                        v11_0 = v3_8;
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
                v3_55 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_1 = 0;
                break;
            case 2:
                v3_55 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_1 = 0;
                break;
            case 3:
                kotlin.Unit v3_53 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_0 = v3_53;
                v12 = 1000;
                v18_1 = 0;
                v3_3 = v1_2;
                v1_4 = 1;
                break;
            case 4:
                v3_8 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12 = 1000;
                v1_4 = 1;
                v18_1 = 0;
                break;
            case 5:
                kotlin.Unit v3_49 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_0 = v3_49;
                v12 = 1000;
                v18_1 = 0;
                v3_13 = v1_2;
                v1_4 = 1;
                break;
            case 6:
                v3_31 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12 = 1000;
                v1_4 = 1;
                v18_1 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_33 = v1_2;
                v12 = 1000;
                v1_4 = 1;
                v18_1 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_19 = v1_2;
                v12 = 1000;
                v1_4 = 1;
                v18_1 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12 = 1000;
                v1_4 = 1;
                v18_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_39 = v1_2;
                v1_4 = 1;
                v18_1 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_4 = 1;
                v18_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v15 != null) {
            com.yunke.rpa.api.By.a.f();
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_4);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
        }
    }

    public final Object d(com.yunke.rpa.uni.UiObject p17, boolean p18, com.yunke.rpa.uni.UiObject p19, com.yunke.rpa.uni.UiObject p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$d)) {
            v1_1 = new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$d(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$d) p21);
            com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$d) p21).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$d) p21).c = (v2_2 - -2147483648);
            }
        }
        Object v0_2;
        Object v0_13;
        Object v0_1 = v1_1.a;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v5 = 0;
        switch (v1_1.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                if ((p18) || (p19 == null)) {
                    if ((!p18) || (p20 == null)) {
                        p17.q0();
                        v1_1.c = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2500, v1_1) != v3_0) {
                            Object v0_46 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").v("图像").w0(1);
                            v1_1.c = 3;
                            v0_1 = v0_46.l0(1000, v1_1);
                            if (v0_1 != v3_0) {
                                v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                if (v0_2 != null) {
                                    if (v0_2 != null) {
                                        Object v0_11 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/d2y").w0(1);
                                        v1_1.c = 5;
                                        v0_1 = v0_11.l0(1000, v1_1);
                                        if (v0_1 != v3_0) {
                                            Object v0_12 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                            if (v0_12 == null) {
                                                v0_13 = 0;
                                                if (v0_13 != null) {
                                                    Object v0_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("再次保存").w0(1);
                                                    v1_1.c = 7;
                                                    v0_1 = v0_21.l0(1000, v1_1);
                                                    if (v0_1 != v3_0) {
                                                        Object v0_22 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                        if (v0_22 == null) {
                                                            if (v5 != null) {
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有点击再次保存");
                                                                v1_1.c = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            }
                                                        } else {
                                                            v0_22.q0();
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击再次保存");
                                                            v1_1.c = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                v5 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                v0_12.q0();
                                                v1_1.c = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击保存");
                                                    v0_13 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到倍速");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到图像");
                                    Object v0_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("倍速").w0(1);
                                    v1_1.c = 4;
                                    v0_1 = v0_8.l0(1000, v1_1);
                                    if (v0_1 != v3_0) {
                                        v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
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
                        Object v0_40 = (p20.l().left + ((p20.l().right - p20.l().left) / 8));
                        String v4_18 = (p20.l().top + ((p20.l().bottom - p20.l().top) / 2));
                        com.yunke.rpa.api.By v13_7 = com.yunke.helper.script.Script.a.n();
                        String v14_3 = new StringBuilder();
                        v14_3.append("x=");
                        v14_3.append(v0_40);
                        v14_3.append("----y=");
                        v14_3.append(v4_18);
                        com.yunke.util.j.a(v13_7, v14_3.toString());
                        v1_1.c = 1;
                        if (com.yunke.rpa.api.By.a.P(v0_40, v4_18, v1_1) != v3_0) {
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    p19.q0();
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.rpa.api.By.a.f();
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final boolean e()
    {
        int v0_1 = com.yunke.rpa.api.By.a.q("TextView").n0("微信").w0(1).P(200);
        if (v0_1 == 0) {
            return 0;
        } else {
            v0_1.g0();
            return 1;
        }
    }

    public final int h()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.g;
    }

    public final boolean q()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.f;
    }

    public final int r()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.e;
    }

    public final boolean v()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.d;
    }
}
