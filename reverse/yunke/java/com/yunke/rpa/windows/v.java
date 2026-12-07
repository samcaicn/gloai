package com.yunke.rpa.windows;
public final class v extends com.chad.library.adapter4.BaseQuickAdapter {

    public v()
    {
        super(0, 1, 0);
        return;
    }

    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(((com.yunke.rpa.windows.u) p1), "holder");
        if (((com.yunke.rpa.windows.TaskExecuteLogModel) p3) != null) {
            ((com.yunke.rpa.windows.u) p1).a.tvTaskExecuteLog.setText(((com.yunke.rpa.windows.TaskExecuteLogModel) p3).getMsg());
            android.widget.TextView v0_0 = ((com.yunke.rpa.windows.TaskExecuteLogModel) p3).getType();
            if (v0_0 == null) {
                ((com.yunke.rpa.windows.u) p1).a.tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#999999"));
                return;
            } else {
                if (v0_0 == 2) {
                    ((com.yunke.rpa.windows.u) p1).a.tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#2DD5B1"));
                    return;
                } else {
                    if (v0_0 == 4) {
                        ((com.yunke.rpa.windows.u) p1).a.tvTaskExecuteLog.setTextColor(android.graphics.Color.parseColor("#F2808E"));
                        return;
                    }
                }
            }
        }
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.rpa.windows.u v0_2 = new com.yunke.rpa.windows.u;
        v0_2(p2);
        return v0_2;
    }
}
