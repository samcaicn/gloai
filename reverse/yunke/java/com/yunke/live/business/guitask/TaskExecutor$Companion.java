package com.yunke.live.business.guitask;
public final class TaskExecutor$Companion {

    private TaskExecutor$Companion()
    {
        return;
    }

    public synthetic TaskExecutor$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.live.business.guitask.TaskExecutor getInstance()
    {
        com.yunke.live.business.guitask.TaskExecutor v0_0 = com.yunke.live.business.guitask.TaskExecutor.b();
        if (v0_0 != null) {
            return v0_0;
        } else {
            try {
                com.yunke.live.business.guitask.TaskExecutor v0_1 = com.yunke.live.business.guitask.TaskExecutor.b();
            } catch (com.yunke.live.business.guitask.TaskExecutor v0_2) {
                throw v0_2;
            }
            if (v0_1 == null) {
                v0_1 = new com.yunke.live.business.guitask.TaskExecutor(0);
                com.yunke.live.business.guitask.TaskExecutor.c(v0_1);
            }
            return v0_1;
        }
    }
}
