package com.yunke.helper.script.growup;
public final class GrowUpSearchTiktokVideoScript {
    public static final com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript a;
    private static boolean b;
    private static boolean c;
    private static com.yunke.repository.model.TiktokGrowUpTaskModel d;
    private static java.util.List e;
    private static java.util.List f;
    private static final java.util.List g;
    private static long h;
    private static long i;
    private static String j;
    private static int k;
    private static long l;
    private static int m;
    private static String n;
    private static boolean o;
    public static final int p;

    static GrowUpSearchTiktokVideoScript()
    {
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a = new com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.c = 1;
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.g = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.j = "";
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.n = "";
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.p = 8;
        return;
    }

    private GrowUpSearchTiktokVideoScript()
    {
        return;
    }

    private final boolean A()
    {
        if (!this.z()) {
            int v2_0 = 0;
            while (v2_0 <= 10) {
                if (!this.z()) {
                    com.yunke.util.LogUtils.a.c("---开始返回视频列表页---");
                    com.yunke.rpa.api.By v3_2 = com.yunke.rpa.api.By.a;
                    com.yunke.rpa.api.By.h(v3_2, 0, 0, 2, 0);
                    v3_2.P0(2000);
                    v2_0++;
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达视频列表页-----");
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean B()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("1", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
            if (v1_2 != 0) {
                v2 = v1_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return v0_0.m(v2.getLikeFrequency());
        } else {
            return 0;
        }
    }

    private final boolean C()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.TiktokGrowUpScript.a.m(v1_0.getMessageFrequency());
        } else {
            return 0;
        }
    }

    private final void D(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.l) > 1000) {
            com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.l = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String E(String p7, java.util.List p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Iterator v8_1 = p8.iterator();
            String v0_1 = p7;
            while (v8_1.hasNext()) {
                v0_1 = kotlin.text.StringsKt.replace$default(v0_1, ((String) v8_1.next()), "", 0, 4, 0);
            }
            return v0_1;
        } else {
            return "";
        }
    }

    private final void F(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript$a(this.t(), 0), 3, 0);
        }
        return;
    }

    private final void G()
    {
        String v0_2 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_0 = new StringBuilder();
        v2_0.append("checkVideo scroll=");
        v2_0.append(v0_2);
        com.yunke.util.j.a(v1_2, v2_0.toString());
        return;
    }

    private final boolean H(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p20, String p21)
    {
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        v2.P0(2000);
        void v0_1 = this.D("准备发评论");
        if (!v0_1.d()) {
            int v12_0;
            int v5_16 = v2.q("EditText").w0(1).P(1000);
            com.yunke.helper.script.Script v10 = com.yunke.helper.script.Script.a;
            int v11_0 = v10.n();
            if (v5_16 == 0) {
                v12_0 = 0;
            } else {
                v12_0 = 1;
            }
            int v13_1 = new StringBuilder();
            v13_1.append("commentEditNode1 =");
            v13_1.append(v12_0);
            v13_1.append(" ");
            com.yunke.util.j.a(v11_0, v13_1.toString());
            if (v5_16 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v5_16, 0, 0, 2, 0);
                v2.P0(1000);
                int v13_2 = v10.n();
                int v14_2 = new StringBuilder();
                v14_2.append("commentEditNode click=");
                v14_2.append(kotlin.Unit.INSTANCE);
                com.yunke.util.j.a(v13_2, v14_2.toString());
                int v5_23 = v2.q("android.widget.EditText").w0(1).P(1000);
                if (v5_23 != 0) {
                    int v5_27;
                    v5_23.K0(p21, 0);
                    v2.P0(1000);
                    String v3_5 = v2.q("TextView").n0("发送").P(2000);
                    String v4_13 = v10.n();
                    if (v3_5 == null) {
                        v5_27 = 0;
                    } else {
                        v5_27 = 1;
                    }
                    int v13_4;
                    if (v3_5 == null) {
                        v13_4 = 0;
                    } else {
                        v13_4 = v3_5.r();
                    }
                    int v14_3;
                    if (v3_5 == null) {
                        v14_3 = 0;
                    } else {
                        v14_3 = v3_5.Q0();
                    }
                    int v15_1;
                    if (v3_5 == null) {
                        v15_1 = 0;
                    } else {
                        v15_1 = v3_5.F();
                    }
                    int v7_1;
                    if (v3_5 == null) {
                        v7_1 = 0;
                    } else {
                        v7_1 = v3_5.l();
                    }
                    int v8_1;
                    if (v3_5 == null) {
                        v8_1 = 0;
                    } else {
                        v8_1 = Boolean.valueOf(v3_5.y());
                    }
                    StringBuilder v9_0 = new StringBuilder();
                    v9_0.append("commentSendNode =");
                    v9_0.append(v5_27);
                    v9_0.append("  class=");
                    v9_0.append(v13_4);
                    v9_0.append(" text=");
                    v9_0.append(v14_3);
                    v9_0.append(" desc=");
                    v9_0.append(v15_1);
                    v9_0.append(" bounds=");
                    v9_0.append(v7_1);
                    v9_0.append(" clickable=");
                    v9_0.append(v8_1);
                    com.yunke.util.j.a(v4_13, v9_0.toString());
                    if (v3_5 != null) {
                        if (!v0_1.d()) {
                            if ((!v3_5.isClickable()) || (!v3_5.isEnabled())) {
                                String v4_3 = v3_5.u0();
                                if ((v4_3 == null) || ((!v4_3.isClickable()) || (!v4_3.isEnabled()))) {
                                    String v4_4 = com.yunke.helper.ui.windows.Windows.a;
                                    v4_4.d0(0);
                                    v2.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v3_5, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v10.n(), "commentSendNode oldClicks=");
                                    String v3_1 = 1;
                                    v4_4.d0(1);
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v4_3, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v10.n(), "commentBase click=");
                                    v3_1 = 1;
                                }
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v3_5, 0, 0, 2, 0);
                                com.yunke.util.j.a(v10.n(), "commentSendNode click=");
                            }
                            String v4_9 = new StringBuilder();
                            v4_9.append("发送评论");
                            v4_9.append(p21);
                            v4_9.append("完成");
                            v0_1.D(v4_9.toString());
                            p20.setReply(v3_1);
                            p20.setReply(p21);
                            v2.P0(1000);
                            com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
                            v2.P0(1000);
                            return v3_1;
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

    private final void I(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean K(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
    {
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = Boolean.FALSE;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        return p1.J(p2, p3, p4, p5, p6);
    }

    private final boolean L(String p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        int v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_2 = new StringBuilder();
        v1_2.append("开始任务taskConfig=");
        v1_2.append(p7);
        com.yunke.util.j.a(v0_2, v1_2.toString());
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.d()) {
                if (!this.w()) {
                    this.v();
                    int v7_6 = com.yunke.helper.utils.AppUtils.a;
                    int v2_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                    int v2_1 = v7_6.i(v2_0);
                    boolean v4_1 = new StringBuilder();
                    v4_1.append("appVersion:");
                    v4_1.append(v2_1);
                    com.yunke.util.LogUtils.a.c(v4_1.toString());
                    if (!p8) {
                        v7_6.u();
                    }
                    if (!this.d()) {
                        int v7_8 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                        v7_8.h();
                        if (!this.d()) {
                            if (v7_8.q(p8)) {
                                if (!this.d()) {
                                    this.D("进入首页...");
                                    com.yunke.rpa.api.By.a.P0(5000);
                                    if (!this.d()) {
                                        boolean v4_3;
                                        int v2_10 = -1;
                                        if (!p8) {
                                            v4_3 = -1;
                                        } else {
                                            v4_3 = p8.getIndex();
                                        }
                                        boolean v4_4 = this.j(v4_3, p8);
                                        if (!this.d()) {
                                            if (!this.w()) {
                                                if (!v4_4) {
                                                    if (v7_8.q(p8)) {
                                                        if (p8) {
                                                            v2_10 = p8.getIndex();
                                                        }
                                                        v4_4 = this.j(v2_10, p8);
                                                    } else {
                                                        this.D("未找到主界面...");
                                                        return 0;
                                                    }
                                                }
                                                int v7_10;
                                                if (!v4_4) {
                                                    v7_10 = 0;
                                                } else {
                                                    v7_10 = this.e();
                                                }
                                                if (!this.d()) {
                                                    return v7_10;
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 1;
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
                                this.D("未找到主界面...");
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            this.D("未安装抖音...");
            return 0;
        }
    }

    static synthetic boolean M(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.L(p1, p2);
    }

    public static final synthetic void a(String p0)
    {
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.n = p0;
        return;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.o = p0;
        return;
    }

    private final void c(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.e.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.e.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.TiktokGrowUpScript.a.q(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.e.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.e.add(p5);
                return;
            }
        }
        v1_0 = 0;
    }

    private final boolean d()
    {
        int v1_2;
        String v0_0 = com.yunke.helper.script.Script.a;
        if ((!v0_0.h()) && (v0_0.o())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        if (v1_2 != 0) {
            int v3_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.m;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.m = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1_2;
    }

    private final boolean e()
    {
        void v0_0 = this;
        while (!v0_0.w()) {
            if (!v0_0.d()) {
                if (!v0_0.y()) {
                    com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v4_1 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                    String v1_1 = "";
                    v4_1.setKey("");
                    StringBuilder v5_3 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                    if (v5_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                        v5_3 = 0;
                    }
                    int v13_15;
                    v4_1.setBatchId(v5_3.getBatchId());
                    v4_1.setPlatform("tiktok");
                    v4_1.setType(1);
                    v4_1.setStartTime(com.yunke.common.util.DateUtils.a.i());
                    StringBuilder v5_8 = com.yunke.rpa.api.By.a;
                    String v8_15 = v5_8.S0("直播间").w0(1).P(1500);
                    long v11_9 = com.yunke.helper.script.Script.a;
                    int v12_15 = v11_9.n();
                    if (v8_15 == null) {
                        v13_15 = 0;
                    } else {
                        v13_15 = v8_15.Q0();
                    }
                    int v14_9 = new StringBuilder();
                    v14_9.append("advNode！=null  liveNode !=null  liveNode text=");
                    v14_9.append(v13_15);
                    com.yunke.util.j.a(v12_15, v14_9.toString());
                    if (v8_15 == null) {
                        if (!v0_0.d()) {
                            if (!com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.c) {
                                v0_0.A();
                            }
                            String v10_0;
                            com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.c = 0;
                            String v8_0 = v5_8.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1).P(1500);
                            com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_0 = v11_9.n();
                            if (v8_0 == null) {
                                v10_0 = 0;
                            } else {
                                v10_0 = 1;
                            }
                            int v14_0;
                            if (v8_0 == null) {
                                v14_0 = 0;
                            } else {
                                v14_0 = v8_0.Q0();
                            }
                            StringBuilder v15_1 = new StringBuilder();
                            v15_1.append("titleNode ");
                            v15_1.append(v10_0);
                            v15_1.append("  text=");
                            v15_1.append(v14_0);
                            com.yunke.util.j.a(v9_0, v15_1.toString());
                            if (v8_0 != null) {
                                int v13_1;
                                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_1 = v8_0.Q0();
                                if (!kotlin.text.StringsKt.contains$default(v9_1, "@", 0, 2, 0)) {
                                    v13_1 = 1;
                                } else {
                                    v13_1 = 1;
                                    v9_1 = v9_1.substring(1);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "this as java.lang.String).substring(startIndex)");
                                }
                                com.yunke.rpa.api.By.Q0(v5_8, 0, v13_1, 0);
                                String v3_1 = new StringBuilder();
                                v3_1.append("进入");
                                v3_1.append(v9_1);
                                v3_1.append("的视频");
                                void v0_1 = v0_0.D(v3_1.toString());
                                com.yunke.rpa.api.By.Q0(v5_8, 0, v13_1, 0);
                                v4_1.setPublisher(v9_1);
                                String v3_7 = v5_8.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(v13_1).P(1000);
                                if (v3_7 != null) {
                                    String v10_5 = v3_7.Q0();
                                    if (v10_5 != null) {
                                        v1_1 = v10_5;
                                    }
                                }
                                String v3_8;
                                String v10_6 = v11_9.n();
                                if (v3_7 == null) {
                                    v3_8 = 0;
                                } else {
                                    v3_8 = 1;
                                }
                                int v12_2 = new StringBuilder();
                                v12_2.append("descNode ");
                                v12_2.append(v3_8);
                                v12_2.append("  text=");
                                v12_2.append(v1_1);
                                com.yunke.util.j.a(v10_6, v12_2.toString());
                                if (!kotlin.text.StringsKt.contains$default(v1_1, "广告", 0, 2, 0)) {
                                    if (!v0_1.q(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f.size())) {
                                        if (v1_1.length() == 0) {
                                            v1_1 = "暂无标题内容";
                                        }
                                        v4_1.setTitle(v1_1);
                                        void v2_10 = new StringBuilder();
                                        v2_10.append(v9_1);
                                        v2_10.append(v1_1);
                                        v4_1.setKey(v2_10.toString());
                                        if (com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f.contains(v4_1.getKey())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getKey(), com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.j)) {
                                                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.k = 0;
                                            } else {
                                                String v1_8 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.k;
                                                if (v1_8 <= 10) {
                                                    com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.k = (v1_8 + 1);
                                                } else {
                                                    return 1;
                                                }
                                            }
                                            String v1_10 = v11_9.n();
                                            StringBuilder v5_2 = new StringBuilder();
                                            v5_2.append(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.j);
                                            v5_2.append("---");
                                            v5_2.append(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.k);
                                            com.yunke.util.j.a(v1_10, v5_2.toString());
                                            void v0_2 = v0_1.G();
                                            com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.j = v4_1.getKey();
                                            v0_0 = v0_2.D("视频浏览过，准备匹配下一条视频");
                                        } else {
                                            void v2_26;
                                            com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f.add(v4_1.getKey());
                                            v5_8.P0(3000);
                                            void v2_22 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                                            if ((v2_22 == 0) || (android.text.TextUtils.isEmpty(v2_22.F()))) {
                                                v2_26 = 0;
                                            } else {
                                                void v2_25 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a;
                                                if (!v2_25.g()) {
                                                } else {
                                                    com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_4 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                                                    if (v9_4 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                        v9_4 = 0;
                                                    }
                                                    if ((v9_4.getReplyType() == 1) && (!android.text.TextUtils.isEmpty(v4_1.getTitle()))) {
                                                        v2_25.p(v4_1.getTitle());
                                                    }
                                                    v2_26 = 1;
                                                }
                                            }
                                            void v0_3 = v0_1.h();
                                            if (!v0_3.w()) {
                                                if (!v0_3.d()) {
                                                    com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_15 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("LinearLayout").r(1).w("未点赞").w0(1), 0, 1, 0);
                                                    String v10_10 = "0";
                                                    if (v9_15 != null) {
                                                        long v11_1 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a;
                                                        if (v11_1.B()) {
                                                            com.yunke.rpa.uni.UiObject.u(v9_15, 0, 0, 2, 0);
                                                            v4_1.setLike(1);
                                                        }
                                                        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_17;
                                                        String v25 = "未";
                                                        int v12_7 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                                                        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_16 = v9_15.F();
                                                        if (v9_16 == null) {
                                                            v9_17 = "0";
                                                        } else {
                                                            v9_17 = v11_1.E(v9_16, v12_7);
                                                            if (v9_17 == null) {
                                                            }
                                                        }
                                                        v4_1.setLikeNumber(v9_17);
                                                    }
                                                    com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_22 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("LinearLayout").r(1).w("收藏").w0(int v13_7), 0, 1, 0);
                                                    if (v9_22 != null) {
                                                        long v11_4 = v9_22.F();
                                                        if ((v11_4 != 0) && ((v11_4.length() != 0) && ((com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.f()) && (kotlin.text.StringsKt.contains$default(v11_4, "未选中", 0, 2, 0))))) {
                                                            com.yunke.rpa.uni.UiObject.u(v9_22, 0, 0, 2, 0);
                                                            v4_1.setCollection(1);
                                                        }
                                                        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_24;
                                                        v25 = "未";
                                                        long v11_7 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                                                        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript v9_23 = v9_22.F();
                                                        if (v9_23 == null) {
                                                            v9_24 = "0";
                                                        } else {
                                                            v9_24 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.E(v9_23, v11_7);
                                                            if (v9_24 == null) {
                                                            }
                                                        }
                                                        v4_1.setCollectNumber(v9_24);
                                                    }
                                                    if (!v0_3.w()) {
                                                        if (v0_3.m()) {
                                                            com.yunke.rpa.uni.UiObject.s0(v8_0, 0, 0, 2, 0);
                                                            v0_3.n(v4_1);
                                                        }
                                                        if (!v0_3.w()) {
                                                            if (v0_3.C()) {
                                                                com.yunke.rpa.uni.UiObject.s0(v8_0, 0, 0, 2, 0);
                                                                String v8_2 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                                                                if (v8_2 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                    v8_2 = 0;
                                                                }
                                                                if (!v0_3.i(v8_2.getPrivateMsg(), v4_1)) {
                                                                    v5_8.P0(1000);
                                                                    com.yunke.rpa.api.By.h(v5_8, 0, 0, 2, 0);
                                                                    v5_8.P0(1000);
                                                                }
                                                            }
                                                            if (!v0_3.w()) {
                                                                int v13_10 = 1;
                                                                String v1_20 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("LinearLayout").r(1).w("评论").w0(v13_10), 0, v13_10, 0);
                                                                if ((v1_20 != null) && (!android.text.TextUtils.isEmpty(v1_20.F()))) {
                                                                    String v3_13 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "按钮", "评论"}));
                                                                    String v8_10 = v1_20.F();
                                                                    if (v8_10 != null) {
                                                                        String v3_14 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.E(v8_10, v3_13);
                                                                        if (v3_14 != null) {
                                                                            v10_10 = v3_14;
                                                                        }
                                                                    }
                                                                    v4_1.setCommentNumber(v10_10);
                                                                    if (v2_26 != 0) {
                                                                        void v2_28 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                                                                        if (v2_28 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                            v2_28 = 0;
                                                                        }
                                                                        if ((v2_28.getReplyType() != 1) || (android.text.TextUtils.isEmpty(v4_1.getTitle()))) {
                                                                            void v2_32 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                                                                            if (v2_32 == 0) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                                v2_32 = 0;
                                                                            }
                                                                            if (v2_32.getReplyType() == 1) {
                                                                                void v0_4 = v0_3.G();
                                                                                v5_8.P0(1000);
                                                                                v0_0 = v0_4.c(v4_1);
                                                                            }
                                                                        } else {
                                                                            if ((!com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.o) || (android.text.TextUtils.isEmpty(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.n))) {
                                                                            }
                                                                        }
                                                                        void v2_38 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.D("准备去发评论");
                                                                        com.yunke.rpa.uni.UiObject.u(v1_20, 0, 0, 2, 0);
                                                                        v2_38.H(v4_1, v2_38.s());
                                                                    }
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
                                            } else {
                                                return 1;
                                            }
                                        }
                                    } else {
                                        return 1;
                                    }
                                } else {
                                    v0_0 = v0_1.D("出现广告准备匹配下一条视频").G();
                                }
                            } else {
                                v0_0 = v0_0.G();
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        v0_0 = v0_0.D("出现直播间准备匹配下一条视频").G();
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean f()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("2", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
            if (v1_2 != 0) {
                v2 = v1_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return v0_0.m(v2.getCollectFrequency());
        } else {
            return 0;
        }
    }

    private final boolean g()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        int v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("7", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v1_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_2.getReply())) {
                int v1_5 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                if (v1_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v1_5 = 0;
                }
                if (v1_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_7 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
            if (v1_7 != 0) {
                v2 = v1_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return v0_0.m(v2.getReplyFrequency());
        } else {
            return 0;
        }
    }

    private final void h()
    {
        if (!this.w()) {
            String v0_4 = (((long) 60000) * this.r());
            this.x(v0_4);
            String v2_0 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_4);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            return;
        } else {
            return;
        }
    }

    private final boolean i(String p17, com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18)
    {
        String v3_5 = p18.getPublisher();
        String v4_13 = p18.getTitle();
        String v5_14 = new StringBuilder();
        v5_14.append(v3_5);
        v5_14.append(v4_13);
        String v3_0 = v5_14.toString();
        String v4_4 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.g;
        if (v4_4.contains(v3_0)) {
            String v3_2 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.h(v3_2, 0, 0, 2, 0);
            v3_2.P0(1000);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
            return 1;
        } else {
            v4_4.add(v3_0);
            if (!this.d()) {
                String v3_4 = com.yunke.rpa.api.By.a;
                v3_4.P0(1000);
                void v0_1 = this.D("准备给联系人发送私信");
                v3_4.P0(1000);
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                    if (!v0_1.d()) {
                        v3_4.P0(500);
                        String v5_11 = v3_4.q("EditText").n0("发送消息").r(1).P(2000);
                        if (v5_11 == null) {
                            v5_11 = v3_4.q("EditText").r0("输入你的问题").r(1).P(2000);
                        }
                        int v15;
                        String v4_17 = com.yunke.helper.script.Script.a;
                        long v14_0 = v4_17.n();
                        if (v5_11 == null) {
                            v15 = 0;
                        } else {
                            v15 = 1;
                        }
                        boolean v6_5 = new StringBuilder();
                        v6_5.append("checkContacts eitNode =");
                        v6_5.append(v15);
                        v6_5.append(" ");
                        com.yunke.util.j.a(v14_0, v6_5.toString());
                        if (v5_11 != null) {
                            com.yunke.rpa.uni.UiObject.s0(v5_11, 0, 0, 2, 0);
                            v3_4.P0(800);
                            v5_11.K0(p17, 0);
                            v3_4.P0(800);
                            com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
                            v3_4.P0(800);
                            String v5_2 = v3_4.q("ImageView").v("发送").r(1).P(2000);
                            if (v5_2 != null) {
                                if (!v0_1.d()) {
                                    if ((!v5_2.isClickable()) || (!v5_2.isEnabled())) {
                                        com.yunke.rpa.uni.UiObject.s0(v5_2, 0, 0, 2, 0);
                                        com.yunke.util.j.a(v4_17.n(), "sendNode oldClicks=");
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v5_2, 0, 0, 2, 0);
                                        com.yunke.util.j.a(v4_17.n(), "sendNode click=");
                                    }
                                    String v4_3 = new StringBuilder();
                                    v4_3.append("发送私信\"");
                                    v4_3.append(p17);
                                    v4_3.append("\"完成");
                                    v0_1.D(v4_3.toString());
                                    p18.setOpenPrivateMsgType(1);
                                    p18.setSendPrivateMsgMsg(p17);
                                    long v1_1 = com.blankj.utilcode.util.p1.M();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                                    p18.setSendPrivateMsgTime(v1_1);
                                    com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
                                    v3_4.P0(1000);
                                    com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
                                    v3_4.P0(1000);
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
                                long v1_3 = v4_17.n();
                                String v2_1 = new StringBuilder();
                                v2_1.append("privateLetterSendNode =");
                                v2_1.append(0);
                                v2_1.append(" ");
                                com.yunke.util.j.a(v1_3, v2_1.toString());
                                return 0;
                            }
                        } else {
                            com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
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
    }

    private final boolean j(int p18, com.yunke.repository.db.table.AppInstanceModel p19)
    {
        if (!this.d()) {
            String v3_3 = com.yunke.rpa.api.By.a;
            v3_3.P0(2000);
            void v0_2 = this.D("正在进入搜索频道，请稍等...");
            String v4_1 = 0;
            int v5_0 = 1;
            com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
            if (p19 != null) {
                v3_3.P0(1000);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", p18);
            } else {
                v3_3.P0(1000);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
            }
            if (!v0_2.d()) {
                String v12_0;
                boolean v1_10 = v3_3.q("EditText").r(1).P(5000);
                com.yunke.helper.script.Script v11 = com.yunke.helper.script.Script.a;
                int v8_3 = v11.n();
                if (!v1_10) {
                    v12_0 = 0;
                } else {
                    v12_0 = 1;
                }
                boolean v13_1 = new StringBuilder();
                v13_1.append("checkTiktokHome   searchEditNode!=null ");
                v13_1.append(v12_0);
                v13_1.append(" ");
                com.yunke.util.j.a(v8_3, v13_1.toString());
                if (v1_10) {
                    int v8_4 = v11.n();
                    boolean v13_4 = com.yunke.rpa.uni.UiObject.u(v1_10, 0, 0, 2, 0);
                    StringBuilder v14_1 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                    if (v14_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                        v14_1 = 0;
                    }
                    boolean v1_11 = v1_10.K0(v14_1.getIndustry(), 0);
                    StringBuilder v14_4 = new StringBuilder();
                    v14_4.append("checkTiktokHome   searchClickState click ");
                    v14_4.append(v13_4);
                    v14_4.append(" text=");
                    v14_4.append(v1_11);
                    v14_4.append(" ");
                    com.yunke.util.j.a(v8_4, v14_4.toString());
                    v3_3.P0(1000);
                    boolean v1_14 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
                    if (v1_14) {
                        v4_1 = v1_14;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    }
                    boolean v1_15 = v4_1.getIndustry();
                    String v2_8 = new StringBuilder();
                    v2_8.append("开始查找“");
                    v2_8.append(v1_15);
                    v2_8.append("”相关视频，请稍等...");
                    void v0_3 = v0_2.D(v2_8.toString());
                    boolean v1_2 = v3_3.q("TextView").n0("搜索").P(3000);
                    String v2_0 = v11.n();
                    if (!v1_2) {
                        v5_0 = 0;
                    }
                    String v4_2 = new StringBuilder();
                    v4_2.append("checkTiktokHome   searchTvNode!=null ");
                    v4_2.append(v5_0);
                    v4_2.append(" ");
                    com.yunke.util.j.a(v2_0, v4_2.toString());
                    if (v1_2) {
                        if (!v0_3.d()) {
                            com.yunke.rpa.api.By.x(v3_3, v1_2.unwrap(), 0, 0, 4, 0);
                            void v0_1 = v0_3.D("准备查找相关视频");
                            v3_3.P0(5000);
                            boolean v1_3 = v0_1.l(v1_2);
                            v3_3.P0(1500);
                            String v2_3 = v11.n();
                            String v3_1 = new StringBuilder();
                            v3_1.append("checkTiktokHome   11111");
                            v3_1.append(v1_3);
                            com.yunke.util.j.a(v2_3, v3_1.toString());
                            return v1_3;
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

    static synthetic boolean k(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = -1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.j(p1, p2);
    }

    private final boolean l(com.yunke.rpa.uni.UiObject p17)
    {
        int v9_4;
        String v0_0 = com.yunke.rpa.api.By.a;
        String v2_3 = v0_0.q("HorizontalScrollView").P(2000);
        com.yunke.helper.script.Script v5 = com.yunke.helper.script.Script.a;
        int v6_1 = v5.n();
        if (v2_3 == null) {
            v9_4 = 0;
        } else {
            v9_4 = 1;
        }
        String v10_6 = new StringBuilder();
        v10_6.append("findVideo hsNode!=null ");
        v10_6.append(v9_4);
        v10_6.append(" ");
        com.yunke.util.j.a(v6_1, v10_6.toString());
        if (v2_3 != null) {
            com.yunke.rpa.uni.UiObject.s0(p17, 0, 0, 2, 0);
            String v1_11 = v0_0.q("HorizontalScrollView").P(2000);
            if (v1_11 != null) {
                if (!this.d()) {
                    StringBuilder v11_6;
                    String v1_12 = v1_11.N(v0_0.R0("视频"));
                    String v10_17 = v5.n();
                    if (v1_12 == null) {
                        v11_6 = 0;
                    } else {
                        v11_6 = 1;
                    }
                    String v1_14;
                    if (v1_12 == null) {
                        v1_14 = 0;
                    } else {
                        String v1_13 = v1_12.u0();
                        if (v1_13 == null) {
                        } else {
                            v1_14 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_13, 0, 0, 2, 0));
                        }
                    }
                    String v12_5 = new StringBuilder();
                    v12_5.append("findVideo videoNode!=null ");
                    v12_5.append(v11_6);
                    v12_5.append(" ");
                    v12_5.append(v1_14);
                    com.yunke.util.j.a(v10_17, v12_5.toString());
                    v0_0.P0(5000);
                    if (!this.d()) {
                        String v10_18;
                        String v1_20 = v0_0.q("androidx.viewpager.widget.ViewPager").P(3000);
                        int v9_11 = v5.n();
                        if (v1_20 == null) {
                            v10_18 = 0;
                        } else {
                            v10_18 = 1;
                        }
                        StringBuilder v11_8 = new StringBuilder();
                        v11_8.append("findVideo vpNode ");
                        v11_8.append(v10_18);
                        com.yunke.util.j.a(v9_11, v11_8.toString());
                        if (v1_20 != null) {
                            String v1_21 = v1_20.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                            int v9_0 = v5.n();
                            String v10_0 = v1_21.size();
                            StringBuilder v11_1 = new StringBuilder();
                            v11_1.append("findVideo rvArray ");
                            v11_1.append(v10_0);
                            com.yunke.util.j.a(v9_0, v11_1.toString());
                            if (!this.d()) {
                                String v1_2;
                                int v9_2 = v1_21.size();
                                if (v9_2 == 1) {
                                    v1_2 = ((com.yunke.rpa.uni.UiObject) v1_21.get(0));
                                } else {
                                    if (v9_2 == 2) {
                                        v1_2 = ((com.yunke.rpa.uni.UiObject) v1_21.get(1));
                                    } else {
                                        v1_2 = 0;
                                    }
                                }
                                String v10_2;
                                int v9_3 = v5.n();
                                if (v1_2 == null) {
                                    v10_2 = 0;
                                } else {
                                    v10_2 = 1;
                                }
                                StringBuilder v11_2;
                                if (v1_2 == null) {
                                    v11_2 = 0;
                                } else {
                                    v11_2 = v1_2.l();
                                }
                                String v12_1;
                                if (v1_2 == null) {
                                    v12_1 = 0;
                                } else {
                                    v12_1 = Boolean.valueOf(v1_2.F0());
                                }
                                Integer v13_1;
                                if (v1_2 == null) {
                                    v13_1 = 0;
                                } else {
                                    Integer v13_0 = v1_2.q();
                                    if (v13_0 == null) {
                                    } else {
                                        v13_1 = Integer.valueOf(v13_0.size());
                                    }
                                }
                                StringBuilder v14_1 = new StringBuilder();
                                v14_1.append("findVideo videoRvNode ");
                                v14_1.append(v10_2);
                                v14_1.append(" bounds=");
                                v14_1.append(v11_2);
                                v14_1.append(" scrollable=");
                                v14_1.append(v12_1);
                                v14_1.append(" size=");
                                v14_1.append(v13_1);
                                com.yunke.util.j.a(v9_3, v14_1.toString());
                                if (v1_2 != null) {
                                    int v9_5 = v5.n();
                                    String v10_10 = v1_2.q().size();
                                    StringBuilder v11_5 = new StringBuilder();
                                    v11_5.append("videoRvNode==");
                                    v11_5.append(v10_10);
                                    com.yunke.util.j.a(v9_5, v11_5.toString());
                                    if (v1_2.q().size() <= 0) {
                                        return 0;
                                    } else {
                                        v0_0.P0(2000);
                                        String v0_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v1_2.q()));
                                        if (v0_3 != null) {
                                            com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
                                        }
                                        String v0_4 = v5.n();
                                        String v1_5 = new StringBuilder();
                                        v1_5.append("findVideo videoRvNode click=");
                                        v1_5.append(1);
                                        com.yunke.util.j.a(v0_4, v1_5.toString());
                                        return 1;
                                    }
                                } else {
                                    com.yunke.util.j.a(v5.n(), "videoRvNode为null");
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            com.yunke.util.j.a(v5.n(), "第一个视频没找到，直接退出");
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
            com.yunke.util.j.a(v5.n(), "checkTiktokHome   222222 ");
            return 0;
        }
    }

    private final boolean m()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenFollowType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.TiktokGrowUpScript.a.m(v1_0.getFollowFrequency());
        } else {
            return 0;
        }
    }

    private final boolean n(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p13)
    {
        if (!this.d()) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(1500);
            boolean v3_2 = v0_1.q("android.widget.TextView").n0("关注").r(1).P(1000);
            if (v3_2) {
                if ((!v3_2.isClickable()) || (!v3_2.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v3_2, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v3_2, 0, 0, 2, 0);
                }
                p13.setOpenFollowType(1);
                boolean v3_3 = com.blankj.utilcode.util.p1.M();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getNowString()");
                p13.setFollowTime(v3_3);
                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.D("关注联系人");
            }
            String v2_3 = v0_1.q("android.widget.TextView").n0("回关").r(1).P(1000);
            if (v2_3 != null) {
                if ((!v2_3.isClickable()) || (!v2_3.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v2_3, 0, 0, 2, 0);
                }
                p13.setOpenFollowType(1);
                String v2_5 = com.blankj.utilcode.util.p1.M();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "getNowString()");
                p13.setFollowTime(v2_5);
                com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.D("关注联系人");
            }
            v0_1.P0(1000);
            com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
            v0_1.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final int o(String p15, String p16)
    {
        if (!android.text.TextUtils.isEmpty(p15)) {
            String v8 = kotlin.text.StringsKt.replace$default(p15, p16, "", 0, 4, 0);
            if (!android.text.TextUtils.isEmpty(v8)) {
                try {
                    return Integer.parseInt(kotlin.text.StringsKt.replace$default(v8, "岁", "", 0, 4, 0));
                } catch (Exception) {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private final void p(String p17)
    {
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.n = "";
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.o = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("9");
        v1_0.setAnalysisSubType("1");
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript$getCommentStr$2());
        return;
    }

    private final boolean q(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_3 = 0;
        }
        String v1_0 = v1_3.getLookVideoNumber();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("最多浏览数量");
        v4_1.append(v1_0);
        v4_1.append("---当前数量");
        v4_1.append(p7);
        com.yunke.util.j.a(v0_1, v4_1.toString());
        int v0_2 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        if (v0_2 != 0) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (p7 < v2.getLookVideoNumber()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final long r()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String s()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.n;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getReplyContent text=");
        v2_3.append(v0_1);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        return v0_1;
    }

    private final java.util.List t()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            String v2_1 = ((String) v0_1.next());
            com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v3_1 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v3_1.setKey(v2_1);
            v1_1.add(v3_1);
        }
        return v1_1;
    }

    private final String u()
    {
        String v9_4;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        String v2_0 = 1;
        long v1_2 = com.yunke.rpa.uni.BySelector.Q(v0.q("LinearLayout").r(1).w("分享").w0(v2_0), 0, v2_0, 0);
        int v6_0 = com.yunke.helper.script.Script.a;
        void v7_0 = v6_0.n();
        if (v1_2 == 0) {
            v9_4 = 0;
        } else {
            v9_4 = 1;
        }
        String v10_0;
        if (v1_2 == 0) {
            v10_0 = 0;
        } else {
            v10_0 = v1_2.F();
        }
        long v1_9;
        if (v1_2 == 0) {
            v1_9 = 0;
        } else {
            v1_9 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_2, 0, 0, 2, 0));
        }
        String v14_0;
        int v12_5 = new StringBuilder();
        v12_5.append("shareNode ");
        v12_5.append(v9_4);
        v12_5.append("  desc=");
        v12_5.append(v10_0);
        v12_5.append(" click=");
        v12_5.append(v1_9);
        com.yunke.util.j.a(v7_0, v12_5.toString());
        v0.P0(1000);
        void v7_2 = this.D("准备获取视频链接");
        v0.P0(1000);
        int v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").n0("复制链接").w0(v2_0), 0, v2_0, 0);
        String v13_2 = v6_0.n();
        if (v12_0 == 0) {
            v14_0 = 0;
        } else {
            v14_0 = 1;
        }
        int v15_0;
        if (v12_0 == 0) {
            v15_0 = 0;
        } else {
            v15_0 = v12_0.Q0();
        }
        String v9_9 = new StringBuilder();
        v9_9.append("copyLinkNode ");
        v9_9.append(v14_0);
        v9_9.append("  text=");
        v9_9.append(v15_0);
        com.yunke.util.j.a(v13_2, v9_9.toString());
        if (v12_0 == 0) {
            int v15_1;
            v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").n0("分享至").w0(v2_0), 0, v2_0, 0);
            String v13_4 = v6_0.n();
            if (v12_0 == 0) {
                v15_1 = 0;
            } else {
                v15_1 = 1;
            }
            StringBuilder v8_0;
            if (v12_0 == 0) {
                v8_0 = 0;
            } else {
                v8_0 = v12_0.Q0();
            }
            int v11_1 = new StringBuilder();
            v11_1.append("copyLinkNode1 ");
            v11_1.append(v15_1);
            v11_1.append("  text=");
            v11_1.append(v8_0);
            com.yunke.util.j.a(v13_4, v11_1.toString());
        }
        if (v12_0 == 0) {
            long v4_0;
            v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").r0("分享到").w0(v2_0), 0, v2_0, 0);
            String v3_1 = v6_0.n();
            if (v12_0 == 0) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            StringBuilder v8_5;
            if (v12_0 == 0) {
                v8_5 = 0;
            } else {
                v8_5 = v12_0.Q0();
            }
            int v11_4 = new StringBuilder();
            v11_4.append("copyLinkNode1 ");
            v11_4.append(v4_0);
            v11_4.append("  text=");
            v11_4.append(v8_5);
            com.yunke.util.j.a(v3_1, v11_4.toString());
        }
        long v4_2 = "";
        if (!v7_2.d()) {
            StringBuilder v8_6;
            String v3_3 = v6_0.n();
            if (v12_0 == 0) {
                v8_6 = 0;
            } else {
                v8_6 = 1;
            }
            String v9_1;
            if (v12_0 == 0) {
                v9_1 = 0;
            } else {
                String v9_0 = v12_0.u0();
                if (v9_0 == null) {
                } else {
                    v9_1 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v9_0, 0, 0, 2, 0));
                }
            }
            int v11_7 = new StringBuilder();
            v11_7.append("copyLinkNode ");
            v11_7.append(v8_6);
            v11_7.append("  click=");
            v11_7.append(v9_1);
            com.yunke.util.j.a(v3_3, v11_7.toString());
            v0.P0(2500);
            long v1_5 = v0.q("TextView").o0("https").P(2000);
            String v3_5 = v6_0.n();
            if (v1_5 == 0) {
                v2_0 = 0;
            }
            int v6_1;
            if (v1_5 == 0) {
                v6_1 = 0;
            } else {
                v6_1 = v1_5.Q0();
            }
            StringBuilder v8_13 = new StringBuilder();
            v8_13.append("videoShareLinkNode!=null ");
            v8_13.append(v2_0);
            v8_13.append("  ");
            v8_13.append(v6_1);
            com.yunke.util.j.a(v3_5, v8_13.toString());
            if (v1_5 == 0) {
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                v0.P0(1000);
                return "";
            } else {
                long v1_7 = v1_5.Q0();
                if (v1_7 != 0) {
                    v4_2 = v1_7;
                }
                v0.P0(1500);
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                return v4_2;
            }
        } else {
            return "";
        }
    }

    private final void v()
    {
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.g.clear();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.e.clear();
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.f.clear();
        return;
    }

    private final boolean w()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.i > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.h)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.h);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.i);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean x(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.w()) {
                if (!this.d()) {
                    com.yunke.rpa.api.By.a.P0(10000);
                    v1 += 10000;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean y()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_3 = v0_0.q("android.widget.Button").z("侧边栏").P(500);
        com.yunke.rpa.uni.UiObject v4_3 = v0_0.q("android.widget.ImageView").v("拍摄，按钮").P(500);
        int v0_3 = v0_0.q("android.widget.TextView").n0("首页").P(500);
        if ((v1_3 == null) || ((v4_3 == null) || (v0_3 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean z()
    {
        if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1), 0, 1, 0) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean J(com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, Boolean p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskModel");
        if (p3 != 0) {
            com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.b = p3.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.d = p1;
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.i = p5;
        com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.h = System.currentTimeMillis();
        int v1_2 = this.L("", p2);
        if (this.d()) {
            v1_2 = 0;
        }
        return v1_2;
    }
}
