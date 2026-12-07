package com.yunke.helper.ui.databinding;
public final class ItemAiCustomerProfileHistoryListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clResult;
    public final android.widget.LinearLayout llParent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvOpen;
    public final android.widget.TextView tvResult;
    public final android.widget.TextView tvTime;
    public final android.view.View viewLine;

    private ItemAiCustomerProfileHistoryListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7)
    {
        this.rootView = p1;
        this.clResult = p2;
        this.llParent = p3;
        this.tvOpen = p4;
        this.tvResult = p5;
        this.tvTime = p6;
        this.viewLine = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362591;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362591));
        if (v4_1 != null) {
            v0_0 = 2131363998;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363998));
            if (v5_0 != null) {
                v0_0 = 2131365655;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365655));
                if (v6_1 != null) {
                    v0_0 = 2131365790;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365790));
                    if (v7_1 != null) {
                        v0_0 = 2131366034;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366034));
                        if (v8_1 != null) {
                            v0_0 = 2131366316;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366316);
                            if (v9 != null) {
                                return new com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding v2_1 = p2.inflate(2131559520, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiCustomerProfileHistoryListBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
