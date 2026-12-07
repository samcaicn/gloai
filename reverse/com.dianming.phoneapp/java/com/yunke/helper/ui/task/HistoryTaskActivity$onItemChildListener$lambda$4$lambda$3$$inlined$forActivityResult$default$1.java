package com.yunke.helper.ui.task;
public final class HistoryTaskActivity$onItemChildListener$lambda$4$lambda$3$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.task.HistoryTaskActivity a;
    final synthetic com.yunke.helper.entity.TaskMultiEntity b;

    public HistoryTaskActivity$onItemChildListener$lambda$4$lambda$3$$inlined$forActivityResult$default$1(com.yunke.helper.ui.task.HistoryTaskActivity p1, com.yunke.helper.entity.TaskMultiEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p8)
    {
        String v8_6;
        String v8_1 = p8.getData();
        if (v8_1 == null) {
            v8_6 = 0;
        } else {
            v8_6 = Integer.valueOf(v8_1.getIntExtra("resultCode", 0));
        }
        if ((v8_6 == null) || (v8_6.intValue() != -1)) {
            com.yunke.util.LogUtils.a.c("当前没有开启权限");
            return;
        } else {
            com.yunke.helper.ui.task.HistoryTaskActivity v2 = this.a;
            com.yunke.common.net.entity.TaskEntity v3 = this.b.getTaskEntity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "it.taskEntity");
            com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, v2, v3, 0, 4, 0);
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
