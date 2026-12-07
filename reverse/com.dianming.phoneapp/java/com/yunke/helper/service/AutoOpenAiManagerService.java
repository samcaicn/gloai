package com.yunke.helper.service;
public final class AutoOpenAiManagerService extends android.app.IntentService {
    public static final com.yunke.helper.service.AutoOpenAiManagerService$Companion c;
    public static final int d;
    private static volatile boolean e;
    private String a;
    private String b;

    static AutoOpenAiManagerService()
    {
        com.yunke.helper.service.AutoOpenAiManagerService.c = new com.yunke.helper.service.AutoOpenAiManagerService$Companion(0);
        com.yunke.helper.service.AutoOpenAiManagerService.d = 8;
        return;
    }

    public AutoOpenAiManagerService()
    {
        super(com.yunke.helper.service.AutoOpenAiManagerService.getName());
        super.a = "";
        super.b = "";
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.AutoOpenAiManagerService p0, com.yunke.repository.model.GetEnterpriseBodyDetailsModel p1, String p2)
    {
        p0.j(p1, p2);
        return;
    }

    public static final synthetic boolean b()
    {
        return com.yunke.helper.service.AutoOpenAiManagerService.e;
    }

    public static final synthetic boolean c(com.yunke.helper.service.AutoOpenAiManagerService p0)
    {
        return p0.p();
    }

    public static final synthetic boolean d(com.yunke.helper.service.AutoOpenAiManagerService p0, String p1)
    {
        return p0.q(p1);
    }

    public static final synthetic void e(boolean p0)
    {
        com.yunke.helper.service.AutoOpenAiManagerService.e = p0;
        return;
    }

    public static final synthetic void f(com.yunke.helper.service.AutoOpenAiManagerService p0, boolean p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2, String p3)
    {
        p0.v(p1, p2, p3);
        return;
    }

