package com.yunke.helper.ui.databinding;
public final class ItemHomeAddressBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAddLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final com.yunke.view.ImageOverlapView.PileLayout pileLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAddLabel;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvLabelName;

    private ItemHomeAddressBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.view.ImageOverlapView.PileLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clAddLabel = p2;
        this.clLabel = p3;
        this.pileLayout = p4;
        this.tvAddLabel = p5;
        this.tvCount = p6;
        this.tvLabelName = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAddressBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362213;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362213));
        if (v4_1 != null) {
            v0_0 = 2131362451;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362451));
            if (v5_0 != null) {
                v0_0 = 2131364249;
                com.yunke.view.ImageOverlapView.PileLayout v6_1 = ((com.yunke.view.ImageOverlapView.PileLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364249));
                if (v6_1 != null) {
                    v0_0 = 2131364985;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364985));
                    if (v7_1 != null) {
                        v0_0 = 2131365225;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365225));
                        if (v8_1 != null) {
                            v0_0 = 2131365449;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365449));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemHomeAddressBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAddressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeAddressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAddressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeAddressBinding v2_1 = p2.inflate(2131559597, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeAddressBinding.bind(v2_1);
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
