package com.yunke.helper.service;
public final class TaskTimeoutRetryService extends android.app.IntentService {
    public static final int c = 8;
    private final int a;
    private int b;

    static TaskTimeoutRetryService()
    {
        return;
    }

    public TaskTimeoutRetryService()
    {
        super(com.yunke.helper.service.TaskTimeoutRetryService.getName());
        super.a = 10;
        return;
    }

    private final void e(boolean p6)
    {
        if (p6 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 0;
        }
        String v6_1 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskTimeoutRetryModel();
        String v1_1 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getUser().userId");
        com.yunke.repository.db.table.TaskTimeoutRetryModel v2_1 = this.a;
        String v6_3 = v6_1.taskTimeoutRetryQueryAll(v1_1, v2_1, (this.b * v2_1));
        if ((v6_3 == null) || (v6_3.isEmpty())) {
            com.yunke.util.j.c("wxz", "TaskTimeoutRetryService----任务全部上传成功");
            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
            return;
        } else {
            String v6_8 = v6_3.iterator();
            while (v6_8.hasNext()) {
                com.yunke.repository.db.table.TaskTimeoutRetryModel v2_5 = ((com.yunke.repository.db.table.TaskTimeoutRetryModel) v6_8.next());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5.getTaskType(), "wxz_wechat_message")) {
                    this.d(v2_5);
                } else {
                    this.b(v2_5);
                }
            }
            com.yunke.util.j.c("wxz", "TaskTimeoutRetryService----下一轮");
            this.e(0);
            return;
        }
    }

    static synthetic void f(com.yunke.helper.service.TaskTimeoutRetryService p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.e(p1);
        return;
    }

    public final void a(com.yunke.repository.db.table.TaskTimeoutRetryModel p5)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        int v0_1 = p5.getRetryCount();
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.intValue();
        }
        int v0_3 = (v0_2 + 1);
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v1_0 = new StringBuilder();
        v1_0.append("---重试----");
        v1_0.append(v0_3);
        com.yunke.util.j.d(v1_0.toString());
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v1_4 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskTimeoutRetryModel();
        String v2_2 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getUser().userId");
        String v3_1 = p5.getTaskType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        String v5_1 = p5.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_1);
        v1_4.taskTimeoutRetryUpdateRetryCount(v0_3, v2_2, v3_1, v5_1);
        return;
    }

    public final void b(com.yunke.repository.db.table.TaskTimeoutRetryModel p5)
    {
        retrofit2.Call v0_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        retrofit2.Call v0_4 = p5.getRetryCount();
        if (v0_4 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_4.intValue();
        }
        if (v0_6 <= 3) {
            retrofit2.Call v0_3 = ((com.yunke.common.net.request.WeworkMessageTaskBody) com.yunke.util.GsonUtils.a.a(p5.getTaskCompleteBodyJson(), com.yunke.common.net.request.WeworkMessageTaskBody));
            com.yunke.helper.service.TaskTimeoutRetryService$addChattingTaskLog$2 v1_1 = p5.getTaskCompleteBodyJson();
            if (v1_1 != null) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("addChattingTaskLog----json----");
                v2_2.append(v1_1);
                com.yunke.util.j.d(v2_2.toString());
            }
            com.yunke.common.net.d.F().f(v0_3).enqueue(new com.yunke.helper.service.TaskTimeoutRetryService$addChattingTaskLog$2(this, p5));
            return;
        } else {
            com.yunke.util.j.d("---当前数据重试了3次意识，暂时放弃----");
            return;
        }
    }

    public final void c(com.yunke.repository.db.table.TaskTimeoutRetryModel p8)
    {
        String v0_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        String v0_7 = p8.getRetryCount();
        if (v0_7 == null) {
            v0_8 = 0;
        } else {
            v0_8 = v0_7.intValue();
        }
        int v2 = (v0_8 + 1);
        String v0_1 = new StringBuilder();
        v0_1.append("TaskTimeoutRetryService-----repCount");
        v0_1.append(v2);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v1_2 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskTimeoutRetryModel();
        String v3 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "getUser().userId");
        String v4 = p8.getTaskType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4);
        String v5 = p8.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5);
        String v6 = p8.getTaskFriendKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6);
        v1_2.taskTimeoutRetryUpdateRetryCount(v2, v3, v4, v5, v6);
        return;
    }

    public final void d(com.yunke.repository.db.table.TaskTimeoutRetryModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        retrofit2.Call v0_4 = ((com.yunke.common.net.request.TaskCompleteBody) com.yunke.util.GsonUtils.a.a(p5.getTaskCompleteBodyJson(), com.yunke.common.net.request.TaskCompleteBody));
        com.yunke.helper.service.TaskTimeoutRetryService$addTaskLog$2 v1_0 = p5.getTaskCompleteBodyJson();
        if (v1_0 != null) {
            String v2_1 = new StringBuilder();
            v2_1.append("TaskTimeoutRetryService----");
            v2_1.append(v1_0);
            com.yunke.util.j.c("wxz", v2_1.toString());
        }
        com.yunke.common.net.d.with().O0(v0_4).enqueue(new com.yunke.helper.service.TaskTimeoutRetryService$addTaskLog$2(this, p5));
        return;
    }

    protected void onHandleIntent(android.content.Intent p3)
    {
        if (p3 != 0) {
            com.yunke.helper.service.TaskTimeoutRetryService.f(this, 0, 1, 0);
        }
        return;
    }
}
