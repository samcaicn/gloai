package com.yunke.home.databinding;
public final class DialogEditComponentCameraBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContent;
    public final com.yunke.home.databinding.IncludeGreenMattingParamsBinding layoutGreenMattingParams;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvFullScreen;
    public final android.widget.TextView tvGreenMatting;
    public final android.widget.TextView tvRotationLeft;
    public final android.widget.TextView tvTitle;

    private DialogEditComponentCameraBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.home.databinding.IncludeGreenMattingParamsBinding p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.layoutContent = p3;
        this.layoutGreenMattingParams = p4;
        this.tvDelete = p5;
        this.tvDesc = p6;
        this.tvFullScreen = p7;
        this.tvGreenMatting = p8;
        this.tvRotationLeft = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.home.databinding.DialogEditComponentCameraBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.layoutContent;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.layoutGreenMattingParams;
                android.view.View v1_0 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                if (v1_0 != null) {
                    com.yunke.home.databinding.IncludeGreenMattingParamsBinding v6 = com.yunke.home.databinding.IncludeGreenMattingParamsBinding.bind(v1_0);
                    v0_0 = com.yunke.home.R$id.tvDelete;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvDesc;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvFullScreen;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvGreenMatting;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvRotationLeft;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.DialogEditComponentCameraBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.home.databinding.DialogEditComponentCameraBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditComponentCameraBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditComponentCameraBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditComponentCameraBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_component_camera, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditComponentCameraBinding.bind(v2_1);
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
