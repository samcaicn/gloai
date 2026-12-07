package com.yunke.helper.script.sendprivatemsg;
public final class KSGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static long e;
    private static boolean f;
    private static boolean g;
    private static int h;
    private static int i;
    public static final int j;

    static KSGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.g = 1;
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.j = 8;
        return;
    }

    private KSGetSendPrivateMsg()
    {
        return;
    }

    private final boolean A(String p5, com.yunke.repository.db.table.AppInstanceModel p6)
    {
        this.t();
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), p5);
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b.clear();
        if (!this.c()) {
            if (com.blankj.utilcode.util.h.R("com.smile.gifmaker")) {
                if (p6 == null) {
                    com.yunke.helper.utils.AppUtils.a.s();
                }
                com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                long v2_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                int v5_6 = com.yunke.helper.utils.AppUtils.a.d(v2_0);
                String v0_1 = v0_0.n();
                long v2_2 = new StringBuilder();
                v2_2.append("appVersion:");
                v2_2.append(v5_6);
                com.yunke.util.j.a(v0_1, v2_2.toString());
                String v0_3 = new StringBuilder();
                v0_3.append("已装版本：快手V");
                v0_3.append(v5_6);
                this.s(v0_3.toString());
                if (!this.c()) {
                    com.yunke.rpa.api.By.a.P0(2000);
                    if (com.yunke.helper.script.util.KSScriptUtil.a.g()) {
                        if (!this.c()) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                            if (!android.text.TextUtils.isEmpty(this.g().getId())) {
                                if (!this.c()) {
                                    if ((this.E()) || (this.E())) {
                                        if (!this.c()) {
                                            this.q(p6);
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
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装快手");
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean B(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.A(p1, p2);
    }

    private final boolean C(int p17, com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p19)
    {
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        v2.P0(2000);
        if (!this.l(p19)) {
            if (android.text.TextUtils.isEmpty(p19.getThirdFriendNickName())) {
                String v5_7;
                String v3_2 = v2.X("com.smile.gifmaker:id/title_tv").w0(1).P(2000);
                StringBuilder v4_5 = com.yunke.helper.script.Script.a.n();
                if (v3_2 != null) {
                    v5_7 = 0;
                } else {
                    v5_7 = 1;
                }
                String v3_4;
                StringBuilder v12_1 = new StringBuilder();
                v12_1.append("name----");
                v12_1.append(v5_7);
                com.yunke.util.j.a(v4_5, v12_1.toString());
                if (v3_2 == null) {
                    v3_4 = 0;
                } else {
                    v3_4 = v3_2.Q0();
                }
                p19.setThirdFriendNickName(String.valueOf(v3_4));
            }
            String v3_6 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v3_6.n(), p19.getThirdFriendNickName());
            if (android.text.TextUtils.isEmpty(p19.getThirdFriendNickName())) {
                com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
            } else {
                StringBuilder v4_9 = v3_6.n();
                String v5_11 = p19.getThirdFriendNickName();
                StringBuilder v14_1 = new StringBuilder();
                v14_1.append("进入消息列表---historyModel.thirdFriendNickName---");
                v14_1.append(v5_11);
                com.yunke.util.j.a(v4_9, v14_1.toString());
                if (this.i(p19, p19.getThirdFriendNickName())) {
                    com.yunke.rpa.api.By.Q0(v2, 0, 1, 0);
                    this.h("", p17, p19);
                    if (p19.getUnreads().size() > 0) {
                        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f = 0;
                        this.b(p19);
                        StringBuilder v4_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        String v5_14 = p19.getThirdFriendNickName();
                        String v6_3 = new StringBuilder();
                        v6_3.append(v5_14);
                        v6_3.append("获取消息完成");
                        v4_16.f(v6_3.toString());
                        StringBuilder v4_0 = v3_6.n();
                        String v6_0 = p19.getThirdFriendNickName();
                        StringBuilder v7_1 = new StringBuilder();
                        v7_1.append(v6_0);
                        v7_1.append("获取消息完成");
                        com.yunke.util.j.a(v4_0, v7_1.toString());
                        String v3_0 = v3_6.n();
                        String v1_1 = com.yunke.util.GsonUtils.a.d(p19);
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("获取内容实体---");
                        v4_3.append(v1_1);
                        com.yunke.util.j.a(v3_0, v4_3.toString());
                        com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
                        v2.P0(1000);
                    }
                }
            }
            v2.P0(1000);
            return 1;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回");
            com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
            com.yunke.rpa.api.By.Q0(v2, 0, 1, 0);
            return 0;
        }
    }

    static synthetic boolean D(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.C(p1, p2, p3);
    }

    private final boolean E()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_4.q("android.widget.CheckedTextView").n0("消息").w0(1).P(1000);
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
        java.util.List v0_0 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next()).getThirdFriendId(), p4.getThirdFriendId())) {
                    return;
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b.add(p4);
        return;
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.i;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.i = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final boolean d()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v7 = v0_0.q("android.widget.CheckedTextView").n0("消息").w0(1).P(200);
        if (v7 == null) {
            return 0;
        } else {
            com.yunke.rpa.api.By.x(v0_0, v7.unwrap(), 0, 0, 4, 0);
            com.yunke.rpa.api.By.x(v0_0, v7.unwrap(), 0, 0, 4, 0);
            return 1;
        }
    }

    private final int e(String p5)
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

    private final com.yunke.rpa.uni.UiObject f()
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

    private final com.yunke.repository.model.TiktokSendActionModel g()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v0_1 = com.yunke.rpa.api.By.a;
        String v1_18 = v0_1.q("android.widget.CheckedTextView").n0("我").P(1000);
        if (v1_18 != null) {
            int v6_1 = v1_18.u0();
            if ((v6_1 == 0) || ((!v6_1.isClickable()) || (!v6_1.isEnabled()))) {
                com.yunke.rpa.uni.UiObject.s0(v1_18, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v6_1, 0, 0, 2, 0);
            }
            v0_1.P0(2500);
            com.yunke.helper.script.XhsExtensionGuestScript.a.W();
            String v1_24 = v0_1.X("com.smile.gifmaker:id/user_name_tv").w0(1).P(1000);
            if (v1_24 != null) {
                int v9_3 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
                if (v9_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v9_3 = 0;
                }
                v9_3.setName(v1_24.Q0());
            }
            String v1_32;
            String v1_29 = v0_1.q("android.widget.TextView").r0("快手号：").P(2000);
            if (v1_29 == null) {
                v1_32 = 0;
            } else {
                String v1_30 = v1_29.Q0();
                if (v1_30 == null) {
                } else {
                    String v1_31 = v1_30.substring(4);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_31, "this as java.lang.String).substring(startIndex)");
                    if (v1_31 == null) {
                    } else {
                        v1_32 = kotlin.text.StringsKt.trim(v1_31).toString();
                    }
                }
            }
            String v1_34 = String.valueOf(v1_32);
            int v9_8 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
            if (v9_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v9_8 = 0;
            }
            v9_8.setId(v1_34);
            String v1_35 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
            if (v1_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v1_35 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_35.getName())) {
                String v1_2 = v0_1.z("侧边栏入口").w0(1).P(1000);
                if (v1_2 != null) {
                    v1_2.q0();
                    v0_1.P0(1000);
                    String v1_6 = v0_1.R0("二维码").w0(1).P(1000);
                    if (v1_6 != null) {
                        v1_6.q0();
                        v0_1.P0(1000);
                        String v1_10 = v0_1.X("com.smile.gifmaker:id/user_name").w0(1).P(1000);
                        if (v1_10 != null) {
                            int v6_0 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
                            if (v6_0 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                v6_0 = 0;
                            }
                            v6_0.setName(String.valueOf(v1_10.getText()));
                        }
                    }
                    com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
                }
            }
            v0_1.P0(1000);
            com.yunke.repository.model.TiktokSendActionModel v0_3 = com.yunke.helper.script.Script.a.n();
            int v2_1 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v2_1 = 0;
            }
            com.yunke.util.j.a(v0_3, com.yunke.util.GsonUtils.a.d(v2_1));
            com.yunke.repository.model.TiktokSendActionModel v0_4 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
            if (v0_4 != null) {
                return v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        } else {
            com.yunke.repository.model.TiktokSendActionModel v0_5 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
            if (v0_5 != null) {
                return v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        }
    }

    private final boolean h(String p37, int p38, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p39)
    {
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1 = p39;
        int v2_2 = 1;
        boolean v0_6 = 0;
        while(true) {
            int v12;
            int v3_11 = com.yunke.rpa.api.By.a;
            int v4_1 = v3_11.X("com.smile.gifmaker:id/recycler_view").w0(1).P(1000);
            if (v4_1 != 0) {
                v12 = v4_1;
            } else {
                int v3_5 = v3_11.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
                if ((v3_5 == 0) || (v3_5.isEmpty())) {
                    break;
                }
                int v4_7 = v3_5.size();
                if (v4_7 == 1) {
                    v4_1 = ((com.yunke.rpa.uni.UiObject) v3_5.get(0));
                } else {
                    if (v4_7 == 2) {
                        v4_1 = ((com.yunke.rpa.uni.UiObject) v3_5.get(1));
                    } else {
                        v12 = 0;
                    }
                }
            }
            if (v12 != 0) {
                int v13 = (v12.p() - 1);
                while (-1 < v13) {
                    if (!this.c()) {
                        int v3_13 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                        if (!v3_13.j(v1, v0_6)) {
                            int v14 = (v0_6 + 1);
                            boolean v0_9 = v12.o(v13);
                            if (v0_9) {
                                if (v0_9.isVisibleToUser()) {
                                    com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg v15;
                                    boolean v0_12;
                                    boolean v0_10 = v0_9.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
                                    int v4_16 = v0_10.size();
                                    if (v4_16 == 1) {
                                        v0_12 = ((com.yunke.rpa.uni.UiObject) v0_10.get(0));
                                        v15 = this;
                                    } else {
                                        if ((v4_16 == 2) || ((v4_16 == 3) || (v4_16 == 4))) {
                                            v0_12 = ((com.yunke.rpa.uni.UiObject) v0_10.get(1));
                                        } else {
                                            v15 = this;
                                            v0_12 = 0;
                                        }
                                    }
                                    int v4_18 = v15.n(v0_12);
                                    if (!v3_13.i(v4_18, v1, p38)) {
                                        v2_2 = 0;
                                    }
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v16_1;
                                    if (v0_12) {
                                        int v6_0 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                        boolean v0_0 = v0_12.Q0();
                                        if (!android.text.TextUtils.isEmpty(v0_0)) {
                                            if ((!kotlin.text.StringsKt.contains$default(v0_0, "你们已成为朋友", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "和朋友打个招呼吧", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "回车键发送消息上线啦", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "并向你发起聊天", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "最近互动很频繁", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "方便快速查找朋友", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "对方在关注列表中找到", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "已连续互聊", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "标识已点亮", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "聊天火花", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_0, "关注或回复对方之前", 0, 2, 0))))))))))))) {
                                                boolean v0_2;
                                                v6_0.setContent(v0_0);
                                                if (!v3_13.k(v4_18, v2_2)) {
                                                    v16_1 = v2_2;
                                                    v0_2 = v3_13;
                                                    if (!v0_2.l(v1)) {
                                                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v0_2, v1, v6_0, v4_18, 1, 0, 16, 0);
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    v0_2 = v3_13;
                                                    v16_1 = v2_2;
                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v0_2, v1, v6_0, 0, 0, 0, 28, 0);
                                                }
                                                if (v13 != 0) {
                                                    v2_2 = v16_1;
                                                    v13--;
                                                    v1 = p39;
                                                    v0_6 = v14;
                                                } else {
                                                    if (!v0_2.p(v12)) {
                                                        return 1;
                                                    }
                                                }
                                            } else {
                                                v16_1 = v2_2;
                                            }
                                        } else {
                                            if (v13 != 0) {
                                            } else {
                                                if (v3_13.p(v12)) {
                                                    v16_1 = v2_2;
                                                } else {
                                                    return 1;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v13 != 0) {
                                        } else {
                                            if (v3_13.p(v12)) {
                                            } else {
                                                return 1;
                                            }
                                        }
                                    }
                                    v0_6 = v14;
                                    v2_2 = v16_1;
                                    break;
                                } else {
                                    if (v13 != 0) {
                                    } else {
                                        if (!v3_13.p(v12)) {
                                            return 1;
                                        }
                                    }
                                }
                            } else {
                                if (v13 != 0) {
                                } else {
                                    if (!v3_13.p(v12)) {
                                        return 1;
                                    }
                                }
                            }
                            v0_6 = v14;
                            break;
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                }
                v1 = p39;
            } else {
                return 0;
            }
        }
        return 0;
    }

    private final boolean i(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p11, String p12)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        String v1_11 = v0_0.X("com.smile.gifmaker:id/title_tv").w0(1).P(1000);
        if (v1_11 == null) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到title111");
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject.s0(v1_11, 0, 0, 2, 0);
            v0_0.P0(1000);
            String v1_5 = v0_0.q("android.widget.TextView").r0("快手号：").P(2000);
            if (v1_5 == null) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到id");
                return 0;
            } else {
                String v1_7 = v1_5.Q0().substring(4);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "this as java.lang.String).substring(startIndex)");
                String v1_9 = kotlin.text.StringsKt.trim(v1_7).toString();
                p11.setThirdFriendId(v1_9);
                p11.setThirdFriendNickName(p12);
                com.yunke.rpa.api.By.h(v0_0, 0, 0, 2, 0);
                v0_0.P0(1000);
                String v11_6 = com.yunke.helper.script.Script.a.n();
                String v12_4 = new StringBuilder();
                v12_4.append("查询id==");
                v12_4.append(v1_9);
                com.yunke.util.j.a(v11_6, v12_4.toString());
                return 1;
            }
        }
    }

    private final com.yunke.rpa.uni.UiObject j()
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

    private final void k()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    private final boolean l(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p9)
    {
        String v0_0 = p9.getThirdFriendNickName();
        if (android.text.TextUtils.isEmpty(p9.getThirdFriendNickName())) {
            int v1_1;
            int v1_0 = com.yunke.rpa.api.By.a;
            int v5_3 = v1_0.X("com.smile.gifmaker:id/navi_title_view").w0(1).P(2000);
            if (v5_3 == 0) {
                v1_1 = 0;
            } else {
                v0_0 = ((com.yunke.rpa.uni.UiObject) v5_3.I(v1_0.q("android.widget.TextView").w0(1)).get(0)).Q0();
                p9.setThirdFriendNickName(v0_0);
                v1_1 = kotlin.Unit.INSTANCE;
            }
            if (v1_1 == 0) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "title没找到");
                return 1;
            }
        }
        if ((!kotlin.text.StringsKt.contains$default(v0_0, "新增粉丝", 0, 2, 0)) && ((!android.text.TextUtils.isEmpty(p9.getThirdFriendNickName())) && ((!kotlin.text.StringsKt.contains$default(v0_0, "互动消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "朋友再看", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "快手平台消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_0, "购物消息", 0, 2, 0))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean n(com.yunke.rpa.uni.UiObject p7)
    {
        if (p7 != 0) {
            int v1_1 = (com.blankj.utilcode.util.g1.i() / 5);
            int v2_1 = p7.l().left;
            String v3_0 = com.yunke.helper.script.Script.a.n();
            int v7_1 = p7.Q0();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("isLeftTextView=");
            v4_1.append(v7_1);
            v4_1.append("---");
            com.yunke.util.j.a(v3_0, v4_1.toString());
            if (v2_1 >= v1_1) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean o(com.yunke.rpa.uni.UiObject p3)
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

    private final boolean q(com.yunke.repository.db.table.AppInstanceModel p37)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.h = 0;
        while (!this.c()) {
            com.yunke.rpa.uni.UiObject v2_0 = 1;
            if (!this.v()) {
                com.yunke.rpa.uni.UiObject v3_1 = 1000;
                com.yunke.rpa.api.By.a.P0(1000);
                if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.g) {
                    com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f = 1;
                }
                com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.g = 0;
                if (this.d()) {
                    boolean v1_8 = this.f();
                    if (v1_8) {
                        boolean v5_0 = v1_8.p();
                        int v6_2 = com.yunke.helper.script.Script.a.n();
                        int v9_3 = new StringBuilder();
                        v9_3.append("进入消息列表---");
                        v9_3.append(v5_0);
                        v9_3.append("--");
                        v9_3.append(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f);
                        v9_3.append("---");
                        v9_3.append(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.g);
                        com.yunke.util.j.a(v6_2, v9_3.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                        int v6_0 = 0;
                        while (v6_0 < v5_0) {
                            if (!this.c()) {
                                int v9_5 = com.yunke.rpa.api.By.a;
                                com.yunke.repository.db.table.AppInstanceModel v11_6 = v9_5.X("com.smile.gifmaker:id/expand_all").w0(v2_0).P(v3_1);
                                if (v11_6 == null) {
                                    long v13_0;
                                    com.yunke.rpa.uni.UiObject v3_2;
                                    com.yunke.repository.db.table.AppInstanceModel v11_7 = v1_8.o(v6_0);
                                    if (v11_7 != null) {
                                        if (v11_7.isVisibleToUser()) {
                                            long v13_2 = com.yunke.helper.script.Script.a;
                                            String v14_5 = v13_2.n();
                                            int v15_2 = new StringBuilder();
                                            v15_2.append("进入消息列表---index---");
                                            v15_2.append(v6_0);
                                            com.yunke.util.j.a(v14_5, v15_2.toString());
                                            if (v11_7.N(v9_5.q("android.widget.HorizontalScrollView")) != null) {
                                                String v14_4;
                                                com.yunke.rpa.uni.UiObject v3_20 = v11_7.I(v9_5.q("android.widget.TextView").w0(v2_0));
                                                com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg v4_2 = v11_7.N(v9_5.X("com.smile.gifmaker:id/notify").w0(v2_0));
                                                String v14_3 = v11_7.N(v9_5.X("com.smile.gifmaker:id/name").w0(v2_0));
                                                if (v14_3 == null) {
                                                    v14_4 = "";
                                                } else {
                                                    v14_4 = v14_3.Q0();
                                                }
                                                com.yunke.rpa.uni.UiObject v16 = v2_0;
                                                if ((v3_20.size() == 4) || (v4_2 != null)) {
                                                    com.yunke.rpa.uni.UiObject v3_0;
                                                    com.yunke.rpa.uni.UiObject v2_8;
                                                    if (v4_2 == null) {
                                                        com.yunke.rpa.uni.UiObject v2_7 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v3_20.get((v3_20.size() - 1))).Q0());
                                                        if (v2_7 == null) {
                                                            v2_8 = 0;
                                                        } else {
                                                            v2_8 = v2_7.intValue();
                                                        }
                                                        if (v2_8 <= null) {
                                                            v3_0 = 0;
                                                        } else {
                                                            v3_0 = v16;
                                                        }
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v2_10 = kotlin.text.StringsKt.toIntOrNull(v4_2.Q0());
                                                        if (v2_10 == null) {
                                                            v2_8 = v16;
                                                        } else {
                                                            v2_8 = v2_10.intValue();
                                                        }
                                                    }
                                                    com.yunke.util.j.a(v13_2.n(), "进入消息列表---");
                                                    if (v3_0 == null) {
                                                        com.yunke.repository.db.table.AppInstanceModel v11 = p37;
                                                        v3_2 = v16;
                                                        v13_0 = 1000;
                                                    } else {
                                                        if ((!v11_7.isClickable()) || (!v11_7.isEnabled())) {
                                                            com.yunke.rpa.uni.UiObject.s0(v11_7, 0, 0, 2, 0);
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject.u(v11_7, 0, 0, 2, 0);
                                                        }
                                                        v9_5.P0(1000);
                                                        com.yunke.rpa.uni.UiObject v3_6 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                        v3_6.setType("message_reply_kuaishou");
                                                        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg v4_5 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
                                                        if (v4_5 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                            v4_5 = 0;
                                                        }
                                                        v3_6.setThirdUserId(v4_5.getId());
                                                        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg v4_7 = com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.c;
                                                        if (v4_7 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                            v4_7 = 0;
                                                        }
                                                        v3_6.setThirdUserNickName(v4_7.getName());
                                                        v3_6.setThirdFriendNickName(v14_4);
                                                        this.C(v2_8, p37, v3_6);
                                                        v3_2 = v16;
                                                        v13_0 = 1000;
                                                        com.yunke.rpa.uni.UiObject v2_14 = v9_5.X("com.smile.gifmaker:id/navi_normal_left").w0(v3_2).P(1000);
                                                        if (v2_14 != null) {
                                                            com.yunke.rpa.uni.UiObject.s0(v2_14, 0, 0, 2, 0);
                                                            v9_5.P0(1000);
                                                        }
                                                    }
                                                    if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f) {
                                                        v6_0++;
                                                        v2_0 = v3_2;
                                                        v3_1 = v13_0;
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    if (v6_0 != (v5_0 - 1)) {
                                                        v11 = p37;
                                                        v3_2 = v16;
                                                    } else {
                                                        com.yunke.util.j.a(v13_2.n(), "111");
                                                        if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f) {
                                                            v11 = p37;
                                                            com.yunke.rpa.uni.UiObject v3_7 = v16;
                                                            com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v3_7, 0);
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                        } else {
                                                            return v16;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (v6_0 != (v5_0 - 1)) {
                                                    v11 = p37;
                                                    v3_2 = v2_0;
                                                } else {
                                                    if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f) {
                                                        boolean v1_7 = v13_2.n();
                                                        com.yunke.rpa.uni.UiObject v3_10 = new StringBuilder();
                                                        v3_10.append("000");
                                                        v3_10.append(v6_0);
                                                        v3_10.append("---");
                                                        v3_10.append(v5_0);
                                                        com.yunke.util.j.a(v1_7, v3_10.toString());
                                                        break;
                                                    } else {
                                                        return v2_0;
                                                    }
                                                }
                                            }
                                            v13_0 = 1000;
                                        } else {
                                            if (v6_0 != (v5_0 - 1)) {
                                                v13_0 = v3_1;
                                                v3_2 = v2_0;
                                            } else {
                                                if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f) {
                                                    break;
                                                }
                                                return v2_0;
                                            }
                                        }
                                    } else {
                                        if (v6_0 != (v5_0 - 1)) {
                                        } else {
                                            if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f) {
                                                break;
                                            }
                                            return v2_0;
                                        }
                                    }
                                } else {
                                    boolean v1_11 = v11_6.u0();
                                    if ((!v1_11) || ((!v1_11.isClickable()) || (!v1_11.isEnabled()))) {
                                        com.yunke.rpa.uni.UiObject.s0(v11_6, 0, 0, 2, 0);
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v1_11, 0, 0, 2, 0);
                                    }
                                    v9_5.P0(v3_1);
                                    break;
                                }
                            } else {
                                return 0;
                            }
                        }
                        v11 = p37;
                        v3_7 = v2_0;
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

    static synthetic boolean r(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.q(p1);
    }

    private final void s(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.e) > 1000) {
            com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.e = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final void t()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean u(com.yunke.rpa.uni.UiObject p4)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
        return com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
    }

    private final boolean v()
    {
        if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b);
                com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v0_2, 0, 2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_kuaishou");
                if (v0_6) {
                    com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.d = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    public static synthetic boolean z(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.y(p1, p2);
    }

    public final boolean m()
    {
        return com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f;
    }

    public final boolean p()
    {
        return com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.d;
    }

    public final void w(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.f = p1;
        return;
    }

    public final void x(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.d = p1;
        return;
    }

    public final boolean y(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskConfig");
        com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.d = 0;
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_KS_GET_MSG");
        boolean v6_1 = this.A(p6, p7);
        if (!com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.b, 0, 2, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.KSGetSendPrivateMsg.d, "ks", p7);
        return v6_1;
    }
}
