package com.yunke.home.databinding;
public final class DialogStreamOperationBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clHeader;
    public final android.widget.ImageView ivClose;
    public final android.widget.ImageView ivStatusDot;
    public final android.widget.LinearLayout llBottomActions;
    public final android.widget.LinearLayout llComposeProgress;
    public final android.widget.LinearLayout llCurrentStatus;
    public final android.widget.LinearLayout llSteps;
    public final android.widget.ProgressBar progressCompose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCurrentStatus;
    public final android.widget.TextView tvNextStep;
    public final android.widget.TextView tvScriptInfo;
    public final android.widget.TextView tvStep1Number;
    public final android.widget.TextView tvStep2Number;

    private DialogStreamOperationBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.ProgressBar p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.clHeader = p2;
        this.ivClose = p3;
        this.ivStatusDot = p4;
        this.llBottomActions = p5;
        this.llComposeProgress = p6;
        this.llCurrentStatus = p7;
        this.llSteps = p8;
        this.progressCompose = p9;
        this.tvCurrentStatus = p10;
        this.tvNextStep = p11;
        this.tvScriptInfo = p12;
        this.tvStep1Number = p13;
        this.tvStep2Number = p14;
        return;
    }

    public static com.yunke.home.databinding.DialogStreamOperationBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.home.R$id.cl_header;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.iv_close;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_status_dot;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.ll_bottom_actions;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ll_compose_progress;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ll_current_status;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ll_steps;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.progress_compose;
                                    android.widget.ProgressBar v12_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_current_status;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_next_step;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_script_info;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_step1_number;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_step2_number;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.home.databinding.DialogStreamOperationBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogStreamOperationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogStreamOperationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogStreamOperationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogStreamOperationBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_stream_operation, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogStreamOperationBinding.bind(v2_1);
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
