package com.yunke.guitask.window;
public final class TaskExecuteLogAdapter extends com.chad.library.adapter4.BaseQuickAdapter {

    public TaskExecuteLogAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public void m(com.yunke.guitask.window.TaskExecuteLogAdapter$VH p1, int p2, com.yunke.guitask.window.TaskExecuteLogModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "holder");
        if (p3 != null) {
            p1.a().tvTaskExecuteLog.setText(p3.getMsg());
            android.widget.TextView v0_1 = p3.getType();
            if (v0_1 == null) {
                p1.a().tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#999999"));
                return;
            } else {
                if (v0_1 == 1) {
                    p1.a().tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#54CEE3"));
                    return;
                } else {
                    if (v0_1 == 2) {
                        p1.a().tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#2DD5B1"));
                        return;
                    } else {
                        if (v0_1 == 3) {
                            p1.a().tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#F8DA3F"));
                            return;
                        } else {
                            if (v0_1 == 4) {
                                p1.a().tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#F2808E"));
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public com.yunke.guitask.window.TaskExecuteLogAdapter$VH n(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.guitask.window.TaskExecuteLogAdapter$VH v0_2 = new com.yunke.guitask.window.TaskExecuteLogAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.m(((com.yunke.guitask.window.TaskExecuteLogAdapter$VH) p1), p2, ((com.yunke.guitask.window.TaskExecuteLogModel) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.n(p1, p2, p3);
    }
}
