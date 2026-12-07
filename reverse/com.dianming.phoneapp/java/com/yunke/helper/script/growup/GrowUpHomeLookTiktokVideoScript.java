package com.yunke.helper.script.growup;
public final class GrowUpHomeLookTiktokVideoScript {
    public static final com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript a;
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

    static GrowUpHomeLookTiktokVideoScript()
    {
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a = new com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.c = 1;
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.g = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.j = "";
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.n = "";
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.p = 8;
        return;
    }

    private GrowUpHomeLookTiktokVideoScript()
    {
        return;
    }

    private final boolean A()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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

    private final void B(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.l) > 1000) {
            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.l = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String C(String p7, java.util.List p8)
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

    private final void D(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript$a(this.r(), 0), 3, 0);
        }
        return;
    }

    private final void E()
    {
        String v0_1 = com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -300), (com.blankj.utilcode.util.g1.d() / 2), ((com.blankj.utilcode.util.g1.c() / 2) + -300), 1500, 0, 0, 64, 0);
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("checkVideo scroll=");
        v2_1.append(v0_1);
        com.yunke.util.j.a(v1_2, v2_1.toString());
        return;
    }

    private final boolean F(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18, String p19)
    {
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        v2.P0(2000);
        void v0_1 = this.B("准备发评论");
        if (!v0_1.e()) {
            int v13_0;
            long v7_4 = v2.q("android.widget.EditText").w0(1).P(1000);
            com.yunke.helper.script.Script v11 = com.yunke.helper.script.Script.a;
            int v12_0 = v11.n();
            if (v7_4 == 0) {
                v13_0 = 0;
            } else {
                v13_0 = 1;
            }
            int v14_1 = new StringBuilder();
            v14_1.append("commentEditNode =");
            v14_1.append(v13_0);
            v14_1.append(" ");
            com.yunke.util.j.a(v12_0, v14_1.toString());
            if (v7_4 != 0) {
                long v7_5 = com.yunke.rpa.uni.UiObject.u(v7_4, 0, 0, 2, 0);
                v2.P0(1000);
                int v14_2 = v11.n();
                int v15_2 = new StringBuilder();
                v15_2.append("commentEditNode click=");
                v15_2.append(v7_5);
                com.yunke.util.j.a(v14_2, v15_2.toString());
                int v5_17 = v2.q("android.widget.EditText").w0(1).P(1000);
                if (v5_17 != 0) {
                    int v5_21;
                    v5_17.K0(p19, 0);
                    v2.P0(1000);
                    String v3_5 = v2.q("TextView").n0("发送").P(2000);
                    String v4_13 = v11.n();
                    if (v3_5 == null) {
                        v5_21 = 0;
                    } else {
                        v5_21 = 1;
                    }
                    long v7_8;
                    if (v3_5 == null) {
                        v7_8 = 0;
                    } else {
                        v7_8 = v3_5.r();
                    }
                    int v12_3;
                    if (v3_5 == null) {
                        v12_3 = 0;
                    } else {
                        v12_3 = v3_5.Q0();
                    }
                    int v14_3;
                    if (v3_5 == null) {
                        v14_3 = 0;
                    } else {
                        v14_3 = v3_5.F();
                    }
                    int v15_3;
                    if (v3_5 == null) {
                        v15_3 = 0;
                    } else {
                        v15_3 = v3_5.l();
                    }
                    int v8_1;
                    if (v3_5 == null) {
                        v8_1 = 0;
                    } else {
                        v8_1 = Boolean.valueOf(v3_5.y());
                    }
                    StringBuilder v9_2 = new StringBuilder();
                    v9_2.append("commentSendNode =");
                    v9_2.append(v5_21);
                    v9_2.append("  class=");
                    v9_2.append(v7_8);
                    v9_2.append(" text=");
                    v9_2.append(v12_3);
                    v9_2.append(" desc=");
                    v9_2.append(v14_3);
                    v9_2.append(" bounds=");
                    v9_2.append(v15_3);
                    v9_2.append(" clickable=");
                    v9_2.append(v8_1);
                    com.yunke.util.j.a(v4_13, v9_2.toString());
                    if (v3_5 != null) {
                        if (!v0_1.e()) {
                            if ((!v3_5.isClickable()) || (!v3_5.isEnabled())) {
                                String v4_3 = v3_5.u0();
                                if ((v4_3 == null) || ((!v4_3.isClickable()) || (!v4_3.isEnabled()))) {
                                    String v4_4 = com.yunke.helper.ui.windows.Windows.a;
                                    v4_4.d0(0);
                                    v2.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v3_5, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v11.n(), "commentSendNode oldClicks=");
                                    String v3_1 = 1;
                                    v4_4.d0(1);
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v4_3, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v11.n(), "commentBase click=");
                                    v3_1 = 1;
                                }
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v3_5, 0, 0, 2, 0);
                                com.yunke.util.j.a(v11.n(), "commentSendNode click=");
                            }
                            String v4_9 = new StringBuilder();
                            v4_9.append("发送评论");
                            v4_9.append(p19);
                            v4_9.append("完成");
                            v0_1.B(v4_9.toString());
                            p18.setReply(v3_1);
                            p18.setReply(p19);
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

    private final void G(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean I(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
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
        return p1.H(p2, p3, p4, p5, p6);
    }

    private final boolean J(String p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        int v1_1 = v0_0.n();
        boolean v2_4 = new StringBuilder();
        v2_4.append("开始任务taskConfig=");
        v2_4.append(p8);
        com.yunke.util.j.a(v1_1, v2_4.toString());
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.e()) {
                this.t();
                int v8_5 = com.yunke.helper.utils.AppUtils.a;
                boolean v2_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                boolean v2_1 = v8_5.i(v2_0);
                String v4_1 = new StringBuilder();
                v4_1.append("appVersion:");
                v4_1.append(v2_1);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                if (!p9) {
                    v8_5.u();
                }
                if (!this.e()) {
                    int v8_7 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v8_7.h();
                    if (!this.e()) {
                        if (!this.u()) {
                            if (v8_7.q(p9)) {
                                if (!this.e()) {
                                    this.B("进入首页...");
                                    com.yunke.rpa.api.By.a.P0(5000);
                                    if (!this.e()) {
                                        if (!this.u()) {
                                            boolean v2_13 = this.k();
                                            if (!this.e()) {
                                                if (!this.u()) {
                                                    if (!v2_13) {
                                                        if (v8_7.q(p9)) {
                                                            v2_13 = this.k();
                                                        } else {
                                                            this.B("未找到主界面...");
                                                            return 0;
                                                        }
                                                    }
                                                    int v8_11;
                                                    int v8_9 = v0_0.n();
                                                    boolean v9_2 = new StringBuilder();
                                                    v9_2.append("findVideoState====");
                                                    v9_2.append(v2_13);
                                                    com.yunke.util.j.a(v8_9, v9_2.toString());
                                                    if (!v2_13) {
                                                        v8_11 = 0;
                                                    } else {
                                                        v8_11 = this.f();
                                                    }
                                                    if (!this.e()) {
                                                        return v8_11;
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
                                            return 1;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                this.B("未找到主界面...");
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
            this.B("未安装抖音...");
            return 0;
        }
    }

    static synthetic boolean K(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.J(p1, p2);
    }

    public static final synthetic String a()
    {
        return com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.n;
    }

    public static final synthetic void b(String p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.n = p0;
        return;
    }

    public static final synthetic void c(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.o = p0;
        return;
    }

    private final void d(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.TiktokGrowUpScript.a.q(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e.add(p5);
                return;
            }
        }
        v1_0 = 0;
    }

    private final boolean e()
    {
        int v1_2;
        String v0_0 = com.yunke.helper.script.Script.a;
        if ((!v0_0.h()) && (v0_0.o())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        if (v1_2 != 0) {
            int v3_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.m;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.m = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1_2;
    }

    private final boolean f()
    {
        void v0_0 = this;
        while(true) {
            String v1_0 = com.yunke.rpa.api.By.a;
            v1_0.P0(1000);
            if (!v0_0.e()) {
                if (!v0_0.u()) {
                    com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v7_1 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                    void v4_0 = "";
                    v7_1.setKey("");
                    int v8_16 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
                    if (v8_16 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                        v8_16 = 0;
                    }
                    StringBuilder v15_3;
                    v7_1.setBatchId(v8_16.getBatchId());
                    v7_1.setPlatform("tiktok");
                    v7_1.setType(1);
                    v7_1.setStartTime(com.yunke.common.util.DateUtils.a.i());
                    int v8_30 = v1_0.S0("直播间").w0(1).P(1500);
                    int v13_6 = com.yunke.helper.script.Script.a;
                    int v14_9 = v13_6.n();
                    if (v8_30 == 0) {
                        v15_3 = 0;
                    } else {
                        v15_3 = v8_30.Q0();
                    }
                    void v2_17 = new StringBuilder();
                    v2_17.append("advNode！=null  liveNode !=null  liveNode text=");
                    v2_17.append(v15_3);
                    com.yunke.util.j.a(v14_9, v2_17.toString());
                    if (v8_30 == 0) {
                        if (!v0_0.e()) {
                            if (!com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.c) {
                                v0_0.y();
                            }
                            long v12_0;
                            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.c = 0;
                            void v2_26 = v1_0.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1).P(1500);
                            String v11_0 = v13_6.n();
                            if (v2_26 == 0) {
                                v12_0 = 0;
                            } else {
                                v12_0 = 1;
                            }
                            int v14_0;
                            if (v2_26 == 0) {
                                v14_0 = 0;
                            } else {
                                v14_0 = v2_26.Q0();
                            }
                            StringBuilder v15_1 = new StringBuilder();
                            v15_1.append("titleNode ");
                            v15_1.append(v12_0);
                            v15_1.append("  text=");
                            v15_1.append(v14_0);
                            com.yunke.util.j.a(v11_0, v15_1.toString());
                            if (v2_26 != 0) {
                                int v8_1;
                                String v11_1 = v2_26.Q0();
                                if (!kotlin.text.StringsKt.contains$default(v11_1, "@", 0, 2, 0)) {
                                    v8_1 = 1;
                                } else {
                                    v8_1 = 1;
                                    v11_1 = v11_1.substring(1);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "this as java.lang.String).substring(startIndex)");
                                }
                                com.yunke.rpa.api.By.Q0(v1_0, 0, v8_1, 0);
                                String v5_1 = new StringBuilder();
                                v5_1.append("进入");
                                v5_1.append(v11_1);
                                v5_1.append("的视频");
                                void v0_1 = v0_0.B(v5_1.toString());
                                com.yunke.rpa.api.By.Q0(v1_0, 0, v8_1, 0);
                                v7_1.setPublisher(v11_1);
                                String v3_2 = v1_0.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(v8_1).P(1000);
                                if (v3_2 != null) {
                                    String v5_5 = v3_2.Q0();
                                    if (v5_5 != null) {
                                        v4_0 = v5_5;
                                    }
                                }
                                String v3_3;
                                String v5_6 = v13_6.n();
                                if (v3_2 == null) {
                                    v3_3 = 0;
                                } else {
                                    v3_3 = 1;
                                }
                                int v8_4 = new StringBuilder();
                                v8_4.append("descNode ");
                                v8_4.append(v3_3);
                                v8_4.append("  text=");
                                v8_4.append(v4_0);
                                com.yunke.util.j.a(v5_6, v8_4.toString());
                                if (!kotlin.text.StringsKt.contains$default(v4_0, "广告", 0, 2, 0)) {
                                    if (!v0_1.o(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f.size())) {
                                        if (v4_0.length() == 0) {
                                            v4_0 = "暂无标题内容";
                                        }
                                        v7_1.setTitle(v4_0);
                                        String v3_12 = new StringBuilder();
                                        v3_12.append(v11_1);
                                        v3_12.append(v4_0);
                                        v7_1.setKey(v3_12.toString());
                                        if (com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f.contains(v7_1.getKey())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_1.getKey(), com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.j)) {
                                                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.k = 0;
                                            } else {
                                                String v1_3 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.k;
                                                if (v1_3 <= 10) {
                                                    com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.k = (v1_3 + 1);
                                                } else {
                                                    return 1;
                                                }
                                            }
                                            String v1_5 = v13_6.n();
                                            void v4_3 = new StringBuilder();
                                            v4_3.append(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.j);
                                            v4_3.append("---");
                                            v4_3.append(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.k);
                                            com.yunke.util.j.a(v1_5, v4_3.toString());
                                            void v0_2 = v0_1.E();
                                            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.j = v7_1.getKey();
                                            v0_0 = v0_2.B("视频浏览过，准备匹配下一条视频");
                                        } else {
                                            void v4_13;
                                            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f.add(v7_1.getKey());
                                            v1_0.P0(3000);
                                            void v4_9 = com.yunke.rpa.uni.BySelector.Q(v1_0.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                                            if ((v4_9 == 0) || (android.text.TextUtils.isEmpty(v4_9.F()))) {
                                                v4_13 = 0;
                                            } else {
                                                void v4_12 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a;
                                                if (!v4_12.h()) {
                                                } else {
                                                    com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_5 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
                                                    if (v6_5 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                        v6_5 = 0;
                                                    }
                                                    if ((v6_5.getReplyType() == 1) && (!android.text.TextUtils.isEmpty(v7_1.getTitle()))) {
                                                        v4_12.n(v7_1.getTitle());
                                                    }
                                                    v4_13 = 1;
                                                }
                                            }
                                            void v0_3 = v0_1.i();
                                            if (!v0_3.u()) {
                                                int v8_7 = 1;
                                                if (!v0_3.e()) {
                                                    com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_16 = com.yunke.rpa.uni.BySelector.Q(v1_0.q("LinearLayout").r(1).w("未点赞").w0(v8_7), 0, v8_7, 0);
                                                    String v11_6 = "0";
                                                    if (v6_16 != null) {
                                                        long v12_7 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a;
                                                        if (v12_7.z()) {
                                                            com.yunke.rpa.uni.UiObject.u(v6_16, 0, 0, 2, 0);
                                                            v7_1.setLike(1);
                                                        }
                                                        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_18;
                                                        String v25 = "未";
                                                        int v8_9 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                                                        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_17 = v6_16.F();
                                                        if (v6_17 == null) {
                                                            v6_18 = "0";
                                                        } else {
                                                            v6_18 = v12_7.C(v6_17, v8_9);
                                                            if (v6_18 == null) {
                                                            }
                                                        }
                                                        v7_1.setLikeNumber(v6_18);
                                                    }
                                                    int v8_10 = 1;
                                                    com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_23 = com.yunke.rpa.uni.BySelector.Q(v1_0.q("LinearLayout").r(1).w("收藏").w0(v8_10), 0, v8_10, 0);
                                                    if (v6_23 != null) {
                                                        int v8_11 = v6_23.F();
                                                        if ((v8_11 != 0) && ((v8_11.length() != 0) && ((com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.g()) && (kotlin.text.StringsKt.contains$default(v8_11, "未选中", 0, 2, 0))))) {
                                                            com.yunke.rpa.uni.UiObject.u(v6_23, 0, 0, 2, 0);
                                                            v7_1.setCollection(1);
                                                        }
                                                        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_25;
                                                        v25 = "未";
                                                        int v8_15 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                                                        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript v6_24 = v6_23.F();
                                                        if (v6_24 == null) {
                                                            v6_25 = "0";
                                                        } else {
                                                            v6_25 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.C(v6_24, v8_15);
                                                            if (v6_25 == null) {
                                                            }
                                                        }
                                                        v7_1.setCollectNumber(v6_25);
                                                    }
                                                    if (!v0_3.u()) {
                                                        if (v0_3.l()) {
                                                            com.yunke.rpa.uni.UiObject.s0(v2_26, 0, 0, 2, 0);
                                                            v0_3.m(v7_1);
                                                        }
                                                        void v2_9;
                                                        if (!v0_3.A()) {
                                                            v2_9 = "settingModel";
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject.s0(v2_26, 0, 0, 2, 0);
                                                            void v2_6 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
                                                            if (v2_6 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                v2_6 = 0;
                                                            }
                                                            if (v0_3.j(v2_6.getPrivateMsg(), v7_1)) {
                                                            } else {
                                                                v2_9 = "settingModel";
                                                                v1_0.P0(1000);
                                                                com.yunke.rpa.api.By.h(v1_0, 0, 0, 2, 0);
                                                                v1_0.P0(1000);
                                                            }
                                                        }
                                                        if (v0_3.u()) {
                                                            break;
                                                        }
                                                        int v8_18 = 1;
                                                        String v1_12 = com.yunke.rpa.uni.BySelector.Q(v1_0.q("LinearLayout").r(1).w("评论").w0(v8_18), 0, v8_18, 0);
                                                        if ((v1_12 != null) && (!android.text.TextUtils.isEmpty(v1_12.F()))) {
                                                            String v3_24 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "按钮", "评论"}));
                                                            String v5_9 = v1_12.F();
                                                            if (v5_9 != null) {
                                                                String v3_25 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.C(v5_9, v3_24);
                                                                if (v3_25 != null) {
                                                                    v11_6 = v3_25;
                                                                }
                                                            }
                                                            v7_1.setCommentNumber(v11_6);
                                                            if (v4_13 != 0) {
                                                                String v3_26 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
                                                                if (v3_26 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v2_9);
                                                                    v3_26 = 0;
                                                                }
                                                                if ((v3_26.getReplyType() != 1) || (android.text.TextUtils.isEmpty(v7_1.getTitle()))) {
                                                                    String v3_30 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
                                                                    if (v3_30 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v2_9);
                                                                        v3_30 = 0;
                                                                    }
                                                                    if (v3_30.getReplyType() == 1) {
                                                                        v0_0 = v0_3.E().d(v7_1);
                                                                    }
                                                                } else {
                                                                    if ((!com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.o) || (android.text.TextUtils.isEmpty(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.n))) {
                                                                    }
                                                                }
                                                                void v2_15 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.B("准备去发评论");
                                                                com.yunke.rpa.uni.UiObject.u(v1_12, 0, 0, 2, 0);
                                                                v2_15.F(v7_1, v2_15.q());
                                                            }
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
                                    v0_0 = v0_1.B("出现广告准备匹配下一条视频").E();
                                }
                            } else {
                                v0_0 = v0_0.E();
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        v0_0 = v0_0.B("出现直播间准备匹配下一条视频").E();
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

    private final boolean g()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("2", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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

    private final boolean h()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        int v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("7", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v1_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_2.getReply())) {
                int v1_5 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
                if (v1_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v1_5 = 0;
                }
                if (v1_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_7 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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

    private final void i()
    {
        if (!this.u()) {
            long v0_3 = (((long) 60000) * this.p());
            String v2_0 = com.yunke.helper.script.Script.a.n();
            String v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_3);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            this.v(v0_3);
            return;
        } else {
            return;
        }
    }

    private final boolean j(String p17, com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18)
    {
        String v3_5 = p18.getPublisher();
        String v4_13 = p18.getTitle();
        String v5_14 = new StringBuilder();
        v5_14.append(v3_5);
        v5_14.append(v4_13);
        String v3_0 = v5_14.toString();
        String v4_4 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.g;
        if (v4_4.contains(v3_0)) {
            String v3_2 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.h(v3_2, 0, 0, 2, 0);
            v3_2.P0(1000);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
            return 1;
        } else {
            v4_4.add(v3_0);
            if (!this.e()) {
                String v3_4 = com.yunke.rpa.api.By.a;
                v3_4.P0(1000);
                void v0_1 = this.B("准备给联系人发送私信");
                v3_4.P0(1000);
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                    if (!v0_1.e()) {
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
                                if (!v0_1.e()) {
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
                                    v0_1.B(v4_3.toString());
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

    private final boolean k()
    {
        if (!this.e()) {
            kotlin.Unit v0_1 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_0 = v0_1.R0("首页").P(2000);
            if (v2_0 != null) {
                kotlin.Unit v6 = 0;
                com.yunke.rpa.uni.UiObject.s0(v2_0, 0, 0, 2, 0);
                v0_1.P0(2000);
                com.yunke.rpa.uni.UiObject v2_1 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v2_1.n(), "正在进入推荐频道，请稍等000...");
                if (v0_1.A("已选中，推荐，按钮").P(2000) == null) {
                    com.yunke.util.j.a(v2_1.n(), "正在进入推荐频道，请稍等111...");
                    com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
                    v0_1.P0(1000);
                    if (v0_1.A("已选中，推荐，按钮").P(2000) == null) {
                        kotlin.Unit v0_5;
                        com.yunke.util.j.a(v2_1.n(), "正在进入推荐频道，请稍等...");
                        this.B("正在进入推荐频道，请稍等...");
                        kotlin.Unit v0_4 = v0_1.q("android.widget.HorizontalScrollView").w0(1).P(2000);
                        if (v0_4 == null) {
                            v0_5 = 0;
                        } else {
                            com.yunke.rpa.uni.UiObject v8_0 = 0;
                            while (v8_0 < 2) {
                                com.yunke.helper.accessibility.n.p1(v0_4, Boolean.FALSE);
                                com.yunke.rpa.api.By.a.P0(800);
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                                v8_0++;
                            }
                            v0_5 = kotlin.Unit.INSTANCE;
                        }
                        if (v0_5 != null) {
                            kotlin.Unit v0_6 = com.yunke.rpa.api.By.a;
                            com.yunke.rpa.uni.UiObject v8_10 = v0_6.z("返回").P(2000);
                            if (v8_10 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v8_10, 0, 0, 2, 0);
                                v0_6.P0(800);
                            }
                            if (v0_6.A("已选中，推荐，按钮").P(2000) == null) {
                                com.yunke.rpa.uni.UiObject v2_8 = v0_6.q("android.widget.HorizontalScrollView").w0(1).P(2000);
                                if (v2_8 != null) {
                                    com.yunke.rpa.uni.UiObject v2_11 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v2_8.q()));
                                    if (v2_11 != null) {
                                        com.yunke.rpa.uni.UiObject.s0(v2_11, 0, 0, 2, 0);
                                        v6 = kotlin.Unit.INSTANCE;
                                    }
                                }
                                if (v6 != null) {
                                    v0_6.P0(1500);
                                } else {
                                    return 0;
                                }
                            }
                            return 1;
                        } else {
                            return 0;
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
            return 0;
        }
    }

    private final boolean l()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenFollowType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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

    private final boolean m(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p13)
    {
        if (!this.e()) {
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
                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.B("关注联系人");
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
                com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.B("关注联系人");
            }
            v0_1.P0(1000);
            com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
            v0_1.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final void n(String p17)
    {
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.n = "";
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.o = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("9");
        v1_0.setAnalysisSubType("1");
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript$getCommentStr$2());
        return;
    }

    private final boolean o(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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
        int v0_2 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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

    private final long p()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String q()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.n;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getReplyContent text=");
        v2_3.append(v0_1);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        return v0_1;
    }

    private final java.util.List r()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f;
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

    private final String s()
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
        void v7_2 = this.B("准备获取视频链接");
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
        if (!v7_2.e()) {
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

    private final void t()
    {
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.g.clear();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e.clear();
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.f.clear();
        return;
    }

    private final boolean u()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.i > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.h)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.h);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.i);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean v(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.u()) {
                if (!this.e()) {
                    com.yunke.rpa.api.By.a.P0(5000);
                    v1 += 10000;
                    String v2_3 = com.yunke.helper.script.Script.a.n();
                    String v3_2 = new StringBuilder();
                    v3_2.append("等待----");
                    v3_2.append(v1);
                    com.yunke.util.j.a(v2_3, v3_2.toString());
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean w()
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

    private final boolean x()
    {
        if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1), 0, 1, 0) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean y()
    {
        if (!this.x()) {
            int v2_0 = 0;
            while (v2_0 <= 10) {
                if (!this.x()) {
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

    private final boolean z()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("1", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d;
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

    public final boolean H(com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskModel");
        if (p4 != null) {
            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.b = p4.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.d = p2;
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.i = p6;
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.h = System.currentTimeMillis();
        boolean v3_1 = this.J("", p3);
        if (p5 != null) {
            p5.a(com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.e, "", v3_1);
        }
        if (!this.e()) {
            return v3_1;
        } else {
            return 0;
        }
    }
}
