package com.yunke.home.databinding;
public final class ItemChooseDigitalPersonBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivChoose;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    public final androidx.appcompat.widget.AppCompatImageView ivPlay;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContainer;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvCreateTime;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveStatus;
    public final androidx.appcompat.widget.AppCompatTextView tvScriptTitle;

    private ItemChooseDigitalPersonBinding(android.widget.FrameLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8)
    {
        this.rootView = p1;
        this.ivChoose = p2;
        this.ivCover = p3;
        this.ivPlay = p4;
        this.layoutContainer = p5;
        this.tvCreateTime = p6;
        this.tvLiveStatus = p7;
        this.tvScriptTitle = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseDigitalPersonBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.ivChoose;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_cover;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivPlay;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.layoutContainer;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvCreateTime;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvLiveStatus;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvScriptTitle;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.ItemChooseDigitalPersonBinding(((android.widget.FrameLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemChooseDigitalPersonBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseDigitalPersonBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseDigitalPersonBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseDigitalPersonBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_digital_person, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseDigitalPersonBinding.bind(v2_1);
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
