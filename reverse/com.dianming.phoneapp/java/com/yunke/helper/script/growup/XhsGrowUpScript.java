package com.yunke.helper.script.growup;
public final class XhsGrowUpScript {
    public static final com.yunke.helper.script.growup.XhsGrowUpScript a = None;
    private static final String b = "小红书发布任务";
    private static final String c = "浏览发现笔记";
    private static final String d = "浏览本地笔记";
    private static final String e = "搜索浏览";
    private static java.util.List f;
    private static com.yunke.repository.model.TiktokGrowUpHistoryEntity g;
    private static java.util.List h;
    private static long i;
    private static long j;
    private static boolean k;
    private static long l;
    private static int m;
    private static final java.util.List n;
    private static int o;
    public static final int p;

    static XhsGrowUpScript()
    {
        com.yunke.helper.script.growup.XhsGrowUpScript.a = new com.yunke.helper.script.growup.XhsGrowUpScript();
        com.yunke.helper.script.growup.XhsGrowUpScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growup.XhsGrowUpScript.g = new com.yunke.repository.model.TiktokGrowUpHistoryEntity(0, 0, 0, 0, 0, 31, 0);
        com.yunke.helper.script.growup.XhsGrowUpScript.h = new java.util.ArrayList();
        com.yunke.helper.script.growup.XhsGrowUpScript.n = new java.util.ArrayList();
        com.yunke.helper.script.growup.XhsGrowUpScript.p = 8;
        return;
    }

    private XhsGrowUpScript()
    {
        return;
    }

    public static synthetic boolean B(com.yunke.helper.script.growup.XhsGrowUpScript p0, com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.A(p1, p2);
    }

    private final boolean C(com.yunke.repository.model.TiktokGrowUpTaskModel p11, com.yunke.repository.db.table.AppInstanceModel p12)
    {
        int v0_3 = com.yunke.helper.script.Script.a.n();
        int v1_3 = com.yunke.helper.script.growup.XhsGrowUpScript.f.size();
        int v2_2 = new StringBuilder();
        v2_2.append("开始任务，个数");
        v2_2.append(v1_3);
        com.yunke.util.j.a(v0_3, v2_2.toString());
        this.c();
        int v0_2 = com.yunke.helper.script.growup.XhsGrowUpScript.f.size();
        com.yunke.helper.script.growup.XhsGrowUpScript.m = v0_2;
        int v2_0 = 0;
        boolean v3_0 = 0;
        while (v2_0 < v0_2) {
            if (!this.b()) {
                if (!this.q(this.d())) {
                    String v5_3 = this.m();
                    StringBuilder v6_0 = com.yunke.helper.script.Script.a;
                    String v7_0 = v6_0.n();
                    String v8_1 = new StringBuilder();
                    v8_1.append("任务名称");
                    v8_1.append(v5_3);
                    com.yunke.util.j.a(v7_0, v8_1.toString());
                    if (!this.E(v5_3, p12, p11)) {
                        if (this.b()) {
                            boolean v3_1 = v6_0.n();
                            StringBuilder v6_2 = new StringBuilder();
                            v6_2.append("任务中断");
                            v6_2.append(1);
                            v6_2.append(v5_3);
                            com.yunke.util.j.a(v3_1, v6_2.toString());
                            if (!this.b()) {
                                v3_0 = 1;
                            } else {
                                return 0;
                            }
                        }
                    } else {
                        boolean v3_3 = v6_0.n();
                        StringBuilder v6_4 = new StringBuilder();
                        v6_4.append("任务结果");
                        v6_4.append(1);
                        v6_4.append(v5_3);
                        com.yunke.util.j.a(v3_3, v6_4.toString());
                        if (!this.b()) {
                        } else {
                            return 0;
                        }
                    }
                    v2_0++;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        }
        if (!com.yunke.helper.script.growup.XhsGrowUpScript.k) {
            return v3_0;
        } else {
            return 1;
        }
    }

    static synthetic boolean D(com.yunke.helper.script.growup.XhsGrowUpScript p0, com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.C(p1, p2);
    }

    private final boolean E(String p17, com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.model.TiktokGrowUpTaskModel p19)
    {
        void v16_1 = this.c();
        void v3 = v16_1;
        if (!v3.q(v16_1.d())) {
            long v4_0 = (com.yunke.helper.script.growup.XhsGrowUpScript.j - v3.d());
            if (!v3.b()) {
                if ((v4_0 <= 1200000) || (com.yunke.helper.script.growup.XhsGrowUpScript.f.size() <= 1)) {
                    long v14 = v4_0;
                } else {
                    v14 = 1200000;
                }
                p19.setLookVideoNumber(kotlin.random.Random.Default.nextInt(10, 20));
                String v1_8 = com.yunke.helper.script.Script.a.n();
                long v4_3 = new StringBuilder();
                v4_3.append("进行");
                v4_3.append(p17);
                v4_3.append("---任务");
                com.yunke.util.j.a(v1_8, v4_3.toString());
                com.yunke.helper.script.growup.XhsGrowUpScript.g.setStartTime(System.currentTimeMillis());
                com.yunke.helper.script.growup.XhsGrowUpScript.g.getLookTypeName().add(p17);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p17);
                if (!kotlin.jvm.internal.Intrinsics.areEqual("小红书发布任务", p17)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("浏览发现笔记", p17)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("浏览本地笔记", p17)) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual("搜索浏览", p17)) || (!com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.K(p19, p18, Boolean.TRUE, 0, v14))) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                            if (!com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.M(p19, p18, Boolean.TRUE, 0, v14)) {
                                return 0;
                            } else {
                                return 1;
                            }
                        }
                    } else {
                        if (!com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.J(p19, p18, Boolean.TRUE, 0, v14)) {
                            return 0;
                        } else {
                            return 1;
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

    static synthetic boolean F(com.yunke.helper.script.growup.XhsGrowUpScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGrowUpTaskModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.E(p1, p2, p3);
    }

    private final void a()
    {
        com.yunke.helper.script.growup.XhsGrowUpScript.h.add(com.yunke.helper.script.growup.XhsGrowUpScript.g);
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.growup.XhsGrowUpScript.o;
            if (v2_1 == null) {
                com.yunke.helper.script.growup.XhsGrowUpScript.o = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "成长任务主动中断");
            }
        }
        return v1;
    }

