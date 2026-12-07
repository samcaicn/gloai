package com.yunke.helper.ui.materialHome.aiWork.utils;
public final class FriendVerificationTaskManager {
    public static final com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager a;
    public static final int b;

    static FriendVerificationTaskManager()
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager();
        return;
    }

    private FriendVerificationTaskManager()
    {
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager p0, com.yunke.repository.db.table.NotificationMessageModel p1, String p2)
    {
        p0.h(p1, p2);
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, String p2, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p3, java.util.ArrayList p4)
    {
        p0.l(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void c(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager p0, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, String p3, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p4, java.util.ArrayList p5)
    {
        p0.p(p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType e(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "FriendVerificationTaskManager";
        }
        return p0.d(p1);
    }

    private final void f(com.yunke.common.net.AutoMaticFriendVerificationModel p4, String p5, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p6, java.util.ArrayList p7)
    {
        String v0_1;
        String v0_3 = com.yunke.helper.autoTask.AiAutoDBUtil.a.q(0);
        if (v0_3 == null) {
            v0_1 = 0;
        } else {
            com.yunke.util.j.a(p5, "开始执行主动验证脚本");
            com.yunke.helper.script.Script.a.b0();
            com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a.i(v0_3, p5, new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveFirstThenPassive$1$1(p5, p4, p6, p7));
            v0_1 = kotlin.Unit.INSTANCE;
        }
        if (v0_1 == null) {
            com.yunke.util.j.c(p5, "执行主动验证时未找到待处理消息，直接执行被动验证脚本");
            this.l(p4, p5, p6, p7);
        }
        return;
    }

    private final void g(String p3)
    {
        String v0_1;
        com.yunke.util.j.a(p3, "开始执行主动验证脚本");
        String v0_4 = com.yunke.helper.autoTask.AiAutoDBUtil.a.q(0);
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            com.yunke.helper.script.Script.a.b0();
            com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a.h(v0_4, p3);
            v0_1 = kotlin.Unit.INSTANCE;
        }
        if (v0_1 == null) {
            com.yunke.util.j.c(p3, "执行主动验证时未找到待处理消息");
        }
        return;
    }

    private final void h(com.yunke.repository.db.table.NotificationMessageModel p4, String p5)
    {
        try {
            com.yunke.util.j.a(p5, "开始执行主动加好友脚本");
            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScript$1(p4, 0), "自动验证好友", new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScript$2(p5));
            return;
        } catch (String v4_1) {
            String v4_2 = v4_1.getMessage();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("执行主动脚本时发生异常: ");
            v0_2.append(v4_2);
            com.yunke.util.j.c(p5, v0_2.toString());
            return;
        }
    }

    private final void i(com.yunke.repository.db.table.NotificationMessageModel p8, String p9, kotlin.jvm.functions.Function1 p10)
    {
        try {
            com.yunke.util.j.a(p9, "开始执行主动加好友脚本（带回调）");
            com.yunke.helper.script.CoroutineScriptExecutor.a.m(new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$1(p8, 0), "自动验证好友", new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$2(p9, p10), new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$3(p9, p10), 0);
            return;
        } catch (StringBuilder v0_1) {
            Boolean v8_2 = v0_1.getMessage();
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("执行主动脚本时发生异常: ");
            v0_3.append(v8_2);
            com.yunke.util.j.c(p9, v0_3.toString());
            p10.invoke(Boolean.FALSE);
            return;
        }
    }

    private final void j(com.yunke.common.net.AutoMaticFriendVerificationModel p4, String p5, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p6, java.util.ArrayList p7)
    {
        boolean v0_3;
        if (!p6.i()) {
            v0_3 = "先主动后被动";
        } else {
            v0_3 = "先被动后主动";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("开始执行被动+主动验证脚本，执行顺序: ");
        v1_1.append(v0_3);
        com.yunke.util.j.a(p5, v1_1.toString());
        if (!p6.i()) {
            this.f(p4, p5, p6, p7);
            return;
        } else {
            this.k(p4, p5, p6, p7);
            return;
        }
    }

    private final void k(com.yunke.common.net.AutoMaticFriendVerificationModel p7, String p8, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p9, java.util.ArrayList p10)
    {
        this.m(p7, p8, p9, p10, new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveFirstThenActive$1(p8));
        return;
    }

    private final void l(com.yunke.common.net.AutoMaticFriendVerificationModel p3, String p4, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p5, java.util.ArrayList p6)
    {
        com.yunke.util.j.a(p4, "开始执行被动验证脚本");
        com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveOnlyScript$1(p3, p5, p6, 0), "自动打招呼", com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveOnlyScript$2.a);
        return;
    }

    private final void m(com.yunke.common.net.AutoMaticFriendVerificationModel p13, String p14, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p15, java.util.ArrayList p16, kotlin.jvm.functions.Function1 p17)
    {
        try {
            com.yunke.helper.script.Script.a.J("自动打招呼");
            com.yunke.helper.task.data.z0.h();
            com.yunke.helper.script.CoroutineScriptExecutor.q(com.yunke.helper.script.CoroutineScriptExecutor.a, new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$1(p13, p15, p16, 0), "自动打招呼", new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$2(p14, p17), new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$3(p14, p17), new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$4(p14, p17), 0, 32, 0);
            return;
        } catch (String v0_1) {
            Boolean v13_2 = v0_1.getMessage();
            StringBuilder v15_2 = new StringBuilder();
            v15_2.append("执行被动脚本时发生异常: ");
            v15_2.append(v13_2);
            com.yunke.util.j.c(p14, v15_2.toString());
            p17.invoke(Boolean.FALSE);
            return;
        }
    }

    public static synthetic void o(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager p6, com.yunke.common.net.AutoMaticFriendVerificationModel p7, android.content.Context p8, String p9, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p10, java.util.ArrayList p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = "FriendVerificationTaskManager";
        }
        if ((p12 & 8) != 0) {
            p10 = com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode.e.a();
        }
        if ((p12 & 16) != 0) {
            p11 = new java.util.ArrayList();
        }
        p6.n(p7, p8, p9, p10, p11);
        return;
    }

    private final void p(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType p2, com.yunke.common.net.AutoMaticFriendVerificationModel p3, String p4, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p5, java.util.ArrayList p6)
    {
        String v2_3 = com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$WhenMappings.a[p2.ordinal()];
        if (v2_3 == 1) {
            this.l(p3, p4, p5, p6);
            return;
        } else {
            if (v2_3 == 2) {
                this.g(p4);
                return;
            } else {
                if (v2_3 == 3) {
                    this.j(p3, p4, p5, p6);
                    return;
                } else {
                    if (v2_3 == 4) {
                        com.yunke.util.j.c(p4, "无数据状态不应该执行到这里");
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType d(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "logTag");
        String v0_4 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
        int v1 = 0;
        boolean v2 = v0_4.F(0);
        boolean v4 = v0_4.F(1);
        if (v0_4.q(0) != null) {
            v1 = 1;
        }
        String v0_3 = new StringBuilder();
        v0_3.append("配置状态 - 被动验证: ");
        v0_3.append(v2);
        v0_3.append(", 主动验证: ");
        v0_3.append(v4);
        v0_3.append(", 有待处理消息: ");
        v0_3.append(v1);
        com.yunke.util.j.a(p6, v0_3.toString());
        if ((!v2) || (v4)) {
            if ((v2) || ((!v4) || (v1 == 0))) {
                if ((!v2) || ((!v4) || (v1 == 0))) {
                    if ((!v2) || ((!v4) || (v1 != 0))) {
                        return com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.d;
                    } else {
                        return com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.a;
                    }
                } else {
                    return com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.c;
                }
            } else {
                return com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.b;
            }
        } else {
            return com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.a;
        }
    }

    public final void n(com.yunke.common.net.AutoMaticFriendVerificationModel p11, android.content.Context p12, String p13, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p14, java.util.ArrayList p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "logTag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "executionMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "downloadedResources");
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(p13);
        v0_2.append("===");
        com.yunke.util.j.a(v0_2.toString(), String.valueOf(p11));
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType v3 = this.d(p13);
        if (v3 != com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.d) {
            kotlinx.coroutines.CoroutineScope v12_1 = v3.name();
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("当前执行任务类型: ");
            v0_7.append(v12_1);
            com.yunke.util.j.a(p13, v0_7.toString());
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeTask$1(v3, p11, p13, p14, p15, 0), 3, 0);
            return;
        } else {
            com.yunke.common.util.a.b(p12, "主动验证模式。没有数据需要执行");
            return;
        }
    }

    public final String q(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskType");
        kotlin.NoWhenBranchMatchedException v2_7 = com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$WhenMappings.a[p2.ordinal()];
        if (v2_7 == 1) {
            return "仅被动验证（客户主动添加我）";
        } else {
            if (v2_7 == 2) {
                return "仅主动验证（我主动添加客户）";
            } else {
                if (v2_7 == 3) {
                    return "被动+主动验证";
                } else {
                    if (v2_7 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        return "无数据";
                    }
                }
            }
        }
    }

    public final kotlin.Pair r()
    {
        kotlin.Pair v0_13 = com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$WhenMappings.a[com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.e(this, 0, 1, 0).ordinal()];
        if (v0_13 == 2) {
            if (com.yunke.helper.autoTask.AiAutoDBUtil.a.q(0) == null) {
                return new kotlin.Pair(Boolean.FALSE, "主动验证模式下没有待处理的消息");
            } else {
                return new kotlin.Pair(Boolean.TRUE, "");
            }
        } else {
            if (v0_13 == 4) {
                return new kotlin.Pair(Boolean.FALSE, "没有可执行的任务数据，请检查配置");
            } else {
                return new kotlin.Pair(Boolean.TRUE, "");
            }
        }
    }
}
