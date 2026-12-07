package com.yunke.helper.ui.windows;
public final class Windows {
    public static final com.yunke.helper.ui.windows.Windows a;
    private static final String b;
    public static final int c;

    static Windows()
    {
        com.yunke.helper.ui.windows.Windows.a = new com.yunke.helper.ui.windows.Windows();
        com.yunke.helper.ui.windows.Windows.b = com.yunke.helper.ui.windows.Windows.getSimpleName();
        return;
    }

    private Windows()
    {
        return;
    }

    private final void A(String p3)
    {
        retrofit2.Call v0_1 = new com.yunke.common.net.request.TaskNewBody();
        com.yunke.helper.ui.windows.Windows$syncDepositTasksFromServer$1 v1_6 = Integer.valueOf(1);
        com.yunke.common.net.d.with().b0(v0_1.isPageAble(v1_6).pageNum(v1_6).pageSize(Integer.valueOf(30)).doStatus("3")).enqueue(new com.yunke.helper.ui.windows.Windows$syncDepositTasksFromServer$1(p3));
        return;
    }

    private static final void C(com.hjq.window.n p1, android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "easyWindow");
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.b, "----d点击了中断按钮 windowCancelBottomWindow----");
        com.yunke.util.LogUtils.a.c("----d点击了中断按钮----");
        p1.j();
        com.yunke.helper.script.Script.s(com.yunke.helper.script.Script.a, 0, 1, 0);
        return;
    }

    private static final void E(com.hjq.window.n p1, android.widget.ImageView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "easyWindow");
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.b, "----d点击了中断按钮 windowCancelWindow----");
        com.yunke.util.LogUtils.a.c("----d点击了中断按钮----");
        p1.j();
        com.yunke.helper.script.Script.s(com.yunke.helper.script.Script.a, 0, 1, 0);
        return;
    }

    private static final void G(com.hjq.window.n p2, android.widget.ImageView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "easyWindow");
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.b, "----d点击了中断按钮 windowCancelWindowForTaskId----");
        com.yunke.util.LogUtils.a.c("----点击了中断按钮-TaskId版----");
        p2.j();
        try {
            com.hjq.window.n.m("task_execute_log");
            com.hjq.window.n.J("task_execute_log");
        } catch (com.yunke.helper.ui.FloatWindowUtil v2_1) {
            com.yunke.helper.ui.FloatWindowUtil v2_2 = v2_1.getMessage();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("关闭task_execute_log失败: ");
            v0_2.append(v2_2);
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, v0_2.toString());
        }
        com.yunke.helper.ui.FloatWindowUtil.Q().l0();
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    private static final void J(com.hjq.window.n p3, android.widget.TextView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "easyWindow");
        com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "手动点击悬浮窗取消托管按钮");
        p3.j();
        String v3_5 = com.yunke.helper.script.Script.a;
        v3_5.y(0);
        long v0_2 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a;
        if (v0_2.e(0) > 0) {
            v3_5.x(1);
            v3_5.u().set(1);
            android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.j(v1_2);
            String v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            v0_2.n(v3_3, 0);
            com.yunke.common.utils.b0.r("key_play_last_time", System.currentTimeMillis());
        }
        return;
    }

    private static final void L(com.hjq.window.n p3, android.widget.TextView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "easyWindow");
        com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "手动点击悬浮窗取消托管按钮");
        p3.j();
        String v3_5 = com.yunke.helper.script.Script.a;
        v3_5.y(0);
        long v0_2 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a;
        if (v0_2.e(0) > 0) {
            v3_5.x(1);
            v3_5.u().set(1);
            android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.j(v1_2);
            String v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            v0_2.n(v3_3, 0);
            com.yunke.common.utils.b0.r("key_play_last_time", System.currentTimeMillis());
        }
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.windows.Windows p1, java.util.List p2, String p3, kotlin.jvm.functions.Function0 p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.O(p2, p3, p4);
        return;
    }

    private static final void Q(kotlin.jvm.functions.Function0 p1, java.util.List p2, com.hjq.window.n p3, androidx.constraintlayout.widget.ConstraintLayout p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "easyWindow");
        p3.j();
        if (p1 == null) {
            android.content.Intent v1_2 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity);
            v1_2.putExtra("data", com.blankj.utilcode.util.k0.v(p2));
            v1_2.putExtra("platform", com.yunke.helper.ui.windows.Windows.a.y(p2));
            p3.e1(v1_2);
            return;
        } else {
            p1.invoke();
            return;
        }
    }

    private static final boolean R(android.view.GestureDetector p0, com.hjq.window.n p1, android.view.View p2, android.view.MotionEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$gestureDetector");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "event");
        int v0_1 = p0.onTouchEvent(p3);
        if (p3.getAction() == 0) {
            v0_1 = 0;
        }
        return v0_1;
    }

    public static synthetic void T(com.yunke.helper.ui.windows.Windows p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        p0.S(p1, p2);
        return;
    }

    private static final void U(com.hjq.window.n p0, android.widget.TextView p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "easyWindow");
        p0.j();
        return;
    }

    private static final void V(com.hjq.window.n p2, android.widget.TextView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "easyWindow");
        p2.j();
        android.content.Intent v3_2 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.mine.ProblemFeedbackActivity);
        v3_2.putExtra("setting", 1);
        p2.e1(v3_2);
        return;
    }

    private static final void X(com.hjq.window.n p0, android.widget.TextView p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "easyWindow");
        p0.j();
        return;
    }

    private static final void Y(com.hjq.window.n p0, android.widget.TextView p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "easyWindow");
        p0.j();
        return;
    }

    private static final void Z(com.hjq.window.n p2, android.widget.TextView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "easyWindow");
        p2.j();
        android.content.Intent v3_2 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.mine.ProblemFeedbackActivity);
        v3_2.putExtra("setting", 1);
        p2.e1(v3_2);
        return;
    }

    public static synthetic void a(Boolean p0, String p1, com.hjq.window.n p2, android.widget.ImageView p3)
    {
        com.yunke.helper.ui.windows.Windows.o0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.V(p0, p1);
        return;
    }

    private static final void b0(com.hjq.window.n p0, android.widget.TextView p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "easyWindow");
        p0.j();
        return;
    }

    public static synthetic void c(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.L(p0, p1);
        return;
    }

    private static final void c0(com.hjq.window.n p2, android.widget.TextView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "easyWindow");
        p2.j();
        android.content.Intent v3_2 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.mine.ProblemFeedbackActivity);
        v3_2.putExtra("setting", 1);
        p2.e1(v3_2);
        return;
    }

    public static synthetic void d(com.hjq.window.n p0)
    {
        com.yunke.helper.ui.windows.Windows.x(p0);
        return;
    }

    public static synthetic boolean e(android.view.GestureDetector p0, com.hjq.window.n p1, android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.helper.ui.windows.Windows.R(p0, p1, p2, p3);
    }

    public static synthetic void f(com.hjq.window.n p0, android.widget.ImageView p1)
    {
        com.yunke.helper.ui.windows.Windows.G(p0, p1);
        return;
    }

    public static synthetic void g(com.hjq.window.n p0, android.widget.ImageView p1)
    {
        com.yunke.helper.ui.windows.Windows.E(p0, p1);
        return;
    }

    public static synthetic void h(kotlin.jvm.functions.Function0 p0, java.util.List p1, com.hjq.window.n p2, androidx.constraintlayout.widget.ConstraintLayout p3)
    {
        com.yunke.helper.ui.windows.Windows.Q(p0, p1, p2, p3);
        return;
    }

    public static synthetic void i(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.Y(p0, p1);
        return;
    }

    public static synthetic void j(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.J(p0, p1);
        return;
    }

    public static synthetic void k(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.Z(p0, p1);
        return;
    }

    public static synthetic void l(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.X(p0, p1);
        return;
    }

    private static final void l0(com.hjq.window.n p0, android.widget.TextView p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "easyWindow");
        p0.j();
        return;
    }

    public static synthetic void m(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.C(p0, p1);
        return;
    }

    public static synthetic void n(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.c0(p0, p1);
        return;
    }

    public static synthetic void n0(com.yunke.helper.ui.windows.Windows p0, String p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.FALSE;
        }
        p0.m0(p1, p2);
        return;
    }

    public static synthetic void o(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.U(p0, p1);
        return;
    }

    private static final void o0(Boolean p2, String p3, com.hjq.window.n p4, android.widget.ImageView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "easyWindow");
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.addFlags(268435456);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, Boolean.FALSE)) {
            v0_1.putExtra("task_key", p3);
            v0_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity);
        } else {
            v0_1.putExtra("id", p3);
            v0_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity);
        }
        com.yunke.helper.UiApp.mContext.startActivity(v0_1);
        p4.j();
        return;
    }

    public static synthetic void p(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.l0(p0, p1);
        return;
    }

    public static synthetic void q(com.hjq.window.n p0, android.widget.TextView p1)
    {
        com.yunke.helper.ui.windows.Windows.b0(p0, p1);
        return;
    }

    public static final synthetic void r(com.yunke.helper.ui.windows.Windows p0, String p1)
    {
        p0.A(p1);
        return;
    }

    private final String s()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.z0.c())) {
            return "";
        } else {
            String v0_3 = com.yunke.helper.task.data.z0.c();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getTaskErrorMsg()");
            return v0_3;
        }
    }

    private final String u(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.z0.e())) {
                if (android.text.TextUtils.isEmpty(p2)) {
                    p2 = com.yunke.helper.task.data.z0.b();
                }
                String v2_1 = com.yunke.helper.task.TaskId.getEndWindowShowMessage(p2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getEndWindowShowMessage(name)");
                return v2_1;
            } else {
                String v2_2 = com.yunke.helper.task.data.z0.e();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getTaskSuccessMsg()");
                return v2_2;
            }
        } else {
            return "";
        }
    }

    private final String v()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.z0.f())) {
            return "任务完成";
        } else {
            String v0_3 = com.yunke.helper.task.data.z0.f();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getTitleName()");
            return v0_3;
        }
    }

    private static final void x(com.hjq.window.n p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$it");
        p1.G();
        return;
    }

    private final int y(java.util.List p3)
    {
        int v3_9;
        int v3_4 = ((com.yunke.repository.db.table.MsgKeywordModel) kotlin.collections.CollectionsKt.firstOrNull(p3));
        if (v3_4 == 0) {
            v3_9 = 0;
        } else {
            v3_9 = v3_4.getPackageName();
        }
        if (v3_9 != 0) {
            switch (v3_9.hashCode()) {
                case -1031558479:
                    if (v3_9.equals("com.xingin.xhs")) {
                        return 2;
                    }
                case -973170826:
                    v3_9.equals("com.tencent.mm");
                    return 0;
                case -30315083:
                    if (v3_9.equals("com.tencent.wework")) {
                        return 3;
                    }
                case 313184810:
                    if (v3_9.equals("com.ss.android.ugc.aweme")) {
                        return 1;
                    }
                default:
            }
        }
        return 0;
    }

    public final void B()
    {
        com.hjq.window.n v0_1;
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_1 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_1 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_3 = com.hjq.window.n.h1(v0_1);
        v0_3.V(2131560550);
        v0_3.d0(81);
        v0_3.D0("fl_script_bottom_cancel");
        v0_3.Z();
        v0_3.n0(2131365102, new com.yunke.helper.ui.windows.e());
        v0_3.w0(new com.yunke.helper.ui.windows.Windows$windowCancelBottomWindow$1$2());
        v0_3.a1();
        return;
    }

    public final void D()
    {
        com.hjq.window.n v0_1;
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_1 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_1 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_3 = com.hjq.window.n.h1(v0_1);
        v0_3.V(2131560555);
        v0_3.d0(5);
        v0_3.D0("script_task_cancel");
        v0_3.Z();
        v0_3.n0(2131363787, new com.yunke.helper.ui.windows.m());
        v0_3.w0(new com.yunke.helper.ui.windows.Windows$windowCancelWindow$1$2());
        v0_3.a1();
        return;
    }

    public final void F()
    {
        com.hjq.window.n v1_2;
        com.hjq.window.n.m("script_task_cancel");
        com.hjq.window.n.J("script_task_cancel");
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v1_2 = com.yunke.helper.UiApp.mContext;
        } else {
            v1_2 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v1_0 = com.hjq.window.n.h1(v1_2);
        v1_0.V(2131560555);
        v1_0.d0(5);
        v1_0.D0("script_task_cancel");
        v1_0.Z();
        v1_0.n0(2131363787, new com.yunke.helper.ui.windows.p());
        v1_0.w0(new com.yunke.helper.ui.windows.Windows$windowCancelWindowForTaskId$1$2());
        v1_0.a1();
        return;
    }

    public final void H()
    {
        this.I();
        return;
    }

    public final void I()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        if ((!v0_0.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            String v1_16 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a;
            if ((!v1_16.x()) || (v1_16.z(0))) {
                String v4_0 = 0;
                if (com.yunke.helper.autoTask.AiGetAppSettingUtil.A(v1_16, 0, 1, 0)) {
                    v0_0.y(1);
                    v0_0.x(0);
                    String v0_2 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.c();
                    if (v0_2 != null) {
                        String v0_3 = v0_2.f();
                        if (v0_3 != null) {
                            String v0_5;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3.getWorkEnd(), "00:00")) {
                                String v1_4 = v0_3.getWorkStart();
                                String v0_4 = v0_3.getWorkEnd();
                                String v4_2 = new StringBuilder();
                                v4_2.append("工作时间");
                                v4_2.append(v1_4);
                                v4_2.append("-");
                                v4_2.append(v0_4);
                                v0_5 = v4_2.toString();
                            } else {
                                String v1_7 = v0_3.getWorkStart();
                                String v0_6 = v0_3.getWorkEnd();
                                String v4_4 = new StringBuilder();
                                v4_4.append("工作时间");
                                v4_4.append(v1_7);
                                v4_4.append("-次日");
                                v4_4.append(v0_6);
                                v0_5 = v4_4.toString();
                            }
                            v4_0 = v0_5;
                        }
                    }
                    String v0_8 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
                    v0_8.V(2131560527);
                    v0_8.D0("msg_deposit_ai");
                    v0_8.d0(48);
                    v0_8.m0(1);
                    v0_8.Q(1060320051);
                    v0_8.n0(2131365951, new com.yunke.helper.ui.windows.d());
                    v0_8.w0(new com.yunke.helper.ui.windows.Windows$windowDepositAiNew$1$2(v4_0, v0_8));
                    v0_8.a1();
                    return;
                } else {
                    com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "当前任务进行中--快速收发---");
                    return;
                }
            } else {
                this.K();
                return;
            }
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "当前任务进行中--不显示---");
            return;
        }
    }

    public final void K()
    {
        com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "当前任务进行中--快速收发---windows");
        com.hjq.window.n v0_2 = com.yunke.helper.script.Script.a;
        v0_2.y(1);
        v0_2.x(0);
        com.hjq.window.n v0_1 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
        v0_1.V(2131560526);
        v0_1.D0("msg_deposit_ai");
        v0_1.d0(48);
        v0_1.m0(1);
        v0_1.Q(1060320051);
        v0_1.n0(2131365951, new com.yunke.helper.ui.windows.o());
        v0_1.w0(new com.yunke.helper.ui.windows.Windows$windowDepositAiQS$1$2());
        v0_1.a1();
        return;
    }

    public final void M()
    {
        com.hjq.window.n v0_1;
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_1 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_1 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_3 = com.hjq.window.n.h1(v0_1);
        v0_3.V(2131560536);
        v0_3.D0("fl_gpt_chatting_grt_content");
        v0_3.m0(1);
        v0_3.c0();
        v0_3.w0(new com.yunke.helper.ui.windows.Windows$windowGptChattingGetContent$1$1(v0_3));
        v0_3.a1();
        return;
    }

    public final void N()
    {
        com.hjq.window.n v0_1;
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_1 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_1 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_3 = com.hjq.window.n.h1(v0_1);
        v0_3.V(2131560539);
        v0_3.D0("fl_last_message");
        v0_3.m0(1);
        v0_3.c0();
        v0_3.N(0);
        v0_3.w0(new com.yunke.helper.ui.windows.Windows$windowLastMessageWindow$1$1());
        v0_3.a1();
        return;
    }

    public final void O(java.util.List p11, String p12, kotlin.jvm.functions.Function0 p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "list");
        if ((!com.yunke.helper.script.Script.a.o()) && (!com.yunke.util.TaskAutoManager.a.k())) {
            int v3_3;
            com.yunke.helper.ui.windows.Windows$windowMsgKeywords$1$4 v11_1 = kotlin.collections.CollectionsKt.joinToString$default(p11, ",", 0, 0, 0, 0, com.yunke.helper.ui.windows.Windows$windowMsgKeywords$keyword$1.a, 30, 0);
            com.hjq.window.n v2_2 = new StringBuilder();
            v2_2.append("发现关键词“");
            v2_2.append(v11_1);
            v2_2.append("”");
            int v0_3 = new android.text.SpannableString(v2_2.toString());
            if (p12 != null) {
                v3_3 = p12;
            } else {
                v3_3 = "旧默认";
            }
            int v4_1;
            if (p13 == 0) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("Windows windowMsgKeywords ");
            v5_2.append(v0_3);
            v5_2.append(" keyword=");
            v5_2.append(v11_1);
            v5_2.append(" desc=");
            v5_2.append(v3_3);
            v5_2.append(" click=");
            v5_2.append(v4_1);
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, v5_2.toString());
            v0_3.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#1D7BFF")), 5, v0_3.length(), 17);
            com.yunke.helper.ui.windows.Windows$windowMsgKeywords$1$4 v11_8 = new android.view.GestureDetector(com.yunke.helper.UiApp.mContext, new com.yunke.helper.ui.windows.Windows$windowMsgKeywords$gestureDetector$1());
            com.hjq.window.n v2_10 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
            v2_10.V(2131560544);
            v2_10.D0("msg_keyword");
            v2_10.d0(48);
            v2_10.G0(2131365581, v0_3);
            if (p12 != null) {
                v2_10.H0(2131365582, p12);
            }
            v2_10.n0(2131362503, new com.yunke.helper.ui.windows.b(p13, p11));
            v2_10.t0(2131362503, new com.yunke.helper.ui.windows.c(v11_8));
            v2_10.w0(new com.yunke.helper.ui.windows.Windows$windowMsgKeywords$1$4());
            v2_10.a1();
            return;
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "当前任务进行中--不去获取内容---");
            return;
        }
    }

    public final void S(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        if (!com.yunke.helper.script.Script.a.o()) {
            if (p4.length() == 0) {
                p4 = com.yunke.helper.ui.windows.Windows.a.u(p3);
            }
            int v0_2 = new StringBuilder();
            v0_2.append("---Windows--msg---");
            v0_2.append(p4);
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, v0_2.toString());
            com.hjq.window.n v3_3 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
            v3_3.V(2131560560);
            v3_3.d0(17);
            v3_3.D0("msg_success");
            v3_3.H0(2131365980, p4);
            v3_3.H0(2131365981, com.yunke.helper.ui.windows.Windows.a.v());
            v3_3.Q(1060320051);
            v3_3.n0(2131365951, new com.yunke.helper.ui.windows.k());
            v3_3.n0(2131365326, new com.yunke.helper.ui.windows.l());
            v3_3.w0(new com.yunke.helper.ui.windows.Windows$windowSuccess$1$3());
            v3_3.a1();
            return;
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "当前任务进行中--不去获取内容---");
            return;
        }
    }

    public final void W(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "number");
        com.hjq.window.n v0_2 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
        v0_2.V(2131560554);
        v0_2.D0("task_execute_suspend");
        v0_2.d0(17);
        v0_2.Q(1058642330);
        v0_2.n0(2131365950, new com.yunke.helper.ui.windows.f());
        v0_2.n0(2131366088, new com.yunke.helper.ui.windows.g());
        v0_2.n0(2131365326, new com.yunke.helper.ui.windows.h());
        v0_2.w0(new com.yunke.helper.ui.windows.Windows$windowSuperiorLimitWindow$1$4(p4));
        v0_2.a1();
        return;
    }

    public final void a0(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        String v0_1 = this.s();
        com.hjq.window.n v1_1 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
        v1_1.V(2131560561);
        v1_1.D0("task_execute_suspend");
        v1_1.d0(17);
        v1_1.Q(1058642330);
        v1_1.n0(2131365951, new com.yunke.helper.ui.windows.a());
        v1_1.n0(2131365326, new com.yunke.helper.ui.windows.i());
        v1_1.w0(new com.yunke.helper.ui.windows.Windows$windowSusPendWindow$1$3(v1_1, v0_1, p5));
        v1_1.a1();
        return;
    }

    public final void d0(boolean p2)
    {
        try {
            int v2_1;
            com.hjq.window.n vtmp1 = com.hjq.window.n.w("script_task_cancel");
        } catch (Exception) {
            return;
        }
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        vtmp1.W0(v2_1);
        return;
    }

    public final Object e0(boolean p1, kotlin.coroutines.Continuation p2)
    {
        try {
            int v1_1;
            com.hjq.window.n vtmp1 = com.hjq.window.n.w("script_task_cancel");
        } catch (Exception) {
            return kotlin.Unit.INSTANCE;
        }
        if (p1 == 0) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        vtmp1.W0(v1_1);
        return kotlin.Unit.INSTANCE;
    }

    public final void f0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        this.g0(p2, 0);
        return;
    }

    public final void g0(String p3, boolean p4)
    {
        com.hjq.window.n v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_3 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_3 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_1 = com.hjq.window.n.h1(v0_3);
        v0_1.V(2131560557);
        v0_1.D0("task_execute_log");
        v0_1.m0(1);
        v0_1.c0();
        v0_1.w0(new com.yunke.helper.ui.windows.Windows$windowTaskExecuteLog$1$1(p3, p4, v0_1));
        v0_1.a1();
        return;
    }

    public final void h0(boolean p2)
    {
        int v2_1;
        com.hjq.window.n vtmp1 = com.hjq.window.n.w("task_execute_log");
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        vtmp1.W0(v2_1);
        return;
    }

    public final void i0()
    {
        com.hjq.window.n v0_1;
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_1 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_1 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_3 = com.hjq.window.n.h1(v0_1);
        v0_3.V(2131560558);
        v0_3.D0("task_execute_state");
        v0_3.d0(48);
        v0_3.m0(1);
        v0_3.Q(1060320051);
        v0_3.w0(new com.yunke.helper.ui.windows.Windows$windowTaskState$1$1());
        v0_3.a1();
        return;
    }

    public final void j0(android.content.Context p3, android.content.Intent p4)
    {
        com.hjq.window.n v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "intent");
        if (android.os.Build$VERSION.SDK_INT < 31) {
            v0_1 = com.yunke.helper.UiApp.mContext;
        } else {
            v0_1 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
        }
        com.hjq.window.n v0_2 = com.hjq.window.n.h1(v0_1);
        v0_2.V(2131560559);
        v0_2.d0(80);
        v0_2.D0("script_task_open_activity");
        v0_2.Z();
        v0_2.w0(new com.yunke.helper.ui.windows.Windows$windowToOpenActivity$1$1(p3, p4));
        v0_2.a1();
        return;
    }

    public final void k0()
    {
        if ((!com.yunke.helper.script.Script.a.o()) && (!com.yunke.util.TaskAutoManager.a.k())) {
            com.hjq.window.n v1_8 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "mContext");
            java.util.List v0_3 = com.yunke.repository.db.AppDB.Companion.get(v1_8).getWechatRoomMsgDao().getAccountsAll();
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                com.hjq.window.n v1_4;
                com.hjq.window.n v1_1 = v0_3.size();
                com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2 v2_2 = new StringBuilder();
                v2_2.append("有数据");
                v2_2.append(v1_1);
                com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v2_2.toString());
                if (android.os.Build$VERSION.SDK_INT < 31) {
                    v1_4 = com.yunke.helper.UiApp.mContext;
                } else {
                    v1_4 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
                }
                com.hjq.window.n v1_6 = com.hjq.window.n.h1(v1_4);
                v1_6.V(2131560567);
                v1_6.D0("msg_wechat_room_send_msg");
                v1_6.d0(5);
                v1_6.m0(1);
                v1_6.c0();
                v1_6.n0(2131365951, new com.yunke.helper.ui.windows.q());
                v1_6.w0(new com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2(v0_3, v1_6));
                v1_6.a1();
            }
            return;
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.b, "当前任务进行中--不去获取内容---");
            return;
        }
    }

    public final void m0(String p3, Boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.hjq.window.n v0_2 = com.hjq.window.n.h1(com.yunke.helper.UiApp.mContext);
        v0_2.V(2131560537);
        v0_2.D0("fl_gpt_chatting_result");
        v0_2.b0(3000);
        v0_2.d0(48);
        v0_2.n0(2131363459, new com.yunke.helper.ui.windows.j(p4, p3));
        v0_2.w0(new com.yunke.helper.ui.windows.Windows$windowsGptChattingResult$1$2());
        v0_2.a1();
        return;
    }

    public final void p0(String p2, boolean p3)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        com.hjq.window.n v2_1 = com.hjq.window.n.w(p2);
        if (p3 == 0) {
            v3_1 = 8;
        } else {
            v3_1 = 0;
        }
        v2_1.W0(v3_1);
        return;
    }

    public final String t()
    {
        return com.yunke.helper.ui.windows.Windows.b;
    }

    public final void w(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        com.hjq.window.n v2_1 = com.hjq.window.n.w(p2);
        if (v2_1 != null) {
            v2_1.C(new com.yunke.helper.ui.windows.n(v2_1));
        }
        return;
    }

    public final void z(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxid");
        android.content.Intent v2_1 = new android.content.Intent();
        v2_1.putExtra("wxid", p4);
        v2_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity);
        v2_1.addFlags(268435456);
        com.yunke.helper.UiApp.mContext.startActivity(v2_1);
        return;
    }
}
