package com.yunke.auxiliary.databinding;
public final class ActivityAuxiliaryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout aiContainer;
    public final android.widget.ImageButton ibEdit;
    public final android.widget.ImageView ibHandUp;
    public final pl.droidsonroids.gif.GifImageView ivAiGif;
    public final androidx.constraintlayout.widget.ConstraintLayout phoneLine;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout topView;
    public final android.widget.TextView tvCallingTime;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhone;
    public final android.widget.ImageButton tvTitle;

    private ActivityAuxiliaryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, android.widget.ImageButton p3, android.widget.ImageView p4, pl.droidsonroids.gif.GifImageView p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.recyclerview.widget.RecyclerView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.ImageButton p12)
    {
        this.rootView = p1;
        this.aiContainer = p2;
        this.ibEdit = p3;
        this.ibHandUp = p4;
        this.ivAiGif = p5;
        this.phoneLine = p6;
        this.recyclerView = p7;
        this.topView = p8;
        this.tvCallingTime = p9;
        this.tvName = p10;
        this.tvPhone = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.auxiliary.R$id.aiContainer;
        android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.auxiliary.R$id.ibEdit;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.auxiliary.R$id.ibHandUp;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.auxiliary.R$id.ivAiGif;
                    pl.droidsonroids.gif.GifImageView v7_1 = ((pl.droidsonroids.gif.GifImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.auxiliary.R$id.phoneLine;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.auxiliary.R$id.recyclerView;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.auxiliary.R$id.topView;
                                androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.auxiliary.R$id.tvCallingTime;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.auxiliary.R$id.tvName;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.auxiliary.R$id.tvPhone;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.auxiliary.R$id.tvTitle;
                                                android.widget.ImageButton v14_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.activity_auxiliary, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding.bind(v2_1);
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
