package com.yunke.helper.script.growup;
public final class GrowUpSearchDirectSeedingScript {
    public static final com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript a;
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

    static GrowUpSearchDirectSeedingScript()
    {
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a = new com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.k = "";
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.m = 8;
        return;
    }

    private GrowUpSearchDirectSeedingScript()
    {
        return;
    }

    private final void A(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript$a(this.q(), 0), 3, 0);
        }
        return;
    }

    private final boolean B(com.yunke.rpa.uni.UiObject p4)
    {
        if (!com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表不能滚动");
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return 1;
        }
    }

    private final boolean C(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18, String p19)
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

    private final void D(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean F(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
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
        return p1.E(p2, p3, p4, p5, p6);
    }

    private final boolean G(String p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        int v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_4 = new StringBuilder();
        v1_4.append("开始任务taskConfig=");
        v1_4.append(p7);
        com.yunke.util.j.a(v0_2, v1_4.toString());
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.d()) {
                this.s();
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
                                        if (!this.t()) {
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
                                            if (!this.t()) {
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

    static synthetic boolean H(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.G(p1, p2);
    }

    public static final synthetic void a(String p0)
    {
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.k = p0;
        return;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.l = p0;
        return;
    }

    private final void c(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.TiktokGrowUpScript.a.q(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c.add(p5);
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
            int v3_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.j;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.j = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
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
                    String v2_17 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
                if (!v15_2.t()) {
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
                        com.yunke.helper.ui.windows.Windows v3_1 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a;
                        if (v3_1.l()) {
                            com.yunke.rpa.uni.UiObject.s0(v2_2, 0, 0, v8_0, 0);
                            p21.setOpenFollowType(1);
                            String v2_3 = com.blankj.utilcode.util.p1.M();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getNowString()");
                            p21.setFollowTime(v2_3);
                            v3_1.y("关注联系人");
                        }
                    }
                    if (!v15_2.t()) {
                        String v2_10 = v1_0.q("EditText").w0(1).P(3000);
                        if ((v2_10 != null) && (v16 != 0)) {
                            int v5_1 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
                            if (v5_1 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                v5_1 = 0;
                            }
                            if ((v5_1.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p21.getTitle()))) {
                                int v5_2 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
                                if (v5_2 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                    v5_2 = 0;
                                }
                                if (v5_2.getReplyType() == 1) {
                                    return 1;
                                }
                            } else {
                                if ((!com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.l) || (android.text.TextUtils.isEmpty(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.k))) {
                                    return 1;
                                }
                            }
                            com.yunke.helper.ui.windows.Windows v3_11 = com.yunke.helper.ui.windows.Windows.a;
                            v3_11.d0(0);
                            v1_0.P0(1000);
                            com.yunke.rpa.uni.UiObject.s0(v2_10, 0, 0, v8_0, 0);
                            void v1_2 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a.y("准备去发评论");
                            v1_2.C(p21, v1_2.p());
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
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        int v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("7", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v1_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_2.getReply())) {
                int v1_5 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
                if (v1_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v1_5 = 0;
                }
                if (v1_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_7 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
        if (!this.t()) {
            String v0_4 = (((long) 60000) * this.o());
            this.u(v0_4);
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

    private final boolean i(int p18, com.yunke.repository.db.table.AppInstanceModel p19)
    {
        if (!this.d()) {
            String v3_3 = com.yunke.rpa.api.By.a;
            v3_3.P0(2000);
            void v0_2 = this.y("正在进入搜索频道，请稍等...");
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
                    StringBuilder v14_1 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
                    boolean v1_14 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
                    if (v1_14) {
                        v4_1 = v1_14;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    }
                    boolean v1_15 = v4_1.getIndustry();
                    String v2_8 = new StringBuilder();
                    v2_8.append("开始查找“");
                    v2_8.append(v1_15);
                    v2_8.append("”相关直播，请稍等...");
                    void v0_3 = v0_2.y(v2_8.toString());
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
                            void v0_1 = v0_3.y("准备查找相关视频");
                            v3_3.P0(5000);
                            boolean v1_3 = v0_1.k(v1_2);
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

    static synthetic boolean j(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = -1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.i(p1, p2);
    }

    private final boolean k(com.yunke.rpa.uni.UiObject p13)
    {
        String v9_0;
        String v0_0 = com.yunke.rpa.api.By.a;
        StringBuilder v2_3 = v0_0.q("HorizontalScrollView").P(2000);
        com.yunke.helper.script.Script v5 = com.yunke.helper.script.Script.a;
        Boolean v6_1 = v5.n();
        if (v2_3 == null) {
            v9_0 = 0;
        } else {
            v9_0 = 1;
        }
        String v10_1 = new StringBuilder();
        v10_1.append("findVideo hsNode!=null ");
        v10_1.append(v9_0);
        v10_1.append(" ");
        com.yunke.util.j.a(v6_1, v10_1.toString());
        if (v2_3 != null) {
            Boolean v6_0 = 0;
            com.yunke.rpa.uni.UiObject.s0(p13, 0, 0, 2, 0);
            String v13_3 = v0_0.q("HorizontalScrollView").P(2000);
            if (v13_3 != null) {
                if (!this.d()) {
                    String v3_1;
                    String v13_4 = v13_3.N(v0_0.R0("直播"));
                    String v1_4 = v5.n();
                    if (v13_4 == null) {
                        v3_1 = 0;
                    } else {
                        v3_1 = 1;
                    }
                    if (v13_4 != null) {
                        String v13_5 = v13_4.u0();
                        if (v13_5 != null) {
                            v6_0 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v13_5, 0, 0, 2, 0));
                        }
                    }
                    String v13_8 = new StringBuilder();
                    v13_8.append("findVideo videoNode!=null ");
                    v13_8.append(v3_1);
                    v13_8.append(" ");
                    v13_8.append(v6_0);
                    com.yunke.util.j.a(v1_4, v13_8.toString());
                    v0_0.P0(5000);
                    if (!this.d()) {
                        String v1_6;
                        String v13_13 = v0_0.q("androidx.viewpager.widget.ViewPager").P(3000);
                        String v0_3 = v5.n();
                        if (v13_13 == null) {
                            v1_6 = 0;
                        } else {
                            v1_6 = 1;
                        }
                        StringBuilder v2_5 = new StringBuilder();
                        v2_5.append("findVideo vpNode ");
                        v2_5.append(v1_6);
                        com.yunke.util.j.a(v0_3, v2_5.toString());
                        if (v13_13 != null) {
                            return 1;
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

    private final boolean l()
    {
        return 0;
    }

    private final void m(String p17)
    {
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.k = "";
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.l = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("9");
        v1_0.setAnalysisSubType("1");
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript$getCommentStr$2());
        return;
    }

    private final boolean n(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
        int v0_2 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String p()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.k;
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
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d;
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

    private final String r()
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
        void v7_2 = this.y("准备获取视频链接");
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

    private final void s()
    {
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.e.clear();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c.clear();
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d.clear();
        return;
    }

    private final boolean t()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.g > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.f)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.f);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.g);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean u(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.t()) {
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

    private final boolean v()
    {
        boolean v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (v0_0.o("6", v1_0.getInteraction())) {
            int v1_2 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
        void v0 = this;
        while (!v0.t()) {
            long v9_0;
            String v1_16 = com.yunke.rpa.api.By.a;
            int v3_26 = 1000;
            v1_16.P0(1000);
            int v5_1 = v1_16.q("androidx.viewpager.widget.ViewPager").P(3000);
            int v6_1 = com.yunke.helper.script.Script.a;
            int v7_0 = v6_1.n();
            if (v5_1 == 0) {
                v9_0 = 0;
            } else {
                v9_0 = 1;
            }
            int v10_1 = new StringBuilder();
            v10_1.append("findVideo vpNode ");
            v10_1.append(v9_0);
            com.yunke.util.j.a(v7_0, v10_1.toString());
            if (v5_1 != 0) {
                String v1_15 = v5_1.I(v1_16.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                int v5_2 = v6_1.n();
                int v7_18 = v1_15.size();
                long v9_12 = new StringBuilder();
                v9_12.append("findVideo rvArray ");
                v9_12.append(v7_18);
                com.yunke.util.j.a(v5_2, v9_12.toString());
                if (!v0.d()) {
                    String v1_18;
                    int v5_4 = v1_15.size();
                    int v7_17 = 0;
                    long v9_10 = 2;
                    if (v5_4 == 1) {
                        v1_18 = ((com.yunke.rpa.uni.UiObject) v1_15.get(0));
                    } else {
                        if (v5_4 == 2) {
                            v1_18 = ((com.yunke.rpa.uni.UiObject) v1_15.get(1));
                        } else {
                            if (v5_4 == 3) {
                                v1_18 = ((com.yunke.rpa.uni.UiObject) v1_15.get(2));
                            } else {
                                v1_18 = 0;
                            }
                        }
                    }
                    if (v1_18 != null) {
                        int v5_5 = v1_18.p();
                        if (v5_5 > 0) {
                            int v6_2 = 0;
                            while (v6_2 < v5_5) {
                                if (!v0.d()) {
                                    if (!v0.t()) {
                                        if (!v0.n(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d.size())) {
                                            int v7_15;
                                            long v9_9;
                                            int v3_24;
                                            int v10_11 = v1_18.o(v6_2);
                                            if (v10_11 != 0) {
                                                if (v10_11.isVisibleToUser()) {
                                                    int v12_0 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                                                    v12_0.setKey("");
                                                    com.yunke.rpa.api.By v13_1 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
                                                    if (v13_1 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                        v13_1 = v7_17;
                                                    }
                                                    v12_0.setBatchId(v13_1.getBatchId());
                                                    v12_0.setPlatform("tiktok");
                                                    v12_0.setType(v9_10);
                                                    v12_0.setStartTime(com.yunke.common.util.DateUtils.a.i());
                                                    com.yunke.rpa.api.By v13_7 = com.yunke.rpa.api.By.a;
                                                    int v15_2 = v10_11.N(v13_7.B("头像"));
                                                    if (v15_2 != 0) {
                                                        int v15_3 = v15_2.F();
                                                        if (v15_3 != 0) {
                                                            v12_0.setPublisher(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a.z(v15_3, kotlin.collections.CollectionsKt.listOf("头像")));
                                                        }
                                                    }
                                                    int v15_8;
                                                    int v3_6 = com.yunke.rpa.uni.BySelector.G(v13_7.n(v10_11.l().left, (v10_11.l().top + ((v10_11.l().bottom - v10_11.l().top) / v9_10)), v10_11.l().right, v10_11.l().bottom).m("com.lynx.tasm.behavior.ui.text.FlattenUIText"), 0, 1, v7_17);
                                                    java.util.List v4_5 = com.yunke.helper.script.Script.a;
                                                    StringBuilder v14_7 = v4_5.n();
                                                    if (v3_6 == 0) {
                                                        v15_8 = v7_17;
                                                    } else {
                                                        v15_8 = Integer.valueOf(v3_6.size());
                                                    }
                                                    int v7_2 = new StringBuilder();
                                                    v7_2.append("textListView====");
                                                    v7_2.append(v15_8);
                                                    com.yunke.util.j.a(v14_7, v7_2.toString());
                                                    if ((v3_6 != 0) && (v3_6.size() > 1)) {
                                                        v12_0.setTitle(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a.z(((com.yunke.rpa.uni.UiObject) v3_6.get(0)).Q0(), kotlin.collections.CollectionsKt.listOf("，按钮")));
                                                    }
                                                    if (!android.text.TextUtils.isEmpty(v12_0.getTitle())) {
                                                        int v3_13 = v12_0.getPublisher();
                                                        int v7_6 = v12_0.getTitle();
                                                        long v9_5 = new StringBuilder();
                                                        v9_5.append(v3_13);
                                                        v9_5.append(v7_6);
                                                        v12_0.setKey(v9_5.toString());
                                                        int v3_15 = v4_5.n();
                                                        int v7_7 = v12_0.getPublisher();
                                                        long v9_6 = v12_0.getTitle();
                                                        StringBuilder v14_9 = new StringBuilder();
                                                        v14_9.append(v7_7);
                                                        v14_9.append("---");
                                                        v14_9.append(v9_6);
                                                        com.yunke.util.j.a(v3_15, v14_9.toString());
                                                        if (!com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d.contains(v12_0.getKey())) {
                                                            com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.d.add(v12_0.getKey());
                                                            com.yunke.rpa.uni.UiObject.s0(v10_11, 0, 0, 2, 0);
                                                            int v3_20 = v12_0.getPublisher();
                                                            int v7_14 = new StringBuilder();
                                                            v7_14.append("进入");
                                                            v7_14.append(v3_20);
                                                            v7_14.append("的视频");
                                                            v0 = v0.y(v7_14.toString());
                                                            if (v0.e(v12_0)) {
                                                                v0 = v0.c(v12_0);
                                                            }
                                                            v9_9 = 1000;
                                                            v13_7.P0(1000);
                                                            v3_24 = 0;
                                                            v7_15 = 2;
                                                            com.yunke.rpa.api.By.h(v13_7, 0, 0, 2, 0);
                                                            v13_7.P0(1000);
                                                            if (v6_2 != (v5_5 - 1)) {
                                                                v6_2++;
                                                                v7_17 = v3_24;
                                                                v3_26 = v9_9;
                                                                v9_10 = v7_15;
                                                            } else {
                                                                if (v0.B(v1_18)) {
                                                                    break;
                                                                }
                                                                com.yunke.util.j.a(v4_5.n(), "closed2");
                                                                return 1;
                                                            }
                                                        }
                                                    } else {
                                                        if (v6_2 == (v5_5 - 1)) {
                                                            if (v0.B(v1_18)) {
                                                                break;
                                                            }
                                                            com.yunke.util.j.a(v4_5.n(), "closed2");
                                                            return 1;
                                                        }
                                                    }
                                                    v3_24 = 0;
                                                    v7_15 = 2;
                                                    v9_9 = 1000;
                                                } else {
                                                    if (v6_2 != (v5_5 - 1)) {
                                                        v3_24 = v7_17;
                                                        v7_15 = v9_10;
                                                        v9_9 = v3_26;
                                                    } else {
                                                        if (v0.B(v1_18)) {
                                                            break;
                                                        }
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                        return 1;
                                                    }
                                                }
                                            } else {
                                                if (v6_2 != (v5_5 - 1)) {
                                                } else {
                                                    if (v0.B(v1_18)) {
                                                        break;
                                                    }
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                    return 1;
                                                }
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
                        } else {
                            return 0;
                        }
                    } else {
                        com.yunke.util.j.a(v6_1.n(), "videoRvNode为null");
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.a(v6_1.n(), "没有找到控件，直接退出");
                return 0;
            }
        }
        return 1;
    }

    private final boolean x()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h;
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
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.i) > 1000) {
            com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.i = v0_0;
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

    public final boolean E(com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskModel");
        if (p4 != null) {
            com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.b = p4.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.h = p2;
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.g = p6;
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.f = System.currentTimeMillis();
        boolean v3_1 = this.G("", p3);
        if (p5 != null) {
            p5.a(com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.c, "", v3_1);
        }
        if (!this.d()) {
            return v3_1;
        } else {
            return 0;
        }
    }
}
