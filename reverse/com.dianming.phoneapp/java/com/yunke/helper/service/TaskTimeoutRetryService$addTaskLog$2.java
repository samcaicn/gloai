package com.yunke.helper.service;
public final class TaskTimeoutRetryService$addTaskLog$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.TaskTimeoutRetryService a;
    final synthetic com.yunke.repository.db.table.TaskTimeoutRetryModel b;

    TaskTimeoutRetryService$addTaskLog$2(com.yunke.helper.service.TaskTimeoutRetryService p1, com.yunke.repository.db.table.TaskTimeoutRetryModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p5)
    {
        super.onError(p5);
        if (p5 != null) {
            p5.getMessage();
        }
        com.yunke.helper.service.TaskTimeoutRetryService v5_9;
        if (p5 == null) {
            v5_9 = 0;
        } else {
            v5_9 = p5.getMessage();
        }
        com.yunke.repository.db.table.TaskTimeoutRetryModel v0_7 = new StringBuilder();
        v0_7.append("TaskTimeoutRetryService------onError---");
        v0_7.append(v5_9);
        com.yunke.util.j.c("wxz", v0_7.toString());
        com.yunke.helper.service.TaskTimeoutRetryService v5_3 = this.b.getRetryCount();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
        if (v5_3.intValue() < 3) {
            this.a.c(this.b);
            return;
        } else {
            com.yunke.helper.service.TaskTimeoutRetryService v5_8 = com.yunke.repository.db.AppDB.Companion.get(this.a).getTaskTimeoutRetryModel();
            com.yunke.repository.db.table.TaskTimeoutRetryModel v0_5 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "getUser().userId");
            String v1_2 = this.b.getTaskType();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            String v2_1 = this.b.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            String v3_1 = this.b.getTaskFriendKey();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            v5_8.taskTimeoutRetryDelete(v0_5, v1_2, v2_1, v3_1);
            return;
        }
    }

    public void b(com.yunke.common.net.entity.TaskLog p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        com.yunke.util.j.c("wxz", "TaskTimeoutRetryService------onSuccess---删除数据");
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v5_1 = com.yunke.repository.db.AppDB.Companion.get(this.a).getTaskTimeoutRetryModel();
        String v0_2 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getUser().userId");
        String v1_2 = this.b.getTaskType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        String v2_1 = this.b.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        String v3_1 = this.b.getTaskFriendKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        v5_1.taskTimeoutRetryDelete(v0_2, v1_2, v2_1, v3_1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p4, Throwable p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "t");
        super.onFailure(p4, p5);
        p5.getMessage();
        com.yunke.helper.service.TaskTimeoutRetryService v4_10 = p5.getMessage();
        com.yunke.repository.db.table.TaskTimeoutRetryModel v5_7 = new StringBuilder();
        v5_7.append("TaskTimeoutRetryService-----onFailure---");
        v5_7.append(v4_10);
        com.yunke.util.j.c("wxz", v5_7.toString());
        com.yunke.helper.service.TaskTimeoutRetryService v4_3 = this.b.getRetryCount();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
        if (v4_3.intValue() < 3) {
            this.a.c(this.b);
            return;
        } else {
            com.yunke.util.j.c("wxz", "TaskTimeoutRetryService-----onFailure---超过三次直接放弃");
            com.yunke.helper.service.TaskTimeoutRetryService v4_9 = com.yunke.repository.db.AppDB.Companion.get(this.a).getTaskTimeoutRetryModel();
            com.yunke.repository.db.table.TaskTimeoutRetryModel v5_5 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "getUser().userId");
            String v0_6 = this.b.getTaskType();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
            String v1_1 = this.b.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            String v2_1 = this.b.getTaskFriendKey();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            v4_9.taskTimeoutRetryDelete(v5_5, v0_6, v1_1, v2_1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
