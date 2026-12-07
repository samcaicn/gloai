package com.yunke.helper.autoTask;
public final class AiAutoDBUtil$getTodayTask$1 extends com.yunke.net.a {
    final synthetic java.util.List a;
    final synthetic String b;

    AiAutoDBUtil$getTodayTask$1(java.util.List p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "body");
        java.util.List v0_8 = p11.getData();
        String v1_4 = new StringBuilder();
        v1_4.append("---待执行数据了，");
        v1_4.append(v0_8);
        com.yunke.util.j.d(v1_4.toString());
        if (p11.getData() != null) {
            java.util.List v0_5 = ((com.yunke.entity.YunkeListEntity) p11.getData()).getDataDataList();
            if ((v0_5 != null) && (!v0_5.isEmpty())) {
                java.util.Iterator v11_3 = ((com.yunke.entity.YunkeListEntity) p11.getData()).getDataDataList();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "body.data.dataDataList");
                java.util.List v0_9 = this.a;
                String v7 = this.b;
                java.util.Iterator v11_4 = v11_3.iterator();
                while (v11_4.hasNext()) {
                    String v1_3 = ((com.yunke.common.net.entity.TaskEntity) v11_4.next());
                    if (v0_9.contains(v1_3.getTaskType())) {
                        String v3_0 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
                        android.app.Application v2_4 = com.yunke.repository.db.AppDB.Companion.get(v3_0).getPendingTasksDao();
                        String v3_1 = v1_3.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "it.taskKey");
                        if (v2_4.getPendingTasks(v7, v3_1) != null) {
                            com.yunke.util.j.d("---获取到一条存在数据--");
                        } else {
                            com.yunke.util.j.d("---获取到一条新数据--");
                            String v3_2 = v1_3;
                            android.app.Application v2_9 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "mContext");
                            String v4_1 = v3_2;
                            String v3_3 = v4_1.getTaskType();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "it.taskType");
                            String v6_1 = v4_1;
                            String v4_2 = v6_1.getTaskKey();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "it.taskKey");
                            String v5_1 = v6_1.getTaskTypeQ();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "it.taskTypeQ");
                            String v8_1 = v6_1;
                            String v6_2 = v8_1.getIsCondition();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "it.isCondition");
                            String v8_2 = v8_1.getTaskName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "it.taskName");
                            com.yunke.util.TaskAutoManager.a.j(v2_9, v3_3, v4_2, v5_1, v6_2, v7, v8_2);
                        }
                    }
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
