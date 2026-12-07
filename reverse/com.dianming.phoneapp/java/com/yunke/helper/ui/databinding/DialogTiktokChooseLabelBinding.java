package com.yunke.helper.ui.databinding;
public final class DialogTiktokChooseLabelBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout fRv;
    public final android.widget.ImageView ivClosed;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvTitle;

    private DialogTiktokChooseLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.fRv = p2;
        this.ivClosed = p3;
        this.rv = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363177;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363177));
        if (v4_1 != null) {
            v0_0 = 2131363491;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363491));
            if (v5_0 != null) {
                v0_0 = 2131364389;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364389));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366050));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding v2_1 = p2.inflate(2131559143, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogTiktokChooseLabelBinding.bind(v2_1);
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
