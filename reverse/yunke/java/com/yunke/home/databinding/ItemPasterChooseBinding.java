package com.yunke.home.databinding;
public final class ItemPasterChooseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbGroupSelect;
    public final android.widget.CheckBox cbPasterSelect;
    public final androidx.appcompat.widget.AppCompatImageView ivGroupIcon;
    public final androidx.appcompat.widget.AppCompatImageView ivMore;
    public final androidx.appcompat.widget.AppCompatImageView ivPasterIcon;
    public final androidx.appcompat.widget.AppCompatImageView ivPasterThumbnail;
    public final androidx.appcompat.widget.AppCompatImageView ivPreview;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutPaster;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupName;
    public final androidx.appcompat.widget.AppCompatTextView tvPasterInfo;
    public final androidx.appcompat.widget.AppCompatTextView tvPasterName;

    private ItemPasterChooseBinding(android.widget.FrameLayout p1, android.widget.CheckBox p2, android.widget.CheckBox p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatImageView p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatImageView p7, androidx.appcompat.widget.AppCompatImageView p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, androidx.appcompat.widget.AppCompatTextView p11, androidx.appcompat.widget.AppCompatTextView p12, androidx.appcompat.widget.AppCompatTextView p13, androidx.appcompat.widget.AppCompatTextView p14)
    {
        this.rootView = p1;
        this.cbGroupSelect = p2;
        this.cbPasterSelect = p3;
        this.ivGroupIcon = p4;
        this.ivMore = p5;
        this.ivPasterIcon = p6;
        this.ivPasterThumbnail = p7;
        this.ivPreview = p8;
        this.layoutGroup = p9;
        this.layoutPaster = p10;
        this.tvGroupDesc = p11;
        this.tvGroupName = p12;
        this.tvPasterInfo = p13;
        this.tvPasterName = p14;
        return;
    }

    public static com.yunke.home.databinding.ItemPasterChooseBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.home.R$id.cbGroupSelect;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cbPasterSelect;
            android.widget.CheckBox v6_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.ivGroupIcon;
                androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.ivMore;
                    androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ivPasterIcon;
                        androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivPasterThumbnail;
                            androidx.appcompat.widget.AppCompatImageView v10_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivPreview;
                                androidx.appcompat.widget.AppCompatImageView v11_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.layoutGroup;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.layoutPaster;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvGroupDesc;
                                            androidx.appcompat.widget.AppCompatTextView v14_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvGroupName;
                                                androidx.appcompat.widget.AppCompatTextView v15_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvPasterInfo;
                                                    androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvPasterName;
                                                        androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.home.databinding.ItemPasterChooseBinding(((android.widget.FrameLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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

    public static com.yunke.home.databinding.ItemPasterChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemPasterChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemPasterChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemPasterChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_paster_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemPasterChooseBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
