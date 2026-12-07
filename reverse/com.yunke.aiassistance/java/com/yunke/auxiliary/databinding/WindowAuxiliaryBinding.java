package com.yunke.auxiliary.databinding;
public final class WindowAuxiliaryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout aiContainer;
    public final android.widget.ImageButton ibEdit;
    public final android.widget.ImageView ibHandUp;
    public final pl.droidsonroids.gif.GifImageView ivAiGif;
    public final android.widget.ImageView ivPointsHintIcon;
    public final android.widget.LinearLayout layoutPointsHint;
    public final android.widget.LinearLayout layoutPointsHintInner;
    public final androidx.constraintlayout.widget.ConstraintLayout phoneLine;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout topView;
    public final android.widget.TextView tvCallingTime;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvPointsHint;
    public final android.widget.ImageButton tvTitle;

    private WindowAuxiliaryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, android.widget.ImageButton p3, android.widget.ImageView p4, pl.droidsonroids.gif.GifImageView p5, android.widget.ImageView p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.recyclerview.widget.RecyclerView p10, androidx.constraintlayout.widget.ConstraintLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.ImageButton p16)
    {
        this.rootView = p1;
        this.aiContainer = p2;
        this.ibEdit = p3;
        this.ibHandUp = p4;
        this.ivAiGif = p5;
        this.ivPointsHintIcon = p6;
        this.layoutPointsHint = p7;
        this.layoutPointsHintInner = p8;
        this.phoneLine = p9;
        this.recyclerView = p10;
        this.topView = p11;
        this.tvCallingTime = p12;
        this.tvName = p13;
        this.tvPhone = p14;
        this.tvPointsHint = p15;
        this.tvTitle = p16;
        return;
    }

    public static com.yunke.auxiliary.databinding.WindowAuxiliaryBinding bind(android.view.View p20)
    {
        int v1_0 = com.yunke.auxiliary.R$id.aiContainer;
        android.widget.FrameLayout v5_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.auxiliary.R$id.ibEdit;
            android.widget.ImageButton v6_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.auxiliary.R$id.ibHandUp;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.auxiliary.R$id.ivAiGif;
                    pl.droidsonroids.gif.GifImageView v8_1 = ((pl.droidsonroids.gif.GifImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.auxiliary.R$id.ivPointsHintIcon;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.auxiliary.R$id.layoutPointsHint;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.auxiliary.R$id.layoutPointsHintInner;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.auxiliary.R$id.phoneLine;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.auxiliary.R$id.recyclerView;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.auxiliary.R$id.topView;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.auxiliary.R$id.tvCallingTime;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.auxiliary.R$id.tvName;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.auxiliary.R$id.tvPhone;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.auxiliary.R$id.tvPointsHint;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.auxiliary.R$id.tvTitle;
                                                                android.widget.ImageButton v19_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                                if (v19_1 != null) {
                                                                    return new com.yunke.auxiliary.databinding.WindowAuxiliaryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.auxiliary.databinding.WindowAuxiliaryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.WindowAuxiliaryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.WindowAuxiliaryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.WindowAuxiliaryBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.window_auxiliary, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.WindowAuxiliaryBinding.bind(v2_1);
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
