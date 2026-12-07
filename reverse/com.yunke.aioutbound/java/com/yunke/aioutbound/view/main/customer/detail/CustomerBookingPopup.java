package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerBookingPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int t;
    public final tt0 s;

    public CustomerBookingPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, tt0 p2)
    {
        super(p1);
        super.s = p2;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_booking;
    }

    public final void k()
    {
        i v0_0 = java.util.Calendar.getInstance();
        int v4_2 = v0_0.get(1);
        android.widget.NumberPicker v10 = this.p(jo3.npYear, v4_2, (v4_2 + 10), v4_2, "年");
        android.widget.NumberPicker v11 = this.p(jo3.npMonth, 1, 12, (v0_0.get(2) + 1), "月");
        android.widget.NumberPicker v12 = this.p(jo3.npDay, 1, 31, v0_0.get(5), "日");
        android.widget.NumberPicker v13 = this.p(jo3.npHour, 0, 23, v0_0.get(11), "时");
        android.widget.NumberPicker v14 = this.p(jo3.npMinute, 0, 59, v0_0.get(12), "分");
        android.view.View v15_6 = new it0;
        v15_6(v10, v11, v12);
        v10.setOnValueChangedListener(v15_6);
        v11.setOnValueChangedListener(v15_6);
        v15_6.onValueChange(v10, 0, 0);
        this.findViewById(jo3.tvCancel).setOnClickListener(new i(this, 25));
        this.findViewById(jo3.tvConfirm).setOnClickListener(new jt0(this, v10, v11, v12, v13, v14));
        return;
    }

    public final android.widget.NumberPicker p(int p1, int p2, int p3, int p4, String p5)
    {
        int v3_4;
        android.view.View v0_1 = this.findViewById(p1);
        android.widget.NumberPicker v1_2 = ((android.widget.NumberPicker) v0_1);
        v1_2.setMinValue(p2);
        v1_2.setMaxValue(p3);
        v1_2.setValue(kotlin.ranges.RangesKt.coerceIn(p4, p2, p3));
        v1_2.setWrapSelectorWheel(0);
        v1_2.setFormatter(new kt0(p5));
        int v3_3 = v1_2.getChildAt(0);
        if (!(v3_3 instanceof android.widget.EditText)) {
            v3_4 = 0;
        } else {
            v3_4 = ((android.widget.EditText) v3_3);
        }
        if (v3_4 != 0) {
            android.text.InputFilter[] v2_1 = new android.text.InputFilter[0];
            v3_4.setFilters(v2_1);
        }
        v1_2.invalidate();
        v0_1.getClass();
        return v1_2;
    }
}
