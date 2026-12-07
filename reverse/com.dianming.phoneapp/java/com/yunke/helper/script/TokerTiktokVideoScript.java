package com.yunke.helper.script;
public final class TokerTiktokVideoScript {
    private static float A;
    private static String B;
    private static boolean C;
    private static long D;
    private static int E;
    private static boolean F;
    private static String G;
    private static boolean H;
    private static boolean I;
    private static String J;
    public static final int K;
    public static final com.yunke.helper.script.TokerTiktokVideoScript a;
    private static int b;
    private static int c;
    private static final kotlin.Lazy d;
    private static final java.util.List e;
    private static com.yunke.repository.model.TiktokTaskConfigModel f;
    private static boolean g;
    private static java.util.List h;
    private static long i;
    private static java.util.List j;
    private static java.util.List k;
    private static java.util.List l;
    private static int m;
    private static String n;
    private static boolean o;
    private static boolean p;
    private static long q;
    private static boolean r;
    private static int s;
    private static final java.util.List t;
    private static final java.util.List u;
    private static boolean v;
    private static String w;
    private static int x;
    private static String y;
    private static final kotlin.Lazy z;

    static TokerTiktokVideoScript()
    {
        com.yunke.helper.script.TokerTiktokVideoScript.a = new com.yunke.helper.script.TokerTiktokVideoScript();
        com.yunke.helper.script.TokerTiktokVideoScript.d = kotlin.LazyKt.lazy(com.yunke.helper.script.TokerTiktokVideoScript$i.a);
        com.yunke.helper.script.TokerTiktokVideoScript.e = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.g = 1;
        com.yunke.helper.script.TokerTiktokVideoScript.h = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.j = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.k = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.l = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.n = "";
        com.yunke.helper.script.TokerTiktokVideoScript.t = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.u = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoScript.w = "";
        com.yunke.helper.script.TokerTiktokVideoScript.y = "";
        com.yunke.helper.script.TokerTiktokVideoScript.z = kotlin.LazyKt.lazy(com.yunke.helper.script.TokerTiktokVideoScript$e.a);
        com.yunke.helper.script.TokerTiktokVideoScript.B = "";
        com.yunke.helper.script.TokerTiktokVideoScript.G = "";
        com.yunke.helper.script.TokerTiktokVideoScript.J = "";
        com.yunke.helper.script.TokerTiktokVideoScript.K = 8;
        return;
    }

    private TokerTiktokVideoScript()
    {
        return;
    }

