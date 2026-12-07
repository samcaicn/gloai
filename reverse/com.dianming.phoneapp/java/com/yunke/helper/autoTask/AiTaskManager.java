package com.yunke.helper.autoTask;
public final class AiTaskManager {
    public static final int b = 8;
    private final android.content.Context a;

    static AiTaskManager()
    {
        return;
    }

    public AiTaskManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public static final synthetic void a(com.yunke.helper.autoTask.AiTaskManager p0, String p1, kotlin.jvm.functions.Function0 p2)
    {
        p0.e(p1, p2);
        return;
    }

    public static final synthetic void b(com.yunke.helper.autoTask.AiTaskManager p0, String p1, kotlin.jvm.functions.Function0 p2)
    {
        p0.f(p1, p2);
        return;
    }

    private final void c(String p3, kotlin.jvm.functions.Function0 p4)
    {
        com.yunke.common.net.d.witchNewWxz().L().enqueue(new com.yunke.helper.autoTask.AiTaskManager$checkAiQuota$1(this, p3, p4));
        return;
    }

    private final void e(String p21, kotlin.jvm.functions.Function0 p22)
    {
        com.yunke.util.j.c("AutoTaskQueueService", "start---executeAiTasks");
        com.yunke.util.TaskAutoManager.a.u(1);
        com.yunke.helper.autoTask.AiTaskAutoUtil v1_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if (v1_2.V0()) {
            v1_2.h(p21, "ai_sns_analysis");
            Object v2_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(v1_2, this.a, p21, 0, "ai_sns_analysis", 0, 16, 0);
            Object v4_2 = v2_3.getFirst();
            StringBuilder v6_2 = new StringBuilder();
            v6_2.append("start---");
            v6_2.append(v4_2);
            com.yunke.util.j.c("AutoTaskQueueService", v6_2.toString());
            Object v4_6 = ((Number) v2_3.getFirst()).intValue();
            if (v4_6 == null) {
                if (v1_2.h1(p21, this.a, "ai_sns_analysis")) {
                    v1_2.w(this.a, 0, 1);
                    return;
                }
            } else {
                if (v4_6 == 2) {
                    com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--当前多开还没执行完---");
                    v1_2.p();
                    com.yunke.util.GsonUtils v3_2 = com.yunke.util.GsonUtils.a;
                    com.yunke.helper.autoTask.AiTaskAutoUtil.I1(v1_2, this.a, v3_2.d(v2_3.getSecond()), v3_2.d(v2_3.getThird()), 0, 0, 0, 56, 0);
                    return;
                }
            }
        }
        if (v1_2.b1()) {
            v1_2.h(p21, "ai_sns");
            Object v2_10 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(v1_2, this.a, p21, 0, "ai_sns", 0, 16, 0);
            Object v4_9 = v2_10.getFirst();
            StringBuilder v6_5 = new StringBuilder();
            v6_5.append("ai_sns--start---");
            v6_5.append(v4_9);
            com.yunke.util.j.c("AutoTaskQueueService", v6_5.toString());
            Object v4_13 = ((Number) v2_10.getFirst()).intValue();
            if (v4_13 == null) {
                if (v1_2.h1(p21, this.a, "ai_sns")) {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.v(v1_2, 0, 1, 0);
                    return;
                }
            } else {
                if (v4_13 == 2) {
                    com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--当前多开还没执行完---");
                    v1_2.p();
                    com.yunke.util.GsonUtils v3_1 = com.yunke.util.GsonUtils.a;
                    com.yunke.helper.autoTask.AiTaskAutoUtil.I1(v1_2, this.a, v3_1.d(v2_10.getSecond()), v3_1.d(v2_10.getThird()), 0, 0, 0, 56, 0);
                    return;
                }
            }
        }
        p22.invoke();
        return;
    }

    private final void f(String p3, kotlin.jvm.functions.Function0 p4)
    {
        com.yunke.util.j.c("AutoTaskQueueService", "---getAiReminder--");
        if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            com.yunke.common.net.d.F().a().enqueue(new com.yunke.helper.autoTask.AiTaskManager$getAiReminder$2(this, p3, p4));
            return;
        } else {
            com.yunke.common.net.d.A().f("WXZ").enqueue(new com.yunke.helper.autoTask.AiTaskManager$getAiReminder$1(this, p3, p4));
            return;
        }
    }

    public final void d(String p2, kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onTaskOther");
        this.c(p2, p3);
        return;
    }
}
