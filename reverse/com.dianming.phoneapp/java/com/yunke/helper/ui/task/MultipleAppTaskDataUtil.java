package com.yunke.helper.ui.task;
public final class MultipleAppTaskDataUtil {
    public static final com.yunke.helper.ui.task.MultipleAppTaskDataUtil a;
    public static final int b;

    static MultipleAppTaskDataUtil()
    {
        com.yunke.helper.ui.task.MultipleAppTaskDataUtil.a = new com.yunke.helper.ui.task.MultipleAppTaskDataUtil();
        return;
    }

    private MultipleAppTaskDataUtil()
    {
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskEntity p12, com.yunke.repository.db.table.AppInstanceModel p13, com.yunke.service.DownloadResourcesCallBack p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "appModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "callBack");
        com.yunke.util.j.c("AutoTaskQueueService", "----downloadStartTask--");
        com.yunke.helper.ui.task.MultipleAppTaskDataUtil$downloadStartTask$2 v2_11 = com.yunke.helper.ui.task.TaskDataUtils.a;
        java.util.ArrayList v5 = v2_11.y(p12);
        if ((v5.isEmpty()) || (v5.size() <= 0)) {
            com.yunke.util.j.c("AutoTaskQueueService", "----不需要下载---");
            com.yunke.helper.ui.task.TaskDataUtils.q(v2_11, 0, p12, v5, 0, p13, 0, 32, 0);
            return;
        } else {
            com.yunke.service.DownloadResourcesService$Companion v0_8;
            com.yunke.service.DownloadResourcesService$Companion v0_4 = com.blankj.utilcode.util.k0.v(v5);
            com.yunke.helper.ui.task.MultipleAppTaskDataUtil$downloadStartTask$2 v2_1 = new StringBuilder();
            v2_1.append("----任务执行素材下载 ");
            v2_1.append(v0_4);
            com.yunke.util.j.c("AutoTaskQueueService", v2_1.toString());
            if (!p12.isMaterialSource()) {
                v0_8 = p12.getType();
            } else {
                v0_8 = p12.getMaterial().getType();
            }
            if ((!p12.getTaskType().equals("4")) && ((!p12.getTaskType().equals("2")) || (v0_8 == 9))) {
                com.yunke.util.j.c("AutoTaskQueueService", "----任务执行素材下载333");
                android.app.Application v1_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
                com.yunke.service.DownloadResourcesService.e.e(v1_0, v5, new com.yunke.helper.ui.task.MultipleAppTaskDataUtil$downloadStartTask$2(p12, v5, p13, p14));
                return;
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "----任务执行素材下载1111");
                android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
                com.yunke.service.DownloadResourcesService.e.f(v1_2, 0, v5, new com.yunke.helper.ui.task.MultipleAppTaskDataUtil$downloadStartTask$1(p12, v5, p13, p14));
                return;
            }
        }
    }

    public final com.yunke.repository.db.table.AppInstanceModel b(com.yunke.common.net.entity.TaskEntity p12, com.yunke.repository.db.table.AppInstanceModel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "model");
        com.yunke.util.j.c("AutoTaskQueueService", "----当前账号没登录或者异常----,数量+1");
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        com.yunke.repository.db.AppDB$Companion v2 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.repository.db.table.PendingTasksModel v3_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
        com.yunke.repository.db.dao.PendingTasksDao v13_3 = v2.get(v3_0).getAppInstanceDao().getAccountsByCategorySelect(p13.getCategoryName());
        com.yunke.repository.db.table.PendingTasksModel v3_3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
        com.yunke.repository.db.table.PendingTasksModel v3_5 = v2.get(v3_3).getPendingTasksDao();
        String v5_0 = p12.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "taskData.taskKey");
        com.yunke.repository.db.table.PendingTasksModel v3_6 = v3_5.getPendingTasks(v0_1, v5_0);
        String v5_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
        String v5_3 = v2.get(v5_1).getOpenMoreHostingSettingDao();
        int v7_0 = p12.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "taskData.taskKey");
        com.yunke.repository.db.dao.OpenMoreHostingSettingDao v8_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        String v5_4 = v5_3.getOpenMoreHostingSettingNowDateOnlyOne(v7_0, v0_1, v8_0.i0());
        if (v5_4 != null) {
            int v7_2 = (v5_4.getChooseAppIndex() + 1);
            if ((v3_6 == null) || (!v8_0.l1(v3_6.getTaskType()))) {
                v5_4.setTaskStartType(1);
            } else {
                v5_4.setTaskStartType(0);
            }
            com.yunke.repository.db.dao.OpenMoreHostingSettingDao v8_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "mContext");
            v2.get(v8_3).getOpenMoreHostingSettingDao().pendingTasksInsert(v5_4);
            com.yunke.util.j.c("AutoTaskQueueService", "----当前账号没登录或者异常----,数量----1");
            if (v3_6 != null) {
                com.yunke.util.j.c("AutoTaskQueueService", "----当前账号没登录或者异常----,数量----2");
                if ((v13_3 == null) || ((v13_3.isEmpty()) || (v7_2 >= v13_3.size()))) {
                    com.yunke.repository.db.dao.PendingTasksDao v13_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_4, "mContext");
                    com.yunke.repository.db.dao.PendingTasksDao v13_1 = v2.get(v13_4).getPendingTasksDao();
                    com.yunke.repository.db.table.AppInstanceModel v12_1 = p12.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "taskData.taskKey");
                    v13_1.pendingTasksDeleteTask(v0_1, v12_1);
                } else {
                    com.yunke.repository.db.table.AppInstanceModel v12_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "mContext");
                    v2.get(v12_3).getPendingTasksDao().updateExecuteCount(v0_1, v3_6.getTaskKey(), v7_2);
                    return ((com.yunke.repository.db.table.AppInstanceModel) v13_3.get(v7_2));
                }
            }
        }
        return 0;
    }
}
