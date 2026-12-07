package com.yunke.home.databinding;
public final class ItemSetVideoSquenceBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDel;
    public final android.widget.ImageView ivDown;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivUp;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDetails;
    public final android.widget.TextView tvName;
    public final android.view.View vLine;

    private ItemSetVideoSquenceBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.ivDel = p2;
        this.ivDown = p3;
        this.ivNameImg = p4;
        this.ivUp = p5;
        this.tvDetails = p6;
        this.tvName = p7;
        this.vLine = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemSetVideoSquenceBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.iv_del;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_down;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_name_img;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_up;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_details;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.v_line;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                                if (v10 != null) {
                                    return new com.yunke.home.databinding.ItemSetVideoSquenceBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemSetVideoSquenceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemSetVideoSquenceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemSetVideoSquenceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemSetVideoSquenceBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_set_video_squence, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemSetVideoSquenceBinding.bind(v2_1);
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
