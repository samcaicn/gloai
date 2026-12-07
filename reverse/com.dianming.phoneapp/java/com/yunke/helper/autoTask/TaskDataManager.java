package com.yunke.helper.autoTask;
public final class TaskDataManager {
    public static final int b = 8;
    private final android.content.Context a;

    static TaskDataManager()
    {
        return;
    }

    public TaskDataManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public final void a(String p13, String p14, boolean p15, kotlin.jvm.functions.Function2 p16, kotlin.jvm.functions.Function1 p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "onGetNewTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onStartAddAndSendMessage");
        boolean v10 = kotlin.jvm.internal.Intrinsics.areEqual(p13, "auto_add_send_message");
        if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.K0(p14, p13)) {
            com.yunke.util.j.c("AutoTaskQueueService", "---remove---666");
            if (!v10) {
                if (p15) {
                    p16.invoke(p14, "---222---");
                }
            } else {
                if (p15) {
                    p17.invoke(p14);
                    return;
                }
            }
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "满足满足---删除删除=----");
            if (!v10) {
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this.a, p14, p13, "SERVICE_REMOVE", 0, 16, 0);
            } else {
                com.yunke.repository.db.AppDB.Companion.get(this.a).getPendingTasksDao().restAddCount("auto_add_send_message");
                if (p15) {
                    p16.invoke(p14, "---111---");
                    return;
                }
            }
        }
        return;
    }

    public final void b(com.yunke.repository.db.table.AggregateChatModel p11, String p12, boolean p13, kotlin.jvm.functions.Function3 p14, kotlin.jvm.functions.Function2 p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "onStartSendTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "onHandleStartTaskType");
        com.yunke.util.j.c("AutoTaskQueueService", "----downloadStartTask--");
        java.util.ArrayList v0_2 = com.yunke.helper.service.PrivateSendMessageUtil.a.e(p11);
        if ((v0_2 == null) || ((v0_2.isEmpty()) || (v0_2.size() <= 0))) {
            com.yunke.util.j.c("AutoTaskQueueService", "----不需要下载---");
            p14.invoke(p11, p12, Boolean.valueOf(p13));
            return;
        } else {
            android.app.Application v2_2 = com.blankj.utilcode.util.k0.v(v0_2);
            String v3_1 = new StringBuilder();
            v3_1.append("----任务执行素材下载 ");
            v3_1.append(v2_2);
            com.yunke.util.j.c("AutoTaskQueueService", v3_1.toString());
            android.app.Application v2_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "mContext");
            com.yunke.service.DownloadResourcesService.e.e(v2_4, v0_2, new com.yunke.helper.autoTask.TaskDataManager$downloadStartTask$1(p14, p11, p12, p13, p15));
            return;
        }
    }
}
