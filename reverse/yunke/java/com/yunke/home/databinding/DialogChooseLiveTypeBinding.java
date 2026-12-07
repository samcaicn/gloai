package com.yunke.home.databinding;
public final class DialogChooseLiveTypeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.cardview.widget.CardView bottomCardView;
    public final android.widget.FrameLayout cardBg;
    public final androidx.cardview.widget.CardView cardView;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final android.widget.ImageView ivImage;
    public final android.widget.ImageView ivVideoImage;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;

    private DialogChooseLiveTypeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.cardview.widget.CardView p2, android.widget.FrameLayout p3, androidx.cardview.widget.CardView p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, net.lucode.hackware.magicindicator.MagicIndicator p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.bottomCardView = p2;
        this.cardBg = p3;
        this.cardView = p4;
        this.clBottom = p5;
        this.ivImage = p6;
        this.ivVideoImage = p7;
        this.magicIndicator = p8;
        this.tvAdd = p9;
        this.tvDesc = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.home.databinding.DialogChooseLiveTypeBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.bottomCardView;
        androidx.cardview.widget.CardView v4_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cardBg;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.cardView;
                androidx.cardview.widget.CardView v6_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.cl_bottom;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.ivImage;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.ivVideoImage;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.magic_indicator;
                                net.lucode.hackware.magicindicator.MagicIndicator v10_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_add;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvDesc;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_title;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                            if (v13_1 != null) {
                                                return new com.yunke.home.databinding.DialogChooseLiveTypeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogChooseLiveTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChooseLiveTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChooseLiveTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChooseLiveTypeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_choose_live_type, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChooseLiveTypeBinding.bind(v2_1);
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
