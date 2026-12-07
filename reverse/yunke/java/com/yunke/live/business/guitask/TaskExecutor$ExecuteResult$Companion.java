package com.yunke.live.business.guitask;
public final class TaskExecutor$ExecuteResult$Companion {

    private TaskExecutor$ExecuteResult$Companion()
    {
        return;
    }

    public synthetic TaskExecutor$ExecuteResult$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.live.business.guitask.TaskExecutor$ExecuteResult failure(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "errorMessage");
        return new com.yunke.live.business.guitask.TaskExecutor$ExecuteResult(0, 0, p7, 2, 0);
    }

    public final com.yunke.live.business.guitask.TaskExecutor$ExecuteResult success(com.yunke.guitask.service.TaskResult p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskResult");
        return new com.yunke.live.business.guitask.TaskExecutor$ExecuteResult(1, p7, 0, 4, 0);
    }
}
