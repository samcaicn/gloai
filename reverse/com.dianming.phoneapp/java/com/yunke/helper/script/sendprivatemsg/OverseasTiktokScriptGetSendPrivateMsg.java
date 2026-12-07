package com.yunke.helper.script.sendprivatemsg;
public final class OverseasTiktokScriptGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg a;
    private static java.util.List b;
    private static java.util.List c;
    private static com.yunke.repository.model.TiktokSendActionModel d;
    private static boolean e;
    private static boolean f;
    private static final java.util.List g;
    private static volatile boolean h;
    private static java.util.concurrent.Future i;
    private static java.util.concurrent.ScheduledExecutorService j;
    private static int k;
    public static final int l;

    static OverseasTiktokScriptGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.g = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.l = 8;
        return;
    }

    private OverseasTiktokScriptGetSendPrivateMsg()
    {
        return;
    }

    public static synthetic Object A(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.z(p1, p2);
    }

    private final boolean B(String p39)
    {
        void v0 = this;
        while(true) {
            long v2_15 = 0;
            if (!v0.c()) {
                int v3_11 = 1;
                if (!v0.H()) {
                    com.yunke.rpa.api.By.a.P0(2000);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入收件箱");
                    boolean v1_2 = v0.q();
                    if (v1_2) {
                        int v4_2 = v1_2.p();
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                        int v5_2 = 0;
                        while (v5_2 < v4_2) {
                            if (!v0.c()) {
                                int v6_4;
                                java.util.List v9_5 = v1_2.o(v5_2);
                                if (v9_5 != null) {
                                    String v12_20 = com.yunke.rpa.api.By.a;
                                    StringBuilder v14_6 = v9_5.N(v12_20.q("android.view.ViewGroup").v("+ 小组件").w0(v3_11));
                                    if (v14_6 == null) {
                                        v14_6 = v9_5.N(v12_20.q("android.view.ViewGroup").v("+ Widget").w0(v3_11));
                                    }
                                    if (v14_6 == null) {
                                        com.yunke.repository.model.SaveSendModel v13_19 = v9_5.N(v12_20.q("android.view.ViewGroup").w0(v3_11));
                                        if (v13_19 != null) {
                                            StringBuilder v14_10 = com.yunke.helper.script.Script.a;
                                            String v15_5 = v14_10.n();
                                            int v6_10 = v13_19.p();
                                            com.yunke.rpa.api.By v7_18 = new StringBuilder();
                                            String v16 = v2_15;
                                            v7_18.append("index---");
                                            v7_18.append(v5_2);
                                            v7_18.append("----");
                                            v7_18.append(v6_10);
                                            v7_18.append("---进入收件箱---");
                                            com.yunke.util.j.a(v15_5, v7_18.toString());
                                            if (v13_19.p() < 5) {
                                                v6_4 = v16;
                                                if (v5_2 == (v4_2 - 1)) {
                                                    com.yunke.util.j.a(v14_10.n(), "555");
                                                    if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                                        break;
                                                    }
                                                    return v3_11;
                                                }
                                            } else {
                                                String v15_0;
                                                com.yunke.rpa.api.By v7_2 = v13_19.o((v13_19.p() - v3_11));
                                                if (v7_2 == null) {
                                                    v15_0 = 0;
                                                } else {
                                                    v15_0 = v7_2.r();
                                                }
                                                int v18 = v3_11;
                                                if (kotlin.jvm.internal.Intrinsics.areEqual("android.widget.LinearLayout", v15_0)) {
                                                    long v2_4;
                                                    long v2_3 = v13_19.N(v12_20.q("android.view.View").w0(v18));
                                                    int v3_3 = v14_10.n();
                                                    if (v2_3 == 0) {
                                                        v2_4 = 0;
                                                    } else {
                                                        v2_4 = Integer.valueOf(v2_3.p());
                                                    }
                                                    int v6_1 = new StringBuilder();
                                                    v6_1.append(v5_2);
                                                    v6_1.append("---numberView-----");
                                                    v6_1.append(v2_4);
                                                    com.yunke.util.j.a(v3_3, v6_1.toString());
                                                    long v2_10 = v9_5.I(v12_20.q("android.widget.TextView").w0(1));
                                                    int v3_5 = v2_10.size();
                                                    int v6_2 = v14_10.n();
                                                    com.yunke.rpa.api.By v7_5 = new StringBuilder();
                                                    v7_5.append("hasTextViewNumber----");
                                                    v7_5.append(v3_5);
                                                    v7_5.append("--");
                                                    com.yunke.util.j.a(v6_2, v7_5.toString());
                                                    if (v3_5 < 3) {
                                                        v6_4 = v16;
                                                        if (v5_2 != (v4_2 - 1)) {
                                                            v3_11 = 1;
                                                            v5_2++;
                                                            v2_15 = v6_4;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                                            if (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                                                return 1;
                                                            }
                                                        }
                                                    } else {
                                                        if (!v0.c()) {
                                                            com.yunke.rpa.api.By v7_11;
                                                            int v6_8 = String.valueOf(((com.yunke.rpa.uni.UiObject) v2_10.get(v16)).getText());
                                                            int v3_10 = String.valueOf(((com.yunke.rpa.uni.UiObject) v2_10.get((v3_5 - 2))).getText());
                                                            long v2_14 = String.valueOf(((com.yunke.rpa.uni.UiObject) v2_10.get(2)).getText());
                                                            com.yunke.rpa.api.By v7_9 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c;
                                                            if ((v7_9 == null) || (!v7_9.isEmpty())) {
                                                                com.yunke.rpa.api.By v7_10 = v7_9.iterator();
                                                                while (v7_10.hasNext()) {
                                                                    String v12_5 = ((com.yunke.repository.model.SaveSendModel) v7_10.next());
                                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v12_5.getName(), v6_8)) && ((kotlin.jvm.internal.Intrinsics.areEqual(v12_5.getMsg(), v3_10)) && (kotlin.jvm.internal.Intrinsics.areEqual(v12_5.getThread(), v2_14)))) {
                                                                        v7_11 = 1;
                                                                    }
                                                                }
                                                                v7_11 = 0;
                                                            }
                                                            String v15_1;
                                                            if (v7_11 == null) {
                                                                v15_1 = 5;
                                                            } else {
                                                                v15_1 = -1;
                                                            }
                                                            if (v15_1 <= null) {
                                                                v6_4 = 0;
                                                            } else {
                                                                if ((!v9_5.isClickable()) || (!v9_5.isEnabled())) {
                                                                    com.yunke.rpa.api.By v7_14 = 0;
                                                                    com.yunke.rpa.uni.UiObject.s0(v9_5, 0, 0, 2, 0);
                                                                } else {
                                                                    v7_14 = 0;
                                                                    com.yunke.rpa.uni.UiObject.u(v9_5, 0, 0, 2, 0);
                                                                }
                                                                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.f = v7_14;
                                                                com.yunke.rpa.api.By v7_15 = com.yunke.rpa.api.By.a;
                                                                v7_15.P0(1500);
                                                                java.util.List v9_0 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                v9_0.setType("message_reply_tiktok_international");
                                                                if (!android.text.TextUtils.isEmpty(v6_8)) {
                                                                    if (v0.o(v9_0, v6_8)) {
                                                                        com.yunke.rpa.api.By.Q0(v7_15, 0, 1, 0);
                                                                        String v12_12 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
                                                                        if (v12_12 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                            v12_12 = 0;
                                                                        }
                                                                        v9_0.setThirdUserId(v12_12.getId());
                                                                        String v12_14 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
                                                                        if (v12_14 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                            v12_14 = 0;
                                                                        }
                                                                        v9_0.setThirdUserNickName(v12_14.getName());
                                                                        if (v0.n(p39, v15_1, v9_0)) {
                                                                            if (v9_0.getUnreads().size() > 0) {
                                                                                v0 = v0.b(v9_0);
                                                                            }
                                                                            com.yunke.repository.model.SaveSendModel v13_11 = com.yunke.helper.script.Script.a.n();
                                                                            java.util.List v9_1 = com.yunke.util.GsonUtils.a.d(v9_0);
                                                                            StringBuilder v14_2 = new StringBuilder();
                                                                            v14_2.append("获取内容实体---");
                                                                            v14_2.append(v9_1);
                                                                            com.yunke.util.j.a(v13_11, v14_2.toString());
                                                                            v7_15.P0(1000);
                                                                            com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c.add(new com.yunke.repository.model.SaveSendModel(v6_8, v3_10, v2_14));
                                                                        }
                                                                    }
                                                                    v6_4 = 0;
                                                                    com.yunke.rpa.api.By.h(v7_15, 0, 0, 2, 0);
                                                                    v7_15.P0(3000);
                                                                } else {
                                                                    if (v5_2 != (v4_2 - 1)) {
                                                                        v3_11 = 1;
                                                                        v6_4 = 0;
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                                                        if (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                                                            return 1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            return v16;
                                                        }
                                                    }
                                                    v3_11 = 1;
                                                    break;
                                                } else {
                                                    java.util.List v9_6;
                                                    int v3_13 = v14_10.n();
                                                    if (v7_2 == null) {
                                                        v9_6 = 0;
                                                    } else {
                                                        v9_6 = Integer.valueOf(v7_2.p());
                                                    }
                                                    com.yunke.rpa.api.By v7_16;
                                                    if (v7_2 == null) {
                                                        v7_16 = 0;
                                                    } else {
                                                        v7_16 = v7_2.R();
                                                    }
                                                    String v12_19 = new StringBuilder();
                                                    v12_19.append(v5_2);
                                                    v12_19.append("----");
                                                    v12_19.append(v9_6);
                                                    v12_19.append("---进入收件箱---");
                                                    v12_19.append(v7_16);
                                                    v12_19.append("---");
                                                    com.yunke.util.j.a(v3_13, v12_19.toString());
                                                    if (v5_2 != (v4_2 - 1)) {
                                                        v6_4 = v16;
                                                        v3_11 = v18;
                                                    } else {
                                                        com.yunke.util.j.a(v14_10.n(), "555");
                                                        if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                                            v3_11 = v18;
                                                            break;
                                                        } else {
                                                            return v18;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v5_2 != (v4_2 - 1)) {
                                                v6_4 = v2_15;
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                                if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                                    break;
                                                }
                                                return v3_11;
                                            }
                                        }
                                    } else {
                                        if (v5_2 != (v4_2 - 1)) {
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                            if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                                break;
                                            }
                                            return v3_11;
                                        }
                                    }
                                } else {
                                    if (v5_2 != (v4_2 - 1)) {
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                        if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.E(v0, v1_2, 0, 2, 0)) {
                                            break;
                                        }
                                        return v3_11;
                                    }
                                }
                            } else {
                                return v2_15;
                            }
                        }
                        com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v3_11, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取私信中");
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        }
        return v3_11;
    }

    private final void C()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean D(com.yunke.rpa.uni.UiObject p6, Boolean p7)
    {
        boolean v0_1 = com.yunke.rpa.uni.UiObject.E0(p6, 0, 0, 2, 0);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7, Boolean.TRUE)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
            com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, 1, 0);
            p6.refresh();
        }
        return v0_1;
    }

    static synthetic boolean E(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        return p0.D(p1, p2);
    }

    private final void F()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final void G()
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

    private final boolean H()
    {
        if (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b);
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v0_2, 0, 2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_tiktok_international");
                if (v0_6) {
                    com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.e = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    private final void J()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.h = 0;
        if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.j == null) {
            com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.j = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    public static synthetic boolean L(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.K(p1, p2);
    }

    private final boolean M(String p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        this.C();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p8);
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b.clear();
        if (com.blankj.utilcode.util.h.R("com.zhiliaoapp.musically")) {
            if (!this.c()) {
                String v0_2 = com.yunke.helper.utils.AppUtils.a;
                String v2_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                String v2_1 = v0_2.e(v2_0);
                long v4_1 = new StringBuilder();
                v4_1.append("appVersion:");
                v4_1.append(v2_1);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                com.yunke.helper.utils.WindowConsoleLogUtils$Companion v3_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                long v4_3 = v3_2.a();
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("已装版本：TiktokV");
                v5_2.append(v2_1);
                v4_3.f(v5_2.toString());
                if (!p9) {
                    v0_2.t();
                }
                com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                if (!this.c()) {
                    this.J();
                    com.yunke.rpa.api.By.a.P0(3000);
                    if (!this.c()) {
                        if (this.x(p9)) {
                            if (!this.c()) {
                                v3_2.a().f("进入首页...");
                                this.O();
                                this.m();
                                if (!this.c()) {
                                    if ((this.P()) || (this.P())) {
                                        if (!this.c()) {
                                            this.R();
                                            this.G();
                                            this.B(p8);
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
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装Tiktok");
            return 0;
        }
    }

    static synthetic boolean N(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.M(p1, p2);
    }

    private final void O()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.h = 1;
        String v1_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.j;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.j = 0;
        String v1_3 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.i;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    private final boolean P()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入收件箱列表页");
        int v0_3 = com.yunke.rpa.api.By.a;
        long v1_1 = v0_3.z("收件箱").m("android.widget.FrameLayout").P(200);
        if (v1_1 == 0) {
            v1_1 = v0_3.z("Inbox").m("android.widget.FrameLayout").P(200);
        }
        if (v1_1 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
            v0_3.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean Q()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入收件箱列表页");
        int v0_3 = com.yunke.rpa.api.By.a;
        long v1_1 = v0_3.z("收件箱").m("android.widget.FrameLayout").P(200);
        if (v1_1 == 0) {
            v1_1 = v0_3.z("Inbox").m("android.widget.FrameLayout").P(200);
        }
        if (v1_1 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
            com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
            v0_3.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean R()
    {
        int v0_0 = this.k();
        if (v0_0 != 0) {
            this.D(v0_0, Boolean.FALSE);
            while (!this.c()) {
                int v0_1 = this.k();
                if (v0_1 != 0) {
                    if (!this.u(v0_1)) {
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

    public static synthetic void a()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.e();
        return;
    }

    private final void b(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4)
    {
        java.util.List v0_0 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next()).getThirdFriendId(), p4.getThirdFriendId())) {
                    return;
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b.add(p4);
        return;
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.k;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.k = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.j;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.sendprivatemsg.a());
        }
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.i = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.h) && ((!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.c()) && (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.h))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.g.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.h)) {
                    try {
                        String v1_3 = v2_0.j(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.O();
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

    private final com.yunke.rpa.uni.UiObject j(String p8)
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

    private final com.yunke.rpa.uni.UiObject k()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1500);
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

    private final void l()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c.clear();
        StringBuilder v2_5 = com.yunke.common.utils.b0.h("key_tiktok_post_msg_name_model", "");
        if (!android.text.TextUtils.isEmpty(v2_5)) {
            StringBuilder v2_1 = ((java.util.List) new com.google.gson.Gson().fromJson(v2_5, new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$getHistory$list$1().getType()));
            if ((v2_1 == null) || (v2_1.size() <= 500)) {
                if ((v2_1 != null) && (!v2_1.isEmpty())) {
                    com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c.addAll(v2_1);
                    String v0_5 = com.yunke.helper.script.Script.a.n();
                    String v1_2 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c);
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("saveSendHistoryList====");
                    v2_4.append(v1_2);
                    com.yunke.util.j.a(v0_5, v2_4.toString());
                }
            } else {
                com.yunke.common.utils.b0.s("key_tiktok_post_msg_name_model", "");
                return;
            }
        }
        return;
    }

    private final com.yunke.repository.model.TiktokSendActionModel m()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        int v0_13 = this.f(kotlin.collections.CollectionsKt.listOf(new String[] {"Profile", "主页"})), "android.widget.FrameLayout");
        if (v0_13 != 0) {
            int v12;
            com.yunke.rpa.uni.UiObject.s0(v0_13, 0, 0, 2, 0);
            int v0_14 = com.yunke.rpa.api.By.a;
            v0_14.P0(1000);
            int v8_8 = v0_14.q("android.widget.Button").r0("@").P(200);
            String v10_1 = "";
            if (v8_8 == 0) {
                v12 = "";
            } else {
                int v11_0 = v8_8.getText();
                if (v11_0 == 0) {
                } else {
                    int v11_1 = v11_0.toString();
                    if (v11_1 == 0) {
                    } else {
                        int v11_3 = kotlin.text.StringsKt.trim(v11_1).toString();
                        if (v11_3 != 0) {
                            v12 = v11_3;
                        }
                    }
                }
            }
            int v11_4 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
            if (v11_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v11_4 = 0;
            }
            String v9_5 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v12, new String[] {"@"}), 0, 0, 6, 0)));
            if (v9_5 != null) {
                String v9_6 = v9_5.toString();
                if (v9_6 != null) {
                    v10_1 = v9_6;
                }
            }
            v11_4.setId(v10_1);
            if (v8_8 == 0) {
                int v0_15 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
                if (v0_15 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v0_15 = 0;
                }
                String v4_10 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
                if (v4_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v4_10 = 0;
                }
                v0_15.setName(v4_10.getId());
            } else {
                int v0_18 = v0_14.q("android.widget.Button").h(0, 0, com.blankj.utilcode.util.g1.d(), v8_8.l().top).F(1000);
                if (v0_18 != 0) {
                    String v4_1 = new java.util.ArrayList();
                    int v0_1 = v0_18.iterator();
                    while (v0_1.hasNext()) {
                        int v8_5 = ((com.yunke.rpa.uni.UiObject) v0_1.next()).Q0();
                        if (v8_5.length() <= 0) {
                            v8_5 = 0;
                        }
                        if (v8_5 != 0) {
                            v4_1.add(v8_5);
                        }
                    }
                    if (!v4_1.isEmpty()) {
                        int v0_3 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
                        if (v0_3 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            v0_3 = 0;
                        }
                        v0_3.setName(((String) v4_1.get(0)));
                    }
                }
            }
            int v0_5 = com.yunke.helper.script.Script.a.n();
            String v4_4 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v4_4 = 0;
            }
            String v4_5 = v4_4.getId();
            String v5_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
            if (v5_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v5_1 = 0;
            }
            String v5_2 = v5_1.getName();
            int v8_2 = new StringBuilder();
            v8_2.append("抖音---------id");
            v8_2.append(v4_5);
            v8_2.append("-----name");
            v8_2.append(v5_2);
            com.yunke.util.j.a(v0_5, v8_2.toString());
            com.yunke.rpa.api.By.a.P0(1000);
            int v0_8 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
            if (v0_8 != 0) {
                return v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        } else {
            int v0_10 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.d;
            if (v0_10 != 0) {
                return v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        }
    }

    private final boolean n(String p36, int p37, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p38)
    {
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v2_0 = p38;
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取私信中");
        int v3_0 = 1;
        boolean v1_0 = 0;
        while(true) {
            int v4_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
            if ((v4_9 == 0) || (v4_9.isEmpty())) {
                break;
            }
            com.yunke.rpa.uni.UiObject v11_1 = ((com.yunke.rpa.uni.UiObject) v4_9.get(0));
            int v13 = p37;
            int v12 = (v11_1.p() - 1);
            while (-1 < v12) {
                if (!this.c()) {
                    int v4_15 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                    if (!v4_15.j(v2_0, v1_0)) {
                        int v14 = (v1_0 + 1);
                        boolean v1_13 = v11_1.o(v12);
                        if (v1_13) {
                            if (v1_13.isVisibleToUser()) {
                                int v5_10 = com.yunke.rpa.api.By.a;
                                int v6_5 = v1_13.N(v5_10.q("android.view.ViewGroup").w0(1));
                                if (v6_5 != 0) {
                                    int v15;
                                    int v6_6 = this.r(v6_5);
                                    if (v4_15.i(v6_6, v2_0, v13)) {
                                        v15 = v3_0;
                                    } else {
                                        v15 = 0;
                                    }
                                    boolean v1_14 = v1_13.I(v5_10.q("android.widget.TextView"));
                                    if ((v1_14) && (!v1_14.isEmpty())) {
                                        int v3_5 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel;
                                        v3_5(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                        boolean v1_2 = ((com.yunke.rpa.uni.UiObject) v1_14.get((v1_14.size() - 1))).Q0();
                                        if (!this.t(v1_2)) {
                                            boolean v1_4;
                                            v3_5.setContent(v1_2);
                                            if (!v4_15.k(v6_6, v15)) {
                                                v1_4 = v4_15;
                                                if (!v1_4.l(v2_0)) {
                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_4, v2_0, v3_5, v6_6, 1, 0, 16, 0);
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                v1_4 = v4_15;
                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_4, v2_0, v3_5, 0, 0, 0, 28, 0);
                                            }
                                            if (v12 != 0) {
                                                v3_0 = v15;
                                                v12--;
                                                v2_0 = p38;
                                                v1_0 = v14;
                                            } else {
                                                if (!v1_4.p(v11_1)) {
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
                                                if (!this.u(v11_1)) {
                                                    return 1;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v12 != 0) {
                                        } else {
                                            if (!this.u(v11_1)) {
                                                return 1;
                                            }
                                        }
                                    }
                                    v1_0 = v14;
                                    v3_0 = v15;
                                    break;
                                } else {
                                    if (v12 != 0) {
                                    } else {
                                        if (!this.u(v11_1)) {
                                            return 1;
                                        }
                                    }
                                }
                            } else {
                                if (v12 != 0) {
                                } else {
                                    if (!this.u(v11_1)) {
                                        return 1;
                                    }
                                }
                            }
                        } else {
                            if (v12 != 0) {
                            } else {
                                if (!this.u(v11_1)) {
                                    return 1;
                                }
                            }
                        }
                        v1_0 = v14;
                        break;
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v2_2 = com.yunke.helper.script.Script.a.n();
            int v4_6 = p38.getThirdFriendNickName();
            int v5_6 = new StringBuilder();
            v5_6.append(v4_6);
            v5_6.append("获取私信完成");
            com.yunke.util.j.a(v2_2, v5_6.toString());
            v2_0 = p38;
        }
        return 0;
    }

    private final boolean o(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p22, String p23)
    {
        String v3_10;
        String v3_4 = this.f(kotlin.collections.CollectionsKt.listOf(new String[] {"查看更多", "More"})), "android.widget.ImageView");
        if (v3_4 == null) {
            v3_10 = 0;
        } else {
            com.yunke.rpa.uni.UiObject.u(v3_4, 0, 0, 2, 0);
            com.yunke.rpa.api.By.a.P0(1500);
            v3_10 = kotlin.Unit.INSTANCE;
        }
        if (v3_10 != null) {
            String v3_13 = com.yunke.helper.script.Script.a.n();
            String v7_2 = new StringBuilder();
            v7_2.append("查询名称==");
            v7_2.append(p23);
            com.yunke.util.j.a(v3_13, v7_2.toString());
            if (!android.text.TextUtils.isEmpty(p23)) {
                String v3_16 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By v2_3 = v3_16.R0(p23).w0(1).P(2000);
                if (v2_3 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                    v3_16.P0(1000);
                }
            } else {
                com.yunke.rpa.api.By v2_8;
                com.yunke.rpa.api.By v2_7 = this.h(kotlin.collections.CollectionsKt.listOf(new String[] {"查看主页", "View profile"})), "android.widget.Button");
                if (v2_7 == null) {
                    v2_8 = 0;
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v2_7, 0, 0, 2, 0);
                    com.yunke.rpa.api.By.a.P0(1000);
                    v2_8 = kotlin.Unit.INSTANCE;
                }
                if (v2_8 == null) {
                    com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
                    com.yunke.rpa.api.By.h(v1_1, 0, 0, 2, 0);
                    com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                    return 0;
                }
            }
            String v3_5;
            com.yunke.rpa.api.By v2_10 = com.yunke.rpa.api.By.a;
            String v3_22 = v2_10.q("android.widget.Button").r0("@").w0(1).P(1000);
            if (v3_22 == null) {
                v3_5 = 0;
            } else {
                com.yunke.rpa.uni.UiObject v15;
                String v3_24 = v3_22.getText();
                String v14 = "";
                if (v3_24 == null) {
                    v15 = "";
                } else {
                    String v3_25 = v3_24.toString();
                    if (v3_25 == null) {
                    } else {
                        String v3_27 = kotlin.text.StringsKt.trim(v3_25).toString();
                        if (v3_27 != null) {
                            v15 = v3_27;
                        }
                    }
                }
                String v3_2 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v15, new String[] {"@"}), 0, 0, 6, 0)));
                if (v3_2 != null) {
                    String v3_3 = v3_2.toString();
                    if (v3_3 != null) {
                        v14 = v3_3;
                    }
                }
                p22.setThirdFriendId(v14);
                v3_5 = kotlin.Unit.INSTANCE;
            }
            if (v3_5 != null) {
                String v3_8 = v2_10.q("android.widget.Button").w0(1).P(1000);
                if (v3_8 != null) {
                    p22.setThirdFriendNickName(v3_8.Q0());
                }
                com.yunke.rpa.api.By.h(v2_10, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                com.yunke.rpa.api.By.h(v2_10, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                return 1;
            } else {
                com.yunke.rpa.api.By.h(v2_10, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                com.yunke.rpa.api.By.h(v2_10, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject p()
    {
        com.yunke.rpa.uni.UiObject v0_6 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_6 != null) && (!v0_6.isEmpty())) {
            return ((com.yunke.rpa.uni.UiObject) v0_6.get(0));
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject q()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        String v3_2 = this.p();
        if (v3_2 != null) {
            String v4_1 = com.yunke.helper.script.Script.a.n();
            String v3_0 = v3_2.refresh();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("it.refresh()====");
            v5_1.append(v3_0);
            com.yunke.util.j.a(v4_1, v5_1.toString());
            v0_0.P0(1000);
        }
        return this.p();
    }

    private final boolean r(com.yunke.rpa.uni.UiObject p4)
    {
        if ((p4 != 0) && (p4.p() > 0)) {
            int v4_3;
            int v1_2 = (com.blankj.utilcode.util.g1.i() / 5);
            int v4_1 = p4.o(0);
            if (v4_1 == 0) {
                v4_3 = 0;
            } else {
                int v4_2 = v4_1.l();
                if (v4_2 == 0) {
                } else {
                    v4_3 = v4_2.left;
                }
            }
            if (v4_3 >= v1_2) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean t(String p5)
    {
        if ((p5) && ((!android.text.TextUtils.isEmpty(p5)) && ((!kotlin.text.StringsKt.contains$default(p5, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "对方关注或回复你之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "可以开始聊天了", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "「温馨提示」", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p5, "可发送一条文字消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p5, "已连续聊天", 0, 2, 0))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean u(com.yunke.rpa.uni.UiObject p2)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p2);
    }

    public static synthetic boolean y(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.x(p1);
    }

    public final void I(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.e = p1;
        return;
    }

    public final boolean K(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskConfig");
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.e = 0;
        this.l();
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_OVERSEAS_GET_MSG");
        boolean v6_1 = this.M(p6, p7);
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.f = 0;
        com.yunke.common.utils.b0.s("key_tiktok_post_msg_name_model", new com.google.gson.Gson().toJson(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.c));
        if (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.b, 0, 2, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.e, "tki", p7);
        return v6_1;
    }

    public final com.yunke.rpa.uni.UiObject f(java.util.List p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "pageName");
        int v0_2 = p6.size();
        int v1 = 0;
        while (v1 < v0_2) {
            com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.api.By.a.q(p7).v(((String) p6.get(v1))).w0(1).P(2000);
            if (v2_4 == null) {
                v1++;
            } else {
                return v2_4;
            }
        }
        return 0;
    }

    public final Object g(java.util.List p9, String p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$a v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$a)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$a) p11);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$a) p11).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$a) p11).g = (v1_2 - -2147483648);
            }
        }
        int v10_3;
        Object v11_3;
        String v2_3;
        Object v4_1;
        int v10_1;
        int v9_1;
        String v2_1;
        Object v11_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.g;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_1 = 0;
            v10_1 = p9;
            v9_1 = p9.size();
            v11_3 = p10;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v9_1 = v0_2.d;
                v10_3 = v0_2.c;
                v2_3 = ((String) v0_2.b);
                v4_1 = ((java.util.List) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                Object v11_4 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v11_4 == null) {
                    v11_3 = v2_3;
                    v2_1 = (v10_3 + 1);
                    v10_1 = v4_1;
                } else {
                    return v11_4;
                }
            }
        }
        if (v2_1 >= v9_1) {
            return 0;
        } else {
            Object v4_5 = com.yunke.rpa.api.By.a.q(v11_3).v(((String) v10_1.get(v2_1))).w0(1);
            v0_2.a = v10_1;
            v0_2.b = v11_3;
            v0_2.c = v2_1;
            v0_2.d = v9_1;
            v0_2.g = 1;
            Object v4_6 = v4_5.l0(2000, v0_2);
            if (v4_6 != v1_1) {
                v4_1 = v10_1;
                v10_3 = v2_1;
                v2_3 = v11_3;
                v11_1 = v4_6;
            } else {
                return v1_1;
            }
        }
    }

    public final com.yunke.rpa.uni.UiObject h(java.util.List p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "pageName");
        int v0_2 = p6.size();
        int v1 = 0;
        while (v1 < v0_2) {
            com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.api.By.a.q(p7).n0(((String) p6.get(v1))).w0(1).P(2000);
            if (v2_4 == null) {
                v1++;
            } else {
                return v2_4;
            }
        }
        return 0;
    }

    public final Object i(java.util.List p9, String p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$b v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$b)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$b(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$b) p11);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$b) p11).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$b) p11).g = (v1_2 - -2147483648);
            }
        }
        int v10_1;
        int v9_1;
        String v2_1;
        int v10_3;
        Object v11_3;
        String v2_3;
        Object v4_1;
        Object v11_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.g;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_1 = 0;
            v10_1 = p9;
            v9_1 = p9.size();
            v11_3 = p10;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v9_1 = v0_2.d;
                v10_3 = v0_2.c;
                v2_3 = ((String) v0_2.b);
                v4_1 = ((java.util.List) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                Object v11_4 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v11_4 == null) {
                    v11_3 = v2_3;
                    v2_1 = (v10_3 + 1);
                    v10_1 = v4_1;
                } else {
                    return v11_4;
                }
            }
        }
        if (v2_1 >= v9_1) {
            return 0;
        } else {
            Object v4_5 = com.yunke.rpa.api.By.a.q(v11_3).n0(((String) v10_1.get(v2_1))).w0(1);
            v0_2.a = v10_1;
            v0_2.b = v11_3;
            v0_2.c = v2_1;
            v0_2.d = v9_1;
            v0_2.g = 1;
            Object v4_6 = v4_5.l0(2000, v0_2);
            if (v4_6 != v1_1) {
                v4_1 = v10_1;
                v10_3 = v2_1;
                v2_3 = v11_3;
                v11_1 = v4_6;
            } else {
                return v1_1;
            }
        }
    }

    public final boolean s()
    {
        return com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.e;
    }

    public final boolean v()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.z("Home").m("android.widget.FrameLayout"), 0, 1, 0);
        if (v1_1 == null) {
            v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.z("首页").m("android.widget.FrameLayout"), 0, 1, 0);
        }
        com.yunke.rpa.uni.UiObject v7_2 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.FrameLayout").v("Inbox"), 0, 1, 0);
        if (v7_2 == null) {
            v7_2 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.FrameLayout").v("收件箱"), 0, 1, 0);
        }
        if ((v1_1 == null) || (v7_2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final Object w(kotlin.coroutines.Continuation p13)
    {
        String v0_5;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$c)) {
            v0_5 = new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$c(this, p13);
        } else {
            v0_5 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$c) p13);
            com.yunke.rpa.uni.BySelector v1_4 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$c) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$c) p13).d = (v1_4 - -2147483648);
            }
        }
        Boolean v13_6;
        String v0_2;
        String v8_0;
        Boolean v13_1;
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$c v4 = v0_5;
        Boolean v13_3 = v4.b;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v1_1 = v4.d;
        int v10 = 1;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_3);
            com.yunke.rpa.uni.BySelector v1_3 = com.yunke.rpa.api.By.a.z("Home").m("android.widget.FrameLayout");
            v4.d = 1;
            v13_3 = com.yunke.rpa.uni.BySelector.m0(v1_3, 0, v4, 1, 0);
            if (v13_3 != v0_3) {
                v13_6 = ((com.yunke.rpa.uni.UiObject) v13_3);
                if (v13_6 != null) {
                    com.yunke.rpa.uni.BySelector v1_9 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("Inbox");
                    v4.a = v13_6;
                    v4.d = 3;
                    com.yunke.rpa.uni.BySelector v1_10 = com.yunke.rpa.uni.BySelector.m0(v1_9, 0, v4, 1, 0);
                    if (v1_10 != v0_3) {
                        v8_0 = v13_6;
                        v13_3 = v1_10;
                        v13_1 = ((com.yunke.rpa.uni.UiObject) v13_3);
                        if (v13_1 == null) {
                            com.yunke.rpa.uni.BySelector v1_14 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("收件箱");
                            v4.a = v8_0;
                            v4.d = 4;
                            v13_3 = com.yunke.rpa.uni.BySelector.m0(v1_14, 0, v4, 1, 0);
                            if (v13_3 != v0_3) {
                                v0_2 = v8_0;
                                v13_1 = ((com.yunke.rpa.uni.UiObject) v13_3);
                                v8_0 = v0_2;
                            } else {
                                return v0_3;
                            }
                        }
                    }
                } else {
                    com.yunke.rpa.uni.BySelector v1_6 = com.yunke.rpa.api.By.a.z("首页").m("android.widget.FrameLayout");
                    v4.d = 2;
                    v13_3 = com.yunke.rpa.uni.BySelector.m0(v1_6, 0, v4, 1, 0);
                    if (v13_3 != v0_3) {
                        v13_6 = ((com.yunke.rpa.uni.UiObject) v13_3);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_3);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_3);
                } else {
                    if (v1_1 == 3) {
                        com.yunke.rpa.uni.BySelector v1_12 = ((com.yunke.rpa.uni.UiObject) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_3);
                        v8_0 = v1_12;
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_2 = ((com.yunke.rpa.uni.UiObject) v4.a);
                            kotlin.ResultKt.throwOnFailure(v13_3);
                        }
                    }
                }
            }
        }
        if ((v8_0 == null) || (v13_1 == null)) {
            v10 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
    }

    public final boolean x(com.yunke.repository.db.table.AppInstanceModel p10)
    {
        if (!this.v()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回Tiktok首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!this.v()) {
                        if ((v3_0 == 8) || (v3_0 == 13)) {
                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                            com.yunke.helper.utils.AppUtils.a.n("com.zhiliaoapp.musically");
                            if (p10 != null) {
                                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("TikTok", p10.getIndex());
                            }
                            com.yunke.rpa.api.By.a.P0(2000);
                            com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                        } else {
                            com.yunke.util.LogUtils.a.c("---开始返回首页---");
                            com.yunke.helper.script.util.TiktokScriptUtil v4_12 = com.yunke.rpa.api.By.a;
                            com.yunke.rpa.api.By.h(v4_12, 0, 0, 2, 0);
                            v4_12.P0(2000);
                        }
                        v3_0++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
        }
    }

    public final Object z(com.yunke.repository.db.table.AppInstanceModel p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$d)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$d(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$d) p19);
            Object v3_2 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$d) p19).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg$d) p19).f = (v3_2 - -2147483648);
            }
        }
        int v4_1;
        Boolean v11_0;
        Boolean v11_1;
        int v4_8;
        int v12_1;
        Object v1_17;
        Object v1_1 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v2_1.f;
        int v6_1 = 4;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            v2_1.a = this;
            v1_17 = p18;
            v2_1.b = p18;
            v2_1.f = 1;
            v4_1 = this.w(v2_1);
            if (v4_1 != v3_1) {
                v11_1 = this;
                if (!((Boolean) v4_1).booleanValue()) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回Tiktok首页，请勿操作");
                    v4_8 = 0;
                    if (v4_8 > 15) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (!com.yunke.helper.script.Script.a.h()) {
                            v2_1.a = v11_1;
                            v2_1.b = v1_17;
                            v2_1.c = v4_8;
                            v2_1.f = 2;
                            int v12_0 = v11_1.w(v2_1);
                            if (v12_0 != v3_1) {
                                v11_0 = v1_17;
                                v1_1 = v12_0;
                                v12_1 = v11_1;
                                if (!((Boolean) v1_1).booleanValue()) {
                                    if ((v4_8 == 8) || (v4_8 == 13)) {
                                        com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                                        com.yunke.helper.utils.AppUtils.a.n("com.zhiliaoapp.musically");
                                        if (v11_0 != null) {
                                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("TikTok", v11_0.getIndex());
                                        }
                                        v2_1.a = v12_1;
                                        v2_1.b = v11_0;
                                        v2_1.c = v4_8;
                                        v2_1.f = 3;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                            com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                                            v1_17 = v11_0;
                                            v11_1 = v12_1;
                                            v4_8++;
                                            v6_1 = 4;
                                        }
                                    } else {
                                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                        v2_1.a = v12_1;
                                        v2_1.b = v11_0;
                                        v2_1.c = v4_8;
                                        v2_1.f = v6_1;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) == v3_1) {
                                        }
                                    }
                                } else {
                                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v4_0 == 1) {
                int v4_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_1 = v1_1;
                v1_17 = v4_3;
            } else {
                if (v4_0 == 2) {
                    v4_8 = v2_1.c;
                    v11_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                    v12_1 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_0 == 3) {
                        v4_8 = v2_1.c;
                        v11_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                        v12_1 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_8 = v2_1.c;
                            v11_0 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                            v12_1 = ((com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v1_1);
                        }
                    }
                }
            }
        }
        return v3_1;
    }
}
