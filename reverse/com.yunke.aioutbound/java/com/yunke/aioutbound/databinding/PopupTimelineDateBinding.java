package com.yunke.aioutbound.databinding;
public final class PopupTimelineDateBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout layoutWeek;
    public final com.yunke.aioutbound.view.main.customer.detail.MonthRangeView monthView;
    public final android.widget.RelativeLayout rlMonth;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvMonth;

    private PopupTimelineDateBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, com.yunke.aioutbound.view.main.customer.detail.MonthRangeView p3, android.widget.RelativeLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.layoutWeek = p2;
        this.monthView = p3;
        this.rlMonth = p4;
        this.tvCancel = p5;
        this.tvConfirm = p6;
        this.tvMonth = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupTimelineDateBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.layoutWeek;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.monthView;
            com.yunke.aioutbound.view.main.customer.detail.MonthRangeView v5_0 = ((com.yunke.aioutbound.view.main.customer.detail.MonthRangeView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.rlMonth;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvCancel;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvConfirm;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvMonth;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.PopupTimelineDateBinding(((android.widget.RelativeLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupTimelineDateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupTimelineDateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupTimelineDateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupTimelineDateBinding v2_1 = p2.inflate(ap3.popup_timeline_date, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupTimelineDateBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
