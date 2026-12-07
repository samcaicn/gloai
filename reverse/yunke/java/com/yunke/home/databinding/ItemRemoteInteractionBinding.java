package com.yunke.home.databinding;
public final class ItemRemoteInteractionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout flDetail;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemRemoteInteractionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, androidx.appcompat.widget.AppCompatTextView p3, androidx.appcompat.widget.AppCompatTextView p4, androidx.appcompat.widget.AppCompatTextView p5)
    {
        this.rootView = p1;
        this.flDetail = p2;
        this.tvDuration = p3;
        this.tvLabel = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.home.databinding.ItemRemoteInteractionBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.fl_detail;
        android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.tvDuration;
            androidx.appcompat.widget.AppCompatTextView v5_0 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvLabel;
                androidx.appcompat.widget.AppCompatTextView v6_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvName;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.ItemRemoteInteractionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemRemoteInteractionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemRemoteInteractionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemRemoteInteractionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemRemoteInteractionBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_remote_interaction, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemRemoteInteractionBinding.bind(v2_1);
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
