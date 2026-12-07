package com.yunke.home.model.request;
public final class GetTaskDetailRequest {
    private final String taskId;

    public GetTaskDetailRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.taskId = p2;
        return;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }
}