    private final void c()
    {
        com.yunke.helper.script.growup.XhsGrowUpScript.g.setTaskContent("");
        com.yunke.helper.script.growup.XhsGrowUpScript.g.setLookNumber(0);
        com.yunke.helper.script.growup.XhsGrowUpScript.g.setEndTime(0);
        com.yunke.helper.script.growup.XhsGrowUpScript.g.setLookTypeName(new java.util.ArrayList());
        com.yunke.helper.script.growup.XhsGrowUpScript.g.setStartTime(0);
        return;
    }

    private final long d()
    {
        return (System.currentTimeMillis() - com.yunke.helper.script.growup.XhsGrowUpScript.i);
    }

    private final long j()
    {
        return ((long) kotlin.random.Random.Default.nextInt(30, 41));
    }

    private final com.yunke.repository.model.XHSExecuteUserModel k()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.repository.model.XHSExecuteUserModel v2_0 = new com.yunke.repository.model.XHSExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        boolean v0_6 = com.yunke.rpa.api.By.a;
        String v1_4 = v0_6.q("android.widget.TextView").n0("我").P(1000);
        if (v1_4 != null) {
            String v3_12 = v1_4.u0();
            String v5_1 = 0;
            String v6_4 = 0;
            if ((v3_12 == null) || ((!v3_12.isClickable()) || (!v3_12.isEnabled()))) {
                com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v3_12, 0, 0, 2, 0);
            }
            String v8_5;
            v0_6.P0(2500);
            this.o();
            String v1_8 = v0_6.D("头像,").P(3000);
            String v3_15 = com.yunke.helper.script.Script.a;
            String v4_3 = v3_15.n();
            String v7_6 = 1;
            if (v1_8 == null) {
                v8_5 = 0;
            } else {
                v8_5 = 1;
            }
            String v9_6;
            if (v1_8 == null) {
                v9_6 = 0;
            } else {
                v9_6 = v1_8.l();
            }
            StringBuilder v10_4 = new StringBuilder();
            v10_4.append("userAvatarNode!=null ");
            v10_4.append(v8_5);
            v10_4.append(" bounds=");
            v10_4.append(v9_6);
            com.yunke.util.j.a(v4_3, v10_4.toString());
            if (v1_8 != null) {
                boolean v0_10 = com.yunke.rpa.uni.BySelector.G(v0_6.n(v1_8.l().right, v1_8.l().top, com.blankj.utilcode.util.g1.d(), v1_8.l().bottom).m("TextView"), 0, 1, 0);
                String v3_17 = v3_15.n();
                if (!v0_10) {
                    v7_6 = 0;
                }
                String v4_8 = new StringBuilder();
                v4_8.append("tvArray!=null ");
                v4_8.append(v7_6);
                com.yunke.util.j.a(v3_17, v4_8.toString());
                if ((v0_10) && (!v0_10.isEmpty())) {
                    String v3_1 = v0_10.size();
                    String v4_1 = "";
                    String v7_0 = "";
                    while (v6_4 < v3_1) {
                        if (!this.b()) {
                            String v8_4 = com.yunke.helper.script.Script.a.n();
                            String v9_3 = ((com.yunke.rpa.uni.UiObject) v0_10.get(v6_4)).Q0();
                            StringBuilder v10_2 = new StringBuilder();
                            v10_2.append("tvArray[");
                            v10_2.append(v6_4);
                            v10_2.append("] ");
                            v10_2.append(v9_3);
                            v10_2.append(" ");
                            com.yunke.util.j.a(v8_4, v10_2.toString());
                            if (v6_4 == null) {
                                v7_0 = ((com.yunke.rpa.uni.UiObject) v0_10.get(v6_4)).Q0();
                            }
                            v6_4++;
                        } else {
                            return v2_0;
                        }
                    }
                    String v3_7;
                    boolean v0_1 = com.yunke.rpa.api.By.a;
                    String v3_4 = v0_1.q("TextView").r0("小红书号：").P(2000);
                    if (v3_4 == null) {
                        v3_7 = 0;
                    } else {
                        String v3_5 = v3_4.Q0();
                        if (v3_5 == null) {
                        } else {
                            String v3_6 = v3_5.substring(5);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "this as java.lang.String).substring(startIndex)");
                            if (v3_6 == null) {
                            } else {
                                v3_7 = kotlin.text.StringsKt.trim(v3_6).toString();
                            }
                        }
                    }
                    String v3_9 = String.valueOf(v3_7);
                    boolean v0_4 = v0_1.q("TextView").r0("IP属地：").P(2000);
                    if (v0_4) {
                        v5_1 = v0_4.Q0();
                    }
                    if ((v5_1 != null) && (!android.text.TextUtils.isEmpty(v5_1))) {
                        v4_1 = v5_1;
                    }
                    v2_0.setSign(v4_1);
                    v2_0.setNickName(v7_0);
                    v2_0.setThirdUserId(v3_9);
                }
                return v2_0;
            }
        }
        return v2_0;
    }

    private final String l(java.util.List p3, java.util.List p4)
    {
        String v0_2 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.minus(p3, p4), kotlin.random.Random.Default));
        p4.add(v0_2);
        if (p4.size() == p3.size()) {
            p4.clear();
        }
        return v0_2;
    }

    private final String m()
    {
        return this.l(com.yunke.helper.script.growup.XhsGrowUpScript.f, com.yunke.helper.script.growup.XhsGrowUpScript.n);
    }

    private final void o()
    {
        int v0 = 0;
        while (!this.b()) {
            v0++;
            this.z();
            com.yunke.rpa.api.By.a.P0(700);
            if (v0 >= 5) {
                break;
            }
        }
        return;
    }

    private final boolean q(long p3)
    {
        if (com.yunke.helper.script.growup.XhsGrowUpScript.j > p3) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void s()
    {
        String v0_2 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("无障碍权限");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_1, v2_1.toString());
        return;
    }

    private final void v(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.XhsGrowUpScript.l) > 1000) {
            com.yunke.helper.script.growup.XhsGrowUpScript.l = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final void z()
    {
        if (!this.b()) {
            int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) v6) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), v6, 1500, 0, 0, 64, 0);
            return;
        } else {
            return;
        }
    }

    public final boolean A(com.yunke.repository.model.TiktokGrowUpTaskModel p9, com.yunke.repository.db.table.AppInstanceModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskModel");
        com.yunke.helper.script.growup.XhsGrowUpScript.f.clear();
        com.yunke.helper.script.growup.XhsGrowUpScript.n.clear();
        com.yunke.helper.script.growup.XhsGrowUpScript.h.clear();
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            if (!this.b()) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_GROW_UP");
                if (this.r("3", p9.getInteraction())) {
                    com.yunke.helper.script.growup.XhsGrowUpScript.f.add("浏览发现笔记");
                }
                if (!android.text.TextUtils.isEmpty(p9.getIndustry())) {
                    com.yunke.helper.script.growup.XhsGrowUpScript.f.add("搜索浏览");
                }
                if (this.r("4", p9.getInteraction())) {
                    com.yunke.helper.script.growup.XhsGrowUpScript.f.add("浏览本地笔记");
                }
                this.v("正在启动小红书，请勿操作");
                if (p10 != null) {
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p10.getIndex());
                    this.n();
                } else {
                    String v4_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.i(v4_4);
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                    this.n();
                }
                String v3_6 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "mContext");
                String v0_28 = com.yunke.helper.utils.AppUtils.a.l(v3_6);
                String v2_12 = com.yunke.helper.script.Script.a;
                String v3_7 = v2_12.n();
                String v4_6 = new StringBuilder();
                v4_6.append("appVersion:");
                v4_6.append(v0_28);
                com.yunke.util.j.a(v3_7, v4_6.toString());
                String v3_9 = new StringBuilder();
                v3_9.append("已装版本：小红书V");
                v3_9.append(v0_28);
                this.v(v3_9.toString());
                com.yunke.helper.script.util.WeworkScriptUtil.a.l();
                if (!this.b()) {
                    com.yunke.rpa.api.By.a.P0(5000);
                    if (!this.b()) {
                        if (this.u()) {
                            if (!this.b()) {
                                com.yunke.helper.script.growup.XhsGrowUpScript.j = (((long) 60000) * this.j());
                                String v0_4 = v2_12.n();
                                String v4_1 = new StringBuilder();
                                v4_1.append("总时长");
                                v4_1.append(com.yunke.helper.script.growup.XhsGrowUpScript.j);
                                com.yunke.util.j.a(v0_4, v4_1.toString());
                                com.yunke.helper.script.growup.XhsGrowUpScript.i = System.currentTimeMillis();
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                this.k();
                                if (!this.b()) {
                                    String v2_4 = java.util.UUID.randomUUID().toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "randomUUID().toString()");
                                    p9.setBatchId(kotlin.text.StringsKt.replace$default(v2_4, "-", "", 0, 4, 0));
                                    if (this.C(p9, p10)) {
                                        return 1;
                                    } else {
                                        this.s();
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
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
            return 0;
        }
    }

    public final String e(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "input");
        return kotlin.text.StringsKt.substringAfter$default(p4, " ", 0, 2, 0);
    }

    public final String f(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "input");
        return kotlin.text.StringsKt.substringAfterLast$default(p4, " ", 0, 2, 0);
    }

    public final String g(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        String v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {" "}), 0, 0, 6, 0);
        if (v8_1.size() < 2) {
            return "";
        } else {
            return ((String) v8_1.get((v8_1.size() - 2)));
        }
    }

    public final String h(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "input");
        String v12_1 = kotlin.text.StringsKt.split$default(p12, new String[] {" "}), 0, 0, 6, 0);
        if (v12_1.size() <= 2) {
            return "";
        } else {
            return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.drop(v12_1, 2), " ", 0, 0, 0, 0, 0, 62, 0);
        }
    }

    public final String i(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "input");
        return kotlin.text.StringsKt.substringBefore$default(p4, " ", 0, 2, 0);
    }

    public final void n()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    public final boolean p(int p5)
    {
        int v0_1 = kotlin.random.Random.Default.nextInt(0, 100);
        if (p5 == 1) {
            if (v0_1 >= 30) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if (p5 == 2) {
                if (v0_1 >= 60) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (v0_1 >= 90) {
                    return 0;
                } else {
                    return 1;
                }
            }
        }
    }

    public final boolean r(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "allStr");
        if ((android.text.TextUtils.isEmpty(p5)) || ((android.text.TextUtils.isEmpty(p4)) || (!kotlin.text.StringsKt.contains$default(p5, p4, 0, 2, 0)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean t()
    {
        if (com.yunke.rpa.api.By.a.R0("请通过验证").P(1000) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean u()
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            this.v("正在返回小红书首页，请勿操作");
            int v3 = 0;
            while (v3 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        com.yunke.helper.script.XhsExtensionGuestScript.a.k();
                        com.yunke.rpa.api.By.a.P0(2000);
                        v3++;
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

    public final void w(java.util.List p5)
    {
        com.yunke.helper.script.growup.XhsGrowUpScript.k = 1;
        if ((p5 != null) && (!p5.isEmpty())) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 88);
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(p5));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
        }
        return;
    }

    public final void x()
    {
        String v0_2 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_0 = new StringBuilder();
        v2_0.append("checkVideo scroll=");
        v2_0.append(v0_2);
        com.yunke.util.j.a(v1_2, v2_0.toString());
        return;
    }

    public final boolean y(com.yunke.rpa.uni.UiObject p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rvView");
        if (!com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表不能滚动");
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return 1;
        }
    }
}
