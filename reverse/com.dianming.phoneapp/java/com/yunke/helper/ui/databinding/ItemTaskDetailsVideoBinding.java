package com.yunke.helper.ui.databinding;
public final class ItemTaskDetailsVideoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMaterialMarketingVideo;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivMaterialMarketingVideo;
    public final android.widget.ImageView ivMaterialMarketingVideoPlay;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemTaskDetailsVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5)
    {
        this.rootView = p1;
        this.clMaterialMarketingVideo = p2;
        this.clTitle = p3;
        this.ivMaterialMarketingVideo = p4;
        this.ivMaterialMarketingVideoPlay = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362484;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362484));
        if (v4_1 != null) {
            v0_0 = 2131362703;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362703));
            if (v5_0 != null) {
                v0_0 = 2131363631;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363631));
                if (v6_1 != null) {
                    v0_0 = 2131363632;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363632));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding v2_1 = p2.inflate(2131559710, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskDetailsVideoBinding.bind(v2_1);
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
