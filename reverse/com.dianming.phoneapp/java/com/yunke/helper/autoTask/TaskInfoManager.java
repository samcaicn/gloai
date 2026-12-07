package com.yunke.helper.autoTask;
public final class TaskInfoManager {
    public static final int b = 8;
    private final android.content.Context a;

    static TaskInfoManager()
    {
        return;
    }

    public TaskInfoManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "service");
        this.a = p2;
        com.yunke.helper.autoTask.FailedTaskCacheManager.m();
        return;
    }

    public static final synthetic android.content.Context a(com.yunke.helper.autoTask.TaskInfoManager p0)
    {
        return p0.a;
    }

    public static synthetic void c(com.yunke.helper.autoTask.TaskInfoManager p17, String p18, com.yunke.repository.db.table.PendingTasksModel p19, com.yunke.repository.db.table.AppInstanceModel p20, kotlin.jvm.functions.Function3 p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function4 p23, kotlin.jvm.functions.Function4 p24, kotlin.jvm.functions.Function3 p25, kotlin.jvm.functions.Function1 p26, kotlin.jvm.functions.Function3 p27, kotlin.jvm.functions.Function2 p28, kotlin.jvm.functions.Function2 p29, kotlin.jvm.functions.Function4 p30, kotlin.jvm.functions.Function4 p31, kotlin.jvm.functions.Function3 p32, int p33, Object p34)
    {
        com.yunke.repository.db.table.AppInstanceModel v4;
        if ((p33 & 4) == 0) {
            v4 = p20;
        } else {
            v4 = 0;
        }
        p17.b(p18, p19, v4, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
        return;
    }

    public final void b(String p24, com.yunke.repository.db.table.PendingTasksModel p25, com.yunke.repository.db.table.AppInstanceModel p26, kotlin.jvm.functions.Function3 p27, kotlin.jvm.functions.Function0 p28, kotlin.jvm.functions.Function4 p29, kotlin.jvm.functions.Function4 p30, kotlin.jvm.functions.Function3 p31, kotlin.jvm.functions.Function1 p32, kotlin.jvm.functions.Function3 p33, kotlin.jvm.functions.Function2 p34, kotlin.jvm.functions.Function2 p35, kotlin.jvm.functions.Function4 p36, kotlin.jvm.functions.Function4 p37, kotlin.jvm.functions.Function3 p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onDeleteTaskAndGetNew");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onRestTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onHandleCustomerExpansionTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onHandleXhsCombinedTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "onHandleVideoPublishingTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "onStartQuickAddFriend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "onStartAddFriends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "onStartWakeUpTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "onGetNewTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onHandleApiFailure");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "onHandleVideoCommentNewTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "onHandleSocialMediaTask");
        retrofit2.Call v0_12 = p25.getTaskKey();
        com.yunke.helper.autoTask.TaskInfoManager v11_0 = com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, p25.getTaskType(), "1", 0, 0, 12, 0);
        com.yunke.helper.autoTask.TaskInfoManager$getTaskData$1 v1_2 = new StringBuilder();
        v1_2.append("准备获取任务详情---。当前执行的任务是");
        v1_2.append(v0_12);
        v1_2.append(",类型是");
        v1_2.append(v11_0);
        com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
        com.yunke.util.TaskAutoManager.a.u(0);
        com.yunke.util.j.c("AutoTaskQueueService", "TaskAutoManager.setAutoTaskRunning(false)11111");
        com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p25.getTaskKey())).enqueue(new com.yunke.helper.autoTask.TaskInfoManager$getTaskData$1(p26, p25, p24, p27, p34, p28, p29, p30, p37, this, p31, p38, p32, p33, p35, p36));
        return;
    }

    public final void d(com.yunke.entity.YunkeDataEntity p8, String p9, com.yunke.repository.db.table.PendingTasksModel p10, kotlin.jvm.functions.Function2 p11)
    {
        String v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onGetNewTask");
        if ((p8 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getCode(), "10000"))) {
            v3 = p9;
        } else {
            com.yunke.util.LogUtils.a.c("任务已删除");
            com.yunke.util.j.c("AutoTaskQueueService", "任务已删除，去执行下一个");
            v3 = p9;
            com.yunke.util.TaskAutoManager.a.c(this.a, p9, p10.getTaskKey(), "SERVICE_handleApiError", 1);
        }
        p11.invoke(v3, "---444---");
        return;
    }
}
