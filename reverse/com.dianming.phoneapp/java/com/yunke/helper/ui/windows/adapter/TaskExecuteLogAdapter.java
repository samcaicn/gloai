package com.yunke.helper.ui.windows.adapter;
public final class TaskExecuteLogAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static TaskExecuteLogAdapter()
    {
        return;
    }

    public TaskExecuteLogAdapter()
    {
        super(2131559711, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.repository.model.TaskExecuteLogModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        android.widget.TextView v2_2 = ((android.widget.TextView) p2.getView(2131365976));
        v2_2.setText(p3.getMsg());
        int v3_1 = p3.getType();
        if (v3_1 == 0) {
            v2_2.setTextColor(android.graphics.Color.parseColor("#999999"));
            return;
        } else {
            if (v3_1 == 2) {
                v2_2.setTextColor(android.graphics.Color.parseColor("#2DD5B1"));
                return;
            } else {
                if (v3_1 == 4) {
                    v2_2.setTextColor(android.graphics.Color.parseColor("#F2808E"));
                    return;
                } else {
                    if (v3_1 == 5) {
                        v2_2.setTextColor(android.graphics.Color.parseColor("#ccFFFFFF"));
                        v2_2.setTextSize(1096286208);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.TaskExecuteLogModel) p2));
        return;
    }
}
