package com.yunke.helper.ui.databinding;
public final class ItemMaterialVideoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clGroupVideo;
    public final android.widget.ImageView ivMaterialGroupMarketingVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemMaterialVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.clGroupVideo = p2;
        this.ivMaterialGroupMarketingVideo = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialVideoBinding bind(android.view.View p3)
    {
        android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363629));
        if (v2_1 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(2131363629)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemMaterialVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), ((androidx.constraintlayout.widget.ConstraintLayout) p3), v2_1);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialVideoBinding v2_1 = p2.inflate(2131559676, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialVideoBinding.bind(v2_1);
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
