package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskVideoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMaterialMarketingVideo;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivVideo;
    public final android.widget.ImageView ivVideoPlay;
    private final com.lihang.ShadowLayout rootView;
    public final com.lihang.ShadowLayout slVideo;

    private ItemHomeTaskVideoBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, com.lihang.ShadowLayout p6)
    {
        this.rootView = p1;
        this.clMaterialMarketingVideo = p2;
        this.clTitle = p3;
        this.ivVideo = p4;
        this.ivVideoPlay = p5;
        this.slVideo = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362484;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362484));
        if (v4_1 != null) {
            v0_0 = 2131362703;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362703));
            if (v5_0 != null) {
                v0_0 = 2131363820;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363820));
                if (v6_1 != null) {
                    v0_0 = 2131363823;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363823));
                    if (v7_1 != null) {
                        v0_0 = 2131364658;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364658));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding(((com.lihang.ShadowLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding v2_1 = p2.inflate(2131559623, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskVideoBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.lihang.ShadowLayout getRoot()
    {
        return this.rootView;
    }
}
