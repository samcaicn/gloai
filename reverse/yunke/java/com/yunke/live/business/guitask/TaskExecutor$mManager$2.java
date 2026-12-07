package com.yunke.live.business.guitask;
final class TaskExecutor$mManager$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.live.business.guitask.TaskExecutor$mManager$2 INSTANCE;

    static TaskExecutor$mManager$2()
    {
        com.yunke.live.business.guitask.TaskExecutor$mManager$2.INSTANCE = new com.yunke.live.business.guitask.TaskExecutor$mManager$2();
        return;
    }

    public TaskExecutor$mManager$2()
    {
        super(0);
        return;
    }

    public final com.yunke.live.business.guitask.GuiTaskServiceManager invoke()
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager v1_1 = com.yunke.live.business.guitask.GuiTaskServiceManager.Companion.getInstance();
        v1_1.v(com.yunke.base.YKAppContext.Companion.getContext());
        return v1_1;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
