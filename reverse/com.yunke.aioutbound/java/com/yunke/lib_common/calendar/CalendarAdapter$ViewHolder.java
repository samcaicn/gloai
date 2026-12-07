package com.yunke.lib_common.calendar;
public final class CalendarAdapter$ViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;
    private final android.view.ViewGroup parent;
    private final com.yunke.lib_common.databinding.ItemCalendarBinding viewBinding;

    public CalendarAdapter$ViewHolder(android.view.ViewGroup p2, com.yunke.lib_common.databinding.ItemCalendarBinding p3, com.yunke.lib_common.listener.OnItemClickListener p4)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        super(p3.getRoot());
        super.parent = p2;
        super.viewBinding = p3;
        super.mListener = p4;
        return;
    }

    public static synthetic void a(com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder p0, int p1, com.yunke.lib_common.calendar.CalendarBean p2, android.view.View p3)
    {
        com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder.bindData$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void bindData$lambda$0(com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder p0, int p1, com.yunke.lib_common.calendar.CalendarBean p2, android.view.View p3)
    {
        p3 = p0.mListener;
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = p0.viewBinding.getRoot();
        v0_2.getClass();
        p3.onItemClick(v0_2, p1, p2);
        return;
    }

    public final void bindData(com.yunke.lib_common.calendar.CalendarBean p4, int p5)
    {
        p4.getClass();
        this.viewBinding.tvDate.setText(p4.getDate());
        this.viewBinding.tvDateCN.setText(p4.getDateCN());
        android.graphics.drawable.Drawable v1_0 = this.viewBinding;
        if (!p4.isSelect()) {
            v1_0.tvDate.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.app_title_color));
            this.viewBinding.tvDateCN.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.app_title_color_64));
            android.graphics.drawable.Drawable v1_7 = this.viewBinding;
            if (!p4.isInterval()) {
                v1_7.getRoot().setBackground(this.parent.getContext().getDrawable(com.yunke.lib_common.R$drawable.shape_calendar_bt_bg_n));
            } else {
                v1_7.getRoot().setBackground(this.parent.getContext().getDrawable(com.yunke.lib_common.R$drawable.shape_calendar_bt_bg_in));
            }
        } else {
            v1_0.tvDate.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.white));
            this.viewBinding.tvDateCN.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.white_78));
            this.viewBinding.getRoot().setBackground(this.parent.getContext().getDrawable(com.yunke.lib_common.R$drawable.shape_calendar_bt_bg_p));
        }
        this.viewBinding.getRoot().setOnClickListener(new n(this, p5, p4, 4));
        return;
    }
}
