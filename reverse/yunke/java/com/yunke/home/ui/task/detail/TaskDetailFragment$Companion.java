package com.yunke.home.ui.task.detail;
public final class TaskDetailFragment$Companion {

    private TaskDetailFragment$Companion()
    {
        return;
    }

    public synthetic TaskDetailFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.task.detail.TaskDetailFragment newInstance(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        com.yunke.home.ui.task.detail.TaskDetailFragment v2_1 = new com.yunke.home.ui.task.detail.TaskDetailFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("task_id", p3);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
