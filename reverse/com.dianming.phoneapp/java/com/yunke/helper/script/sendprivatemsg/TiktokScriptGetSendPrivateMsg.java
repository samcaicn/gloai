package com.yunke.helper.script.sendprivatemsg;
public final class TiktokScriptGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static final java.util.List e;
    private static volatile boolean f;
    private static java.util.concurrent.Future g;
    private static java.util.concurrent.ScheduledExecutorService h;
    private static int i;
    public static final int j;

    static TiktokScriptGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.e = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.j = 8;
        return;
    }

    private TiktokScriptGetSendPrivateMsg()
    {
        return;
    }

    private final boolean A()
    {
        if (!com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b.isEmpty()) {
            int v1_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b.size() >= v1_1.h0()) {
                boolean v0_3 = new java.util.ArrayList();
                v0_3.addAll(com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b);
                com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b.clear();
                this.t(v0_3);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_7 = v1_1.E1("message_reply_tiktok");
                if (v0_7) {
                    com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.d = 1;
                }
                return v0_7;
            }
        }
        return 0;
    }

    private final void C()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.f = 0;
        if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.h == null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.h = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    public static synthetic boolean E(com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.D(p1, p2);
    }

    private final boolean F(String p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        this.w();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p8);
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b.clear();
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.c()) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_GET_MSG");
                String v0_3 = com.yunke.helper.utils.AppUtils.a;
                boolean v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                boolean v2_2 = v0_3.i(v2_1);
                long v4_1 = new StringBuilder();
                v4_1.append("appVersion:");
                v4_1.append(v2_2);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                com.yunke.helper.utils.WindowConsoleLogUtils$Companion v3_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                long v4_3 = v3_2.a();
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("已装版本：抖音V");
                v5_2.append(v2_2);
                v4_3.f(v5_2.toString());
                if (!p9) {
                    v0_3.u();
                }
                String v0_5 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                v0_5.h();
                if (!this.c()) {
                    this.C();
                    com.yunke.rpa.api.By.a.P0(3000);
                    if (!this.c()) {
                        if (v0_5.q(p9)) {
                            if (!this.c()) {
                                v3_2.a().f("进入首页...");
                                this.H();
                                this.j();
                                if (!this.c()) {
                                    if ((this.I()) || (this.I())) {
                                        if (!this.c()) {
                                            this.J();
                                            this.z();
                                            this.u(p8);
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
                            v3_2.a().f("未找到主界面...");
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
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
            return 0;
        }
    }

    static synthetic boolean G(com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.F(p1, p2);
    }

    private final void H()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.f = 1;
        String v1_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.h;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.h = 0;
        String v1_3 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.g;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    private final boolean I()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        int v0_3 = com.yunke.rpa.api.By.a;
        long v1_3 = v0_3.R0("消息").v("消息，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v1_3 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v1_3, 0, 0, 2, 0);
            v0_3.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.e();
        return;
    }

    private final void b(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4)
    {
        java.util.List v0_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next()).getThirdFriendId(), p4.getThirdFriendId())) {
                    return;
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b.add(p4);
        return;
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.i;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.i = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.h;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.sendprivatemsg.e());
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.g = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.f) && ((!com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.a.c()) && (!com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.f))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.e.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.f)) {
                    try {
                        String v1_3 = v2_0.g(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.a.H();
                    }
                    if (v1_3 != null) {
                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------弹窗循环");
                }
            }
        }
        return;
    }

    private final int f(String p5)
    {
        String v3_1 = 0;
        int v5_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("未读(\\d+)条消息"), p5, 0, 2, 0);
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

    private final com.yunke.rpa.uni.UiObject g(String p8)
    {
        try {
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_0 = v3.q("Button").n0(p8).P(50);
        } catch (Exception) {
            return 0;
        }
        if (v4_0 != null) {
            return v4_0;
        } else {
            int v1_3 = v3.q("Button").v(p8).P(50);
            if (v1_3 == 0) {
                v1_3 = v3.q("TextView").n0(p8).P(50);
                if (v1_3 == 0) {
                    int v0_3 = v3.q("TextView").v(p8).P(50);
                    if (v0_3 != 0) {
                        return v0_3;
                    } else {
                        com.yunke.rpa.uni.UiObject v8_2 = v3.q("ImageView").v(p8).P(50);
                        if ((v8_2 == null) || ((v8_2.l().left <= 100) || (v8_2.l().top <= 100))) {
                            return 0;
                        } else {
                            return v8_2;
                        }
                    }
                }
            }
            return v1_3;
        }
    }

    private final com.yunke.rpa.uni.UiObject h()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1500);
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

    private final boolean i()
    {
        int v1_0 = 0;
        if (!this.c()) {
            int v7_1;
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            boolean v3_2 = v0_1.q("android.widget.TextView").n0("关注").r(1).P(1000);
            String v2_3 = v0_1.q("android.widget.TextView").n0("回关").r(1).P(1000);
            String v5_1 = com.yunke.helper.script.Script.a;
            int v6_0 = v5_1.n();
            if (!v3_2) {
                v7_1 = 0;
            } else {
                v7_1 = 1;
            }
            int v8;
            if (v2_3 == null) {
                v8 = 0;
            } else {
                v8 = 1;
            }
            StringBuilder v9_1 = new StringBuilder();
            v9_1.append("个人信息页，关注按钮followNode =");
            v9_1.append(v7_1);
            v9_1.append(" follow1Node =");
            v9_1.append(v8);
            com.yunke.util.j.a(v6_0, v9_1.toString());
            if (!v3_2) {
                if (v2_3 != null) {
                    if ((!v2_3.isClickable()) || (!v2_3.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                        v1_0 = 1;
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v2_3, 0, 0, 2, 0);
                    }
                }
            } else {
                if ((!v3_2.isClickable()) || (!v3_2.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v3_2, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v3_2, 0, 0, 2, 0);
                }
            }
            String v2_7 = v5_1.n();
            boolean v3_7 = new StringBuilder();
            v3_7.append("followNode click=");
            v3_7.append(v1_0);
            com.yunke.util.j.a(v2_7, v3_7.toString());
            com.yunke.rpa.api.By.Q0(v0_1, 0, 1, 0);
            return 1;
        } else {
            return 0;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel j()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v0_1 = com.yunke.rpa.api.By.a;
        String v1_9 = v0_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v1_9 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_9, 0, 0, 2, 0);
        }
        StringBuilder v8_3;
        v0_1.P0(1000);
        String v1_13 = v0_1.q("TextView").r0("抖音号：").P(200);
        String v3_3 = "";
        if (v1_13 == null) {
            v8_3 = "";
        } else {
            String v1_14 = v1_13.getText();
            if (v1_14 == null) {
            } else {
                String v1_15 = v1_14.toString();
                if (v1_15 == null) {
                } else {
                    String v1_17 = kotlin.text.StringsKt.trim(v1_15).toString();
                    if (v1_17 != null) {
                        v8_3 = v1_17;
                    }
                }
            }
        }
        String v1_18 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
        if (v1_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v1_18 = 0;
        }
        StringBuilder v8_6 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v8_3, new String[] {"："}), 0, 0, 6, 0)));
        if (v8_6 != null) {
            StringBuilder v8_7 = v8_6.toString();
            if (v8_7 != null) {
                v3_3 = v8_7;
            }
        }
        String v1_24;
        v1_18.setId(v3_3);
        String v1_22 = v0_1.q("ImageView").v("切换账号").P(500);
        if (v1_22 == null) {
            v1_24 = 0;
        } else {
            String v1_23 = v1_22.u0();
            if (v1_23 == null) {
            } else {
                v1_24 = v1_23.N(v0_1.q("TextView"));
            }
        }
        String v2_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v2_0 = 0;
        }
        String v1_0;
        if (v1_24 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_24.getText();
        }
        v2_0.setName(String.valueOf(v1_0));
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_2 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v2_2 = 0;
        }
        String v2_3 = v2_2.getId();
        String v3_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v3_0 = 0;
        }
        String v3_1 = v3_0.getName();
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("抖音---------id");
        v8_1.append(v2_3);
        v8_1.append("-----name");
        v8_1.append(v3_1);
        com.yunke.util.j.a(v1_3, v8_1.toString());
        v0_1.P0(1000);
        com.yunke.repository.model.TiktokSendActionModel v0_2 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
        if (v0_2 != null) {
            return v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final String k(String p7)
    {
        String v2 = "中午好";
        String v0_6 = kotlin.collections.CollectionsKt.listOf(new String[] {"早上好", "凌晨好"}));
        String v7_2 = kotlin.text.StringsKt.trim(p7).toString();
        String v0_0 = v0_6.iterator();
        do {
            int v1_1;
            v2 = 0;
            if (!v0_0.hasNext()) {
                v1_1 = 0;
                break;
            } else {
                v1_1 = v0_0.next();
            }
        } while(!kotlin.text.StringsKt.startsWith$default(v7_2, ((String) v1_1), 0, 2, 0));
        int v1_2 = ((String) v1_1);
        if (v1_2 != 0) {
            String v0_4 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(v7_2, v1_2)).toString();
            if (v0_4 != null) {
                if (v0_4.length() > 0) {
                    v2 = v0_4;
                }
                if (v2 != null) {
                    return v2;
                }
            }
        }
        return v7_2;
    }

    private final boolean l(String p37, int p38, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p39)
    {
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v2 = p39;
        int v3_0 = 1;
        boolean v1_14 = 0;
        while(true) {
            int v4_1 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
            if ((v4_1 != 0) && (!v4_1.isEmpty())) {
                com.yunke.rpa.uni.UiObject v11_1 = ((com.yunke.rpa.uni.UiObject) v4_1.get(0));
                int v13 = p38;
                int v12 = (v11_1.p() - 1);
                while (-1 < v12) {
                    if (!this.c()) {
                        int v4_10 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                        if (!v4_10.j(v2, v1_14)) {
                            int v14 = (v1_14 + 1);
                            boolean v1_17 = v11_1.o(v12);
                            if (v1_17) {
                                if (v1_17.isVisibleToUser()) {
                                    int v15;
                                    int v5_12 = com.yunke.rpa.api.By.a;
                                    int v6_6 = this.p(v1_17.N(v5_12.q("android.widget.Button").w0(1)));
                                    if (v4_10.i(v6_6, v2, v13)) {
                                        v15 = v3_0;
                                    } else {
                                        v15 = 0;
                                    }
                                    boolean v1_18 = v1_17.I(v5_12.q("android.widget.TextView"));
                                    if ((v1_18) && (!v1_18.isEmpty())) {
                                        int v5_3;
                                        boolean v1_1;
                                        int v8_3;
                                        int v3_4 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel;
                                        v3_4(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                        int v7_0 = "";
                                        if (v1_18.size() != 1) {
                                            if (v1_18.size() != 2) {
                                                v1_1 = 0;
                                                v5_3 = "";
                                                v8_3 = "";
                                            } else {
                                                v1_1 = ((com.yunke.rpa.uni.UiObject) v1_18.get(1));
                                                v8_3 = ((com.yunke.rpa.uni.UiObject) v1_18.get(0)).Q0();
                                                v5_3 = ((com.yunke.rpa.uni.UiObject) v1_18.get(1)).Q0();
                                            }
                                        } else {
                                            v5_3 = ((com.yunke.rpa.uni.UiObject) v1_18.get(0)).Q0();
                                            v1_1 = ((com.yunke.rpa.uni.UiObject) v1_18.get(0));
                                            v8_3 = "";
                                        }
                                        if (v1_1) {
                                            v7_0 = v1_1.R();
                                        }
                                        if ((!this.r(v5_3)) && ((android.text.TextUtils.isEmpty(v7_0)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v7_0, "com.ss.android.ugc.aweme:id/sr-")))) {
                                            boolean v1_8;
                                            v3_4.setContent(v5_3);
                                            v3_4.setTime(v8_3);
                                            if (!v4_10.k(v6_6, v15)) {
                                                v1_8 = v4_10;
                                                if (!v1_8.l(v2)) {
                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_8, v2, v3_4, v6_6, 1, 0, 16, 0);
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                v1_8 = v4_10;
                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_8, v2, v3_4, 0, 0, 0, 28, 0);
                                            }
                                            if (v12 != 0) {
                                                v3_0 = v15;
                                                v12--;
                                                v2 = p39;
                                                v1_14 = v14;
                                            } else {
                                                if (!v1_8.p(v11_1)) {
                                                    return 1;
                                                }
                                            }
                                        } else {
                                            if (v12 != 0) {
                                                if (v13 != 1) {
                                                } else {
                                                    v13++;
                                                }
                                            } else {
                                                if (!v4_10.p(v11_1)) {
                                                    return 1;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v12 != 0) {
                                        } else {
                                            if (!v4_10.p(v11_1)) {
                                                return 1;
                                            }
                                        }
                                    }
                                    v1_14 = v14;
                                    v3_0 = v15;
                                    break;
                                } else {
                                    if (v12 != 0) {
                                    } else {
                                        if (!v4_10.p(v11_1)) {
                                            return 1;
                                        }
                                    }
                                }
                            } else {
                                if (v12 != 0) {
                                } else {
                                    if (!v4_10.p(v11_1)) {
                                        return 1;
                                    }
                                }
                            }
                            v1_14 = v14;
                            break;
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                }
                v2 = p39;
            } else {
                return 0;
            }
        }
        return 0;
    }

    private final boolean m(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p18, String p19)
    {
        String v2_5;
        String v1_0 = com.yunke.rpa.api.By.a;
        String v2_1 = v1_0.q("android.widget.Button").v("更多").w0(1).P(2000);
        if (v2_1 == null) {
            v2_5 = 0;
        } else {
            com.yunke.rpa.uni.UiObject.u(v2_1, 0, 0, 2, 0);
            v1_0.P0(1500);
            v2_5 = kotlin.Unit.INSTANCE;
        }
        if (v2_5 != null) {
            String v2_9 = com.yunke.helper.script.Script.a;
            StringBuilder v10_6 = v2_9.n();
            String v11_1 = new StringBuilder();
            v11_1.append("查询名称==");
            v11_1.append(p19);
            com.yunke.util.j.a(v10_6, v11_1.toString());
            if ((v1_0.R0("群资料").w0(1).P(1000) == null) || (v1_0.R0("群公告").w0(1).P(1000) == null)) {
                StringBuilder v10_17 = v1_0.R0(p19).w0(1).P(2000);
                if (v10_17 == null) {
                    com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                    v1_0.P0(1000);
                    String v1_1 = v2_9.n();
                    String v2_12 = new StringBuilder();
                    v2_12.append("查询名称==");
                    v2_12.append(p19);
                    v2_12.append("---失败");
                    com.yunke.util.j.a(v1_1, v2_12.toString());
                    return 0;
                } else {
                    String v11_3 = v10_17.u0();
                    if (v11_3 != null) {
                        if ((!v11_3.isEnabled()) || (!v11_3.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v10_17, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v11_3, 0, 0, 2, 0);
                            com.yunke.util.j.a(v2_9.n(), "查询名称==点击base");
                        }
                    }
                    v1_0.P0(2000);
                    StringBuilder v10_2 = v1_0.q("ImageView").v("更多").r(1).P(3000);
                    if (v10_2 == null) {
                        v10_2 = v1_0.q("android.view.ViewGroup").v("更多").r(1).P(2000);
                    }
                    if (v10_2 != null) {
                        String v3_2 = v2_9.n();
                        String v5_1 = v10_2.F();
                        boolean v6 = com.yunke.rpa.uni.UiObject.u(v10_2, 0, 0, 2, 0);
                        StringBuilder v10_4 = new StringBuilder();
                        v10_4.append("个人信息内容获取moreNode !=");
                        v10_4.append(1);
                        v10_4.append(" desc=");
                        v10_4.append(v5_1);
                        v10_4.append("  click=");
                        v10_4.append(v6);
                        com.yunke.util.j.a(v3_2, v10_4.toString());
                        v1_0.P0(1000);
                        StringBuilder v4_5 = v1_0.q("TextView").r0("抖音号").P(3000);
                        String v3_6 = v1_0.q("TextView").z("抖音组织认证：").P(3000);
                        if ((v4_5 != null) || (v3_6 == null)) {
                            String v3_7;
                            p18.setThirdFriendNickName(p19);
                            if (v4_5 == null) {
                                v3_7 = p18;
                            } else {
                                com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg v0_2 = v4_5.Q0().substring(4);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "this as java.lang.String).substring(startIndex)");
                                v3_7 = p18;
                                p18.setThirdFriendId(v0_2);
                            }
                            com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg v0_3 = v2_9.n();
                            String v2_2 = v3_7.getThirdFriendNickName();
                            String v3_10 = v3_7.getThirdFriendId();
                            StringBuilder v4_7 = new StringBuilder();
                            v4_7.append("个人信息内容获取moreNode !=");
                            v4_7.append(v2_2);
                            v4_7.append("  historyModel.sendId ----");
                            v4_7.append(v3_10);
                            com.yunke.util.j.a(v0_3, v4_7.toString());
                            com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                            v1_0.P0(1000);
                            com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.a.i();
                            com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                            v1_0.P0(1000);
                            com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                            v1_0.P0(1000);
                            return 1;
                        } else {
                            com.yunke.util.j.a(v2_9.n(), "个人信息内容获取失败");
                            com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                            v1_0.P0(1000);
                            com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                            v1_0.P0(1000);
                            com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                            return 0;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                        v1_0.P0(1000);
                        com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                        return 0;
                    }
                }
            } else {
                com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v1_0, 0, 1, 0);
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject n()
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

    private final com.yunke.rpa.uni.UiObject o()
    {
        com.yunke.rpa.uni.UiObject v0_0 = this.n();
        if (v0_0 != null) {
            long v1_2 = com.yunke.helper.script.Script.a.n();
            com.yunke.rpa.uni.UiObject v0_4 = v0_0.refresh();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("it.refresh()====");
            v2_1.append(v0_4);
            com.yunke.util.j.a(v1_2, v2_1.toString());
            com.yunke.rpa.api.By.a.P0(1000);
        }
        return this.n();
    }

    private final boolean p(com.yunke.rpa.uni.UiObject p3)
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

    private final boolean r(String p5)
    {
        if ((p5) && ((!android.text.TextUtils.isEmpty(p5)) && ((!kotlin.text.StringsKt.contains$default(p5, "你们已互相关注对方", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "对方关注或回复你之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "可以开始聊天了", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "「温馨提示」", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "可发送一条文字消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "可点亮火花", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "为保障用户沟通安全，未互相关注的陌生人违规消息可能会被处理，请遵守法律法规和社区规范", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "商家正在快马加鞭地赶来", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "回复不及时客户会流失", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p5, "您已进入咨询会话", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p5, "你已进入咨询会话", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p5, "您已进入咨询服务模式", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "你已进入企业号咨询会话", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p5, "已连续聊天", 0, 2, 0)))))))))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean s(String p3)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入陌生人消息");
        return this.v(p3);
    }

    private final void t(java.util.List p5)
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

    private final boolean u(String p39)
    {
        void v0 = this;
        String v1_0 = 0;
        String v2_11 = 0;
        while (!v0.c()) {
            if (com.yunke.helper.script.util.TiktokScriptUtil.a.n()) {
                if ((v0.I()) || (v0.I())) {
                    if (!v0.c()) {
                        v0.J();
                        v0.z();
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入首页");
                    } else {
                        return v1_0;
                    }
                } else {
                    return v1_0;
                }
            }
            StringBuilder v4_11 = 1;
            if (!v0.A()) {
                String v10_18;
                int v14_1;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入私信列表");
                com.yunke.rpa.api.By.a.P0(2000);
                String v3_9 = v0.o();
                int v5_10 = 2;
                if (v3_9 != null) {
                    String v6_0 = v3_9.p();
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                    int v7_2 = v1_0;
                    while (v7_2 < v6_0) {
                        if (!v0.c()) {
                            if (!v0.A()) {
                                String v16_0;
                                String v1_28;
                                StringBuilder v11_21 = v3_9.o(v7_2);
                                if (v11_21 != null) {
                                    String v12_4 = com.yunke.rpa.api.By.a;
                                    int v14_9 = v11_21.N(v12_4.q("android.widget.Button"));
                                    if (v14_9 != 0) {
                                        boolean v17_0;
                                        String v16_1 = v14_9.F();
                                        if (!android.text.TextUtils.isEmpty(v16_1)) {
                                            v17_0 = String.valueOf(v16_1);
                                        } else {
                                            v17_0 = "";
                                        }
                                        String v8_0;
                                        String v8_12 = v11_21.N(v12_4.X("com.ss.android.ugc.aweme:id/tv_title").w0(v4_11));
                                        if (v8_12 == null) {
                                            v16_0 = v2_11;
                                            v8_0 = "";
                                        } else {
                                            String v9_9;
                                            v8_0 = v8_12.Q0();
                                            if (android.text.TextUtils.isEmpty(v17_0)) {
                                                v9_9 = v17_0;
                                            } else {
                                                v9_9 = v17_0;
                                                if (!kotlin.text.StringsKt.contains$default(v9_9, v8_0, v1_0, v5_10, 0)) {
                                                    String v1_4;
                                                    v14_9.refresh();
                                                    v16_0 = v2_11;
                                                    com.yunke.rpa.api.By.Q0(v12_4, 0, v4_11, 0);
                                                    String v1_3 = v11_21.N(v12_4.q("android.widget.Button"));
                                                    if (v1_3 == null) {
                                                        v1_4 = 0;
                                                    } else {
                                                        v1_4 = v1_3.F();
                                                    }
                                                    v17_0 = String.valueOf(v1_4);
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "刷新btn");
                                                    String v9_0 = v17_0;
                                                    String v1_7 = com.yunke.helper.script.Script.a;
                                                    String v2_1 = v1_7.n();
                                                    String v13_1 = new StringBuilder();
                                                    v13_1.append("textMsg====");
                                                    v13_1.append(v9_0);
                                                    v13_1.append("---");
                                                    v13_1.append(v8_0);
                                                    com.yunke.util.j.a(v2_1, v13_1.toString());
                                                    if (!android.text.TextUtils.isEmpty(v9_0)) {
                                                        String v2_3 = v1_7.n();
                                                        String v13_4 = new StringBuilder();
                                                        v13_4.append("textMsg====");
                                                        v13_4.append(v9_0);
                                                        com.yunke.util.j.a(v2_3, v13_4.toString());
                                                        v14_1 = 0;
                                                        if ((kotlin.text.StringsKt.contains$default(v9_0, "新关注我的", 0, v5_10, 0)) || (kotlin.text.StringsKt.contains$default(v9_0, "互动消息", 0, v5_10, 0))) {
                                                            if (v7_2 == (v6_0 - 1)) {
                                                                com.yunke.util.j.a(v1_7.n(), "222");
                                                                int v5_11 = 0;
                                                                if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_9, 0, 2, 0)) {
                                                                    String v1_24 = 1;
                                                                    com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v1_24, v5_11);
                                                                    v2_11 = (v16_0 + 1);
                                                                    String v1_36 = com.yunke.helper.script.Script.a.n();
                                                                    String v3_15 = new StringBuilder();
                                                                    v3_15.append("获取私信中---");
                                                                    v3_15.append(v2_11);
                                                                    com.yunke.util.j.a(v1_36, v3_15.toString());
                                                                    v10_18 = 2;
                                                                    if (v2_11 <= v10_18) {
                                                                        v1_0 = v14_1;
                                                                    } else {
                                                                        return 1;
                                                                    }
                                                                    return v1_0;
                                                                } else {
                                                                    return 1;
                                                                }
                                                            }
                                                        } else {
                                                            if (!kotlin.text.StringsKt.contains$default(v9_0, "有群友在线", 0, v5_10, 0)) {
                                                                StringBuilder v11_0;
                                                                int v5_3;
                                                                String v10_0;
                                                                String v2_10 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                v2_10.setType("message_reply_tiktok");
                                                                int v21_1 = v11_21;
                                                                if (!kotlin.text.StringsKt.contains$default(v9_0, "未读", 0, v5_10, 0)) {
                                                                    v10_0 = 2;
                                                                    v11_0 = 0;
                                                                    if (!kotlin.text.StringsKt.contains$default(v9_0, "有未读消息", 0, v10_0, v11_0)) {
                                                                        v5_3 = v11_0;
                                                                        StringBuilder v4_1 = v21_1;
                                                                        v14_1 = 0;
                                                                        if (kotlin.text.StringsKt.contains$default(v9_0, "陌生人消息,", 0, v10_0, v5_3)) {
                                                                            com.yunke.util.j.a(v1_7.n(), "进入陌生人列表");
                                                                            if ((!v4_1.isClickable()) || (!v4_1.isEnabled())) {
                                                                                com.yunke.rpa.uni.UiObject.s0(v4_1, 0, 0, v10_0, v5_3);
                                                                            } else {
                                                                                com.yunke.rpa.uni.UiObject.u(v4_1, 0, 0, v10_0, v5_3);
                                                                            }
                                                                            v12_4.P0(1500);
                                                                            this.s(p39);
                                                                            v12_4.P0(3000);
                                                                            com.yunke.rpa.api.By.h(v12_4, 0, 0, v10_0, v5_3);
                                                                            v12_4.P0(3000);
                                                                        }
                                                                    } else {
                                                                        if (!v0.c()) {
                                                                            String v1_14 = v0.f(v9_0);
                                                                            if ((v1_14 == null) && (kotlin.text.StringsKt.contains$default(v9_0, "有未读消息", 0, v10_0, v11_0))) {
                                                                                v1_14 = 3;
                                                                            }
                                                                            if (v1_14 <= null) {
                                                                                v5_3 = 0;
                                                                                v10_0 = 2;
                                                                            } else {
                                                                                if ((!v21_1.isClickable()) || (!v21_1.isEnabled())) {
                                                                                    com.yunke.rpa.uni.UiObject.s0(v21_1, 0, 0, 2, 0);
                                                                                } else {
                                                                                    com.yunke.rpa.uni.UiObject.u(v21_1, 0, 0, 2, 0);
                                                                                }
                                                                                v12_4.P0(1500);
                                                                                StringBuilder v4_9 = kotlin.text.StringsKt.split$default(v9_0, new String[] {","}), 0, 0, 6, 0);
                                                                                String v10_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_9, 10));
                                                                                StringBuilder v4_10 = v4_9.iterator();
                                                                                while (v4_10.hasNext()) {
                                                                                    v10_5.add(kotlin.text.StringsKt.trim(((String) v4_10.next())).toString());
                                                                                }
                                                                                StringBuilder v4_13 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v10_5));
                                                                                if ((v4_13 == null) || (!kotlin.text.StringsKt.contains$default(v4_13, "未读", 0, 2, 0))) {
                                                                                    if ((v4_13 != null) && (!android.text.TextUtils.isEmpty(v8_0))) {
                                                                                        StringBuilder v11_6 = kotlin.text.StringsKt.contains$default(v4_13, v8_0, 0, 2, 0);
                                                                                        String v12_0 = kotlin.text.StringsKt.contains$default(v8_0, v4_13, 0, 2, 0);
                                                                                        if (((v11_6 != null) || (v12_0 != null)) && (v4_13.length() > v8_0.length())) {
                                                                                            if ((v8_0 != null) && (!android.text.TextUtils.isEmpty(v8_0))) {
                                                                                                if (!kotlin.text.StringsKt.contains$default(v9_0, "陌生人消息,有未读消息", 0, 2, 0)) {
                                                                                                    if (v0.m(v2_10, v0.k(v8_0))) {
                                                                                                        StringBuilder v4_19 = com.yunke.rpa.api.By.a;
                                                                                                        com.yunke.rpa.api.By.Q0(v4_19, 0, 1, 0);
                                                                                                        String v8_2 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
                                                                                                        if (v8_2 == null) {
                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                            v8_2 = 0;
                                                                                                        }
                                                                                                        v2_10.setThirdUserId(v8_2.getId());
                                                                                                        String v8_4 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
                                                                                                        if (v8_4 == null) {
                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                            v8_4 = 0;
                                                                                                        }
                                                                                                        v2_10.setThirdUserNickName(v8_4.getName());
                                                                                                        if (v0.l(p39, v1_14, v2_10)) {
                                                                                                            if (v2_10.getUnreads().size() > 0) {
                                                                                                                v0 = v0.b(v2_10);
                                                                                                            }
                                                                                                            String v1_18 = com.yunke.helper.script.Script.a;
                                                                                                            String v9_3 = v1_18.n();
                                                                                                            String v10_10 = com.yunke.util.GsonUtils.a.d(v2_10);
                                                                                                            StringBuilder v11_9 = new StringBuilder();
                                                                                                            v11_9.append("获取内容实体---");
                                                                                                            v11_9.append(v10_10);
                                                                                                            com.yunke.util.j.a(v9_3, v11_9.toString());
                                                                                                            v4_19.P0(1000);
                                                                                                            StringBuilder v4_21 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                            String v9_5 = v2_10.getThirdFriendNickName();
                                                                                                            String v10_13 = new StringBuilder();
                                                                                                            v10_13.append(v9_5);
                                                                                                            v10_13.append("获取私信完成");
                                                                                                            v4_21.f(v10_13.toString());
                                                                                                            String v1_19 = v1_18.n();
                                                                                                            String v2_15 = v2_10.getThirdFriendNickName();
                                                                                                            StringBuilder v4_23 = new StringBuilder();
                                                                                                            v4_23.append(v2_15);
                                                                                                            v4_23.append("获取私信完成");
                                                                                                            com.yunke.util.j.a(v1_19, v4_23.toString());
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    this.s(p39);
                                                                                                    com.yunke.rpa.api.By.a.P0(3000);
                                                                                                }
                                                                                                String v1_21 = com.yunke.rpa.api.By.a;
                                                                                                v5_3 = 0;
                                                                                                v10_0 = 2;
                                                                                                com.yunke.rpa.api.By.h(v1_21, 0, 0, 2, 0);
                                                                                                v1_21.P0(3000);
                                                                                            } else {
                                                                                                v5_11 = 0;
                                                                                                if (v7_2 != (v6_0 - 1)) {
                                                                                                    v1_28 = 1;
                                                                                                    v14_1 = 0;
                                                                                                    v7_2++;
                                                                                                    v4_11 = v1_28;
                                                                                                    v1_0 = v14_1;
                                                                                                    v2_11 = v16_0;
                                                                                                    v5_10 = 2;
                                                                                                } else {
                                                                                                    if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_9, 0, 2, 0)) {
                                                                                                        v1_24 = 1;
                                                                                                        v14_1 = 0;
                                                                                                    } else {
                                                                                                        return 1;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            v14_1 = 0;
                                                                                            if (v7_2 == (v6_0 - 1)) {
                                                                                                if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_9, v5_3, v10_0, v5_3)) {
                                                                                                    v1_24 = 1;
                                                                                                    v5_11 = 0;
                                                                                                } else {
                                                                                                    String v1_26 = com.yunke.helper.script.Script.a.n();
                                                                                                    String v2_18 = new StringBuilder();
                                                                                                    v2_18.append("1111000");
                                                                                                    v2_18.append(v7_2);
                                                                                                    v2_18.append("---");
                                                                                                    v2_18.append(v6_0);
                                                                                                    com.yunke.util.j.a(v1_26, v2_18.toString());
                                                                                                    return 1;
                                                                                                }
                                                                                            }
                                                                                            v1_28 = 1;
                                                                                        }
                                                                                    }
                                                                                    v8_0 = v4_13;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v10_0 = 2;
                                                                    v11_0 = 0;
                                                                    if (kotlin.text.StringsKt.contains$default(v9_0, "条消息", 0, 2, 0)) {
                                                                    }
                                                                }
                                                            } else {
                                                                v14_1 = 0;
                                                            }
                                                        }
                                                    } else {
                                                        if (v7_2 != (v6_0 - 1)) {
                                                            v1_28 = v4_11;
                                                        } else {
                                                            com.yunke.util.j.a(v1_7.n(), "111");
                                                            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_9, 0, v5_10, 0)) {
                                                                v1_24 = v4_11;
                                                                v5_11 = 0;
                                                            } else {
                                                                return v4_11;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v16_0 = v2_11;
                                            v17_0 = v9_9;
                                        }
                                    } else {
                                        if (v7_2 != (v6_0 - 1)) {
                                            v14_1 = v1_0;
                                            v16_0 = v2_11;
                                            v1_28 = v4_11;
                                        } else {
                                            StringBuilder v11_17 = com.yunke.helper.script.Script.a.n();
                                            String v12_3 = new StringBuilder();
                                            v12_3.append("000");
                                            v12_3.append(v7_2);
                                            v12_3.append("---");
                                            v12_3.append(v6_0);
                                            com.yunke.util.j.a(v11_17, v12_3.toString());
                                            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_9, 0, v5_10, 0)) {
                                                break;
                                            }
                                            return v4_11;
                                        }
                                    }
                                } else {
                                    if (v7_2 != (v6_0 - 1)) {
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                        if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_9, 0, v5_10, 0)) {
                                            break;
                                        }
                                        return v4_11;
                                    }
                                }
                            } else {
                                return v4_11;
                            }
                        } else {
                            return v1_0;
                        }
                    }
                    v14_1 = v1_0;
                    v16_0 = v2_11;
                    v1_24 = v4_11;
                    v5_11 = 0;
                } else {
                    v14_1 = v1_0;
                    v10_18 = 2;
                }
            } else {
                return 1;
            }
        }
        return v1_0;
    }

    private final boolean v(String p39)
    {
        void v0 = this;
        while(true) {
            int v2_0 = 0;
            if (!v0.c()) {
                boolean v1_11 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v1_11.n(), "进入陌生人私信列表");
                String v3_0 = com.yunke.rpa.api.By.a;
                String v4_0 = 3000;
                v3_0.P0(3000);
                StringBuilder v7_1 = 1;
                String v8_8 = 0;
                String v10_4 = 0;
                if (com.yunke.rpa.uni.BySelector.Q(v3_0.q("android.widget.TextView").n0("暂无陌生人消息").w0(1), 0, 1, 0) == null) {
                    String v3_5 = v0.o();
                    if (v3_5 != null) {
                        int v11 = v3_5.p();
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                        boolean v1_1 = v1_11.n();
                        StringBuilder v12_8 = new StringBuilder();
                        v12_8.append("准备获取陌生人未读消息count==");
                        v12_8.append(v11);
                        com.yunke.util.j.a(v1_1, v12_8.toString());
                        boolean v1_7 = 0;
                        while (v1_7 < v11) {
                            if (!v0.c()) {
                                int v2_1;
                                String v9_3;
                                int v14_10;
                                StringBuilder v12_0;
                                StringBuilder v12_13 = v3_5.o(v1_7);
                                if (v12_13 != null) {
                                    int v14_14 = com.yunke.rpa.api.By.a;
                                    String v4_28 = v12_13.N(v14_14.q("android.widget.Button").w0(v7_1));
                                    if (v4_28 != null) {
                                        int v17_2;
                                        String v16_3 = v4_28.F();
                                        if (!android.text.TextUtils.isEmpty(v16_3)) {
                                            v17_2 = v7_1;
                                        } else {
                                            int v15_3;
                                            v4_28.refresh();
                                            com.yunke.rpa.api.By.Q0(v14_14, v8_8, v7_1, v10_4);
                                            v4_28 = v12_13.N(v14_14.q("android.widget.Button").w0(v7_1));
                                            if (v4_28 == null) {
                                                v15_3 = v10_4;
                                            } else {
                                                v15_3 = v4_28.F();
                                            }
                                            v16_3 = String.valueOf(v15_3);
                                            v17_2 = v7_1;
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "刷新btn");
                                        }
                                        StringBuilder v7_13 = v16_3;
                                        if (v4_28 != null) {
                                            String v5_14 = com.yunke.helper.script.Script.a.n();
                                            int v15_6 = v4_28.F();
                                            String v8_1 = new StringBuilder();
                                            v8_1.append("准备获取陌生人0privateBtn");
                                            v8_1.append(0);
                                            v8_1.append("----");
                                            v8_1.append(v15_6);
                                            v8_1.append("---");
                                            v8_1.append(v7_13);
                                            com.yunke.util.j.a(v5_14, v8_1.toString());
                                            if (android.text.TextUtils.isEmpty(v7_13)) {
                                                String v5_2 = v12_13.I(v14_14.q("android.widget.TextView"));
                                                if ((v5_2.size() > 3) && (kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v5_2.get((v5_2.size() - 1))).Q0()) != null)) {
                                                    int v14_7 = v5_2.size();
                                                    int v15_1 = 0;
                                                    while (v15_1 < v14_7) {
                                                        String v10_14;
                                                        String vtmp80 = ((com.yunke.rpa.uni.UiObject) v5_2.get(v15_1)).Q0();
                                                        if (v15_1 != (v5_2.size() - 1)) {
                                                            v10_14 = vtmp80;
                                                        } else {
                                                            v10_14 = "有未读消息";
                                                        }
                                                        String v13_7 = new StringBuilder();
                                                        v13_7.append(v7_13);
                                                        v13_7.append(v10_14);
                                                        v7_13 = v13_7.toString();
                                                        v15_1++;
                                                        String v13 = 2;
                                                    }
                                                }
                                            }
                                            String v5_3 = com.yunke.helper.script.Script.a;
                                            String v10_0 = v5_3.n();
                                            String v4_1 = v4_28.F();
                                            String v13_1 = new StringBuilder();
                                            v13_1.append("准备获取陌生人privateBtn1");
                                            v13_1.append(0);
                                            v13_1.append("----");
                                            v13_1.append(v4_1);
                                            v13_1.append("---");
                                            v13_1.append(v7_13);
                                            com.yunke.util.j.a(v10_0, v13_1.toString());
                                            if ((v7_13 != null) && (!android.text.TextUtils.isEmpty(v7_13))) {
                                                v9_3 = 0;
                                                String v10_1 = 2;
                                                v14_10 = 0;
                                                if (((!kotlin.text.StringsKt.contains$default(v7_13, "未读", 0, 2, 0)) || (!kotlin.text.StringsKt.contains$default(v7_13, "条消息", 0, 2, 0))) && (!kotlin.text.StringsKt.contains$default(v7_13, "有未读消息", 0, 2, 0))) {
                                                    v12_0 = 3000;
                                                } else {
                                                    if (!v0.c()) {
                                                        String v4_10 = v0.f(v7_13);
                                                        if ((v4_10 == null) && (kotlin.text.StringsKt.contains$default(v7_13, "有未读消息", 0, 2, 0))) {
                                                            v4_10 = v17_2;
                                                        }
                                                        String v5_4 = v5_3.n();
                                                        String v8_6 = new StringBuilder();
                                                        v8_6.append("准备获取陌生人未读消息数");
                                                        v8_6.append(v4_10);
                                                        com.yunke.util.j.a(v5_4, v8_6.toString());
                                                        if (v4_10 <= null) {
                                                            v9_3 = 0;
                                                            v10_1 = 2;
                                                            v12_0 = 3000;
                                                            v14_10 = 0;
                                                        } else {
                                                            if ((!v12_13.isClickable()) || (!v12_13.isEnabled())) {
                                                                com.yunke.rpa.uni.UiObject.s0(v12_13, 0, 0, 2, 0);
                                                            } else {
                                                                com.yunke.rpa.uni.UiObject.u(v12_13, 0, 0, 2, 0);
                                                            }
                                                            com.yunke.rpa.api.By.a.P0(1500);
                                                            String v5_8 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                            v5_8.setType("message_reply_tiktok");
                                                            StringBuilder v7_2 = kotlin.text.StringsKt.split$default(v7_13, new String[] {","}), 0, 0, 6, 0);
                                                            String v8_13 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_2, 10));
                                                            StringBuilder v7_3 = v7_2.iterator();
                                                            while (v7_3.hasNext()) {
                                                                v8_13.add(kotlin.text.StringsKt.trim(((String) v7_3.next())).toString());
                                                            }
                                                            StringBuilder v7_5 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v8_13));
                                                            if (!android.text.TextUtils.isEmpty(v7_5)) {
                                                                if ((v7_5 != null) && (v0.m(v5_8, v0.k(v7_5)))) {
                                                                    StringBuilder v7_8 = com.yunke.rpa.api.By.a;
                                                                    com.yunke.rpa.api.By.Q0(v7_8, 0, v17_2, 0);
                                                                    String v8_16 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
                                                                    if (v8_16 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                        v8_16 = 0;
                                                                    }
                                                                    v5_8.setThirdUserId(v8_16.getId());
                                                                    String v8_18 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.c;
                                                                    if (v8_18 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                        v8_18 = 0;
                                                                    }
                                                                    v5_8.setThirdUserNickName(v8_18.getName());
                                                                    String v8_23 = v7_8.z("确认聊天").w0(1).P(2000);
                                                                    if (v8_23 != null) {
                                                                        com.yunke.rpa.uni.UiObject.s0(v8_23, 0, 0, 2, 0);
                                                                        v7_8.P0(2000);
                                                                    }
                                                                    if (v0.l(p39, v4_10, v5_8)) {
                                                                        if (v5_8.getUnreads().size() > 0) {
                                                                            v0 = v0.b(v5_8);
                                                                        }
                                                                        String v4_14 = com.yunke.helper.script.Script.a;
                                                                        String v9_14 = v4_14.n();
                                                                        String v10_6 = com.yunke.util.GsonUtils.a.d(v5_8);
                                                                        StringBuilder v12_5 = new StringBuilder();
                                                                        v12_5.append("获取内容实体---");
                                                                        v12_5.append(v10_6);
                                                                        com.yunke.util.j.a(v9_14, v12_5.toString());
                                                                        v7_8.P0(1000);
                                                                        StringBuilder v7_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                        String v9_16 = v5_8.getThirdFriendNickName();
                                                                        String v10_9 = new StringBuilder();
                                                                        v10_9.append(v9_16);
                                                                        v10_9.append("获取私信完成");
                                                                        v7_10.f(v10_9.toString());
                                                                        String v4_15 = v4_14.n();
                                                                        String v5_9 = v5_8.getThirdFriendNickName();
                                                                        StringBuilder v7_12 = new StringBuilder();
                                                                        v7_12.append(v5_9);
                                                                        v7_12.append("获取私信完成");
                                                                        com.yunke.util.j.a(v4_15, v7_12.toString());
                                                                    }
                                                                }
                                                                String v4_16 = com.yunke.rpa.api.By.a;
                                                                v9_3 = 0;
                                                                v10_1 = 2;
                                                                v14_10 = 0;
                                                                com.yunke.rpa.api.By.h(v4_16, 0, 0, 2, 0);
                                                                v12_0 = 3000;
                                                                v4_16.P0(3000);
                                                            } else {
                                                                if (v1_7 != (v11 - 1)) {
                                                                    v2_1 = v17_2;
                                                                    v9_3 = 0;
                                                                    v12_0 = 3000;
                                                                    v14_10 = 0;
                                                                    v1_7++;
                                                                    v7_1 = v2_1;
                                                                    v10_4 = v9_3;
                                                                    v4_0 = v12_0;
                                                                    v2_0 = v14_10;
                                                                    v8_8 = 0;
                                                                } else {
                                                                    String v9_18 = 0;
                                                                    if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_5, 0, 2, 0)) {
                                                                        int v2_2 = v17_2;
                                                                        com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v2_2, v9_18);
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取陌生人私信中");
                                                                    } else {
                                                                        return v17_2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                }
                                                if (v1_7 != (v11 - 1)) {
                                                    v2_1 = 1;
                                                } else {
                                                    if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_5, v9_3, v10_1, v9_3)) {
                                                        v2_2 = 1;
                                                        v9_18 = 0;
                                                    } else {
                                                        String v3_8 = com.yunke.helper.script.Script.a.n();
                                                        String v4_19 = new StringBuilder();
                                                        v4_19.append("1111000");
                                                        v4_19.append(v1_7);
                                                        v4_19.append("---");
                                                        v4_19.append(v11);
                                                        com.yunke.util.j.a(v3_8, v4_19.toString());
                                                        return 1;
                                                    }
                                                }
                                            } else {
                                                v12_0 = 3000;
                                                v14_10 = 0;
                                                if (v1_7 != (v11 - 1)) {
                                                    v2_1 = 1;
                                                    v9_3 = 0;
                                                } else {
                                                    com.yunke.util.j.a(v5_3.n(), "111");
                                                    v9_18 = 0;
                                                    if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_5, 0, 2, 0)) {
                                                        v2_2 = 1;
                                                    } else {
                                                        return 1;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v1_7 != (v11 - 1)) {
                                                v9_3 = v10_4;
                                                v2_1 = v17_2;
                                            } else {
                                                String v4_22 = com.yunke.helper.script.Script.a.n();
                                                StringBuilder v6_2 = new StringBuilder();
                                                v6_2.append("000");
                                                v6_2.append(v1_7);
                                                v6_2.append("---");
                                                v6_2.append(v11);
                                                com.yunke.util.j.a(v4_22, v6_2.toString());
                                                if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_5, v10_4, 2, v10_4)) {
                                                    v9_18 = v10_4;
                                                } else {
                                                    return v17_2;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v1_7 != (v11 - 1)) {
                                            v2_1 = v7_1;
                                            v9_3 = v10_4;
                                        } else {
                                            String v4_25 = com.yunke.helper.script.Script.a.n();
                                            StringBuilder v6_4 = new StringBuilder();
                                            v6_4.append("000");
                                            v6_4.append(v1_7);
                                            v6_4.append("---");
                                            v6_4.append(v11);
                                            com.yunke.util.j.a(v4_25, v6_4.toString());
                                            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_5, v10_4, 2, v10_4)) {
                                                break;
                                            }
                                            return v7_1;
                                        }
                                    }
                                } else {
                                    if (v1_7 != (v11 - 1)) {
                                        v14_10 = v2_0;
                                        v12_0 = v4_0;
                                        v2_1 = v7_1;
                                        v9_3 = v10_4;
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                        if (com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.y(v0, v3_5, v10_4, 2, v10_4)) {
                                            break;
                                        }
                                        return v7_1;
                                    }
                                }
                            } else {
                                return v2_0;
                            }
                        }
                        v2_2 = v7_1;
                        v9_18 = v10_4;
                    } else {
                        return 1;
                    }
                } else {
                    com.yunke.util.j.a(v1_11.n(), "没有消息");
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final void w()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean x(com.yunke.rpa.uni.UiObject p6, Boolean p7)
    {
        boolean v0_1 = com.yunke.rpa.uni.UiObject.E0(p6, 0, 0, 2, 0);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7, Boolean.TRUE)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
            com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, 1, 0);
            p6.refresh();
        }
        return v0_1;
    }

    static synthetic boolean y(com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        return p0.x(p1, p2);
    }

    public final void B(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.d = p1;
        return;
    }

    public final boolean D(String p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskConfig");
        com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.d = 0;
        boolean v4_1 = this.F(p4, p5);
        if (!com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b.isEmpty()) {
            this.t(com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.b);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.d, "tiktok", p5);
        return v4_1;
    }

    public final boolean J()
    {
        int v0_0 = this.h();
        if (v0_0 != 0) {
            this.x(v0_0, Boolean.FALSE);
            while (!this.c()) {
                int v0_1 = this.h();
                if (v0_1 != 0) {
                    if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v0_1)) {
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean q()
    {
        return com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.d;
    }

    public final void z()
    {
        if (!this.c()) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.K0(v0_1, 0, 0, 2, 0);
            v0_1.P0(1500);
            return;
        } else {
            return;
        }
    }
}
