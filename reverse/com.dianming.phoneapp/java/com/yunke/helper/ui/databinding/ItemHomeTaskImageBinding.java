package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskImageBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clImage;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final androidx.constraintlayout.widget.Group groupIv;
    public final android.widget.ImageView iv1;
    public final android.widget.ImageView iv2;
    public final android.widget.ImageView iv3;
    public final android.widget.ImageView iv4;
    public final android.widget.ImageView ivOnePic;
    private final com.lihang.ShadowLayout rootView;
    public final android.widget.TextView tvPicCount;

    private ItemHomeTaskImageBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.Group p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clImage = p2;
        this.clTitle = p3;
        this.groupIv = p4;
        this.iv1 = p5;
        this.iv2 = p6;
        this.iv3 = p7;
        this.iv4 = p8;
        this.ivOnePic = p9;
        this.tvPicCount = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362419;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362419));
        if (v4_1 != null) {
            v0_0 = 2131362703;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362703));
            if (v5_0 != null) {
                v0_0 = 2131363282;
                androidx.constraintlayout.widget.Group v6_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363282));
                if (v6_1 != null) {
                    v0_0 = 2131363396;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363396));
                    if (v7_1 != null) {
                        v0_0 = 2131363397;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363397));
                        if (v8_1 != null) {
                            v0_0 = 2131363398;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363398));
                            if (v9_1 != null) {
                                v0_0 = 2131363399;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363399));
                                if (v10_1 != null) {
                                    v0_0 = 2131363663;
                                    android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363663));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365696;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365696));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding(((com.lihang.ShadowLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding v2_1 = p2.inflate(2131559616, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskImageBinding.bind(v2_1);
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
