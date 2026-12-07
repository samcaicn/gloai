package com.yunke.helper.service;
public final class TaskTimeoutRetryService$addChattingTaskLog$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.TaskTimeoutRetryService a;
    final synthetic com.yunke.repository.db.table.TaskTimeoutRetryModel b;

    TaskTimeoutRetryService$addChattingTaskLog$2(com.yunke.helper.service.TaskTimeoutRetryService p1, com.yunke.repository.db.table.TaskTimeoutRetryModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        if (p3 != null) {
            p3.getMessage();
        }
        com.yunke.helper.service.TaskTimeoutRetryService v3_3;
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getMessage();
        }
        com.yunke.repository.db.table.TaskTimeoutRetryModel v0_3 = new StringBuilder();
        v0_3.append("TaskTimeoutRetryService------onError11111---");
        v0_3.append(v3_3);
        com.yunke.util.j.c("wxz", v0_3.toString());
        this.a.a(this.b);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        com.yunke.util.j.d("TaskTimeoutRetryService---addChattingTaskLog---onSuccess---删除数据");
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v4_3 = com.yunke.repository.db.AppDB.Companion.get(this.a).getTaskTimeoutRetryModel();
        String v0_0 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getUser().userId");
        String v1_2 = this.b.getTaskType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        String v2_1 = this.b.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        v4_3.taskTimeoutRetryDelete(v0_0, v1_2, v2_1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("wxz", "TaskTimeoutRetryService------onFailure111---网络异常");
        this.a.a(this.b);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
