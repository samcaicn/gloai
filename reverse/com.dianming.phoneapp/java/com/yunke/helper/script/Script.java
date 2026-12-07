package com.yunke.helper.script;
public final class Script {
    public static final com.yunke.helper.script.Script a;
    private static java.util.concurrent.ExecutorService b;
    private static String c;
    private static final java.util.Map d;
    private static volatile boolean e;
    private static volatile boolean f;
    private static final java.util.concurrent.atomic.AtomicBoolean g;
    private static final java.util.concurrent.atomic.AtomicBoolean h;
    private static final java.util.concurrent.atomic.AtomicBoolean i;
    private static final java.util.concurrent.ExecutorService j;
    private static int k;
    public static final int l;

    static Script()
    {
        com.yunke.helper.script.Script.a = new com.yunke.helper.script.Script();
        com.yunke.helper.script.Script.c = "脚本执行";
        com.yunke.helper.script.Script.d = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("获取分析内容", Integer.valueOf(189)), kotlin.TuplesKt.to("发送素材库", Integer.valueOf(191)), kotlin.TuplesKt.to("辅助回复", Integer.valueOf(190))}));
        com.yunke.helper.script.Script.g = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.script.Script.h = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.script.Script.i = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.script.Script.j = java.util.concurrent.Executors.newFixedThreadPool(10);
        com.yunke.helper.script.Script.l = 8;
        return;
    }

    private Script()
    {
        return;
    }

    public static synthetic void F(com.yunke.helper.script.Script p0, kotlin.jvm.functions.Function0 p1, String p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function2 p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = com.yunke.helper.script.Script$i.a;
        }
        if ((p5 & 8) != 0) {
            p4 = com.yunke.helper.script.Script$j.a;
        }
        p0.E(p1, p2, p3, p4);
        return;
    }

    private static final Object G(kotlin.jvm.functions.Function0 p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$method");
        if (com.yunke.helper.script.Script.g.get()) {
            throw new InterruptedException("Script was interrupted");
        } else {
            return p1.invoke();
        }
    }

    private final void I(String p3)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.g0(p3, 1);
        v0.D();
        return;
    }

    private static final void L(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$method");
        try {
            p2.invoke();
            return;
        } catch (String v2_2) {
            String v2_3 = v2_2.getMessage();
            String v0_3 = new StringBuilder();
            v0_3.append("Error executing script--");
            v0_3.append(v2_3);
            com.yunke.util.j.c("StateChangedScript", v0_3.toString());
            return;
        }
    }

    private static final void W()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
        return;
    }

    public static synthetic void Y(com.yunke.helper.script.Script p1, boolean p2, String p3, String p4, String p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        if ((p7 & 16) != 0) {
            p6 = 1;
        }
        p1.X(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic Object a(kotlin.jvm.functions.Function0 p0)
    {
        return com.yunke.helper.script.Script.G(p0);
    }

    public static synthetic void a0(com.yunke.helper.script.Script p0, String p1, Object p2, Boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = Boolean.FALSE;
        }
        p0.Z(p1, p2, p3);
        return;
    }

    public static synthetic void b(kotlin.jvm.functions.Function0 p0)
    {
        com.yunke.helper.script.Script.L(p0);
        return;
    }

    public static synthetic void c()
    {
        com.yunke.helper.script.Script.W();
        return;
    }

    public static final synthetic String d()
    {
        return com.yunke.helper.script.Script.c;
    }

    private final void e(String p5, int p6)
    {
        String v0_7 = ((Integer) com.yunke.helper.script.Script.d.get(p5));
        if (v0_7 == null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, "自动打招呼")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "自动验证好友"))) {
                return;
            } else {
                android.app.Application v5_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "mContext");
                String v0_4 = com.yunke.login.l0.C().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getNotNullAPPUser().userId");
                com.yunke.util.FunctionClickStatisticsHelper.l(v5_2, 193, p6, v0_4);
                android.app.Application v5_3 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "mContext");
                String v0_6 = com.yunke.login.l0.C().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "getNotNullAPPUser().userId");
                com.yunke.util.FunctionClickStatisticsHelper.l(v5_3, 174, p6, v0_6);
                return;
            }
        } else {
            android.app.Application v5_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "mContext");
            String v0_8 = v0_7.intValue();
            String v2_1 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getNotNullAPPUser().userId");
            com.yunke.util.FunctionClickStatisticsHelper.l(v5_4, v0_8, p6, v2_1);
            return;
        }
    }

    private final void f(String p9, String p10)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p9, "获取分析内容")) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().e("", -1);
        }
        this.e(p9, 2);
        this.w(p9);
        com.yunke.helper.script.Script.a0(this, p9, Boolean.TRUE, 0, 4, 0);
        com.yunke.helper.script.Script.Y(this, 0, p9, p10, 0, 0, 8, 0);
        com.yunke.helper.script.Script.f = 0;
        return;
    }

    static synthetic void g(com.yunke.helper.script.Script p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "手动中断任务";
        }
        p0.f(p1, p2);
        return;
    }

    public static synthetic void s(com.yunke.helper.script.Script p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "手动中断任务";
        }
        p0.r(p1);
        return;
    }

    public final void A(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.J(p4);
        com.yunke.helper.task.data.z0.h();
        this.E(p3, p4, new com.yunke.helper.script.Script$a(p3), new com.yunke.helper.script.Script$b(p3));
        return;
    }

    public final void B(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.I(p4);
        com.yunke.helper.task.data.z0.h();
        this.E(p3, p4, com.yunke.helper.script.Script$c.a, com.yunke.helper.script.Script$d.a);
        return;
    }

    public final void C(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.I(p4);
        com.yunke.helper.task.data.z0.h();
        this.E(p3, p4, com.yunke.helper.script.Script$e.a, com.yunke.helper.script.Script$f.a);
        return;
    }

    public final void D(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.J(p4);
        com.yunke.helper.task.data.z0.h();
        this.E(p3, p4, com.yunke.helper.script.Script$g.a, com.yunke.helper.script.Script$h.a);
        return;
    }

    public final void E(kotlin.jvm.functions.Function0 p5, String p6, kotlin.jvm.functions.Function2 p7, kotlin.jvm.functions.Function2 p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "resultHandler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "cancelHandler");
        try {
            com.yunke.common.utils.b0.q("key_old_task", -1);
            com.yunke.helper.task.TaskId.autoChangeNumber = 0;
            java.util.concurrent.ExecutorService v1_1 = java.util.concurrent.Executors.newFixedThreadPool(1);
            com.yunke.helper.script.Script.b = v1_1;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            this.S(p6);
            com.yunke.helper.script.Script.g.set(0);
            com.yunke.helper.script.Script.h.set(0);
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.script.Script$k v0_3 = com.yunke.helper.script.Script.c;
            String v2_4 = new StringBuilder();
            v2_4.append("Script run scriptTag=");
            v2_4.append(v0_3);
            v2_4.append(" tag=");
            v2_4.append(p6);
            com.yunke.util.j.a(v0_3, v2_4.toString());
            io.reactivex.rxjava3.core.i0.Z2(new com.yunke.helper.script.d(p5)).o6(io.reactivex.rxjava3.schedulers.b.b(v1_1)).z4(io.reactivex.rxjava3.android.schedulers.b.d()).l6(new com.yunke.helper.script.Script$k(p6, p7), new com.yunke.helper.script.Script$l(p8, p6));
        } catch (Exception) {
        }
        return;
    }

    public final void H(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.E(p3, p4, com.yunke.helper.script.Script$m.a, com.yunke.helper.script.Script$n.a);
        return;
    }

    public final void J(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        com.yunke.helper.ui.windows.Windows v0_1 = com.yunke.helper.ui.windows.Windows.a;
        v0_1.f0(p2);
        v0_1.D();
        return;
    }

    public final void K(kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        com.yunke.helper.script.Script.j.execute(new com.yunke.helper.script.b(p3));
        return;
    }

    public final void M(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.J(p4);
        com.yunke.helper.task.data.z0.h();
        this.E(p3, p4, new com.yunke.helper.script.Script$o(p3), new com.yunke.helper.script.Script$p(p3));
        return;
    }

    public final void N(kotlin.jvm.functions.Function0 p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        this.J(p4);
        com.yunke.helper.task.data.z0.h();
        this.E(p3, p4, com.yunke.helper.script.Script$q.a, com.yunke.helper.script.Script$r.a);
        return;
    }

    public final void O(kotlin.jvm.functions.Function0 p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "cover");
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", p4)) {
            this.I(p3);
        }
        this.E(p2, p3, new com.yunke.helper.script.Script$s(p4), com.yunke.helper.script.Script$t.a);
        return;
    }

    public final void P(int p1)
    {
        com.yunke.helper.script.Script.k = p1;
        return;
    }

    public final void Q()
    {
        com.yunke.helper.script.Script.g.set(1);
        return;
    }

    public final void R(boolean p2)
    {
        com.yunke.helper.script.Script.g.set(p2);
        return;
    }

    public final void S(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        com.yunke.helper.script.Script.c = p2;
        com.yunke.helper.script.Script.e = 1;
        com.yunke.common.utils.b0.s("key_real_execute_time", com.yunke.common.util.DateUtils.a.i());
        try {
            com.yunke.helper.assistreply.AssistOverlayCoordinator.a.s();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (Object v2_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_3));
        }
        this.j();
        return;
    }

    public final void T(boolean p1)
    {
        com.yunke.helper.script.Script.e = p1;
        return;
    }

    public final void U(boolean p1)
    {
        com.yunke.helper.script.Script.f = p1;
        return;
    }

    public final void V(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "tag");
        android.os.Handler v0_35 = new StringBuilder();
        v0_35.append("---showTagResult--");
        v0_35.append(p9);
        com.yunke.util.j.d(v0_35.toString());
        switch (p10.hashCode()) {
            case -1971772773:
                if (p10.equals("获取好友信息")) {
                    if (!android.text.TextUtils.isEmpty(p9)) {
                    } else {
                        com.yunke.helper.script.Script.Y(this, 0, p10, "获取好友信息失败", 0, 0, 24, 0);
                    }
                } else {
                    com.yunke.helper.script.Script.Y(this, android.text.TextUtils.isEmpty(p9), p10, p9, 0, 0, 24, 0);
                }
                break;
            case -1951869502:
                if (p10.equals("获取客户信息")) {
                    if (android.text.TextUtils.isEmpty(p9)) {
                    } else {
                        com.yunke.helper.script.Script.Y(this, 0, p10, p9, 0, 0, 24, 0);
                    }
                } else {
                }
                break;
            case -1914617443:
                if (p10.equals("发布小红书笔记")) {
                    android.text.TextUtils.isEmpty(p9);
                    com.yunke.helper.script.Script.Y(this, android.text.TextUtils.isEmpty(p9), p10, p9, 0, 0, 24, 0);
                } else {
                }
                break;
            case -378392405:
                if (p10.equals("获取客户信息中")) {
                } else {
                }
                break;
            case 645924437:
                if (p10.equals("分享素材")) {
                    if (android.text.TextUtils.isEmpty(p9)) {
                    } else {
                        com.yunke.helper.script.Script.Y(this, 0, p10, p9, 0, 0, 24, 0);
                    }
                } else {
                }
                break;
            case 788441187:
                if (p10.equals("发送红包素材")) {
                    android.os.Handler v0_47 = new StringBuilder();
                    v0_47.append("--发送红包素材结束语--");
                    v0_47.append(p9);
                    com.yunke.util.j.d(v0_47.toString());
                } else {
                }
                break;
            case 902783683:
                if (p10.equals("悬浮窗发消息")) {
                    if (android.text.TextUtils.isEmpty(p9)) {
                    } else {
                        com.yunke.helper.script.Script.Y(this, 0, p10, p9, 0, 0, 24, 0);
                    }
                } else {
                }
                break;
            case 906428746:
                if (p10.equals("发送语音内容")) {
                    if (p9.length() != 0) {
                        com.yunke.helper.script.c v2_11 = new android.content.Intent();
                        v2_11.putExtra("type", "push");
                        v2_11.putExtra("body", p9);
                        v2_11.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.WxgVoiceTaskService);
                        com.yunke.helper.UiApp.mContext.startService(v2_11);
                    } else {
                        com.yunke.util.j.d("---返回数据有问题");
                        com.yunke.helper.script.Script.f = 0;
                        return;
                    }
                } else {
                }
            case 1090142064:
                if (p10.equals("悬浮窗获取好友信息")) {
                } else {
                }
                break;
            case 1115599027:
                if (p10.equals("辅助回复")) {
                    if (android.text.TextUtils.isEmpty(p9)) {
                        this.e(p10, 1);
                    } else {
                        com.yunke.helper.script.Script.Y(this, kotlin.jvm.internal.Intrinsics.areEqual(p9, "没有用户的最新消息"), p10, p9, 0, 0, 24, 0);
                    }
                    new android.os.Handler().postDelayed(new com.yunke.helper.script.c(), 1000);
                } else {
                }
                break;
            default:
        }
        if (p9.length() > 0) {
            android.app.Application v1_5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "mContext");
            com.yunke.helper.utils.CrashLogUploadSyncManager.a.g(v1_5, 2);
        }
        return;
    }

    public final void X(boolean p4, String p5, String p6, String p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "successMessage");
        String v1_2 = new StringBuilder();
        v1_2.append("result-");
        v1_2.append(p4);
        v1_2.append("-tag-");
        v1_2.append(p5);
        v1_2.append("-message:");
        v1_2.append(p6);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if (!com.yunke.util.TaskAutoManager.a.k()) {
            if (!com.yunke.helper.task.TaskId.get().isDBTLive) {
                com.yunke.util.j.d("----启动任务结束弹窗----");
                if (p8 != 0) {
                    int v8_1;
                    if (p4 == null) {
                        v8_1 = 3;
                    } else {
                        v8_1 = 1;
                    }
                    this.e(p5, v8_1);
                }
                if (p4 == null) {
                    com.yunke.helper.ui.windows.Windows.a.a0(p6);
                    return;
                } else {
                    com.yunke.helper.ui.windows.Windows.a.S(p5, p7);
                    return;
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.a.t(), "当前导播台任务进行中--不去获取内容---");
                return;
            }
        } else {
            return;
        }
    }

    public final void Z(String p17, Object p18, Boolean p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "tag");
        int v10_8;
        int v13_3;
        if (!(p18 instanceof Boolean)) {
            if ((p18 instanceof String)) {
                int v13_1 = new StringBuilder();
                v13_1.append("Script run 任务结束 String===");
                v13_1.append(p18);
                com.yunke.util.j.a(com.yunke.helper.script.Script.c, v13_1.toString());
                if ((com.yunke.util.TaskAutoManager.a.k()) && (kotlin.jvm.internal.Intrinsics.areEqual(p18, "返回微信首页失败"))) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.c, "托管，返回微信首页失败");
                    v10_8 = 1;
                    v13_3 = 1;
                    StringBuilder v15_1 = new StringBuilder();
                    v15_1.append("Script run 任务结束");
                    v15_1.append(p18);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.c, v15_1.toString());
                    com.hjq.window.n.m("task_execute_log");
                    com.hjq.window.n.J("task_execute_log");
                    com.hjq.window.n.m("task_execute_suspend");
                    com.hjq.window.n.J("task_execute_suspend");
                    com.hjq.window.n.m("script_task_cancel");
                    com.hjq.window.n.J("script_task_cancel");
                    com.hjq.window.n.m("fl_last_message");
                    com.hjq.window.n.J("fl_last_message");
                    com.hjq.window.n.m("fl_script_bottom_cancel");
                    com.hjq.window.n.J("fl_script_bottom_cancel");
                    boolean v0_21 = com.yunke.helper.script.Script.b;
                    if (v0_21) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_21);
                        v0_21.shutdownNow();
                        boolean v0_22 = com.yunke.helper.script.Script.b;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_22);
                        v0_22.awaitTermination(100, java.util.concurrent.TimeUnit.MILLISECONDS);
                    }
                    com.yunke.helper.script.CoroutineScriptExecutor.a.c();
                    boolean v0_24 = com.yunke.helper.script.Script.c;
                    com.yunke.util.j.a(v0_24, "Script run 任务强制结束");
                    com.yunke.helper.script.TokerProtectListManager.a.g();
                    com.yunke.helper.script.Script.c = "";
                    com.yunke.helper.script.Script.e = 0;
                    com.yunke.helper.task.TaskId.get().mCurrentId = -1;
                    String v5_20 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_20, "mContext");
                    com.yunke.helper.mqtt.AggregateChatManager.d.b(v5_20).i(0);
                    android.app.Application v4_15 = com.yunke.util.TaskAutoManager.a;
                    String v5_21 = v4_15.k();
                    String v6_3 = new StringBuilder();
                    v6_3.append("---TaskAutoManager.isAutoTaskRunning()--");
                    v6_3.append(v5_21);
                    v6_3.append("---");
                    com.yunke.util.j.c("Script", v6_3.toString());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "检测账号信息")) {
                    } else {
                        String v5_4 = com.yunke.helper.task.TaskId.get().mTaskKey;
                        if (v5_4 == null) {
                        } else {
                            if (v5_4.length() != 0) {
                                com.yunke.helper.script.Script v7_2 = new StringBuilder();
                                v7_2.append("----清空弹窗缓存，调接口获取最新任务----");
                                v7_2.append(com.yunke.helper.task.TaskId.get().mTaskKey);
                                com.yunke.util.j.d(v7_2.toString());
                                String v5_10 = com.yunke.helper.task.TaskId.get().mTaskKey;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "get().mTaskKey");
                                this.i(v5_10);
                            } else {
                            }
                        }
                    }
                    if (!com.yunke.helper.task.TaskId.get().isDBTLive) {
                        if ((!v4_15.k()) || ((p19 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(p19, Boolean.FALSE)))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "检测账号信息")) {
                                if ((v10_8 != 0) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey)) && (com.yunke.helper.UiApp.mContext != null))) {
                                    String v1_8 = com.yunke.login.l0.C().userId;
                                    if (v1_8 != null) {
                                        android.app.Application v4_3 = new StringBuilder();
                                        v4_3.append("----手动任务，完成删除数据库1----");
                                        v4_3.append(com.yunke.helper.task.TaskId.get().mTaskKey);
                                        com.yunke.util.j.d(v4_3.toString());
                                        android.app.Application v4_4 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "mContext");
                                        com.yunke.repository.db.dao.PendingTasksDao v2_5 = com.yunke.repository.db.AppDB.Companion.get(v4_4).getPendingTasksDao();
                                        String v3_1 = com.yunke.helper.task.TaskId.get().mTaskKey;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "get().mTaskKey");
                                        v2_5.pendingTasksDeleteTask(v1_8, v3_1);
                                    }
                                }
                                if ((!com.yunke.helper.script.Script.g.get()) && ((kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "小红书评论互动")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "微信视频号互动")) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "抖音评论互动"))))) {
                                    com.yunke.helper.service.VideoSendServiceUtil.b(com.yunke.helper.service.VideoSendServiceUtil.a, 0, 1, 0);
                                }
                            }
                        } else {
                            com.yunke.util.j.c("Script", "---任务执行完毕----当前是自动执行任务，去查看是否有任务待执行--");
                            com.yunke.repository.db.dao.PendingTasksDao v2_8 = new StringBuilder();
                            v2_8.append("--,TaskId.get().mTaskKey");
                            v2_8.append(com.yunke.helper.task.TaskId.get().mTaskKey);
                            v2_8.append("----type--");
                            v2_8.append(v10_8);
                            com.yunke.util.j.c("Script", v2_8.toString());
                            com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
                            com.yunke.repository.db.dao.PendingTasksDao v2_11 = new android.content.Intent();
                            if (!com.yunke.helper.script.Script.g.get()) {
                                if ((v10_8 == 0) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey))) {
                                    if (v10_8 != 0) {
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "唤醒发消息")) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey))) {
                                            com.yunke.util.j.c("Script", "---任务执行完毕----当前是AI任务，还接着去执行AI任务--");
                                            v2_11.putExtra("type", "startTask");
                                        } else {
                                            v2_11.putExtra("type", "startTask");
                                        }
                                    } else {
                                        v2_11.putExtra("type", "error");
                                        v2_11.putExtra("taskKey", com.yunke.helper.task.TaskId.get().mTaskKey);
                                    }
                                } else {
                                    v2_11.putExtra("type", "remove");
                                    v2_11.putExtra("taskKey", com.yunke.helper.task.TaskId.get().mTaskKey);
                                    v2_11.putExtra("saveImg", v13_3);
                                }
                            } else {
                                v2_11.putExtra("type", "cancel");
                            }
                            v2_11.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                            com.yunke.helper.UiApp.mContext.startService(v2_11);
                        }
                        com.yunke.helper.task.TaskId.get().mTaskKey = 0;
                        return;
                    } else {
                        com.yunke.helper.task.TaskId.get().mTaskKey = 0;
                        return;
                    }
                    com.yunke.repository.db.dao.PendingTasksDao v2_12 = boolean v0_1.getMessage();
                    String v3_10 = new StringBuilder();
                    v3_10.append("Script run error=");
                    v3_10.append(v2_12);
                    com.yunke.util.j.b(com.yunke.helper.script.Script.c, v3_10.toString(), v0_1);
                    return;
                }
            }
            v13_3 = 0;
            v10_8 = 1;
        } else {
            v10_8 = ((Boolean) p18).booleanValue();
            v13_3 = 0;
        }
        v2_12 = v0_1.getMessage();
        v3_10 = new StringBuilder();
        v3_10.append("Script run error=");
        v3_10.append(v2_12);
        com.yunke.util.j.b(com.yunke.helper.script.Script.c, v3_10.toString(), v0_1);
        return;
    }

    public final void b0()
    {
        try {
            Exception v0_0 = com.yunke.helper.ui.windows.Windows.a;
            v0_0.w("msg_success");
            v0_0.w("task_execute_suspend");
            v0_0.w("script_task_cancel");
            com.yunke.util.j.a(com.yunke.helper.script.Script.c, "Script run 任务中断弹窗关闭");
            return;
        } catch (Exception v0_1) {
            String v2_1 = new StringBuilder();
            v2_1.append("Script run error=");
            v2_1.append(v0_1);
            com.yunke.util.j.b(com.yunke.helper.script.Script.c, v2_1.toString(), v0_1);
            return;
        }
    }

    public final boolean h()
    {
        return com.yunke.helper.script.Script.g.get();
    }

    public final void i(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskKey");
        com.yunke.util.j.d("--clearWindowTaskJson--");
        android.content.Context v1_3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "mContext");
        Class v2_0 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getNotNullAPPUser().userId");
        com.yunke.helper.autoTask.TaskWindowsManager.a.m(v1_3, v2_0, p5);
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
        com.yunke.util.j.d("--clearWindowTaskJson--222");
        return;
    }

    public final void j()
    {
        com.yunke.util.j.d("--closeOldScriptWindows--");
        try {
            com.yunke.helper.ui.FloatWindowUtil.Q().W("fl_toast");
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_toast");
            return;
        } catch (String v0_1) {
            String v0_2 = v0_1.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("--closeOldScriptWindows--");
            v2_1.append(v0_2);
            com.yunke.util.j.d(v2_1.toString());
            return;
        }
    }

    public final boolean k(String p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tag");
        if (!com.yunke.helper.task.TaskId.get().isDBTLive) {
            try {
                com.yunke.util.j.a(com.yunke.helper.script.Script.c, "Script run 重试任务1");
            } catch (int v5_6) {
                String v1_1 = v5_6.getMessage();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("Script run error=");
                v2_1.append(v1_1);
                com.yunke.util.j.b(com.yunke.helper.script.Script.c, v2_1.toString(), v5_6);
                return 1;
            }
            if ((com.yunke.helper.script.Script.k >= 2) || ((com.yunke.util.TaskAutoManager.a.k()) || ((p6 != null) || (com.yunke.helper.script.Script.g.get())))) {
                return 1;
            } else {
                com.yunke.helper.script.Script.k = (com.yunke.helper.script.Script.k + 1);
                Thread.sleep(500);
                com.yunke.util.j.a(com.yunke.helper.script.Script.c, "Script run 重试任务2");
                return 0;
            }
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.a.t(), "当前导播台任务进行中--不去获取内容---");
            return 1;
        }
    }

    public final int l()
    {
        return com.yunke.helper.script.Script.k;
    }

    public final java.util.Map m()
    {
        return com.yunke.helper.script.Script.d;
    }

    public final String n()
    {
        return com.yunke.helper.script.Script.c;
    }

    public final boolean o()
    {
        return com.yunke.helper.script.Script.e;
    }

    public final boolean p()
    {
        return com.yunke.helper.script.Script.f;
    }

    public final void q()
    {
        com.yunke.helper.script.Script.g.set(1);
        com.yunke.helper.script.Script.f = 0;
        return;
    }

    public final void r(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        com.yunke.helper.script.Script.g.set(1);
        com.yunke.util.j.a(com.yunke.helper.script.Script.c, "Script run 被中断");
        com.yunke.util.j.a("AutoTaskQueueService", "Script run 被中断");
        this.f(com.yunke.helper.script.Script.c, p3);
        return;
    }

    public final java.util.concurrent.atomic.AtomicBoolean t()
    {
        return com.yunke.helper.script.Script.h;
    }

    public final java.util.concurrent.atomic.AtomicBoolean u()
    {
        return com.yunke.helper.script.Script.g;
    }

    public final boolean v()
    {
        if ((!com.yunke.helper.script.Script.e) || (this.h())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void w(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p4, "发送红包素材")) {
                retrofit2.Call v4_3 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                v4_3.u(v4_3.e(), "手动中断任务");
                v4_3.m();
            }
        } else {
            switch (p4.hashCode()) {
                case -1699377109:
                    if (p4.equals("打标签备注")) {
                    }
                    break;
                case -627069341:
                    if (p4.equals("微信新建群聊")) {
                    }
                    break;
                case -541520165:
                    if (p4.equals("微信群信息变更")) {
                    }
                    break;
                case -405498274:
                    if (p4.equals("微信群成员管理")) {
                    }
                    break;
                case -214067254:
                    if (p4.equals("唤醒发消息")) {
                    }
                    break;
                case 32543252:
                    if (p4.equals("群设置")) {
                    }
                    break;
                case 287718322:
                    if (p4.equals("文章分享到群组")) {
                    }
                    break;
                case 428340093:
                    if (p4.equals("发送企微群组")) {
                    }
                    break;
                case 745813230:
                    if (p4.equals("群信息变更")) {
                    }
                    break;
                case 799930864:
                    if (p4.equals("新建群聊")) {
                    }
                    break;
                case 881835121:
                    if (p4.equals("群成员管理")) {
                    }
                    break;
                case 1733327794:
                    if (p4.equals("企微发送好友消息")) {
                    }
                    break;
                case 1787626305:
                    if (p4.equals("微信群设置")) {
                    }
                    break;
                default:
            }
            int v1_2 = new StringBuilder();
            v1_2.append("---当前是任务中断，去上传中断--");
            v1_2.append(com.yunke.helper.task.TaskId.get().mTaskKey);
            com.yunke.util.j.c(p4, v1_2.toString());
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(com.yunke.helper.task.TaskId.get().mTaskKey).doStatus(-1)).enqueue(new com.yunke.helper.script.Script$pushTaskCancel$1());
            return;
        }
        return;
    }

    public final void x(boolean p2)
    {
        com.yunke.helper.script.Script.h.set(p2);
        return;
    }

    public final void y(boolean p2)
    {
        com.yunke.helper.script.Script.g.set(p2);
        return;
    }

    public final void z()
    {
        int v0_0 = com.yunke.helper.script.Script.b;
        if (v0_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            v0_0.shutdownNow();
            int v0_2 = com.yunke.helper.script.Script.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            v0_2.awaitTermination(100, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
        com.yunke.helper.script.Script.c = "";
        com.yunke.helper.script.Script.e = 0;
        return;
    }
}
