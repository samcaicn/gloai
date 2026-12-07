package com.yunke.helper.ui.databinding;
public final class ItemTaskDetailsImgBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final com.yunke.common.view.NineGridImageView image;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemTaskDetailsImgBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.common.view.NineGridImageView p3)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.image = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding v0_0 = 2131362703;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131362703));
        if (v1_2 != null) {
            v0_0 = 2131363351;
            com.yunke.common.view.NineGridImageView v2_1 = ((com.yunke.common.view.NineGridImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363351));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding v2_1 = p2.inflate(2131559708, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskDetailsImgBinding.bind(v2_1);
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
