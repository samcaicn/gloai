package com.yunke.rpa.business.newinteraction.model;
public final class TaskExecuteResult {
    private final com.yunke.rpa.business.newinteraction.model.InteractionTask interactionTask;
    private final boolean isSuccess;

    public TaskExecuteResult(com.yunke.rpa.business.newinteraction.model.InteractionTask p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactionTask");
        this.interactionTask = p2;
        this.isSuccess = p3;
        return;
    }

    public final com.yunke.rpa.business.newinteraction.model.InteractionTask getInteractionTask()
    {
        return this.interactionTask;
    }

    public final boolean isSuccess()
    {
        return this.isSuccess;
    }
}
