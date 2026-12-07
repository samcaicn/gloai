package com.yunke.guitask.window;
final class TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1 INSTANCE;

    static TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1()
    {
        com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1.INSTANCE = new com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1();
        return;
    }

    public TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.content.Intent) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.content.Intent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this$startService");
        p1.setAction("com.yunke.guitask.STOP_TASK");
        return;
    }
}
