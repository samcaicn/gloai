package com.yunke.home.databinding;
public final class ItemDigitalPersonBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivChoose;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    public final androidx.appcompat.widget.AppCompatImageView ivPlay;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContainer;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvCarousel;
    public final androidx.appcompat.widget.AppCompatTextView tvCarouselProgress;
    public final androidx.appcompat.widget.AppCompatTextView tvCreateTime;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveStatus;
    public final androidx.appcompat.widget.AppCompatTextView tvScriptTitle;

    private ItemDigitalPersonBinding(android.widget.FrameLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8, androidx.appcompat.widget.AppCompatTextView p9, androidx.appcompat.widget.AppCompatTextView p10)
    {
        this.rootView = p1;
        this.ivChoose = p2;
        this.ivCover = p3;
        this.ivPlay = p4;
        this.layoutContainer = p5;
        this.tvCarousel = p6;
        this.tvCarouselProgress = p7;
        this.tvCreateTime = p8;
        this.tvLiveStatus = p9;
        this.tvScriptTitle = p10;
        return;
    }

    public static com.yunke.home.databinding.ItemDigitalPersonBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.ivChoose;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_cover;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivPlay;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.layoutContainer;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvCarousel;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvCarouselProgress;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvCreateTime;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvLiveStatus;
                                    androidx.appcompat.widget.AppCompatTextView v11_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvScriptTitle;
                                        androidx.appcompat.widget.AppCompatTextView v12_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.ItemDigitalPersonBinding(((android.widget.FrameLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemDigitalPersonBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemDigitalPersonBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemDigitalPersonBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemDigitalPersonBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_digital_person, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemDigitalPersonBinding.bind(v2_1);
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
