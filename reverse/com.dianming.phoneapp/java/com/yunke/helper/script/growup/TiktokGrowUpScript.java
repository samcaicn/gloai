package com.yunke.helper.script.growup;
public final class TiktokGrowUpScript {
    public static final com.yunke.helper.script.growup.TiktokGrowUpScript a = None;
    private static final String b = "抖音发布任务";
    private static final String c = "浏览推荐视频";
    private static final String d = "浏览本地视频";
    private static final String e = "搜索浏览";
    private static final String f = "看直播";
    private static java.util.List g;
    private static com.yunke.repository.model.TiktokGrowUpHistoryEntity h;
    private static java.util.List i;
    private static long j;
    private static long k;
    private static boolean l;
    private static int m;
    private static final java.util.List n;
    private static final java.util.List o;
    private static volatile boolean p;
    private static java.util.concurrent.Future q;
    private static java.util.concurrent.ScheduledExecutorService r;
    private static int s;
    public static final int t;

    static TiktokGrowUpScript()
    {
        com.yunke.helper.script.growup.TiktokGrowUpScript.a = new com.yunke.helper.script.growup.TiktokGrowUpScript();
        com.yunke.helper.script.growup.TiktokGrowUpScript.g = new java.util.ArrayList();
        com.yunke.helper.script.growup.TiktokGrowUpScript.h = new com.yunke.repository.model.TiktokGrowUpHistoryEntity(0, 0, 0, 0, 0, 31, 0);
        com.yunke.helper.script.growup.TiktokGrowUpScript.i = new java.util.ArrayList();
        com.yunke.helper.script.growup.TiktokGrowUpScript.n = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.growup.TiktokGrowUpScript.o = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.growup.TiktokGrowUpScript.t = 8;
        return;
    }

