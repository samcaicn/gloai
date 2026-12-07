package com.yunke.guitask.window;
public final class TaskExecuteWindow {
    public static final com.yunke.guitask.window.TaskExecuteWindow a;
    public static e1.g b;

    static TaskExecuteWindow()
    {
        com.yunke.guitask.window.TaskExecuteWindow.a = new com.yunke.guitask.window.TaskExecuteWindow();
        return;
    }

    private TaskExecuteWindow()
    {
        return;
    }

    public final void a()
    {
        try {
            int v1_0 = com.yunke.guitask.window.TaskExecuteWindow.b;
        } catch (int v1_1) {
            timber.log.Timber.a.s(v1_1);
            e1.g.i("AI_TASK_WINDOW");
            e1.g.E("AI_TASK_WINDOW");
            com.yunke.guitask.window.TaskExecuteWindow.b = 0;
            return;
        }
        if (v1_0 == 0) {
            e1.g.i("AI_TASK_WINDOW");
            e1.g.E("AI_TASK_WINDOW");
            com.yunke.guitask.window.TaskExecuteWindow.b = 0;
            return;
        } else {
            v1_0.h();
            e1.g.i("AI_TASK_WINDOW");
            e1.g.E("AI_TASK_WINDOW");
            com.yunke.guitask.window.TaskExecuteWindow.b = 0;
            return;
        }
    }

    public final void b()
    {
        try {
            Exception v1_0 = com.yunke.guitask.window.TaskExecuteWindow.b;
        } catch (Exception v1_1) {
            timber.log.Timber.a.s(v1_1);
            return;
        }
        if (v1_0 != null) {
            v1_0.V(8);
            return;
        } else {
            return;
        }
    }

    public final void c()
    {
        try {
            Exception v1_0 = com.yunke.guitask.window.TaskExecuteWindow.b;
        } catch (Exception v1_1) {
            timber.log.Timber.a.s(v1_1);
            return;
        }
        if (v1_0 != null) {
            v1_0.V(0);
            return;
        } else {
            return;
        }
    }

    public final void d(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "subTitle");
        if (com.yunke.guitask.window.TaskExecuteWindow.b == null) {
            Exception v1_8 = p2.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8, "null cannot be cast to non-null type android.app.Application");
            Exception v1_2 = e1.g.a0(((android.app.Application) v1_8));
            v1_2.H(com.yunke.guitask.R$layout.window_task_ai_execute_log);
            v1_2.S("AI_TASK_WINDOW");
            v1_2.L(48);
            v1_2.J();
            v1_2.Q(new com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1(p3, p4, p2));
            com.yunke.guitask.window.TaskExecuteWindow.b = v1_2;
        }
        try {
            Exception v1_4 = com.yunke.guitask.window.TaskExecuteWindow.b;
        } catch (Exception v1_5) {
            timber.log.Timber.a.s(v1_5);
            return;
        }
        if (v1_4 != null) {
            v1_4.Y();
        }
        return;
    }
}
