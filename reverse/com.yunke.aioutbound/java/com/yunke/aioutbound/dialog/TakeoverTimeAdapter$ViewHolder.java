package com.yunke.aioutbound.dialog;
public final class TakeoverTimeAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTakeoverTimeBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public TakeoverTimeAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTakeoverTimeBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        int v2_3;
        ((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getClass();
        android.widget.TextView v0_0 = this.a;
        v0_0.tvStartTime.setText(((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getStartTime());
        v0_0.tvEndTime.setText(((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getEndTime());
        lh4 v1_0 = v0_0.tvWeek;
        if (((java.util.Collection) ((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getWeekdays()).isEmpty()) {
            v2_3 = "选择";
        } else {
            if (((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getWeekdays().size() <= 1) {
                v2_3 = com.yunke.lib_common.util.DateUtil.INSTANCE.getWeekText(((Number) ((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getWeekdays().get(0)).intValue());
            } else {
                v2_3 = a65.a(com.yunke.lib_common.util.DateUtil.INSTANCE.getWeekText(((Number) ((com.yunke.module_api.bean.TakeoverPeriodBean) p7).getWeekdays().get(0)).intValue()), "...");
            }
        }
        v1_0.setText(v2_3);
        lh4 v1_2 = v0_0.ibClose;
        if (v1_2 != null) {
            v1_2.setOnClickListener(new lh4(this, p8, ((com.yunke.module_api.bean.TakeoverPeriodBean) p7), 0));
        }
        lh4 v1_3 = v0_0.tvEndTime;
        if (v1_3 != null) {
            v1_3.setOnClickListener(new lh4(this, p8, ((com.yunke.module_api.bean.TakeoverPeriodBean) p7), 1));
        }
        lh4 v1_4 = v0_0.tvStartTime;
        if (v1_4 != null) {
            v1_4.setOnClickListener(new lh4(this, p8, ((com.yunke.module_api.bean.TakeoverPeriodBean) p7), 2));
        }
        android.widget.TextView v0_1 = v0_0.tvWeek;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new lh4(this, p8, ((com.yunke.module_api.bean.TakeoverPeriodBean) p7), 3));
        }
        return;
    }
}
