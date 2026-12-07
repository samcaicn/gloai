package com.yunke.helper.script;
public final class TaskScript {
    public static final com.yunke.helper.script.TaskScript a;
    private static java.util.concurrent.ExecutorService b;
    public static final int c;

    static TaskScript()
    {
        com.yunke.helper.script.TaskScript.a = new com.yunke.helper.script.TaskScript();
        com.yunke.helper.script.TaskScript.b = java.util.concurrent.Executors.newFixedThreadPool(1);
        com.yunke.helper.script.TaskScript.c = 8;
        return;
    }

    private TaskScript()
    {
        return;
    }

    public static synthetic Object a(String p0, kotlin.jvm.functions.Function0 p1)
    {
        return com.yunke.helper.script.TaskScript.d(p0, p1);
    }

    private static final Object d(String p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$method");
        StringBuilder v0_6 = new StringBuilder();
        v0_6.append("Executing method for tag=");
        v0_6.append(p3);
        com.yunke.util.j.c("TaskScript", v0_6.toString());
        Object v4_1 = p4.invoke();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("Method execution completed for tag=");
        v0_3.append(p3);
        v0_3.append(" with result: ");
        v0_3.append(v4_1);
        com.yunke.util.j.c("TaskScript", v0_3.toString());
        return v4_1;
    }

    public final Boolean b(kotlin.jvm.functions.Function0 p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        return ((Boolean) this.c(p2, p3));
    }

    public final Object c(kotlin.jvm.functions.Function0 p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tag");
        com.yunke.helper.script.TaskScript.b = java.util.concurrent.Executors.newFixedThreadPool(1);
        com.yunke.helper.task.TaskId.get().mCurrentId = 0;
        String v0_2 = new StringBuilder();
        v0_2.append("Task started with tag=");
        v0_2.append(p5);
        com.yunke.util.j.c("TaskScript", v0_2.toString());
        com.yunke.helper.ui.windows.Windows.a.g0(p5, 0);
        com.yunke.helper.task.data.z0.h();
        com.yunke.helper.script.Script.a.R(0);
        try {
            int v4_1 = com.yunke.helper.script.TaskScript.b.submit(new com.yunke.helper.script.e(p5, p4));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "executors.submit(Callabl…    result\n            })");
            int v4_2 = v4_1.get();
            StringBuilder v5_3 = com.yunke.util.GsonUtils.a.d(v4_2);
            String v0_9 = new StringBuilder();
            v0_9.append("Script run 任务完成: ");
            v0_9.append(v5_3);
            com.yunke.util.j.c("TaskScript", v0_9.toString());
            this.f();
            return v4_2;
        } catch (int v4_3) {
            int v4_4 = v4_3.getMessage();
            StringBuilder v5_6 = new StringBuilder();
            v5_6.append("Script run 发生错误: ");
            v5_6.append(v4_4);
            com.yunke.util.j.c("TaskScript", v5_6.toString());
            this.f();
            return 0;
        } catch (int v4_7) {
            this.f();
            throw v4_7;
        }
    }

    public final String e(kotlin.jvm.functions.Function0 p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        return ((String) this.c(p2, p3));
    }

    public final void f()
    {
        try {
            com.yunke.util.j.c("TaskScript", "Script run 任务结束");
            com.hjq.window.n.m("task_execute_log");
            com.hjq.window.n.J("task_execute_log");
            com.hjq.window.n.m("task_execute_suspend");
            com.hjq.window.n.J("task_execute_suspend");
            com.hjq.window.n.m("script_task_cancel");
            com.hjq.window.n.J("script_task_cancel");
            com.yunke.helper.script.TaskScript.b.shutdownNow();
            com.yunke.helper.script.TaskScript.b.awaitTermination(100, java.util.concurrent.TimeUnit.MILLISECONDS);
            com.yunke.util.j.c("TaskScript", "Script run 任务强制结束");
            return;
        } catch (String v0_4) {
            String v0_5 = v0_4.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("Script run error=");
            v1_3.append(v0_5);
            com.yunke.util.j.c("TaskScript", v1_3.toString());
            return;
        }
    }
}
