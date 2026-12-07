package com.yunke.helper.script.sendprivatemsg;
public final class XHSGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static long e;
    private static boolean f;
    private static boolean g;
    private static int h;
    private static boolean i;
    private static int j;
    public static final int k;

    static XHSGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.g = 1;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.k = 8;
        return;
    }

    private XHSGetSendPrivateMsg()
    {
        return;
    }

    static synthetic boolean A(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.z(p1);
    }

    private final boolean B(String p39)
    {
        while (!this.e()) {
            boolean v1_15 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v1_15.n(), "进入陌生人私信列表");
            com.yunke.rpa.api.By.a.P0(3000);
            StringBuilder v3_1 = this.p();
            int v4_5 = 1;
            if (v3_1 != null) {
                int v5 = v3_1.p();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                boolean v1_2 = v1_15.n();
                int v6_8 = new StringBuilder();
                v6_8.append("准备获取陌生人未读消息count==");
                v6_8.append(v5);
                com.yunke.util.j.a(v1_2, v6_8.toString());
                boolean v1_8 = 0;
                while (v1_8 < v5) {
                    if (!this.e()) {
                        com.yunke.rpa.uni.UiObject v10_16;
                        com.yunke.rpa.api.By v9_13 = v3_1.o(v1_8);
                        if (v9_13 != null) {
                            com.yunke.rpa.uni.UiObject v10_20 = com.yunke.rpa.api.By.a;
                            int v11_13 = v9_13.N(v10_20.q("android.widget.RelativeLayout").w0(v4_5));
                            if (v11_13 != 0) {
                                int v16_1;
                                int v11_9 = v11_13.F();
                                if (!android.text.TextUtils.isEmpty(v11_9)) {
                                    v16_1 = v4_5;
                                } else {
                                    com.yunke.rpa.uni.UiObject v10_22 = v9_13.I(v10_20.q("android.widget.TextView"));
                                    v16_1 = v4_5;
                                    if (v10_22.size() != 4) {
                                        int v4_12 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.a.c(v10_22);
                                        if (v4_12 != 0) {
                                            v11_9 = v4_12;
                                        }
                                    } else {
                                        if (kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v10_22.get((v10_22.size() - 1))).Q0()) != null) {
                                            int v4_20 = v10_22.size();
                                            v11_9 = "";
                                            long v13_3 = 0;
                                            while (v13_3 < v4_20) {
                                                int v6_11;
                                                String vtmp45 = ((com.yunke.rpa.uni.UiObject) v10_22.get(v13_3)).Q0();
                                                if (v13_3 != (v10_22.size() - 1)) {
                                                    v6_11 = vtmp45;
                                                } else {
                                                    v6_11 = "有未读消息";
                                                }
                                                String v7_6 = new StringBuilder();
                                                v7_6.append(v11_9);
                                                v7_6.append(v6_11);
                                                v7_6.append(",");
                                                v11_9 = v7_6.toString();
                                                v13_3++;
                                            }
                                        }
                                    }
                                }
                                int v4_21 = com.yunke.helper.script.Script.a;
                                int v6_13 = v4_21.n();
                                String v7_8 = new StringBuilder();
                                v7_8.append("准备获取陌生人privateBtn");
                                v7_8.append(0);
                                v7_8.append("---");
                                v7_8.append(v11_9);
                                com.yunke.util.j.a(v6_13, v7_8.toString());
                                if ((v11_9 != 0) && (!android.text.TextUtils.isEmpty(v11_9))) {
                                    if (kotlin.text.StringsKt.contains$default(v11_9, "未读", 0, 2, 0)) {
                                        if (!this.e()) {
                                            int v6_4 = this.h(v11_9);
                                            if ((v6_4 == 0) && (kotlin.text.StringsKt.contains$default(v11_9, "有未读消息", 0, 2, 0))) {
                                                v6_4 = v16_1;
                                            }
                                            int v4_1 = v4_21.n();
                                            com.yunke.rpa.uni.UiObject v10_2 = new StringBuilder();
                                            v10_2.append("准备获取陌生人未读消息数");
                                            v10_2.append(v6_4);
                                            com.yunke.util.j.a(v4_1, v10_2.toString());
                                            if (v6_4 > 0) {
                                                if ((!v9_13.isClickable()) || (!v9_13.isEnabled())) {
                                                    com.yunke.rpa.uni.UiObject.s0(v9_13, 0, 0, 2, 0);
                                                } else {
                                                    com.yunke.rpa.uni.UiObject.u(v9_13, 0, 0, 2, 0);
                                                }
                                                com.yunke.rpa.api.By.a.P0(1500);
                                                int v4_6 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                v4_6.setType("message_reply_xhs");
                                                com.yunke.rpa.api.By v9_2 = kotlin.text.StringsKt.split$default(v11_9, new String[] {","}), 0, 0, 6, 0);
                                                com.yunke.rpa.uni.UiObject v10_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_2, 10));
                                                com.yunke.rpa.api.By v9_3 = v9_2.iterator();
                                                while (v9_3.hasNext()) {
                                                    v10_5.add(kotlin.text.StringsKt.trim(((String) v9_3.next())).toString());
                                                }
                                                com.yunke.rpa.api.By v9_5 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v10_5));
                                                if (!android.text.TextUtils.isEmpty(v9_5)) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_5);
                                                    if (this.n(v4_6, v9_5)) {
                                                        com.yunke.rpa.api.By v9_7 = com.yunke.rpa.api.By.a;
                                                        com.yunke.rpa.api.By.Q0(v9_7, 0, v16_1, 0);
                                                        com.yunke.rpa.uni.UiObject v10_8 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                                                        if (v10_8 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                            v10_8 = 0;
                                                        }
                                                        v4_6.setThirdUserId(v10_8.getId());
                                                        com.yunke.rpa.uni.UiObject v10_10 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                                                        if (v10_10 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                            v10_10 = 0;
                                                        }
                                                        v4_6.setThirdUserNickName(v10_10.getName());
                                                        com.yunke.rpa.uni.UiObject v10_15 = v9_7.z("确认聊天").w0(1).P(2000);
                                                        if (v10_15 != null) {
                                                            com.yunke.rpa.uni.UiObject.s0(v10_15, 0, 0, 2, 0);
                                                            v9_7.P0(2000);
                                                        }
                                                        this.k(p39, v6_4, v4_6);
                                                    }
                                                } else {
                                                    if (v1_8 != (v5 - 1)) {
                                                        v10_16 = v16_1;
                                                        v1_8++;
                                                        v4_5 = v10_16;
                                                    } else {
                                                        if (this.E(v3_1)) {
                                                            com.yunke.rpa.uni.UiObject v10_17 = v16_1;
                                                            com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v10_17, 0);
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取陌生人私信中");
                                                        } else {
                                                            return v16_1;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            return 0;
                                        }
                                    }
                                    if (v1_8 == (v5 - 1)) {
                                        if (this.E(v3_1)) {
                                            v10_17 = 1;
                                        } else {
                                            String v2_2 = com.yunke.helper.script.Script.a.n();
                                            StringBuilder v3_3 = new StringBuilder();
                                            v3_3.append("1111000");
                                            v3_3.append(v1_8);
                                            v3_3.append("---");
                                            v3_3.append(v5);
                                            com.yunke.util.j.a(v2_2, v3_3.toString());
                                            return 1;
                                        }
                                    }
                                } else {
                                    if (v1_8 == (v5 - 1)) {
                                        com.yunke.util.j.a(v4_21.n(), "111");
                                        if (this.E(v3_1)) {
                                        } else {
                                            return 1;
                                        }
                                    }
                                }
                                v10_16 = 1;
                            } else {
                                if (v1_8 != (v5 - 1)) {
                                    v10_16 = v4_5;
                                } else {
                                    String v2_6 = com.yunke.helper.script.Script.a.n();
                                    com.yunke.rpa.api.By v9_10 = new StringBuilder();
                                    v9_10.append("000");
                                    v9_10.append(v1_8);
                                    v9_10.append("---");
                                    v9_10.append(v5);
                                    com.yunke.util.j.a(v2_6, v9_10.toString());
                                    if (this.E(v3_1)) {
                                        break;
                                    }
                                    return v4_5;
                                }
                            }
                        } else {
                            if (v1_8 != (v5 - 1)) {
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                if (this.E(v3_1)) {
                                    break;
                                }
                                return v4_5;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                v10_17 = v4_5;
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final void C(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.e) > 1000) {
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.e = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final void D()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean E(com.yunke.rpa.uni.UiObject p4)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
        return com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
    }

    private final boolean F()
    {
        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b);
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v0_2, 0, 2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_xhs");
                if (v0_6) {
                    com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.d = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    public static synthetic boolean K(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.J(p1, p2);
    }

    private final boolean L(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        this.D();
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), p6);
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b.clear();
        if (!this.e()) {
            if (p7 != null) {
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p7.getIndex());
                this.r();
            } else {
                int v4_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                com.yunke.helper.script.util.XhsScriptUtil.a.i(v4_1);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                this.r();
            }
            int v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            boolean v6_3 = com.yunke.helper.utils.AppUtils.a.l(v3_3);
            String v0_1 = v0_0.n();
            int v2_2 = new StringBuilder();
            v2_2.append("appVersion:");
            v2_2.append(v6_3);
            com.yunke.util.j.a(v0_1, v2_2.toString());
            String v0_3 = new StringBuilder();
            v0_3.append("已装版本：小红书V");
            v0_3.append(v6_3);
            this.C(v0_3.toString());
            boolean v6_5 = com.yunke.helper.script.util.WeworkScriptUtil.a;
            v6_5.l();
            if (!this.e()) {
                com.yunke.rpa.api.By.a.P0(2000);
                if (com.yunke.helper.script.XhsExtensionGuestScript.v0(com.yunke.helper.script.XhsExtensionGuestScript.a, 0, 1, 0)) {
                    if (!this.e()) {
                        v6_5.s();
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                        if (!android.text.TextUtils.isEmpty(this.l().getId())) {
                            if (!this.e()) {
                                if ((this.P()) || (this.P())) {
                                    if (!this.e()) {
                                        this.z(p7);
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
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean M(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.L(p1, p2);
    }

    private final boolean N(String p9, com.yunke.repository.db.table.AppInstanceModel p10, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p11)
    {
        if (!this.s(p9)) {
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a.x(1);
            long v10_1 = this.q(p9);
            int v6 = this.h(p9);
            if ((v6 == 0) && (kotlin.text.StringsKt.contains$default(p9, "有未读消息", 0, 2, 0))) {
                v6 = 3;
            }
            p11.setThirdFriendNickName(v10_1);
            if (!android.text.TextUtils.isEmpty(p11.getThirdFriendNickName())) {
                String v9_5 = com.yunke.helper.script.Script.a.n();
                long v10_2 = p11.getThirdFriendNickName();
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("进入消息列表---historyModel.thirdFriendNickName---");
                v2_2.append(v10_2);
                com.yunke.util.j.a(v9_5, v2_2.toString());
                if (this.n(p11, p11.getThirdFriendNickName())) {
                    com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, 1, 0);
                    this.k("", v6, p11);
                }
            }
            com.yunke.rpa.api.By.a.P0(1000);
            return 1;
        } else {
            String v9_11 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.h(v9_11, 0, 0, 2, 0);
            com.yunke.rpa.api.By.Q0(v9_11, 0, 1, 0);
            return 0;
        }
    }

    static synthetic boolean O(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.N(p1, p2, p3);
    }

    private final boolean P()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_4.q("android.view.ViewGroup").z("消息").w0(1).P(1000);
        if (v1_4 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
            v0_4.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p5)
    {
        int v0_0 = p4.getUnreads();
        if ((v0_0 == 0) || (!v0_0.isEmpty())) {
            int v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_2.next()).getContent(), p5.getContent())) {
                    return;
                }
            }
        }
        p4.getUnreads().add(0, p5);
        return;
    }

    private final void b(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4)
    {
        java.util.List v0_0 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next()).getThirdFriendId(), p4.getThirdFriendId())) {
                    return;
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b.add(p4);
        return;
    }

    private final String c(java.util.List p5)
    {
        if (!p5.isEmpty()) {
            String v0_2 = this.i(p5);
            if (v0_2 != null) {
                String v2_0 = kotlin.text.StringsKt.toIntOrNull(v0_2.Q0());
                if (v2_0 == null) {
                    return 0;
                } else {
                    if (v2_0.intValue() > 0) {
                        StringBuilder v1_1 = new StringBuilder();
                        String v5_1 = p5.iterator();
                        while (v5_1.hasNext()) {
                            String v2_5;
                            String v2_4 = ((com.yunke.rpa.uni.UiObject) v5_1.next());
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, v0_2)) {
                                v2_5 = v2_4.Q0();
                            } else {
                                v2_5 = "有未读消息";
                            }
                            v1_1.append(v2_5);
                            v1_1.append(",");
                        }
                        String v5_2 = v1_1.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "StringBuilder().apply(builderAction).toString()");
                        return v5_2;
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean d(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p12, String p13)
    {
        String v0_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(2000);
        if (v0_5 != null) {
            int v5_0 = (v0_5.p() - 1);
            while (-1 < v5_0) {
                int v6_1 = v0_5.o(v5_0);
                if ((v6_1 != 0) && (v6_1.isVisibleToUser())) {
                    com.yunke.rpa.api.By v7_1 = com.yunke.rpa.api.By.a;
                    com.yunke.rpa.uni.UiObject v9_3 = v6_1.N(v7_1.q("android.widget.ImageView").x("头像").w0(1));
                    if (v9_3 == null) {
                        v9_3 = v6_1.N(v7_1.q("android.widget.ImageView").w0(1));
                        if (v9_3 == null) {
                            v5_0--;
                        }
                    }
                    if (this.u(v9_3)) {
                        String v0_3 = com.yunke.helper.script.Script.a;
                        int v5_2 = v0_3.n();
                        int v6_3 = v9_3.l();
                        long v8_4 = new StringBuilder();
                        v8_4.append("点击头像==");
                        v8_4.append(v6_3);
                        v8_4.append("----");
                        com.yunke.util.j.a(v5_2, v8_4.toString());
                        com.yunke.rpa.uni.UiObject.s0(v9_3, 0, 0, 2, 0);
                        v7_1.P0(2000);
                        String v2_4 = v7_1.q("TextView").r0("小红书号：").P(3000);
                        if (v2_4 == null) {
                            com.yunke.util.j.a(v0_3.n(), "头像查询id==失败");
                            com.yunke.rpa.api.By.h(v7_1, 0, 0, 2, 0);
                            v7_1.P0(1000);
                            return 0;
                        } else {
                            String v2_6 = v2_4.Q0().substring(5);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "this as java.lang.String).substring(startIndex)");
                            String v2_8 = kotlin.text.StringsKt.trim(v2_6).toString();
                            p12.setThirdFriendId(v2_8);
                            p12.setThirdFriendNickName(p13);
                            com.yunke.rpa.api.By.h(v7_1, 0, 0, 2, 0);
                            v7_1.P0(1000);
                            String v12_2 = v0_3.n();
                            String v13_2 = new StringBuilder();
                            v13_2.append("头像查询id==");
                            v13_2.append(v2_8);
                            com.yunke.util.j.a(v12_2, v13_2.toString());
                            return 1;
                        }
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean e()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.j;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.j = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final boolean f(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p13, String p14)
    {
        String v1_0;
        String v0_0 = com.yunke.rpa.api.By.a;
        String v1_7 = v0_0.R0(p14).w0(1).P(2000);
        if (v1_7 == null) {
            v1_0 = 0;
        } else {
            com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
            com.yunke.rpa.uni.BySelector v8_0 = com.yunke.helper.script.Script.a;
            String v9_0 = v8_0.n();
            String v10_1 = new StringBuilder();
            v10_1.append("点击名称111==");
            v10_1.append(v1_7);
            v10_1.append("----");
            com.yunke.util.j.a(v9_0, v10_1.toString());
            com.yunke.rpa.uni.BySelector v8_1 = v8_0.n();
            String v9_2 = new StringBuilder();
            v9_2.append("点击名称==");
            v9_2.append(p14);
            v9_2.append("----");
            com.yunke.util.j.a(v8_1, v9_2.toString());
            v0_0.P0(2000);
            v1_0 = kotlin.Unit.INSTANCE;
        }
        if (v1_0 != null) {
            String v1_4 = com.yunke.helper.script.Script.a;
            com.yunke.rpa.uni.BySelector v8_2 = v1_4.n();
            String v9_4 = new StringBuilder();
            v9_4.append("查询名称==");
            v9_4.append(p14);
            com.yunke.util.j.a(v8_2, v9_4.toString());
            String v3_1 = v0_0.q("TextView").r0("小红书号：").P(2000);
            if (v3_1 == null) {
                com.yunke.util.j.a(v1_4.n(), "查询id==失败");
                return this.d(p13, p14);
            } else {
                String v3_3 = v3_1.Q0().substring(5);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "this as java.lang.String).substring(startIndex)");
                String v3_5 = kotlin.text.StringsKt.trim(v3_3).toString();
                p13.setThirdFriendId(v3_5);
                p13.setThirdFriendNickName(p14);
                com.yunke.rpa.api.By.h(v0_0, 0, 0, 2, 0);
                v0_0.P0(1000);
                boolean v13_3 = v1_4.n();
                String v14_2 = new StringBuilder();
                v14_2.append("查询id==");
                v14_2.append(v3_5);
                com.yunke.util.j.a(v13_3, v14_2.toString());
                return 1;
            }
        } else {
            return this.d(p13, p14);
        }
    }

    private final boolean g()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        android.view.accessibility.AccessibilityNodeInfo v1_1 = v0_0.q("android.view.ViewGroup").z("消息").w0(1).P(200);
        if (v1_1 == null) {
            return 0;
        } else {
            com.yunke.rpa.api.By.x(v0_0, v1_1.unwrap(), 0, 0, 4, 0);
            return 1;
        }
    }

    private final int h(String p5)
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

    private final com.yunke.rpa.uni.UiObject i(java.util.List p4)
    {
        if (!p4.isEmpty()) {
            java.util.Comparator v0_3 = new kotlin.jvm.functions.Function1[2];
            v0_3[0] = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg$a.a;
            v0_3[1] = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg$b.a;
            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.maxWithOrNull(p4, kotlin.comparisons.ComparisonsKt.compareBy(v0_3)));
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject j()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        com.yunke.rpa.uni.UiObject v0_1 = v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            com.yunke.rpa.uni.UiObject v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(0));
            if (v0_3 != null) {
                return v0_3;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean k(String p5, int p6, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p7)
    {
        boolean v5_1 = this.m(p5, p6, p7);
        if (p7.getUnreads().size() > 0) {
            this.b(p7);
            com.yunke.rpa.api.By v6_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            long v0_0 = p7.getThirdFriendNickName();
            int v1_1 = new StringBuilder();
            v1_1.append(v0_0);
            v1_1.append("获取消息完成");
            v6_1.f(v1_1.toString());
            com.yunke.rpa.api.By v6_2 = com.yunke.helper.script.Script.a;
            int v1_3 = v6_2.n();
            String v2 = p7.getThirdFriendNickName();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v2);
            v3_1.append("获取消息完成");
            com.yunke.util.j.a(v1_3, v3_1.toString());
            com.yunke.rpa.api.By v6_4 = v6_2.n();
            int v7_1 = com.yunke.util.GsonUtils.a.d(p7);
            long v0_5 = new StringBuilder();
            v0_5.append("获取内容实体---");
            v0_5.append(v7_1);
            com.yunke.util.j.a(v6_4, v0_5.toString());
        }
        com.yunke.rpa.api.By v6_5 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.h(v6_5, 0, 0, 2, 0);
        v6_5.P0(1500);
        return v5_1;
    }

    private final com.yunke.repository.model.TiktokSendActionModel l()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v0_8 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
        if ((v0_8 != null) && (v0_8.length() != 0)) {
            com.yunke.repository.model.TiktokSendActionModel v0_10 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
            if (v0_10 != null) {
                return v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        } else {
            String v8_7;
            com.yunke.repository.model.TiktokSendActionModel v0_11 = com.yunke.rpa.api.By.a;
            v0_11.P0(2500);
            com.yunke.helper.script.XhsExtensionGuestScript.a.W();
            long v3_15 = v0_11.D("头像,").P(3000);
            int v4_9 = com.yunke.helper.script.Script.a;
            String v5_7 = v4_9.n();
            int v6_2 = 0;
            String v7_0 = 1;
            if (v3_15 == 0) {
                v8_7 = 0;
            } else {
                v8_7 = 1;
            }
            StringBuilder v9_2;
            if (v3_15 == 0) {
                v9_2 = 0;
            } else {
                v9_2 = v3_15.l();
            }
            String v10_4 = new StringBuilder();
            v10_4.append("userAvatarNode!=null ");
            v10_4.append(v8_7);
            v10_4.append(" bounds=");
            v10_4.append(v9_2);
            com.yunke.util.j.a(v5_7, v10_4.toString());
            if (v3_15 != 0) {
                com.yunke.repository.model.TiktokSendActionModel v0_1 = com.yunke.rpa.uni.BySelector.G(v0_11.n(v3_15.l().right, v3_15.l().top, com.blankj.utilcode.util.g1.d(), v3_15.l().bottom).m("TextView"), 0, 1, 0);
                int v4_0 = v4_9.n();
                if (v0_1 == null) {
                    v7_0 = 0;
                }
                String v5_2 = new StringBuilder();
                v5_2.append("tvArray!=null ");
                v5_2.append(v7_0);
                com.yunke.util.j.a(v4_0, v5_2.toString());
                if ((v0_1 != null) && (!v0_1.isEmpty())) {
                    int v4_2 = v0_1.size();
                    String v5_4 = "";
                    while (v6_2 < v4_2) {
                        if (!this.e()) {
                            String v7_3 = com.yunke.helper.script.Script.a.n();
                            String v8_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(v6_2)).Q0();
                            StringBuilder v9_1 = new StringBuilder();
                            v9_1.append("tvArray[");
                            v9_1.append(v6_2);
                            v9_1.append("] ");
                            v9_1.append(v8_3);
                            v9_1.append(" ");
                            com.yunke.util.j.a(v7_3, v9_1.toString());
                            if (v6_2 == 0) {
                                v5_4 = ((com.yunke.rpa.uni.UiObject) v0_1.get(v6_2)).Q0();
                            }
                            v6_2++;
                        } else {
                            com.yunke.repository.model.TiktokSendActionModel v0_4 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                            if (v0_4 != null) {
                                return v0_4;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                return 0;
                            }
                        }
                    }
                    long v3_6;
                    com.yunke.repository.model.TiktokSendActionModel v0_2 = com.yunke.rpa.api.By.a;
                    long v3_3 = v0_2.q("TextView").r0("小红书号：").P(2000);
                    if (v3_3 == 0) {
                        v3_6 = 0;
                    } else {
                        long v3_4 = v3_3.Q0();
                        if (v3_4 == 0) {
                        } else {
                            long v3_5 = v3_4.substring(5);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "this as java.lang.String).substring(startIndex)");
                            if (v3_5 == 0) {
                            } else {
                                v3_6 = kotlin.text.StringsKt.trim(v3_5).toString();
                            }
                        }
                    }
                    long v3_8 = String.valueOf(v3_6);
                    int v4_6 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                    if (v4_6 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        v4_6 = 0;
                    }
                    v4_6.setId(v3_8);
                    long v3_9 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                    if (v3_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        v3_9 = 0;
                    }
                    v3_9.setName(v5_4);
                    v0_2.P0(1000);
                    com.yunke.repository.model.TiktokSendActionModel v0_3 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                    if (v0_3 != null) {
                        return v0_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        return 0;
                    }
                } else {
                    com.yunke.repository.model.TiktokSendActionModel v0_6 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                    if (v0_6 != null) {
                        return v0_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        return 0;
                    }
                }
            } else {
                com.yunke.repository.model.TiktokSendActionModel v0_7 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                if (v0_7 != null) {
                    return v0_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            }
        }
    }

    private final boolean m(String p37, int p38, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p39)
    {
        String v2_0 = p39;
        int v9_1 = 1;
        boolean v1_7 = p38;
        int v4_4 = 1;
        int v3_9 = 0;
        while(true) {
            int v5_16 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v9_1).F(2000);
            if ((v5_16 == 0) || (v5_16.isEmpty())) {
                break;
            }
            com.yunke.rpa.uni.UiObject v11_1 = ((com.yunke.rpa.uni.UiObject) v5_16.get(0));
            int v12 = v1_7;
            int v13 = (v11_1.p() - v9_1);
            while (-1 < v13) {
                if (!this.e()) {
                    boolean v1_10 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                    if (!v1_10.j(v2_0, v3_9)) {
                        int v14 = (v3_9 + 1);
                        int v3_10 = v11_1.o(v13);
                        if (v3_10 != 0) {
                            if (v3_10.isVisibleToUser()) {
                                int v5_26 = com.yunke.rpa.api.By.a;
                                int v7_6 = v3_10.N(v5_26.q("android.widget.ImageView").x("头像").w0(v9_1));
                                if (v7_6 == 0) {
                                    v7_6 = v3_10.N(v5_26.q("android.widget.ImageView").w0(v9_1));
                                }
                                int v15;
                                int v6_7 = this.u(v7_6);
                                if (v1_10.i(v6_7, v2_0, v12)) {
                                    v15 = v4_4;
                                } else {
                                    v15 = 0;
                                }
                                int v3_11 = v3_10.I(v5_26.q("android.widget.TextView"));
                                if ((v3_11 != 0) && (!v3_11.isEmpty())) {
                                    int v3_0;
                                    int v3_3;
                                    int v4_0 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                    int v7_0 = "";
                                    if (v3_11.size() != v9_1) {
                                        if (v3_11.size() != 2) {
                                            v3_0 = "";
                                        } else {
                                            v7_0 = ((com.yunke.rpa.uni.UiObject) v3_11.get(0)).Q0();
                                            v3_3 = ((com.yunke.rpa.uni.UiObject) v3_11.get(v9_1)).Q0();
                                            String v35 = v7_0;
                                            v7_0 = v3_3;
                                            v3_0 = v35;
                                        }
                                    } else {
                                        v3_3 = ((com.yunke.rpa.uni.UiObject) v3_11.get(0)).Q0();
                                    }
                                    if (!android.text.TextUtils.isEmpty(v7_0)) {
                                        p37 = v9_1;
                                        if ((!kotlin.text.StringsKt.contains$default(v7_0, "撤回了一条消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v7_0, "只能发送1条文字消息", 0, 2, 0))) {
                                            if ((!com.yunke.helper.utils.DateTimeFormatterUtil.a.p(v7_0)) && ((!kotlin.text.StringsKt.startsWith$default(v7_0, "刚刚", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(v7_0, "昨天", 0, 2, 0)) || (v7_0.length() >= 10)))) {
                                                v4_0.setContent(v7_0);
                                                v4_0.setTime(v3_0);
                                                if (!v1_10.k(v6_7, v15)) {
                                                    if (!v1_10.l(v2_0)) {
                                                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_10, v2_0, v4_0, v6_7, 1, 0, 16, 0);
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_10, v2_0, v4_0, 0, 0, 0, 28, 0);
                                                }
                                                if (v13 != 0) {
                                                    v4_4 = v15;
                                                    v13--;
                                                    v9_1 = p37;
                                                    v2_0 = p39;
                                                    v3_9 = v14;
                                                } else {
                                                    if (!v1_10.p(v11_1)) {
                                                        return p37;
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "应该是图片之类的，忽略");
                                                v12--;
                                            }
                                        }
                                    } else {
                                        if (v13 != 0) {
                                            p37 = v9_1;
                                        } else {
                                            if (this.x(v11_1)) {
                                                p37 = v9_1;
                                            } else {
                                                return v9_1;
                                            }
                                        }
                                    }
                                } else {
                                    p37 = v9_1;
                                    if (v13 != 0) {
                                    } else {
                                        if (!this.x(v11_1)) {
                                            return p37;
                                        }
                                    }
                                }
                                v3_9 = v14;
                                v4_4 = v15;
                                v9_1 = p37;
                                v2_0 = p39;
                                v1_7 = v12;
                            } else {
                                if (v13 != 0) {
                                    p37 = v9_1;
                                } else {
                                    if (!this.x(v11_1)) {
                                        return v9_1;
                                    }
                                }
                            }
                        } else {
                            if (v13 != 0) {
                            } else {
                                if (!this.x(v11_1)) {
                                    return v9_1;
                                }
                            }
                        }
                        p37 = v9_1;
                        v3_9 = v14;
                    } else {
                        return v9_1;
                    }
                } else {
                    return 0;
                }
            }
            p37 = v9_1;
        }
        return 0;
    }

    private final boolean n(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p17, String p18)
    {
        String v1_0 = com.yunke.rpa.api.By.a;
        v1_0.P0(1000);
        if (!this.s(p18)) {
            String v1_6 = com.yunke.rpa.uni.BySelector.G(v1_0.R0("android.widget.TextView").w0(1), 0, 1, 0);
            if (v1_6 != null) {
                com.yunke.helper.script.Script v8_0 = v1_6.size();
                String v9_1 = 0;
                while (v9_1 < v8_0) {
                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v10_2 = com.yunke.helper.script.Script.a.n();
                    String v11_2 = ((com.yunke.rpa.uni.UiObject) v1_6.get(v9_1)).Q0();
                    com.yunke.rpa.uni.BySelector v12_1 = new StringBuilder();
                    v12_1.append("查询名称111==");
                    v12_1.append(v11_2);
                    com.yunke.util.j.a(v10_2, v12_1.toString());
                    v9_1++;
                }
            }
            com.yunke.helper.script.Script v8_4;
            String v1_7 = com.yunke.rpa.api.By.a;
            com.yunke.helper.script.Script v8_3 = v1_7.R0(p18).w0(1).P(2000);
            if (v8_3 == null) {
                v8_4 = 0;
            } else {
                com.yunke.rpa.uni.UiObject.s0(v8_3, 0, 0, 2, 0);
                com.yunke.rpa.uni.BySelector v12_2 = com.yunke.helper.script.Script.a;
                String v13_1 = v12_2.n();
                String v14_1 = new StringBuilder();
                v14_1.append("点击名称111==");
                v14_1.append(v8_3);
                v14_1.append("----");
                com.yunke.util.j.a(v13_1, v14_1.toString());
                com.yunke.rpa.uni.BySelector v12_3 = v12_2.n();
                String v13_3 = new StringBuilder();
                v13_3.append("点击名称==");
                v13_3.append(p18);
                v13_3.append("----");
                com.yunke.util.j.a(v12_3, v13_3.toString());
                v1_7.P0(2000);
                v8_4 = kotlin.Unit.INSTANCE;
            }
            if (v8_4 != null) {
                com.yunke.helper.script.Script v8_7 = com.yunke.helper.script.Script.a;
                com.yunke.rpa.uni.BySelector v12_4 = v8_7.n();
                String v13_5 = new StringBuilder();
                v13_5.append("查询名称==");
                v13_5.append(p18);
                com.yunke.util.j.a(v12_4, v13_5.toString());
                String v9_3 = v1_7.q("TextView").r0("小红书号：").P(2000);
                if (v9_3 == null) {
                    com.yunke.util.j.a(v8_7.n(), "查询id==失败");
                    return this.f(p17, p18);
                } else {
                    String v9_5 = v9_3.Q0().substring(5);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "this as java.lang.String).substring(startIndex)");
                    String v9_0 = kotlin.text.StringsKt.trim(v9_5).toString();
                    p17.setThirdFriendId(v9_0);
                    p17.setThirdFriendNickName(p18);
                    com.yunke.rpa.api.By.h(v1_7, 0, 0, 2, 0);
                    v1_7.P0(1000);
                    boolean v0_1 = v8_7.n();
                    String v1_2 = new StringBuilder();
                    v1_2.append("查询id==");
                    v1_2.append(v9_0);
                    com.yunke.util.j.a(v0_1, v1_2.toString());
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject o()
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

    private final com.yunke.rpa.uni.UiObject p()
    {
        com.yunke.rpa.uni.UiObject v0_0 = this.o();
        if (v0_0 != null) {
            v0_0.refresh();
            com.yunke.rpa.api.By.a.P0(1000);
        }
        return this.o();
    }

    private final String q(String p9)
    {
        if (!android.text.TextUtils.isEmpty(p9)) {
            String v9_3 = ((String) kotlin.collections.CollectionsKt.firstOrNull(kotlin.text.StringsKt.split$default(p9, new String[] {"，"}), 0, 0, 6, 0)));
            if (v9_3 != null) {
                return v9_3;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final void r()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    private final boolean s(String p5)
    {
        if ((!kotlin.text.StringsKt.contains$default(p5, "活动消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p5, "系统消息", 0, 2, 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean u(com.yunke.rpa.uni.UiObject p3)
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

    private final boolean x(com.yunke.rpa.uni.UiObject p2)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p2);
    }

    private final boolean y()
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入陌生人消息");
        boolean v0_3 = this.B("");
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.i = 1;
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
        com.yunke.rpa.api.By.Q0(v2, 0, 1, 0);
        return v0_3;
    }

    private final boolean z(com.yunke.repository.db.table.AppInstanceModel p41)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.h = 0;
        while (!this.e()) {
            com.yunke.rpa.uni.UiObject v2_1 = 1;
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.y(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a, 0, 1, 0);
            if (!this.F()) {
                com.yunke.rpa.api.By.a.P0(1000);
                if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.g) {
                    com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f = 1;
                }
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.g = 0;
                if (this.g()) {
                    boolean v1_7 = this.j();
                    if (v1_7) {
                        int v6 = v1_7.p();
                        int v7_2 = com.yunke.helper.script.Script.a.n();
                        kotlin.Unit v10_9 = new StringBuilder();
                        v10_9.append("进入消息列表---");
                        v10_9.append(v6);
                        v10_9.append("--");
                        v10_9.append(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f);
                        v10_9.append("---");
                        v10_9.append(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.g);
                        com.yunke.util.j.a(v7_2, v10_9.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                        int v7_1 = 0;
                        while (v7_1 < v6) {
                            if (!this.e()) {
                                int v9_5;
                                int v9_21 = v1_7.o(v7_1);
                                if (v9_21 != 0) {
                                    if (v9_21.isVisibleToUser()) {
                                        kotlin.Unit v10_11 = com.yunke.helper.script.Script.a;
                                        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg v11_7 = v10_11.n();
                                        int v12_2 = new StringBuilder();
                                        v12_2.append("进入消息列表---index---");
                                        v12_2.append(v7_1);
                                        com.yunke.util.j.a(v11_7, v12_2.toString());
                                        com.yunke.rpa.api.By v13_1 = com.yunke.rpa.api.By.a;
                                        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg v11_10 = v9_21.N(v13_1.q("android.widget.RelativeLayout"));
                                        if (v11_10 != null) {
                                            int v20;
                                            com.yunke.repository.db.table.AppInstanceModel v14_1 = v11_10.F();
                                            if ((v14_1 != null) && (!android.text.TextUtils.isEmpty(v14_1))) {
                                                v20 = v2_1;
                                                com.yunke.rpa.uni.UiObject v2_3 = v14_1;
                                                if ((v2_3 != null) && (!android.text.TextUtils.isEmpty(v2_3))) {
                                                    if ((v7_1 >= 3) || ((!kotlin.text.StringsKt.contains$default(v2_3, "赞和收藏", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v2_3, "新增关注", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v2_3, "评论和@", 0, 2, 0))))) {
                                                        int v9_2 = v10_11.n();
                                                        com.yunke.repository.db.table.AppInstanceModel v14_9 = new StringBuilder();
                                                        v14_9.append("进入消息列表---textMsg---");
                                                        v14_9.append(v2_3);
                                                        com.yunke.util.j.a(v9_2, v14_9.toString());
                                                        if (!kotlin.text.StringsKt.contains$default(v2_3, "未读", 0, 2, 0)) {
                                                            com.yunke.repository.db.table.AppInstanceModel v14 = p41;
                                                            v9_5 = v20;
                                                        } else {
                                                            com.yunke.repository.db.table.AppInstanceModel v14_15 = (((v11_10.l().right - v11_10.l().left) / 2) + v11_10.l().left);
                                                            int v15_9 = (((v11_10.l().bottom - v11_10.l().top) / 2) + v11_10.l().top);
                                                            com.yunke.rpa.api.By.t0(v13_1, v14_15, v15_9, 0, 0, 8, 0);
                                                            int v9_10 = v10_11.n();
                                                            kotlin.Unit v10_1 = new StringBuilder();
                                                            v10_1.append("进入消息列表---textMsg---点击了列表--");
                                                            v10_1.append(v14_15);
                                                            v10_1.append("---");
                                                            v10_1.append(v15_9);
                                                            com.yunke.util.j.a(v9_10, v10_1.toString());
                                                            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f = 0;
                                                            v13_1.P0(1000);
                                                            if (!kotlin.text.StringsKt.contains$default(v2_3, "陌生人消息", 0, 2, 0)) {
                                                                int v9_13 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                v9_13.setType("message_reply_xhs");
                                                                kotlin.Unit v10_4 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                                                                if (v10_4 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                    v10_4 = 0;
                                                                }
                                                                v9_13.setThirdUserId(v10_4.getId());
                                                                kotlin.Unit v10_6 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.c;
                                                                if (v10_6 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                    v10_6 = 0;
                                                                }
                                                                v9_13.setThirdUserNickName(v10_6.getName());
                                                                this.N(v2_3, p41, v9_13);
                                                            } else {
                                                                this.y();
                                                                v14 = p41;
                                                            }
                                                            v9_5 = v20;
                                                            com.yunke.rpa.uni.UiObject v2_7 = v13_1.z("返回").w0(v9_5).P(1000);
                                                            if (v2_7 != null) {
                                                                com.yunke.rpa.uni.UiObject.s0(v2_7, 0, 0, 2, 0);
                                                                v13_1.P0(1000);
                                                            }
                                                        }
                                                        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f) {
                                                            v7_1++;
                                                            v2_1 = v9_5;
                                                        } else {
                                                            return v9_5;
                                                        }
                                                    } else {
                                                        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f = 0;
                                                        com.yunke.rpa.uni.UiObject v2_9 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.h;
                                                        if (v2_9 <= 3) {
                                                            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.h = (v2_9 + 1);
                                                        } else {
                                                            return v20;
                                                        }
                                                    }
                                                } else {
                                                    v14 = p41;
                                                    v9_5 = v20;
                                                    if (v7_1 != (v6 - 1)) {
                                                    } else {
                                                        com.yunke.util.j.a(v10_11.n(), "111");
                                                        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f) {
                                                            com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v9_5, 0);
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                        } else {
                                                            return v9_5;
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.repository.db.table.AppInstanceModel v14_0;
                                                v11_10 = v9_21.N(v13_1.q("android.view.ViewGroup"));
                                                int v9_22 = v10_11.n();
                                                if (v11_10 == null) {
                                                    v14_0 = 0;
                                                } else {
                                                    v14_0 = v11_10.F();
                                                }
                                                int v15_1 = new StringBuilder();
                                                v20 = v2_1;
                                                v15_1.append("进入消息列表---获取viewGroup--");
                                                v15_1.append(v14_0);
                                                com.yunke.util.j.a(v9_22, v15_1.toString());
                                                if (v11_10 != null) {
                                                    v14_1 = v11_10.F();
                                                } else {
                                                    if (v7_1 == (v6 - 1)) {
                                                        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f) {
                                                            boolean v1_9 = v10_11.n();
                                                            com.yunke.rpa.uni.UiObject v2_15 = new StringBuilder();
                                                            v2_15.append("000");
                                                            v2_15.append(v7_1);
                                                            v2_15.append("---");
                                                            v2_15.append(v6);
                                                            com.yunke.util.j.a(v1_9, v2_15.toString());
                                                            v14 = p41;
                                                            v9_5 = v20;
                                                        } else {
                                                            return v20;
                                                        }
                                                    }
                                                }
                                            }
                                            v14 = p41;
                                            v9_5 = v20;
                                        } else {
                                            if (v7_1 != (v6 - 1)) {
                                                v14 = p41;
                                                v9_5 = v2_1;
                                            } else {
                                                if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f) {
                                                    boolean v1_12 = v10_11.n();
                                                    String v4_2 = new StringBuilder();
                                                    v4_2.append("000");
                                                    v4_2.append(v7_1);
                                                    v4_2.append("---");
                                                    v4_2.append(v6);
                                                    com.yunke.util.j.a(v1_12, v4_2.toString());
                                                    break;
                                                } else {
                                                    return v2_1;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v7_1 != (v6 - 1)) {
                                        } else {
                                            if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f) {
                                                break;
                                            }
                                            return v2_1;
                                        }
                                    }
                                } else {
                                    if (v7_1 != (v6 - 1)) {
                                    } else {
                                        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f) {
                                            break;
                                        }
                                        return v2_1;
                                    }
                                }
                            } else {
                                return 0;
                            }
                        }
                        v14 = p41;
                        v9_5 = v2_1;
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

    public final void G(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f = p1;
        return;
    }

    public final void H(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.d = p1;
        return;
    }

    public final void I(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.i = p1;
        return;
    }

    public final boolean J(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskConfig");
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.d = 0;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.i = 0;
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_GET_MSG");
        boolean v6_1 = this.L(p6, p7);
        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.b, 0, 2, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.d, "xhs", p7);
        return v6_1;
    }

    public final boolean t()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.f;
    }

    public final boolean v()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.d;
    }

    public final boolean w()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg.i;
    }
}
