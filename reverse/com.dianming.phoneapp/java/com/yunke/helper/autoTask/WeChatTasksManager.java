package com.yunke.helper.autoTask;
public final class WeChatTasksManager {
    public static final com.yunke.helper.autoTask.WeChatTasksManager$Companion b = None;
    public static final int c = 0;
    private static final long d = 10000;
    private static long e;
    private final android.content.Context a;

    static WeChatTasksManager()
    {
        com.yunke.helper.autoTask.WeChatTasksManager.b = new com.yunke.helper.autoTask.WeChatTasksManager$Companion(0);
        com.yunke.helper.autoTask.WeChatTasksManager.c = 8;
        return;
    }

    public WeChatTasksManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    private final void a(String p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.helper.autoTask.WeChatTasksManager$a(p7, 0), 2, 0);
        return;
    }

    public static synthetic void c(com.yunke.helper.autoTask.WeChatTasksManager p1, String p2, boolean p3, boolean p4, com.yunke.common.net.entity.TaskEntity p5, android.content.Context p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function2 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function2 p10, int p11, Object p12)
    {
        if ((p11 & 2) != 0) {
            p3 = 0;
        }
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        p1.b(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic void e(com.yunke.helper.autoTask.WeChatTasksManager p10, String p11, com.yunke.common.net.entity.TaskEntity p12, android.content.Context p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function2 p15, kotlin.jvm.functions.Function1 p16, kotlin.jvm.functions.Function2 p17, kotlin.jvm.functions.Function0 p18, int p19, Object p20)
    {
        kotlin.jvm.functions.Function0 v9;
        if ((p19 & 128) == 0) {
            v9 = p18;
        } else {
            v9 = com.yunke.helper.autoTask.WeChatTasksManager$b.a;
        }
        p10.d(p11, p12, p13, p14, p15, p16, p17, v9);
        return;
    }

    public final void b(String p17, boolean p18, boolean p19, com.yunke.common.net.entity.TaskEntity p20, android.content.Context p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function2 p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function2 p25)
    {
        String v2_3;
        String v4_1;
        int v8_0;
        Object v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "serviceContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onGetFindTKType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onHandleFailedTasks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onDeleteTaskAndStartWeChatTasks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onStartWechatAppCount");
        int v7_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.b0();
        com.yunke.util.GsonUtils v13 = com.yunke.util.GsonUtils.a;
        Object v1_11 = v13.d(v7_1);
        String v4_8 = new StringBuilder();
        v4_8.append("--startWeChatTasks---");
        v4_8.append(p18);
        v4_8.append("---");
        v4_8.append(v1_11);
        com.yunke.util.j.c("AutoTaskQueueService", v4_8.toString());
        Object v1_13 = com.yunke.common.util.DateUtils.a;
        String v4_9 = v1_13.f();
        int v6_4 = new StringBuilder();
        v6_4.append("--startWeChatTasks---");
        v6_4.append(p17);
        v6_4.append("--33333-");
        v6_4.append(v4_9);
        com.yunke.util.j.c("AutoTaskQueueService", v6_4.toString());
        String v4_11 = v7_1.isEmpty();
        int v6_6 = Integer.valueOf(10);
        if (v4_11 == null) {
            v8_0 = 0;
            v4_1 = v7_1;
            v2_3 = p17;
            v1_3 = com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().getTopPriorityTaskByUserIdOrdered(p17, v6_6, v4_1, ((String) p22.invoke()), v1_13.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0));
            if (v1_3 == null) {
                v1_3 = kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            v8_0 = 0;
            v1_3 = com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().getTopPriorityTaskByUserIdAllOrdered(p17, v6_6, ((String) p22.invoke()), v1_13.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0));
            if (v1_3 == null) {
                v1_3 = kotlin.collections.CollectionsKt.emptyList();
            }
            v2_3 = p17;
            v4_1 = v7_1;
        }
        if (!v4_1.isEmpty()) {
            v1_3 = com.yunke.helper.autoTask.AiAutoDBUtil.a.I(p21, v1_3, v2_3);
        }
        String v3_5 = v13.d(v1_3);
        String v4_3 = new StringBuilder();
        v4_3.append("---tasksModels--");
        v4_3.append(v3_5);
        com.yunke.util.j.a("AutoTaskQueueService", v4_3.toString());
        if (p18) {
            com.yunke.util.j.a("AutoTaskQueueService", "---从加好友回来，这次移除--");
            v1_3 = com.yunke.helper.autoTask.AiAutoDBUtil.a.H(v1_3, v2_3, p20);
        }
        if ((v1_3 != null) && (!v1_3.isEmpty())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.PendingTasksModel) v1_3.get(v8_0)).getTaskKey(), "auto_add_send_message")) {
                com.yunke.util.j.a("AutoTaskQueueService", "startWeChatTasks2");
                p25.invoke(v2_3, v1_3.get(v8_0));
                return;
            } else {
                com.yunke.util.j.a("AutoTaskQueueService", "startWeChatTasks1");
                String v3_15 = v2_3;
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, p21, v3_15, "auto_add_send_message", "删除自动执行任务---11---", 0, 16, 0);
                p24.invoke(v3_15);
                return;
            }
        } else {
            p23.invoke(v2_3, 0);
            return;
        }
    }

    public final void d(String p19, com.yunke.common.net.entity.TaskEntity p20, android.content.Context p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function2 p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function2 p25, kotlin.jvm.functions.Function0 p26)
    {
        String v1_17;
        String v2_6;
        java.util.List v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "serviceContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onGetFindTKType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onGetTodayTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onGetAiQuota");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onGetTaskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onHandleTaskExceeded");
        com.yunke.util.j.c("AutoTaskQueueService", "--查找异常数据");
        java.util.List v7_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.b0();
        String v1_13 = v7_0.isEmpty();
        java.util.Date v6_1 = Integer.valueOf(10);
        if (v1_13 == null) {
            v4_2 = v7_0;
            v2_6 = p19;
            v1_17 = com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().getFailureTaskByUserIdOrdered(p19, v6_1, v4_2, ((String) p22.invoke()), com.yunke.common.util.DateUtils.a.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0));
            if (v1_17 == null) {
                v1_17 = kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            v1_17 = com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().getFailureTaskByUserIdAllOrdered(p19, v6_1, ((String) p22.invoke()), com.yunke.common.util.DateUtils.a.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0));
            if (v1_17 == null) {
                v1_17 = kotlin.collections.CollectionsKt.emptyList();
            }
            v2_6 = p19;
            v4_2 = v7_0;
        }
        if (!v4_2.isEmpty()) {
            v1_17 = com.yunke.helper.autoTask.AiAutoDBUtil.a.I(p21, v1_17, v2_6);
        }
        if ((v1_17 != null) && (!v1_17.isEmpty())) {
            com.yunke.util.j.c("AutoTaskQueueService", "---去执行异常的数据");
            p25.invoke(v2_6, v1_17.get(0));
            return;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "---数据库没有要执行的数据了，执行AI或者去掉接口，暂时不执行任务，直接结束吧");
            long v3_3 = System.currentTimeMillis();
            long v5_0 = com.yunke.helper.autoTask.WeChatTasksManager.e;
            if ((v3_3 - v5_0) >= 10000) {
                com.yunke.helper.autoTask.WeChatTasksManager.e = v3_3;
                p23.invoke(v2_6, p21);
                p24.invoke(v2_6);
                this.a(p19);
                return;
            } else {
                long v3_4 = (v3_3 - v5_0);
                String v1_5 = new StringBuilder();
                v1_5.append("兜底节流：距上次进入 ");
                v1_5.append(v3_4);
                v1_5.append("ms < 10000ms，跳过本次接口调用");
                com.yunke.util.j.c("AutoTaskQueueService", v1_5.toString());
                p26.invoke();
                return;
            }
        }
    }
}
