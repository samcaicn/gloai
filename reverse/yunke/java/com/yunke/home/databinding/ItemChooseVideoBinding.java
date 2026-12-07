package com.yunke.home.databinding;
public final class ItemChooseVideoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivChoose;
    public final androidx.appcompat.widget.AppCompatImageView ivVideoCover;
    public final androidx.appcompat.widget.AppCompatImageView ivVideoPlay;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemChooseVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6)
    {
        this.rootView = p1;
        this.ivChoose = p2;
        this.ivVideoCover = p3;
        this.ivVideoPlay = p4;
        this.tvDuration = p5;
        this.tvName = p6;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseVideoBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.ivChoose;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivVideoCover;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivVideoPlay;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvDuration;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvName;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.ItemChooseVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemChooseVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseVideoBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_video, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseVideoBinding.bind(v2_1);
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
