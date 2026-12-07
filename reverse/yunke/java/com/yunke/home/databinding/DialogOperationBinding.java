package com.yunke.home.databinding;
public final class DialogOperationBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clHeader;
    public final androidx.constraintlayout.widget.ConstraintLayout clStep;
    public final android.widget.ImageView ivClose;
    public final android.widget.ImageView ivStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.ui.digitalperson.SegmentProgressView segmentProgress;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvStepEnd;
    public final android.widget.TextView tvStepEndLabel;
    public final android.widget.TextView tvStepStart;
    public final android.widget.TextView tvStepStartLabel;
    public final android.widget.TextView tvTitle;
    public final android.view.View viewStepConnect;

    private DialogOperationBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, com.yunke.home.ui.digitalperson.SegmentProgressView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.view.View p15)
    {
        this.rootView = p1;
        this.clHeader = p2;
        this.clStep = p3;
        this.ivClose = p4;
        this.ivStatus = p5;
        this.segmentProgress = p6;
        this.tvLeft = p7;
        this.tvRight = p8;
        this.tvStatus = p9;
        this.tvStepEnd = p10;
        this.tvStepEndLabel = p11;
        this.tvStepStart = p12;
        this.tvStepStartLabel = p13;
        this.tvTitle = p14;
        this.viewStepConnect = p15;
        return;
    }

    public static com.yunke.home.databinding.DialogOperationBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.home.R$id.cl_header;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.clStep;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_close;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.ivStatus;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.segmentProgress;
                        com.yunke.home.ui.digitalperson.SegmentProgressView v9_1 = ((com.yunke.home.ui.digitalperson.SegmentProgressView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.tvLeft;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.tvRight;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tvStatus;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tvStepEnd;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvStepEndLabel;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvStepStart;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvStepStartLabel;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvTitle;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.viewStepConnect;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0);
                                                            if (v18 != null) {
                                                                return new com.yunke.home.databinding.DialogOperationBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18);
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

    public static com.yunke.home.databinding.DialogOperationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogOperationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogOperationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogOperationBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_operation, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogOperationBinding.bind(v2_1);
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
