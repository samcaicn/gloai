package com.yunke.helper.ui.databinding;
public final class ItemHomeAiHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clRightContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBalance;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvCountCentered;
    public final android.widget.TextView tvData;
    public final android.widget.TextView tvName;

    private ItemHomeAiHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clRightContainer = p2;
        this.tvBalance = p3;
        this.tvCount = p4;
        this.tvCountCentered = p5;
        this.tvData = p6;
        this.tvName = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362595;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362595));
        if (v4_1 != null) {
            v0_0 = 2131365079;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365079));
            if (v5_0 != null) {
                v0_0 = 2131365225;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365225));
                if (v6_1 != null) {
                    v0_0 = 2131365231;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365231));
                    if (v7_1 != null) {
                        v0_0 = 2131365266;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365266));
                        if (v8_1 != null) {
                            v0_0 = 2131365595;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365595));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding v2_1 = p2.inflate(2131559600, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeAiHistoryBinding.bind(v2_1);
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
