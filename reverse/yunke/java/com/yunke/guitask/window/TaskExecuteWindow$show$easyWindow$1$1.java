package com.yunke.guitask.window;
public final class TaskExecuteWindow$show$easyWindow$1$1 implements e1.g$b {
    public android.content.BroadcastReceiver a;
    public final synthetic String b;
    public final synthetic String c;
    public final synthetic android.content.Context d;

    public TaskExecuteWindow$show$easyWindow$1$1(String p1, String p2, android.content.Context p3)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        return;
    }

    public static synthetic void f(android.view.View p0)
    {
        com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1.g(p0);
        return;
    }

    public static final void g(android.view.View p2)
    {
        com.yunke.guitask.service.a.a.c(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1$onWindowShow$1$1.INSTANCE);
        return;
    }

    public void a(e1.g p1)
    {
        super.a(p1);
        if (this.a != null) {
            com.yunke.base.YKAppContext.Companion.getContext().unregisterReceiver(this.a);
        }
        return;
    }

    public void b(e1.g p1)
    {
        super.b(p1);
        return;
    }

    public void e(e1.g p6)
    {
        super.e(p6);
        if (p6 != null) {
            ((android.widget.TextView) p6.j(com.yunke.guitask.R$id.tv_stop)).setOnClickListener(new com.yunke.guitask.window.a());
            android.content.IntentFilter v0_1 = ((android.widget.TextView) p6.j(com.yunke.guitask.R$id.iv_execute_log_title));
            int v1_2 = ((android.widget.TextView) p6.j(com.yunke.guitask.R$id.tv_execute_sub_title));
            v0_1.setText(this.b);
            v1_2.setText(this.c);
            com.yunke.base.YKAppContext v6_2 = ((androidx.recyclerview.widget.RecyclerView) p6.j(com.yunke.guitask.R$id.rv_task_execute_log));
            com.yunke.guitask.window.TaskExecuteLogAdapter v2_4 = new com.yunke.guitask.window.TaskExecuteLogAdapter();
            v2_4.setItemAnimation(com.chad.library.adapter4.BaseQuickAdapter$AnimationType.SlideInBottom);
            v6_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.d));
            v6_2.setAdapter(v2_4);
            this.a = new com.yunke.guitask.window.TaskExecuteWindow$show$easyWindow$1$1$a(v0_1, v1_2, v2_4, v6_2);
            androidx.core.content.ContextCompat.registerReceiver(com.yunke.base.YKAppContext.Companion.getContext(), this.a, new android.content.IntentFilter("window.console.ai.update"), 4);
        }
        return;
    }
}
