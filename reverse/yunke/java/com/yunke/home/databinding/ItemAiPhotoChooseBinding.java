package com.yunke.home.databinding;
public final class ItemAiPhotoChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivHeadChoose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemAiPhotoChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivHead = p3;
        this.ivHeadChoose = p4;
        return;
    }

    public static com.yunke.home.databinding.ItemAiPhotoChooseBinding bind(android.view.View p4)
    {
        String v1_1 = com.yunke.home.R$id.iv_head;
        android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
        if (v2_1 != null) {
            v1_1 = com.yunke.home.R$id.iv_head_choose;
            android.widget.ImageView v3_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
            if (v3_0 != null) {
                return new com.yunke.home.databinding.ItemAiPhotoChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), ((androidx.constraintlayout.widget.ConstraintLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.home.databinding.ItemAiPhotoChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAiPhotoChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAiPhotoChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAiPhotoChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_ai_photo_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAiPhotoChooseBinding.bind(v2_1);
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
