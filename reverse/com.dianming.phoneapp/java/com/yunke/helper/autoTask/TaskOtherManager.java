package com.yunke.helper.autoTask;
public final class TaskOtherManager {
    public static final int b = 8;
    private final android.content.Context a;

    static TaskOtherManager()
    {
        return;
    }

    public TaskOtherManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public final void a(boolean p17, kotlin.jvm.functions.Function1 p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function2 p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "onHandleTaskExceeded");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onOpenWorkInformation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onScheduleAutoStartActivity");
        com.yunke.util.j.c("AutoTaskQueueService", "----handleTaskOther---");
        if (!p17) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v6 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (v6.c1()) {
                com.yunke.util.j.c("AutoTaskQueueService", "--有视频获取权限---");
                Object v4_5 = com.yunke.login.l0.C().userId;
                if (v4_5 == null) {
                    v4_5 = "";
                }
                String v8 = v4_5;
                Object v4_6 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(v6, this.a, v8, 1, "auto_add_dy_individual_works", 0, 16, 0);
                if (((Number) v4_6.getFirst()).intValue() != 1) {
                    com.yunke.util.TaskAutoManager.a.u(1);
                    android.content.Context v7_7 = ((Number) v4_6.getFirst()).intValue();
                    if (v7_7 == null) {
                        if (v6.h1(v8, this.a, "auto_add_dy_individual_works")) {
                            com.yunke.util.j.c("AutoTaskQueueService", "--当前没有设置多开，直接启动111---");
                            p19.invoke(Boolean.TRUE);
                            return;
                        }
                    } else {
                        if (v7_7 == 2) {
                            com.yunke.util.j.c("AutoTaskQueueService", "--当前多开还没执行完---");
                            v6.p();
                            Boolean v1_7 = com.yunke.util.GsonUtils.a;
                            p20.invoke(v1_7.d(v4_6.getSecond()), v1_7.d(v4_6.getThird()));
                            return;
                        }
                    }
                }
                android.content.Context v7_10 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(v6, this.a, v8, 2, "auto_add_xhs_individual_works", 0, 16, 0);
                if (((Number) v7_10.getFirst()).intValue() != 1) {
                    com.yunke.util.TaskAutoManager.a.u(1);
                    Object v4_16 = ((Number) v7_10.getFirst()).intValue();
                    if (v4_16 == null) {
                        if (v6.h1(v8, this.a, "auto_add_xhs_individual_works")) {
                            com.yunke.util.j.c("AutoTaskQueueService", "--当前没有设置多开，直接启动222---");
                            p19.invoke(Boolean.FALSE);
                            return;
                        }
                    } else {
                        if (v4_16 == 2) {
                            com.yunke.util.j.c("AutoTaskQueueService", "--当前多开还没执行完---");
                            v6.p();
                            Boolean v1_3 = com.yunke.util.GsonUtils.a;
                            p20.invoke(v1_3.d(v7_10.getSecond()), v1_3.d(v7_10.getThird()));
                            return;
                        }
                    }
                }
                p18.invoke(Boolean.valueOf(p17));
                return;
            }
        }
        p18.invoke(Boolean.valueOf(p17));
        return;
    }
}
