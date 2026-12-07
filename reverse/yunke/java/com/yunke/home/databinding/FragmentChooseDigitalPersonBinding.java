package com.yunke.home.databinding;
public final class FragmentChooseDigitalPersonBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout clStep;
    public final androidx.appcompat.widget.AppCompatImageView ivBDChoose;
    public final androidx.appcompat.widget.AppCompatImageView ivBothChoose;
    public final androidx.appcompat.widget.AppCompatImageView ivChoose;
    public final androidx.constraintlayout.widget.ConstraintLayout rbUseAppInteractionOnly;
    public final androidx.constraintlayout.widget.ConstraintLayout rbUseBDInteractionOnly;
    public final androidx.constraintlayout.widget.ConstraintLayout rbUseBoth;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvPre;
    public final android.widget.TextView tvStepEnd;
    public final android.widget.TextView tvStepEndLabel;
    public final android.widget.TextView tvStepStart;
    public final android.widget.TextView tvStepStartLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvUseAppTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvUseBDTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvUseBothTitle;
    public final androidx.appcompat.widget.LinearLayoutCompat viewStep2;
    public final android.view.View viewStepConnect;

    private FragmentChooseDigitalPersonBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatImageView p7, androidx.appcompat.widget.AppCompatImageView p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, androidx.constraintlayout.widget.ConstraintLayout p11, com.hjq.bar.TitleBar p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, androidx.appcompat.widget.AppCompatTextView p19, androidx.appcompat.widget.AppCompatTextView p20, androidx.appcompat.widget.AppCompatTextView p21, androidx.appcompat.widget.LinearLayoutCompat p22, android.view.View p23)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.clStep = p5;
        this.ivBDChoose = p6;
        this.ivBothChoose = p7;
        this.ivChoose = p8;
        this.rbUseAppInteractionOnly = p9;
        this.rbUseBDInteractionOnly = p10;
        this.rbUseBoth = p11;
        this.titleBar = p12;
        this.tvConfirm = p13;
        this.tvPre = p14;
        this.tvStepEnd = p15;
        this.tvStepEndLabel = p16;
        this.tvStepStart = p17;
        this.tvStepStartLabel = p18;
        this.tvUseAppTitle = p19;
        this.tvUseBDTitle = p20;
        this.tvUseBothTitle = p21;
        this.viewStep2 = p22;
        this.viewStepConnect = p23;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseDigitalPersonBinding bind(android.view.View p27)
    {
        int v1_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v6_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v7_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.clStep;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ivBDChoose;
                        androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivBothChoose;
                            androidx.appcompat.widget.AppCompatImageView v10_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivChoose;
                                androidx.appcompat.widget.AppCompatImageView v11_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.rbUseAppInteractionOnly;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.rbUseBDInteractionOnly;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.rbUseBoth;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.titleBar;
                                                com.hjq.bar.TitleBar v15_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvConfirm;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvPre;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvStepEnd;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvStepEndLabel;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvStepStart;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvStepStartLabel;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvUseAppTitle;
                                                                            androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvUseBDTitle;
                                                                                androidx.appcompat.widget.AppCompatTextView v23_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvUseBothTitle;
                                                                                    androidx.appcompat.widget.AppCompatTextView v24_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.viewStep2;
                                                                                        androidx.appcompat.widget.LinearLayoutCompat v25_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.viewStepConnect;
                                                                                            android.view.View v26 = androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0);
                                                                                            if (v26 != null) {
                                                                                                return new com.yunke.home.databinding.FragmentChooseDigitalPersonBinding(((androidx.constraintlayout.widget.ConstraintLayout) p27), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26);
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
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p27.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseDigitalPersonBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseDigitalPersonBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseDigitalPersonBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseDigitalPersonBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_digital_person, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseDigitalPersonBinding.bind(v2_1);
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
