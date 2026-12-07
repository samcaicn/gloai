package com.yunke.helper.script.followers;
public final class TiktokFollowersScript {
    public static final com.yunke.helper.script.followers.TiktokFollowersScript a = None;
    private static final String b = "抖音竞品吸粉";
    private static final String c = "抖音广义吸粉";
    private static java.util.List d;
    private static final java.util.List e;
    private static boolean f;
    private static com.yunke.repository.model.TiktokFollowersTaskModel g;
    private static com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel h;
    private static java.util.List i;
    private static java.util.List j;
    private static java.util.List k;
    private static final java.util.List l;
    private static int m;
    private static String n;
    private static final java.util.List o;
    private static volatile boolean p;
    private static java.util.concurrent.Future q;
    private static java.util.concurrent.ScheduledExecutorService r;
    private static int s;
    private static long t;
    private static String u;
    private static boolean v;
    public static final int w;

    static TiktokFollowersScript()
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.a = new com.yunke.helper.script.followers.TiktokFollowersScript();
        com.yunke.helper.script.followers.TiktokFollowersScript.d = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokFollowersScript.e = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokFollowersScript.i = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokFollowersScript.j = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokFollowersScript.k = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokFollowersScript.l = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokFollowersScript.m = 30;
        com.yunke.helper.script.followers.TiktokFollowersScript.n = "";
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.followers.TiktokFollowersScript.o = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.followers.TiktokFollowersScript.u = "";
        com.yunke.helper.script.followers.TiktokFollowersScript.w = 8;
        return;
    }

    private TiktokFollowersScript()
    {
        return;
    }

    private final com.yunke.repository.db.table.TokerTiktokAvatarModel A(String p5)
    {
        Object v1 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && (!com.yunke.helper.script.followers.TiktokFollowersScript.j.isEmpty())) {
            java.util.Iterator v0_1 = com.yunke.helper.script.followers.TiktokFollowersScript.j.iterator();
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

    private final boolean D(String p4)
    {
        java.util.Iterator v0_1 = com.yunke.helper.script.followers.TiktokFollowersScript.i.iterator();
        while (v0_1.hasNext()) {
            String v1_2 = v0_1.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v1_2), p4)) {
            }
            if (((String) v1_2) == null) {
                return 0;
            } else {
                return 1;
            }
        }
        v1_2 = 0;
    }

    private final boolean H()
    {
        String v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        if (kotlin.text.StringsKt.contains$default(v0_0.getFollowSource(), "1", 0, 2, 0)) {
            String v0_6 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").w("用户头像").w0(1).P(2000);
            if (v0_6 != null) {
                String v0_7 = v0_6.F();
                if ((v0_7 != null) && (kotlin.text.StringsKt.contains$default(v0_7, "直播中", 0, 2, 0) == 1)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "直播中111111111111111");
                    return 1;
                }
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "直播中3333333333333");
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean J()
    {
        return 1;
    }

    private final boolean K()
    {
        int v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        if (kotlin.text.StringsKt.contains$default(v0_0.getFollowSource(), "2", 0, 2, 0)) {
            return 1;
        } else {
            return 0;
        }
    }

    private final void M()
    {
        String v0_2 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("无障碍权限");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_1, v2_1.toString());
        return;
    }

    private final boolean P()
    {
        boolean v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.C(v0_0.getMessageFrequency());
    }

    private final void T(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean V(com.yunke.helper.script.followers.TiktokFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.U(p1, p2);
    }

    private final void W()
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.p = 0;
        if (com.yunke.helper.script.followers.TiktokFollowersScript.r == null) {
            com.yunke.helper.script.followers.TiktokFollowersScript.r = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.l();
        return;
    }

    private final boolean X(com.yunke.repository.model.TiktokFollowersTaskModel p11, com.yunke.repository.db.table.AppInstanceModel p12)
    {
        if (p12 == 0) {
            com.yunke.helper.utils.AppUtils.a.u();
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中...");
        }
        String v1_4 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
        String v0_1 = com.yunke.helper.utils.AppUtils.a.i(v1_4);
        boolean v2_2 = new StringBuilder();
        v2_2.append("appVersion:");
        v2_2.append(v0_1);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        String v1_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
        boolean v2_4 = v1_1.a();
        int v3_2 = new StringBuilder();
        v3_2.append("已装版本：抖音V");
        v3_2.append(v0_1);
        v2_4.f(v3_2.toString());
        String v0_4 = com.yunke.helper.script.util.TiktokScriptUtil.a;
        v0_4.h();
        if (!this.k()) {
            this.W();
            com.yunke.rpa.api.By.a.P0(5000);
            if (!this.k()) {
                if (v0_4.q(p12)) {
                    if (!this.k()) {
                        v1_1.a().f("进入首页...");
                        String v0_9 = this.v();
                        com.yunke.helper.script.followers.TiktokFollowersScript.h = v0_9;
                        if (v0_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            v0_9 = 0;
                        }
                        if (!android.text.TextUtils.isEmpty(v0_9.getNickName())) {
                            if (!this.k()) {
                                String v4_2 = java.util.UUID.randomUUID().toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "randomUUID().toString()");
                                p11.setBatchId(kotlin.text.StringsKt.replace$default(v4_2, "-", "", 0, 4, 0));
                                this.d0();
                                if (!this.Z(p11, p12)) {
                                    if (!this.k()) {
                                        if (this.F()) {
                                            return 1;
                                        }
                                    } else {
                                        return 0;
                                    }
                                }
                                this.M();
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
                    v1_1.a().f("未找到主界面...");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean Y(com.yunke.helper.script.followers.TiktokFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.X(p1, p2);
    }

    private final boolean Z(com.yunke.repository.model.TiktokFollowersTaskModel p11, com.yunke.repository.db.table.AppInstanceModel p12)
    {
        int v0_3 = com.yunke.helper.script.Script.a.n();
        int v1_3 = com.yunke.helper.script.followers.TiktokFollowersScript.d.size();
        int v2_2 = new StringBuilder();
        v2_2.append("开始任务，个数");
        v2_2.append(v1_3);
        com.yunke.util.j.a(v0_3, v2_2.toString());
        int v0_2 = com.yunke.helper.script.followers.TiktokFollowersScript.d.size();
        int v2_0 = 0;
        boolean v3_0 = 0;
        while (v2_0 < v0_2) {
            if (!this.k()) {
                String v5_1 = this.z();
                StringBuilder v6_0 = com.yunke.helper.script.Script.a;
                String v7_0 = v6_0.n();
                String v8_1 = new StringBuilder();
                v8_1.append("任务名称");
                v8_1.append(v5_1);
                com.yunke.util.j.a(v7_0, v8_1.toString());
                if (!this.b0(v5_1, p12, p11)) {
                    if (this.k()) {
                        boolean v3_1 = v6_0.n();
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("任务中断");
                        v6_2.append(1);
                        v6_2.append(v5_1);
                        com.yunke.util.j.a(v3_1, v6_2.toString());
                        if (!this.k()) {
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
                    v6_4.append(v5_1);
                    com.yunke.util.j.a(v3_3, v6_4.toString());
                    if (!this.k()) {
                    } else {
                        return 0;
                    }
                }
                v2_0++;
            } else {
                return 0;
            }
        }
        if (!this.k()) {
            if (!com.yunke.helper.script.followers.TiktokFollowersScript.f) {
                return v3_0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.m();
        return;
    }

    static synthetic boolean a0(com.yunke.helper.script.followers.TiktokFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.Z(p1, p2);
    }

    public static final synthetic String b()
    {
        return com.yunke.helper.script.followers.TiktokFollowersScript.n;
    }

    private final boolean b0(String p10, com.yunke.repository.db.table.AppInstanceModel p11, com.yunke.repository.model.TiktokFollowersTaskModel p12)
    {
        if (!this.k()) {
            com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript v0_5 = com.yunke.helper.script.Script.a;
            com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v2_13 = v0_5.n();
            StringBuilder v3_7 = new StringBuilder();
            v3_7.append("进行");
            v3_7.append(p10);
            v3_7.append("---任务");
            com.yunke.util.j.a(v2_13, v3_7.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p10);
            com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v6 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("抖音广义吸粉", p10)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual("抖音竞品吸粉", p10)) {
                    com.yunke.util.j.a(v0_5.n(), "进入竞品吸粉");
                    if (!android.text.TextUtils.isEmpty(p12.getTarget())) {
                        if (!this.k()) {
                            if (!this.F()) {
                                String v10_16 = new com.yunke.repository.model.CompetitorsModel(0, 0, 3, 0);
                                v10_16.setId(p12.getTarget());
                                if (!this.e0(v10_16, p11, 1)) {
                                    com.yunke.util.j.a(v0_5.n(), "name失败");
                                } else {
                                    com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v1_9 = v0_5.n();
                                    com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v2_14 = v10_16.getName();
                                    StringBuilder v3_5 = new StringBuilder();
                                    v3_5.append("name11====");
                                    v3_5.append(v2_14);
                                    com.yunke.util.j.a(v1_9, v3_5.toString());
                                    com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v1_10 = com.yunke.rpa.api.By.a;
                                    v1_10.P0(10000);
                                    if (android.text.TextUtils.isEmpty(v10_16.getName())) {
                                        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v1_14 = v1_10.q("android.widget.TextView").x("复制名字和修改备注").w0(1).P(1000);
                                        if (v1_14 != null) {
                                            v10_16.setName(v1_14.Q0());
                                            p12.setSearchPersonName(v10_16.getName());
                                        }
                                    }
                                    com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v1_17 = v0_5.n();
                                    com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v2_0 = v10_16.getName();
                                    StringBuilder v3_1 = new StringBuilder();
                                    v3_1.append("name2222====");
                                    v3_1.append(v2_0);
                                    com.yunke.util.j.a(v1_17, v3_1.toString());
                                    if (this.H()) {
                                        com.yunke.util.j.a(v0_5.n(), "进直播脚本");
                                        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v2_3 = com.yunke.helper.script.followers.TiktokFollowersScript.h;
                                        if (v2_3 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                            v2_3 = 0;
                                        }
                                        com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.a.j(p12, p11, v10_16, v2_3);
                                    }
                                    if (this.L()) {
                                        com.yunke.util.j.a(v0_5.n(), "进个人短视频列表脚本");
                                        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v1_5 = com.yunke.helper.script.followers.TiktokFollowersScript.h;
                                        if (v1_5 != null) {
                                            v6 = v1_5;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                        }
                                        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.a.m(p12, p11, v10_16, v6);
                                    }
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
                return 1;
            } else {
                String v10_1 = v0_5.n();
                com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v2_4 = p12.getTarget();
                String v7_2 = new StringBuilder();
                v7_2.append("进入广义吸粉---");
                v7_2.append(v2_4);
                com.yunke.util.j.a(v10_1, v7_2.toString());
                if (!android.text.TextUtils.isEmpty(p12.getTarget())) {
                    String v10_5 = new com.yunke.repository.model.CompetitorsModel(0, 0, 3, 0);
                    v10_5.setName(p12.getTarget());
                    if (this.e0(v10_5, p11, 0)) {
                        com.yunke.util.j.a(v0_5.n(), "进入广义吸粉---222");
                        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript v0_4 = com.yunke.helper.script.followers.TiktokFollowersScript.h;
                        if (v0_4 != null) {
                            v6 = v0_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        }
                        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.a.s(p12, p11, v6);
                    }
                    return 1;
                } else {
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    public static final synthetic String c()
    {
        return com.yunke.helper.script.followers.TiktokFollowersScript.u;
    }

    static synthetic boolean c0(com.yunke.helper.script.followers.TiktokFollowersScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokFollowersTaskModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.b0(p1, p2, p3);
    }

    public static final synthetic void d(String p0)
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.n = p0;
        return;
    }

    private final void d0()
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.p = 1;
        String v1_1 = com.yunke.helper.script.followers.TiktokFollowersScript.r;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.followers.TiktokFollowersScript.r = 0;
        String v1_3 = com.yunke.helper.script.followers.TiktokFollowersScript.q;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    public static final synthetic void e(String p0)
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.u = p0;
        return;
    }

    public static final synthetic void f(boolean p0)
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.v = p0;
        return;
    }

    public static synthetic boolean f0(com.yunke.helper.script.followers.TiktokFollowersScript p0, com.yunke.repository.model.CompetitorsModel p1, com.yunke.repository.db.table.AppInstanceModel p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        return p0.e0(p1, p2, p3);
    }

    private final void g0(com.yunke.repository.db.table.TokerTiktokAvatarModel p5)
    {
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5.getTiktokId()))) {
            java.util.List v0_5 = com.yunke.helper.script.followers.TiktokFollowersScript.j.iterator();
            while (v0_5.hasNext()) {
                com.yunke.repository.db.table.TokerTiktokAvatarModel v1_1 = v0_5.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_1).getTiktokId(), p5.getTiktokId())) {
                }
                com.yunke.repository.db.table.TokerTiktokAvatarModel v1_2 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_1);
                if (v1_2 != null) {
                    com.yunke.helper.script.followers.TiktokFollowersScript.j.remove(v1_2);
                }
                com.yunke.helper.script.followers.TiktokFollowersScript.j.add(p5);
            }
            v1_1 = 0;
        }
        return;
    }

    private final void h(com.yunke.repository.db.table.TokerTiktokAvatarModel p1)
    {
        this.g0(p1);
        return;
    }

    private final void i(String p2)
    {
        if (!this.D(p2)) {
            com.yunke.helper.script.followers.TiktokFollowersScript.i.add(p2);
        }
        return;
    }

    private final void l()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.r;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.followers.a());
        }
        com.yunke.helper.script.followers.TiktokFollowersScript.q = v0_1;
        return;
    }

    private static final void m()
    {
        while ((!com.yunke.helper.script.followers.TiktokFollowersScript.p) && ((!com.yunke.helper.script.followers.TiktokFollowersScript.a.k()) && (!com.yunke.helper.script.followers.TiktokFollowersScript.p))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.followers.TiktokFollowersScript.o.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                if ((!v2_0.k()) && (!com.yunke.helper.script.followers.TiktokFollowersScript.p)) {
                    try {
                        String v1_3 = v2_0.p(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.followers.TiktokFollowersScript.a.d0();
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

    private final java.util.List n(String p8)
    {
        if (p8.length() != 0) {
            java.util.Iterator v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
            java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
            java.util.Iterator v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
            }
            return v0_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final boolean o(String p17, com.yunke.repository.model.TiktokFollowersPushTaskModel p18)
    {
        String v3_9;
        String v3_2 = p18.getFollower();
        if (v3_2 == null) {
            v3_9 = 0;
        } else {
            v3_9 = v3_2.getThirdUserId();
        }
        int v5_1;
        int v5_0 = p18.getFollower();
        if (v5_0 == 0) {
            v5_1 = 0;
        } else {
            v5_1 = v5_0.getNickName();
        }
        String v6_6 = new StringBuilder();
        v6_6.append(v3_9);
        v6_6.append(v5_1);
        String v3_0 = v6_6.toString();
        int v5_2 = com.yunke.helper.script.followers.TiktokFollowersScript.l;
        if (v5_2.contains(v3_0)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
            return 1;
        } else {
            String v3_4;
            v5_2.add(v3_0);
            String v6_14 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_14, "mContext");
            int v5_5 = com.yunke.repository.db.AppDB.Companion.get(v6_14).getTiktokSendPrivateHistoryDao();
            StringBuilder v8_11 = new com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel(0, 0, 0, 0, 15, 0);
            v8_11.setKey(v3_0);
            String v3_3 = p18.getFollower();
            if (v3_3 == null) {
                v3_4 = 0;
            } else {
                v3_4 = v3_3.getNickName();
            }
            String v3_7;
            v8_11.setName(String.valueOf(v3_4));
            String v3_6 = p18.getFollower();
            if (v3_6 == null) {
                v3_7 = 0;
            } else {
                v3_7 = v3_6.getThirdUserId();
            }
            v8_11.setUid(String.valueOf(v3_7));
            v5_5.insertHistory(v8_11);
            if (!this.k()) {
                String v6_16;
                String v3_11 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.Q0(v3_11, 0, 1, 0);
                String v6_15 = p18.getFollower();
                if (v6_15 == null) {
                    v6_16 = 0;
                } else {
                    v6_16 = v6_15.getNickName();
                }
                StringBuilder v8_14 = new StringBuilder();
                v8_14.append("准备给联系人");
                v8_14.append(v6_16);
                v8_14.append("发送私信");
                this.Q(v8_14.toString());
                v3_11.P0(1000);
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                    if (!this.k()) {
                        v3_11.P0(500);
                        String v10_4 = v3_11.q("EditText").n0("发送消息").r(1).P(2000);
                        if (v10_4 == null) {
                            v10_4 = v3_11.q("EditText").r0("输入你的问题").r(1).P(2000);
                        }
                        if (v10_4 == null) {
                            v10_4 = v3_11.q("EditText").r(1).P(2000);
                        }
                        int v14_0;
                        String v6_4 = com.yunke.helper.script.Script.a;
                        String v13_1 = v6_4.n();
                        if (v10_4 == null) {
                            v14_0 = 0;
                        } else {
                            v14_0 = 1;
                        }
                        StringBuilder v15_1 = new StringBuilder();
                        v15_1.append("checkContacts eitNode =");
                        v15_1.append(v14_0);
                        v15_1.append(" ");
                        com.yunke.util.j.a(v13_1, v15_1.toString());
                        if (v10_4 != null) {
                            com.yunke.rpa.uni.UiObject.s0(v10_4, 0, 0, 2, 0);
                            v3_11.P0(800);
                            v10_4.K0(p17, 0);
                            v3_11.P0(800);
                            com.yunke.rpa.api.By.h(v3_11, 0, 0, 2, 0);
                            v3_11.P0(800);
                            String v10_12 = v3_11.q("ImageView").v("发送").r(1).P(2000);
                            if (v10_12 != null) {
                                if (!this.k()) {
                                    if ((!v10_12.isClickable()) || (!v10_12.isEnabled())) {
                                        com.yunke.rpa.uni.UiObject.s0(v10_12, 0, 0, 2, 0);
                                        com.yunke.util.j.a(v6_4.n(), "sendNode oldClicks=");
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v10_12, 0, 0, 2, 0);
                                        com.yunke.util.j.a(v6_4.n(), "sendNode click=");
                                    }
                                    String v6_10;
                                    String v6_9 = p18.getFollower();
                                    if (v6_9 == null) {
                                        v6_10 = 0;
                                    } else {
                                        v6_10 = v6_9.getNickName();
                                    }
                                    StringBuilder v8_8 = new StringBuilder();
                                    v8_8.append("发送私信\"");
                                    v8_8.append(p17);
                                    v8_8.append("\"给");
                                    v8_8.append(v6_10);
                                    this.Q(v8_8.toString());
                                    p18.setReply(p17);
                                    long v1_1 = com.blankj.utilcode.util.p1.M();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                                    p18.setReplyTime(v1_1);
                                    com.yunke.rpa.api.By.h(v3_11, 0, 0, 2, 0);
                                    v3_11.P0(1000);
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(v3_11, 0, 0, 2, 0);
                                long v1_3 = v6_4.n();
                                String v2_2 = new StringBuilder();
                                v2_2.append("privateLetterSendNode =");
                                v2_2.append(0);
                                v2_2.append(" ");
                                com.yunke.util.j.a(v1_3, v2_2.toString());
                                return 0;
                            }
                        } else {
                            com.yunke.rpa.api.By.h(v3_11, 0, 0, 2, 0);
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

    private final com.yunke.rpa.uni.UiObject p(String p8)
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

    private final boolean q()
    {
        boolean v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.C(v0_0.getFollowFrequency());
    }

    private final boolean r(com.yunke.repository.model.TiktokFollowersPushTaskModel p12)
    {
        if (!this.k()) {
            String v7_2;
            String v0_8 = com.yunke.rpa.api.By.a;
            int v4_0 = 1;
            com.yunke.rpa.uni.UiObject v3_2 = v0_8.q("android.widget.TextView").n0("关注").r(1).P(1000);
            String v2_4 = v0_8.q("android.widget.TextView").n0("回关").r(1).P(1000);
            com.yunke.helper.script.Script v5_1 = com.yunke.helper.script.Script.a;
            int v6_0 = v5_1.n();
            if (v3_2 == null) {
                v7_2 = 0;
            } else {
                v7_2 = 1;
            }
            int v8;
            if (v2_4 == null) {
                v8 = 0;
            } else {
                v8 = 1;
            }
            StringBuilder v9_1 = new StringBuilder();
            v9_1.append("个人信息页，关注按钮followNode =");
            v9_1.append(v7_2);
            v9_1.append(" follow1Node =");
            v9_1.append(v8);
            com.yunke.util.j.a(v6_0, v9_1.toString());
            String v7_0 = 0;
            if (v3_2 == null) {
                if (v2_4 == null) {
                    if (com.yunke.rpa.uni.BySelector.Q(v0_8.q("TextView").n0("已关注").r(v4_0), 0, v4_0, 0) != null) {
                        String v0_13 = p12.getFollower();
                        if (v0_13 != null) {
                            v7_0 = v0_13.getNickName();
                        }
                        String v0_15 = new StringBuilder();
                        v0_15.append("已关注联系人");
                        v0_15.append(v7_0);
                        this.Q(v0_15.toString());
                    } else {
                        com.yunke.util.j.a(v5_1.n(), "个人信息，关注按钮没有识别");
                        return 0;
                    }
                } else {
                    if ((!v2_4.isClickable()) || (!v2_4.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v2_4, 0, 0, 2, 0);
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v2_4, 0, 0, 2, 0);
                    }
                    String v0_20 = p12.getFollower();
                    if (v0_20 != null) {
                        v7_0 = v0_20.getNickName();
                    }
                    String v0_22 = new StringBuilder();
                    v0_22.append("已回关联系人");
                    v0_22.append(v7_0);
                    this.Q(v0_22.toString());
                }
            } else {
                if ((!v3_2.isClickable()) || (!v3_2.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v3_2, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v3_2, 0, 0, 2, 0);
                }
                String v0_3 = p12.getFollower();
                if (v0_3 != null) {
                    v7_0 = v0_3.getNickName();
                }
                String v0_5 = new StringBuilder();
                v0_5.append("关注联系人");
                v0_5.append(v7_0);
                this.Q(v0_5.toString());
            }
            String v0_7 = v5_1.n();
            String v1_2 = new StringBuilder();
            v1_2.append("followNode click=");
            v1_2.append(1);
            com.yunke.util.j.a(v0_7, v1_2.toString());
            p12.setFollow(1);
            return 1;
        } else {
            return 0;
        }
    }

    private final void s()
    {
        com.yunke.common.net.d.witchNewWxz().A2(new com.yunke.repository.model.TiktokFollowersBatchIdModel(com.yunke.helper.script.followers.TiktokFollowersScript.m, "tiktok")).enqueue(new com.yunke.helper.script.followers.TiktokFollowersScript$getAi$1());
        return;
    }

    private final void t()
    {
        retrofit2.Call v0_2 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.followers.TiktokFollowersScript$getCommentStr$2 v1_2 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_2 = 0;
        }
        com.yunke.helper.script.followers.TiktokFollowersScript$getCommentStr$2 v1_6 = v1_2.getBatchId();
        com.yunke.repository.model.GetCommentContentModel v2_1 = new StringBuilder();
        v2_1.append("getCommentStr----");
        v2_1.append(v1_6);
        com.yunke.util.j.a(v0_2, v2_1.toString());
        com.yunke.helper.script.followers.TiktokFollowersScript.u = "";
        com.yunke.helper.script.followers.TiktokFollowersScript.v = 0;
        com.yunke.helper.script.followers.TiktokFollowersScript$getCommentStr$2 v1_1 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.model.GetCommentContentModel v2_3 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v2_3.setAnalysisType("14");
        v2_3.setAnalysisSubType("1");
        v2_3.setBatchId(com.yunke.helper.script.followers.TiktokFollowersScript.n);
        v1_1.b(v2_3).enqueue(new com.yunke.helper.script.followers.TiktokFollowersScript$getCommentStr$2());
        return;
    }

    private final int u()
    {
        int v1_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokFollowersTaskModel v4 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
        }
        return kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1));
    }

    private final com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v3_0 = new com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        java.util.Date v1_1 = com.yunke.rpa.api.By.a;
        com.yunke.repository.db.table.TokerTiktokAvatarModel v2_5 = v1_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v2_5 != null) {
            com.yunke.rpa.uni.UiObject.s0(v2_5, 0, 0, 2, 0);
        }
        String v12_41;
        v1_1.P0(1000);
        com.yunke.repository.db.table.TokerTiktokAvatarModel v2_14 = v1_1.q("TextView").r0("抖音号：").P(200);
        if (v2_14 == null) {
            v12_41 = "";
        } else {
            com.yunke.repository.db.table.TokerTiktokAvatarModel v2_16 = v2_14.getText();
            if (v2_16 == null) {
            } else {
                com.yunke.repository.db.table.TokerTiktokAvatarModel v2_17 = v2_16.toString();
                if (v2_17 == null) {
                } else {
                    com.yunke.repository.db.table.TokerTiktokAvatarModel v2_19 = kotlin.text.StringsKt.trim(v2_17).toString();
                    if (v2_19 != null) {
                        v12_41 = v2_19;
                    }
                }
            }
        }
        com.yunke.repository.db.table.TokerTiktokAvatarModel v2_24;
        com.yunke.repository.db.table.TokerTiktokAvatarModel v2_23 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v12_41, new String[] {"："}), 0, 0, 6, 0)));
        if (v2_23 == null) {
            v2_24 = "";
        } else {
            v2_24 = v2_23.toString();
            if (v2_24 == null) {
            }
        }
        String v6_28;
        v3_0.setThirdUserId(v2_24);
        String v6_26 = v1_1.q("ImageView").v("切换账号").P(500);
        if (v6_26 == null) {
            v6_28 = 0;
        } else {
            String v6_27 = v6_26.u0();
            if (v6_27 == null) {
            } else {
                v6_28 = v6_27.N(v1_1.q("TextView"));
            }
        }
        String v6_0;
        if (v6_28 == null) {
            v6_0 = 0;
        } else {
            v6_0 = v6_28.getText();
        }
        String v8_8;
        v3_0.setNickName(String.valueOf(v6_0));
        String v6_2 = com.yunke.helper.script.Script.a;
        String v12_0 = v6_2.n();
        String v13_0 = v3_0.getThirdUserId();
        okhttp3.MultipartBody$Part$Companion v14_0 = v3_0.getNickName();
        String v15_1 = new StringBuilder();
        v15_1.append("抖音---------id");
        v15_1.append(v13_0);
        v15_1.append("-----name");
        v15_1.append(v14_0);
        com.yunke.util.j.a(v12_0, v15_1.toString());
        v1_1.P0(1000);
        String v8_6 = com.yunke.rpa.uni.BySelector.Q(v1_1.q("TextView").n0("获赞"), 0, 1, 0);
        String v10_2 = com.yunke.rpa.uni.BySelector.Q(v1_1.q("TextView").n0("朋友"), 0, 1, 0);
        String v11_2 = com.yunke.rpa.uni.BySelector.Q(v1_1.q("TextView").n0("关注"), 0, 1, 0);
        StringBuilder v7_3 = com.yunke.rpa.uni.BySelector.Q(v1_1.q("TextView").n0("粉丝"), 0, 1, 0);
        if (v8_6 == null) {
            v8_8 = 0;
        } else {
            String v8_7 = v8_6.u0();
            if (v8_7 == null) {
            } else {
                v8_8 = v8_7.I(v1_1.q("TextView"));
            }
        }
        String v10_5;
        if (v10_2 == null) {
            v10_5 = 0;
        } else {
            String v10_4 = v10_2.u0();
            if (v10_4 == null) {
            } else {
                v10_5 = v10_4.I(v1_1.q("TextView"));
            }
        }
        String v11_5;
        if (v11_2 == null) {
            v11_5 = 0;
        } else {
            String v11_4 = v11_2.u0();
            if (v11_4 == null) {
            } else {
                v11_5 = v11_4.I(v1_1.q("TextView"));
            }
        }
        StringBuilder v7_5;
        if (v7_3 == null) {
            v7_5 = 0;
        } else {
            StringBuilder v7_4 = v7_3.u0();
            if (v7_4 == null) {
            } else {
                v7_5 = v7_4.I(v1_1.q("TextView"));
            }
        }
        String v12_8;
        String v13_1;
        if (v8_8 == null) {
            v12_8 = 0;
            v13_1 = 2;
        } else {
            v13_1 = 2;
            if (v8_8.size() != 2) {
                v12_8 = 0;
            } else {
                v12_8 = 0;
                v3_0.setLike(String.valueOf(((com.yunke.rpa.uni.UiObject) v8_8.get(0)).getText()));
            }
        }
        if ((v10_5 != null) && (v10_5.size() == v13_1)) {
            v3_0.setFriends(String.valueOf(((com.yunke.rpa.uni.UiObject) v10_5.get(v12_8)).getText()));
        }
        if ((v11_5 != null) && (v11_5.size() == v13_1)) {
            v3_0.setFollowing(String.valueOf(((com.yunke.rpa.uni.UiObject) v11_5.get(v12_8)).getText()));
        }
        if ((v7_5 != null) && (v7_5.size() == v13_1)) {
            v3_0.setFollower(String.valueOf(((com.yunke.rpa.uni.UiObject) v7_5.get(v12_8)).getText()));
        }
        java.util.Date v1_2;
        String v6_4 = v6_2.n();
        StringBuilder v7_10 = v3_0.getLike();
        String v8_24 = v3_0.getFriends();
        String v10_6 = v3_0.getFollowing();
        String v11_6 = v3_0.getFollower();
        String v12_11 = new StringBuilder();
        v12_11.append("个人信息标签  ");
        v12_11.append(v7_10);
        v12_11.append("---");
        v12_11.append(v8_24);
        v12_11.append("--- ");
        v12_11.append(v10_6);
        v12_11.append("---");
        v12_11.append(v11_6);
        com.yunke.util.j.a(v6_4, v12_11.toString());
        String v6_8 = v1_1.q("LinearLayout").V("com.ss.android.ugc.aweme:id/qno").P(3000);
        if (v6_8 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v6_8.I(v1_1.q("TextView"));
        }
        if ((v1_2 != null) && (v1_2.size() > 0)) {
            java.util.Date v4_4 = v1_2.size();
            String v6_9 = "";
            String v12_12 = 0;
            while (v12_12 < v4_4) {
                String v8_39 = String.valueOf(((com.yunke.rpa.uni.UiObject) v1_2.get(v12_12)).getText());
                if (v12_12 != null) {
                    if (!kotlin.text.StringsKt.contains$default(v8_39, "添加", 0, 2, 0)) {
                        if (!android.text.TextUtils.isEmpty(v6_9)) {
                            String v10_20 = new StringBuilder();
                            v10_20.append(v6_9);
                            v10_20.append(",");
                            v10_20.append(v8_39);
                            v6_9 = v10_20.toString();
                        } else {
                            v6_9 = v8_39;
                        }
                    }
                } else {
                    if (kotlin.text.StringsKt.contains$default(v8_39, "添加", 0, 2, 0)) {
                        v8_39 = "";
                    }
                    v3_0.setSign(v8_39);
                }
                v12_12++;
                okhttp3.MultipartBody$Part$Companion v14 = 1;
            }
            v3_0.setLabels(v6_9);
            java.util.Date v1_5 = com.yunke.helper.script.Script.a.n();
            java.util.Date v4_5 = v3_0.getLabels();
            String v6_10 = v3_0.getSign();
            String v8_29 = new StringBuilder();
            v8_29.append("个人信息标签  ");
            v8_29.append(v4_5);
            v8_29.append("---");
            v8_29.append(v6_10);
            v8_29.append("---");
            com.yunke.util.j.a(v1_5, v8_29.toString());
        }
        if (!this.k()) {
            String v12_13;
            java.util.Date v1_8 = com.yunke.rpa.api.By.a;
            java.util.Date v4_9 = v1_8.q("ImageView").w("用户头像").P(3000);
            String v6_13 = com.yunke.helper.script.Script.a;
            StringBuilder v7_12 = v6_13.n();
            if (v4_9 == null) {
                v12_13 = 0;
            } else {
                v12_13 = 1;
            }
            String v8_30;
            if (v4_9 == null) {
                v8_30 = 0;
            } else {
                v8_30 = v4_9.l();
            }
            String v12_15;
            String v10_9 = new StringBuilder();
            v10_9.append("userAvatarNode!=null ");
            v10_9.append(v12_13);
            v10_9.append(" bounds=");
            v10_9.append(v8_30);
            com.yunke.util.j.a(v7_12, v10_9.toString());
            if (v4_9 != null) {
                v12_15 = 1;
            } else {
                StringBuilder v7_15;
                v4_9 = v1_8.q("ImageView").v("添加头像").P(3000);
                com.yunke.repository.db.table.TokerTiktokAvatarModel v2_8 = v6_13.n();
                if (v4_9 == null) {
                    v7_15 = 0;
                } else {
                    v7_15 = 1;
                }
                String v8_33;
                if (v4_9 == null) {
                    v8_33 = 0;
                } else {
                    v8_33 = v4_9.l();
                }
                String v10_11 = new StringBuilder();
                v10_11.append("userAvatarNode!=null ");
                v10_11.append(v7_15);
                v10_11.append(" bounds=");
                v10_11.append(v8_33);
                v10_11.append(" 添加头像");
                com.yunke.util.j.a(v2_8, v10_11.toString());
                v12_15 = 0;
            }
            if (v4_9 != null) {
                java.util.Date v4_25;
                com.yunke.common.net.entity.FileEntity v20_0;
                com.yunke.repository.db.table.TokerTiktokAvatarModel v2_10 = this.A(v3_0.getThirdUserId());
                if ((v2_10 != null) || (v12_15 == null)) {
                    v20_0 = v1_8;
                    StringBuilder v18_0 = v6_13;
                    if (v2_10 == null) {
                        v4_25 = v20_0;
                    } else {
                        if (v2_10.getUrl().length() != 0) {
                            v3_0.setAvatar(v2_10.getUrl());
                        } else {
                            java.util.Date v1_13 = new java.io.File(v2_10.getImgPath());
                            java.util.Date v1_17 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v1_13.getName(), okhttp3.RequestBody.Companion.create(v1_13, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                            java.util.Date v4_15 = v18_0.n();
                            com.yunke.common.net.g v5_5 = com.blankj.utilcode.util.k0.v(v1_17.body());
                            String v6_17 = new StringBuilder();
                            v6_17.append("uploadAvatar ");
                            v6_17.append(v5_5);
                            v6_17.append(" ");
                            com.yunke.util.j.a(v4_15, v6_17.toString());
                            if (v1_17.body() == null) {
                            } else {
                                String v9_2;
                                java.util.Date v1_19 = ((com.yunke.entity.YunkeDataEntity) v1_17.body());
                                if (v1_19 == null) {
                                    v9_2 = 0;
                                } else {
                                    java.util.Date v1_21 = ((com.yunke.common.net.entity.FileEntity) v1_19.getData());
                                    if (v1_21 == null) {
                                    } else {
                                        v9_2 = v1_21.getFilePath();
                                    }
                                }
                                com.yunke.common.net.g v5_7;
                                if (v9_2 != null) {
                                    v5_7 = v9_2;
                                } else {
                                    v5_7 = "";
                                }
                                if (v5_7.length() <= 0) {
                                } else {
                                    v3_0.setAvatar(v5_7);
                                    java.util.Date v4_17 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_17, "mContext");
                                    java.util.Date v1_25 = com.yunke.repository.db.AppDB.Companion.get(v4_17).getAppAvatarDao();
                                    v2_10.setUrl(v5_7);
                                    v2_10.setUploadTime(new java.util.Date());
                                    v1_25.updateAvatar(v2_10);
                                    v2_10.setUrl(v5_7);
                                    v2_10.setUploadTime(new java.util.Date());
                                    this.g0(v2_10);
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.repository.db.table.TokerTiktokAvatarModel v2_15 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                    v2_15.setTiktokId(v3_0.getThirdUserId());
                    v2_15.setCreateTime(new java.util.Date());
                    void v0_1 = this.T(0);
                    v1_8.P0(1500);
                    String v9_4 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                    com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v9_4);
                    v1_8.P0(1500);
                    String v9_5 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v9_4);
                    void v0_2 = v0_1.T(1);
                    if ((v9_5 == null) || (v2_15.getTiktokId().length() <= 0)) {
                        v20_0 = v1_8;
                        v0_2.T(1);
                    } else {
                        String v9_7;
                        String v12_33 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                        String v15_6 = new StringBuilder();
                        v15_6.append(v12_33);
                        v15_6.append(java.io.File.separator);
                        v15_6.append("tiktok");
                        String v12_35 = v15_6.toString();
                        okhttp3.MultipartBody$Part$Companion v14_7 = v6_13.n();
                        String v15_7 = com.blankj.utilcode.util.h0.l(v12_35);
                        StringBuilder v18_1 = v4_9;
                        java.util.Date v4_21 = new StringBuilder();
                        v4_21.append("ScreenCaptureManager ");
                        v4_21.append(v12_35);
                        v4_21.append("xxxx=");
                        v4_21.append(v15_7);
                        v4_21.append(" rootBitmap!=null ");
                        v4_21.append(1);
                        com.yunke.util.j.a(v14_7, v4_21.toString());
                        com.yunke.common.net.g v5_14 = v3_0.getThirdUserId();
                        okhttp3.MultipartBody$Part$Companion v14_9 = new StringBuilder();
                        v14_9.append(v5_14);
                        v14_9.append(".webp");
                        java.util.Date v4_24 = new java.io.File(v12_35, v14_9.toString());
                        com.yunke.common.net.g v5_20 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v9_5, v18_1.l().left, v18_1.l().top, v18_1.l().width(), v18_1.l().height()));
                        if (android.os.Build$VERSION.SDK_INT < 30) {
                            v9_7 = android.graphics.Bitmap$CompressFormat.WEBP;
                        } else {
                            v9_7 = com.yunke.helper.script.i.a();
                        }
                        com.yunke.common.net.g v5_21 = com.blankj.utilcode.util.l0.u0(v5_20, v4_24, v9_7);
                        String v9_8 = v6_13.n();
                        String v12_40 = new StringBuilder();
                        v12_40.append("ScreenCaptureManager saveAvatar ");
                        v12_40.append(v5_21);
                        com.yunke.util.j.a(v9_8, v12_40.toString());
                        if (v5_21 == null) {
                            v4_25 = v1_8;
                        } else {
                            String v9_16;
                            com.yunke.common.net.g v5_22 = v4_24.getAbsolutePath();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_22, "avatarFile.absolutePath");
                            v2_15.setImgPath(v5_22);
                            com.yunke.common.net.g v5_23 = com.yunke.repository.db.AppDB.Companion;
                            String v9_10 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_10, "mContext");
                            v5_23.get(v9_10).getAppAvatarDao().insertAvatar(v2_15);
                            void v0_3 = v0_2.h(v2_15);
                            StringBuilder v18_2 = v6_13;
                            v20_0 = v1_8;
                            java.util.Date v1_33 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v4_24.getName(), okhttp3.RequestBody.Companion.create(v4_24, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                            java.util.Date v4_26 = v18_2.n();
                            String v6_20 = com.blankj.utilcode.util.k0.v(v1_33.body());
                            StringBuilder v7_22 = new StringBuilder();
                            v7_22.append("uploadAvatar ");
                            v7_22.append(v6_20);
                            v7_22.append(" ");
                            com.yunke.util.j.a(v4_26, v7_22.toString());
                            java.util.Date v1_35 = ((com.yunke.entity.YunkeDataEntity) v1_33.body());
                            if (v1_35 == null) {
                                v9_16 = 0;
                            } else {
                                java.util.Date v1_37 = ((com.yunke.common.net.entity.FileEntity) v1_35.getData());
                                if (v1_37 == null) {
                                } else {
                                    v9_16 = v1_37.getFilePath();
                                }
                            }
                            if (v9_16 == null) {
                                v9_16 = "";
                            }
                            java.util.Date v1_38 = v18_2.n();
                            java.util.Date v4_28 = new StringBuilder();
                            v4_28.append("uploadAvatar fileUrl ");
                            v4_28.append(v9_16);
                            v4_28.append(" ");
                            com.yunke.util.j.a(v1_38, v4_28.toString());
                            if (v9_16.length() <= 0) {
                            } else {
                                v3_0.setAvatar(v9_16);
                                java.util.Date v1_40 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_40, "mContext");
                                java.util.Date v1_42 = v5_23.get(v1_40).getAppAvatarDao();
                                v2_15.setUrl(v9_16);
                                v2_15.setUploadTime(new java.util.Date());
                                v1_42.updateAvatar(v2_15);
                                v2_15.setUrl(v9_16);
                                v2_15.setUploadTime(new java.util.Date());
                                v0_3.g0(v2_15);
                            }
                        }
                    }
                }
                v4_25.P0(1000);
                return v3_0;
            }
        }
        return v3_0;
    }

    private final String w(java.util.List p3, java.util.List p4)
    {
        String v0_2 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.minus(p3, p4), kotlin.random.Random.Default));
        p4.add(v0_2);
        if (p4.size() == p3.size()) {
            p4.clear();
        }
        return v0_2;
    }

    private final void y()
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.j.clear();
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
                com.yunke.helper.script.followers.TiktokFollowersScript.j.addAll(v1_0);
                return;
            }
        }
        return;
    }

    private final String z()
    {
        return this.w(com.yunke.helper.script.followers.TiktokFollowersScript.d, com.yunke.helper.script.followers.TiktokFollowersScript.e);
    }

    public final boolean B(int p5)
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

    public final boolean C(int p1)
    {
        return 1;
    }

    public final boolean E()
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

    public final boolean F()
    {
        int v0_1;
        if (com.yunke.helper.script.followers.TiktokFollowersScript.m > com.yunke.helper.script.followers.TiktokFollowersScript.i.size()) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        int v3_1 = com.yunke.helper.script.followers.TiktokFollowersScript.i.size();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("上限判断---");
        v4_1.append(com.yunke.helper.script.followers.TiktokFollowersScript.m);
        v4_1.append("---");
        v4_1.append(v3_1);
        v4_1.append("----");
        v4_1.append(v0_1);
        com.yunke.util.j.a(v1_3, v4_1.toString());
        return v0_1;
    }

    public final boolean G()
    {
        if (com.yunke.rpa.api.By.a.R0("直播已结束").w0(1).P(1000) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean I()
    {
        int v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        if (kotlin.text.StringsKt.contains$default(v0_0.getFollowSource(), "1", 0, 2, 0)) {
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean L()
    {
        int v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        if (kotlin.text.StringsKt.contains$default(v0_0.getFollowSource(), "3", 0, 2, 0)) {
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean N()
    {
        if (com.yunke.rpa.api.By.a.q("android.widget.TextView").x("复制名字和修改备注").w0(1).P(1000) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean O()
    {
        if (((System.currentTimeMillis() - com.yunke.helper.script.followers.TiktokFollowersScript.t) - ((long) 20000)) <= ((long) (this.u() * 60000))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void Q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p2);
        return;
    }

    public final boolean R(com.yunke.rpa.uni.UiObject p4)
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

    public final void S()
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.t = System.currentTimeMillis();
        return;
    }

    public final boolean U(com.yunke.repository.model.TiktokFollowersTaskModel p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskModel");
        com.yunke.helper.script.followers.TiktokFollowersScript.n = "";
        com.yunke.helper.script.followers.TiktokFollowersScript.i.clear();
        com.yunke.helper.script.followers.TiktokFollowersScript.d.clear();
        com.yunke.helper.script.followers.TiktokFollowersScript.f = 0;
        com.yunke.helper.script.followers.TiktokFollowersScript.e.clear();
        com.yunke.helper.script.followers.TiktokFollowersScript.g = p8;
        this.y();
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_AI_FOLLOWER");
        String v1_4 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        String v2_0 = 0;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_4 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v1_4.getCommentFilterWords())) {
            String v1_7 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
            if (v1_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_7 = 0;
            }
            String v1_8 = v1_7.getKeywords();
            int v4_1 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
            if (v4_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v4_1 = 0;
            }
            v1_8.addAll(this.n(v4_1.getCommentFilterWords()));
        }
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.k()) {
                String v0_7 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v0_7 = 0;
                }
                if (v0_7.getType() != 1) {
                    com.yunke.helper.script.followers.TiktokFollowersScript.d.add("抖音广义吸粉");
                } else {
                    com.yunke.helper.script.followers.TiktokFollowersScript.d.add("抖音竞品吸粉");
                }
                String v0_13 = com.yunke.helper.script.Script.a.n();
                int v4_4 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
                if (v4_4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v4_4 = 0;
                }
                String v1_16 = com.yunke.util.GsonUtils.a.d(v4_4);
                int v4_6 = new StringBuilder();
                v4_6.append("吸粉配置---");
                v4_6.append(v1_16);
                com.yunke.util.j.a(v0_13, v4_6.toString());
                String v1_18 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
                if (v1_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_18 = 0;
                }
                String v1_19 = v1_18.getFollowMin();
                int v4_7 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
                if (v4_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v4_7 = 0;
                }
                com.yunke.helper.script.followers.TiktokFollowersScript.m = kotlin.random.Random.Default.nextInt(v1_19, v4_7.getFollowMax());
                String v0_17 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
                if (v0_17 != null) {
                    v2_0 = v0_17;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                if (v2_0.getPmMethod() == 2) {
                    String v1_2 = java.util.UUID.randomUUID().toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "randomUUID().toString()");
                    com.yunke.helper.script.followers.TiktokFollowersScript.n = kotlin.text.StringsKt.replace$default(v1_2, "-", "", 0, 4, 0);
                } else {
                    this.s();
                }
                return this.X(p8, p9);
            } else {
                return 0;
            }
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
            return 0;
        }
    }

    public final boolean e0(com.yunke.repository.model.CompetitorsModel p19, com.yunke.repository.db.table.AppInstanceModel p20, boolean p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "competitorsModel");
        this.Q("正在进入搜索频道，请稍等...");
        int v3_3 = 0;
        com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
        if (p20 != null) {
            com.yunke.rpa.api.By.a.P0(1000);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", p20.getIndex());
        } else {
            com.yunke.rpa.api.By.a.P0(1000);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
        }
        int v10_0 = com.yunke.rpa.api.By.a;
        v10_0.P0(2000);
        if (!this.k()) {
            int v14_4;
            com.yunke.rpa.api.By v1_26 = v10_0.q("EditText").r(1).P(5000);
            com.yunke.helper.script.Script v16 = com.yunke.helper.script.Script.a;
            int v13_5 = v16.n();
            if (v1_26 == null) {
                v14_4 = 0;
            } else {
                v14_4 = 1;
            }
            int v15_5 = new StringBuilder();
            v15_5.append("checkTiktokHome   searchEditNode!=null ");
            v15_5.append(v14_4);
            v15_5.append(" ");
            com.yunke.util.j.a(v13_5, v15_5.toString());
            if (v1_26 != null) {
                long v2_29;
                if (!android.text.TextUtils.isEmpty(p19.getId())) {
                    v2_29 = p19.getId();
                } else {
                    v2_29 = p19.getName();
                }
                int v14_0;
                int v12_10 = v16.n();
                int v14_5 = com.yunke.rpa.uni.UiObject.u(v1_26, 0, 0, 2, 0);
                com.yunke.rpa.api.By v1_40 = v1_26.K0(v2_29, 0);
                int v15_7 = new StringBuilder();
                v15_7.append("checkTiktokHome   searchClickState click ");
                v15_7.append(v14_5);
                v15_7.append(" text=");
                v15_7.append(v1_40);
                v15_7.append(" ");
                com.yunke.util.j.a(v12_10, v15_7.toString());
                v10_0.P0(1000);
                com.yunke.rpa.api.By v1_43 = new StringBuilder();
                v1_43.append("开始查找“");
                v1_43.append(v2_29);
                v1_43.append("”，请稍等...");
                this.Q(v1_43.toString());
                com.yunke.rpa.api.By v1_2 = v10_0.q("TextView").n0("搜索").P(3000);
                long v2_0 = v16.n();
                if (v1_2 == null) {
                    v14_0 = 0;
                } else {
                    v14_0 = 1;
                }
                int v15_1 = new StringBuilder();
                v15_1.append("checkTiktokHome   searchTvNode!=null ");
                v15_1.append(v14_0);
                v15_1.append(" ");
                com.yunke.util.j.a(v2_0, v15_1.toString());
                if (v1_2 != null) {
                    if (!this.k()) {
                        com.yunke.rpa.api.By.x(v10_0, v1_2.unwrap(), 0, 0, 4, 0);
                        if (!this.k()) {
                            v10_0.P0(1500);
                            this.Q("进入搜索列表...");
                            if (!p21) {
                                int v3_0;
                                com.yunke.rpa.api.By v1_4 = v10_0.q("androidx.viewpager.widget.ViewPager").P(3000);
                                long v2_4 = v16.n();
                                if (v1_4 == null) {
                                    v3_0 = 0;
                                } else {
                                    v3_0 = 1;
                                }
                                int v4_1 = new StringBuilder();
                                v4_1.append("findVideo vpNode ");
                                v4_1.append(v3_0);
                                com.yunke.util.j.a(v2_4, v4_1.toString());
                                if (v1_4 != null) {
                                    return 1;
                                } else {
                                    com.yunke.util.j.a(v16.n(), "第一个视频没找到，直接退出");
                                    return 0;
                                }
                            } else {
                                int v15_3;
                                int v13_3 = v10_0.q("HorizontalScrollView").w0(1).P(2000);
                                int v14_2 = v16.n();
                                if (v13_3 == 0) {
                                    v15_3 = 0;
                                } else {
                                    v15_3 = 1;
                                }
                                int v4_3 = new StringBuilder();
                                v4_3.append("findVideo hsNode!=null ");
                                v4_3.append(v15_3);
                                v4_3.append(" ");
                                com.yunke.util.j.a(v14_2, v4_3.toString());
                                if (v13_3 != 0) {
                                    com.yunke.rpa.uni.UiObject.s0(v1_2, 0, 0, 2, 0);
                                    com.yunke.rpa.api.By v1_7 = v10_0.q("HorizontalScrollView").P(2000);
                                    if (v1_7 != null) {
                                        if (!this.k()) {
                                            com.yunke.rpa.api.By v8_5;
                                            v10_0.P0(2000);
                                            com.yunke.rpa.api.By v1_8 = v1_7.N(v10_0.R0("用户"));
                                            int v4_8 = v16.n();
                                            if (v1_8 == null) {
                                                v8_5 = 0;
                                            } else {
                                                v8_5 = 1;
                                            }
                                            com.yunke.rpa.api.By v1_10;
                                            if (v1_8 == null) {
                                                v1_10 = 0;
                                            } else {
                                                com.yunke.rpa.api.By v1_9 = v1_8.u0();
                                                if (v1_9 == null) {
                                                } else {
                                                    v1_10 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_9, 0, 0, 2, 0));
                                                }
                                            }
                                            int v4_9;
                                            int v9_2 = new StringBuilder();
                                            v9_2.append("findVideo videoNode!=null ");
                                            v9_2.append(v8_5);
                                            v9_2.append(" ");
                                            v9_2.append(v1_10);
                                            com.yunke.util.j.a(v4_8, v9_2.toString());
                                            v10_0.P0(5000);
                                            com.yunke.rpa.api.By v1_16 = v10_0.q("androidx.viewpager.widget.ViewPager").w0(1).P(2000);
                                            long v2_8 = v16.n();
                                            if (v1_16 == null) {
                                                v4_9 = 0;
                                            } else {
                                                v4_9 = 1;
                                            }
                                            com.yunke.rpa.api.By v8_8;
                                            if (v1_16 == null) {
                                                v8_8 = 0;
                                            } else {
                                                v8_8 = Boolean.valueOf(v1_16.refresh());
                                            }
                                            int v9_4 = new StringBuilder();
                                            v9_4.append("findVideo vpNode ");
                                            v9_4.append(v4_9);
                                            v9_4.append(" refresh=");
                                            v9_4.append(v8_8);
                                            com.yunke.util.j.a(v2_8, v9_4.toString());
                                            if (v1_16 != null) {
                                                if (!this.k()) {
                                                    com.yunke.rpa.api.By v1_17 = v1_16.I(v10_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                                    long v2_13 = v16.n();
                                                    int v4_13 = v1_17.size();
                                                    com.yunke.rpa.uni.UiObject v6_4 = new StringBuilder();
                                                    v6_4.append("findVideo rvArray ");
                                                    v6_4.append(v4_13);
                                                    com.yunke.util.j.a(v2_13, v6_4.toString());
                                                    long v2_14 = v1_17.iterator();
                                                    while (v2_14.hasNext()) {
                                                        int v4_23 = ((com.yunke.rpa.uni.UiObject) v2_14.next());
                                                        com.yunke.rpa.uni.UiObject v6_15 = com.yunke.helper.script.Script.a.n();
                                                        int v4_24 = v4_23.l();
                                                        com.yunke.rpa.api.By v8_16 = new StringBuilder();
                                                        v8_16.append("findVideo rvArray bounds=");
                                                        v8_16.append(v4_24);
                                                        com.yunke.util.j.a(v6_15, v8_16.toString());
                                                    }
                                                    com.yunke.rpa.api.By v1_20;
                                                    long v2_15 = v1_17.size();
                                                    if (v2_15 == 1) {
                                                        v1_20 = ((com.yunke.rpa.uni.UiObject) v1_17.get(0));
                                                    } else {
                                                        if (v2_15 == 2) {
                                                            v1_20 = ((com.yunke.rpa.uni.UiObject) v1_17.get(1));
                                                        } else {
                                                            if (v2_15 == 3) {
                                                                v1_20 = ((com.yunke.rpa.uni.UiObject) v1_17.get(2));
                                                            } else {
                                                                v1_20 = 0;
                                                            }
                                                        }
                                                    }
                                                    com.yunke.rpa.uni.UiObject v6_6;
                                                    long v2_16 = com.yunke.helper.script.Script.a;
                                                    int v4_17 = v2_16.n();
                                                    if (v1_20 == null) {
                                                        v6_6 = 0;
                                                    } else {
                                                        v6_6 = 1;
                                                    }
                                                    com.yunke.rpa.api.By v8_12;
                                                    if (v1_20 == null) {
                                                        v8_12 = 0;
                                                    } else {
                                                        v8_12 = Boolean.valueOf(v1_20.F0());
                                                    }
                                                    if (v1_20 != null) {
                                                        int v9_5 = v1_20.q();
                                                        if (v9_5 != 0) {
                                                            v3_3 = Integer.valueOf(v9_5.size());
                                                        }
                                                    }
                                                    int v9_7 = new StringBuilder();
                                                    v9_7.append("findVideo videoRvNode ");
                                                    v9_7.append(v6_6);
                                                    v9_7.append("  scrollable=");
                                                    v9_7.append(v8_12);
                                                    v9_7.append(" size=");
                                                    v9_7.append(v3_3);
                                                    com.yunke.util.j.a(v4_17, v9_7.toString());
                                                    if (v1_20 != null) {
                                                        if (!this.k()) {
                                                            long v2_17 = v2_16.n();
                                                            int v3_7 = v1_20.q().size();
                                                            int v4_19 = new StringBuilder();
                                                            v4_19.append("videoRvNode==");
                                                            v4_19.append(v3_7);
                                                            com.yunke.util.j.a(v2_17, v4_19.toString());
                                                            long v2_18 = v1_20.p();
                                                            int v3_9 = 0;
                                                            while (v3_9 < v2_18) {
                                                                int v4_21 = v1_20.o(v3_9);
                                                                if (v4_21 != 0) {
                                                                    com.yunke.rpa.api.By v8_14 = com.yunke.rpa.api.By.a;
                                                                    if (v4_21.N(v8_14.q("com.lynx.tasm.behavior.ui.LynxFlattenUI").w0(1)) != null) {
                                                                        com.yunke.rpa.api.By.t0(v8_14, ((v4_21.l().right - v4_21.l().left) / 2), (v4_21.l().top + ((v4_21.l().bottom - v4_21.l().top) / 2)), 0, 0, 8, 0);
                                                                        int v4_20 = 1;
                                                                        if (!this.k()) {
                                                                            this.Q("进入个人主页...");
                                                                            com.yunke.rpa.api.By.a.P0(1000);
                                                                            return v4_20;
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    }
                                                                }
                                                                v3_9++;
                                                            }
                                                            v4_20 = 0;
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v2_16.n(), "videoRvNode为null");
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                com.yunke.util.j.a(v16.n(), "第一个用户没找到，直接退出");
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.util.j.a(v16.n(), "checkTiktokHome   222222 ");
                                    return 0;
                                }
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
    }

    public final void g(com.yunke.repository.model.TiktokFollowersPushTaskModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "model");
        android.app.Application v0_6 = com.yunke.helper.script.followers.TiktokFollowersScript.k.iterator();
        do {
            android.content.Intent v1_0;
            Class v2_0 = 0;
            if (!v0_6.hasNext()) {
                v1_0 = 0;
                break;
            } else {
                int v3_3;
                v1_0 = v0_6.next();
                int v3_2 = ((com.yunke.repository.model.TiktokFollowersPushTaskModel) v1_0).getFollower();
                if (v3_2 == 0) {
                    v3_3 = 0;
                } else {
                    v3_3 = v3_2.getThirdUserId();
                }
                int v4_1;
                int v4_0 = p6.getFollower();
                if (v4_0 == 0) {
                    v4_1 = 0;
                } else {
                    v4_1 = v4_0.getThirdUserId();
                }
            }
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(v3_3, v4_1));
        if (((com.yunke.repository.model.TiktokFollowersPushTaskModel) v1_0) == null) {
            p6.setBatchId(com.yunke.helper.script.followers.TiktokFollowersScript.n);
            android.app.Application v0_3 = com.yunke.helper.script.followers.TiktokFollowersScript.h;
            if (v0_3 != null) {
                v2_0 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            }
            p6.setExecutor(v2_0);
            com.yunke.helper.script.followers.TiktokFollowersScript.k.add(p6);
            com.yunke.helper.script.followers.TiktokFollowersScript.f = 1;
            android.content.Intent v1_3 = new android.content.Intent();
            v1_3.putExtra("type", 99);
            v1_3.putExtra("body", com.yunke.util.GsonUtils.a.d(p6));
            v1_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_3);
            return;
        } else {
            return;
        }
    }

    public final com.yunke.repository.model.TiktokFollowersPushTaskModel j(com.yunke.repository.model.TiktokFollowersPushTaskModel p31, String p32)
    {
        void v0 = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "contactsModelBase");
        if (!this.k()) {
            if (p31.getFollower() == null) {
                p31.setFollower(new com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0));
            }
            com.yunke.repository.db.table.TokerTiktokAvatarModel v7_13;
            java.util.Date v3_4 = com.yunke.rpa.api.By.a;
            v3_4.P0(1000);
            com.yunke.repository.db.table.TokerTiktokAvatarModel v7_10 = v3_4.q("android.widget.TextView").x("复制名字和修改备注").w0(1).P(1000);
            if (v7_10 == null) {
                v7_13 = 0;
            } else {
                okhttp3.MediaType v9_12 = p31.getFollower();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_12);
                v9_12.setNickName(v7_10.Q0());
                v7_13 = kotlin.Unit.INSTANCE;
            }
            if (v7_13 != null) {
                okhttp3.MediaType v9_16 = v3_4.q("ImageView").v("更多").r(1).P(3000);
                if (v9_16 == null) {
                    v9_16 = v3_4.q("android.view.ViewGroup").v("更多").r(1).P(2000);
                }
                String v15_18;
                String v10_7 = com.yunke.helper.script.Script.a;
                okhttp3.MultipartBody$Part$Companion v13_16 = v10_7.n();
                if (v9_16 == null) {
                    v15_18 = 0;
                } else {
                    v15_18 = 1;
                }
                String v8_27;
                if (v9_16 == null) {
                    v8_27 = 0;
                } else {
                    v8_27 = v9_16.F();
                }
                okhttp3.MediaType v9_26;
                if (v9_16 == null) {
                    v9_26 = 0;
                } else {
                    v9_26 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v9_16, 0, 0, 2, 0));
                }
                String v12_34 = new StringBuilder();
                v12_34.append("个人信息内容获取moreNode !=");
                v12_34.append(v15_18);
                v12_34.append(" desc=");
                v12_34.append(v8_27);
                v12_34.append("  click=");
                v12_34.append(v9_26);
                com.yunke.util.j.a(v13_16, v12_34.toString());
                v3_4.P0(1000);
                String v8_2 = v3_4.q("TextView").r0("抖音号").P(3000);
                if (v8_2 != null) {
                    String v12_1 = p31.getFollower();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_1);
                    String v8_4 = v8_2.Q0().substring(4);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "this as java.lang.String).substring(startIndex)");
                    v12_1.setThirdUserId(v8_4);
                    com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
                    v3_4.P0(1000);
                    String v8_5 = p31.getFollower();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_5);
                    if (!this.D(v8_5.getThirdUserId())) {
                        if (!this.k()) {
                            String v10_0;
                            String v8_11 = com.yunke.rpa.uni.BySelector.Q(v3_4.q("TextView").n0("获赞"), 0, 1, 0);
                            okhttp3.MediaType v9_2 = v10_7.n();
                            if (v8_11 == null) {
                                v10_0 = 0;
                            } else {
                                v10_0 = 1;
                            }
                            String v12_4;
                            if (v8_11 == null) {
                                v12_4 = 0;
                            } else {
                                v12_4 = v8_11.u0();
                            }
                            String v12_5;
                            if (v12_4 == null) {
                                v12_5 = 0;
                            } else {
                                v12_5 = 1;
                            }
                            String v14_1;
                            if (v8_11 == null) {
                                v14_1 = 0;
                            } else {
                                String v17_1 = v8_11.u0();
                                if (v17_1 == null) {
                                } else {
                                    String v17_2 = v17_1.q();
                                    if (v17_2 == null) {
                                    } else {
                                        v14_1 = Integer.valueOf(v17_2.size());
                                    }
                                }
                            }
                            java.util.Date v3_1;
                            String v15_2 = new StringBuilder();
                            v15_2.append("个人信息内容获取likeDescNode =");
                            v15_2.append(v10_0);
                            v15_2.append(" likeDescNode parent=");
                            v15_2.append(v12_5);
                            v15_2.append("  children size=");
                            v15_2.append(v14_1);
                            com.yunke.util.j.a(v9_2, v15_2.toString());
                            if (v8_11 == null) {
                                v3_1 = 0;
                            } else {
                                StringBuilder v5_5 = v8_11.u0();
                                if (v5_5 == null) {
                                } else {
                                    StringBuilder v5_6 = v5_5.u0();
                                    if (v5_6 == null) {
                                    } else {
                                        v3_1 = v5_6.I(v3_4.q("TextView"));
                                    }
                                }
                            }
                            if ((v3_1 != null) && (v3_1.size() == 6)) {
                                StringBuilder v5_8 = v3_1.size();
                                String v12_6 = 0;
                                while (v12_6 < v5_8) {
                                    String v6_11 = ((com.yunke.rpa.uni.UiObject) v3_1.get(v12_6)).Q0();
                                    if (v12_6 == null) {
                                        okhttp3.MediaType v9_22 = p31.getFollower();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_22);
                                        if (android.text.TextUtils.isEmpty(v6_11)) {
                                            v6_11 = "0";
                                        }
                                        v9_22.setLike(v6_11);
                                    } else {
                                        if (v12_6 == 2) {
                                            okhttp3.MediaType v9_23 = p31.getFollower();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_23);
                                            if (android.text.TextUtils.isEmpty(v6_11)) {
                                                v6_11 = "0";
                                            }
                                            v9_23.setFollowing(v6_11);
                                        } else {
                                            if (v12_6 == 4) {
                                                okhttp3.MediaType v9_24 = p31.getFollower();
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_24);
                                                if (android.text.TextUtils.isEmpty(v6_11)) {
                                                    v6_11 = "0";
                                                }
                                                v9_24.setFollower(v6_11);
                                            }
                                        }
                                    }
                                    v12_6++;
                                }
                            }
                            StringBuilder v5_12;
                            java.util.Date v3_3 = com.yunke.rpa.api.By.a;
                            StringBuilder v5_11 = v3_3.q("TextView").r0("IP：").P(1000);
                            if (v5_11 == null) {
                                v5_12 = "";
                            } else {
                                v5_12 = String.valueOf(v5_11.getText());
                            }
                            if (!android.text.TextUtils.isEmpty(v5_12)) {
                                String v8_15 = p31.getFollower();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_15);
                                okhttp3.MediaType v9_4 = p31.getFollower();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_4);
                                okhttp3.MediaType v9_5 = v9_4.getLabels();
                                String v10_3 = new StringBuilder();
                                v10_3.append(v9_5);
                                v10_3.append(",");
                                v10_3.append(v5_12);
                                v8_15.setLabels(v10_3.toString());
                            }
                            if (!this.k()) {
                                StringBuilder v5_20 = com.yunke.rpa.uni.BySelector.Q(v3_3.R0("私密账号").m("TextView"), 0, 1, 0);
                                com.yunke.rpa.uni.UiObject vtmp86 = com.yunke.rpa.uni.BySelector.Q(v3_3.R0("账号已经注销").m("TextView"), 0, 1, 0);
                                if (v5_20 == null) {
                                    if (vtmp86 == null) {
                                        String v8_18;
                                        String v4_7 = com.yunke.rpa.uni.BySelector.Q(v3_3.q("ImageView").z("用户头像"), 0, 1, 0);
                                        StringBuilder v5_24 = com.yunke.helper.script.Script.a;
                                        com.yunke.repository.db.table.TokerTiktokAvatarModel v7_1 = v5_24.n();
                                        if (v4_7 == null) {
                                            v8_18 = 0;
                                        } else {
                                            v8_18 = 1;
                                        }
                                        String v17_5;
                                        okhttp3.MultipartBody$Part$Companion v22_0;
                                        StringBuilder v5_30;
                                        okhttp3.MediaType v9_9 = new StringBuilder();
                                        v9_9.append("userAvatarNode!=null ");
                                        v9_9.append(v8_18);
                                        com.yunke.util.j.a(v7_1, v9_9.toString());
                                        String v8_20 = this.x(1);
                                        if (v4_7 == null) {
                                            v17_5 = v4_7;
                                            v22_0 = v8_20;
                                            v5_30 = 1;
                                        } else {
                                            com.yunke.repository.db.table.TokerTiktokAvatarModel v7_4 = p31.getFollower();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
                                            com.yunke.repository.db.table.TokerTiktokAvatarModel v7_6 = this.A(v7_4.getThirdUserId());
                                            v3_3.P0(1000);
                                            if (v7_6 != null) {
                                                v17_5 = v4_7;
                                                v22_0 = v8_20;
                                                if (v7_6.getUrl().length() != 0) {
                                                    java.util.Date v2_3 = p31.getFollower();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                                                    v2_3.setAvatar(v7_6.getUrl());
                                                } else {
                                                    java.util.Date v2_5 = new java.io.File(v7_6.getImgPath());
                                                    v8_20 = okhttp3.MultipartBody$Part.Companion;
                                                    java.util.Date v2_9 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), v8_20.createFormData("file", v2_5.getName(), okhttp3.RequestBody.Companion.create(v2_5, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                                    v4_7 = v2_9.body();
                                                    if (v4_7 == null) {
                                                    } else {
                                                        java.util.Date v2_11 = ((com.yunke.entity.YunkeDataEntity) v2_9.body());
                                                        if (v2_11 == null) {
                                                            v4_7 = 0;
                                                        } else {
                                                            java.util.Date v2_13 = ((com.yunke.common.net.entity.FileEntity) v2_11.getData());
                                                            if (v2_13 == null) {
                                                            } else {
                                                                v4_7 = v2_13.getFilePath();
                                                            }
                                                        }
                                                        String v6_6;
                                                        if (v4_7 != null) {
                                                            v6_6 = v4_7;
                                                        } else {
                                                            v6_6 = "";
                                                        }
                                                        if (v6_6.length() <= 0) {
                                                        } else {
                                                            java.util.Date v2_15 = p31.getFollower();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_15);
                                                            v2_15.setAvatar(v6_6);
                                                            java.util.Date v3_8 = com.yunke.helper.UiApp.mContext;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "mContext");
                                                            java.util.Date v2_18 = com.yunke.repository.db.AppDB.Companion.get(v3_8).getAppAvatarDao();
                                                            v7_6.setUrl(v6_6);
                                                            v7_6.setUploadTime(new java.util.Date());
                                                            v2_18.updateAvatar(v7_6);
                                                            v7_6.setUrl(v6_6);
                                                            v7_6.setUploadTime(new java.util.Date());
                                                            v0 = this.g0(v7_6);
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.a(v5_24.n(), "个人信息获取的实体为空");
                                                try {
                                                    com.yunke.repository.db.table.TokerTiktokAvatarModel v7_12 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                                                    String v15_7 = p31.getFollower();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v15_7);
                                                    v7_12.setTiktokId(v15_7.getThirdUserId());
                                                    v7_12.setCreateTime(new java.util.Date());
                                                } catch (Exception) {
                                                    v17_5 = v4_7;
                                                    v22_0 = v8_20;
                                                    java.util.Date v2_21 = com.yunke.rpa.api.By.a;
                                                    com.yunke.rpa.api.By.h(v2_21, 0, 0, 2, 0);
                                                    v2_21.P0(1000);
                                                    return 0;
                                                }
                                                com.yunke.util.j.a(v5_24.n(), "个人信息获取的实体为空1");
                                                v0 = this.T(0);
                                                Thread.sleep(1000);
                                                String v11_5 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_5, "getInstance(\n           …iceImgUrl(UiApp.mContext)");
                                                com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v11_5);
                                                v3_3.P0(1500);
                                                String v11_6 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v11_5);
                                                if ((com.yunke.helper.utils.k.f()) && (v11_6 == null)) {
                                                    v3_3.P0(1500);
                                                }
                                                okhttp3.MultipartBody$Part$Companion v13_10;
                                                java.util.Date v3_12 = v5_24.n();
                                                if (v11_6 == null) {
                                                    v13_10 = 0;
                                                } else {
                                                    v13_10 = 1;
                                                }
                                                String v12_18;
                                                if (v7_12.getTiktokId().length() <= 0) {
                                                    v12_18 = 0;
                                                } else {
                                                    v12_18 = 1;
                                                }
                                                v17_5 = v4_7;
                                                String v4_13 = new StringBuilder();
                                                String v18 = v5_24;
                                                v4_13.append("image!=null ");
                                                v4_13.append(0);
                                                StringBuilder v5_29 = v12_18;
                                                v4_13.append("---rootBitmap=");
                                                v4_13.append(v13_10);
                                                v4_13.append("---");
                                                v4_13.append(v5_29);
                                                v4_13.append(" ");
                                                v4_7 = v4_13.toString();
                                                com.yunke.util.j.a(v3_12, v4_7);
                                                String v12_21 = 1;
                                                try {
                                                    v0 = v0.T(1);
                                                } catch (Exception) {
                                                    v22_0 = v8_20;
                                                    v5_30 = v12_21;
                                                    v0 = v0.T(v5_30);
                                                } catch (Exception) {
                                                }
                                                if ((v11_6 == null) || (v7_12.getTiktokId().length() <= 0)) {
                                                    v22_0 = v8_20;
                                                    v12_21 = 1;
                                                    v0 = v0.T(1);
                                                } else {
                                                    java.util.Date v3_16 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                                    StringBuilder v5_32 = new StringBuilder();
                                                    v5_32.append(v3_16);
                                                    v5_32.append(java.io.File.separator);
                                                    v5_32.append("tiktok");
                                                    java.util.Date v3_18 = v5_32.toString();
                                                    String v4_16 = v18.n();
                                                    StringBuilder v5_33 = com.blankj.utilcode.util.h0.l(v3_18);
                                                    String v12_23 = new StringBuilder();
                                                    v12_23.append("ScreenCaptureManager xxxx=");
                                                    v12_23.append(v5_33);
                                                    v12_23.append(" rootBitmap!=null ");
                                                    v5_30 = 1;
                                                    try {
                                                        v12_23.append(1);
                                                    } catch (Exception) {
                                                        v22_0 = v8_20;
                                                    }
                                                    StringBuilder v5_43;
                                                    com.yunke.util.j.a(v4_16, v12_23.toString());
                                                    StringBuilder v5_36 = p31.getFollower();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_36);
                                                    StringBuilder v5_37 = v5_36.getThirdUserId();
                                                    String v12_25 = new StringBuilder();
                                                    v12_25.append(v5_37);
                                                    v12_25.append(".webp");
                                                    v4_7 = new java.io.File(v3_18, v12_25.toString());
                                                    java.util.Date v3_22 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v11_6, v17_5.l().left, v17_5.l().top, v17_5.l().width(), v17_5.l().height()));
                                                    if (android.os.Build$VERSION.SDK_INT < 30) {
                                                        v5_43 = android.graphics.Bitmap$CompressFormat.WEBP;
                                                    } else {
                                                        v5_43 = com.yunke.helper.script.i.a();
                                                    }
                                                    java.util.Date v3_23 = com.blankj.utilcode.util.l0.u0(v3_22, v4_7, v5_43);
                                                    StringBuilder v5_44 = v18.n();
                                                    String v11_9 = new StringBuilder();
                                                    v11_9.append("ScreenCaptureManager saveAvatar ");
                                                    v11_9.append(v3_23);
                                                    com.yunke.util.j.a(v5_44, v11_9.toString());
                                                    if (v3_23 == null) {
                                                    } else {
                                                        java.util.Date v3_24 = v4_7.getAbsolutePath();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_24, "avatarFile.absolutePath");
                                                        v7_12.setImgPath(v3_24);
                                                        java.util.Date v3_26 = com.yunke.repository.db.AppDB.Companion;
                                                        StringBuilder v5_46 = com.yunke.helper.UiApp.mContext;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_46, "mContext");
                                                        v3_26.get(v5_46).getAppAvatarDao().insertAvatar(v7_12);
                                                        v0 = v0.h(v7_12);
                                                        String v11_13 = com.yunke.common.i.d().getUserId();
                                                        String v12_30 = com.yunke.common.i.d().getToken();
                                                        String v15_17 = v4_7.getName();
                                                        v22_0 = v8_20;
                                                        v8_20 = okhttp3.MediaType.Companion.parse("*/*");
                                                        v4_7 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(v11_13, v12_30, okhttp3.MultipartBody$Part.Companion.createFormData("file", v15_17, okhttp3.RequestBody.Companion.create(v4_7, v8_20))).execute().body());
                                                        if (v4_7 == null) {
                                                            v4_7 = 0;
                                                        } else {
                                                            v4_7 = ((com.yunke.common.net.entity.FileEntity) v4_7.getData());
                                                            if (v4_7 == null) {
                                                            } else {
                                                                v4_7 = v4_7.getFilePath();
                                                            }
                                                        }
                                                        String v6_8;
                                                        if (v4_7 != null) {
                                                            v6_8 = v4_7;
                                                        } else {
                                                            v6_8 = "";
                                                        }
                                                        v4_7 = v18.n();
                                                        StringBuilder v5_53 = new StringBuilder();
                                                        v8_20 = "uploadAvatar fileUrl ";
                                                        v5_53.append("uploadAvatar fileUrl ");
                                                        v5_53.append(v6_8);
                                                        v5_53.append(" ");
                                                        com.yunke.util.j.a(v4_7, v5_53.toString());
                                                        if (v6_8.length() <= 0) {
                                                        } else {
                                                            java.util.Date v2_24 = p31.getFollower();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_24);
                                                            v2_24.setAvatar(v6_8);
                                                            java.util.Date v2_25 = com.yunke.helper.UiApp.mContext;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_25, "mContext");
                                                            java.util.Date v2_27 = v3_26.get(v2_25).getAppAvatarDao();
                                                            v7_12.setUrl(v6_8);
                                                            v7_12.setUploadTime(new java.util.Date());
                                                            v2_27.updateAvatar(v7_12);
                                                            v7_12.setUrl(v6_8);
                                                            v7_12.setUploadTime(new java.util.Date());
                                                            v0 = v0.g0(v7_12);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!v0.k()) {
                                            String v8_24;
                                            java.util.Date v2_31 = com.yunke.helper.script.Script.a;
                                            java.util.Date v3_29 = v2_31.n();
                                            if (v17_5 == null) {
                                                v8_24 = 0;
                                            } else {
                                                v8_24 = v5_30;
                                            }
                                            String v4_26 = new StringBuilder();
                                            v4_26.append("个人信息");
                                            v4_26.append(v8_24);
                                            com.yunke.util.j.a(v3_29, v4_26.toString());
                                            if (v0.q()) {
                                                this.r(p31);
                                            }
                                            if (!v0.k()) {
                                                String v8_25;
                                                if (!android.text.TextUtils.isEmpty(v22_0)) {
                                                    v8_25 = v22_0;
                                                } else {
                                                    v8_25 = v0.x(0);
                                                }
                                                java.util.Date v3_33 = v2_31.n();
                                                String v4_29 = new StringBuilder();
                                                v4_29.append("获取回复内容");
                                                v4_29.append(v8_25);
                                                com.yunke.util.j.a(v3_33, v4_29.toString());
                                                if ((v0.P()) && ((!android.text.TextUtils.isEmpty(v8_25)) && (!v0.o(v8_25, p31)))) {
                                                    java.util.Date v3_37 = v2_31.n();
                                                    String v4_32 = new StringBuilder();
                                                    v4_32.append("发私信失败");
                                                    v4_32.append(v8_25);
                                                    com.yunke.util.j.a(v3_37, v4_32.toString());
                                                }
                                                com.yunke.rpa.api.By.a.P0(1000);
                                                if (!v0.k()) {
                                                    com.yunke.util.j.a(v2_31.n(), "个人信息获取完成");
                                                    java.util.Date v2_33 = p31.getFollower();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_33);
                                                    v0.i(v2_33.getThirdUserId());
                                                    return p31;
                                                }
                                            }
                                        }
                                        return p31;
                                    } else {
                                        p31.setCustomerType(2);
                                        com.yunke.rpa.api.By.h(v3_3, 0, 0, 2, 0);
                                        v3_3.P0(1000);
                                        return p31;
                                    }
                                } else {
                                    p31.setCustomerType(1);
                                    com.yunke.rpa.api.By.h(v3_3, 0, 0, 2, 0);
                                    v3_3.P0(1000);
                                    return p31;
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
                    com.yunke.util.j.a(v10_7.n(), "个人信息内容获取失败");
                    com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
                    v3_4.P0(1000);
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean k()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.followers.TiktokFollowersScript.s;
            if (v2_1 == null) {
                com.yunke.helper.script.followers.TiktokFollowersScript.s = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "成长任务主动中断");
            }
        }
        return v1;
    }

    public final String x(boolean p5)
    {
        int v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
        com.yunke.repository.model.TiktokFollowersTaskModel v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        if (v0_0.getPmMethod() != 2) {
            if (p5 == null) {
                if (com.yunke.helper.script.followers.TiktokFollowersScript.v) {
                    return com.yunke.helper.script.followers.TiktokFollowersScript.u;
                }
            } else {
                this.t();
            }
            return "";
        } else {
            String v5_4 = com.yunke.helper.script.followers.TiktokFollowersScript.g;
            if (v5_4 != null) {
                v1 = v5_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            }
            return v1.getPmScript();
        }
    }
}
