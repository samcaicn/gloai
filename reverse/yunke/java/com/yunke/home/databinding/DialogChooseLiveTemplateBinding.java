package com.yunke.home.databinding;
public final class DialogChooseLiveTemplateBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.cardview.widget.CardView bottomCardView;
    public final android.widget.FrameLayout cardBg;
    public final androidx.cardview.widget.CardView cardView;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clCanvasRatio;
    public final android.widget.ImageView ivImage;
    public final android.widget.ImageView ivVideoImage;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvRatio169;
    public final android.widget.TextView tvRatio43;
    public final android.widget.TextView tvRatio916;
    public final android.widget.TextView tvTitle;

    private DialogChooseLiveTemplateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.cardview.widget.CardView p2, android.widget.FrameLayout p3, androidx.cardview.widget.CardView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.ImageView p7, android.widget.ImageView p8, net.lucode.hackware.magicindicator.MagicIndicator p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.bottomCardView = p2;
        this.cardBg = p3;
        this.cardView = p4;
        this.clBottom = p5;
        this.clCanvasRatio = p6;
        this.ivImage = p7;
        this.ivVideoImage = p8;
        this.magicIndicator = p9;
        this.tvAdd = p10;
        this.tvDesc = p11;
        this.tvRatio169 = p12;
        this.tvRatio43 = p13;
        this.tvRatio916 = p14;
        this.tvTitle = p15;
        return;
    }

    public static com.yunke.home.databinding.DialogChooseLiveTemplateBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.home.R$id.bottomCardView;
        androidx.cardview.widget.CardView v5_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cardBg;
            android.widget.FrameLayout v6_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cardView;
                androidx.cardview.widget.CardView v7_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_bottom;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.cl_canvas_ratio;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivImage;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivVideoImage;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.magic_indicator;
                                    net.lucode.hackware.magicindicator.MagicIndicator v12_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_add;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvDesc;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_ratio_16_9;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_ratio_4_3;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_ratio_9_16;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_title;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.home.databinding.DialogChooseLiveTemplateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogChooseLiveTemplateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChooseLiveTemplateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChooseLiveTemplateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChooseLiveTemplateBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_choose_live_template, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChooseLiveTemplateBinding.bind(v2_1);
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
