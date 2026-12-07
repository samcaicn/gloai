package com.yunke.helper.ui.databinding;
public final class ItemTaskMoreDetailsImgBinding implements androidx.viewbinding.ViewBinding {
    public final com.shehuan.niv.NiceImageView ivImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemTaskMoreDetailsImgBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.shehuan.niv.NiceImageView p2)
    {
        this.rootView = p1;
        this.ivImg = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding bind(android.view.View p2)
    {
        String v1_2 = ((com.shehuan.niv.NiceImageView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363594));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363594)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding v2_1 = p2.inflate(2131559716, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskMoreDetailsImgBinding.bind(v2_1);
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