    private final boolean A()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.W(v0_0.getFollowFrequency());
    }

    private final boolean A0(com.yunke.repository.model.TiktokTaskConfigModel p12, String p13, com.yunke.repository.db.table.AppInstanceModel p14)
    {
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_EXTENSION_GUEST");
        com.yunke.helper.script.TokerTiktokVideoScript.f = p12;
        String v12_4 = this.U();
        boolean v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        String v2_0 = 0;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_1 = 0;
        }
        v12_4.setExecuteId(v0_1.getId());
        String v12_1 = com.yunke.helper.script.Script.a;
        boolean v0_8 = v12_1.n();
        int v3_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v3_0 = 0;
        }
        int v3_1 = com.blankj.utilcode.util.k0.v(v3_0);
        String v4_13 = new StringBuilder();
        v4_13.append("开始任务taskConfig=");
        v4_13.append(v3_1);
        com.yunke.util.j.a(v0_8, v4_13.toString());
        boolean v0_9 = v12_1.n();
        int v5_20 = com.blankj.utilcode.util.k0.v(this.U());
        StringBuilder v6_3 = new StringBuilder();
        v6_3.append("   videoMatcheCount= ");
        v6_3.append(com.yunke.helper.script.TokerTiktokVideoScript.b);
        v6_3.append(" commentMatcheCount= ");
        v6_3.append(com.yunke.helper.script.TokerTiktokVideoScript.c);
        v6_3.append(" tokerModel=");
        v6_3.append(v5_20);
        com.yunke.util.j.a(v0_9, v6_3.toString());
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.p()) {
                this.R();
                this.O();
                this.P();
                this.Q();
                com.yunke.helper.script.TokerProtectListManager.a.h(1);
                boolean v0_14 = com.yunke.helper.utils.AppUtils.a;
                int v5_21 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_21, "mContext");
                int v5_22 = v0_14.i(v5_21);
                String v8_2 = new StringBuilder();
                v8_2.append("appVersion:");
                v8_2.append(v5_22);
                com.yunke.util.LogUtils.a.c(v8_2.toString());
                android.app.Application v7_12 = new StringBuilder();
                v7_12.append("已装版本：抖音V");
                v7_12.append(v5_22);
                this.n0(v7_12.toString());
                this.n0("通过检查");
                if (!p14) {
                    v0_14.v();
                    this.n0("启动抖音中，请稍等...");
                }
                boolean v0_16 = com.yunke.rpa.api.By.a;
                v0_16.P0(1000);
                if (!this.p()) {
                    int v5_1 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v5_1.h();
                    if (!this.p()) {
                        if (v5_1.p()) {
                            if (!this.p()) {
                                this.n0("进入首页...");
                                v0_16.P0(5000);
                                if (!this.p()) {
                                    if (!this.T()) {
                                        if (v5_1.p()) {
                                            if (!this.T()) {
                                                return 0;
                                            }
                                        } else {
                                            this.n0("未找到主界面...");
                                            return 0;
                                        }
                                    }
                                    android.app.Application v7_4;
                                    if (!p14) {
                                        v7_4 = -1;
                                    } else {
                                        v7_4 = p14.getIndex();
                                    }
                                    android.app.Application v7_5 = this.w(v7_4, p14);
                                    if (!this.p()) {
                                        if (v7_5 == null) {
                                            if (v5_1.p()) {
                                                int v5_3;
                                                if (!p14) {
                                                    v5_3 = -1;
                                                } else {
                                                    v5_3 = p14.getIndex();
                                                }
                                                v7_5 = this.w(v5_3, p14);
                                            } else {
                                                this.n0("未找到主界面...");
                                                return 0;
                                            }
                                        }
                                        boolean v14_1;
                                        com.yunke.helper.script.TokerTiktokVideoScript.g = 1;
                                        if (v7_5 == null) {
                                            v14_1 = 0;
                                        } else {
                                            int v5_4 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v5_4 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v5_4 = 0;
                                            }
                                            if (v5_4.getCommentAiSwitch() == 1) {
                                                String v4_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v4_0 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v4_0 = 0;
                                                }
                                                com.yunke.helper.script.TokerTiktokVideoScript.E(this, v4_0.getId(), 0, 2, 0);
                                            } else {
                                                int v5_6 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v5_6 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v5_6 = 0;
                                                }
                                                if (v5_6.getDirectMsgAiSwitch() == 1) {
                                                }
                                            }
                                            v14_1 = this.r(p14);
                                        }
                                        String v4_2 = v12_1.n();
                                        int v5_10 = new StringBuilder();
                                        v5_10.append("taskState=");
                                        v5_10.append(v14_1);
                                        com.yunke.util.j.a(v4_2, v5_10.toString());
                                        this.k0();
                                        this.s0(v14_1);
                                        this.r0(v14_1);
                                        if (v14_1) {
                                            String v4_4 = new android.content.Intent();
                                            v4_4.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.ui.tiktok.TokerRecordActivity");
                                            android.app.Application v7_8 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "mContext");
                                            com.yunke.util.ActivityUtil.a.a(v7_8, v4_4);
                                        }
                                        if (!this.p()) {
                                            if ((p13 != null) && (p13.length() != 0)) {
                                                this.m0(p13, v14_1);
                                            }
                                            String v13_1 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v13_1 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v13_1 = 0;
                                            }
                                            String v13_4;
                                            if (v13_1.getFollowMax() >= com.yunke.helper.script.TokerTiktokVideoScript.k.size()) {
                                                v13_4 = com.yunke.helper.script.TokerTiktokVideoScript.k.size();
                                            } else {
                                                String v13_5 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v13_5 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v13_5 = 0;
                                                }
                                                v13_4 = v13_5.getFollowMax();
                                            }
                                            int v5_16 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v5_16 != 0) {
                                                v2_0 = v5_16;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                            }
                                            String v1_2;
                                            if (com.yunke.helper.script.TokerTiktokVideoScript.m < v2_0.getTodayFollowMax()) {
                                                v1_2 = "";
                                            } else {
                                                v1_2 = "今日关注人数已达上限\n";
                                            }
                                            String v4_12;
                                            if (!com.yunke.helper.script.TokerTiktokVideoScript.o) {
                                                v4_12 = "";
                                            } else {
                                                v4_12 = "搜索视频已浏览完\n";
                                            }
                                            StringBuilder v6_1 = new StringBuilder();
                                            v6_1.append(v1_2);
                                            v6_1.append(v4_12);
                                            v6_1.append("本次执行");
                                            v6_1.append(v13_4);
                                            v6_1.append("次，关注");
                                            v6_1.append(com.yunke.helper.script.TokerTiktokVideoScript.m);
                                            v6_1.append("人");
                                            com.yunke.helper.task.data.z0.j(v12_1.n(), v6_1.toString(), 0, "", -1);
                                            return v14_1;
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
                            this.n0("未找到主界面...");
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
            this.n0("未安装抖音...");
            return 0;
        }
    }

    private final boolean B(com.yunke.repository.model.TokerContactsModel p14)
    {
        if (!this.p()) {
            com.yunke.rpa.uni.UiObject v5_4;
            String v2_5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v5_2 = com.yunke.rpa.uni.BySelector.G(v2_5.q("android.widget.TextView").n0("关注").w0(int v1), 0, 1, 0);
            if (v5_2 == null) {
                v5_4 = 0;
            } else {
                com.yunke.helper.script.Script v7_0 = new kotlin.jvm.functions.Function1[2];
                v7_0[0] = com.yunke.helper.script.TokerTiktokVideoScript$f.a;
                v7_0[1] = com.yunke.helper.script.TokerTiktokVideoScript$g.a;
                com.yunke.rpa.uni.UiObject v5_3 = kotlin.collections.CollectionsKt.sortedWith(v5_2, kotlin.comparisons.ComparisonsKt.compareBy(v7_0));
                if (v5_3 == null) {
                } else {
                    v5_4 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(v5_3));
                }
            }
            String v9_0;
            long v4_3 = v2_5.q("android.widget.TextView").n0("回关").r(1).P(1000);
            com.yunke.helper.script.Script v7_4 = com.yunke.helper.script.Script.a;
            String v8_2 = v7_4.n();
            if (v5_4 == null) {
                v9_0 = 0;
            } else {
                v9_0 = 1;
            }
            int v10;
            if (v4_3 == 0) {
                v10 = 0;
            } else {
                v10 = 1;
            }
            StringBuilder v11_1 = new StringBuilder();
            v11_1.append("个人信息页，关注按钮followNode =");
            v11_1.append(v9_0);
            v11_1.append(" follow1Node =");
            v11_1.append(v10);
            com.yunke.util.j.a(v8_2, v11_1.toString());
            if (v5_4 == null) {
                if (v4_3 == 0) {
                    if (com.yunke.rpa.uni.BySelector.Q(v2_5.q("TextView").o0("已关注").r(v1), 0, 1, 0) != null) {
                        this.n0("已关注联系人");
                    } else {
                        com.yunke.util.j.a(v7_4.n(), "个人信息，关注按钮没有识别");
                        return 0;
                    }
                } else {
                    if ((!v4_3.isClickable()) || (!v4_3.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v4_3, 0, 0, 2, 0);
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v4_3, 0, 0, 2, 0);
                    }
                    this.n0("已回关联系人");
                }
            } else {
                if ((!v5_4.isClickable()) || (!v5_4.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v5_4, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v5_4, 0, 0, 2, 0);
                }
                this.n0("关注联系人");
            }
            String v0_2 = v7_4.n();
            String v2_1 = new StringBuilder();
            v2_1.append("followNode click=");
            v2_1.append(1);
            com.yunke.util.j.a(v0_2, v2_1.toString());
            p14.setFollow(1);
            String v0_3 = com.blankj.utilcode.util.p1.M();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getNowString()");
            p14.setFollowTime(v0_3);
            return 1;
        } else {
            return 0;
        }
    }

    static synthetic boolean B0(com.yunke.helper.script.TokerTiktokVideoScript p0, com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.A0(p1, p2, p3);
    }

    private final void D(String p6, int p7)
    {
        kotlin.jvm.internal.Ref$IntRef v0_2 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.TokerTiktokVideoScript$getAi$1 v1_0 = com.yunke.helper.script.TokerTiktokVideoScript.t;
        int v2_7 = v1_0.size();
        int v3_2 = new StringBuilder();
        v3_2.append("getAiReply count");
        v3_2.append(p7);
        v3_2.append(" aiTextList=");
        v3_2.append(v2_7);
        v3_2.append(" ");
        com.yunke.util.j.a(v0_2, v3_2.toString());
        kotlin.jvm.internal.Ref$IntRef v0_3 = new kotlin.jvm.internal.Ref$IntRef();
        v0_3.element = p7;
        if (p7 > 1) {
            Thread.sleep(5000);
        }
        if ((v0_3.element <= 25) && ((!this.p()) && ((p7 < 40) && (v1_0.size() == 0)))) {
            com.yunke.common.net.d.witchNewWxz().q0(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("executeId", p6))).enqueue(new com.yunke.helper.script.TokerTiktokVideoScript$getAi$1(v0_3, p6));
        }
        return;
    }

    static synthetic void E(com.yunke.helper.script.TokerTiktokVideoScript p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.D(p1, p2);
        return;
    }

    private final void E0(com.yunke.repository.db.table.TokerTiktokAvatarModel p5)
    {
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5.getTiktokId()))) {
            java.util.List v0_5 = com.yunke.helper.script.TokerTiktokVideoScript.l.iterator();
            while (v0_5.hasNext()) {
                com.yunke.repository.db.table.TokerTiktokAvatarModel v1_1 = v0_5.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_1).getTiktokId(), p5.getTiktokId())) {
                }
                com.yunke.repository.db.table.TokerTiktokAvatarModel v1_2 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_1);
                if (v1_2 != null) {
                    com.yunke.helper.script.TokerTiktokVideoScript.l.remove(v1_2);
                }
                com.yunke.helper.script.TokerTiktokVideoScript.l.add(p5);
            }
            v1_1 = 0;
        }
        return;
    }

    private final void F(String p17, String p18)
    {
        com.yunke.helper.script.TokerTiktokVideoScript.G = "";
        com.yunke.helper.script.TokerTiktokVideoScript.H = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.TokerTiktokVideoScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("5");
        String v2_1 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_1 = 0;
        }
        v1_0.setExecuteId(v2_1.getId());
        v1_0.setContent(p18);
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.TokerTiktokVideoScript$getCommentStr$2());
        return;
    }

    private final kotlin.text.Regex G()
    {
        return ((kotlin.text.Regex) com.yunke.helper.script.TokerTiktokVideoScript.z.getValue());
    }

    private final boolean H(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        com.yunke.repository.model.TiktokTaskConfigModel v2 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_3 = 0;
        }
        String v1_0 = v1_3.getTodayFollowMax();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("最多拓客数量");
        v4_1.append(v1_0);
        v4_1.append("---当前数量");
        v4_1.append(p7);
        com.yunke.util.j.a(v0_1, v4_1.toString());
        com.yunke.helper.script.TokerTiktokVideoScript.m = p7;
        int v0_2 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v0_2 != 0) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
        }
        if (p7 < v2.getTodayFollowMax()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final int I()
    {
        int v1_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getExecuteFrequencyMin();
        com.yunke.repository.model.TiktokTaskConfigModel v4 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
        }
        return kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getExecuteFrequencyMax() + 1));
    }

    private final String L(String p9, String p10, boolean p11)
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.helper.script.Script.a;
        long v1_14 = v0_0.n();
        long v2_5 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        com.yunke.repository.model.TiktokTaskConfigModel v3 = 0;
        if (v2_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_5 = 0;
        }
        long v2_0 = v2_5.getDirectMsgSwitch();
        String v5_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v5_0 = 0;
        }
        String v5_3 = v5_0.getCommentSwitch();
        int v6_1 = new StringBuilder();
        v6_1.append("getReplyContent directMsgSwitch=");
        v6_1.append(v2_0);
        v6_1.append("  commentSwitch=");
        v6_1.append(v5_3);
        v6_1.append(" ");
        com.yunke.util.j.a(v1_14, v6_1.toString());
        long v1_15 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v1_15 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_15 = 0;
        }
        if (v1_15.getDirectMsgAiSwitch() == 1) {
            long v1_19 = com.yunke.helper.script.TokerTiktokVideoScript.u;
            if (v1_19.size() > 0) {
                String v5_5 = com.yunke.helper.script.TokerTiktokVideoScript.t;
                if (v5_5.size() == 0) {
                    v5_5.addAll(v1_19);
                }
            }
        } else {
            long v1_17 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v1_17 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_17 = 0;
            }
            if (v1_17.getCommentAiSwitch() == 1) {
            }
        }
        long v1_20 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v1_20 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_20 = 0;
        }
        String v9_1;
        if (v1_20.getDirectMsgSwitch() != 1) {
            long v1_27 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v1_27 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_27 = 0;
            }
            if (v1_27.getCommentSwitch() == 1) {
                long v1_29 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v1_29 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_29 = 0;
                }
                if (v1_29.getCommentAiSwitch() == 0) {
                    long v1_31 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                    if (v1_31 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v1_31 = 0;
                    }
                    if (v1_31.getComments().size() > 0) {
                        String v9_6 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                        if (v9_6 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v9_6 = 0;
                        }
                        String v9_7 = v9_6.getComments();
                        String v11_4 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                        if (v11_4 != null) {
                            v3 = v11_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        }
                        v9_1 = ((String) v9_7.get(kotlin.random.Random.Default.nextInt(0, v3.getComments().size())));
                        com.yunke.util.j.a(v0_0.n(), "getReplyContent0000");
                        String v10_19 = com.yunke.helper.script.Script.a.n();
                        String v11_11 = new StringBuilder();
                        v11_11.append("getReplyContent text=");
                        v11_11.append(v9_1);
                        com.yunke.util.j.a(v10_19, v11_11.toString());
                        return v9_1;
                    }
                }
            }
            long v1_1 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_1 = 0;
            }
            if (v1_1.getDirectMsgAiSwitch() == 1) {
                long v1_5 = com.yunke.helper.script.TokerTiktokVideoScript.t;
                if (v1_5.size() > 0) {
                    com.yunke.util.j.a(v0_0.n(), "getReplyContent1111");
                    v9_1 = ((String) v1_5.get(0));
                    v1_5.remove(0);
                    v10_19 = com.yunke.helper.script.Script.a.n();
                    v11_11 = new StringBuilder();
                    v11_11.append("getReplyContent text=");
                    v11_11.append(v9_1);
                    com.yunke.util.j.a(v10_19, v11_11.toString());
                    return v9_1;
                }
            } else {
                long v1_3 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v1_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_3 = 0;
                }
                if (v1_3.getCommentAiSwitch() == 1) {
                }
            }
            long v1_6 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v1_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_6 = 0;
            }
            if (v1_6.getDirectMsgSwitch() != 1) {
                long v1_8 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v1_8 != 0) {
                    v3 = v1_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                if (v3.getCommentSwitch() != 1) {
                    v9_1 = "";
                    v10_19 = com.yunke.helper.script.Script.a.n();
                    v11_11 = new StringBuilder();
                    v11_11.append("getReplyContent text=");
                    v11_11.append(v9_1);
                    com.yunke.util.j.a(v10_19, v11_11.toString());
                    return v9_1;
                }
            }
            if (p11 != null) {
                this.F(p10, p9);
                com.yunke.rpa.api.By.a.P0(5000);
            }
            if (!com.yunke.helper.script.TokerTiktokVideoScript.H) {
                v9_1 = "";
            } else {
                v9_1 = com.yunke.helper.script.TokerTiktokVideoScript.G;
            }
            com.yunke.util.j.a(v0_0.n(), "getReplyContent22222");
            if ((android.text.TextUtils.isEmpty(v9_1)) && (p11 == null)) {
                String v10_3 = System.currentTimeMillis();
                com.yunke.util.j.a(v0_0.n(), "getReplyContent 开始等待异步请求结果，最多等待30秒");
                while ((System.currentTimeMillis() - v10_3) < 30000) {
                    if (!this.p()) {
                        if (!com.yunke.helper.script.TokerTiktokVideoScript.H) {
                            com.yunke.rpa.api.By.a.P0(500);
                        } else {
                            v9_1 = com.yunke.helper.script.TokerTiktokVideoScript.G;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待获取到内容成功");
                            break;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待过程中被中断");
                        break;
                    }
                }
                if (android.text.TextUtils.isEmpty(v9_1)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待30秒后仍未获取到内容");
                }
            }
        } else {
            long v1_22 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v1_22 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_22 = 0;
            }
            if (v1_22.getDirectMsgAiSwitch() != 0) {
            } else {
                long v1_24 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v1_24 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_24 = 0;
                }
                if (v1_24.getDirectMsgs().size() <= 0) {
                } else {
                    String v9_9 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                    if (v9_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v9_9 = 0;
                    }
                    String v9_10 = v9_9.getDirectMsgs();
                    String v11_7 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                    if (v11_7 != null) {
                        v3 = v11_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    }
                    v9_1 = ((String) v9_10.get(kotlin.random.Random.Default.nextInt(0, v3.getDirectMsgs().size())));
                    com.yunke.util.j.a(v0_0.n(), "getReplyContent0000");
                }
            }
        }
        v10_19 = com.yunke.helper.script.Script.a.n();
        v11_11 = new StringBuilder();
        v11_11.append("getReplyContent text=");
        v11_11.append(v9_1);
        com.yunke.util.j.a(v10_19, v11_11.toString());
        return v9_1;
    }

    private final java.util.List M()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.h;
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

    private final String N()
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
        void v7_2 = this.n0("准备获取视频链接");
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
        if (!v7_2.p()) {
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

    private final void O()
    {
        com.yunke.helper.script.TokerTiktokVideoScript.j.clear();
        String v0_3 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_3 = 0;
        }
        if (v0_3.getFilterExecutedSwitch() != 0) {
            String v0_2 = com.yunke.common.utils.b0.h("KEY_TIKTOK_LOOK_PERSON_HISTORY", "");
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                String v0_5 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_2, new com.yunke.helper.script.TokerTiktokVideoScript$getShowLookPersonList$historyList$1().getType()));
                if ((v0_5 != null) && (!v0_5.isEmpty())) {
                    if (v0_5.size() >= 1000) {
                        String v2_6 = (v0_5.size() / 2);
                        String v0_7 = v0_5.subList(v2_6, v0_5.size());
                        com.yunke.helper.script.TokerTiktokVideoScript.j.addAll(v0_7);
                        com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_HISTORY", com.blankj.utilcode.util.k0.v(v0_7));
                        String v1_2 = com.yunke.helper.script.Script.a.n();
                        String v0_8 = v0_7.size();
                        StringBuilder v3_8 = new StringBuilder();
                        v3_8.append("人员信息超过1000条，删除前");
                        v3_8.append(v2_6);
                        v3_8.append("条，保留");
                        v3_8.append(v0_8);
                        v3_8.append("条");
                        com.yunke.util.j.a(v1_2, v3_8.toString());
                    } else {
                        com.yunke.helper.script.TokerTiktokVideoScript.j.addAll(v0_5);
                        String v0_12 = com.yunke.helper.script.Script.a.n();
                        String v1_5 = com.yunke.helper.script.TokerTiktokVideoScript.j.size();
                        String v2_9 = new StringBuilder();
                        v2_9.append("取出保存的人员信息");
                        v2_9.append(v1_5);
                        com.yunke.util.j.a(v0_12, v2_9.toString());
                        return;
                    }
                }
                return;
            }
        }
        return;
    }

    private final void P()
    {
        String v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.e;
        v0_0.clear();
        String v1_4 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_4 = 0;
        }
        if (v1_4.getFilterExecutedSwitch() != 0) {
            StringBuilder v2_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
            String v1_3 = com.yunke.repository.db.AppDB.Companion.get(v2_0).getTiktokSendPrivateHistoryDao().getAllLookHistory();
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                StringBuilder v2_3 = new java.util.ArrayList();
                String v1_5 = v1_3.iterator();
                while (v1_5.hasNext()) {
                    v2_3.add(((com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel) v1_5.next()).getKey());
                }
                v0_0.addAll(v2_3);
                String v0_2 = com.yunke.helper.script.Script.a.n();
                String v1_7 = com.yunke.helper.script.TokerTiktokVideoScript.e.size();
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("取出保存发送过私信的人");
                v2_5.append(v1_7);
                com.yunke.util.j.a(v0_2, v2_5.toString());
            }
        }
        return;
    }

    private final void Q()
    {
        com.yunke.helper.script.TokerTiktokVideoScript.l.clear();
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v0_1 = com.yunke.repository.db.AppDB.Companion;
        android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
        android.app.Application v1_0 = v0_1.get(v1_2).getAppAvatarDao().queryAvatarPathByTiktokId();
        if ((v1_0 != null) && (!v1_0.isEmpty())) {
            if (v1_0.size() >= 500) {
                android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                v0_1.get(v1_1).getAppAvatarDao().delAll();
            } else {
                com.yunke.helper.script.TokerTiktokVideoScript.l.addAll(v1_0);
                return;
            }
        }
        return;
    }

    private final void R()
    {
        com.yunke.helper.script.TokerTiktokVideoScript.h.clear();
        com.yunke.helper.script.TokerTiktokVideoScript.k.clear();
        String v0_7 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_7 = 0;
        }
        if (v0_7.getFilterExecutedSwitch() != 0) {
            String v0_2 = com.yunke.repository.db.AppDB.Companion;
            String v1_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
            String v1_3 = v0_2.get(v1_0).getTiktokLocalityLookHistoryDao().getAllLookHistory();
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                if (v1_3.size() >= 500) {
                    String v1_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
                    v0_2.get(v1_4).getTiktokLocalityLookHistoryDao().delAll();
                } else {
                    StringBuilder v2_2 = new java.util.ArrayList();
                    String v1_5 = v1_3.iterator();
                    while (v1_5.hasNext()) {
                        v2_2.add(((com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel) v1_5.next()).getKey());
                    }
                    com.yunke.helper.script.TokerTiktokVideoScript.h.addAll(v2_2);
                    String v0_9 = com.yunke.helper.script.Script.a.n();
                    String v1_7 = com.yunke.helper.script.TokerTiktokVideoScript.h.size();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("取出保存的视频信息");
                    v2_4.append(v1_7);
                    com.yunke.util.j.a(v0_9, v2_4.toString());
                    return;
                }
            }
        }
        return;
    }

    private final com.yunke.repository.db.table.TokerTiktokAvatarModel S(String p5)
    {
        Object v1 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && (!com.yunke.helper.script.TokerTiktokVideoScript.l.isEmpty())) {
            java.util.Iterator v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.l.iterator();
            while (v0_1.hasNext()) {
                Object v2_1 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v2_1).getTiktokId(), p5)) {
                    v1 = v2_1;
                    break;
                }
            }
            v1 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1);
        }
        return v1;
    }

    private final boolean T()
    {
        okhttp3.MediaType$Companion v12_1;
        void v0_0 = this;
        com.yunke.rpa.api.By v1_1 = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        java.util.Date v2_0 = com.yunke.rpa.api.By.a;
        String v3_6 = com.yunke.rpa.uni.BySelector.Q(v2_0.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme"), 0, 1, 0);
        String v9_8 = com.yunke.helper.script.Script.a;
        StringBuilder v10_4 = v9_8.n();
        String v11_5 = 0;
        if (v3_6 == null) {
            v12_1 = 0;
        } else {
            v12_1 = 1;
        }
        String v3_8;
        if (v3_6 == null) {
            v3_8 = 0;
        } else {
            String v3_7 = v3_6.u0();
            if (v3_7 == null) {
            } else {
                v3_8 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v3_7, 0, 0, 2, 0));
            }
        }
        android.app.Application v6_13;
        okhttp3.MultipartBody$Part$Companion v14_9 = new StringBuilder();
        v14_9.append("mineNode!=null ");
        v14_9.append(v12_1);
        v14_9.append(" click=");
        v14_9.append(v3_8);
        com.yunke.util.j.a(v10_4, v14_9.toString());
        v2_0.P0(2500);
        this.V();
        StringBuilder v10_30 = v2_0.q("ImageView").w("用户头像").P(3000);
        java.util.Date v5_18 = v9_8.n();
        if (v10_30 == null) {
            v6_13 = 0;
        } else {
            v6_13 = 1;
        }
        String v13_35;
        if (v10_30 == null) {
            v13_35 = 0;
        } else {
            v13_35 = v10_30.l();
        }
        String v3_0;
        String v7_56 = new StringBuilder();
        v7_56.append("userAvatarNode!=null ");
        v7_56.append(v6_13);
        v7_56.append(" bounds=");
        v7_56.append(v13_35);
        com.yunke.util.j.a(v5_18, v7_56.toString());
        if (v10_30 != null) {
            v3_0 = 1;
        } else {
            java.util.Date v5_0;
            v10_30 = v2_0.q("ImageView").v("添加头像").P(3000);
            String v3_26 = v9_8.n();
            if (v10_30 == null) {
                v5_0 = 0;
            } else {
                v5_0 = 1;
            }
            String v7_0;
            if (v10_30 == null) {
                v7_0 = 0;
            } else {
                v7_0 = v10_30.l();
            }
            String v13_1 = new StringBuilder();
            v13_1.append("userAvatarNode!=null ");
            v13_1.append(v5_0);
            v13_1.append(" bounds=");
            v13_1.append(v7_0);
            v13_1.append(" 添加头像");
            com.yunke.util.j.a(v3_26, v13_1.toString());
            v3_0 = 0;
        }
        if (v10_30 != null) {
            Boolean v8_4;
            java.util.Date v5_7 = com.yunke.rpa.uni.BySelector.G(v2_0.n(v10_30.l().right, v10_30.l().top, com.blankj.utilcode.util.g1.d(), v10_30.l().bottom).m("TextView"), 0, 1, 0);
            String v7_3 = v9_8.n();
            if (v5_7 == null) {
                v8_4 = 0;
            } else {
                v8_4 = 1;
            }
            String v9_1;
            if (v5_7 == null) {
                v9_1 = 0;
            } else {
                v9_1 = Integer.valueOf(v5_7.size());
            }
            String v13_3 = new StringBuilder();
            v13_3.append("tvArray!=null ");
            v13_3.append(v8_4);
            v13_3.append(" size=");
            v13_3.append(v9_1);
            com.yunke.util.j.a(v7_3, v13_3.toString());
            if ((v5_7 != null) && (!v5_7.isEmpty())) {
                java.util.Date v2_5;
                java.util.Date v2_4 = v2_0.q("TextView").r0("抖音号：").w0(1).P(2000);
                String v13_4 = "";
                if (v2_4 == null) {
                    v2_5 = "";
                } else {
                    java.util.Date v2_6 = v2_4.Q0();
                    if ((v2_6.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v2_6, "抖音号", 0, 2, 0))) {
                        v2_5 = "";
                    } else {
                        java.util.Date v2_7 = v2_6.substring(4);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "this as java.lang.String).substring(startIndex)");
                        v2_5 = kotlin.text.StringsKt.trim(v2_7).toString();
                    }
                }
                okhttp3.MultipartBody$Part$Companion v14_3 = v5_7.size();
                String v15_1 = 0;
                String v21_0 = "";
                while (v15_1 < v14_3) {
                    if (!this.p()) {
                        String v11_21 = com.yunke.helper.script.Script.a.n();
                        com.yunke.repository.db.table.TokerTiktokAvatarModel v24_1 = v3_0;
                        String v3_17 = ((com.yunke.rpa.uni.UiObject) v5_7.get(v15_1)).Q0();
                        com.yunke.rpa.uni.UiObject v22_5 = v10_30;
                        StringBuilder v10_39 = new StringBuilder();
                        com.yunke.rpa.uni.UiObject v25_1 = v13_4;
                        v10_39.append("tvArray[");
                        v10_39.append(v15_1);
                        v10_39.append("] ");
                        v10_39.append(v3_17);
                        v10_39.append(" ");
                        com.yunke.util.j.a(v11_21, v10_39.toString());
                        if (v15_1 == null) {
                            v21_0 = ((com.yunke.rpa.uni.UiObject) v5_7.get(v15_1)).Q0();
                        } else {
                            if ((v15_1 == 1) && (android.text.TextUtils.isEmpty(v2_5))) {
                                java.util.Date v2_56 = ((com.yunke.rpa.uni.UiObject) v5_7.get(v15_1)).Q0();
                                if ((v2_56.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v2_56, "抖音号", 0, 2, 0))) {
                                    v2_5 = v25_1;
                                } else {
                                    java.util.Date v2_57 = v2_56.substring(4);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_57, "this as java.lang.String).substring(startIndex)");
                                    v2_5 = kotlin.text.StringsKt.trim(v2_57).toString();
                                }
                            }
                        }
                        v15_1++;
                        v10_30 = v22_5;
                        v3_0 = v24_1;
                        v13_4 = v25_1;
                        v11_5 = 0;
                    } else {
                        return v11_5;
                    }
                }
                String v9_7;
                com.yunke.repository.db.table.TokerTiktokAvatarModel v24_0 = v3_0;
                com.yunke.rpa.uni.UiObject v22_0 = v10_30;
                com.yunke.rpa.uni.UiObject v25_0 = v13_4;
                v1_1.setNickName(v21_0);
                v1_1.setThirdUserId(v2_5);
                String v3_4 = this.S(v2_5);
                java.util.Date v5_8 = com.yunke.rpa.api.By.a;
                String v7_11 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("TextView").n0("获赞"), 0, 1, 0);
                String v13_8 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("TextView").n0("朋友"), 0, 1, 0);
                com.yunke.entity.YunkeDataEntity v20_1 = v7_11;
                String v21_1 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("TextView").n0("关注"), 0, 1, 0);
                String v7_17 = com.yunke.rpa.uni.BySelector.Q(v5_8.q("TextView").n0("粉丝"), 0, 1, 0);
                if (v20_1 == null) {
                    v9_7 = 0;
                } else {
                    String v9_6 = v20_1.u0();
                    if (v9_6 == null) {
                    } else {
                        v9_7 = v9_6.I(v5_8.q("TextView"));
                    }
                }
                StringBuilder v10_3;
                if (v13_8 == null) {
                    v10_3 = 0;
                } else {
                    StringBuilder v10_2 = v13_8.u0();
                    if (v10_2 == null) {
                    } else {
                        v10_3 = v10_2.I(v5_8.q("TextView"));
                    }
                }
                String v11_4;
                if (v21_1 == null) {
                    v11_4 = 0;
                } else {
                    String v11_3 = v21_1.u0();
                    if (v11_3 == null) {
                    } else {
                        v11_4 = v11_3.I(v5_8.q("TextView"));
                    }
                }
                String v7_20;
                if (v7_17 == null) {
                    v7_20 = 0;
                } else {
                    String v7_19 = v7_17.u0();
                    if (v7_19 == null) {
                    } else {
                        v7_20 = v7_19.I(v5_8.q("TextView"));
                    }
                }
                String v13_11;
                String v15_5;
                if (v9_7 == null) {
                    v13_11 = 0;
                    v15_5 = 2;
                } else {
                    v15_5 = 2;
                    if (v9_7.size() != 2) {
                        v13_11 = 0;
                    } else {
                        v13_11 = 0;
                        v1_1.setLike(String.valueOf(((com.yunke.rpa.uni.UiObject) v9_7.get(0)).getText()));
                    }
                }
                if ((v10_3 != null) && (v10_3.size() == v15_5)) {
                    v1_1.setFriends(String.valueOf(((com.yunke.rpa.uni.UiObject) v10_3.get(v13_11)).getText()));
                }
                if ((v11_4 != null) && (v11_4.size() == v15_5)) {
                    v1_1.setFollowing(String.valueOf(((com.yunke.rpa.uni.UiObject) v11_4.get(v13_11)).getText()));
                }
                if ((v7_20 != null) && (v7_20.size() == v15_5)) {
                    v1_1.setFollower(String.valueOf(((com.yunke.rpa.uni.UiObject) v7_20.get(v13_11)).getText()));
                }
                java.util.Date v5_10;
                String v7_26 = com.yunke.helper.script.Script.a.n();
                String v9_24 = v1_1.getLike();
                StringBuilder v10_5 = v1_1.getFriends();
                String v11_6 = v1_1.getFollowing();
                String v13_13 = v1_1.getFollower();
                okhttp3.MultipartBody$Part$Companion v14_6 = new StringBuilder();
                v14_6.append("个人信息标签  ");
                v14_6.append(v9_24);
                v14_6.append("---");
                v14_6.append(v10_5);
                v14_6.append("--- ");
                v14_6.append(v11_6);
                v14_6.append("---");
                v14_6.append(v13_13);
                com.yunke.util.j.a(v7_26, v14_6.toString());
                String v7_30 = v5_8.q("LinearLayout").V("com.ss.android.ugc.aweme:id/qno").P(3000);
                if (v7_30 == null) {
                    v5_10 = 0;
                } else {
                    v5_10 = v7_30.I(v5_8.q("TextView"));
                }
                if ((v5_10 != null) && (v5_10.size() > 0)) {
                    String v7_32 = v5_10.size();
                    String v11_7 = v25_0;
                    StringBuilder v10_10 = 0;
                    while (v10_10 < v7_32) {
                        okhttp3.MediaType$Companion v19_1;
                        String v18_1;
                        com.yunke.entity.YunkeDataEntity v20_3;
                        String v13_41 = String.valueOf(((com.yunke.rpa.uni.UiObject) v5_10.get(v10_10)).getText());
                        if (v10_10 != null) {
                            v18_1 = v5_10;
                            v19_1 = v7_32;
                            v20_3 = v10_10;
                            if (!kotlin.text.StringsKt.contains$default(v13_41, "添加", 0, 2, 0)) {
                                if (!android.text.TextUtils.isEmpty(v11_7)) {
                                    java.util.Date v5_25 = new StringBuilder();
                                    v5_25.append(v11_7);
                                    v5_25.append(",");
                                    v5_25.append(v13_41);
                                    v11_7 = v5_25.toString();
                                } else {
                                    v11_7 = v13_41;
                                }
                            }
                        } else {
                            v18_1 = v5_10;
                            v19_1 = v7_32;
                            v20_3 = v10_10;
                            if (kotlin.text.StringsKt.contains$default(v13_41, "添加", 0, 2, 0)) {
                                v13_41 = v25_0;
                            }
                            v1_1.setSign(v13_41);
                        }
                        v10_10 = (v20_3 + 1);
                        v5_10 = v18_1;
                        v7_32 = v19_1;
                    }
                    String v11_8;
                    v1_1.setLabels(v11_7);
                    java.util.Date v5_13 = com.yunke.helper.script.Script.a.n();
                    String v7_33 = v1_1.getLabels();
                    StringBuilder v10_11 = v1_1.getSign();
                    if (v3_4 == null) {
                        v11_8 = 0;
                    } else {
                        v11_8 = 1;
                    }
                    String v13_16 = new StringBuilder();
                    v13_16.append("个人信息标签  ");
                    v13_16.append(v7_33);
                    v13_16.append("---");
                    v13_16.append(v10_11);
                    v13_16.append("---");
                    v13_16.append(v11_8);
                    com.yunke.util.j.a(v5_13, v13_16.toString());
                }
                if (!this.p()) {
                    if ((v3_4 != null) || (v24_0 == null)) {
                        com.yunke.entity.YunkeDataEntity v20_2 = "TextView";
                        okhttp3.MediaType$Companion v19_0 = " click=";
                        if (v3_4 != null) {
                            if (v3_4.getUrl().length() != 0) {
                                v1_1.setAvatar(v3_4.getUrl());
                            } else {
                                java.util.Date v2_14 = new java.io.File(v3_4.getImgPath());
                                java.util.Date v2_18 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v2_14.getName(), okhttp3.RequestBody.Companion.create(v2_14, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                android.app.Application v6_8 = com.yunke.helper.script.Script.a.n();
                                String v7_39 = com.blankj.utilcode.util.k0.v(v2_18.body());
                                String v9_29 = new StringBuilder();
                                v9_29.append("uploadAvatar ");
                                v9_29.append(v7_39);
                                v9_29.append(" ");
                                com.yunke.util.j.a(v6_8, v9_29.toString());
                                if (v2_18.body() != null) {
                                    Boolean v8_9;
                                    java.util.Date v2_20 = ((com.yunke.entity.YunkeDataEntity) v2_18.body());
                                    if (v2_20 == null) {
                                        v8_9 = 0;
                                    } else {
                                        java.util.Date v2_22 = ((com.yunke.common.net.entity.FileEntity) v2_20.getData());
                                        if (v2_22 == null) {
                                        } else {
                                            v8_9 = v2_22.getFilePath();
                                        }
                                    }
                                    String v13_19;
                                    if (v8_9 != null) {
                                        v13_19 = v8_9;
                                    } else {
                                        v13_19 = v25_0;
                                    }
                                    if (v13_19.length() > 0) {
                                        v1_1.setAvatar(v13_19);
                                        android.app.Application v6_10 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_10, "mContext");
                                        java.util.Date v2_26 = com.yunke.repository.db.AppDB.Companion.get(v6_10).getAppAvatarDao();
                                        v3_4.setUrl(v13_19);
                                        v3_4.setUploadTime(new java.util.Date());
                                        v2_26.updateAvatar(v3_4);
                                        v3_4.setUrl(v13_19);
                                        v3_4.setUploadTime(new java.util.Date());
                                        v0_0 = this.E0(v3_4);
                                    }
                                }
                            }
                        }
                    } else {
                        String v3_11 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                        v3_11.setTiktokId(v2_5);
                        v3_11.setCreateTime(new java.util.Date());
                        void v0_1 = this.x0(0);
                        String v7_44 = com.yunke.rpa.api.By.a;
                        v7_44.P0(1500);
                        String v9_33 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_33, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                        com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v9_33);
                        v7_44.P0(1500);
                        StringBuilder v10_21 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v9_33);
                        if (v10_21 == null) {
                            v7_44.P0(3500);
                            v10_21 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v9_33);
                        }
                        String v7_47 = com.yunke.helper.script.Script.a;
                        String v9_34 = v7_47.n();
                        String v11_12 = new StringBuilder();
                        v11_12.append("image!=null ");
                        v11_12.append(0);
                        v11_12.append(" ");
                        com.yunke.util.j.a(v9_34, v11_12.toString());
                        v0_0 = v0_1.x0(1);
                        if ((v10_21 == null) || (v3_11.getTiktokId().length() <= 0)) {
                            v20_2 = "TextView";
                            v19_0 = " click=";
                            v0_0 = v0_0.x0(1);
                        } else {
                            String v9_44;
                            String v9_38 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                            String v13_23 = new StringBuilder();
                            v13_23.append(v9_38);
                            v13_23.append(java.io.File.separator);
                            v13_23.append("tiktok");
                            String v9_40 = v13_23.toString();
                            String v11_17 = v7_47.n();
                            String v13_24 = com.blankj.utilcode.util.h0.l(v9_40);
                            okhttp3.MultipartBody$Part$Companion v14_12 = new StringBuilder();
                            v14_12.append("ScreenCaptureManager ");
                            v14_12.append(v9_40);
                            v14_12.append("xxxx=");
                            v14_12.append(v13_24);
                            v14_12.append(" rootBitmap!=null ");
                            v14_12.append(1);
                            com.yunke.util.j.a(v11_17, v14_12.toString());
                            String v13_29 = new StringBuilder();
                            v13_29.append(v2_5);
                            v13_29.append(".webp");
                            String v11_19 = new java.io.File(v9_40, v13_29.toString());
                            java.util.Date v2_34 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v10_21, v22_0.l().left, v22_0.l().top, v22_0.l().width(), v22_0.l().height()));
                            if (android.os.Build$VERSION.SDK_INT < 30) {
                                v9_44 = android.graphics.Bitmap$CompressFormat.WEBP;
                            } else {
                                v9_44 = com.yunke.helper.script.i.a();
                            }
                            java.util.Date v2_35 = com.blankj.utilcode.util.l0.u0(v2_34, v11_19, v9_44);
                            String v9_45 = v7_47.n();
                            StringBuilder v10_28 = new StringBuilder();
                            v10_28.append("ScreenCaptureManager saveAvatar ");
                            v10_28.append(v2_35);
                            com.yunke.util.j.a(v9_45, v10_28.toString());
                            if (v2_35 == null) {
                                v20_2 = "TextView";
                                v19_0 = " click=";
                            } else {
                                android.app.Application v6_22;
                                java.util.Date v2_36 = v11_19.getAbsolutePath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_36, "avatarFile.absolutePath");
                                v3_11.setImgPath(v2_36);
                                java.util.Date v2_37 = com.yunke.repository.db.AppDB.Companion;
                                String v9_47 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_47, "mContext");
                                v2_37.get(v9_47).getAppAvatarDao().insertAvatar(v3_11);
                                v0_0 = v0_0.j(v3_11);
                                String v18_0 = v7_47;
                                v19_0 = " click=";
                                v20_2 = "TextView";
                                android.app.Application v6_17 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v11_19.getName(), okhttp3.RequestBody.Companion.create(v11_19, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                String v7_51 = v18_0.n();
                                String v9_54 = com.blankj.utilcode.util.k0.v(v6_17.body());
                                StringBuilder v10_35 = new StringBuilder();
                                v10_35.append("uploadAvatar ");
                                v10_35.append(v9_54);
                                v10_35.append(" ");
                                com.yunke.util.j.a(v7_51, v10_35.toString());
                                android.app.Application v6_19 = ((com.yunke.entity.YunkeDataEntity) v6_17.body());
                                if (v6_19 == null) {
                                    v6_22 = 0;
                                } else {
                                    android.app.Application v6_21 = ((com.yunke.common.net.entity.FileEntity) v6_19.getData());
                                    if (v6_21 == null) {
                                    } else {
                                        v6_22 = v6_21.getFilePath();
                                    }
                                }
                                String v13_36;
                                if (v6_22 != null) {
                                    v13_36 = v6_22;
                                } else {
                                    v13_36 = v25_0;
                                }
                                android.app.Application v6_23 = v18_0.n();
                                String v7_53 = new StringBuilder();
                                v7_53.append("uploadAvatar fileUrl ");
                                v7_53.append(v13_36);
                                v7_53.append(" ");
                                com.yunke.util.j.a(v6_23, v7_53.toString());
                                if (v13_36.length() > 0) {
                                    v1_1.setAvatar(v13_36);
                                    android.app.Application v6_25 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_25, "mContext");
                                    java.util.Date v2_39 = v2_37.get(v6_25).getAppAvatarDao();
                                    v3_11.setUrl(v13_36);
                                    v3_11.setUploadTime(new java.util.Date());
                                    v2_39.updateAvatar(v3_11);
                                    v3_11.setUrl(v13_36);
                                    v3_11.setUploadTime(new java.util.Date());
                                    v0_0 = v0_0.E0(v3_11);
                                }
                            }
                        }
                    }
                    String v7_58;
                    v0_0.U().setExecuteUser(v1_1);
                    com.yunke.rpa.api.By v1_2 = com.yunke.rpa.api.By.a;
                    Boolean v8_10 = 0;
                    java.util.Date v2_47 = com.yunke.rpa.uni.BySelector.Q(v1_2.R0("首页").d0("com.ss.android.ugc.aweme").m(v20_2), 0, 1, 0);
                    String v3_16 = com.yunke.helper.script.Script.a.n();
                    if (v2_47 == null) {
                        v7_58 = 0;
                    } else {
                        v7_58 = 1;
                    }
                    if (v2_47 != null) {
                        java.util.Date v2_48 = v2_47.u0();
                        if (v2_48 != null) {
                            v8_10 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v2_48, 0, 0, 2, 0));
                        }
                    }
                    java.util.Date v2_51 = new StringBuilder();
                    v2_51.append("homeNode!=null ");
                    v2_51.append(v7_58);
                    v2_51.append(v19_0);
                    v2_51.append(v8_10);
                    v2_51.append(" 返回首页");
                    com.yunke.util.j.a(v3_16, v2_51.toString());
                    v1_2.P0(2500);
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
    }

    private final com.yunke.repository.model.TokerLogModel U()
    {
        return ((com.yunke.repository.model.TokerLogModel) com.yunke.helper.script.TokerTiktokVideoScript.d.getValue());
    }

    private final boolean W(int p1)
    {
        return 1;
    }

    private final boolean X()
    {
        if (!com.yunke.helper.script.TokerTiktokVideoScript.r) {
            String v0_3 = com.yunke.helper.script.TokerTiktokVideoScript.k.size();
            String v2_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v2_0 = 0;
            }
            String v0_1;
            if (v0_3 < v2_0.getFollowMax()) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if (com.yunke.helper.script.TokerTiktokVideoScript.k.size() >= (com.yunke.helper.script.TokerTiktokVideoScript.s + 9)) {
                com.yunke.helper.script.TokerTiktokVideoScript.s = com.yunke.helper.script.TokerTiktokVideoScript.k.size();
                if (!this.Z()) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "沒有消息需要发送");
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有消息需要发送，暂时停止");
                    return 1;
                }
            }
            if (v0_1 == null) {
                String v1_4 = com.yunke.helper.script.Script.a.n();
                String v2_9 = com.yunke.helper.script.TokerTiktokVideoScript.k.size();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("未超过设定评论数");
                v3_3.append(v2_9);
                com.yunke.util.j.a(v1_4, v3_3.toString());
                return v0_1;
            } else {
                this.n0("超过设定评论碰撞数");
                return v0_1;
            }
        } else {
            return 1;
        }
    }

    private final boolean Y()
    {
        return 0;
    }

    private final boolean Z()
    {
        if (com.yunke.helper.script.TokerTiktokVideoScript.p) {
            if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(0) > 0) {
                int v0_1 = com.yunke.login.l0.C().userId;
                if (v0_1 == 0) {
                    v0_1 = "";
                }
                java.util.List v2 = this.K();
                android.app.Application v4 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "mContext");
                if (com.yunke.helper.autoTask.AiTaskAutoUtil.a.o0(v0_1, v2, v4) != null) {
                    com.yunke.helper.script.TokerTiktokVideoScript.r = 1;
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
    }

    public static final synthetic void a(com.yunke.helper.script.TokerTiktokVideoScript p0, String p1)
    {
        p0.k(p1);
        return;
    }

    private final boolean a0()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("android.widget.Button").z("侧边栏").w0(1).P(500);
        com.yunke.rpa.uni.UiObject v5_4 = v0_0.q("android.widget.ImageView").v("拍摄，按钮").w0(1).P(500);
        int v0_4 = v0_0.q("android.widget.TextView").n0("首页").w0(1).P(500);
        if ((v1_1 == null) || ((v5_4 == null) || (v0_4 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic void b(com.yunke.helper.script.TokerTiktokVideoScript p0, String p1, int p2)
    {
        p0.D(p1, p2);
        return;
    }

    private final boolean b0()
    {
        if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1), 0, 1, 0) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.helper.script.TokerTiktokVideoScript.t;
    }

    private final boolean c0()
    {
        if (((System.currentTimeMillis() - com.yunke.helper.script.TokerTiktokVideoScript.i) - ((long) 20000)) <= ((long) (this.I() * 60000))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic String d()
    {
        return com.yunke.helper.script.TokerTiktokVideoScript.J;
    }

    private final boolean d0(String p4)
    {
        if (p4.length() != 0) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "刚刚")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "昨天")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "前天")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "一天前")) && ((!new kotlin.text.Regex("\\d+周前").matches(p4)) && ((!new kotlin.text.Regex("\\d+小时前").matches(p4)) && ((!new kotlin.text.Regex("\\d+时前").matches(p4)) && ((!new kotlin.text.Regex("\\d+分前").matches(p4)) && ((!new kotlin.text.Regex("\\d+分钟前").matches(p4)) && ((!new kotlin.text.Regex("\\d+天前").matches(p4)) && ((!new kotlin.text.Regex("昨天\\d{2}:\\d{2}").matches(p4)) && ((!new kotlin.text.Regex("\\d{2}-\\d{2}").matches(p4)) && ((!new kotlin.text.Regex("\\d{4}-\\d{2}-\\d{2}").matches(p4)) && ((!new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日").matches(p4)) && ((!new kotlin.text.Regex("\\d{4}年\\d{2}月\\d{2}日").matches(p4)) && ((!new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)").matches(p4)) && (!new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}").matches(p4)))))))))))))))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic java.util.List e()
    {
        return com.yunke.helper.script.TokerTiktokVideoScript.u;
    }

    private final boolean e0()
    {
        if (!this.b0()) {
            int v2_0 = 0;
            while (v2_0 <= 10) {
                if (!this.b0()) {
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

    public static final synthetic void f(boolean p0)
    {
        com.yunke.helper.script.TokerTiktokVideoScript.I = p0;
        return;
    }

    private final boolean f0()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.W(v0_0.getLikeFrequency());
    }

    public static final synthetic void g(String p0)
    {
        com.yunke.helper.script.TokerTiktokVideoScript.J = p0;
        return;
    }

    private final boolean g0()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.W(v0_0.getMessageFrequency());
    }

    public static final synthetic void h(String p0)
    {
        com.yunke.helper.script.TokerTiktokVideoScript.G = p0;
        return;
    }

    public static final synthetic void i(boolean p0)
    {
        com.yunke.helper.script.TokerTiktokVideoScript.H = p0;
        return;
    }

    private final void i0(com.yunke.repository.model.TiktokTaskConfigModel p20, com.yunke.repository.db.table.AppInstanceModel p21)
    {
        android.app.Application v1_8 = com.yunke.helper.script.Script.a.n();
        Class v3_5 = new StringBuilder();
        v3_5.append("postAutoLog-----");
        v3_5.append(p20);
        v3_5.append(com.yunke.helper.script.TokerTiktokVideoScript.p);
        com.yunke.util.j.a(v1_8, v3_5.toString());
        if ((com.yunke.helper.script.TokerTiktokVideoScript.p) && ((p20 != null) && ((!android.text.TextUtils.isEmpty(p20.getId())) && (((double) (System.currentTimeMillis() - com.yunke.helper.script.TokerTiktokVideoScript.q)) >= 4684393973593145344)))) {
            com.yunke.rpa.api.By.a.P0(1000);
            android.content.Intent v2_3 = new android.content.Intent();
            v2_3.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("expansion_tiktok");
            v4_2.setDuration(0);
            v4_2.setTarget("");
            v4_2.setContent("");
            v4_2.setAssId(p20.getId());
            if (p21 != null) {
                v4_2.setThirdUserId(p21.getAccount());
                v4_2.setThirdUserId(p21.getName());
            }
            v2_3.putExtra("body", com.yunke.util.GsonUtils.a.d(v4_2));
            v2_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v2_3);
        }
        return;
    }

    private final void j(com.yunke.repository.db.table.TokerTiktokAvatarModel p1)
    {
        this.E0(p1);
        return;
    }

    static synthetic void j0(com.yunke.helper.script.TokerTiktokVideoScript p0, com.yunke.repository.model.TiktokTaskConfigModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.i0(p1, p2);
        return;
    }

    private final void k(String p2)
    {
        com.yunke.helper.script.TokerTiktokVideoScript.I = 1;
        if (p2 != null) {
            com.yunke.helper.script.TokerTiktokVideoScript.J = p2;
        }
        com.yunke.helper.script.Script.a.P(3);
        com.yunke.helper.task.data.z0.k(com.yunke.helper.script.TokerTiktokVideoScript.J);
        return;
    }

    private final void k0()
    {
        return;
    }

    private final boolean l(com.yunke.repository.model.TokerExecuteVideoModel p98)
    {
        void v0 = this;
        StringBuilder v8_0 = "textList==";
        boolean v9_17 = "android.widget.TextView";
        com.yunke.repository.model.TokerContactsModel v12_16 = "commentFrameArrayNode visibleToUser=";
        int v13_4 = "commentFrameArrayNode没找到内容";
        boolean v14_19 = "androidx.compose.ui.platform.ComposeView";
        int v15_23 = "androidx.viewpager.widget.ViewPager";
        Object v7_7 = "去评论";
        int v16_0 = "匹配下一个联系人";
        int v17 = "android.widget.Button";
        int v18_1 = "展开";
        int v3_5 = ",";
        int v19_8 = " total=";
        com.yunke.repository.model.TokerContactsModel v20_7 = "customerDataList followMax= ";
        int v5_21 = 1;
        int v21_0 = "暂时没有更多了";
        com.yunke.helper.script.TokerTiktokVideoScript.c = 0;
        com.yunke.rpa.uni.UiObject v1_37 = this.U().getVideos().indexOf(p98);
        com.yunke.repository.model.TokerContactsModel v10_1 = com.yunke.helper.script.Script.a.n();
        boolean v11_47 = new StringBuilder();
        v11_47.append("videos positon=");
        v11_47.append(v1_37);
        int v4_23 = " ";
        v11_47.append(" ");
        com.yunke.util.j.a(v10_1, v11_47.toString());
        com.yunke.repository.model.TokerContactsModel v10_0 = new java.util.ArrayList();
        boolean v11_39 = 0;
        int v24_0 = 0;
        while(true) {
            int v6_43 = com.yunke.rpa.api.By.a;
            com.yunke.helper.script.Script v26_4 = v7_7;
            String v25_0 = v8_0;
            v6_43.P0(1000);
            if (!v0.p()) {
                if (!v0.X()) {
                    if (!v0.c0()) {
                        int v6_45;
                        int v29_8 = v6_43;
                        Object v7_22 = v6_43.q("androidx.recyclerview.widget.RecyclerView").w0(v5_21).P(1000);
                        int v5_30 = com.yunke.helper.script.Script.a.n();
                        if (v7_22 == null) {
                            v6_45 = v24_0;
                        } else {
                            v6_45 = 1;
                        }
                        StringBuilder v8_33 = new StringBuilder();
                        int v28_2 = v1_37;
                        v8_33.append("commentRvNode!=null ");
                        v8_33.append(v6_45);
                        v8_33.append(v4_23);
                        com.yunke.util.j.a(v5_30, v8_33.toString());
                        if (v7_22 == null) {
                            int v5_36 = com.yunke.rpa.uni.BySelector.G(v29_8.q(v15_23).w0(1), v24_0, 1, 0);
                            if (v5_36 == 0) {
                                v7_22 = 0;
                            } else {
                                int v6_5;
                                int v5_0 = v5_36.iterator();
                                if (v5_0.hasNext()) {
                                    v6_5 = v5_0.next();
                                    if (v5_0.hasNext()) {
                                        Object v7_16 = ((com.yunke.rpa.uni.UiObject) v6_5).l().top;
                                        do {
                                            int v27_0 = v5_0.next();
                                            StringBuilder v8_2 = ((com.yunke.rpa.uni.UiObject) v27_0).l().top;
                                            if (v7_16 < v8_2) {
                                                v7_16 = v8_2;
                                                v6_5 = v27_0;
                                            }
                                        } while(v5_0.hasNext());
                                    }
                                } else {
                                    v6_5 = 0;
                                }
                                v7_22 = ((com.yunke.rpa.uni.UiObject) v6_5);
                            }
                            int v6_11;
                            int v5_7 = com.yunke.helper.script.Script.a.n();
                            if (v7_22 == null) {
                                v6_11 = 0;
                            } else {
                                v6_11 = 1;
                            }
                            StringBuilder v8_6 = new StringBuilder();
                            v8_6.append("ViewPager=commentRvNode!=null ");
                            v8_6.append(v6_11);
                            v8_6.append(v4_23);
                            com.yunke.util.j.a(v5_7, v8_6.toString());
                        }
                        com.yunke.rpa.uni.UiObject v1_18 = v7_22;
                        if (v1_18 != null) {
                            Object v7_38;
                            int v5_8 = com.yunke.rpa.api.By.a;
                            int v6_24 = v1_18.N(v5_8.q(v14_19).j(v1_18.l()).w0(1));
                            if (v6_24 == 0) {
                                v7_38 = 0;
                            } else {
                                int v5_12 = v6_24.I(v5_8.O0(1).w0(1));
                                if (v5_12 == 0) {
                                } else {
                                    int v5_13 = v5_12.iterator();
                                    while (v5_13.hasNext()) {
                                        Object v7_41 = v5_13.next();
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v7_41).r(), v15_23)) {
                                        }
                                        v7_38 = ((com.yunke.rpa.uni.UiObject) v7_41);
                                    }
                                    v7_41 = 0;
                                }
                            }
                            int v5_20;
                            if (v7_38 == null) {
                                v5_20 = kotlin.collections.CollectionsKt.emptyList();
                            } else {
                                int v5_19 = v7_38.q();
                                if (v5_19 == 0) {
                                } else {
                                    v5_20 = kotlin.collections.CollectionsKt.filterNotNull(v5_19);
                                    if (v5_20 == 0) {
                                    }
                                }
                            }
                            int v6_32;
                            int v29_6 = com.yunke.helper.script.Script.a;
                            StringBuilder v8_14 = v29_6.n();
                            if (v6_24 == 0) {
                                v6_32 = 0;
                            } else {
                                v6_32 = 1;
                            }
                            boolean v11_40;
                            String v33_0;
                            long v2_57 = v5_20.size();
                            if (v7_38 == null) {
                                v33_0 = v11_39;
                                v11_40 = 0;
                            } else {
                                v33_0 = v11_39;
                                v11_40 = v7_38.r();
                            }
                            Object v7_68;
                            String v34_1 = v15_23;
                            int v15_28 = new StringBuilder();
                            String v35_0 = v7_38;
                            v15_28.append("commentFrameArrayScrollable composeContainer=");
                            v15_28.append(v6_32);
                            v15_28.append(" size=");
                            v15_28.append(v2_57);
                            v15_28.append(" className=");
                            v15_28.append(v11_40);
                            com.yunke.util.j.a(v8_14, v15_28.toString());
                            long v2_63 = com.yunke.rpa.api.By.a;
                            Object v7_64 = v1_18.I(v2_63.q("android.widget.FrameLayout").j(v1_18.l()).w0(1));
                            boolean v11_43 = v29_6.n();
                            int v15_29 = v7_64.size();
                            StringBuilder v8_21 = new StringBuilder();
                            StringBuilder v36_1 = v7_64;
                            v8_21.append("commentFrameArrayNode ");
                            v8_21.append(v15_29);
                            v8_21.append(v4_23);
                            com.yunke.util.j.a(v11_43, v8_21.toString());
                            if (!v36_1.isEmpty()) {
                                v7_68 = v36_1;
                            } else {
                                com.yunke.util.j.a(v29_6.n(), v13_4);
                                v7_68 = v0.u();
                            }
                            int v15_30;
                            long v2_37 = v1_18.I(v2_63.q(v14_19).j(v1_18.l()).w0(1));
                            boolean v11_44 = v29_6.n();
                            if (v2_37 == 0) {
                                v15_30 = 0;
                            } else {
                                v15_30 = Integer.valueOf(v2_37.size());
                            }
                            StringBuilder v8_7;
                            boolean v9_29;
                            int v23_0;
                            com.yunke.rpa.uni.UiObject v1_17;
                            boolean v11_18;
                            int v5_3;
                            int v15_9;
                            java.util.ArrayList v32;
                            int v4_14;
                            com.yunke.helper.script.Script v26_0;
                            int v19_1;
                            Object v7_32;
                            int v27_2;
                            boolean v14_5;
                            int v13_2;
                            StringBuilder v8_25 = new StringBuilder();
                            StringBuilder v36_2 = v1_18;
                            v8_25.append("commentFrameArrayNodeNew找到内容");
                            v8_25.append(v15_30);
                            com.yunke.util.j.a(v11_44, v8_25.toString());
                            boolean v11_15 = "已折叠部分评论";
                            int v15_8 = "checkComment scrollForward=";
                            int v37_1 = v4_23;
                            String v40_0 = "checkComment forIndex=";
                            String v41 = v14_19;
                            boolean v14_3 = "----commentMatcheCount";
                            String v42_0 = v5_20;
                            String v43 = v13_4;
                            String v47_0 = v7_68;
                            com.yunke.repository.model.TokerContactsModel v49 = "";
                            if (!v5_20.isEmpty()) {
                                v23_0 = v3_5;
                                v32 = v9_17;
                                long v2_68 = "checkComment scrollForward=";
                                String v94 = v16_0;
                                com.yunke.repository.model.TokerExecuteVideoModel v73_2 = v17;
                                String v89 = v18_1;
                                String v93 = v19_8;
                                String v92 = v20_7;
                                String v91 = v21_0;
                                String v90 = v26_4;
                                int v15_32 = v28_2;
                                boolean v9_49 = "tiktokContactsModel ";
                                boolean v14_21 = " size=";
                                v19_1 = v12_16;
                                com.yunke.repository.model.TokerContactsModel v12_19 = "checkComment forIndex=";
                                boolean v11_45 = "checkComment11 scrollForward=";
                                com.yunke.util.j.a(v29_6.n(), "commentFrameArrayScrollable进入");
                                int v3_80 = com.yunke.helper.script.TokerTiktokVideoScript.c;
                                com.yunke.helper.script.TokerTiktokVideoScript.c = (v42_0.size() + v3_80);
                                int v6_41 = v42_0.size();
                                int v16_6 = v3_80;
                                int v3_81 = 0;
                                com.yunke.repository.model.TokerContactsModel v20_11 = 0;
                                while (v3_81 < v6_41) {
                                    if (!v0.p()) {
                                        int v58_2;
                                        int v16_9;
                                        int v28_1;
                                        String v39_2;
                                        StringBuilder v44_1;
                                        int v45_1;
                                        int v21_2 = v6_41;
                                        int v6_42 = (v16_6 + 1);
                                        String v47_1 = v2_68;
                                        long v2_71 = ((com.yunke.rpa.uni.UiObject) v42_0.get(v3_81));
                                        if (v2_71.R0()) {
                                            v58_2 = v12_19;
                                            v44_1 = v14_21;
                                            v16_9 = v3_81;
                                            int v3_84 = v2_71.I(com.yunke.rpa.api.By.a.q(v32).w0(1));
                                            com.yunke.repository.model.TokerContactsModel v12_24 = com.yunke.helper.script.Script.a.n();
                                            com.yunke.repository.model.TokerContactsModel v20_13 = v2_71;
                                            long v2_72 = v3_84.size();
                                            boolean v14_24 = new StringBuilder();
                                            v28_1 = v15_32;
                                            int v15_33 = v25_0;
                                            v14_24.append(v15_33);
                                            v14_24.append(v2_72);
                                            com.yunke.util.j.a(v12_24, v14_24.toString());
                                            if ((!v3_84.isEmpty()) && (v3_84.size() > 2)) {
                                                long v2_79;
                                                long v2_76 = new kotlin.jvm.functions.Function1[2];
                                                v2_76[0] = com.yunke.helper.script.TokerTiktokVideoScript$a.a;
                                                v2_76[1] = com.yunke.helper.script.TokerTiktokVideoScript$b.a;
                                                long v2_78 = kotlin.collections.CollectionsKt.sortedWith(v3_84, kotlin.comparisons.ComparisonsKt.compareBy(v2_76));
                                                String v25_2 = v0.v(v3_84);
                                                com.yunke.helper.script.Script v26_2 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v2_78));
                                                if (v2_78.size() <= 2) {
                                                    v2_79 = 0;
                                                } else {
                                                    v2_79 = ((com.yunke.rpa.uni.UiObject) v2_78.get(1));
                                                }
                                                int v3_87;
                                                if (v26_2 == null) {
                                                    v3_87 = "";
                                                } else {
                                                    v3_87 = v26_2.Q0();
                                                    if (v3_87 == 0) {
                                                    }
                                                }
                                                long v2_81;
                                                if (v2_79 == 0) {
                                                    v2_81 = "";
                                                } else {
                                                    v2_81 = v2_79.Q0();
                                                    if (v2_81 == 0) {
                                                    }
                                                }
                                                com.yunke.repository.model.TokerContactsModel v12_27;
                                                if (v25_2 == null) {
                                                    v12_27 = "";
                                                } else {
                                                    v12_27 = v25_2.Q0();
                                                    if (v12_27 == null) {
                                                    }
                                                }
                                                String v25_3 = kotlin.collections.CollectionsKt.listOf(new String[] {v3_87, v2_81, v12_27}));
                                                boolean v14_33 = new java.util.ArrayList();
                                                String v25_4 = v25_3.iterator();
                                                while (v25_4.hasNext()) {
                                                    com.yunke.helper.script.Script v26_5 = v15_33;
                                                    int v15_38 = v25_4.next();
                                                    if (((String) v15_38).length() > 0) {
                                                        v14_33.add(v15_38);
                                                    }
                                                    v15_33 = v26_5;
                                                }
                                                v26_0 = v15_33;
                                                boolean v14_34 = kotlin.collections.CollectionsKt.joinToString$default(v14_33, ",", 0, 0, 0, 0, 0, 62, 0);
                                                v0 = v0.q0(v14_34);
                                                String v25_5 = com.yunke.helper.script.Script.a;
                                                int v15_35 = v25_5.n();
                                                v45_1 = v11_45;
                                                boolean v11_49 = v20_13.R0();
                                                v39_2 = v9_49;
                                                int v29_7 = v3_87;
                                                int v3_89 = new StringBuilder();
                                                long v30_1 = v10_0;
                                                v3_89.append("commentFrameArrayScrollable visibleToUser=");
                                                v3_89.append(v11_49);
                                                v3_89.append(" desc=");
                                                v3_89.append(v14_34);
                                                v3_89.append("--number");
                                                v3_89.append(v6_42);
                                                v3_89.append("----commentMatcheCount");
                                                v3_89.append(com.yunke.helper.script.TokerTiktokVideoScript.c);
                                                com.yunke.util.j.a(v15_35, v3_89.toString());
                                                int v3_91 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v3_91 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v3_91 = 0;
                                                }
                                                int v3_93 = v0.q(v3_91.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v12_27));
                                                boolean v9_53 = v25_5.n();
                                                com.yunke.repository.model.TokerContactsModel v10_5 = new StringBuilder();
                                                v10_5.append("checkComment time=");
                                                v10_5.append(v12_27);
                                                v10_5.append("  timeState=");
                                                v10_5.append(v3_93);
                                                com.yunke.util.j.a(v9_53, v10_5.toString());
                                                if (v3_93 != 0) {
                                                    int v3_94 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                    if (v3_94 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v3_94 = 0;
                                                    }
                                                    int v3_95 = v3_94.getKeywords();
                                                    boolean v9_55 = new java.util.ArrayList();
                                                    int v3_96 = v3_95.iterator();
                                                    while (v3_96.hasNext()) {
                                                        com.yunke.repository.model.TokerContactsModel v10_15 = v3_96.next();
                                                        boolean v11_57 = ((String) v10_15);
                                                        String v25_6 = v3_96;
                                                        if ((v11_57.length() > 0) && (kotlin.text.StringsKt.contains$default(v2_81, v11_57, 0, 2, 0))) {
                                                            v9_55.add(v10_15);
                                                        }
                                                        v3_96 = v25_6;
                                                    }
                                                    if (!v9_55.isEmpty()) {
                                                        int v3_98 = kotlin.collections.CollectionsKt.joinToString$default(v9_55, ",", 0, 0, 0, 0, 0, 62, 0);
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_81, com.yunke.helper.script.TokerTiktokVideoScript.B)) {
                                                            com.yunke.helper.script.TokerTiktokVideoScript.B = v2_81;
                                                            boolean v9_59 = new StringBuilder();
                                                            v9_59.append("匹配到筛选词 ");
                                                            v9_59.append(v3_98);
                                                            v0 = v0.n0(v9_59.toString());
                                                        }
                                                        v9_29 = v30_1;
                                                        int v3_101 = v9_29.listIterator(v30_1.size());
                                                        while (v3_101.hasPrevious()) {
                                                            com.yunke.repository.model.TokerContactsModel v10_9 = v3_101.previous();
                                                            boolean v11_51 = ((com.yunke.repository.model.TokerContactsModel) v10_9);
                                                            int v15_36 = v29_7;
                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v11_51.getNickName(), v15_36)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v11_51.getComment(), v2_81))) {
                                                                v29_7 = v15_36;
                                                            }
                                                            if (((com.yunke.repository.model.TokerContactsModel) v10_9) != null) {
                                                                v3_81 = (v16_9 + 1);
                                                                v10_0 = v9_29;
                                                                v20_11 = v16_9;
                                                                v25_0 = v26_0;
                                                                v15_32 = v28_1;
                                                                v9_49 = v39_2;
                                                                v14_21 = v44_1;
                                                                v11_45 = v45_1;
                                                                v2_68 = v47_1;
                                                                v12_19 = v58_2;
                                                                v16_6 = v6_42;
                                                                v6_41 = v21_2;
                                                            } else {
                                                                int v4_27 = v2_81;
                                                                int v5_24 = v12_27;
                                                                v49 = v15_36;
                                                                int v3_82 = v16_9;
                                                                com.yunke.rpa.uni.UiObject v1_46 = v20_13;
                                                                int v6_44;
                                                                if (v1_46 == null) {
                                                                    v15_9 = v28_1;
                                                                    int v5_25 = v35_0;
                                                                    v6_44 = "已折叠部分评论";
                                                                    v7_32 = v73_2;
                                                                    com.yunke.rpa.uni.UiObject v1_47 = com.yunke.helper.script.Script.a;
                                                                    long v2_82 = v1_47.n();
                                                                    int v4_28 = v42_0.size();
                                                                    StringBuilder v8_29 = new StringBuilder();
                                                                    v8_29.append(v58_2);
                                                                    v8_29.append(v3_82);
                                                                    v8_29.append(v44_1);
                                                                    v8_29.append(v4_28);
                                                                    com.yunke.util.j.a(v2_82, v8_29.toString());
                                                                    if (v3_82 != (v42_0.size() - 1)) {
                                                                        v5_3 = v33_0;
                                                                    } else {
                                                                        int v3_102;
                                                                        com.yunke.rpa.uni.UiObject v1_48 = v1_47.n();
                                                                        if (v5_25 == 0) {
                                                                            v3_102 = 0;
                                                                        } else {
                                                                            v3_102 = com.yunke.rpa.uni.UiObject.E0(v5_25, 0, 0, 2, 0);
                                                                        }
                                                                        long v2_87 = new StringBuilder();
                                                                        v2_87.append(v47_1);
                                                                        v2_87.append(v3_102);
                                                                        com.yunke.util.j.a(v1_48, v2_87.toString());
                                                                        v5_3 = 1;
                                                                    }
                                                                } else {
                                                                    v6_44 = "已折叠部分评论";
                                                                    v7_32 = v73_2;
                                                                    com.yunke.rpa.uni.UiObject v1_49 = v0.m(v1_46, p98.getTitle(), v49, v4_27, v5_24);
                                                                    if (!v0.p()) {
                                                                        int v5_26;
                                                                        long v2_91 = com.yunke.helper.script.Script.a;
                                                                        int v3_104 = v2_91.n();
                                                                        if (v1_49 != null) {
                                                                            v5_26 = 0;
                                                                        } else {
                                                                            v5_26 = 1;
                                                                        }
                                                                        int v4_32 = new StringBuilder();
                                                                        v4_32.append(v39_2);
                                                                        v4_32.append(v5_26);
                                                                        com.yunke.util.j.a(v3_104, v4_32.toString());
                                                                        if (v1_49 != null) {
                                                                            int v5_27 = v35_0;
                                                                            boolean v11_54 = v45_1;
                                                                            if (v1_49.getCustomerType() != 0) {
                                                                                v15_9 = v28_1;
                                                                            } else {
                                                                                v15_9 = v28_1;
                                                                                ((com.yunke.repository.model.TokerExecuteVideoModel) v0.U().getVideos().get(v15_9)).getCustomers().add(v1_49);
                                                                                v0 = v0.l0(((com.yunke.repository.model.TokerExecuteVideoModel) v0.U().getVideos().get(v15_9)), v1_49);
                                                                            }
                                                                            int v3_116;
                                                                            v9_29.add(v1_49);
                                                                            com.yunke.rpa.uni.UiObject v1_50 = v2_91.n();
                                                                            if (v5_27 == 0) {
                                                                                v3_116 = 0;
                                                                            } else {
                                                                                v3_116 = com.yunke.rpa.uni.UiObject.E0(v5_27, 0, 0, 2, 0);
                                                                            }
                                                                            long v2_94 = new StringBuilder();
                                                                            v2_94.append(v11_54);
                                                                            v2_94.append(v3_116);
                                                                            com.yunke.util.j.a(v1_50, v2_94.toString());
                                                                        } else {
                                                                            if (com.yunke.helper.script.TokerTiktokVideoScript.C) {
                                                                                long v2_96;
                                                                                com.yunke.rpa.uni.UiObject v1_52 = v2_91.n();
                                                                                if (v35_0 == null) {
                                                                                    v2_96 = 0;
                                                                                } else {
                                                                                    v2_96 = com.yunke.rpa.uni.UiObject.E0(v35_0, 0, 0, 2, 0);
                                                                                }
                                                                                int v3_119 = new StringBuilder();
                                                                                v3_119.append(v45_1);
                                                                                v3_119.append(v2_96);
                                                                                com.yunke.util.j.a(v1_52, v3_119.toString());
                                                                                v15_9 = v28_1;
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                }
                                                                com.yunke.rpa.uni.UiObject v1_53 = com.yunke.rpa.api.By.a;
                                                                long v2_100 = com.yunke.rpa.uni.BySelector.Q(v1_53.q("TextView").n0(v6_44), 0, 1, 0);
                                                                v13_2 = v89;
                                                                int v4_36 = com.yunke.rpa.uni.BySelector.Q(v1_53.q("TextView").n0(v13_2), 0, 1, 0);
                                                                if ((v4_36 == 0) || (v2_100 == 0)) {
                                                                    v4_14 = v90;
                                                                    long v2_103 = com.yunke.rpa.uni.BySelector.Q(v1_53.q(v7_32).n0(v4_14), 0, 1, 0);
                                                                    int v3_121 = v91;
                                                                    if ((com.yunke.rpa.uni.BySelector.Q(v1_53.q("TextView").n0(v3_121), 0, 1, 0) == null) && (v2_103 == 0)) {
                                                                        int v6_46;
                                                                        com.yunke.rpa.uni.UiObject v1_57 = v0.o();
                                                                        if (!v9_29.isEmpty()) {
                                                                            long v2_105 = v9_29.iterator();
                                                                            v6_46 = 0;
                                                                            while (v2_105.hasNext()) {
                                                                                if (((com.yunke.repository.model.TokerContactsModel) v2_105.next()).getCustomerType() == 0) {
                                                                                    v6_46++;
                                                                                    if (v6_46 < 0) {
                                                                                        kotlin.collections.CollectionsKt.throwCountOverflow();
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v6_46 = 0;
                                                                        }
                                                                        v27_2 = 1;
                                                                        long v2_107 = com.yunke.helper.script.Script.a.n();
                                                                        StringBuilder v8_38 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                        if (v8_38 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v8_38 = 0;
                                                                        }
                                                                        StringBuilder v8_39 = v8_38.getFollowMax();
                                                                        com.yunke.repository.model.TokerContactsModel v10_13 = new StringBuilder();
                                                                        v14_5 = v92;
                                                                        v10_13.append(v14_5);
                                                                        v10_13.append(v8_39);
                                                                        v8_7 = v93;
                                                                        v10_13.append(v8_7);
                                                                        v10_13.append(v1_57);
                                                                        v11_18 = v37_1;
                                                                        v10_13.append(v11_18);
                                                                        com.yunke.util.j.a(v2_107, v10_13.toString());
                                                                        if (!v0.H((v1_57 + v6_46))) {
                                                                            v1_17 = v94;
                                                                            v0 = v0.n0(v1_17);
                                                                            v24_0 = 0;
                                                                            v21_0 = v3_121;
                                                                            com.yunke.rpa.api.By.a.P0(1500);
                                                                            if (v5_3 != 0) {
                                                                                v16_0 = v1_17;
                                                                                v17 = v7_32;
                                                                                v10_0 = v9_29;
                                                                                v18_1 = v13_2;
                                                                                v20_7 = v14_5;
                                                                                v1_37 = v15_9;
                                                                                v12_16 = v19_1;
                                                                                v3_5 = v23_0;
                                                                                v9_17 = v32;
                                                                                v15_23 = v34_1;
                                                                                v14_19 = v41;
                                                                                v13_4 = v43;
                                                                                v7_7 = v4_14;
                                                                                v19_8 = v8_7;
                                                                                v4_23 = v11_18;
                                                                                v8_0 = v26_0;
                                                                                v11_39 = v5_3;
                                                                                v5_21 = v27_2;
                                                                            } else {
                                                                                return v24_0;
                                                                            }
                                                                        } else {
                                                                            com.yunke.rpa.uni.UiObject v1_61 = com.yunke.rpa.api.By.a;
                                                                            com.yunke.rpa.api.By.h(v1_61, 0, 0, 2, 0);
                                                                            v1_61.P0(1000);
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject.s0(v4_36, 0, 0, 2, 0);
                                                                    v1_53.P0(1000);
                                                                    return 1;
                                                                }
                                                            }
                                                        }
                                                        v15_36 = v29_7;
                                                        v10_9 = 0;
                                                    }
                                                }
                                                v9_29 = v30_1;
                                            } else {
                                                v39_2 = v9_49;
                                                v9_29 = v10_0;
                                                v45_1 = v11_45;
                                                v26_0 = v15_33;
                                            }
                                        } else {
                                            long v2_114 = com.yunke.helper.script.Script.a.n();
                                            v44_1 = v14_21;
                                            boolean v14_46 = new StringBuilder();
                                            v58_2 = v12_19;
                                            v14_46.append("commentFrameArrayScrollable[");
                                            v14_46.append(v3_81);
                                            v14_46.append("] 不可见，跳过");
                                            com.yunke.util.j.a(v2_114, v14_46.toString());
                                            v16_9 = v3_81;
                                            v39_2 = v9_49;
                                            v9_29 = v10_0;
                                            v45_1 = v11_45;
                                            v28_1 = v15_32;
                                            v26_0 = v25_0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                }
                                v47_1 = v2_68;
                                v39_2 = v9_49;
                                v9_29 = v10_0;
                                v45_1 = v11_45;
                                v58_2 = v12_19;
                                v44_1 = v14_21;
                                v28_1 = v15_32;
                                v26_0 = v25_0;
                                v3_82 = v20_11;
                                v4_27 = "";
                                v5_24 = "";
                                v1_46 = 0;
                            } else {
                                if ((v47_0 != null) && (!v47_0.isEmpty())) {
                                    long v2_7 = com.yunke.helper.script.TokerTiktokVideoScript.c;
                                    com.yunke.helper.script.TokerTiktokVideoScript.c = (v2_7 + v47_0.size());
                                    int v6_7 = v47_0.size();
                                    Object v7_18 = 0;
                                    int v29_2 = 0;
                                    while (v7_18 < v6_7) {
                                        if (!v0.p()) {
                                            boolean v11_59;
                                            long v2_116 = (v2_7 + 1);
                                            String v35_2 = v6_7;
                                            v32 = v9_17;
                                            boolean v9_60 = v40_0;
                                            int v6_49 = v47_0;
                                            int v38_3 = ((com.yunke.rpa.uni.UiObject) v6_49.get(v7_18)).F();
                                            String v40_2 = v11_15;
                                            if (v38_3 != 0) {
                                                v11_59 = v38_3;
                                            } else {
                                                v11_59 = "";
                                            }
                                            int v15_0;
                                            long v2_3;
                                            String v59_0;
                                            int v6_3;
                                            String v60_0;
                                            v0 = v0.q0(v11_59);
                                            String v47_2 = v15_8;
                                            int v15_39 = com.yunke.helper.script.Script.a.n();
                                            int v58_3 = v9_60;
                                            boolean v9_61 = ((com.yunke.rpa.uni.UiObject) v6_49.get(v7_18)).R0();
                                            int v38_7 = v6_49;
                                            String v42_1 = v7_18;
                                            Object v7_76 = new StringBuilder();
                                            v7_76.append(v12_16);
                                            v7_76.append(v9_61);
                                            v7_76.append(" desc=");
                                            v7_76.append(v11_59);
                                            v7_76.append("--number");
                                            v7_76.append(v2_116);
                                            v7_76.append(v14_3);
                                            v7_76.append(com.yunke.helper.script.TokerTiktokVideoScript.c);
                                            com.yunke.util.j.a(v15_39, v7_76.toString());
                                            if ((v11_59.length() <= 0) || (!kotlin.text.StringsKt.contains$default(v11_59, v3_5, 0, 2, 0))) {
                                                v59_0 = v2_116;
                                                v60_0 = v14_3;
                                                v2_3 = "";
                                                v6_3 = "";
                                                v15_0 = "";
                                            } else {
                                                int v52_0 = v11_59;
                                                int v6_1 = kotlin.text.StringsKt.split$default(v52_0, new String[] {v3_5}), 0, 0, 6, 0);
                                                Object v7_1 = new java.util.ArrayList();
                                                int v6_2 = v6_1.iterator();
                                                while (v6_2.hasNext()) {
                                                    boolean v9_31 = v6_2.next();
                                                    if (((String) v9_31).length() > 0) {
                                                        v7_1.add(v9_31);
                                                    }
                                                }
                                                v6_3 = v7_1.get(0);
                                                boolean v9_2 = v7_1.size();
                                                if (v9_2 == 4) {
                                                    boolean v9_4 = ((String) v7_1.get(2));
                                                    if (android.text.TextUtils.isEmpty(v9_4)) {
                                                        v59_0 = v2_116;
                                                        v60_0 = v14_3;
                                                    } else {
                                                        v59_0 = v2_116;
                                                        v60_0 = v14_3;
                                                        if (!kotlin.text.StringsKt.contains$default(v9_4, "·", 0, 2, 0)) {
                                                            v15_0 = v9_4;
                                                            int v61_0 = kotlin.text.StringsKt.replace$default(v52_0, ",回复 按钮,", "", 0, 4, 0);
                                                            if (android.text.TextUtils.isEmpty(v61_0)) {
                                                                v2_3 = "";
                                                            } else {
                                                                long v2_5 = new StringBuilder();
                                                                v2_5.append(v6_3);
                                                                v2_5.append(v3_5);
                                                                v2_3 = kotlin.text.StringsKt.replace$default(v61_0, v2_5.toString(), "", 0, 4, 0);
                                                            }
                                                            Object v7_6 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                            if (v7_6 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                v7_6 = 0;
                                                            }
                                                            int v6_6;
                                                            long v2_6;
                                                            Object v7_10 = v0.q(v7_6.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v15_0));
                                                            boolean v9_10 = com.yunke.helper.script.Script.a.n();
                                                            boolean v11_4 = new StringBuilder();
                                                            v11_4.append("checkComment time=");
                                                            v11_4.append(v15_0);
                                                            v11_4.append("  timeState=");
                                                            v11_4.append(v7_10);
                                                            com.yunke.util.j.a(v9_10, v11_4.toString());
                                                            if (v7_10 == null) {
                                                                v23_0 = v3_5;
                                                                v6_6 = v38_7;
                                                                v2_6 = v42_1;
                                                                int v15 = 0;
                                                            } else {
                                                                Object v7_12 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                if (v7_12 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                    v7_12 = 0;
                                                                }
                                                                Object v7_14 = v7_12.getKeywords();
                                                                boolean v9_12 = new java.util.ArrayList();
                                                                Object v7_15 = v7_14.iterator();
                                                                while (v7_15.hasNext()) {
                                                                    boolean v11_19 = v7_15.next();
                                                                    boolean v14_7 = ((String) v11_19);
                                                                    int v23_1 = v3_5;
                                                                    int v24_2 = v7_15;
                                                                    if ((v14_7.length() > 0) && (kotlin.text.StringsKt.contains$default(v2_3, v14_7, 0, 2, 0))) {
                                                                        v9_12.add(v11_19);
                                                                    }
                                                                    v3_5 = v23_1;
                                                                    v7_15 = v24_2;
                                                                }
                                                                v23_0 = v3_5;
                                                                Object v7_17 = 2;
                                                                int v15_7 = 0;
                                                                if (!v9_12.isEmpty()) {
                                                                    boolean v9_13 = kotlin.collections.CollectionsKt.joinToString$default(v9_12, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3, com.yunke.helper.script.TokerTiktokVideoScript.B)) {
                                                                        com.yunke.helper.script.TokerTiktokVideoScript.B = v2_3;
                                                                        boolean v11_11 = new StringBuilder();
                                                                        v11_11.append("匹配到筛选词 ");
                                                                        v11_11.append(v9_13);
                                                                        v0 = v0.n0(v11_11.toString());
                                                                    }
                                                                    boolean v9_16 = v10_0.listIterator(v10_0.size());
                                                                    while (v9_16.hasPrevious()) {
                                                                        boolean v11_13 = v9_16.previous();
                                                                        boolean v14_2 = ((com.yunke.repository.model.TokerContactsModel) v11_13);
                                                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v14_2.getNickName(), v6_3)) && (kotlin.jvm.internal.Intrinsics.areEqual(v14_2.getComment(), v2_3))) {
                                                                        }
                                                                        if (((com.yunke.repository.model.TokerContactsModel) v11_13) == null) {
                                                                            int v6_8 = v38_7;
                                                                            long v2_8 = v42_1;
                                                                            com.yunke.rpa.uni.UiObject v1_1 = ((com.yunke.rpa.uni.UiObject) v6_8.get(v2_8));
                                                                            boolean v72;
                                                                            int v71;
                                                                            int v75;
                                                                            StringBuilder v8_3;
                                                                            int v78;
                                                                            com.yunke.repository.model.TokerContactsModel v12_0;
                                                                            int v77;
                                                                            com.yunke.rpa.uni.UiObject v74;
                                                                            int v16_1;
                                                                            boolean v14_4;
                                                                            boolean v11_16;
                                                                            int v76_0;
                                                                            com.yunke.repository.model.TokerExecuteVideoModel v73_0;
                                                                            if (v1_1 == null) {
                                                                                v14_4 = v15_7;
                                                                                v78 = v16_0;
                                                                                v73_0 = v17;
                                                                                v72 = v18_1;
                                                                                v77 = v19_8;
                                                                                v76_0 = v20_7;
                                                                                v75 = v21_0;
                                                                                v74 = v26_4;
                                                                                v15_9 = v28_2;
                                                                                int v13_0 = v36_2;
                                                                                v8_3 = v37_1;
                                                                                v71 = "TextView";
                                                                                v11_16 = 0;
                                                                                v16_1 = v12_16;
                                                                                v12_0 = v7_17;
                                                                                com.yunke.rpa.uni.UiObject v1_2 = com.yunke.helper.script.Script.a;
                                                                                int v3_6 = v1_2.n();
                                                                                int v4_0 = v6_8.size();
                                                                                int v5_2 = new StringBuilder();
                                                                                v5_2.append(v58_3);
                                                                                v5_2.append(v2_8);
                                                                                v5_2.append(" size=");
                                                                                v5_2.append(v4_0);
                                                                                com.yunke.util.j.a(v3_6, v5_2.toString());
                                                                                if (v2_8 != (v6_8.size() - 1)) {
                                                                                    v5_3 = v33_0;
                                                                                } else {
                                                                                    com.yunke.rpa.uni.UiObject v1_3 = v1_2.n();
                                                                                    long v2_9 = com.yunke.rpa.uni.UiObject.E0(v13_0, 0, 0, v12_0, v14_4);
                                                                                    int v3_10 = new StringBuilder();
                                                                                    v3_10.append(v47_2);
                                                                                    v3_10.append(v2_9);
                                                                                    com.yunke.util.j.a(v1_3, v3_10.toString());
                                                                                    v5_3 = 1;
                                                                                }
                                                                            } else {
                                                                                v14_4 = v15_7;
                                                                                v78 = v16_0;
                                                                                v73_0 = v17;
                                                                                v72 = v18_1;
                                                                                v77 = v19_8;
                                                                                v76_0 = v20_7;
                                                                                v75 = v21_0;
                                                                                v74 = v26_4;
                                                                                v15_9 = v28_2;
                                                                                int v13_1 = v36_2;
                                                                                v8_3 = v37_1;
                                                                                v71 = "TextView";
                                                                                v11_16 = 0;
                                                                                v16_1 = v12_16;
                                                                                v12_0 = v7_17;
                                                                                com.yunke.rpa.uni.UiObject v1_4 = com.yunke.helper.script.TokerTiktokVideoScript.n(v0, v1_1, p98.getTitle(), 0, 0, 0, 28, 0);
                                                                                if (!v0.p()) {
                                                                                    int v5_5;
                                                                                    long v2_13 = com.yunke.helper.script.Script.a;
                                                                                    int v3_12 = v2_13.n();
                                                                                    if (v1_4 != null) {
                                                                                        v5_5 = 0;
                                                                                    } else {
                                                                                        v5_5 = 1;
                                                                                    }
                                                                                    int v4_5 = new StringBuilder();
                                                                                    v4_5.append("tiktokContactsModel ");
                                                                                    v4_5.append(v5_5);
                                                                                    com.yunke.util.j.a(v3_12, v4_5.toString());
                                                                                    if (v1_4 != null) {
                                                                                        if (v1_4.getCustomerType() == 0) {
                                                                                            ((com.yunke.repository.model.TokerExecuteVideoModel) v0.U().getVideos().get(v15_9)).getCustomers().add(v1_4);
                                                                                            v0 = v0.l0(((com.yunke.repository.model.TokerExecuteVideoModel) v0.U().getVideos().get(v15_9)), v1_4);
                                                                                        }
                                                                                        v10_0.add(v1_4);
                                                                                        com.yunke.rpa.uni.UiObject v1_5 = v2_13.n();
                                                                                        long v2_14 = com.yunke.rpa.uni.UiObject.E0(v13_1, 0, 0, v12_0, v14_4);
                                                                                        int v3_25 = new StringBuilder();
                                                                                        v3_25.append("checkComment11 scrollForward=");
                                                                                        v3_25.append(v2_14);
                                                                                        com.yunke.util.j.a(v1_5, v3_25.toString());
                                                                                    } else {
                                                                                        if (com.yunke.helper.script.TokerTiktokVideoScript.C) {
                                                                                            com.yunke.rpa.uni.UiObject v1_7 = v2_13.n();
                                                                                            long v2_16 = com.yunke.rpa.uni.UiObject.E0(v13_1, 0, 0, v12_0, v14_4);
                                                                                            int v3_27 = new StringBuilder();
                                                                                            v3_27.append("checkComment11 scrollForward=");
                                                                                            v3_27.append(v2_16);
                                                                                            com.yunke.util.j.a(v1_7, v3_27.toString());
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            }
                                                                            com.yunke.rpa.uni.UiObject v1_8 = com.yunke.rpa.api.By.a;
                                                                            int v3_28 = v71;
                                                                            long v2_20 = com.yunke.rpa.uni.BySelector.Q(v1_8.q(v3_28).n0(v40_2), 0, 1, v14_4);
                                                                            v13_2 = v72;
                                                                            boolean v9_22 = com.yunke.rpa.uni.BySelector.Q(v1_8.q(v3_28).n0(v13_2), 0, 1, v14_4);
                                                                            if ((!v9_22) || (v2_20 == 0)) {
                                                                                long v2_21 = v73_0;
                                                                                boolean v11_17 = v74;
                                                                                boolean v9_25 = com.yunke.rpa.uni.BySelector.Q(v1_8.q(v2_21).n0(v11_17), 0, 1, v14_4);
                                                                                int v3_29 = v75;
                                                                                if ((com.yunke.rpa.uni.BySelector.Q(v1_8.q(v3_28).n0(v3_29), 0, 1, v14_4) == null) && (!v9_25)) {
                                                                                    int v6_13;
                                                                                    com.yunke.rpa.uni.UiObject v1_13 = v0.o();
                                                                                    if (!v10_0.isEmpty()) {
                                                                                        int v4_10 = v10_0.iterator();
                                                                                        v6_13 = 0;
                                                                                        while (v4_10.hasNext()) {
                                                                                            if (((com.yunke.repository.model.TokerContactsModel) v4_10.next()).getCustomerType() == 0) {
                                                                                                v6_13++;
                                                                                                if (v6_13 < 0) {
                                                                                                    kotlin.collections.CollectionsKt.throwCountOverflow();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        v6_13 = 0;
                                                                                    }
                                                                                    int v4_12 = com.yunke.helper.script.Script.a.n();
                                                                                    Object v7_29 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                                    if (v7_29 == null) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                        v7_29 = v14_4;
                                                                                    }
                                                                                    Object v7_30 = v7_29.getFollowMax();
                                                                                    boolean v9_27 = new StringBuilder();
                                                                                    com.yunke.repository.model.TokerContactsModel v12_1 = v76_0;
                                                                                    v9_27.append(v12_1);
                                                                                    v9_27.append(v7_30);
                                                                                    Object v7_31 = v77;
                                                                                    v9_27.append(v7_31);
                                                                                    v9_27.append(v1_13);
                                                                                    v9_27.append(v8_3);
                                                                                    com.yunke.util.j.a(v4_12, v9_27.toString());
                                                                                    if (!v0.H((v1_13 + v6_13))) {
                                                                                        v1_17 = v78;
                                                                                        v0 = v0.n0(v1_17);
                                                                                        v24_0 = 0;
                                                                                        int v19_0 = v7_31;
                                                                                        com.yunke.rpa.api.By.a.P0(1500);
                                                                                        v21_0 = v3_29;
                                                                                        v9_29 = v10_0;
                                                                                        v4_14 = v11_17;
                                                                                        v14_5 = v12_1;
                                                                                        v26_0 = v25_0;
                                                                                        v27_2 = 1;
                                                                                        v11_18 = v8_3;
                                                                                        v8_7 = v19_0;
                                                                                        v19_1 = v16_1;
                                                                                        v7_32 = v2_21;
                                                                                    } else {
                                                                                        com.yunke.rpa.uni.UiObject v1_19 = com.yunke.rpa.api.By.a;
                                                                                        com.yunke.rpa.api.By.h(v1_19, 0, 0, 2, v14_4);
                                                                                        v1_19.P0(1000);
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                com.yunke.rpa.uni.UiObject.s0(v9_22, v11_16, v11_16, v12_0, v14_4);
                                                                                v1_8.P0(1000);
                                                                                return 1;
                                                                            }
                                                                        }
                                                                    }
                                                                    v11_13 = 0;
                                                                }
                                                                v6_6 = v38_7;
                                                                v2_6 = v42_1;
                                                            }
                                                            v29_2 = v2_6;
                                                            v7_18 = (v2_6 + 1);
                                                            v3_5 = v23_0;
                                                            v9_17 = v32;
                                                            v11_15 = v40_2;
                                                            v15_8 = v47_2;
                                                            v40_0 = v58_3;
                                                            v2_7 = v59_0;
                                                            v14_3 = v60_0;
                                                            v47_0 = v6_6;
                                                            v6_7 = v35_2;
                                                        }
                                                    }
                                                    v15_0 = ((String) v7_1.get(1));
                                                } else {
                                                    if (v9_2 == 5) {
                                                        String v22_3 = ((String) v7_1.get(2));
                                                        v7_1.get(3);
                                                        v59_0 = v2_116;
                                                        v60_0 = v14_3;
                                                        v15_0 = v22_3;
                                                    } else {
                                                        if (v9_2 == 6) {
                                                            v15_0 = ((String) v7_1.get(3));
                                                            v7_1.get(4);
                                                            v59_0 = v2_116;
                                                            v60_0 = v14_3;
                                                        } else {
                                                            v59_0 = v2_116;
                                                            v60_0 = v14_3;
                                                            v15_0 = "";
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            return 0;
                                        }
                                    }
                                    v23_0 = v3_5;
                                    v32 = v9_17;
                                    v58_3 = v40_0;
                                    v6_8 = v47_0;
                                    v7_17 = 2;
                                    v40_2 = v11_15;
                                    v47_2 = v15_8;
                                    v15_7 = 0;
                                    v1_1 = 0;
                                    v2_8 = v29_2;
                                } else {
                                    v23_0 = v3_5;
                                    v32 = v9_17;
                                    String v60_1 = "----commentMatcheCount";
                                    int v88 = v16_0;
                                    String v85 = v17;
                                    String v84 = v18_1;
                                    String v87 = v19_8;
                                    String v86 = v21_0;
                                    boolean v11_23 = v26_4;
                                    int v15_12 = v28_2;
                                    Object v7_35 = v36_2;
                                    int v6_18 = v37_1;
                                    boolean v9_32 = "tiktokContactsModel ";
                                    int v16_2 = v12_16;
                                    com.yunke.repository.model.TokerContactsModel v12_2 = v20_7;
                                    if ((v2_37 != 0) && (!v2_37.isEmpty())) {
                                        com.yunke.util.j.a(v29_6.n(), "commentFrameArrayNodeNew进入");
                                        int v3_34 = com.yunke.helper.script.TokerTiktokVideoScript.c;
                                        com.yunke.helper.script.TokerTiktokVideoScript.c = (v2_37.size() + v3_34);
                                        boolean v14_12 = v2_37.size();
                                        int v19_2 = v3_34;
                                        int v3_35 = 0;
                                        com.yunke.repository.model.TokerContactsModel v20_0 = 0;
                                        while (v3_35 < v14_12) {
                                            if (!v0.p()) {
                                                String v39_0;
                                                Object v7_39;
                                                int v21_1 = v14_12;
                                                boolean v14_13 = (v19_2 + 1);
                                                int v37_0 = v6_18;
                                                int v76_1 = v12_2;
                                                com.yunke.helper.script.Script v26_1 = v11_23;
                                                int v6_23 = ((com.yunke.rpa.uni.UiObject) v2_37.get(v3_35)).I(com.yunke.rpa.api.By.a.q(v32).w0(1));
                                                boolean v11_27 = com.yunke.helper.script.Script.a.n();
                                                com.yunke.repository.model.TokerContactsModel v12_6 = v6_23.size();
                                                int v28_0 = v15_12;
                                                int v15_14 = new StringBuilder();
                                                StringBuilder v36_0 = v7_35;
                                                Object v7_36 = v25_0;
                                                v15_14.append(v7_36);
                                                v15_14.append(v12_6);
                                                com.yunke.util.j.a(v11_27, v15_14.toString());
                                                if ((!v6_23.isEmpty()) && (v6_23.size() > 2)) {
                                                    int v6_27;
                                                    boolean v11_30 = new kotlin.jvm.functions.Function1[2];
                                                    v11_30[0] = com.yunke.helper.script.TokerTiktokVideoScript$c.a;
                                                    v11_30[1] = com.yunke.helper.script.TokerTiktokVideoScript$d.a;
                                                    boolean v11_32 = kotlin.collections.CollectionsKt.sortedWith(v6_23, kotlin.comparisons.ComparisonsKt.compareBy(v11_30));
                                                    int v19_4 = v0.v(v6_23);
                                                    com.yunke.repository.model.TokerContactsModel v20_2 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v11_32));
                                                    if (v11_32.size() <= 2) {
                                                        v6_27 = 0;
                                                    } else {
                                                        v6_27 = ((com.yunke.rpa.uni.UiObject) v11_32.get(1));
                                                    }
                                                    boolean v11_33;
                                                    if (v20_2 == null) {
                                                        v11_33 = "";
                                                    } else {
                                                        v11_33 = v20_2.Q0();
                                                        if (!v11_33) {
                                                        }
                                                    }
                                                    int v6_29;
                                                    if (v6_27 == 0) {
                                                        v6_29 = "";
                                                    } else {
                                                        v6_29 = v6_27.Q0();
                                                        if (v6_29 == 0) {
                                                        }
                                                    }
                                                    com.yunke.repository.model.TokerContactsModel v12_13;
                                                    if (v19_4 == 0) {
                                                        v12_13 = "";
                                                    } else {
                                                        v12_13 = v19_4.Q0();
                                                        if (v12_13 == null) {
                                                        }
                                                    }
                                                    int v19_5 = kotlin.collections.CollectionsKt.listOf(new String[] {v11_33, v6_29, v12_13}));
                                                    int v15_20 = new java.util.ArrayList();
                                                    int v19_6 = v19_5.iterator();
                                                    while (v19_6.hasNext()) {
                                                        String v25_1 = v7_36;
                                                        Object v7_58 = v19_6.next();
                                                        if (((String) v7_58).length() > 0) {
                                                            v15_20.add(v7_58);
                                                        }
                                                        v7_36 = v25_1;
                                                    }
                                                    v25_0 = v7_36;
                                                    Object v7_37 = kotlin.collections.CollectionsKt.joinToString$default(v15_20, ",", 0, 0, 0, 0, 0, 62, 0);
                                                    v0 = v0.q0(v7_37);
                                                    int v19_7 = com.yunke.helper.script.Script.a;
                                                    int v15_22 = v19_7.n();
                                                    v39_0 = v9_32;
                                                    boolean v9_33 = ((com.yunke.rpa.uni.UiObject) v2_37.get(v3_35)).R0();
                                                    long v30_0 = v2_37;
                                                    int v29_3 = v3_35;
                                                    int v3_38 = new StringBuilder();
                                                    com.yunke.repository.model.TokerContactsModel v20_6 = v11_33;
                                                    boolean v11_34 = v16_2;
                                                    v3_38.append(v11_34);
                                                    v3_38.append(v9_33);
                                                    v3_38.append(" desc=");
                                                    v3_38.append(v7_37);
                                                    v3_38.append("--number");
                                                    v3_38.append(v14_13);
                                                    v7_39 = v60_1;
                                                    v3_38.append(v7_39);
                                                    v3_38.append(com.yunke.helper.script.TokerTiktokVideoScript.c);
                                                    com.yunke.util.j.a(v15_22, v3_38.toString());
                                                    long v2_26 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                    if (v2_26 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v2_26 = 0;
                                                    }
                                                    long v2_28 = v0.q(v2_26.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v12_13));
                                                    int v3_41 = v19_7.n();
                                                    boolean v9_35 = new StringBuilder();
                                                    v9_35.append("checkComment time=");
                                                    v9_35.append(v12_13);
                                                    v9_35.append("  timeState=");
                                                    v9_35.append(v2_28);
                                                    com.yunke.util.j.a(v3_41, v9_35.toString());
                                                    if (v2_28 == 0) {
                                                        v19_1 = v11_34;
                                                    } else {
                                                        long v2_29 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                        if (v2_29 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                            v2_29 = 0;
                                                        }
                                                        long v2_30 = v2_29.getKeywords();
                                                        int v3_43 = new java.util.ArrayList();
                                                        long v2_31 = v2_30.iterator();
                                                        while (v2_31.hasNext()) {
                                                            int v19_9;
                                                            int v31_1;
                                                            int v16_5;
                                                            boolean v9_48 = v2_31.next();
                                                            int v15_25 = ((String) v9_48);
                                                            if (v15_25.length() <= 0) {
                                                                v16_5 = v2_31;
                                                                v19_9 = v11_34;
                                                                v31_1 = v12_13;
                                                            } else {
                                                                v16_5 = v2_31;
                                                                v19_9 = v11_34;
                                                                v31_1 = v12_13;
                                                                if (kotlin.text.StringsKt.contains$default(v6_29, v15_25, 0, 2, 0)) {
                                                                    v3_43.add(v9_48);
                                                                }
                                                            }
                                                            v2_31 = v16_5;
                                                            v11_34 = v19_9;
                                                            v12_13 = v31_1;
                                                        }
                                                        v19_1 = v11_34;
                                                        int v31_0 = v12_13;
                                                        if (!v3_43.isEmpty()) {
                                                            long v2_33 = kotlin.collections.CollectionsKt.joinToString$default(v3_43, ",", 0, 0, 0, 0, 0, 62, 0);
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_29, com.yunke.helper.script.TokerTiktokVideoScript.B)) {
                                                                com.yunke.helper.script.TokerTiktokVideoScript.B = v6_29;
                                                                int v3_47 = new StringBuilder();
                                                                v3_47.append("匹配到筛选词 ");
                                                                v3_47.append(v2_33);
                                                                v0 = v0.n0(v3_47.toString());
                                                            }
                                                            long v2_36 = v10_0.listIterator(v10_0.size());
                                                            while (v2_36.hasPrevious()) {
                                                                int v3_49 = v2_36.previous();
                                                                boolean v9_39 = ((com.yunke.repository.model.TokerContactsModel) v3_49);
                                                                com.yunke.repository.model.TokerContactsModel v12_14 = v20_6;
                                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_39.getNickName(), v12_14)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v9_39.getComment(), v6_29))) {
                                                                    v20_6 = v12_14;
                                                                }
                                                                if (((com.yunke.repository.model.TokerContactsModel) v3_49) == null) {
                                                                    int v3_36 = v29_3;
                                                                    v2_37 = v30_0;
                                                                    com.yunke.rpa.uni.UiObject v1_20 = ((com.yunke.rpa.uni.UiObject) v2_37.get(v3_36));
                                                                    int v4_15 = v6_29;
                                                                    v49 = v12_14;
                                                                    int v5_9 = v31_0;
                                                                    int v6_30;
                                                                    if (v1_20 == null) {
                                                                        v15_9 = v28_0;
                                                                        Object v7_42 = v36_0;
                                                                        v6_30 = "TextView";
                                                                        com.yunke.rpa.uni.UiObject v1_22 = com.yunke.helper.script.Script.a;
                                                                        int v4_16 = v1_22.n();
                                                                        int v5_14 = v47_0.size();
                                                                        StringBuilder v8_11 = new StringBuilder();
                                                                        v8_11.append("checkComment forIndex=");
                                                                        v8_11.append(v3_36);
                                                                        v8_11.append(" size=");
                                                                        v8_11.append(v5_14);
                                                                        com.yunke.util.j.a(v4_16, v8_11.toString());
                                                                        if (v3_36 != (v2_37.size() - 1)) {
                                                                            v5_3 = v33_0;
                                                                        } else {
                                                                            com.yunke.rpa.uni.UiObject v1_23 = v1_22.n();
                                                                            int v3_51 = com.yunke.rpa.uni.UiObject.E0(v7_42, 0, 0, 2, 0);
                                                                            long v2_42 = new StringBuilder();
                                                                            v2_42.append("checkComment scrollForward=");
                                                                            v2_42.append(v3_51);
                                                                            com.yunke.util.j.a(v1_23, v2_42.toString());
                                                                            v5_3 = 1;
                                                                        }
                                                                    } else {
                                                                        v6_30 = "TextView";
                                                                        com.yunke.rpa.uni.UiObject v1_24 = v0.m(v1_20, p98.getTitle(), v49, v4_15, v5_9);
                                                                        if (!v0.p()) {
                                                                            int v5_18;
                                                                            long v2_46 = com.yunke.helper.script.Script.a;
                                                                            int v3_53 = v2_46.n();
                                                                            if (v1_24 != null) {
                                                                                v5_18 = 0;
                                                                            } else {
                                                                                v5_18 = 1;
                                                                            }
                                                                            int v4_19 = new StringBuilder();
                                                                            v4_19.append(v39_0);
                                                                            v4_19.append(v5_18);
                                                                            com.yunke.util.j.a(v3_53, v4_19.toString());
                                                                            if (v1_24 != null) {
                                                                                Object v7_43 = v36_0;
                                                                                if (v1_24.getCustomerType() != 0) {
                                                                                    v15_9 = v28_0;
                                                                                } else {
                                                                                    v15_9 = v28_0;
                                                                                    ((com.yunke.repository.model.TokerExecuteVideoModel) v0.U().getVideos().get(v15_9)).getCustomers().add(v1_24);
                                                                                    v0 = v0.l0(((com.yunke.repository.model.TokerExecuteVideoModel) v0.U().getVideos().get(v15_9)), v1_24);
                                                                                }
                                                                                v10_0.add(v1_24);
                                                                                com.yunke.rpa.uni.UiObject v1_25 = v2_46.n();
                                                                                int v3_64 = com.yunke.rpa.uni.UiObject.E0(v7_43, 0, 0, 2, 0);
                                                                                long v2_49 = new StringBuilder();
                                                                                v2_49.append("checkComment11 scrollForward=");
                                                                                v2_49.append(v3_64);
                                                                                com.yunke.util.j.a(v1_25, v2_49.toString());
                                                                            } else {
                                                                                if (com.yunke.helper.script.TokerTiktokVideoScript.C) {
                                                                                    com.yunke.rpa.uni.UiObject v1_27 = v2_46.n();
                                                                                    long v2_51 = com.yunke.rpa.uni.UiObject.E0(v36_0, 0, 0, 2, 0);
                                                                                    int v3_67 = new StringBuilder();
                                                                                    v3_67.append("checkComment11 scrollForward=");
                                                                                    v3_67.append(v2_51);
                                                                                    com.yunke.util.j.a(v1_27, v3_67.toString());
                                                                                    v15_9 = v28_0;
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    }
                                                                    com.yunke.rpa.uni.UiObject v1_28 = com.yunke.rpa.api.By.a;
                                                                    long v2_55 = com.yunke.rpa.uni.BySelector.Q(v1_28.q(v6_30).n0("已折叠部分评论"), 0, 1, 0);
                                                                    boolean v9_46 = v84;
                                                                    Object v7_47 = com.yunke.rpa.uni.BySelector.Q(v1_28.q(v6_30).n0(v9_46), 0, 1, 0);
                                                                    if ((v7_47 == null) || (v2_55 == 0)) {
                                                                        long v2_56 = v85;
                                                                        int v13_3 = v26_1;
                                                                        Object v7_50 = com.yunke.rpa.uni.BySelector.Q(v1_28.q(v2_56).n0(v13_3), 0, 1, 0);
                                                                        int v6_31 = v86;
                                                                        if ((com.yunke.rpa.uni.BySelector.Q(v1_28.q(v6_30).n0(v6_31), 0, 1, 0) == null) && (v7_50 == null)) {
                                                                            int v4_21;
                                                                            com.yunke.rpa.uni.UiObject v1_32 = v0.o();
                                                                            if (!v10_0.isEmpty()) {
                                                                                int v3_71 = v10_0.iterator();
                                                                                v4_21 = 0;
                                                                                while (v3_71.hasNext()) {
                                                                                    if (((com.yunke.repository.model.TokerContactsModel) v3_71.next()).getCustomerType() == 0) {
                                                                                        v4_21++;
                                                                                        if (v4_21 < 0) {
                                                                                            kotlin.collections.CollectionsKt.throwCountOverflow();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v4_21 = 0;
                                                                            }
                                                                            int v3_73 = com.yunke.helper.script.Script.a.n();
                                                                            Object v7_55 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                            if (v7_55 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                v7_55 = 0;
                                                                            }
                                                                            Object v7_56 = v7_55.getFollowMax();
                                                                            StringBuilder v8_16 = new StringBuilder();
                                                                            v14_5 = v76_1;
                                                                            v8_16.append(v14_5);
                                                                            v8_16.append(v7_56);
                                                                            Object v7_57 = v87;
                                                                            v8_16.append(v7_57);
                                                                            v8_16.append(v1_32);
                                                                            v11_18 = v37_0;
                                                                            v8_16.append(v11_18);
                                                                            com.yunke.util.j.a(v3_73, v8_16.toString());
                                                                            if (!v0.H((v1_32 + v4_21))) {
                                                                                com.yunke.rpa.uni.UiObject v1_35 = v88;
                                                                                v0 = v0.n0(v1_35);
                                                                                int v16_3 = v1_35;
                                                                                com.yunke.repository.model.TokerExecuteVideoModel v73_1 = v2_56;
                                                                                com.yunke.rpa.api.By.a.P0(1500);
                                                                                v24_0 = 0;
                                                                                v21_0 = v6_31;
                                                                                v8_7 = v7_57;
                                                                                v4_14 = v13_3;
                                                                                v26_0 = v25_0;
                                                                                v7_32 = v73_1;
                                                                                v27_2 = 1;
                                                                                v13_2 = v9_46;
                                                                                v9_29 = v10_0;
                                                                                v1_17 = v16_3;
                                                                            } else {
                                                                                com.yunke.rpa.uni.UiObject v1_38 = com.yunke.rpa.api.By.a;
                                                                                com.yunke.rpa.api.By.h(v1_38, 0, 0, 2, 0);
                                                                                v1_38.P0(1000);
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject.s0(v7_47, 0, 0, 2, 0);
                                                                        v1_28.P0(1000);
                                                                        return 1;
                                                                    }
                                                                }
                                                            }
                                                            v12_14 = v20_6;
                                                            v3_49 = 0;
                                                        }
                                                    }
                                                    v3_35 = v29_3;
                                                    v2_37 = v30_0;
                                                } else {
                                                    v25_0 = v7_36;
                                                    v39_0 = v9_32;
                                                    v19_1 = v16_2;
                                                    v7_39 = v60_1;
                                                }
                                                v20_0 = v3_35;
                                                v3_35++;
                                                v60_1 = v7_39;
                                                v16_2 = v19_1;
                                                v11_23 = v26_1;
                                                v15_12 = v28_0;
                                                v7_35 = v36_0;
                                                v6_18 = v37_0;
                                                v9_32 = v39_0;
                                                v12_2 = v76_1;
                                                v19_2 = v14_13;
                                                v14_12 = v21_1;
                                            } else {
                                                return 0;
                                            }
                                        }
                                        v37_0 = v6_18;
                                        v36_0 = v7_35;
                                        v39_0 = v9_32;
                                        v26_1 = v11_23;
                                        v76_1 = v12_2;
                                        v28_0 = v15_12;
                                        v19_1 = v16_2;
                                        v3_36 = v20_0;
                                        v4_15 = "";
                                        v5_9 = "";
                                        v1_20 = 0;
                                    } else {
                                        com.yunke.util.j.a(v29_6.n(), v43);
                                        return 0;
                                    }
                                }
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        v0.n0("时间够了，进入下一个视频");
                        return v24_0;
                    }
                } else {
                    return v24_0;
                }
            } else {
                return v24_0;
            }
        }
    }

    private final void l0(com.yunke.repository.model.TokerExecuteVideoModel p18, com.yunke.repository.model.TokerContactsModel p19)
    {
        int v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        int v0_5;
        if (v0_0.getFollowMax() >= com.yunke.helper.script.TokerTiktokVideoScript.k.size()) {
            v0_5 = com.yunke.helper.script.TokerTiktokVideoScript.k.size();
        } else {
            int v0_6 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v0_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_6 = 0;
            }
            v0_5 = v0_6.getFollowMax();
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.TokerTiktokVideoScript.n)) {
            com.yunke.repository.model.TiktokTaskConfigModel v3_5 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v3_5 = 0;
            }
            if (v3_5.getTodayMatch() > 0) {
                com.yunke.repository.model.TiktokTaskConfigModel v3_7 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v3_7 != null) {
                    v1_0 = v3_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                v0_5 += v1_0.getTodayMatch();
            }
        }
        int v1_4 = new com.yunke.repository.model.TokerLogModel(0, 0, 0, 0, 15, 0);
        String v2_2 = com.yunke.helper.script.TokerTiktokVideoScript.a;
        v1_4.setExecuteId(v2_2.U().getExecuteId());
        v1_4.setExecuteUser(v2_2.U().getExecuteUser());
        v1_4.setTodayMatch(v0_5);
        String v2_5 = v1_4.getVideos();
        com.yunke.repository.model.TiktokTaskConfigModel v3_12 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v3_12.setUrl(p18.getUrl());
        v3_12.setAuthor(p18.getAuthor());
        v3_12.setTitle(p18.getTitle());
        v3_12.setLookCommentNumber(v0_5);
        v3_12.getCustomers().add(p19);
        v2_5.add(v3_12);
        int v0_11 = com.yunke.common.net.d.witchNewWxz().q(v1_4).execute();
        String v2_7 = com.yunke.helper.script.Script.a.n();
        int v1_5 = com.blankj.utilcode.util.k0.v(v1_4);
        int v0_2 = com.yunke.util.GsonUtils.a.d(v0_11.body());
        com.yunke.repository.model.TiktokTaskConfigModel v3_2 = new StringBuilder();
        v3_2.append("提交单个记录task result ");
        v3_2.append(v1_5);
        v3_2.append("----");
        v3_2.append(v0_2);
        com.yunke.util.j.a(v2_7, v3_2.toString());
        return;
    }

    private final void m0(String p4, boolean p5)
    {
        android.app.Application v5_1;
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("---getResult--result:");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        Class v1_0 = 3;
        if ((!this.p()) && (p5 != null)) {
            v5_1 = 3;
        } else {
            v5_1 = -1;
        }
        if (!com.yunke.helper.script.TokerTiktokVideoScript.F) {
            v1_0 = v5_1;
        }
        android.app.Application v4_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v1_0));
        android.content.Intent v0_7 = new android.content.Intent();
        v0_7.putExtra("type", 2);
        v0_7.putExtra("body", v4_3);
        v0_7.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_7);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerContactsModel n(com.yunke.helper.script.TokerTiktokVideoScript p1, com.yunke.rpa.uni.UiObject p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        if ((p7 & 16) != 0) {
            p6 = "";
        }
        return p1.m(p2, p3, p4, p5, p6);
    }

    private final void n0(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.TokerTiktokVideoScript.D) > 1000) {
            com.yunke.helper.script.TokerTiktokVideoScript.D = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final int o()
    {
        int v1 = 0;
        if (this.U() != null) {
            java.util.Iterator v0_7 = this.U();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            if (v0_7.getVideos().size() > 0) {
                java.util.Iterator v0_2 = this.U();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                java.util.Iterator v0_3 = v0_2.getVideos();
                java.util.ArrayList v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
                java.util.Iterator v0_4 = v0_3.iterator();
                while (v0_4.hasNext()) {
                    v1 += ((com.yunke.repository.model.TokerExecuteVideoModel) v0_4.next()).getCustomers().size();
                    v2_1.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        java.util.Iterator v0_6 = com.yunke.helper.script.Script.a.n();
        java.util.ArrayList v2_3 = new StringBuilder();
        v2_3.append("checkCount count=");
        v2_3.append(v1);
        com.yunke.util.j.a(v0_6, v2_3.toString());
        return v1;
    }

    private final void o0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_3);
        v2_1.append("任务");
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean p()
    {
        if (!com.yunke.helper.script.TokerTiktokVideoScript.r) {
            if (!com.yunke.helper.script.TokerTiktokVideoScript.I) {
                if (!com.yunke.helper.script.TokerTiktokVideoScript.F) {
                    if (com.yunke.helper.script.TokerTiktokVideoScript.p) {
                        int v2_1 = (System.currentTimeMillis() / ((long) 60000));
                        if ((com.yunke.util.TaskAutoManager.a.n("key_auto_task_queue_wx")) || ((v2_1 - (com.yunke.helper.script.TokerTiktokVideoScript.q / ((long) 60000))) > 40)) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "自动任务到时间中断");
                            com.yunke.helper.script.TokerTiktokVideoScript.F = 1;
                            if (com.yunke.helper.script.TokerTiktokVideoScript.n.length() > 0) {
                                this.m0(com.yunke.helper.script.TokerTiktokVideoScript.n, 1);
                            }
                            com.yunke.helper.script.TokerTiktokVideoScript.E = (com.yunke.helper.script.TokerTiktokVideoScript.E + 1);
                            return 1;
                        }
                    }
                    int v2_5;
                    String v0_5 = com.yunke.helper.script.Script.a;
                    if ((!v0_5.h()) && (v0_5.o())) {
                        v2_5 = 0;
                    } else {
                        v2_5 = 1;
                    }
                    if (v2_5 != 0) {
                        String v3_0 = com.yunke.helper.script.TokerTiktokVideoScript.E;
                        if (v3_0 == null) {
                            com.yunke.helper.script.TokerTiktokVideoScript.E = (v3_0 + 1);
                            com.yunke.util.j.a(v0_5.n(), "任务主动中断");
                            if (com.yunke.helper.script.TokerTiktokVideoScript.n.length() > 0) {
                                this.m0(com.yunke.helper.script.TokerTiktokVideoScript.n, 1);
                            }
                        }
                    }
                    return v2_5;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean p0()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.W(v0_0.getReplyFrequency());
    }

    private final boolean q(int p7, String p8)
    {
        com.yunke.rpa.api.By.a.P0(1000);
        long v0_2 = com.blankj.utilcode.util.p1.Y(com.blankj.utilcode.util.p1.M(), p8, 86400000);
        int v3 = 1;
        if (p7 != -1) {
            if (p7 <= 5) {
                if (((p7 == null) && (v0_2 < 8)) || (((p7 == 1) && (v0_2 < 16)) || (((p7 == 2) && (v0_2 < 31)) || ((p7 == 3) && (v0_2 < 91))))) {
                    long v2_9 = com.yunke.helper.script.Script.a.n();
                    long v4_6 = new StringBuilder();
                    v4_6.append("时间判断=");
                    v4_6.append(p8);
                    v4_6.append("  diff=");
                    v4_6.append(v0_2);
                    v4_6.append("--type=");
                    v4_6.append(p7);
                    v4_6.append("--checkTime=");
                    v4_6.append(v3);
                    com.yunke.util.j.a(v2_9, v4_6.toString());
                    return v3;
                }
            } else {
                if (v0_2 < ((long) p7)) {
                    v2_9 = com.yunke.helper.script.Script.a.n();
                    v4_6 = new StringBuilder();
                    v4_6.append("时间判断=");
                    v4_6.append(p8);
                    v4_6.append("  diff=");
                    v4_6.append(v0_2);
                    v4_6.append("--type=");
                    v4_6.append(p7);
                    v4_6.append("--checkTime=");
                    v4_6.append(v3);
                    com.yunke.util.j.a(v2_9, v4_6.toString());
                    return v3;
                }
            }
            v3 = 0;
        }
        v2_9 = com.yunke.helper.script.Script.a.n();
        v4_6 = new StringBuilder();
        v4_6.append("时间判断=");
        v4_6.append(p8);
        v4_6.append("  diff=");
        v4_6.append(v0_2);
        v4_6.append("--type=");
        v4_6.append(p7);
        v4_6.append("--checkTime=");
        v4_6.append(v3);
        com.yunke.util.j.a(v2_9, v4_6.toString());
        return v3;
    }

    private final void q0(String p5)
    {
        if (!com.yunke.helper.script.TokerTiktokVideoScript.k.contains(p5)) {
            com.yunke.helper.script.TokerTiktokVideoScript.k.add(p5);
            com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_1 = 0;
            }
            int v5_2 = ((((float) com.yunke.helper.script.TokerTiktokVideoScript.k.size()) / ((float) v0_1.getFollowMax())) * ((float) 100));
            com.yunke.helper.utils.WindowConsoleLogUtils v0_9 = com.yunke.helper.script.Script.a.n();
            String v1_1 = com.yunke.helper.script.TokerTiktokVideoScript.k.size();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("查看过的评论添加");
            v2_1.append(v1_1);
            v2_1.append("---");
            v2_1.append(v5_2);
            com.yunke.util.j.a(v0_9, v2_1.toString());
            if (com.yunke.helper.script.TokerTiktokVideoScript.A != v5_2) {
                com.yunke.helper.script.TokerTiktokVideoScript.A = v5_2;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().i("", ((int) v5_2));
            } else {
                return;
            }
        }
        return;
    }

    private final boolean r(com.yunke.repository.db.table.AppInstanceModel p33)
    {
        void v0_0 = this;
        while (!v0_0.p()) {
            if (v0_0.a0()) {
                String v2_0;
                if (p33 == null) {
                    v2_0 = -1;
                } else {
                    v2_0 = p33.getIndex();
                }
                String v2_1 = v0_0.w(v2_0, p33);
                if (!v0_0.p()) {
                    if (v2_1 == null) {
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.p()) {
                            String v2_8;
                            if (p33 == null) {
                                v2_8 = -1;
                            } else {
                                v2_8 = p33.getIndex();
                            }
                            v2_1 = v0_0.w(v2_8, p33);
                        } else {
                            v0_0.n0("未找到主界面...");
                            return 0;
                        }
                    }
                    if (v2_1 == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "判断是首页结束");
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
            long v13_6;
            com.yunke.helper.script.TokerTiktokVideoScript.i = System.currentTimeMillis();
            String v8_1 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            String v2_10 = com.yunke.rpa.api.By.a;
            int v6_22 = v2_10.S0("直播间").w0(1).P(1500);
            StringBuilder v7_4 = com.yunke.helper.script.Script.a;
            int v11_6 = v7_4.n();
            if (v6_22 == 0) {
                v13_6 = 0;
            } else {
                v13_6 = v6_22.Q0();
            }
            int v14_8 = new StringBuilder();
            v14_8.append("advNode！=null  liveNode !=null  liveNode text=");
            v14_8.append(v13_6);
            com.yunke.util.j.a(v11_6, v14_8.toString());
            if (v6_22 == 0) {
                if (!v0_0.p()) {
                    if (!com.yunke.helper.script.TokerTiktokVideoScript.g) {
                        v0_0.e0();
                    }
                    int v10_8;
                    com.yunke.helper.script.TokerTiktokVideoScript.g = 0;
                    int v6_32 = v2_10.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1).P(1500);
                    int v9_23 = v7_4.n();
                    if (v6_32 == 0) {
                        v10_8 = 0;
                    } else {
                        v10_8 = 1;
                    }
                    int v14_0;
                    if (v6_32 == 0) {
                        v14_0 = 0;
                    } else {
                        v14_0 = v6_32.Q0();
                    }
                    com.yunke.rpa.uni.UiObject v15_1 = new StringBuilder();
                    v15_1.append("titleNode ");
                    v15_1.append(v10_8);
                    v15_1.append("  text=");
                    v15_1.append(v14_0);
                    com.yunke.util.j.a(v9_23, v15_1.toString());
                    if (v6_32 != 0) {
                        int v6_0 = v6_32.Q0();
                        if (kotlin.text.StringsKt.contains$default(v6_0, "@", 0, 2, 0)) {
                            v6_0 = v6_0.substring(1);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "this as java.lang.String).substring(startIndex)");
                        }
                        com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                        int v10_3 = new StringBuilder();
                        v10_3.append("进入");
                        v10_3.append(v6_0);
                        v10_3.append("的视频");
                        void v0_1 = v0_0.n0(v10_3.toString());
                        com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                        v8_1.setAuthor(v6_0);
                        if (!com.yunke.helper.script.TokerProtectListManager.a.i(1, v6_0)) {
                            int v14_3;
                            long v3_9 = v2_10.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(1).P(1000);
                            if (v3_9 == 0) {
                                v14_3 = "";
                            } else {
                                String v20_0 = v3_9.Q0();
                                if (v20_0 != null) {
                                    v14_3 = v20_0;
                                }
                            }
                            int v22_0;
                            long v3_10;
                            com.yunke.rpa.uni.UiObject v15_2 = v7_4.n();
                            if (v3_9 == 0) {
                                v22_0 = 1;
                                v3_10 = 0;
                            } else {
                                v3_10 = 1;
                                v22_0 = 1;
                            }
                            int v5_1 = new StringBuilder();
                            v5_1.append("descNode ");
                            v5_1.append(v3_10);
                            v5_1.append("  text=");
                            v5_1.append(v14_3);
                            com.yunke.util.j.a(v15_2, v5_1.toString());
                            if (!kotlin.text.StringsKt.contains$default(v14_3, "广告", 0, 2, 0)) {
                                int v5_4;
                                if (v14_3.length() != 0) {
                                    v5_4 = 0;
                                } else {
                                    v5_4 = v22_0;
                                }
                                int v5_5;
                                if (v5_4 == 0) {
                                    v5_5 = v14_3;
                                } else {
                                    v5_5 = "暂无标题内容";
                                }
                                v8_1.setTitle(v5_5);
                                int v9_4 = new StringBuilder();
                                v9_4.append(v6_0);
                                v9_4.append(v5_5);
                                int v5_6 = v9_4.toString();
                                com.yunke.helper.script.TokerTiktokVideoScript.y = v6_0;
                                if (!kotlin.text.StringsKt.contains$default(v14_3, "广告", 0, 2, 0)) {
                                    if (com.yunke.helper.script.TokerTiktokVideoScript.h.contains(v5_6)) {
                                        com.yunke.helper.script.Script v24_0 = v7_4;
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_6, com.yunke.helper.script.TokerTiktokVideoScript.w)) {
                                            com.yunke.helper.script.TokerTiktokVideoScript.x = 0;
                                        } else {
                                            com.yunke.rpa.uni.UiObject v1_3 = com.yunke.helper.script.TokerTiktokVideoScript.x;
                                            if (v1_3 <= 10) {
                                                com.yunke.helper.script.TokerTiktokVideoScript.x = (v1_3 + 1);
                                            } else {
                                                com.yunke.helper.script.TokerTiktokVideoScript.o = 1;
                                                return 1;
                                            }
                                        }
                                        com.yunke.rpa.uni.UiObject v1_5 = v24_0.n();
                                        int v4_5 = new StringBuilder();
                                        v4_5.append(com.yunke.helper.script.TokerTiktokVideoScript.w);
                                        v4_5.append("---");
                                        v4_5.append(com.yunke.helper.script.TokerTiktokVideoScript.x);
                                        com.yunke.util.j.a(v1_5, v4_5.toString());
                                        void v0_2 = v0_1.t0();
                                        com.yunke.helper.script.TokerTiktokVideoScript.w = v5_6;
                                        v0_0 = v0_2.n0("视频浏览过，准备匹配下一条视频");
                                    } else {
                                        int v5_8;
                                        com.yunke.helper.script.TokerTiktokVideoScript.h.add(v5_6);
                                        int v4_7 = v22_0;
                                        long v3_21 = com.yunke.rpa.uni.BySelector.Q(v2_10.q("TextView").z("发布时间：").w0(v4_7), 0, v4_7, 0);
                                        int v4_8 = v7_4.n();
                                        if (v3_21 == 0) {
                                            v5_8 = 0;
                                        } else {
                                            v5_8 = 1;
                                        }
                                        int v6_3;
                                        if (v3_21 == 0) {
                                            v6_3 = 0;
                                        } else {
                                            v6_3 = v3_21.F();
                                        }
                                        int v9_6;
                                        if (v3_21 == 0) {
                                            v9_6 = 0;
                                        } else {
                                            v9_6 = v3_21.Q0();
                                        }
                                        long v3_22;
                                        int v11_1 = new StringBuilder();
                                        v11_1.append("releaseTime ");
                                        v11_1.append(v5_8);
                                        v11_1.append("  desc=");
                                        v11_1.append(v6_3);
                                        v11_1.append(" text=");
                                        v11_1.append(v9_6);
                                        com.yunke.util.j.a(v4_8, v11_1.toString());
                                        if (v3_21 == 0) {
                                            v3_22 = "";
                                        } else {
                                            v3_22 = v3_21.Q0();
                                            if (v3_22 == 0) {
                                            }
                                        }
                                        int v4_11;
                                        if (!kotlin.text.StringsKt.contains$default(v3_22, " · ", 0, 2, 0)) {
                                            v4_11 = "";
                                        } else {
                                            int v9_8 = v3_22.substring(3);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "this as java.lang.String).substring(startIndex)");
                                            v4_11 = com.yunke.common.util.DateUtils.a.b(v9_8);
                                            int v9_9 = v7_4.n();
                                            long v3_23 = v3_22.substring(3);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "this as java.lang.String).substring(startIndex)");
                                            int v6_9 = new StringBuilder();
                                            v6_9.append("videoReleaseTimeStr ");
                                            v6_9.append(v3_23);
                                            v6_9.append(" videoReleaseTime=");
                                            v6_9.append(v4_11);
                                            com.yunke.util.j.a(v9_9, v6_9.toString());
                                        }
                                        if (!v0_1.p()) {
                                            long v3_28;
                                            if (v4_11.length() != 0) {
                                                v3_28 = 0;
                                            } else {
                                                v3_28 = 1;
                                            }
                                            if (v3_28 != 0) {
                                                long v3_29 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v3_29 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v3_29 = 0;
                                                }
                                                if (v3_29.getPublicationDay() != -1) {
                                                    v0_0 = v0_1.t0();
                                                }
                                            }
                                            long v3_31 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v3_31 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v3_31 = 0;
                                            }
                                            long v3_33 = v0_1.q(v3_31.getPublicationDay(), v4_11);
                                            if (v3_33 == 0) {
                                                v0_0 = v0_1.n0("视频时间不匹配 准备匹配下一条视频").t0();
                                            } else {
                                                int v11_4;
                                                int v9_15 = com.yunke.rpa.uni.BySelector.Q(v2_10.q("LinearLayout").r(1).w("点赞").w0(int v11_3), 0, 1, 0);
                                                com.yunke.rpa.uni.UiObject v15_7 = com.yunke.rpa.uni.BySelector.Q(v2_10.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                                                com.yunke.rpa.uni.UiObject v1_12 = com.yunke.rpa.uni.BySelector.Q(v2_10.q("LinearLayout").r(1).w("收藏").w0(v11_3), 0, 1, 0);
                                                int v4_17 = v7_4.n();
                                                if (v9_15 == 0) {
                                                    v11_4 = 0;
                                                } else {
                                                    v11_4 = 1;
                                                }
                                                int v9_17;
                                                if (v9_15 == 0) {
                                                    v9_17 = 0;
                                                } else {
                                                    v9_17 = v9_15.F();
                                                }
                                                long v13_3;
                                                if (v15_7 == null) {
                                                    v13_3 = 0;
                                                } else {
                                                    v13_3 = 1;
                                                }
                                                int v14_5;
                                                if (v15_7 == null) {
                                                    v14_5 = 0;
                                                } else {
                                                    v14_5 = v15_7.F();
                                                }
                                                com.yunke.rpa.uni.UiObject v1_13;
                                                String v23_0 = v1_12;
                                                if (v1_12 == null) {
                                                    v1_13 = 0;
                                                } else {
                                                    v1_13 = 1;
                                                }
                                                String v23_1;
                                                int v6_12;
                                                if (v23_0 == null) {
                                                    v23_1 = "mTaskConfig";
                                                    v6_12 = 0;
                                                } else {
                                                    v23_1 = "mTaskConfig";
                                                    v6_12 = v23_0.F();
                                                }
                                                com.yunke.rpa.uni.UiObject v1_15;
                                                com.yunke.helper.script.Script v24_2 = v7_4;
                                                StringBuilder v7_1 = new StringBuilder();
                                                v7_1.append("videoLiveNode ");
                                                v7_1.append(v11_4);
                                                v7_1.append("  desc=");
                                                v7_1.append(v9_17);
                                                v7_1.append(" videoCommentNode=");
                                                v7_1.append(v13_3);
                                                v7_1.append(" desc=");
                                                v7_1.append(v14_5);
                                                v7_1.append("  videoCollectionNode=");
                                                v7_1.append(v1_13);
                                                v7_1.append(" desc=");
                                                v7_1.append(v6_12);
                                                com.yunke.util.j.a(v4_17, v7_1.toString());
                                                if (v15_7 == null) {
                                                    v1_15 = "";
                                                } else {
                                                    v1_15 = v15_7.F();
                                                    if (v1_15 == null) {
                                                    }
                                                }
                                                int v4_19;
                                                if (v1_15.length() <= 0) {
                                                    v4_19 = 0;
                                                } else {
                                                    v4_19 = 1;
                                                }
                                                if ((v4_19 == 0) || ((v1_15.length() <= 2) || (!kotlin.text.StringsKt.endsWith$default(v1_15, "，按钮", 0, 2, 0)))) {
                                                    int v10_7 = "";
                                                } else {
                                                    int v26 = v1_15;
                                                    com.yunke.rpa.uni.UiObject v1_17 = v26.substring(2, kotlin.text.StringsKt.indexOf$default(v26, "，按钮", 0, 0, 6, 0));
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_17, "写评论")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_17, "评论"))) {
                                                    } else {
                                                        v10_7 = v1_17;
                                                    }
                                                }
                                                com.yunke.rpa.uni.UiObject v1_19;
                                                if (v10_7.length() <= 0) {
                                                    v1_19 = 0;
                                                } else {
                                                    v1_19 = 1;
                                                }
                                                if (v1_19 == null) {
                                                    v0_0 = v0_1.n0("视频时没有评论 准备匹配下一条视频").t0();
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v1_21 = v24_2.n();
                                                    int v4_28 = 0;
                                                    if (v15_7 != null) {
                                                        v4_28 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v15_7, 0, 0, 2, 0));
                                                    }
                                                    int v5_15 = new StringBuilder();
                                                    v5_15.append("videoCommentNode commentCount=");
                                                    v5_15.append(v10_7);
                                                    v5_15.append("click= ");
                                                    v5_15.append(v4_28);
                                                    v5_15.append(" ");
                                                    com.yunke.util.j.a(v1_21, v5_15.toString());
                                                    v2_10.P0(3000);
                                                    void v0_5 = v0_1.n0("准备筛选评论");
                                                    v0_5.U().getVideos().add(v8_1);
                                                    com.yunke.rpa.uni.UiObject v1_25 = v0_5.l(v8_1);
                                                    if (!v0_5.p()) {
                                                        int v4_33 = v0_5.o();
                                                        int v5_16 = v24_2.n();
                                                        int v6_19 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                        if (v6_19 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v23_1);
                                                            v6_19 = 0;
                                                        }
                                                        int v6_20 = v6_19.getFollowMax();
                                                        StringBuilder v7_3 = new StringBuilder();
                                                        v7_3.append("checkVideo commentEnd=");
                                                        v7_3.append(v1_25);
                                                        v7_3.append(" timeState=");
                                                        v7_3.append(v3_33);
                                                        v7_3.append(" followMax= ");
                                                        v7_3.append(v6_20);
                                                        v7_3.append(" total=");
                                                        v7_3.append(v4_33);
                                                        com.yunke.util.j.a(v5_16, v7_3.toString());
                                                        if (!v0_5.H(v4_33)) {
                                                            if (!v0_5.X()) {
                                                                if (v1_25 == null) {
                                                                    long v3_42 = com.yunke.rpa.uni.BySelector.Q(v2_10.q("android.widget.ImageView").v("关闭"), 0, 1, 0);
                                                                    com.yunke.rpa.uni.UiObject v1_29 = com.yunke.rpa.uni.BySelector.Q(v2_10.q("android.widget.ImageView").v("放大评论区"), 0, 1, 0);
                                                                    if ((v3_42 != 0) && (v1_29 != null)) {
                                                                        com.yunke.rpa.uni.UiObject.s0(v3_42, 0, 0, 2, 0);
                                                                        v2_10.P0(1000);
                                                                    }
                                                                    v0_0 = v0_5.t0();
                                                                } else {
                                                                    v0_0 = v0_5.t0();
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
                                            }
                                        } else {
                                            return 0;
                                        }
                                    }
                                } else {
                                    v0_0 = v0_1.n0("出现广告准备匹配下一条视频").t0();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_6, com.yunke.helper.script.TokerTiktokVideoScript.w)) {
                                        com.yunke.helper.script.TokerTiktokVideoScript.x = 0;
                                    } else {
                                        String v2_13 = com.yunke.helper.script.TokerTiktokVideoScript.x;
                                        if (v2_13 <= 5) {
                                            com.yunke.helper.script.TokerTiktokVideoScript.x = (v2_13 + 1);
                                        } else {
                                            com.yunke.helper.script.TokerTiktokVideoScript.o = v22_0;
                                            return v22_0;
                                        }
                                    }
                                    com.yunke.helper.script.TokerTiktokVideoScript.w = v5_6;
                                }
                            } else {
                                v0_0 = v0_1.n0("出现广告准备匹配下一条视频").t0();
                            }
                        } else {
                            String v2_15 = v7_4.n();
                            long v3_46 = new StringBuilder();
                            v3_46.append("发布人白名单命中，跳过视频 name=");
                            v3_46.append(v6_0);
                            com.yunke.util.j.a(v2_15, v3_46.toString());
                            v0_0 = v0_1.n0("发布人白名单忽略").t0();
                            com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.a.k();
                        }
                    } else {
                        v0_0 = v0_0.t0();
                        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.a.k();
                    }
                } else {
                    return 0;
                }
            } else {
                v0_0 = v0_0.n0("出现直播间准备匹配下一条视频").t0();
            }
        }
        return 0;
    }

    private final void r0(boolean p4)
    {
        if (com.yunke.helper.script.TokerTiktokVideoScript.j.size() > 0) {
            com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_HISTORY", com.blankj.utilcode.util.k0.v(com.yunke.helper.script.TokerTiktokVideoScript.j));
            String v4_1 = com.yunke.helper.script.Script.a.n();
            String v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.j.size();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("保存的人员信息");
            v1_1.append(v0_1);
            com.yunke.util.j.a(v4_1, v1_1.toString());
        }
        return;
    }

    static synthetic boolean s(com.yunke.helper.script.TokerTiktokVideoScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.r(p1);
    }

    private final void s0(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.TokerTiktokVideoScript.h.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.TokerTiktokVideoScript.h.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.TokerTiktokVideoScript$h(this.M(), 0), 3, 0);
        }
        return;
    }

    private final boolean t(String p20, com.yunke.repository.model.TokerContactsModel p21)
    {
        String v3_4 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v3_4 = 0;
        }
        if (v3_4.getDirectMsgSwitch() == 1) {
            String v3_1 = p21.getThirdUserId();
            com.yunke.helper.script.Script v10_1 = p21.getNickName();
            String v11_3 = new StringBuilder();
            v11_3.append(v3_1);
            v11_3.append(v10_1);
            String v3_3 = v11_3.toString();
            com.yunke.helper.script.Script v10_2 = com.yunke.helper.script.TokerTiktokVideoScript.e;
            if (v10_2.contains(v3_3)) {
                String v3_5 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.h(v3_5, 0, 0, 2, 0);
                v3_5.P0(1000);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
                return 1;
            } else {
                v10_2.add(v3_3);
                long v12_1 = new com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel(0, 0, 0, 0, 15, 0);
                v12_1.setKey(v3_3);
                v12_1.setName(p21.getNickName());
                v12_1.setUid(p21.getThirdUserId());
                com.yunke.helper.script.Script v10_3 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "mContext");
                com.yunke.repository.db.AppDB.Companion.get(v10_3).getTiktokSendPrivateHistoryDao().insertHistory(v12_1);
                if (!this.p()) {
                    String v3_13 = com.yunke.rpa.api.By.a;
                    com.yunke.rpa.api.By.Q0(v3_13, 0, 1, 0);
                    void v0_1 = this.n0("准备给联系人发送私信");
                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                        if (!v0_1.p()) {
                            v3_13.P0(1500);
                            String v11_0 = v3_13.q("EditText").r(1).w0(1).P(2000);
                            if (v11_0 == null) {
                                v11_0 = v3_13.q("EditText").r0("输入你的问题").r(1).P(2000);
                            }
                            int v15_0;
                            com.yunke.helper.script.Script v10_0 = com.yunke.helper.script.Script.a;
                            long v14_0 = v10_0.n();
                            if (v11_0 == null) {
                                v15_0 = 0;
                            } else {
                                v15_0 = 1;
                            }
                            String v5_1 = new StringBuilder();
                            v5_1.append("checkContacts eitNode =");
                            v5_1.append(v15_0);
                            v5_1.append(" ");
                            com.yunke.util.j.a(v14_0, v5_1.toString());
                            if (v11_0 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v11_0, 0, 0, 2, 0);
                                v3_13.P0(800);
                                v11_0.K0(p20, 0);
                                v3_13.P0(800);
                                com.yunke.rpa.api.By.h(v3_13, 0, 0, 2, 0);
                                v3_13.P0(800);
                                String v5_8 = v3_13.q("ImageView").v("发送").r(1).P(2000);
                                if (v5_8 != null) {
                                    if (!v0_1.p()) {
                                        if ((!v5_8.isClickable()) || (!v5_8.isEnabled())) {
                                            com.yunke.rpa.uni.UiObject.s0(v5_8, 0, 0, 2, 0);
                                            com.yunke.util.j.a(v10_0.n(), "sendNode oldClicks=");
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v5_8, 0, 0, 2, 0);
                                            com.yunke.util.j.a(v10_0.n(), "sendNode click=");
                                        }
                                        String v5_12 = new StringBuilder();
                                        v5_12.append("发送私信成功,内容：\"");
                                        v5_12.append(p20);
                                        v5_12.append("\"");
                                        v0_1.n0(v5_12.toString());
                                        p21.setDirectMsg(p20);
                                        long v1_1 = com.blankj.utilcode.util.p1.M();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                                        p21.setDirectMsgTime(v1_1);
                                        com.yunke.rpa.api.By.h(v3_13, 0, 0, 2, 0);
                                        v3_13.P0(1000);
                                        com.yunke.rpa.api.By.h(v3_13, 0, 0, 2, 0);
                                        v3_13.P0(1000);
                                        return 1;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(v3_13, 0, 0, 2, 0);
                                    long v1_3 = v10_0.n();
                                    String v2_1 = new StringBuilder();
                                    v2_1.append("privateLetterSendNode =");
                                    v2_1.append(0);
                                    v2_1.append(" ");
                                    com.yunke.util.j.a(v1_3, v2_1.toString());
                                    return 0;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(v3_13, 0, 0, 2, 0);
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
        } else {
            long v1_4 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.h(v1_4, 0, 0, 2, 0);
            v1_4.P0(1000);
            return 1;
        }
    }

    private final void t0()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.M0(v0_0, 0, 0, 2, 0);
        com.yunke.helper.script.TokerTiktokVideoScript.b = (com.yunke.helper.script.TokerTiktokVideoScript.b + 1);
        v0_0.P0(1500);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("checkVideo  videoMatcheCount=");
        v2_1.append(com.yunke.helper.script.TokerTiktokVideoScript.b);
        com.yunke.util.j.a(v0_2, v2_1.toString());
        return;
    }

    private final void u0()
    {
        if (!this.p()) {
            com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
            return;
        } else {
            return;
        }
    }

    private final com.yunke.rpa.uni.UiObject v(java.util.List p5)
    {
        Object v0_1 = new java.util.ArrayList();
        Object v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            int v1_5 = v5_1.next();
            boolean v2_3 = ((com.yunke.rpa.uni.UiObject) v1_5);
            int v3_4 = v2_3.Q0();
            if ((v3_4 != 0) && ((v3_4.length() != 0) && (com.yunke.helper.script.TokerTiktokVideoScript.a.G().matches(v2_3.Q0())))) {
                v0_1.add(v1_5);
            }
        }
        Object v5_2;
        Object v5_4 = v0_1.iterator();
        if (v5_4.hasNext()) {
            Object v0_3 = v5_4.next();
            if (v5_4.hasNext()) {
                int v1_4 = ((com.yunke.rpa.uni.UiObject) v0_3).l().top;
                do {
                    boolean v2_0 = v5_4.next();
                    int v3_3 = ((com.yunke.rpa.uni.UiObject) v2_0).l().top;
                    if (v1_4 > v3_3) {
                        v0_3 = v2_0;
                        v1_4 = v3_3;
                    }
                } while(v5_4.hasNext());
            }
            v5_2 = v0_3;
        } else {
            v5_2 = 0;
        }
        return ((com.yunke.rpa.uni.UiObject) v5_2);
    }

    private final boolean v0(com.yunke.rpa.uni.UiObject p20, com.yunke.repository.model.TokerContactsModel p21, String p22)
    {
        String v2_2 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_2 = 0;
        }
        com.yunke.helper.ui.windows.Windows v4_0 = 1;
        if (v2_2.getCommentSwitch() == 1) {
            com.yunke.rpa.api.By v5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.Q0(v5, 0, 1, 0);
            void v0_1 = this.n0("准备给联系人回复评论");
            if (!v0_1.p()) {
                int v6_28;
                String v2_3 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v2_3.n(), "准备点击评论内容");
                int v15_0 = com.yunke.helper.ui.windows.Windows.a;
                v15_0.d0(0);
                v5.P0(1000);
                long v8_8 = (p20.l().right - 5);
                String v9_5 = (p20.l().top + ((p20.l().bottom - p20.l().top) / 2));
                int v10_7 = v2_3.n();
                int v6_23 = p20.l();
                com.yunke.rpa.uni.UiObject v7_20 = new StringBuilder();
                v7_20.append("comment node!=null ");
                v7_20.append(v6_23);
                v7_20.append("---");
                v7_20.append(v8_8);
                v7_20.append("---");
                v7_20.append(v9_5);
                com.yunke.util.j.a(v10_7, v7_20.toString());
                com.yunke.rpa.api.By.t0(v5, v8_8, v9_5, 0, 0, 8, 0);
                v5.P0(2000);
                String v9_0 = v5.q("android.widget.EditText").r0("回复").w0(1).P(1000);
                int v11_13 = v2_3.n();
                if (v9_0 == null) {
                    v6_28 = 0;
                } else {
                    v6_28 = 1;
                }
                com.yunke.rpa.uni.UiObject v7_23 = new StringBuilder();
                v7_23.append("commentEditNode =");
                v7_23.append(v6_28);
                v7_23.append(" ");
                com.yunke.util.j.a(v11_13, v7_23.toString());
                if (v9_0 == null) {
                    int v6_0;
                    v5.P0(1000);
                    v9_0 = v5.q("android.widget.EditText").r0("回复").w0(1).P(1000);
                    String v3_3 = v2_3.n();
                    if (v9_0 == null) {
                        v6_0 = 0;
                    } else {
                        v6_0 = 1;
                    }
                    com.yunke.rpa.uni.UiObject v7_1 = new StringBuilder();
                    v7_1.append("commentEditNode3 =");
                    v7_1.append(v6_0);
                    v7_1.append(" -");
                    com.yunke.util.j.a(v3_3, v7_1.toString());
                }
                if (v9_0 == null) {
                    int v6_3;
                    v5.P0(1000);
                    v9_0 = v5.q("android.widget.EditText").w0(1).P(1000);
                    String v3_6 = v2_3.n();
                    if (v9_0 == null) {
                        v6_3 = 0;
                    } else {
                        v6_3 = 1;
                    }
                    com.yunke.rpa.uni.UiObject v7_3 = new StringBuilder();
                    v7_3.append("commentEditNode1 =");
                    v7_3.append(v6_3);
                    v7_3.append(" --");
                    v7_3.append(v9_0);
                    com.yunke.util.j.a(v3_6, v7_3.toString());
                }
                if (v9_0 == null) {
                    int v6_6;
                    v5.P0(1000);
                    v9_0 = v5.q("android.widget.EditText").w0(1).P(1000);
                    String v3_9 = v2_3.n();
                    if (v9_0 == null) {
                        v6_6 = 0;
                    } else {
                        v6_6 = 1;
                    }
                    com.yunke.rpa.uni.UiObject v7_5 = new StringBuilder();
                    v7_5.append("commentEditNode2 =");
                    v7_5.append(v6_6);
                    com.yunke.util.j.a(v3_9, v7_5.toString());
                }
                if (v9_0 == null) {
                    int v6_8;
                    v5.P0(1000);
                    v9_0 = v5.q("android.widget.EditText").w0(1).P(1000);
                    String v3_12 = v2_3.n();
                    if (v9_0 == null) {
                        v6_8 = 0;
                    } else {
                        v6_8 = 1;
                    }
                    com.yunke.rpa.uni.UiObject v7_7 = new StringBuilder();
                    v7_7.append("commentEditNode5 =");
                    v7_7.append(v6_8);
                    com.yunke.util.j.a(v3_12, v7_7.toString());
                }
                if (v9_0 != null) {
                    boolean vtmp57 = v9_0.K0(p22, 0);
                    int v6_10 = v2_3.n();
                    com.yunke.rpa.uni.UiObject v7_9 = new StringBuilder();
                    v7_9.append("replyContent =");
                    v7_9.append(p22);
                    com.yunke.util.j.a(v6_10, v7_9.toString());
                    v5.P0(1000);
                    v5.P0(1000);
                    com.yunke.rpa.uni.UiObject v7_14 = v5.q("TextView").n0("发送").w0(1).P(2000);
                    if (v7_14 == null) {
                        v7_14 = v5.X("com.ss.android.ugc.aweme:id/d_8").w0(1).P(2000);
                        com.yunke.util.j.a(v2_3.n(), "找到回复按钮1");
                    }
                    com.yunke.helper.ui.windows.Windows v18;
                    if (v7_14 != null) {
                        v18 = v15_0;
                    } else {
                        v18 = v15_0;
                        if (com.yunke.rpa.uni.BySelector.Q(v5.q("android.widget.ImageView").v("插入图片").w0(v4_0), 0, v4_0, 0) != null) {
                            v7_14 = v5.q("TextView").n0("回复").w0(1).P(2000);
                            com.yunke.util.j.a(v2_3.n(), "找到回复按钮");
                        }
                    }
                    int v10_2;
                    int v6_17 = v2_3.n();
                    if (v7_14 == null) {
                        v10_2 = 0;
                    } else {
                        v10_2 = 1;
                    }
                    int v11_7;
                    if (v7_14 == null) {
                        v11_7 = 0;
                    } else {
                        v11_7 = v7_14.r();
                    }
                    int v12_2;
                    if (v7_14 == null) {
                        v12_2 = 0;
                    } else {
                        v12_2 = v7_14.Q0();
                    }
                    long v14_2;
                    if (v7_14 == null) {
                        v14_2 = 0;
                    } else {
                        v14_2 = v7_14.F();
                    }
                    int v15_1;
                    if (v7_14 == null) {
                        v15_1 = 0;
                    } else {
                        v15_1 = v7_14.l();
                    }
                    int v13_0;
                    if (v7_14 == null) {
                        v13_0 = 0;
                    } else {
                        v13_0 = Boolean.valueOf(v7_14.y());
                    }
                    String v3_14 = new StringBuilder();
                    v3_14.append("commentSendNode =");
                    v3_14.append(v10_2);
                    v3_14.append("  class=");
                    v3_14.append(v11_7);
                    v3_14.append(" text=");
                    v3_14.append(v12_2);
                    v3_14.append(" desc=");
                    v3_14.append(v14_2);
                    v3_14.append(" bounds=");
                    v3_14.append(v15_1);
                    v3_14.append(" clickable=");
                    v3_14.append(v13_0);
                    com.yunke.util.j.a(v6_17, v3_14.toString());
                    if (v7_14 != null) {
                        com.yunke.helper.ui.windows.Windows v4_7 = v18;
                        if (!v0_1.p()) {
                            if ((!v7_14.isClickable()) || (!v7_14.isEnabled())) {
                                String v3_20 = v7_14.u0();
                                if ((v3_20 == null) || ((!v3_20.isClickable()) || (!v3_20.isEnabled()))) {
                                    v5.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v7_14, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v2_3.n(), "commentSendNode oldClicks=");
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v3_20, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v2_3.n(), "commentBase click=");
                                }
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v7_14, 0, 0, 2, 0);
                                com.yunke.util.j.a(v2_3.n(), "commentSendNode click=");
                            }
                            v4_7.d0(1);
                            String v2_8 = new StringBuilder();
                            v2_8.append("回复评论成功，内容：\"");
                            v2_8.append(p22);
                            v2_8.append("\" ");
                            v0_1.n0(v2_8.toString());
                            p21.setReply(p22);
                            String v1_1 = com.blankj.utilcode.util.p1.M();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                            p21.setReplyTime(v1_1);
                            v5.P0(1000);
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        int v13_4;
                        v18.d0(1);
                        if (com.yunke.rpa.uni.BySelector.Q(v5.q("android.widget.ImageView").v("插入图片").w0(String v3_28), 0, 1, 0) == null) {
                            v13_4 = 0;
                        } else {
                            com.yunke.util.j.a(v2_3.n(), "插入图片");
                            v13_4 = 0;
                            com.yunke.rpa.api.By.h(v5, 0, 0, 2, 0);
                            v5.P0(1000);
                        }
                        return v13_4;
                    }
                } else {
                    com.yunke.util.j.a(v2_3.n(), "没找到输入框");
                    v15_0.d0(1);
                    com.yunke.rpa.api.By.h(v5, 0, 0, 2, 0);
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    private final boolean w(int p17, com.yunke.repository.db.table.AppInstanceModel p18)
    {
        if (!this.p()) {
            String v3_3 = com.yunke.rpa.api.By.a;
            v3_3.P0(2000);
            void v0_3 = this.n0("正在进入搜索频道，请稍等...");
            String v7_0 = 1;
            com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
            if (p18 != null) {
                v3_3.P0(1000);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", p18.getIndex());
            } else {
                v3_3.P0(1000);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
            }
            v3_3.P0(2000);
            if (!v0_3.p()) {
                int v5_8;
                String v1_14 = v3_3.q("EditText").r(1).P(5000);
                com.yunke.helper.script.Script v12 = com.yunke.helper.script.Script.a;
                String v4_16 = v12.n();
                if (v1_14 == null) {
                    v5_8 = 0;
                } else {
                    v5_8 = 1;
                }
                String v13_2 = new StringBuilder();
                v13_2.append("checkTiktokHome   searchEditNode!=null ");
                v13_2.append(v5_8);
                v13_2.append(" ");
                com.yunke.util.j.a(v4_16, v13_2.toString());
                if (v1_14 != null) {
                    String v4_20;
                    if (!com.yunke.helper.script.TokerTiktokVideoScript.v) {
                        String v4_18 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                        if (v4_18 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v4_18 = 0;
                        }
                        v4_20 = v4_18.getIndustry();
                    } else {
                        String v4_21 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                        if (v4_21 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v4_21 = 0;
                        }
                        String v4_22 = v4_21.getIndustry();
                        String v13_6 = new StringBuilder();
                        v13_6.append("#");
                        v13_6.append(v4_22);
                        v4_20 = v13_6.toString();
                    }
                    String v13_7 = v12.n();
                    boolean v15 = com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0);
                    String v1_16 = v1_14.K0(v4_20, 0);
                    int v10_9 = new StringBuilder();
                    v10_9.append("checkTiktokHome   searchClickState click ");
                    v10_9.append(v15);
                    v10_9.append(" text=");
                    v10_9.append(v1_16);
                    v10_9.append(" ");
                    com.yunke.util.j.a(v13_7, v10_9.toString());
                    v3_3.P0(1000);
                    String v1_19 = new StringBuilder();
                    v1_19.append("开始查找“");
                    v1_19.append(v4_20);
                    v1_19.append("”相关视频，请稍等...");
                    void v0_1 = v0_3.n0(v1_19.toString());
                    String v4_4 = v3_3.q("TextView").v("搜索").w0(1).P(3000);
                    if (v4_4 == null) {
                        v4_4 = v3_3.q("TextView").n0("搜索").w0(1).P(1000);
                    }
                    String v1_6 = v4_4;
                    String v4_5 = v12.n();
                    if (v1_6 == null) {
                        v7_0 = 0;
                    }
                    int v10_2 = new StringBuilder();
                    v10_2.append("checkTiktokHome   searchTvNode!=null ");
                    v10_2.append(v7_0);
                    v10_2.append(" ");
                    com.yunke.util.j.a(v4_5, v10_2.toString());
                    if (v1_6 != null) {
                        if (!v0_1.p()) {
                            String v4_9 = (v1_6.l().left + ((v1_6.l().right - v1_6.l().left) / 2));
                            int v5_7 = (v1_6.l().top + ((v1_6.l().bottom - v1_6.l().top) / 2));
                            String v7_8 = v3_3.y(v1_6.unwrap());
                            if (v7_8 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v7_8, 0, 0, 2, 0);
                            }
                            boolean v2_3;
                            v3_3.P0(1000);
                            com.yunke.rpa.api.By.t0(v3_3, v4_9, v5_7, 0, 0, 8, 0);
                            boolean v2_0 = v12.n();
                            StringBuilder v6_3 = new StringBuilder();
                            v6_3.append("x=");
                            v6_3.append(v4_9);
                            v6_3.append("---y=");
                            v6_3.append(v5_7);
                            com.yunke.util.j.a(v2_0, v6_3.toString());
                            void v0_2 = v0_1.n0("准备查找相关视频");
                            v3_3.P0(5000);
                            if (!com.yunke.helper.script.TokerTiktokVideoScript.v) {
                                v2_3 = v0_2.y(v1_6);
                            } else {
                                v2_3 = v0_2.z(v1_6);
                            }
                            if ((com.yunke.helper.script.TokerTiktokVideoScript.v) && (!v2_3)) {
                                v2_3 = v0_2.y(v1_6);
                            }
                            v3_3.P0(1500);
                            String v1_9 = v12.n();
                            String v3_1 = new StringBuilder();
                            v3_1.append("checkTiktokHome   11111");
                            v3_1.append(v2_3);
                            com.yunke.util.j.a(v1_9, v3_1.toString());
                            return v2_3;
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

    static synthetic boolean x(com.yunke.helper.script.TokerTiktokVideoScript p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = -1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.w(p1, p2);
    }

    private final void x0(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    private final boolean y(com.yunke.rpa.uni.UiObject p17)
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
                if (!this.p()) {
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
                    if (!this.p()) {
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
                            if (!this.p()) {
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

    private final boolean z(com.yunke.rpa.uni.UiObject p14)
    {
        int v9_0;
        String v0_0 = com.yunke.rpa.api.By.a;
        String v2_3 = v0_0.q("androidx.viewpager.widget.ViewPager").P(2000);
        String v5_13 = com.yunke.helper.script.Script.a;
        int v6_1 = v5_13.n();
        if (v2_3 == null) {
            v9_0 = 0;
        } else {
            v9_0 = 1;
        }
        String v10_4 = new StringBuilder();
        v10_4.append("findVideo hsNode!=null ");
        v10_4.append(v9_0);
        v10_4.append(" ");
        com.yunke.util.j.a(v6_1, v10_4.toString());
        if (v2_3 != null) {
            com.yunke.rpa.uni.UiObject.s0(p14, 0, 0, 2, 0);
            String v14_9 = v0_0.q("androidx.viewpager.widget.ViewPager").P(2000);
            if (v14_9 != null) {
                if (!this.p()) {
                    int v3_14;
                    v0_0.P0(5000);
                    int v3_13 = v14_9.N(v0_0.R0("全部"));
                    String v4_18 = v5_13.n();
                    if (v3_13 == 0) {
                        v3_14 = 0;
                    } else {
                        v3_14 = 1;
                    }
                    String v10_8 = new StringBuilder();
                    v10_8.append("findVideo videoNode!=null ");
                    v10_8.append(v3_14);
                    v10_8.append(" ");
                    com.yunke.util.j.a(v4_18, v10_8.toString());
                    if (!this.p()) {
                        String v14_10 = v14_9.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                        String v0_13 = v5_13.n();
                        int v3_18 = v14_10.size();
                        String v4_20 = new StringBuilder();
                        v4_20.append("findVideo rvArray ");
                        v4_20.append(v3_18);
                        com.yunke.util.j.a(v0_13, v4_20.toString());
                        if (!this.p()) {
                            String v0_16 = new java.util.ArrayList();
                            String v14_11 = v14_10.iterator();
                            while (v14_11.hasNext()) {
                                int v3_9 = v14_11.next();
                                if (((com.yunke.rpa.uni.UiObject) v3_9).l().height() > 0) {
                                    v0_16.add(v3_9);
                                }
                            }
                            String v0_1;
                            String v14_12 = v0_16.iterator();
                            if (v14_12.hasNext()) {
                                v0_1 = v14_12.next();
                                if (v14_12.hasNext()) {
                                    int v3_3 = ((com.yunke.rpa.uni.UiObject) v0_1).l().height();
                                    do {
                                        String v4_0 = v14_12.next();
                                        String v5_3 = ((com.yunke.rpa.uni.UiObject) v4_0).l().height();
                                        if (v3_3 < v5_3) {
                                            v0_1 = v4_0;
                                            v3_3 = v5_3;
                                        }
                                    } while(v14_12.hasNext());
                                }
                            } else {
                                v0_1 = 0;
                            }
                            String v4_2;
                            String v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            String v14_1 = com.yunke.helper.script.Script.a;
                            int v3_4 = v14_1.n();
                            if (v0_2 == null) {
                                v4_2 = 0;
                            } else {
                                v4_2 = 1;
                            }
                            String v5_4;
                            if (v0_2 == null) {
                                v5_4 = 0;
                            } else {
                                v5_4 = v0_2.l();
                            }
                            int v9_1;
                            if (v0_2 == null) {
                                v9_1 = 0;
                            } else {
                                v9_1 = Boolean.valueOf(v0_2.F0());
                            }
                            String v10_1;
                            if (v0_2 == null) {
                                v10_1 = 0;
                            } else {
                                String v10_0 = v0_2.q();
                                if (v10_0 == null) {
                                } else {
                                    v10_1 = Integer.valueOf(v10_0.size());
                                }
                            }
                            StringBuilder v11_1 = new StringBuilder();
                            v11_1.append("findVideo videoRvNode ");
                            v11_1.append(v4_2);
                            v11_1.append(" bounds=");
                            v11_1.append(v5_4);
                            v11_1.append(" scrollable=");
                            v11_1.append(v9_1);
                            v11_1.append(" size=");
                            v11_1.append(v10_1);
                            com.yunke.util.j.a(v3_4, v11_1.toString());
                            if (v0_2 != null) {
                                String v14_2 = v14_1.n();
                                int v3_6 = v0_2.q().size();
                                String v4_8 = new StringBuilder();
                                v4_8.append("videoRvNode==");
                                v4_8.append(v3_6);
                                com.yunke.util.j.a(v14_2, v4_8.toString());
                                String v14_3 = v0_2.q();
                                String v0_3 = v14_3.size();
                                int v3_8 = 0;
                                while (v3_8 < v0_3) {
                                    String v4_10 = ((com.yunke.rpa.uni.UiObject) v14_3.get(v3_8));
                                    if ((v4_10 != null) && (v4_10.N(com.yunke.rpa.api.By.a.R0("全部")) != null)) {
                                        String v4_12 = com.yunke.helper.script.Script.a;
                                        String v5_8 = v4_12.n();
                                        int v9_5 = new StringBuilder();
                                        v9_5.append("findVideo 找到\'全部\'文本节点 index=");
                                        v9_5.append(v3_8);
                                        com.yunke.util.j.a(v5_8, v9_5.toString());
                                        String v5_9 = (v3_8 + 1);
                                        if (v5_9 >= v14_3.size()) {
                                            com.yunke.util.j.a(v4_12.n(), "findVideo \'全部\'节点已是最后一个，没有下一个item");
                                        } else {
                                            String v5_12 = ((com.yunke.rpa.uni.UiObject) v14_3.get(v5_9));
                                            if (v5_12 != null) {
                                                com.yunke.rpa.uni.UiObject.s0(v5_12, 0, 0, 2, 0);
                                                String v14_4 = v4_12.n();
                                                String v0_4 = v5_12.l();
                                                String v1_2 = new StringBuilder();
                                                v1_2.append("findVideo 点击下一个item bounds=");
                                                v1_2.append(v0_4);
                                                com.yunke.util.j.a(v14_4, v1_2.toString());
                                                String v14_5 = v4_12.n();
                                                String v0_7 = new StringBuilder();
                                                v0_7.append("findVideo 点击结果=");
                                                v0_7.append(1);
                                                com.yunke.util.j.a(v14_5, v0_7.toString());
                                                return 1;
                                            }
                                        }
                                    }
                                    v3_8++;
                                }
                                return 0;
                            } else {
                                com.yunke.util.j.a(v14_1.n(), "videoRvNode为null");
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
            com.yunke.util.j.a(v5_13.n(), "checkTiktokHome   222222 ");
            return 0;
        }
    }

    public static synthetic boolean z0(com.yunke.helper.script.TokerTiktokVideoScript p6, com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, Boolean p9, boolean p10, com.yunke.repository.db.table.AppInstanceModel p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = "";
        }
        if ((p12 & 4) != 0) {
            p9 = Boolean.FALSE;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.y0(p7, p8, p9, p10, p11);
    }

    public final int C(String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "ageStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "rmStr");
        if (!android.text.TextUtils.isEmpty(p15)) {
            if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.replace$default(p15, p16, "", 0, 4, 0))) {
                String v8 = kotlin.text.StringsKt.replace$default(p15, "·", "", 0, 4, 0);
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
        } else {
            return -1;
        }
    }

    public final boolean C0(String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "tiktokId");
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            com.yunke.rpa.uni.UiObject v3_19 = com.yunke.helper.utils.AppUtils.a;
            v3_19.n("com.ss.android.ugc.aweme");
            String v2_0 = com.yunke.helper.script.util.TiktokScriptUtil.a;
            v2_0.h();
            if (v2_0.p()) {
                if (!this.p()) {
                    long v7_20;
                    void v0_2 = this.n0("进入首页...");
                    int v5_0 = com.yunke.rpa.api.By.a;
                    v5_0.P0(1000);
                    com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
                    v3_19.u();
                    void v0_3 = v0_2.n0("进入搜索...");
                    String v2_32 = v5_0.q("EditText").r(1).P(4000);
                    com.yunke.rpa.uni.UiObject v3_16 = com.yunke.helper.script.Script.a;
                    String v6_29 = v3_16.n();
                    if (v2_32 == null) {
                        v7_20 = 0;
                    } else {
                        v7_20 = 1;
                    }
                    String v8_12 = new StringBuilder();
                    v8_12.append("checkTiktokHome   searchEditNode!=null ");
                    v8_12.append(v7_20);
                    v8_12.append(" ");
                    com.yunke.util.j.a(v6_29, v8_12.toString());
                    if (v2_32 != null) {
                        if (!v0_3.p()) {
                            StringBuilder v10_6;
                            String v6_33 = v3_16.n();
                            String v8_13 = com.yunke.rpa.uni.UiObject.u(v2_32, 0, 0, 2, 0);
                            com.yunke.rpa.uni.BySelector v1_12 = v2_32.K0(p18, 0);
                            String v2_39 = new StringBuilder();
                            v2_39.append("checkTiktokHome   searchClickState click ");
                            v2_39.append(v8_13);
                            v2_39.append(" text=");
                            v2_39.append(v1_12);
                            v2_39.append(" ");
                            com.yunke.util.j.a(v6_33, v2_39.toString());
                            v5_0.P0(1000);
                            String v2_43 = v5_0.q("TextView").n0("搜索").w0(1).P(2000);
                            String v6_35 = v3_16.n();
                            if (v2_43 == null) {
                                v10_6 = 0;
                            } else {
                                v10_6 = 1;
                            }
                            long v7_26 = new StringBuilder();
                            v7_26.append("checkTiktokHome   searchTvNode!=null ");
                            v7_26.append(v10_6);
                            v7_26.append(" ");
                            com.yunke.util.j.a(v6_35, v7_26.toString());
                            if (v2_43 != null) {
                                if (!v0_3.p()) {
                                    com.yunke.rpa.api.By.x(v5_0, v2_43.unwrap(), 0, 0, 4, 0);
                                    if (!v0_3.p()) {
                                        long v9_1;
                                        void v0_1 = v0_3.n0("进入搜索列表...");
                                        long v7_3 = v5_0.q("HorizontalScrollView").P(2000);
                                        String v8_1 = v3_16.n();
                                        if (v7_3 == 0) {
                                            v9_1 = 0;
                                        } else {
                                            v9_1 = 1;
                                        }
                                        StringBuilder v10_2 = new StringBuilder();
                                        v10_2.append("findVideo hsNode!=null ");
                                        v10_2.append(v9_1);
                                        v10_2.append(" ");
                                        com.yunke.util.j.a(v8_1, v10_2.toString());
                                        if (v7_3 != 0) {
                                            com.yunke.rpa.uni.UiObject.s0(v2_43, 0, 0, 2, 0);
                                            String v2_3 = v5_0.q("HorizontalScrollView").P(2000);
                                            if (v2_3 != null) {
                                                if (!v0_1.p()) {
                                                    long v7_5;
                                                    v5_0.P0(2000);
                                                    String v2_4 = v2_3.N(v5_0.R0("用户"));
                                                    String v6_8 = v3_16.n();
                                                    if (v2_4 == null) {
                                                        v7_5 = 0;
                                                    } else {
                                                        v7_5 = 1;
                                                    }
                                                    String v2_6;
                                                    if (v2_4 == null) {
                                                        v2_6 = 0;
                                                    } else {
                                                        String v2_5 = v2_4.u0();
                                                        if (v2_5 == null) {
                                                        } else {
                                                            v2_6 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v2_5, 0, 0, 2, 0));
                                                        }
                                                    }
                                                    long v7_6;
                                                    String v8_4 = new StringBuilder();
                                                    v8_4.append("findVideo videoNode!=null ");
                                                    v8_4.append(v7_5);
                                                    v8_4.append(" ");
                                                    v8_4.append(v2_6);
                                                    com.yunke.util.j.a(v6_8, v8_4.toString());
                                                    v5_0.P0(5000);
                                                    String v2_12 = v5_0.q("androidx.viewpager.widget.ViewPager").P(2000);
                                                    String v6_10 = v3_16.n();
                                                    if (v2_12 == null) {
                                                        v7_6 = 0;
                                                    } else {
                                                        v7_6 = 1;
                                                    }
                                                    String v8_5;
                                                    if (v2_12 == null) {
                                                        v8_5 = 0;
                                                    } else {
                                                        v8_5 = Boolean.valueOf(v2_12.refresh());
                                                    }
                                                    long v9_5 = new StringBuilder();
                                                    v9_5.append("findVideo vpNode ");
                                                    v9_5.append(v7_6);
                                                    v9_5.append(" refresh=");
                                                    v9_5.append(v8_5);
                                                    com.yunke.util.j.a(v6_10, v9_5.toString());
                                                    if (v2_12 != null) {
                                                        if (!v0_1.p()) {
                                                            String v2_15 = v2_12.I(v5_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                                            com.yunke.rpa.uni.UiObject v3_0 = v3_16.n();
                                                            int v5_3 = v2_15.size();
                                                            String v6_15 = new StringBuilder();
                                                            v6_15.append("findVideo rvArray ");
                                                            v6_15.append(v5_3);
                                                            com.yunke.util.j.a(v3_0, v6_15.toString());
                                                            com.yunke.rpa.uni.UiObject v3_1 = v2_15.iterator();
                                                            while (v3_1.hasNext()) {
                                                                int v5_22 = ((com.yunke.rpa.uni.UiObject) v3_1.next());
                                                                String v6_31 = com.yunke.helper.script.Script.a.n();
                                                                int v5_23 = v5_22.l();
                                                                long v7_22 = new StringBuilder();
                                                                v7_22.append("findVideo rvArray bounds=");
                                                                v7_22.append(v5_23);
                                                                com.yunke.util.j.a(v6_31, v7_22.toString());
                                                            }
                                                            String v2_18;
                                                            com.yunke.rpa.uni.UiObject v3_2 = v2_15.size();
                                                            if (v3_2 == 1) {
                                                                v2_18 = ((com.yunke.rpa.uni.UiObject) v2_15.get(0));
                                                            } else {
                                                                if (v3_2 == 2) {
                                                                    v2_18 = ((com.yunke.rpa.uni.UiObject) v2_15.get(1));
                                                                } else {
                                                                    if (v3_2 == 3) {
                                                                        v2_18 = ((com.yunke.rpa.uni.UiObject) v2_15.get(2));
                                                                    } else {
                                                                        v2_18 = 0;
                                                                    }
                                                                }
                                                            }
                                                            String v6_17;
                                                            com.yunke.rpa.uni.UiObject v3_3 = com.yunke.helper.script.Script.a;
                                                            int v5_7 = v3_3.n();
                                                            if (v2_18 == null) {
                                                                v6_17 = 0;
                                                            } else {
                                                                v6_17 = 1;
                                                            }
                                                            long v7_11;
                                                            if (v2_18 == null) {
                                                                v7_11 = 0;
                                                            } else {
                                                                v7_11 = v2_18.l();
                                                            }
                                                            String v8_7;
                                                            if (v2_18 == null) {
                                                                v8_7 = 0;
                                                            } else {
                                                                v8_7 = Boolean.valueOf(v2_18.F0());
                                                            }
                                                            long v9_7;
                                                            if (v2_18 == null) {
                                                                v9_7 = 0;
                                                            } else {
                                                                long v9_6 = v2_18.q();
                                                                if (v9_6 == 0) {
                                                                } else {
                                                                    v9_7 = Integer.valueOf(v9_6.size());
                                                                }
                                                            }
                                                            StringBuilder v10_5 = new StringBuilder();
                                                            v10_5.append("findVideo videoRvNode ");
                                                            v10_5.append(v6_17);
                                                            v10_5.append(" bounds=");
                                                            v10_5.append(v7_11);
                                                            v10_5.append(" scrollable=");
                                                            v10_5.append(v8_7);
                                                            v10_5.append(" size=");
                                                            v10_5.append(v9_7);
                                                            com.yunke.util.j.a(v5_7, v10_5.toString());
                                                            if (v2_18 != null) {
                                                                if (!v0_1.p()) {
                                                                    int v5_9 = v3_3.n();
                                                                    String v6_23 = v2_18.q().size();
                                                                    long v7_13 = new StringBuilder();
                                                                    v7_13.append("videoRvNode==");
                                                                    v7_13.append(v6_23);
                                                                    com.yunke.util.j.a(v5_9, v7_13.toString());
                                                                    if (v2_18.q().size() > 0) {
                                                                        int v5_16;
                                                                        int v5_14 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v2_18.q()));
                                                                        if ((v5_14 == 0) || (com.yunke.rpa.uni.UiObject.u(v5_14, 0, 0, 2, 0) != 1)) {
                                                                            v5_16 = 0;
                                                                        } else {
                                                                            v5_16 = 1;
                                                                        }
                                                                        if (v5_16 == 0) {
                                                                            com.yunke.rpa.api.By.a.P0(2000);
                                                                            String v2_26 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v2_18.q()));
                                                                            if (v2_26 != null) {
                                                                                com.yunke.rpa.uni.UiObject.s0(v2_26, 0, 0, 2, 0);
                                                                            }
                                                                            v5_16 = 1;
                                                                        }
                                                                        String v2_27 = v3_3.n();
                                                                        com.yunke.rpa.uni.UiObject v3_5 = new StringBuilder();
                                                                        v3_5.append("findVideo videoRvNode click=");
                                                                        v3_5.append(v5_16);
                                                                        com.yunke.util.j.a(v2_27, v3_5.toString());
                                                                    }
                                                                    if (!v0_1.p()) {
                                                                        v0_1.n0("进入个人主页...");
                                                                        String v2_31 = com.yunke.rpa.api.By.a;
                                                                        String v6_28 = 1;
                                                                        com.yunke.rpa.uni.UiObject v3_10 = v2_31.q("TextView").v("私信").r(1).P(1000);
                                                                        if (v3_10 == null) {
                                                                            com.yunke.rpa.uni.UiObject v3_15 = com.yunke.rpa.uni.BySelector.Q(v2_31.q("ImageView").v("更多").r(v6_28), 0, v6_28, 0);
                                                                            if (v3_15 != null) {
                                                                                com.yunke.rpa.uni.UiObject.s0(v3_15, 0, 0, 2, 0);
                                                                                v2_31.P0(1500);
                                                                                if (com.yunke.rpa.uni.BySelector.Q(v2_31.q("TextView").r0("抖音号"), 0, 1, 0) != null) {
                                                                                    v3_10 = v2_31.q("android.widget.TextView").n0("发私信").P(1000);
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        }
                                                                        if (v3_10 != null) {
                                                                            com.yunke.rpa.uni.UiObject.s0(v3_10, 0, 0, 2, 0);
                                                                        }
                                                                        com.yunke.helper.task.data.z0.l("跳转完成");
                                                                        return 1;
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(v3_3.n(), "videoRvNode为null");
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v3_16.n(), "第一个用户没找到，直接退出");
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            com.yunke.util.j.a(v3_16.n(), "checkTiktokHome   222222 ");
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
                this.n0("未找到主界面...");
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean D0(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "videoLink");
        com.blankj.utilcode.util.v.b(p7);
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            com.yunke.helper.utils.AppUtils.a.n("com.ss.android.ugc.aweme");
            String v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(5000);
            String v1_0 = com.yunke.helper.script.Script.a;
            String v3_1 = v1_0.n();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("specifyVideoComment videoLink=");
            v4_1.append(p7);
            com.yunke.util.j.a(v3_1, v4_1.toString());
            if (!this.p()) {
                String v0_3 = 1;
                Boolean v5_1 = 0;
                String v7_6 = com.yunke.rpa.uni.BySelector.Q(v0_1.R0("打开看看").r(1), 0, 1, 0);
                String v1_1 = v1_0.n();
                if (v7_6 == null) {
                    v0_3 = 0;
                }
                if (v7_6 != null) {
                    v5_1 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v7_6, 0, 0, 2, 0));
                }
                String v7_9 = new StringBuilder();
                v7_9.append("specifyVideoComment openVideoNode!=null ");
                v7_9.append(v0_3);
                v7_9.append("  click=");
                v7_9.append(v5_1);
                com.yunke.util.j.a(v1_1, v7_9.toString());
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final String J()
    {
        return com.yunke.helper.script.TokerTiktokVideoScript.B;
    }

    public final java.util.List K()
    {
        return com.yunke.helper.autoTask.AiTaskAutoUtil.a.Z();
    }

    public final void V()
    {
        com.yunke.rpa.api.By v1_0 = 0;
        while (!this.p()) {
            v1_0++;
            this.u0();
            com.yunke.rpa.api.By.a.P0(1500);
            if (v1_0 >= 5) {
                break;
            }
        }
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        if ((v1_1.q("android.widget.SeekBar").w0(1).P(2000) != null) && (v1_1.R0("更换背景").w0(1).P(1500) != null)) {
            com.yunke.rpa.uni.UiObject v2_13 = v1_1.z("关闭").w0(1).P(1500);
            if (v2_13 != null) {
                if ((!v2_13.isEnabled()) || (!v2_13.isClickable())) {
                    com.yunke.rpa.uni.UiObject.s0(v2_13, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v2_13, 0, 0, 2, 0);
                }
                v1_1.P0(1500);
            }
        }
        return;
    }

    public final void h0(String p22, com.yunke.repository.model.TokerContactsModel p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "desc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "contactsModel");
        if (p22.length() != 0) {
            if (kotlin.text.StringsKt.contains$default(p22, ",", 0, 2, 0)) {
                java.util.ArrayList v12_2 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(p22, ",回复 按钮,", "", 0, 4, 0)).toString();
                if (v12_2.length() != 0) {
                    String v0_9 = kotlin.text.StringsKt.split$default(v12_2, new String[] {","}), 0, 0, 6, 0);
                    if (!v0_9.isEmpty()) {
                        String vtmp12 = kotlin.text.StringsKt.trim(((String) v0_9.get(0))).toString();
                        String v2_3 = new char[17];
                        v2_3 = {46, 12290, 44, -244, 33, -255, 63, -225, 59, -229, 58, -230, 45, 8212, 95, 126, -162};
                        p23.setNickName(kotlin.text.StringsKt.trimEnd(vtmp12, v2_3));
                        String v1_16 = v0_9.size();
                        String v2_4 = 0;
                        while (v2_4 < v1_16) {
                            if (!this.d0(kotlin.text.StringsKt.trim(((String) v0_9.get(v2_4))).toString())) {
                                v2_4++;
                            }
                            String v1_17 = v0_9.size();
                            StringBuilder v4_8 = 0;
                            while (v4_8 < v1_17) {
                                java.util.ArrayList v12_6 = kotlin.text.StringsKt.trim(((String) v0_9.get(v4_8))).toString();
                                if ((!kotlin.text.StringsKt.startsWith$default(v12_6, "·", 0, 2, 0)) || (v12_6.length() <= 1)) {
                                    v4_8++;
                                }
                                if (v2_4 != -1) {
                                    p23.setCommentTime(kotlin.text.StringsKt.trim(((String) v0_9.get(v2_4))).toString());
                                }
                                java.util.ArrayList v12_1 = new java.util.ArrayList();
                                String v1_1 = v0_9.size();
                                int v3_0 = 1;
                                while (v3_0 < v1_1) {
                                    if ((v3_0 != v2_4) && (v3_0 != v4_8)) {
                                        String v13_4 = kotlin.text.StringsKt.trim(((String) v0_9.get(v3_0))).toString();
                                        if ((v13_4.length() > 0) && (!kotlin.text.StringsKt.startsWith$default(v13_4, "·", 0, 2, 0))) {
                                            v12_1.add(v13_4);
                                        }
                                    }
                                    v3_0++;
                                }
                                p23.setComment(kotlin.text.StringsKt.trim(kotlin.collections.CollectionsKt.joinToString$default(v12_1, ",", 0, 0, 0, 0, 0, 62, 0)).toString());
                                String v0_5 = com.yunke.helper.script.Script.a.n();
                                String v1_2 = p23.getNickName();
                                String v2_0 = p23.getComment();
                                int v3_1 = p23.getCommentTime();
                                StringBuilder v4_1 = new StringBuilder();
                                v4_1.append("解析联系人信息: 昵称=");
                                v4_1.append(v1_2);
                                v4_1.append(", 评论=");
                                v4_1.append(v2_0);
                                v4_1.append(", 时间=");
                                v4_1.append(v3_1);
                                com.yunke.util.j.a(v0_5, v4_1.toString());
                                return;
                            }
                            v4_8 = -1;
                        }
                        v2_4 = -1;
                    }
                } else {
                    return;
                }
            }
            return;
        } else {
            return;
        }
    }

    public final com.yunke.repository.model.TokerContactsModel m(com.yunke.rpa.uni.UiObject p35, String p36, String p37, String p38, String p39)
    {
        okhttp3.MediaType$Companion v5_33;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "node");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "title");
        com.yunke.repository.model.TokerContactsModel v7_1 = new com.yunke.repository.model.TokerContactsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        com.yunke.helper.script.TokerTiktokVideoScript.C = 0;
        if (!android.text.TextUtils.isEmpty(p37)) {
            if ((p37) && ((p39 != null) && (p38 != 0))) {
                v7_1.setNickName(p37);
                v7_1.setCommentTime(p39);
                v7_1.setComment(p38);
                int v8_23 = com.yunke.helper.script.Script.a.n();
                int v10_46 = new StringBuilder();
                v10_46.append("name");
                v10_46.append(p37);
                v10_46.append("---comment");
                v10_46.append(p38);
                v10_46.append("---time");
                v10_46.append(p39);
                com.yunke.util.j.a(v8_23, v10_46.toString());
            }
            v5_33 = "";
        } else {
            v5_33 = p35.F();
            if (v5_33 == null) {
                v5_33 = "";
            }
            this.h0(v5_33, v7_1);
        }
        if (!this.p()) {
            int v8_35 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v8_35 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v8_35 = 0;
            }
            int v8_43 = v8_35.getKeywords();
            String v12_59 = new java.util.ArrayList();
            int v8_13 = v8_43.iterator();
            while (v8_13.hasNext()) {
                String v13_25 = v8_13.next();
                String v15_9 = ((String) v13_25);
                String v39_2 = v8_13;
                if ((v15_9.length() > 0) && (kotlin.text.StringsKt.contains$default(v7_1.getComment(), v15_9, 0, 2, 0))) {
                    v12_59.add(v13_25);
                }
                v8_13 = v39_2;
            }
            v7_1.setKeywords(kotlin.collections.CollectionsKt.joinToString$default(v12_59, ",", 0, 0, 0, 0, 0, 62, 0));
            void v0_1 = this.n0("匹配到联系人");
            String v12_0 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v12_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v12_0 = 0;
            }
            if ((v12_0.getSkipAuthorSwitch() != 1) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.TokerTiktokVideoScript.y, v7_1.getNickName()))) {
                String v12_14 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v12_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v12_14 = 0;
                }
                if ((v12_14.getFilterExecutedSwitch() != 1) || (!com.yunke.helper.script.TokerTiktokVideoScript.j.contains(v7_1.getNickName()))) {
                    if (!v0_1.p()) {
                        okhttp3.MultipartBody$Part$Companion v14_6 = com.yunke.rpa.api.By.a;
                        String v12_31 = p35.N(v14_6.B("的头像").w0(1));
                        if (v12_31 == null) {
                            v12_31 = p35.N(v14_6.B("用户头像").w0(1));
                        }
                        if ((!p37) || (android.text.TextUtils.isEmpty(p37))) {
                            int v22_0 = 2;
                            String v39_1 = 0;
                            int v23_4 = 1;
                            int v8_9 = "用户头像";
                            if (v12_31 != null) {
                                com.yunke.rpa.api.By.x(v14_6, v12_31.unwrap(), 0, 0, 4, 0);
                            } else {
                                v0_1.n0("第二次匹配失败");
                                com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                return 0;
                            }
                        } else {
                            v12_31 = p35.N(v14_6.R0(p37).w0(1));
                            if (v12_31 != null) {
                                if ((!v12_31.isEnabled()) || (!v12_31.isClickable())) {
                                    v22_0 = 2;
                                    v39_1 = 0;
                                    v23_4 = 1;
                                    String v16_4 = (v12_31.l().top + ((v12_31.l().bottom - v12_31.l().top) / 2));
                                    v8_9 = "用户头像";
                                    String v15_11 = (v12_31.l().left + ((v12_31.l().right - v12_31.l().left) / 2));
                                    com.yunke.rpa.api.By.t0(v14_6, v15_11, v16_4, 0, 0, 8, 0);
                                    com.yunke.repository.db.table.TokerTiktokAvatarModel v6_7 = v16_4;
                                    int v10_36 = com.yunke.helper.script.Script.a.n();
                                    String v13_30 = new StringBuilder();
                                    v13_30.append("x=");
                                    v13_30.append(v15_11);
                                    v13_30.append("---y=");
                                    v13_30.append(v6_7);
                                    com.yunke.util.j.a(v10_36, v13_30.toString());
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v12_31, 0, 0, 2, 0);
                                    v22_0 = 2;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "名称点击");
                                    v39_1 = 0;
                                    v23_4 = 1;
                                    v8_9 = "用户头像";
                                }
                            } else {
                                v0_1.n0("第二次匹配失败");
                                com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                return 0;
                            }
                        }
                        String v3_10 = com.yunke.helper.script.Script.a;
                        com.yunke.repository.db.table.TokerTiktokAvatarModel v6_11 = v3_10.n();
                        int v10_37 = v12_31.Q0();
                        String v13_31 = v12_31.r();
                        String v15_13 = Boolean.valueOf(v12_31.R0());
                        String v16_6 = v3_10;
                        String v3_12 = new StringBuilder();
                        v3_12.append("个人信息内容获取commentFrameArrayNode avaterNode=");
                        v3_12.append(v12_31);
                        v3_12.append(" ");
                        v3_12.append(v10_37);
                        v3_12.append("class=");
                        v3_12.append(v13_31);
                        v3_12.append(" visibleToUser=");
                        v3_12.append(v15_13);
                        com.yunke.util.j.a(v6_11, v3_12.toString());
                        v14_6.P0(1500);
                        com.yunke.util.j.a(v16_6.n(), "个人信息进入");
                        String v15_14 = v23_4;
                        com.yunke.repository.db.table.TokerTiktokAvatarModel v6_16 = v14_6.q("ImageView").v("更多").r(v15_14).P(3000);
                        if (v6_16 == null) {
                            v6_16 = v14_6.q("android.view.ViewGroup").v("更多").r(v15_14).P(2000);
                        }
                        if (v6_16 == null) {
                            v6_16 = com.yunke.rpa.uni.BySelector.Q(v14_6.X("com.ss.android.ugc.aweme:id/jg2").w0(v15_14), 0, v15_14, v39_1);
                        }
                        String v15_15;
                        int v10_42 = v16_6.n();
                        if (v6_16 == null) {
                            v15_15 = 0;
                        } else {
                            v15_15 = 1;
                        }
                        String v12_47;
                        if (v6_16 == null) {
                            v12_47 = 0;
                        } else {
                            v12_47 = v6_16.F();
                        }
                        java.util.Date v1_61;
                        if (v6_16 == null) {
                            v1_61 = 0;
                        } else {
                            v1_61 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v6_16, 0, 0, v22_0, 0));
                        }
                        com.yunke.repository.db.table.TokerTiktokAvatarModel v6_27 = new StringBuilder();
                        v6_27.append("个人信息内容获取moreNode !=");
                        v6_27.append(v15_15);
                        v6_27.append(" desc=");
                        v6_27.append(v12_47);
                        v6_27.append("  click=");
                        v6_27.append(v1_61);
                        com.yunke.util.j.a(v10_42, v6_27.toString());
                        v14_6.P0(1000);
                        com.yunke.repository.db.table.TokerTiktokAvatarModel v6_30 = v14_6.q("TextView").r0("抖音号").P(3000);
                        if (v6_30 != null) {
                            okhttp3.MediaType$Companion v5_6 = v6_30.Q0().substring(4);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "this as java.lang.String).substring(startIndex)");
                            v7_1.setThirdUserId(v5_6);
                            com.yunke.rpa.api.By.h(v14_6, 0, 0, 2, 0);
                            v14_6.P0(1000);
                            if (!com.yunke.helper.script.TokerProtectListManager.a.j(1, v7_1.getThirdUserId())) {
                                if (!v0_1.p()) {
                                    com.yunke.repository.db.table.TokerTiktokAvatarModel v6_34;
                                    okhttp3.MediaType$Companion v5_12 = com.yunke.rpa.uni.BySelector.Q(v14_6.q("TextView").n0("获赞"), 0, 1, 0);
                                    com.yunke.repository.db.AppDB$Companion v4_32 = v16_6.n();
                                    if (v5_12 == null) {
                                        v6_34 = 0;
                                    } else {
                                        v6_34 = 1;
                                    }
                                    String v12_51;
                                    if (v5_12 == null) {
                                        v12_51 = 0;
                                    } else {
                                        v12_51 = v5_12.u0();
                                    }
                                    String v12_52;
                                    if (v12_51 == null) {
                                        v12_52 = 0;
                                    } else {
                                        v12_52 = 1;
                                    }
                                    String v13_36;
                                    if (v5_12 == null) {
                                        v13_36 = 0;
                                    } else {
                                        String v13_34 = v5_12.u0();
                                        if (v13_34 == null) {
                                        } else {
                                            String v13_35 = v13_34.q();
                                            if (v13_35 == null) {
                                            } else {
                                                v13_36 = Integer.valueOf(v13_35.size());
                                            }
                                        }
                                    }
                                    com.yunke.repository.db.AppDB$Companion v4_36;
                                    String v15_19 = new StringBuilder();
                                    v15_19.append("个人信息内容获取likeDescNode =");
                                    v15_19.append(v6_34);
                                    v15_19.append(" likeDescNode parent=");
                                    v15_19.append(v12_52);
                                    v15_19.append("  children size=");
                                    v15_19.append(v13_36);
                                    com.yunke.util.j.a(v4_32, v15_19.toString());
                                    if (v5_12 == null) {
                                        v4_36 = 0;
                                    } else {
                                        com.yunke.repository.db.AppDB$Companion v4_34 = v5_12.u0();
                                        if (v4_34 == null) {
                                        } else {
                                            com.yunke.repository.db.AppDB$Companion v4_35 = v4_34.u0();
                                            if (v4_35 == null) {
                                            } else {
                                                v4_36 = v4_35.I(v14_6.q("TextView"));
                                            }
                                        }
                                    }
                                    if ((v4_36 == null) || (v4_36.size() != 6)) {
                                        com.yunke.repository.db.AppDB$Companion v4_37 = com.yunke.helper.accessibility.n.p();
                                        okhttp3.MediaType$Companion v5_16 = com.yunke.helper.accessibility.n.c0("获赞", v4_37);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_16, "findNumberBesideLabel(\"获赞\", numberNodes)");
                                        v7_1.setLike(v5_16);
                                        okhttp3.MediaType$Companion v5_18 = com.yunke.helper.accessibility.n.c0("粉丝", v4_37);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_18, "findNumberBesideLabel(\"粉丝\", numberNodes)");
                                        v7_1.setFollower(v5_18);
                                        com.yunke.repository.db.AppDB$Companion v4_38 = com.yunke.helper.accessibility.n.c0("关注", v4_37);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_38, "findNumberBesideLabel(\"关注\", numberNodes)");
                                        v7_1.setFollowing(v4_38);
                                    } else {
                                        okhttp3.MediaType$Companion v5_21 = v4_36.size();
                                        com.yunke.repository.db.table.TokerTiktokAvatarModel v6_1 = 0;
                                        while (v6_1 < v5_21) {
                                            int v10_25 = ((com.yunke.rpa.uni.UiObject) v4_36.get(v6_1)).Q0();
                                            if (v6_1 == null) {
                                                if (android.text.TextUtils.isEmpty(v10_25)) {
                                                    v10_25 = "0";
                                                }
                                                v7_1.setLike(v10_25);
                                            } else {
                                                if (v6_1 == 2) {
                                                    if (android.text.TextUtils.isEmpty(v10_25)) {
                                                        v10_25 = "0";
                                                    }
                                                    v7_1.setFollowing(v10_25);
                                                } else {
                                                    if (v6_1 == 4) {
                                                        if (android.text.TextUtils.isEmpty(v10_25)) {
                                                            v10_25 = "0";
                                                        }
                                                        v7_1.setFollower(v10_25);
                                                    }
                                                }
                                            }
                                            v6_1++;
                                        }
                                    }
                                    com.yunke.repository.db.AppDB$Companion v4_39 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                    if (v4_39 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                        v4_39 = 0;
                                    }
                                    int v10_47;
                                    com.yunke.repository.db.AppDB$Companion v4_54;
                                    if (v4_39.getFollowerMinSwitch() != 1) {
                                        v4_54 = 1000;
                                        v10_47 = 0;
                                    } else {
                                        v10_47 = 0;
                                        if (!kotlin.text.StringsKt.contains$default(v7_1.getFollower(), "万+", 0, 2, 0)) {
                                            if (!kotlin.text.StringsKt.contains$default(v7_1.getFollower(), "万", 0, 2, 0)) {
                                                com.yunke.repository.db.AppDB$Companion v4_46 = Integer.parseInt(v7_1.getFollower());
                                                okhttp3.MediaType$Companion v5_24 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v5_24 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v5_24 = 0;
                                                }
                                                if (v4_46 >= v5_24.getFollowerMin()) {
                                                }
                                            } else {
                                                com.yunke.repository.db.AppDB$Companion v4_47 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v4_47 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v4_47 = 0;
                                                }
                                                if (v4_47.getFollowerMin() > 10000) {
                                                    com.yunke.repository.db.AppDB$Companion v4_51 = (Double.parseDouble(kotlin.text.StringsKt.replace$default(v7_1.getFollower(), "万", "", 0, 4, 0)) * ((double) 10000));
                                                    com.yunke.repository.db.table.TokerTiktokAvatarModel v6_42 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                    if (v6_42 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v6_42 = 0;
                                                    }
                                                    if (v4_51 >= ((double) v6_42.getFollowerMin())) {
                                                    }
                                                }
                                            }
                                            java.util.Date v1_65 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v1_65 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v1_65 = 0;
                                            }
                                            java.util.Date v1_66 = v1_65.getFollowerMin();
                                            java.util.Date v2_30 = new StringBuilder();
                                            v2_30.append("粉丝数小于");
                                            v2_30.append(v1_66);
                                            v2_30.append("，查询下一个");
                                            v0_1.n0(v2_30.toString());
                                            java.util.Date v1_69 = com.yunke.rpa.api.By.a;
                                            com.yunke.rpa.api.By.h(v1_69, 0, 0, 2, 0);
                                            v1_69.P0(1000);
                                            com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                            return 0;
                                        } else {
                                            v4_54 = 1000;
                                        }
                                    }
                                    String v15_22;
                                    com.yunke.repository.db.table.TokerTiktokAvatarModel v6_44 = com.yunke.rpa.api.By.a;
                                    java.io.File v11_22 = v6_44.q("TextView").w("男男").P(v4_54);
                                    if (v11_22 != null) {
                                        v15_22 = 1;
                                    } else {
                                        v15_22 = 1;
                                        v11_22 = com.yunke.rpa.uni.BySelector.Q(v6_44.q("TextView").n0("男"), 0, 1, v10_47);
                                    }
                                    int v10_54 = v6_44.q("TextView").w("女女").P(v4_54);
                                    if (v10_54 == 0) {
                                        v10_54 = com.yunke.rpa.uni.BySelector.Q(v6_44.q("TextView").n0("女"), 0, v15_22, 0);
                                    }
                                    boolean v37_2;
                                    String v15_23;
                                    int v38_2;
                                    okhttp3.MultipartBody$Part$Companion v14_14;
                                    okhttp3.MediaType$Companion v5_36 = v6_44.q("TextView").z("男").x("岁").P(1000);
                                    if (v5_36 != null) {
                                        v38_2 = v10_54;
                                        v37_2 = v11_22;
                                        v14_14 = 0;
                                        v15_23 = 1;
                                    } else {
                                        v38_2 = v10_54;
                                        v37_2 = v11_22;
                                        v14_14 = 0;
                                        v15_23 = 1;
                                        v5_36 = com.yunke.rpa.uni.BySelector.Q(v6_44.q("TextView").r0("男").p0("岁"), 0, 1, 0);
                                    }
                                    java.io.File v11_25 = v8_9;
                                    int v10_60 = com.yunke.rpa.uni.BySelector.Q(v6_44.q("TextView").z("女").x("岁"), 0, v15_23, v14_14);
                                    if (v10_60 == 0) {
                                        v10_60 = com.yunke.rpa.uni.BySelector.Q(v6_44.q("TextView").r0("女").p0("岁"), 0, v15_23, v14_14);
                                    }
                                    if ((v38_2 == 0) && (v10_60 == 0)) {
                                        if ((!v37_2) && (v5_36 == null)) {
                                            int v8_26 = "";
                                        } else {
                                            v8_26 = "男";
                                        }
                                    } else {
                                        v8_26 = "女";
                                    }
                                    if (!android.text.TextUtils.isEmpty(v8_26)) {
                                        v7_1.setLabels(v8_26);
                                    }
                                    int v8_27 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                    if (v8_27 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                        v8_27 = 0;
                                    }
                                    if (v8_27.getSex() != 0) {
                                        int v8_29 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                        if (v8_29 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                            v8_29 = 0;
                                        }
                                        if ((v8_29.getSex() != 1) || ((v38_2 == 0) && (v10_60 == 0))) {
                                            String v9_24 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v9_24 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v9_24 = 0;
                                            }
                                            if ((v9_24.getSex() != 2) || ((!v37_2) && (v5_36 == null))) {
                                                if ((!v37_2) && ((v5_36 == null) && ((v38_2 == 0) && (v10_60 == 0)))) {
                                                    v0_1.n0("性别不符合条件，查询下一个");
                                                    com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                                    v6_44.P0(1000);
                                                    com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                                    return 0;
                                                }
                                            } else {
                                                v0_1.n0("性别为{男}不符合条件，查询下一个");
                                                com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                                v6_44.P0(1000);
                                                com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                                return 0;
                                            }
                                        } else {
                                            v0_1.n0("性别为{女}不符合条件，查询下一个");
                                            com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                            v6_44.P0(1000);
                                            com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                            return 0;
                                        }
                                    }
                                    if ((v5_36 == null) && (v10_60 == 0)) {
                                        com.yunke.repository.db.AppDB$Companion v4_56 = -1;
                                    } else {
                                        if (v5_36 == null) {
                                            if (v10_60 == 0) {
                                            } else {
                                                int v8_34 = String.valueOf(v10_60.F());
                                                String v9_27 = v10_60.Q0();
                                                if (android.text.TextUtils.isEmpty(v8_34)) {
                                                    v8_34 = v9_27;
                                                }
                                                v4_56 = v0_1.C(v8_34, "女");
                                            }
                                        } else {
                                            com.yunke.repository.db.AppDB$Companion v4_58 = String.valueOf(v5_36.F());
                                            int v8_36 = v5_36.Q0();
                                            if (android.text.TextUtils.isEmpty(v4_58)) {
                                                v4_58 = v8_36;
                                            }
                                            v4_56 = v0_1.C(v4_58, "男");
                                        }
                                    }
                                    if (v4_56 > null) {
                                        int v8_37 = v7_1.getLabels();
                                        String v9_30 = new StringBuilder();
                                        v9_30.append(v8_37);
                                        v9_30.append(",");
                                        v9_30.append(v4_56);
                                        v9_30.append("岁");
                                        v7_1.setLabels(v9_30.toString());
                                    }
                                    int v8_40 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                    if (v8_40 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                        v8_40 = 0;
                                    }
                                    if ((v8_40.getAgeGroupSwitch() != 1) || ((v5_36 == null) && (v10_60 == 0))) {
                                        okhttp3.MultipartBody$Part$Companion v14_16 = 1000;
                                    } else {
                                        if (v4_56 > null) {
                                            okhttp3.MediaType$Companion v5_40 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                            if (v5_40 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v5_40 = 0;
                                            }
                                            if (v5_40.getAgeGroupMin() < v4_56) {
                                                okhttp3.MediaType$Companion v5_42 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                if (v5_42 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v5_42 = 0;
                                                }
                                                if (v5_42.getAgeGroupMax() > v4_56) {
                                                    v14_16 = 1000;
                                                    if (v4_56 < null) {
                                                        v0_1.n0("年龄不符合，查询下一个");
                                                        com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                                        v6_44.P0(1000);
                                                        com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                                        return 0;
                                                    }
                                                    com.yunke.repository.db.AppDB$Companion v4_62;
                                                    com.yunke.repository.db.AppDB$Companion v4_61 = v6_44.q("TextView").r0("IP：").P(v14_16);
                                                    if (v4_61 == null) {
                                                        v4_62 = "";
                                                    } else {
                                                        v4_62 = String.valueOf(v4_61.getText());
                                                    }
                                                    if (!android.text.TextUtils.isEmpty(v4_62)) {
                                                        okhttp3.MediaType$Companion v5_46 = v7_1.getLabels();
                                                        int v8_45 = new StringBuilder();
                                                        v8_45.append(v5_46);
                                                        v8_45.append(",");
                                                        v8_45.append(v4_62);
                                                        v7_1.setLabels(v8_45.toString());
                                                    }
                                                    okhttp3.MediaType$Companion v5_49 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                    if (v5_49 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v5_49 = 0;
                                                    }
                                                    okhttp3.MultipartBody$Part$Companion v14_17;
                                                    if (v5_49.getLocations().isEmpty()) {
                                                        v14_17 = 0;
                                                    } else {
                                                        if (!android.text.TextUtils.isEmpty(v4_62)) {
                                                            com.yunke.repository.db.AppDB$Companion v4_64 = kotlin.text.StringsKt.replace$default(v4_62, "IP：", "", 0, 4, 0);
                                                            if (!android.text.TextUtils.isEmpty(v4_64)) {
                                                                okhttp3.MediaType$Companion v5_54 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                if (v5_54 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                    v5_54 = 0;
                                                                }
                                                                okhttp3.MediaType$Companion v5_55 = v5_54.getLocations();
                                                                com.yunke.repository.db.table.TokerTiktokAvatarModel v6_48 = new java.util.ArrayList();
                                                                okhttp3.MediaType$Companion v5_56 = v5_55.iterator();
                                                                while (v5_56.hasNext()) {
                                                                    String v9_17 = v5_56.next();
                                                                    if (kotlin.text.StringsKt.contains$default(v4_64, ((String) v9_17), 0, 2, 0)) {
                                                                        v6_48.add(v9_17);
                                                                    }
                                                                }
                                                                v14_17 = 0;
                                                                if (v6_48.isEmpty()) {
                                                                    v0_1.n0("地址不符合，查询下一个");
                                                                    java.util.Date v1_33 = com.yunke.rpa.api.By.a;
                                                                    com.yunke.rpa.api.By.h(v1_33, 0, 0, 2, 0);
                                                                    v1_33.P0(1000);
                                                                    com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                                                    return 0;
                                                                }
                                                            } else {
                                                                v0_1.n0("地址不符合，查询下一个");
                                                                com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                                                v6_44.P0(1000);
                                                                com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                                                return 0;
                                                            }
                                                        } else {
                                                            v0_1.n0("地址不符合，查询下一个");
                                                            com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                                            v6_44.P0(1000);
                                                            com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                                            return 0;
                                                        }
                                                    }
                                                    if (!v0_1.p()) {
                                                        com.yunke.repository.db.AppDB$Companion v4_67 = com.yunke.rpa.api.By.a;
                                                        okhttp3.MediaType$Companion v5_60 = com.yunke.rpa.uni.BySelector.Q(v4_67.R0("私密账号").m("TextView"), 0, 1, v14_17);
                                                        com.yunke.rpa.uni.UiObject vtmp261 = com.yunke.rpa.uni.BySelector.Q(v4_67.R0("账号已经注销").m("TextView"), 0, 1, v14_17);
                                                        if (v5_60 == null) {
                                                            if (vtmp261 == null) {
                                                                com.yunke.repository.db.table.TokerTiktokAvatarModel v6_51;
                                                                java.util.Date v1_1 = com.yunke.rpa.uni.BySelector.Q(v4_67.q("ImageView").z(v11_25), 0, 1, v14_17);
                                                                String v3_18 = com.yunke.helper.script.Script.a;
                                                                okhttp3.MediaType$Companion v5_62 = v3_18.n();
                                                                if (v1_1 == null) {
                                                                    v6_51 = 0;
                                                                } else {
                                                                    v6_51 = 1;
                                                                }
                                                                String v15_0;
                                                                String v16_0;
                                                                boolean v37_1;
                                                                int v8_49 = new StringBuilder();
                                                                v8_49.append("userAvatarNode!=null ");
                                                                v8_49.append(v6_51);
                                                                com.yunke.util.j.a(v5_62, v8_49.toString());
                                                                okhttp3.MediaType$Companion v5_0 = v0_1.L(v7_1.getComment(), p36, 1);
                                                                if (v1_1 == null) {
                                                                    v37_1 = v1_1;
                                                                    v16_0 = v5_0;
                                                                    v15_0 = 1;
                                                                } else {
                                                                    try {
                                                                        com.yunke.repository.db.table.TokerTiktokAvatarModel v6_54 = v0_1.S(v7_1.getThirdUserId());
                                                                        v4_67.P0(1000);
                                                                    } catch (Exception) {
                                                                        v0_1 = v0_1.x0(v15_0);
                                                                    }
                                                                    if (v6_54 != null) {
                                                                        v37_1 = v1_1;
                                                                        v16_0 = v5_0;
                                                                        v1_1 = v6_54.getUrl().length();
                                                                        if (v1_1 != null) {
                                                                            v7_1.setAvatar(v6_54.getUrl());
                                                                        } else {
                                                                            java.util.Date v1_77 = new java.io.File(v6_54.getImgPath());
                                                                            v5_0 = okhttp3.MultipartBody$Part.Companion;
                                                                            v1_1 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), v5_0.createFormData("file", v1_77.getName(), okhttp3.RequestBody.Companion.create(v1_77, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                                                            if (v1_1.body() == null) {
                                                                            } else {
                                                                                int v10_68;
                                                                                v1_1 = ((com.yunke.entity.YunkeDataEntity) v1_1.body());
                                                                                if (v1_1 == null) {
                                                                                    v10_68 = 0;
                                                                                } else {
                                                                                    v1_1 = ((com.yunke.common.net.entity.FileEntity) v1_1.getData());
                                                                                    if (v1_1 == null) {
                                                                                    } else {
                                                                                        v10_68 = v1_1.getFilePath();
                                                                                    }
                                                                                }
                                                                                String v9_34;
                                                                                if (v10_68 != 0) {
                                                                                    v9_34 = v10_68;
                                                                                } else {
                                                                                    v9_34 = "";
                                                                                }
                                                                                v1_1 = v9_34.length();
                                                                                if (v1_1 <= null) {
                                                                                } else {
                                                                                    v7_1.setAvatar(v9_34);
                                                                                    java.util.Date v2_36 = com.yunke.helper.UiApp.mContext;
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_36, "mContext");
                                                                                    java.util.Date v1_85 = com.yunke.repository.db.AppDB.Companion.get(v2_36).getAppAvatarDao();
                                                                                    v6_54.setUrl(v9_34);
                                                                                    v6_54.setUploadTime(new java.util.Date());
                                                                                    v1_85.updateAvatar(v6_54);
                                                                                    v6_54.setUrl(v9_34);
                                                                                    v1_1 = new java.util.Date();
                                                                                    v6_54.setUploadTime(v1_1);
                                                                                    v0_1 = v0_1.E0(v6_54);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.a(v3_18.n(), "个人信息获取的实体为空");
                                                                        try {
                                                                            com.yunke.repository.db.table.TokerTiktokAvatarModel v6_56 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                                                                            v6_56.setTiktokId(v7_1.getThirdUserId());
                                                                            v6_56.setCreateTime(new java.util.Date());
                                                                        } catch (Exception) {
                                                                            v37_1 = v1_1;
                                                                            v16_0 = v5_0;
                                                                            v1_1 = com.yunke.rpa.api.By.a;
                                                                            com.yunke.rpa.api.By.h(v1_1, 0, 0, 2, 0);
                                                                            v1_1.P0(1000);
                                                                            return 0;
                                                                        }
                                                                        com.yunke.util.j.a(v3_18.n(), "个人信息获取的实体为空1");
                                                                        v0_1 = v0_1.x0(0);
                                                                        v4_67.P0(1500);
                                                                        String v9_4 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "getInstance(\n           …iceImgUrl(UiApp.mContext)");
                                                                        com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v9_4);
                                                                        v4_67.P0(1500);
                                                                        String v9_5 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v9_4);
                                                                        if ((com.yunke.helper.utils.k.f()) && (v9_5 == null)) {
                                                                            v4_67.P0(1500);
                                                                        }
                                                                        int v10_11;
                                                                        com.yunke.repository.db.AppDB$Companion v4_1 = v3_18.n();
                                                                        if (v9_5 == null) {
                                                                            v10_11 = 0;
                                                                        } else {
                                                                            v10_11 = 1;
                                                                        }
                                                                        java.io.File v11_3;
                                                                        if (v6_56.getTiktokId().length() <= 0) {
                                                                            v11_3 = 0;
                                                                        } else {
                                                                            v11_3 = 1;
                                                                        }
                                                                        String v12_3 = new StringBuilder();
                                                                        v12_3.append("image!=null ");
                                                                        v12_3.append(0);
                                                                        v12_3.append("---rootBitmap=");
                                                                        v12_3.append(v10_11);
                                                                        v12_3.append("---");
                                                                        v12_3.append(v11_3);
                                                                        v12_3.append(" ");
                                                                        com.yunke.util.j.a(v4_1, v12_3.toString());
                                                                        v15_0 = 1;
                                                                        try {
                                                                            v0_1 = v0_1.x0(1);
                                                                        } catch (Exception) {
                                                                            v37_1 = v1_1;
                                                                            v16_0 = v5_0;
                                                                        }
                                                                        if ((v9_5 == null) || (v6_56.getTiktokId().length() <= 0)) {
                                                                            v37_1 = v1_1;
                                                                            v16_0 = v5_0;
                                                                            v15_0 = 1;
                                                                            v0_1 = v0_1.x0(1);
                                                                        } else {
                                                                            com.yunke.repository.db.AppDB$Companion v4_5 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                                                            String v12_6 = new StringBuilder();
                                                                            v12_6.append(v4_5);
                                                                            v12_6.append(java.io.File.separator);
                                                                            v12_6.append("tiktok");
                                                                            com.yunke.repository.db.AppDB$Companion v4_7 = v12_6.toString();
                                                                            java.io.File v11_7 = v3_18.n();
                                                                            String v12_7 = com.blankj.utilcode.util.h0.l(v4_7);
                                                                            String v13_7 = new StringBuilder();
                                                                            v13_7.append("ScreenCaptureManager xxxx=");
                                                                            v13_7.append(v12_7);
                                                                            v13_7.append(" rootBitmap!=null ");
                                                                            v15_0 = 1;
                                                                            v13_7.append(1);
                                                                            String v9_7;
                                                                            com.yunke.util.j.a(v11_7, v13_7.toString());
                                                                            String v12_11 = v7_1.getThirdUserId();
                                                                            String v13_9 = new StringBuilder();
                                                                            v13_9.append(v12_11);
                                                                            v13_9.append(".webp");
                                                                            java.io.File v11_9 = new java.io.File(v4_7, v13_9.toString());
                                                                            com.yunke.repository.db.AppDB$Companion v4_11 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v9_5, v1_1.l().left, v1_1.l().top, v1_1.l().width(), v1_1.l().height()));
                                                                            if (android.os.Build$VERSION.SDK_INT < 30) {
                                                                                v9_7 = android.graphics.Bitmap$CompressFormat.WEBP;
                                                                            } else {
                                                                                v9_7 = com.yunke.helper.script.i.a();
                                                                            }
                                                                            com.yunke.repository.db.AppDB$Companion v4_12 = com.blankj.utilcode.util.l0.u0(v4_11, v11_9, v9_7);
                                                                            String v9_8 = v3_18.n();
                                                                            String v12_19 = new StringBuilder();
                                                                            v12_19.append("ScreenCaptureManager saveAvatar ");
                                                                            v12_19.append(v4_12);
                                                                            com.yunke.util.j.a(v9_8, v12_19.toString());
                                                                            if (v4_12 == null) {
                                                                            } else {
                                                                                com.yunke.repository.db.AppDB$Companion v4_13 = v11_9.getAbsolutePath();
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "avatarFile.absolutePath");
                                                                                v6_56.setImgPath(v4_13);
                                                                                com.yunke.repository.db.AppDB$Companion v4_14 = com.yunke.repository.db.AppDB.Companion;
                                                                                String v9_10 = com.yunke.helper.UiApp.mContext;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_10, "mContext");
                                                                                v4_14.get(v9_10).getAppAvatarDao().insertAvatar(v6_56);
                                                                                v0_1 = v0_1.j(v6_56);
                                                                                String v12_24 = com.yunke.common.i.d().getUserId();
                                                                                String v13_14 = com.yunke.common.i.d().getToken();
                                                                                v37_1 = v1_1;
                                                                                v1_1 = v11_9.getName();
                                                                                int v38_1 = v3_18;
                                                                                v16_0 = v5_0;
                                                                                v5_0 = okhttp3.MediaType.Companion;
                                                                                v1_1 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(v12_24, v13_14, okhttp3.MultipartBody$Part.Companion.createFormData("file", v1_1, okhttp3.RequestBody.Companion.create(v11_9, v5_0.parse("*/*")))).execute().body());
                                                                                if (v1_1 == null) {
                                                                                    v1_1 = 0;
                                                                                } else {
                                                                                    v1_1 = ((com.yunke.common.net.entity.FileEntity) v1_1.getData());
                                                                                    if (v1_1 == null) {
                                                                                    } else {
                                                                                        v1_1 = v1_1.getFilePath();
                                                                                    }
                                                                                }
                                                                                String v9_16;
                                                                                if (v1_1 != null) {
                                                                                    v9_16 = v1_1;
                                                                                } else {
                                                                                    v9_16 = "";
                                                                                }
                                                                                java.util.Date v1_7 = v38_1.n();
                                                                                java.util.Date v2_4 = new StringBuilder();
                                                                                v2_4.append("uploadAvatar fileUrl ");
                                                                                v2_4.append(v9_16);
                                                                                v2_4.append(" ");
                                                                                com.yunke.util.j.a(v1_7, v2_4.toString());
                                                                                v1_1 = v9_16.length();
                                                                                if (v1_1 <= null) {
                                                                                } else {
                                                                                    v7_1.setAvatar(v9_16);
                                                                                    java.util.Date v1_8 = com.yunke.helper.UiApp.mContext;
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "mContext");
                                                                                    java.util.Date v1_10 = v4_14.get(v1_8).getAppAvatarDao();
                                                                                    v6_56.setUrl(v9_16);
                                                                                    v6_56.setUploadTime(new java.util.Date());
                                                                                    v1_10.updateAvatar(v6_56);
                                                                                    v6_56.setUrl(v9_16);
                                                                                    v1_1 = new java.util.Date();
                                                                                    v6_56.setUploadTime(v1_1);
                                                                                    v0_1 = v0_1.E0(v6_56);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (!v0_1.p()) {
                                                                    String v13_15;
                                                                    java.util.Date v1_13 = com.yunke.helper.script.Script.a;
                                                                    java.util.Date v2_8 = v1_13.n();
                                                                    if (!v37_1) {
                                                                        v13_15 = 0;
                                                                    } else {
                                                                        v13_15 = v15_0;
                                                                    }
                                                                    String v3_3 = new StringBuilder();
                                                                    v3_3.append("个人信息");
                                                                    v3_3.append(v13_15);
                                                                    com.yunke.util.j.a(v2_8, v3_3.toString());
                                                                    if (v0_1.A()) {
                                                                        v0_1.B(v7_1);
                                                                    }
                                                                    if (!v0_1.p()) {
                                                                        java.util.Date v1_14 = v1_13.n();
                                                                        int v10_14 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                        if (v10_14 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v10_14 = 0;
                                                                        }
                                                                        java.util.Date v2_11 = v10_14.getDirectMsgSwitch();
                                                                        int v10_15 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                                                                        if (v10_15 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v10_15 = 0;
                                                                        }
                                                                        String v13_16;
                                                                        okhttp3.MediaType$Companion v5_2;
                                                                        String v3_5 = v10_15.getCommentSwitch();
                                                                        com.yunke.repository.db.AppDB$Companion v4_17 = new StringBuilder();
                                                                        v4_17.append("mTaskConfig.directMsgSwitch==");
                                                                        v4_17.append(v2_11);
                                                                        v4_17.append("---mTaskConfig.commentSwitch==");
                                                                        v4_17.append(v3_5);
                                                                        com.yunke.util.j.a(v1_14, v4_17.toString());
                                                                        if (!android.text.TextUtils.isEmpty(v16_0)) {
                                                                            v13_16 = 0;
                                                                            v5_2 = v16_0;
                                                                        } else {
                                                                            v13_16 = 0;
                                                                            v5_2 = v0_1.L(v7_1.getComment(), p36, 0);
                                                                        }
                                                                        if ((v0_1.g0()) && ((!android.text.TextUtils.isEmpty(v5_2)) && (!v0_1.t(v5_2, v7_1)))) {
                                                                            java.util.Date v1_20 = com.yunke.rpa.api.By.a;
                                                                            v1_20.P0(1000);
                                                                            com.yunke.rpa.api.By.h(v1_20, v13_16, v13_16, 2, 0);
                                                                            v1_20.P0(1000);
                                                                        }
                                                                        if (!v0_1.p()) {
                                                                            if ((v0_1.p0()) && (!android.text.TextUtils.isEmpty(v5_2))) {
                                                                                v0_1.v0(p35, v7_1, v5_2);
                                                                            }
                                                                            if ((!v0_1.p()) && (!com.yunke.helper.script.TokerTiktokVideoScript.j.contains(v7_1.getNickName()))) {
                                                                                com.yunke.helper.script.TokerTiktokVideoScript.j.add(v7_1.getNickName());
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                return v7_1;
                                                            } else {
                                                                v7_1.setCustomerType(2);
                                                                com.yunke.rpa.api.By.h(v4_67, 0, 0, 2, v14_17);
                                                                v4_67.P0(1000);
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "账号已经注销过滤");
                                                                return v7_1;
                                                            }
                                                        } else {
                                                            v7_1.setCustomerType(1);
                                                            com.yunke.rpa.api.By.h(v4_67, 0, 0, 2, v14_17);
                                                            v4_67.P0(1000);
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "私密账号过滤");
                                                            return v7_1;
                                                        }
                                                    } else {
                                                        return v14_17;
                                                    }
                                                }
                                            }
                                            v0_1.n0("年龄不符合，查询下一个");
                                            com.yunke.rpa.api.By.h(v6_44, 0, 0, 2, 0);
                                            v6_44.P0(1000);
                                            com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                            return 0;
                                        }
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                                java.util.Date v1_40 = v16_6.n();
                                java.util.Date v2_19 = v7_1.getThirdUserId();
                                String v3_6 = v7_1.getNickName();
                                com.yunke.repository.db.AppDB$Companion v4_24 = new StringBuilder();
                                v4_24.append("白名单命中，跳过 id=");
                                v4_24.append(v2_19);
                                v4_24.append(" name=");
                                v4_24.append(v3_6);
                                com.yunke.util.j.a(v1_40, v4_24.toString());
                                com.yunke.rpa.api.By.h(v14_6, 0, 0, 2, 0);
                                v14_6.P0(1000);
                                return 0;
                            }
                        } else {
                            com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                            com.yunke.util.j.a(v16_6.n(), "个人信息内容获取失败");
                            if (v14_6.q("android.widget.ImageView").v("放大评论区").w0(1).P(1000) == null) {
                                if ((!android.text.TextUtils.isEmpty(p37)) || ((android.text.TextUtils.isEmpty(v5_33)) || (v14_6.z(v5_33).w0(1).P(1000) == null))) {
                                    if ((p38 == 0) || (v14_6.R0(p38).w0(1).P(1000) == null)) {
                                        com.yunke.rpa.api.By.h(v14_6, 0, 0, 2, 0);
                                        v14_6.P0(1000);
                                        com.yunke.util.j.a(v16_6.n(), "个人信息内容返回");
                                        return 0;
                                    } else {
                                        com.yunke.util.j.a(v16_6.n(), "没有进入到个人信息页33");
                                        return 0;
                                    }
                                } else {
                                    com.yunke.util.j.a(v16_6.n(), "没有进入到个人信息页22");
                                    return 0;
                                }
                            } else {
                                com.yunke.util.j.a(v16_6.n(), "没有进入到个人信息页");
                                return 0;
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                    v0_1.n0("过滤当前用户");
                    com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                    return 0;
                }
            } else {
                v0_1.n0("跳过视频作者");
                com.yunke.helper.script.TokerTiktokVideoScript.C = 1;
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final java.util.List u()
    {
        String v5_0;
        java.util.List v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        boolean v1_1 = v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(1000);
        StringBuilder v3_0 = com.yunke.helper.script.Script.a;
        String v4_0 = v3_0.n();
        if (!v1_1) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        String v6_1 = new StringBuilder();
        v6_1.append("commentRvNode!=null ");
        v6_1.append(v5_0);
        v6_1.append(" ");
        com.yunke.util.j.a(v4_0, v6_1.toString());
        if (v1_1) {
            java.util.List v0_4 = v1_1.I(v0_0.q("android.widget.FrameLayout").j(v1_1.l()).w0(1));
            boolean v1_3 = v3_0.n();
            String v2_0 = v0_4.size();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("commentFrameArrayNode ");
            v3_2.append(v2_0);
            v3_2.append(" ");
            com.yunke.util.j.a(v1_3, v3_2.toString());
            if (v0_4.isEmpty()) {
                v0_4 = kotlin.collections.CollectionsKt.emptyList();
            }
            return v0_4;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final void w0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.TokerTiktokVideoScript.B = p2;
        return;
    }

    public final boolean y0(com.yunke.repository.model.TiktokTaskConfigModel p20, String p21, Boolean p22, boolean p23, com.yunke.repository.db.table.AppInstanceModel p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "taskConfig");
        void v0_1 = this.o0();
        com.yunke.helper.script.TokerTiktokVideoScript.I = 0;
        com.yunke.helper.script.TokerTiktokVideoScript.o = 0;
        com.yunke.helper.script.TokerTiktokVideoScript.p = 0;
        com.yunke.helper.script.TokerTiktokVideoScript.r = 0;
        com.yunke.helper.script.TokerTiktokVideoScript.s = 0;
        if (p22 != null) {
            com.yunke.helper.script.TokerTiktokVideoScript.p = p22.booleanValue();
            com.yunke.helper.script.TokerTiktokVideoScript.q = System.currentTimeMillis();
            int v5_3 = com.yunke.helper.script.Script.a.n();
            int v7_1 = new StringBuilder();
            v7_1.append("isAuto----");
            v7_1.append(com.yunke.helper.script.TokerTiktokVideoScript.p);
            com.yunke.util.j.a(v5_3, v7_1.toString());
        }
        int v5_5;
        if (p20.getIndustryStrategy() != 2) {
            v5_5 = 0;
        } else {
            v5_5 = 1;
        }
        com.yunke.helper.script.TokerTiktokVideoScript.v = v5_5;
        com.yunke.helper.script.TokerTiktokVideoScript.F = 0;
        com.yunke.helper.script.TokerTiktokVideoScript.E = 0;
        v0_1.U().getVideos().clear();
        com.yunke.helper.script.TokerTiktokVideoScript.t.clear();
        com.yunke.helper.script.TokerTiktokVideoScript.u.clear();
        v0_1.U().setExecuteUser(0);
        if (p21 != null) {
            if (!p23) {
                p20.setFollowMax((p20.getFollowMax() - p20.getTodayMatch()));
            }
            com.yunke.helper.script.TokerTiktokVideoScript.n = p21;
        }
        int v5_13 = v0_1.A0(p20, p21, p24);
        void v0_2 = v0_1.i0(p20, p24);
        String v1_11 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v1_11.setType("185");
        v1_11.setCount(1);
        String v3_4 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v3_4.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v3_4.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.TokerTiktokVideoScript.a.p()) {
            if ((v5_13 == 0) || (com.yunke.helper.script.TokerTiktokVideoScript.I)) {
                java.util.List v6_5 = 3;
            } else {
                v6_5 = 1;
            }
            v3_4.setStatus(v6_5);
        } else {
            v3_4.setStatus(2);
        }
        java.util.List v6_7 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v6_7.setType(1);
        String v9_21 = com.yunke.helper.script.TokerTiktokVideoScript.f;
        if (v9_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v9_21 = 0;
        }
        String v9_13;
        if (v9_21.getDirectMsgSwitch() != 1) {
            String v9_6 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v9_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v9_6 = 0;
            }
            if (v9_6.getCommentSwitch() == 1) {
                String v9_8 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v9_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v9_8 = 0;
                }
                if (v9_8.getCommentAiSwitch() == 0) {
                    String v9_10 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                    if (v9_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v9_10 = 0;
                    }
                    if (!v9_10.getComments().isEmpty()) {
                        String v9_14 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                        if (v9_14 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v9_14 = 0;
                        }
                        v9_13 = kotlin.collections.CollectionsKt.joinToString$default(v9_14.getComments(), 0, 0, 0, 0, 0, 0, 63, 0);
                        v6_7.setContent(v9_13);
                        v3_4.setContents(kotlin.collections.CollectionsKt.listOf(v6_7));
                        v1_11.setInfo(v3_4);
                        com.yunke.helper.task.TaskId.putStatsCountModel(v1_11);
                        if (!v0_2.p()) {
                            return v5_13;
                        } else {
                            if ((p21 != null) && (p21.length() != 0)) {
                                v0_2.m0(p21, 0);
                            }
                            if (!com.yunke.helper.script.TokerTiktokVideoScript.r) {
                                if (com.yunke.helper.script.TokerTiktokVideoScript.I) {
                                    Object[] v2_0 = new Object[0];
                                    com.blankj.utilcode.util.ToastUtils.S("没有点数了", v2_0);
                                }
                                return 0;
                            } else {
                                com.yunke.helper.task.TaskId.get().mTaskKey = 0;
                                Object[] v2_3 = new StringBuilder();
                                v2_3.append("111--");
                                v2_3.append(com.yunke.helper.task.TaskId.get().mTaskKey);
                                com.yunke.util.j.a("isHasPrivateSendComment", v2_3.toString());
                                return 1;
                            }
                        }
                    }
                }
            }
            v9_13 = "AI生成内容";
        } else {
            String v9_1 = com.yunke.helper.script.TokerTiktokVideoScript.f;
            if (v9_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v9_1 = 0;
            }
            if (v9_1.getDirectMsgAiSwitch() != 0) {
            } else {
                String v9_3 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                if (v9_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v9_3 = 0;
                }
                if (v9_3.getDirectMsgs().isEmpty()) {
                } else {
                    String v9_15 = com.yunke.helper.script.TokerTiktokVideoScript.f;
                    if (v9_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v9_15 = 0;
                    }
                    v9_13 = kotlin.collections.CollectionsKt.joinToString$default(v9_15.getDirectMsgs(), 0, 0, 0, 0, 0, 0, 63, 0);
                }
            }
        }
    }
}
