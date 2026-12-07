package com.yunke.home.databinding;
public final class DialogSetPlayTypeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat bottomSheet;
    public final android.widget.ImageView ivClose;
    public final androidx.appcompat.widget.AppCompatImageView ivType;
    public final android.widget.LinearLayout llPlayLocal;
    public final android.widget.LinearLayout llPlayOnline;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final android.widget.TextView tvTitle;

    private DialogSetPlayTypeBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.LinearLayoutCompat p2, android.widget.ImageView p3, androidx.appcompat.widget.AppCompatImageView p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, com.lihang.ShadowLayout p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.ivClose = p3;
        this.ivType = p4;
        this.llPlayLocal = p5;
        this.llPlayOnline = p6;
        this.slBtn = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.home.databinding.DialogSetPlayTypeBinding bind(android.view.View p9)
    {
        com.yunke.home.databinding.DialogSetPlayTypeBinding v0_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_type;
            androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.llPlayLocal;
                android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.llPlayOnline;
                    android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.sl_btn;
                        com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v7_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvTitle;
                            android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                            if (v8_1 != null) {
                                return new com.yunke.home.databinding.DialogSetPlayTypeBinding(((androidx.appcompat.widget.LinearLayoutCompat) p9), ((androidx.appcompat.widget.LinearLayoutCompat) p9), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogSetPlayTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogSetPlayTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogSetPlayTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogSetPlayTypeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_set_play_type, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogSetPlayTypeBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
