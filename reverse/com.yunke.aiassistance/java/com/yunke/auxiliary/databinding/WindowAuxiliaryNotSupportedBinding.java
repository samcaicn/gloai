package com.yunke.auxiliary.databinding;
public final class WindowAuxiliaryNotSupportedBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivNoSupport;
    public final androidx.constraintlayout.widget.ConstraintLayout noSupportContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ImageButton tvBackTitle;
    public final android.widget.TextView tvNoSupportTitle;

    private WindowAuxiliaryNotSupportedBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageButton p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivNoSupport = p2;
        this.noSupportContainer = p3;
        this.tvBackTitle = p4;
        this.tvNoSupportTitle = p5;
        return;
    }

    public static com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.auxiliary.R$id.ivNoSupport;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.auxiliary.R$id.noSupportContainer;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.auxiliary.R$id.tvBackTitle;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.auxiliary.R$id.tvNoSupportTitle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.window_auxiliary_not_supported, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding.bind(v2_1);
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
