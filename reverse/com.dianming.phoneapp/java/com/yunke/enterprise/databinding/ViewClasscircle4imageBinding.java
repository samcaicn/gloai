package com.yunke.enterprise.databinding;
public final class ViewClasscircle4imageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivPic0;
    public final android.widget.ImageView ivPic1;
    public final android.widget.ImageView ivPic2;
    public final android.widget.ImageView ivPic3;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvImgCount;

    private ViewClasscircle4imageBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivPic0 = p2;
        this.ivPic1 = p3;
        this.ivPic2 = p4;
        this.ivPic3 = p5;
        this.tvImgCount = p6;
        return;
    }

    public static com.yunke.enterprise.databinding.ViewClasscircle4imageBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.enterprise.R$id.iv_pic0;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.enterprise.R$id.iv_pic1;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.enterprise.R$id.iv_pic2;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.enterprise.R$id.iv_pic3;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.enterprise.R$id.tv_img_count;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.enterprise.databinding.ViewClasscircle4imageBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.ViewClasscircle4imageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ViewClasscircle4imageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ViewClasscircle4imageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ViewClasscircle4imageBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.view_classcircle_4image, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ViewClasscircle4imageBinding.bind(v2_1);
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
