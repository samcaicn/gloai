package com.yunke.helper.ui.databinding;
public final class ItemWindowWwSessionRecordCustomerBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.widget.RoundCornerImageView ivCustomerHead;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCustomerName;
    public final android.widget.TextView tvDescribe;
    public final android.widget.TextView tvSessionRecordCustomer;

    private ItemWindowWwSessionRecordCustomerBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.widget.RoundCornerImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivCustomerHead = p2;
        this.tvCustomerName = p3;
        this.tvDescribe = p4;
        this.tvSessionRecordCustomer = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363528;
        com.yunke.helper.widget.RoundCornerImageView v4_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363528));
        if (v4_1 != null) {
            v0_0 = 2131365265;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365265));
            if (v5_0 != null) {
                v0_0 = 2131365281;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365281));
                if (v6_1 != null) {
                    v0_0 = 2131365867;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365867));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding v2_1 = p2.inflate(2131559750, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordCustomerBinding.bind(v2_1);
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
