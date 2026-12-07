package com.yunke.aioutbound.view.task.create;
public final class ScheduledTimePeriodAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public ScheduledTimePeriodAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding p1, com.yunke.lib_common.listener.OnItemClickListener p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        xy3 v1_1;
        ((vl4) p6).getClass();
        android.widget.ImageButton v0_0 = this.a;
        v0_0.tvStartTime.setText(((vl4) p6).b());
        v0_0.tvEndTime.setText(((vl4) p6).a());
        xy3 v1_0 = this.getBindingAdapter();
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getItemCount();
        }
        xy3 v4_0 = v0_0.ibAction;
        if (p7 != (v1_1 - 1)) {
            v4_0.setImageResource(co3.ic_scheduled_remove);
        } else {
            v4_0.setImageResource(co3.ic_scheduled_add);
        }
        v0_0.tvStartTime.setOnClickListener(new xy3(this, p7, ((vl4) p6), 0));
        v0_0.tvEndTime.setOnClickListener(new xy3(this, p7, ((vl4) p6), 1));
        v0_0.ibAction.setOnClickListener(new xy3(this, p7, ((vl4) p6), 2));
        return;
    }
}
