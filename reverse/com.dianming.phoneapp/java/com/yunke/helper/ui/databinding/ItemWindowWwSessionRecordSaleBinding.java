package com.yunke.helper.ui.databinding;
public final class ItemWindowWwSessionRecordSaleBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.widget.RoundCornerImageView ivSaleHead;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDescribe;
    public final android.widget.TextView tvReadState;
    public final android.widget.TextView tvSaleName;
    public final android.widget.TextView tvSessionRecordSale;

    private ItemWindowWwSessionRecordSaleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.widget.RoundCornerImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivSaleHead = p2;
        this.tvDescribe = p3;
        this.tvReadState = p4;
        this.tvSaleName = p5;
        this.tvSessionRecordSale = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363732;
        com.yunke.helper.widget.RoundCornerImageView v4_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363732));
        if (v4_1 != null) {
            v0_0 = 2131365281;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365281));
            if (v5_0 != null) {
                v0_0 = 2131365741;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365741));
                if (v6_1 != null) {
                    v0_0 = 2131365811;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365811));
                    if (v7_1 != null) {
                        v0_0 = 2131365868;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365868));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding v2_1 = p2.inflate(2131559751, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWindowWwSessionRecordSaleBinding.bind(v2_1);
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
