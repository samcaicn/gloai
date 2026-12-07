package com.yunke.helper.ui.databinding;
public final class ViewTiktokFollowChooseTaskItemBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cl01;
    public final androidx.constraintlayout.widget.ConstraintLayout cl02;
    public final android.widget.ImageView iv01;
    public final android.widget.ImageView iv02;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ViewTiktokFollowChooseTaskItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5)
    {
        this.rootView = p1;
        this.cl01 = p2;
        this.cl02 = p3;
        this.iv01 = p4;
        this.iv02 = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362193;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362193));
        if (v4_1 != null) {
            v0_0 = 2131362194;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362194));
            if (v5_0 != null) {
                v0_0 = 2131363409;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363409));
                if (v6_1 != null) {
                    v0_0 = 2131363410;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363410));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding v2_1 = p2.inflate(2131560483, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding.bind(v2_1);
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
