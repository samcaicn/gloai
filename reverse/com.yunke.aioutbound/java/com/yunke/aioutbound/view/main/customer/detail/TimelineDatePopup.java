package com.yunke.aioutbound.view.main.customer.detail;
public final class TimelineDatePopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int u;
    public final qh s;
    public final st0 t;

    public TimelineDatePopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, qh p2, st0 p3)
    {
        super(p1);
        super.s = p2;
        super.t = p3;
        return;
    }

    public static final void p(com.yunke.aioutbound.view.main.customer.detail.MonthRangeView p1, android.widget.TextView p2, java.time.YearMonth p3)
    {
        p1.setMonth(p3);
        String v1_3 = p3.getYear();
        int v3_1 = p3.getMonthValue();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v1_3);
        v0_1.append("年");
        v0_1.append(v3_1);
        v0_1.append("月");
        p2.setText(v0_1.toString());
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_timeline_date;
    }

    public final void k()
    {
        android.view.View v0_7 = ((android.widget.TextView) this.findViewById(jo3.tvMonth));
        com.yunke.aioutbound.view.main.customer.detail.MonthRangeView v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.MonthRangeView) this.findViewById(jo3.monthView));
        dt1 v2_1 = ((android.widget.TextView) this.findViewById(jo3.tvCancel));
        int v3_0 = java.time.YearMonth.now();
        v3_0.getClass();
        com.yunke.aioutbound.view.main.customer.detail.TimelineDatePopup.p(v1_2, v0_7, v3_0);
        v1_2.setOnSwipe(new u(24, v1_2, v0_7));
        v1_2.setOnRangeChange(new me4(v2_1, 4));
        v2_1.setOnClickListener(new n9(v1_2, v2_1, this, 8));
        this.findViewById(jo3.tvConfirm).setOnClickListener(new dt1(19, v1_2, this));
        return;
    }
}
