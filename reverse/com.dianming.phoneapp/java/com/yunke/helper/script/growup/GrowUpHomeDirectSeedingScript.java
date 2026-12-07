package com.yunke.helper.script.growup;
public final class GrowUpHomeDirectSeedingScript {
    public static final com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript a;
    private static boolean b;
    private static java.util.List c;
    private static java.util.List d;
    private static final java.util.List e;
    private static long f;
    private static long g;
    private static com.yunke.repository.model.TiktokGrowUpTaskModel h;
    private static long i;
    private static int j;
    private static String k;
    private static boolean l;
    public static final int m;

    static GrowUpHomeDirectSeedingScript()
    {
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.a = new com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.c = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.k = "";
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.m = 8;
        return;
    }

    private GrowUpHomeDirectSeedingScript()
    {
        return;
    }

    private final void A(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript$a(this.q(), 0), 3, 0);
        }
        return;
    }

    private final void B(com.yunke.rpa.uni.UiObject p5, int p6)
    {
        int v0 = 0;
        while (v0 < p6) {
            com.yunke.helper.accessibility.n.v1(p5, Boolean.FALSE);
            com.yunke.rpa.api.By.a.P0(800);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
            v0++;
        }
        return;
    }

    private final boolean C(com.yunke.rpa.uni.UiObject p4)
    {
        if (!com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表不能滚动");
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return 1;
        }
    }

    private final void D()
    {
        if (!this.d()) {
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4591870180066957722)), 1500, 0, 0, 64, 0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return;
        } else {
            return;
        }
    }

    private final boolean E(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18, String p19)
    {
        if (!this.d()) {
            int v9_0;
            com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
            v1_1.P0(1000);
            com.yunke.rpa.uni.UiObject v5_2 = v1_1.q("EditText").w0(1).P(1000);
            com.yunke.helper.script.Script v7 = com.yunke.helper.script.Script.a;
            int v8_0 = v7.n();
            if (v5_2 == null) {
                v9_0 = 0;
            } else {
                v9_0 = 1;
            }
            long v10_3 = new StringBuilder();
            v10_3.append("commentEditNode =");
            v10_3.append(v9_0);
            v10_3.append(" ");
            com.yunke.util.j.a(v8_0, v10_3.toString());
            if (v5_2 != null) {
                int v11_2;
                long v10_4 = com.yunke.rpa.uni.UiObject.u(v5_2, 0, 0, 2, 0);
                v1_1.P0(1000);
                int v11_1 = v7.n();
                int v12_1 = new StringBuilder();
                v12_1.append("commentEditNode click=");
                v12_1.append(v10_4);
                com.yunke.util.j.a(v11_1, v12_1.toString());
                v5_2.K0(p19, 0);
                v1_1.P0(1000);
                com.yunke.rpa.uni.UiObject v5_5 = v1_1.R0("发送").P(2000);
                long v10_7 = v7.n();
                if (v5_5 == null) {
                    v11_2 = 0;
                } else {
                    v11_2 = 1;
                }
                int v12_2;
                if (v5_5 == null) {
                    v12_2 = 0;
                } else {
                    v12_2 = v5_5.r();
                }
                int v13_1;
                if (v5_5 == null) {
                    v13_1 = 0;
                } else {
                    v13_1 = v5_5.Q0();
                }
                int v14;
                if (v5_5 == null) {
                    v14 = 0;
                } else {
                    v14 = v5_5.F();
                }
                int v15;
                if (v5_5 == null) {
                    v15 = 0;
                } else {
                    v15 = v5_5.l();
                }
                int v6_1;
                if (v5_5 == null) {
                    v6_1 = 0;
                } else {
                    v6_1 = Boolean.valueOf(v5_5.y());
                }
                String v3_14 = new StringBuilder();
                v3_14.append("commentSendNode =");
                v3_14.append(v11_2);
                v3_14.append("  class=");
                v3_14.append(v12_2);
                v3_14.append(" text=");
                v3_14.append(v13_1);
                v3_14.append(" desc=");
                v3_14.append(v14);
                v3_14.append(" bounds=");
                v3_14.append(v15);
                v3_14.append(" clickable=");
                v3_14.append(v6_1);
                com.yunke.util.j.a(v10_7, v3_14.toString());
                if (v5_5 != null) {
                    if (!this.d()) {
                        if ((!v5_5.isClickable()) || (!v5_5.isEnabled())) {
                            String v3_4 = v5_5.u0();
                            if ((v3_4 == null) || ((!v3_4.isClickable()) || (!v3_4.isEnabled()))) {
                                String v3_5 = com.yunke.helper.ui.windows.Windows.a;
                                v3_5.d0(0);
                                v1_1.P0(1000);
                                com.yunke.rpa.uni.UiObject.s0(v5_5, 0, 0, 2, 0);
                                com.yunke.util.j.a(v7.n(), "commentSendNode oldClicks=");
                                String v2_1 = 1;
                                v3_5.d0(1);
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v3_4, 0, 0, 2, 0);
                                com.yunke.util.j.a(v7.n(), "commentBase click=");
                                v2_1 = 1;
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v5_5, 0, 0, 2, 0);
                            com.yunke.util.j.a(v7.n(), "commentSendNode click=");
                        }
                        String v3_9 = new StringBuilder();
                        v3_9.append("发送评论");
                        v3_9.append(p19);
                        v3_9.append("完成");
                        this.y(v3_9.toString());
                        p18.setReply(v2_1);
                        p18.setReply(p19);
                        v1_1.P0(1000);
                        return v2_1;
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

    private final void F(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean H(com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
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
        return p1.G(p2, p3, p4, p5, p6);
    }

    private final boolean I(String p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        int v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_4 = new StringBuilder();
        v1_4.append("开始任务taskConfig=");
        v1_4.append(p7);
        com.yunke.util.j.a(v0_2, v1_4.toString());
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.d()) {
                this.r();
                int v7_5 = com.yunke.helper.utils.AppUtils.a;
                int v1_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
                int v1_1 = v7_5.i(v1_0);
                boolean v3_1 = new StringBuilder();
                v3_1.append("appVersion:");
                v3_1.append(v1_1);
                com.yunke.util.LogUtils.a.c(v3_1.toString());
                if (!p8) {
                    v7_5.u();
                }
                if (!this.d()) {
                    int v7_7 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v7_7.h();
                    if (!this.d()) {
                        if (v7_7.q(p8)) {
                            if (!this.d()) {
                                this.y("进入首页...");
                                com.yunke.rpa.api.By.a.P0(5000);
                                if (!this.d()) {
                                    boolean v3_3;
                                    int v1_11 = -1;
                                    if (!p8) {
                                        v3_3 = -1;
                                    } else {
                                        v3_3 = p8.getIndex();
                                    }
                                    boolean v3_4 = this.i(v3_3, p8);
                                    if (!this.d()) {
                                        if (!this.s()) {
                                            if (!v3_4) {
                                                if (v7_7.q(p8)) {
                                                    if (p8) {
                                                        v1_11 = p8.getIndex();
                                                    }
                                                    v3_4 = this.i(v1_11, p8);
                                                } else {
                                                    this.y("未找到主界面...");
                                                    return 0;
                                                }
                                            }
                                            if (!this.s()) {
                                                int v7_10;
                                                if (!v3_4) {
                                                    v7_10 = 0;
                                                } else {
                                                    v7_10 = this.w();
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
                            this.y("未找到主界面...");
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
            this.y("未安装抖音...");
            return 0;
        }
    }

    static synthetic boolean J(com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.I(p1, p2);
    }

    public static final synthetic void a(String p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.k = p0;
        return;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.l = p0;
        return;
    }

    private final void c(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.c.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.c.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.TiktokGrowUpScript.a.q(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.c.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.c.add(p5);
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
            int v3_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.j;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.j = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "看直播任务主动中断");
            }
        }
        return v1_2;
    }

    private final boolean e(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p21)
    {
        void v1_0 = com.yunke.rpa.api.By.a;
        v1_0.P0(10000);
        if (!this.d()) {
            if (com.yunke.rpa.uni.BySelector.Q(v1_0.q("android.widget.TextView").o0("直播已结束").w0(1), 0, 1, 0) == null) {
                int v16;
                void v15_0;
                v1_0.P0(3000);
                if (!this.g()) {
                    v15_0 = this;
                    v16 = 0;
                } else {
                    String v2_17 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
                    if (v2_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                        v2_17 = 0;
                    }
                    if ((v2_17.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p21.getTitle()))) {
                        v15_0 = this;
                    } else {
                        v15_0 = this.m(p21.getTitle());
                    }
                    v16 = 1;
                }
                void v15_2 = v15_0.h();
                if (!v15_2.s()) {
                    int v8_0;
                    if (!v15_2.v()) {
                        v8_0 = 2;
                    } else {
                        v8_0 = 2;
                        com.yunke.rpa.api.By.t0(v1_0, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                        v1_0.P0(200);
                        com.yunke.rpa.api.By.t0(v1_0, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                        v1_0.P0(200);
                        com.yunke.rpa.api.By.t0(v1_0, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                        p21.setLike(1);
                    }
                    String v2_2 = v1_0.q("android.widget.TextView").n0("关注").P(3000);
                    if (v2_2 != null) {
                        com.yunke.helper.ui.windows.Windows v3_1 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.a;
                        if (v3_1.l()) {
                            com.yunke.rpa.uni.UiObject.s0(v2_2, 0, 0, v8_0, 0);
                            p21.setOpenFollowType(1);
                            String v2_3 = com.blankj.utilcode.util.p1.M();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getNowString()");
                            p21.setFollowTime(v2_3);
                            v3_1.y("关注联系人");
                        }
                    }
                    if (!v15_2.s()) {
                        String v2_10 = v1_0.q("EditText").w0(1).P(3000);
                        if ((v2_10 != null) && (v16 != 0)) {
                            int v5_1 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
                            if (v5_1 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                v5_1 = 0;
                            }
                            if ((v5_1.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p21.getTitle()))) {
                                int v5_2 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
                                if (v5_2 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                    v5_2 = 0;
                                }
                                if (v5_2.getReplyType() == 1) {
                                    return 1;
                                }
                            } else {
                                if ((!com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.l) || (android.text.TextUtils.isEmpty(com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.k))) {
                                    return 1;
                                }
                            }
                            com.yunke.helper.ui.windows.Windows v3_11 = com.yunke.helper.ui.windows.Windows.a;
                            v3_11.d0(0);
                            v1_0.P0(1000);
                            com.yunke.rpa.uni.UiObject.s0(v2_10, 0, 0, v8_0, 0);
                            void v1_2 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.a.y("准备去发评论");
                            v1_2.E(p21, v1_2.p());
                            v3_11.d0(1);
                        }
                        return 1;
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

    private final boolean f()
    {
        return 0;
    }

    private final boolean g()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        int v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("7", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v1_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_2.getReply())) {
                int v1_5 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
                if (v1_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v1_5 = 0;
                }
                if (v1_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_7 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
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
        if (!this.s()) {
            long v0_3 = (((long) 60000) * this.o());
            String v2_0 = com.yunke.helper.script.Script.a.n();
            String v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_3);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            this.t(v0_3);
            return;
        } else {
            return;
        }
    }

    private final boolean i(int p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        p8 = com.yunke.rpa.api.By.a;
        boolean v9_1 = p8.R0("首页").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v9_1) {
            String v2_0 = 0;
            com.yunke.rpa.uni.UiObject.s0(v9_1, 0, 0, 2, 0);
            p8.P0(2000);
            if (p8.A("已选中，直播，按钮").P(2000) == null) {
                this.y("正在进入直播频道，请稍等...");
                com.yunke.rpa.uni.UiObject v5_2 = p8.q("android.widget.HorizontalScrollView").w0(1).P(2000);
                if (v5_2 != null) {
                    com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.a.B(v5_2, 3);
                    v2_0 = kotlin.Unit.INSTANCE;
                }
                if (v2_0 != null) {
                    if (!this.k()) {
                        boolean v9_10 = p8.q("android.widget.HorizontalScrollView").w0(1).P(2000);
                        if (v9_10) {
                            com.yunke.helper.accessibility.n.p1(v9_10, Boolean.FALSE);
                            p8.P0(800);
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                        }
                        if (!this.k()) {
                            return 0;
                        }
                    }
                    p8.P0(1500);
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean j(com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = -1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.i(p1, p2);
    }

    private final boolean k()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        String v0_2 = v0_0.q("android.widget.TextView").x("直播，按钮").w0(1).P(2000);
        if (v0_2 == null) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject.s0(v0_2, 0, 0, 2, 0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击直播按钮");
            return 1;
        }
    }

    private final boolean l()
    {
        return 0;
    }

    private final void m(String p17)
    {
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.k = "";
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.l = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("9");
        v1_0.setAnalysisSubType("1");
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript$getCommentStr$2());
        return;
    }

    private final boolean n(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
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
        int v0_2 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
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

    private final long o()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String p()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.k;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getReplyContent text=");
        v2_3.append(v0_1);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        return v0_1;
    }

    private final java.util.List q()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d;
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

    private final void r()
    {
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.e.clear();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.c.clear();
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d.clear();
        return;
    }

    private final boolean s()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.g > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.f)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.f);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.g);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean t(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.s()) {
                if (!this.d()) {
                    com.yunke.rpa.api.By.a.P0(10000);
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

    private final boolean u()
    {
        if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1), 0, 1, 0) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean v()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("6", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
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

    private final boolean w()
    {
        void v0_0 = this;
        while(true) {
            long v1_0 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v1_0.n(), "进入直播页面");
            if (!v0_0.s()) {
                com.yunke.rpa.api.By v4 = com.yunke.rpa.api.By.a;
                v4.P0(1000);
                if (v4.A("已选中，直播，按钮").w0(1).P(2000) != null) {
                    if (!v0_0.s()) {
                        if (v0_0.n(com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d.size())) {
                            break;
                        }
                        com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v14_1 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                        v14_1.setKey("");
                        int v5_12 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
                        if (v5_12 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v5_12 = 0;
                        }
                        com.yunke.rpa.uni.UiObject v16_1;
                        v14_1.setBatchId(v5_12.getBatchId());
                        v14_1.setPlatform("tiktok");
                        v14_1.setType(2);
                        v14_1.setPublisher("");
                        v14_1.setTitle("");
                        v14_1.setStartTime(com.yunke.common.util.DateUtils.a.i());
                        v4.P0(1000);
                        int v6_9 = v4.q("android.widget.TextView").r0("@").w0(1).P(3000);
                        if (v6_9 == 0) {
                            v16_1 = 2;
                        } else {
                            int v10_1 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.a;
                            v16_1 = 2;
                            v14_1.setPublisher(v10_1.z(v6_9.Q0(), kotlin.collections.CollectionsKt.listOf("@")));
                            int v5_1 = v6_9.u0();
                            if (v5_1 != 0) {
                                boolean v2_1 = v5_1.I(v4.q("android.widget.TextView"));
                                if ((!v2_1.isEmpty()) && (v2_1.size() > 1)) {
                                    v14_1.setTitle(v10_1.z(((com.yunke.rpa.uni.UiObject) v2_1.get(1)).Q0(), kotlin.collections.CollectionsKt.listOf("，按钮")));
                                }
                            }
                        }
                        boolean v2_6 = v14_1.getPublisher();
                        int v5_6 = v14_1.getTitle();
                        int v6_1 = new StringBuilder();
                        v6_1.append(v2_6);
                        v6_1.append(v5_6);
                        v14_1.setKey(v6_1.toString());
                        long v1_1 = v1_0.n();
                        boolean v2_9 = v14_1.getPublisher();
                        int v5_7 = v14_1.getTitle();
                        int v6_3 = new StringBuilder();
                        v6_3.append(v2_9);
                        v6_3.append("---");
                        v6_3.append(v5_7);
                        com.yunke.util.j.a(v1_1, v6_3.toString());
                        if ((com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d.contains(v14_1.getKey())) || (android.text.TextUtils.isEmpty(v14_1.getTitle()))) {
                            v0_0 = v0_0.D();
                        } else {
                            com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.d.add(v14_1.getKey());
                            long v1_9 = v16_1;
                            com.yunke.rpa.api.By.t0(v4, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                            com.yunke.rpa.api.By.Q0(v4, 0, 1, 0);
                            com.yunke.rpa.api.By.t0(v4, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                            void v0_1 = v0_0.y("进入直播");
                            if (v0_1.e(v14_1)) {
                                v0_1 = v0_1.c(v14_1);
                            }
                            v4.P0(1000);
                            com.yunke.rpa.api.By.h(v4, 0, 0, v1_9, 0);
                            v4.P0(1000);
                            v0_0 = v0_1.D();
                            v4.P0(3000);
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
        return 1;
    }

    private final boolean x()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h;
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

    private final void y(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.i) > 1000) {
            com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.i = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String z(String p7, java.util.List p8)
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

    public final boolean G(com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, Boolean p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskModel");
        if (p3 != 0) {
            com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.b = p3.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.h = p1;
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.g = p5;
        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.f = System.currentTimeMillis();
        int v1_2 = this.I("", p2);
        if (this.d()) {
            v1_2 = 0;
        }
        return v1_2;
    }
}
