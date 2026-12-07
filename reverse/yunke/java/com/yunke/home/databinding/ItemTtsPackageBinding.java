package com.yunke.home.databinding;
public final class ItemTtsPackageBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatCheckBox cbGroupSelect;
    public final androidx.appcompat.widget.AppCompatImageView ivGroupIcon;
    public final androidx.appcompat.widget.AppCompatImageView ivMore;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutGroup;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupName;

    private ItemTtsPackageBinding(android.widget.FrameLayout p1, androidx.appcompat.widget.AppCompatCheckBox p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatTextView p7)
    {
        this.rootView = p1;
        this.cbGroupSelect = p2;
        this.ivGroupIcon = p3;
        this.ivMore = p4;
        this.layoutGroup = p5;
        this.tvGroupDesc = p6;
        this.tvGroupName = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemTtsPackageBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.cbGroupSelect;
        androidx.appcompat.widget.AppCompatCheckBox v4_1 = ((androidx.appcompat.widget.AppCompatCheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivGroupIcon;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivMore;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.layoutGroup;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvGroupDesc;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvGroupName;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ItemTtsPackageBinding(((android.widget.FrameLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemTtsPackageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemTtsPackageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemTtsPackageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemTtsPackageBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_tts_package, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemTtsPackageBinding.bind(v2_1);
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
