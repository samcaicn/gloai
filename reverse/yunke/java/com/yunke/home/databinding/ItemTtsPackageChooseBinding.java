package com.yunke.home.databinding;
public final class ItemTtsPackageChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatCheckBox cbGroupSelect;
    public final androidx.appcompat.widget.AppCompatImageView ivGroupIcon;
    public final androidx.appcompat.widget.AppCompatImageView ivMore;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupName;

    private ItemTtsPackageChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatCheckBox p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6)
    {
        this.rootView = p1;
        this.cbGroupSelect = p2;
        this.ivGroupIcon = p3;
        this.ivMore = p4;
        this.tvGroupDesc = p5;
        this.tvGroupName = p6;
        return;
    }

    public static com.yunke.home.databinding.ItemTtsPackageChooseBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.cbGroupSelect;
        androidx.appcompat.widget.AppCompatCheckBox v4_1 = ((androidx.appcompat.widget.AppCompatCheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivGroupIcon;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivMore;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvGroupDesc;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvGroupName;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.ItemTtsPackageChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemTtsPackageChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemTtsPackageChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemTtsPackageChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemTtsPackageChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_tts_package_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemTtsPackageChooseBinding.bind(v2_1);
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
