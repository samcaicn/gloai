package com.yunke.helper.ui.databinding;
public final class ItemTaskBatchBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView image;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvStatistics;

    private ItemTaskBatchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.image = p3;
        this.tvDesc = p4;
        this.tvStatistics = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskBatchBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362703;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362703));
        if (v4_1 != null) {
            v0_0 = 2131363351;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363351));
            if (v5_0 != null) {
                v0_0 = 2131365280;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365280));
                if (v6_1 != null) {
                    v0_0 = 2131365942;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365942));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemTaskBatchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskBatchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskBatchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskBatchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskBatchBinding v2_1 = p2.inflate(2131559704, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskBatchBinding.bind(v2_1);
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
