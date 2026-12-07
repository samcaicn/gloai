package com.yunke.helper.ui.task;
final class TaskDataUtils$startWakeUpTask$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic boolean a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic java.util.List c;

    TaskDataUtils$startWakeUpTask$1(boolean p1, com.yunke.common.net.entity.TaskEntity p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (!this.a) {
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
        }
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$startWakeUpTask$1$1(this.b, this.c, this.a, 0), "唤醒发消息");
        return;
    }
}
