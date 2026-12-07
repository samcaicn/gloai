package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$2$1(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "time");
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).updateStartTime(p2);
        if ((com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getEndTime().length() > 0) && (com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getEndTime().compareTo(p2) <= 0)) {
            com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).updateEndTime("");
        }
        return;
    }
}
