package com.yunke.helper.ui;
public final class WindowLatestTask$setListener$2$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WindowLatestTask a;

    WindowLatestTask$setListener$2$1(com.yunke.helper.ui.WindowLatestTask p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.ui.WindowLatestTask.d(this.a);
        com.yunke.helper.util.f.a("任务异常！");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.ui.WindowLatestTask.d(this.a);
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        com.yunke.helper.ui.WindowLatestTask.d(this.a);
        if ((p5 == null) || (p5.getData() == null)) {
            com.yunke.helper.ui.WindowLatestTask.e(this.a, 0);
            android.widget.Toast v5_1 = com.yunke.util.GsonUtils.a.d(p5);
            String v0_2 = new StringBuilder();
            v0_2.append("---任务详情异常啊---");
            v0_2.append(v5_1);
            com.yunke.util.j.d(v0_2.toString());
            com.yunke.helper.util.f.a("任务异常！");
            return;
        } else {
            boolean v1_1 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.TaskEntity) v1_1).getTaskStatus(), "3")) {
                boolean v1_5 = p5.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.TaskEntity) v1_5).getTaskStatus(), "6")) {
                    android.widget.Toast v5_4 = p5.getData();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                    com.yunke.helper.ui.task.TaskDataUtils.a.a0(((com.yunke.common.net.entity.TaskEntity) v5_4), 1);
                    return;
                }
            }
            com.yunke.helper.ui.WindowLatestTask.e(this.a, 0);
            com.yunke.helper.ui.WindowLatestTask.d(this.a);
            if (this.a.getMContext() != null) {
                android.widget.Toast.makeText(this.a.getContext(), "任务已过期！", 1).show();
            }
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
