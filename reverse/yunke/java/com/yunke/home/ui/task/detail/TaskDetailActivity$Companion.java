package com.yunke.home.ui.task.detail;
public final class TaskDetailActivity$Companion {

    private TaskDetailActivity$Companion()
    {
        return;
    }

    public synthetic TaskDetailActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void to(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2();
        v1_2.setClass(p2, com.yunke.home.ui.task.detail.TaskDetailActivity);
        v1_2.putExtra("task_id", p3);
        p2.startActivity(v1_2);
        return;
    }
}