    private final void j(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p5, String p6)
    {
        int v0_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
        int v2_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            int v0_1 = com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v2_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        v2_1.o(p5);
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v2_1));
        int v0_4 = this.a;
        if ((v0_4 != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "true"))) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(this, 0);
            if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v6_8 = com.yunke.util.TaskAutoManager.a;
                if ((!v6_8.k()) && (!v6_8.l())) {
                    if (com.yunke.common.utils.e.u(p5.getWorkStart(), p5.getWorkEnd())) {
                        com.yunke.util.j.a("AutoOpenAiManagerService", "执行托管222");
                        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v6_13 = this.a;
                        if ((v6_13 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_13, "true"))) {
                            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(this, 0);
                        }
                        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.f(p5, this, 1);
                    } else {
                        com.yunke.util.j.a("AutoOpenAiManagerService", "超出执行时间范围");
                        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.q(p5.getWorkStart(), p5.getWorkEnd());
                        return;
                    }
                }
            }
        } else {
            if (!this.q(p6)) {
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(this, 0);
            }
        }
        return;
    }

    private final void k(String p3, int p4, String p5)
    {
        com.yunke.util.j.a("AutoOpenAiManagerService", "--getEnterpriseDetailsSetting");
        com.yunke.common.net.d.witchNewWxz().F0(new com.yunke.repository.model.ChooseEnterpriseBodyNewModel(p3, p4)).enqueue(new com.yunke.helper.service.AutoOpenAiManagerService$getEnterpriseDetailsSetting$1(this, p5));
        return;
    }

    private final void m(com.yunke.repository.model.GetChooseEnterpriseBodyModel p3, String p4)
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.service.AutoOpenAiManagerService$getVip$1(this, p3, p4));
        return;
    }

    private final void n(String p3, boolean p4)
    {
        com.yunke.util.j.a("AutoOpenAiManagerService", "启动");
        com.yunke.common.net.d.witchNewWxz().q2().enqueue(new com.yunke.helper.service.AutoOpenAiManagerService$getWorkDetails$1(p4, this, p3));
        return;
    }

    static synthetic void o(com.yunke.helper.service.AutoOpenAiManagerService p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.n(p1, p2);
        return;
    }

    private final boolean p()
    {
        int v0_0 = this.b;
        if ((v0_0 == 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "closed"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean q(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            return kotlin.jvm.internal.Intrinsics.areEqual("update", p2);
        } else {
            return 0;
        }
    }

    private final void v(boolean p5, com.yunke.repository.model.GetChooseEnterpriseBodyModel p6, String p7)
    {
        if (!com.yunke.helper.service.AutoOpenAiManagerService$Companion.a(com.yunke.helper.service.AutoOpenAiManagerService.c)) {
            com.yunke.util.j.a("AutoOpenAiManagerService", "--startWork");
            String v2 = com.yunke.common.utils.b0.h("key_custody_time", "");
            Object v3_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
            if (p5 == 0) {
                if (!android.text.TextUtils.isEmpty(v2)) {
                    v3_1 = com.yunke.util.GsonUtils.a.a(v2, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                }
            } else {
                v3_1.k("");
            }
            int v5_4 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v3_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(p6);
            v5_4.r(p6.getType());
            v5_4.j(System.currentTimeMillis());
            Class v1_4 = Boolean.TRUE;
            v5_4.p(v1_4);
            v5_4.q(v1_4);
            v5_4.l(String.valueOf(p6.getRobotId()));
            v5_4.m(String.valueOf(p6.getRobotName()));
            v5_4.n(String.valueOf(p6.getRobotType()));
            com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v3_1));
            String v6_5 = this.a;
            if ((v6_5 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_5, "true"))) {
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.l(this);
            }
            if (!this.q(p7)) {
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.l(this);
            }
            int v5_7;
            String v6_10 = v5_4.c();
            int v5_6 = kotlin.text.StringsKt.toIntOrNull(v5_4.e());
            if (v5_6 == 0) {
                v5_7 = 2;
            } else {
                v5_7 = v5_6.intValue();
            }
            this.k(v6_10, v5_7, p7);
            return;
        } else {
            com.yunke.util.j.a("AutoOpenAiManagerService", "服务已停止，忽略startWork");
            return;
        }
    }

    static synthetic void w(com.yunke.helper.service.AutoOpenAiManagerService p0, boolean p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        p0.v(p1, p2, p3);
        return;
    }

    public final void g()
    {
        com.yunke.common.utils.b0.s("key_custody_time", "");
        String v0_4 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(v0_4, 0, 1, 0);
        v0_4.s(this);
        com.yunke.helper.ui.windows.Windows.a.w("msg_deposit_ai");
        this.h();
        String v0_1 = com.yunke.helper.script.Script.a;
        v0_1.x(0);
        v0_1.y(0);
        com.yunke.util.TaskAutoManager.a.v(0);
        com.yunke.util.j.a("AutoOpenAiManagerService", "关闭成功");
        return;
    }

    public final void h()
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.service.AutoOpenAiManagerService$a(0), 3, 0);
        return;
    }

    public final String i()
    {
        return this.b;
    }

    public final String l()
    {
        return this.a;
    }

    protected void onHandleIntent(android.content.Intent p9)
    {
        com.yunke.helper.service.AutoOpenAiManagerService$Companion.b(com.yunke.helper.service.AutoOpenAiManagerService.c);
        this.a = "";
        com.yunke.util.j.c("AutoOpenAiManagerService", "start111---");
        if (p9 != null) {
            String v0_1 = p9.getStringExtra("type");
            this.a = p9.getStringExtra("first");
            this.b = p9.getStringExtra("closedType");
            StringBuilder v2_15 = this.a;
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("start111---msg===");
            v3_5.append(v0_1);
            v3_5.append("--firstStr===");
            v3_5.append(v2_15);
            com.yunke.util.j.c("AutoOpenAiManagerService", v3_5.toString());
            if (!this.p()) {
                if ((android.text.TextUtils.isEmpty(v0_1)) || (!kotlin.jvm.internal.Intrinsics.areEqual("start", v0_1))) {
                    com.yunke.helper.service.AutoOpenAiManagerService.o(this, v0_1, 0, 2, 0);
                } else {
                    String v9_17 = p9.getStringExtra("data");
                    if (v9_17 != null) {
                        String v9_19 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) com.yunke.util.GsonUtils.a.a(v9_17, com.yunke.repository.model.GetChooseEnterpriseBodyModel));
                        if (v9_19 != null) {
                            if ((com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) || (com.yunke.helper.utils.k.d(this))) {
                                this.s((this.p() ^ 1), v9_19, v0_1);
                            } else {
                                com.yunke.util.j.a("AutoOpenAiManagerService", "没有权限");
                            }
                        } else {
                            com.yunke.helper.service.AutoOpenAiManagerService.o(this, v0_1, 0, 2, 0);
                        }
                    }
                }
            } else {
                this.n(v0_1, 1);
            }
        }
        StringBuilder v2_28 = 0;
        while (v2_28 < 10000) {
            if (!com.yunke.helper.service.AutoOpenAiManagerService$Companion.a(com.yunke.helper.service.AutoOpenAiManagerService.c)) {
                Thread.sleep(1000);
                v2_28 += 1000;
            } else {
                com.yunke.util.j.a("AutoOpenAiManagerService", "检测到停止标志，提前结束等待");
                break;
            }
            return;
        }
        StringBuilder v2_29 = (v2_28 / ((long) 1000));
        String v9_27 = new StringBuilder();
        v9_27.append("服务存活");
        v9_27.append(v2_29);
        v9_27.append("秒后结束");
        com.yunke.util.j.a("AutoOpenAiManagerService", v9_27.toString());
        try {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.s(this);
            com.yunke.util.j.a("AutoOpenAiManagerService", "服务结束，已注销BroadcastReceiver");
        } catch (String v9_15) {
            String v9_11 = v9_15.getMessage();
            StringBuilder v2_7 = new StringBuilder();
            v2_7.append("注销BroadcastReceiver异常: ");
            v2_7.append(v9_11);
            com.yunke.util.j.a("AutoOpenAiManagerService", v2_7.toString());
        }
        return;
    }

    public final void r(com.yunke.repository.model.GetChooseEnterpriseBodyModel p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.common.net.d.witchNewWxz().c().enqueue(new com.yunke.helper.service.AutoOpenAiManagerService$openAi$1(this, p3, p4));
        return;
    }

    public final void s(boolean p3, com.yunke.repository.model.GetChooseEnterpriseBodyModel p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        com.yunke.util.j.a("AutoOpenAiManagerService", "--openOrClosed");
        if (p3 == null) {
            com.yunke.common.net.d.witchNewWxz().C0().enqueue(new com.yunke.helper.service.AutoOpenAiManagerService$openOrClosed$1(this));
            return;
        } else {
            if (!com.yunke.login.l0.A().x()) {
                this.r(p4, p5);
                return;
            } else {
                this.m(p4, p5);
                return;
            }
        }
    }

    public final void t(String p1)
    {
        this.b = p1;
        return;
    }

    public final void u(String p1)
    {
        this.a = p1;
        return;
    }
}
