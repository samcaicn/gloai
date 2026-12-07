package com.yunke.home.databinding;
public final class FragmentInteractionEnterTheMouthBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cl01;
    public final androidx.constraintlayout.widget.ConstraintLayout cl02;
    public final androidx.constraintlayout.widget.ConstraintLayout cl03;
    public final androidx.constraintlayout.widget.ConstraintLayout cl04;
    public final android.widget.ImageView iv01;
    public final android.widget.ImageView iv02;
    public final android.widget.ImageView iv03;
    public final android.widget.ImageView iv04;
    public final android.widget.ImageView iv04Right;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private FragmentInteractionEnterTheMouthBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, com.hjq.bar.TitleBar p11)
    {
        this.rootView = p1;
        this.cl01 = p2;
        this.cl02 = p3;
        this.cl03 = p4;
        this.cl04 = p5;
        this.iv01 = p6;
        this.iv02 = p7;
        this.iv03 = p8;
        this.iv04 = p9;
        this.iv04Right = p10;
        this.titleBar = p11;
        return;
    }

    public static com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.cl_01;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_02;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.cl_03;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.cl_04;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_01;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.iv_02;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.iv_03;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.iv_04;
                                    android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.iv_04_right;
                                        android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.title_bar;
                                            com.hjq.bar.TitleBar v13_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                            if (v13_1 != null) {
                                                return new com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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

    public static com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_interaction_enter_the_mouth, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentInteractionEnterTheMouthBinding.bind(v2_1);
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
