package com.yunke.helper.autoTask;
public final class CustomerExpansionTaskManager {
    public static final int b = 8;
    private final android.content.Context a;

    static CustomerExpansionTaskManager()
    {
        return;
    }

    public CustomerExpansionTaskManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public static synthetic void b(com.yunke.helper.autoTask.CustomerExpansionTaskManager p9, String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.PendingTasksModel p12, com.yunke.repository.db.table.AppInstanceModel p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function4 p15, kotlin.jvm.functions.Function0 p16, kotlin.jvm.functions.Function3 p17, int p18, Object p19)
    {
        if ((p18 & 8) != 0) {
            p13 = 0;
        }
        p9.a(p10, p11, p12, p13, p14, p15, p16, p17);
        return;
    }

    public static synthetic void f(com.yunke.helper.autoTask.CustomerExpansionTaskManager p6, String p7, String p8, com.yunke.repository.db.table.AppInstanceModel p9, kotlin.jvm.functions.Function4 p10, kotlin.jvm.functions.Function0 p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        p6.e(p7, p8, p9, p10, p11);
        return;
    }

    public final void a(String p21, com.yunke.common.net.entity.TaskEntity p22, com.yunke.repository.db.table.PendingTasksModel p23, com.yunke.repository.db.table.AppInstanceModel p24, kotlin.jvm.functions.Function0 p25, kotlin.jvm.functions.Function4 p26, kotlin.jvm.functions.Function0 p27, kotlin.jvm.functions.Function3 p28)
    {
        String v1_14;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "task");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onRestTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onGetExecuteId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onHandleTaskOther");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onDeleteTaskAndStartWeChatTasks");
        if (p22.getTaskTypeQ() == null) {
            v1_14 = 0;
        } else {
            String v1_9 = p22.getTaskTypeQ();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "task.taskTypeQ");
            if ((v1_9.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskTypeQ(), "5"))) {
            } else {
                v1_14 = 1;
            }
        }
        com.yunke.helper.autoTask.CustomerExpansionTaskManager v4_3;
        String v1_15;
        com.yunke.helper.autoTask.CustomerExpansionTaskManager v4_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        String v2_3 = this.a;
        if (v1_14 == null) {
            v1_15 = v4_2;
            v4_3 = 1;
        } else {
            v1_15 = v4_2;
            v4_3 = 2;
        }
        kotlin.jvm.functions.Function0 v5_2 = p22.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "task.taskKey");
        String v1_20 = ((Number) com.yunke.helper.autoTask.AiTaskAutoUtil.o(v1_15, v2_3, p21, v4_3, v5_2, 0, 16, 0).getFirst()).intValue();
        if (v1_20 == null) {
            Thread.sleep(3000);
            p25.invoke();
            String v1_21 = p22.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "task.taskKey");
            String v2_4 = p22.getTaskTypeQ();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "task.taskTypeQ");
            this.e(v1_21, v2_4, 0, p26, p27);
            return;
        } else {
            if (v1_20 == 1) {
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this.a, p21, p23.getTaskKey(), "SERVICE_查看当前任务是否满足多开账户", 0, 16, 0);
                String v0_1 = p23.getTaskKey();
                String v1_1 = new StringBuilder();
                v1_1.append("Task deleted: ");
                v1_1.append(v0_1);
                v1_1.append(" for user: ");
                v1_1.append(p21);
                com.yunke.util.j.c("AutoTaskQueueService", v1_1.toString());
                p28.invoke(p21, "", "");
                return;
            } else {
                if (v1_20 == 2) {
                    p25.invoke();
                    String v1_4 = p22.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "task.taskKey");
                    String v2_2 = p22.getTaskTypeQ();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "task.taskTypeQ");
                    this.e(v1_4, v2_2, p24, p26, p27);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(String p21, com.yunke.common.net.entity.TaskEntity p22, com.yunke.repository.db.table.PendingTasksModel p23, kotlin.jvm.functions.Function3 p24, kotlin.jvm.functions.Function0 p25, kotlin.jvm.functions.Function1 p26, kotlin.jvm.functions.Function2 p27, kotlin.jvm.functions.Function1 p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "task");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onDeleteTaskAndGetNew");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onRestTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onStartTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onScheduleAutoStartActivity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onDeleteTaskAndStartWeChatTasks");
        com.yunke.helper.task.TaskId v2_26 = com.yunke.util.GsonUtils.a.d(p22);
        String v4_5 = new StringBuilder();
        v4_5.append("handleVideoPublishingTask---");
        v4_5.append(v2_26);
        com.yunke.util.j.c("AutoTaskQueueService", v4_5.toString());
        if (p22.getWaterArmyConfig() != null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getWaterArmyConfig().getPlatform(), "bilibili")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getWaterArmyConfig().getPlatform(), "dazhong")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p22.getWaterArmyConfig().getPlatform(), "gongzhonghao")))) {
                Object v1_29;
                Object v1_27 = p22.getWaterArmyConfig().getPlatform();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, "xhs")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, "tiktok")) {
                        v1_29 = 0;
                    } else {
                        v1_29 = 1;
                    }
                } else {
                    v1_29 = 2;
                }
                com.yunke.helper.task.TaskId v2_32 = this.a;
                int v6_3 = p22.getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "task.taskKey");
                Object v1_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v2_32, p21, v1_29, v6_3, 0, 16, 0);
                com.yunke.helper.task.TaskId v2_1 = v1_0.getFirst();
                String v3_2 = new StringBuilder();
                v3_2.append("triple---");
                v3_2.append(v2_1);
                com.yunke.util.j.c("triple", v3_2.toString());
                com.yunke.helper.task.TaskId v2_5 = ((Number) v1_0.getFirst()).intValue();
                if (v2_5 == null) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskStatus(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskStatus(), "6")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskStatus(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p22.getDoStatus(), "3"))))) {
                        p25.invoke();
                        com.yunke.helper.task.TaskId.get().mTaskKey = p22.getTaskKey();
                        p27.invoke(v1_0.getSecond(), p22);
                        return;
                    } else {
                        Object v1_2 = p22.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "task.taskKey");
                        p24.invoke(p21, v1_2, "SERVICE_社媒");
                        return;
                    }
                } else {
                    if (v2_5 == 1) {
                        com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this.a, p21, p23.getTaskKey(), "SERVICE_查看当前任务是否满足多开账户", 0, 16, 0);
                        p28.invoke(p21);
                        return;
                    } else {
                        if (v2_5 == 2) {
                            p25.invoke();
                            com.yunke.helper.task.TaskId.get().mTaskKey = p22.getTaskKey();
                            p27.invoke(v1_0.getSecond(), p22);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskStatus(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskStatus(), "6")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskStatus(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p22.getDoStatus(), "3"))))) {
                    p25.invoke();
                    com.yunke.helper.task.TaskId.get().mTaskKey = p22.getTaskKey();
                    p27.invoke(0, p22);
                    return;
                } else {
                    Object v1_15 = p22.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_15, "task.taskKey");
                    p24.invoke(p21, v1_15, "SERVICE_社媒");
                    return;
                }
            }
        } else {
            p26.invoke(p22);
            return;
        }
    }

    public final void d(String p22, com.yunke.common.net.entity.TaskEntity p23, com.yunke.repository.db.table.PendingTasksModel p24, kotlin.jvm.functions.Function3 p25, kotlin.jvm.functions.Function0 p26, kotlin.jvm.functions.Function1 p27, kotlin.jvm.functions.Function2 p28, kotlin.jvm.functions.Function1 p29)
    {
        String v2_18;
        String v5_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "task");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onDeleteTaskAndGetNew");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onRestTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onStartTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onScheduleAutoStartActivity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onDeleteTaskAndStartWeChatTasks");
        String v1_12 = com.yunke.util.GsonUtils.a;
        String v2_14 = v1_12.d(p23);
        String v4_2 = new StringBuilder();
        v4_2.append("handleVideoPublishingTask---");
        v4_2.append(v2_14);
        com.yunke.util.j.c("AutoTaskQueueService", v4_2.toString());
        String v2_16 = p23.getIsCondition();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_16, "1")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_16, "2")) {
                v2_18 = 0;
                v5_5 = v1_12;
            } else {
                v5_5 = v1_12;
                v2_18 = 1;
            }
        } else {
            v5_5 = v1_12;
            v2_18 = 2;
        }
        String v4_5 = v2_18;
        String v2_19 = this.a;
        String v16 = v5_5;
        String v5_6 = p23.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "task.taskKey");
        String v14_1 = v16;
        String v1_15 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v2_19, p22, v4_5, v5_6, 0, 16, 0);
        String v2_20 = v1_15.getFirst();
        String v3_6 = new StringBuilder();
        v3_6.append("triple---");
        v3_6.append(v2_20);
        com.yunke.util.j.c("triple", v3_6.toString());
        String v2_24 = ((Number) v1_15.getFirst()).intValue();
        if (v2_24 == null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p23.getTaskStatus(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p23.getTaskStatus(), "6")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p23.getTaskStatus(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p23.getDoStatus(), "3"))))) {
                p26.invoke();
                com.yunke.helper.task.TaskId.get().mTaskKey = p23.getTaskKey();
                if (p23.getTui() == null) {
                    p27.invoke(p23);
                    return;
                } else {
                    p28.invoke(v14_1.d(v1_15.getSecond()), v14_1.d(p23));
                    return;
                }
            } else {
                String v1_3 = p23.getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "task.taskKey");
                p25.invoke(p22, v1_3, "SERVICE_抖音托克");
                return;
            }
        } else {
            if (v2_24 == 1) {
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this.a, p22, p24.getTaskKey(), "SERVICE_查看当前任务是否满足多开账户", 0, 16, 0);
                p29.invoke(p22);
                return;
            } else {
                if (v2_24 == 2) {
                    p26.invoke();
                    com.yunke.helper.task.TaskId.get().mTaskKey = p23.getTaskKey();
                    p28.invoke(v14_1.d(v1_15.getSecond()), v14_1.d(p23));
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void e(String p8, String p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.jvm.functions.Function4 p11, kotlin.jvm.functions.Function0 p12)
    {
        retrofit2.Call v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onGetExecuteId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onHandleTaskOther");
        com.yunke.helper.autoTask.CustomerExpansionTaskManager$startTikTokTask$1 v1_0 = 1;
        if ((p9.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p9, "5"))) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        String v2_0 = com.yunke.common.net.d.witchNewWxz();
        kotlin.jvm.functions.Function4 v3_2 = kotlin.TuplesKt.to("source", Integer.valueOf(2));
        if (v0_3 != null) {
            v1_0 = 4;
        }
        v2_0.d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v3_2, kotlin.TuplesKt.to("type", Integer.valueOf(v1_0)), kotlin.TuplesKt.to("taskId", p8)}))).enqueue(new com.yunke.helper.autoTask.CustomerExpansionTaskManager$startTikTokTask$1(p8, p11, p9, p10, p12));
        return;
    }
}
