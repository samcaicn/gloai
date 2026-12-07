package com.yunke.helper.ui.windows;
public final class Windows$syncDepositTasksFromServer$1 extends com.yunke.net.a {
    final synthetic String a;

    Windows$syncDepositTasksFromServer$1(String p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p9)
    {
        java.util.Iterator v9_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "body");
        java.util.Iterator v9_3 = ((com.yunke.entity.YunkeListEntity) p9.getData());
        if (v9_3 == null) {
            v9_4 = 0;
        } else {
            v9_4 = v9_3.getDataDataList();
        }
        if ((v9_4 != null) && (!v9_4.isEmpty())) {
            String v1_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
            com.yunke.repository.db.dao.PendingTasksDao v0_4 = com.yunke.repository.db.AppDB.Companion.get(v1_0).getPendingTasksDao();
            String v1_1 = this.a;
            java.util.Iterator v9_1 = v9_4.iterator();
            while (v9_1.hasNext()) {
                String v2_3 = ((com.yunke.common.net.entity.TaskEntity) v9_1.next());
                com.yunke.util.TaskAutoManager v3_0 = v2_3.getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "task.taskKey");
                if (v0_4.getPendingTasks(v1_1, v3_0) != null) {
                    com.yunke.util.TaskAutoManager v3_3 = com.yunke.helper.ui.windows.Windows.a.t();
                    String v5_0 = v2_3.getTaskKey();
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append("托管悬浮窗对账：服务端已完结，删除本地残留任务 taskKey=");
                    v6_1.append(v5_0);
                    com.yunke.util.j.c(v3_3, v6_1.toString());
                    com.yunke.util.TaskAutoManager v3_4 = v2_3.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "task.taskKey");
                    v0_4.pendingTasksDeleteTask(v1_1, v3_4);
                    String v2_4 = v2_3.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "task.taskKey");
                    com.yunke.util.TaskAutoManager.a.e(v2_4, 0);
                }
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
