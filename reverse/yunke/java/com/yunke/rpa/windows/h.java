package com.yunke.rpa.windows;
public final class h implements e1.g$b {
    public com.yunke.rpa.windows.g a;
    public final synthetic String b;
    public final synthetic com.yunke.base.YKAppContext c;

    public h(String p1, com.yunke.base.YKAppContext p2)
    {
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void a(e1.g p1)
    {
        super.a(p1);
        if (this.a != null) {
            com.yunke.base.YKAppContext.Companion.getContext().unregisterReceiver(this.a);
        }
        return;
    }

    public final void e(e1.g p5)
    {
        super.e(p5);
        if (p5 != null) {
            android.content.IntentFilter v0_4 = ((android.widget.TextView) p5.j(com.yunke.live.R$id.iv_execute_log_title));
            v0_4.setText(this.b);
            com.yunke.base.YKAppContext v5_2 = ((androidx.recyclerview.widget.RecyclerView) p5.j(com.yunke.live.R$id.rv_task_execute_log));
            String v1_1 = new com.yunke.rpa.windows.v();
            v1_1.setItemAnimation(com.chad.library.adapter4.BaseQuickAdapter$AnimationType.SlideInBottom);
            v5_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.c));
            v5_2.setAdapter(v1_1);
            this.a = new com.yunke.rpa.windows.g(v0_4, v1_1, v5_2);
            com.yunke.base.YKAppContext.Companion.getContext().registerReceiver(this.a, new android.content.IntentFilter("window.console.log.update"));
        }
        return;
    }
}
