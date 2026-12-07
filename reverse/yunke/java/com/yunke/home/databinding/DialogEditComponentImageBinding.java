package com.yunke.home.databinding;
public final class DialogEditComponentImageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutAutoSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContent;
    public final com.yunke.home.databinding.IncludeGreenMattingParamsBinding layoutGreenMattingParams;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutSwitchInterval;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvImageList;
    public final android.widget.SeekBar seekBarSwitchInterval;
    public final com.kyleduo.switchbutton.SwitchButton switchAutoSwitch;
    public final android.widget.TextView tvAddImage;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvFullScreen;
    public final android.widget.TextView tvGreenMatting;
    public final android.widget.TextView tvImageListTitle;
    public final android.widget.TextView tvRotationLeft;
    public final android.widget.TextView tvSwitchIntervalTitle;
    public final android.widget.TextView tvSwitchIntervalValue;
    public final android.widget.TextView tvTitle;

    private DialogEditComponentImageBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.appcompat.widget.LinearLayoutCompat p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.yunke.home.databinding.IncludeGreenMattingParamsBinding p5, androidx.appcompat.widget.LinearLayoutCompat p6, androidx.recyclerview.widget.RecyclerView p7, android.widget.SeekBar p8, com.kyleduo.switchbutton.SwitchButton p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.layoutAutoSwitch = p3;
        this.layoutContent = p4;
        this.layoutGreenMattingParams = p5;
        this.layoutSwitchInterval = p6;
        this.rvImageList = p7;
        this.seekBarSwitchInterval = p8;
        this.switchAutoSwitch = p9;
        this.tvAddImage = p10;
        this.tvDelete = p11;
        this.tvFullScreen = p12;
        this.tvGreenMatting = p13;
        this.tvImageListTitle = p14;
        this.tvRotationLeft = p15;
        this.tvSwitchIntervalTitle = p16;
        this.tvSwitchIntervalValue = p17;
        this.tvTitle = p18;
        return;
    }

    public static com.yunke.home.databinding.DialogEditComponentImageBinding bind(android.view.View p22)
    {
        int v1_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.layoutAutoSwitch;
            androidx.appcompat.widget.LinearLayoutCompat v6_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.layoutContent;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.layoutGreenMattingParams;
                    android.view.View v2_2 = androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0);
                    if (v2_2 != null) {
                        com.yunke.home.databinding.IncludeGreenMattingParamsBinding v8 = com.yunke.home.databinding.IncludeGreenMattingParamsBinding.bind(v2_2);
                        v1_0 = com.yunke.home.R$id.layoutSwitchInterval;
                        androidx.appcompat.widget.LinearLayoutCompat v9_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.rvImageList;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.seekBarSwitchInterval;
                                android.widget.SeekBar v11_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.switchAutoSwitch;
                                    com.kyleduo.switchbutton.SwitchButton v12_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tvAddImage;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvDelete;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvFullScreen;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvGreenMatting;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvImageListTitle;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvRotationLeft;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvSwitchIntervalTitle;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvSwitchIntervalValue;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvTitle;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                        if (v21_1 != null) {
                                                                            return new com.yunke.home.databinding.DialogEditComponentImageBinding(((androidx.constraintlayout.widget.ConstraintLayout) p22), v5_1, v6_1, v7_1, v8, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p22.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogEditComponentImageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditComponentImageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditComponentImageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditComponentImageBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_component_image, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditComponentImageBinding.bind(v2_1);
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