    private TiktokGrowUpScript()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.growup.TiktokGrowUpScript.e();
        return;
    }

    private final void b()
    {
        com.yunke.helper.script.growup.TiktokGrowUpScript.i.add(com.yunke.helper.script.growup.TiktokGrowUpScript.h);
        return;
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.growup.TiktokGrowUpScript.s;
            if (v2_1 == null) {
                com.yunke.helper.script.growup.TiktokGrowUpScript.s = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "成长任务主动中断");
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.r;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.growup.a());
        }
        com.yunke.helper.script.growup.TiktokGrowUpScript.q = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.growup.TiktokGrowUpScript.p) && ((!com.yunke.helper.script.growup.TiktokGrowUpScript.a.c()) && (!com.yunke.helper.script.growup.TiktokGrowUpScript.p))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.growup.TiktokGrowUpScript.o.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.growup.TiktokGrowUpScript.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.growup.TiktokGrowUpScript.p)) {
                    try {
                        String v1_3 = v2_0.h(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.growup.TiktokGrowUpScript.a.y();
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

    private final void f()
    {
        com.yunke.helper.script.growup.TiktokGrowUpScript.h.setTaskContent("");
        com.yunke.helper.script.growup.TiktokGrowUpScript.h.setLookNumber(0);
        com.yunke.helper.script.growup.TiktokGrowUpScript.h.setEndTime(0);
        com.yunke.helper.script.growup.TiktokGrowUpScript.h.setLookTypeName(new java.util.ArrayList());
        com.yunke.helper.script.growup.TiktokGrowUpScript.h.setStartTime(0);
        return;
    }

    private final long g()
    {
        return (System.currentTimeMillis() - com.yunke.helper.script.growup.TiktokGrowUpScript.j);
    }

    private final com.yunke.rpa.uni.UiObject h(String p8)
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

    private final long i()
    {
        return ((long) kotlin.random.Random.Default.nextInt(50, 61));
    }

    private final com.yunke.repository.model.TiktokSendActionModel j()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.repository.model.TiktokSendActionModel v2_0 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        String v1_6 = v0_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        String v6_1 = 0;
        if (v1_6 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_6, 0, 0, 2, 0);
        }
        com.yunke.rpa.uni.UiObject v9_1;
        v0_1.P0(1000);
        String v1_10 = v0_1.q("TextView").r0("抖音号：").P(200);
        String v4_2 = "";
        if (v1_10 == null) {
            v9_1 = "";
        } else {
            String v1_11 = v1_10.getText();
            if (v1_11 == null) {
            } else {
                String v1_12 = v1_11.toString();
                if (v1_12 == null) {
                } else {
                    String v1_14 = kotlin.text.StringsKt.trim(v1_12).toString();
                    if (v1_14 != null) {
                        v9_1 = v1_14;
                    }
                }
            }
        }
        String v1_18 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v9_1, new String[] {"："}), 0, 0, 6, 0)));
        if (v1_18 != null) {
            String v1_19 = v1_18.toString();
            if (v1_19 != null) {
                v4_2 = v1_19;
            }
        }
        String v1_25;
        v2_0.setId(v4_2);
        String v1_23 = v0_1.q("ImageView").v("切换账号").P(500);
        if (v1_23 == null) {
            v1_25 = 0;
        } else {
            String v1_24 = v1_23.u0();
            if (v1_24 == null) {
            } else {
                v1_25 = v1_24.N(v0_1.q("TextView"));
            }
        }
        if (v1_25 != null) {
            v6_1 = v1_25.getText();
        }
        v2_0.setName(String.valueOf(v6_1));
        String v1_0 = com.yunke.helper.script.Script.a.n();
        String v3_0 = v2_0.getId();
        String v4_0 = v2_0.getName();
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("抖音---------id");
        v5_2.append(v3_0);
        v5_2.append("-----name");
        v5_2.append(v4_0);
        com.yunke.util.j.a(v1_0, v5_2.toString());
        v0_1.P0(1000);
        return v2_0;
    }

    private final String k(java.util.List p3, java.util.List p4)
    {
        String v0_2 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.minus(p3, p4), kotlin.random.Random.Default));
        p4.add(v0_2);
        if (p4.size() == p3.size()) {
            p4.clear();
        }
        return v0_2;
    }

    private final String l()
    {
        return this.k(com.yunke.helper.script.growup.TiktokGrowUpScript.g, com.yunke.helper.script.growup.TiktokGrowUpScript.n);
    }

    private final boolean n(long p3)
    {
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.k > p3) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void p()
    {
        String v0_2 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("无障碍权限");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_1, v2_1.toString());
        return;
    }

    private final void r()
    {
        com.yunke.helper.script.growup.TiktokGrowUpScript.p = 0;
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.r == null) {
            com.yunke.helper.script.growup.TiktokGrowUpScript.r = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    public static synthetic boolean t(com.yunke.helper.script.growup.TiktokGrowUpScript p0, com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.s(p1, p2);
    }

    private final boolean u(com.yunke.repository.model.TiktokGrowUpTaskModel p11, com.yunke.repository.db.table.AppInstanceModel p12)
    {
        int v0_3 = com.yunke.helper.script.Script.a.n();
        int v1_3 = com.yunke.helper.script.growup.TiktokGrowUpScript.g.size();
        int v2_2 = new StringBuilder();
        v2_2.append("开始任务，个数");
        v2_2.append(v1_3);
        com.yunke.util.j.a(v0_3, v2_2.toString());
        this.f();
        int v0_2 = com.yunke.helper.script.growup.TiktokGrowUpScript.g.size();
        com.yunke.helper.script.growup.TiktokGrowUpScript.m = v0_2;
        int v2_0 = 0;
        boolean v3_0 = 0;
        while (v2_0 < v0_2) {
            if (!this.c()) {
                if (!this.n(this.g())) {
                    String v5_3 = this.l();
                    StringBuilder v6_0 = com.yunke.helper.script.Script.a;
                    String v7_0 = v6_0.n();
                    String v8_1 = new StringBuilder();
                    v8_1.append("任务名称");
                    v8_1.append(v5_3);
                    com.yunke.util.j.a(v7_0, v8_1.toString());
                    if (!this.w(v5_3, p12, p11)) {
                        if (this.c()) {
                            boolean v3_1 = v6_0.n();
                            StringBuilder v6_2 = new StringBuilder();
                            v6_2.append("任务中断");
                            v6_2.append(1);
                            v6_2.append(v5_3);
                            com.yunke.util.j.a(v3_1, v6_2.toString());
                            if (!this.c()) {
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
                        if (!this.c()) {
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
        if (!this.c()) {
            if (!com.yunke.helper.script.growup.TiktokGrowUpScript.l) {
                return v3_0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean v(com.yunke.helper.script.growup.TiktokGrowUpScript p0, com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.u(p1, p2);
    }

    private final boolean w(String p26, com.yunke.repository.db.table.AppInstanceModel p27, com.yunke.repository.model.TiktokGrowUpTaskModel p28)
    {
        void v25_1 = this.f();
        void v3 = v25_1;
        if (!v3.n(v25_1.g())) {
            long v4_0 = (com.yunke.helper.script.growup.TiktokGrowUpScript.k - v3.g());
            if (!v3.c()) {
                long v13;
                long v6_2 = (com.yunke.helper.script.growup.TiktokGrowUpScript.k / ((long) com.yunke.helper.script.growup.TiktokGrowUpScript.g.size()));
                if (v4_0 <= v6_2) {
                    v13 = v4_0;
                } else {
                    v13 = v6_2;
                }
                p28.setLookVideoNumber(kotlin.random.Random.Default.nextInt(10, 20));
                String v1_10 = com.yunke.helper.script.Script.a.n();
                long v4_3 = new StringBuilder();
                v4_3.append("进行");
                v4_3.append(p26);
                v4_3.append("---任务");
                com.yunke.util.j.a(v1_10, v4_3.toString());
                com.yunke.helper.script.growup.TiktokGrowUpScript.h.setStartTime(System.currentTimeMillis());
                com.yunke.helper.script.growup.TiktokGrowUpScript.h.getLookTypeName().add(p26);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p26);
                if ((!kotlin.jvm.internal.Intrinsics.areEqual("抖音发布任务", p26)) || (!com.yunke.helper.script.TiktokScriptSend.M(com.yunke.helper.script.TiktokScriptSend.a, "", 0, "", p27, Boolean.TRUE, new com.yunke.helper.script.growup.TiktokGrowUpScript$startTaskItem$1(), 0, 64, 0))) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual("浏览推荐视频", p26)) || (!com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a.H(p28, p27, Boolean.TRUE, 0, v13))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("浏览本地视频", p26)) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual("搜索浏览", p26)) || (!com.yunke.helper.script.growup.GrowUpSearchTiktokVideoScript.a.J(p28, p27, Boolean.TRUE, 0, v13))) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual("看直播", p26)) {
                                    if (!android.text.TextUtils.isEmpty(p28.getIndustry())) {
                                        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a.E(p28, p27, Boolean.TRUE, 0, v13);
                                    } else {
                                        com.yunke.helper.script.growup.GrowUpHomeDirectSeedingScript.a.G(p28, p27, Boolean.TRUE, 0, v13);
                                        return 1;
                                    }
                                }
                                return 1;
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
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    static synthetic boolean x(com.yunke.helper.script.growup.TiktokGrowUpScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGrowUpTaskModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.w(p1, p2, p3);
    }

    private final void y()
    {
        com.yunke.helper.script.growup.TiktokGrowUpScript.p = 1;
        String v1_1 = com.yunke.helper.script.growup.TiktokGrowUpScript.r;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.growup.TiktokGrowUpScript.r = 0;
        String v1_3 = com.yunke.helper.script.growup.TiktokGrowUpScript.q;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    public final boolean m(int p5)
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

    public final boolean o(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "allStr");
        if ((android.text.TextUtils.isEmpty(p5)) || ((android.text.TextUtils.isEmpty(p4)) || (!kotlin.text.StringsKt.contains$default(p5, p4, 0, 2, 0)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void q(java.util.List p5)
    {
        if ((p5 != null) && (!p5.isEmpty())) {
            com.yunke.helper.script.growup.TiktokGrowUpScript.l = 1;
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 88);
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(p5));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
        }
        return;
    }

    public final boolean s(com.yunke.repository.model.TiktokGrowUpTaskModel p9, com.yunke.repository.db.table.AppInstanceModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskModel");
        com.yunke.helper.script.growup.TiktokGrowUpScript.g.clear();
        com.yunke.helper.script.growup.TiktokGrowUpScript.n.clear();
        com.yunke.helper.script.growup.TiktokGrowUpScript.i.clear();
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.c()) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_GROW_UP");
                if (!android.text.TextUtils.isEmpty(p9.getIndustry())) {
                    com.yunke.helper.script.growup.TiktokGrowUpScript.g.add("搜索浏览");
                }
                if (this.o("5", p9.getInteraction())) {
                    com.yunke.helper.script.growup.TiktokGrowUpScript.g.add("看直播");
                }
                if (p10 == null) {
                    com.yunke.helper.utils.AppUtils.a.u();
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中...");
                }
                String v2_7 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "mContext");
                String v0_21 = com.yunke.helper.utils.AppUtils.a.i(v2_7);
                String v3_5 = new StringBuilder();
                v3_5.append("appVersion:");
                v3_5.append(v0_21);
                com.yunke.util.LogUtils.a.c(v3_5.toString());
                String v2_9 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                String v3_7 = v2_9.a();
                String v4_3 = new StringBuilder();
                v4_3.append("已装版本：抖音V");
                v4_3.append(v0_21);
                v3_7.f(v4_3.toString());
                String v0_24 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                v0_24.h();
                if (!this.c()) {
                    this.r();
                    com.yunke.rpa.api.By.a.P0(5000);
                    if (!this.c()) {
                        if (v0_24.p()) {
                            if (!this.c()) {
                                com.yunke.helper.script.growup.TiktokGrowUpScript.k = (((long) 60000) * this.i());
                                String v0_30 = com.yunke.helper.script.Script.a.n();
                                int v5_4 = new StringBuilder();
                                v5_4.append("总时长");
                                v5_4.append(com.yunke.helper.script.growup.TiktokGrowUpScript.k);
                                com.yunke.util.j.a(v0_30, v5_4.toString());
                                com.yunke.helper.script.growup.TiktokGrowUpScript.j = System.currentTimeMillis();
                                v2_9.a().f("进入首页...");
                                this.j();
                                if (!this.c()) {
                                    String v2_1 = java.util.UUID.randomUUID().toString();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "randomUUID().toString()");
                                    p9.setBatchId(kotlin.text.StringsKt.replace$default(v2_1, "-", "", 0, 4, 0));
                                    this.y();
                                    if (this.u(p9, p10)) {
                                        return 1;
                                    } else {
                                        this.p();
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            v2_9.a().f("未找到主界面...");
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
}
