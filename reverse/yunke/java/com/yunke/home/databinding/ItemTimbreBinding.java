package com.yunke.home.databinding;
public final class ItemTimbreBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibPlay;
    public final android.widget.ImageView ivCheck;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivMore;
    public final android.widget.SeekBar progressBarCustom;
    public final androidx.constraintlayout.widget.ConstraintLayout recordLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.ImageView tvDownload;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvGender;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvType;

    private ItemTimbreBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.SeekBar p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.ImageView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.ibPlay = p2;
        this.ivCheck = p3;
        this.ivHead = p4;
        this.ivMore = p5;
        this.progressBarCustom = p6;
        this.recordLayout = p7;
        this.tvContent = p8;
        this.tvDownload = p9;
        this.tvEndTime = p10;
        this.tvGender = p11;
        this.tvName = p12;
        this.tvStartTime = p13;
        this.tvType = p14;
        return;
    }

    public static com.yunke.home.databinding.ItemTimbreBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.home.R$id.ibPlay;
        android.widget.ImageButton v5_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.ivCheck;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.ivHead;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.ivMore;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.progressBarCustom;
                        android.widget.SeekBar v9_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.recordLayout;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.tvContent;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tvDownload;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tvEndTime;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvGender;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvName;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvStartTime;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvType;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.home.databinding.ItemTimbreBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemTimbreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemTimbreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemTimbreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemTimbreBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_timbre, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemTimbreBinding.bind(v2_1);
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
