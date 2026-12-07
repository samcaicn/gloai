package com.yunke.enterprise.databinding;
public final class DialogUpdateAppBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btn;
    public final android.widget.TextView cancel;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clContainer;
    public final androidx.constraintlayout.widget.ConstraintLayout clProgress;
    public final android.widget.ImageView ivBg;
    public final android.widget.ImageView ivTitle;
    public final com.google.android.material.progressindicator.LinearProgressIndicator linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollView;
    public final android.widget.TextView tvProgress;
    public final android.widget.TextView updateMessage;
    public final android.widget.TextView versionCode;
    public final android.view.View view;

    private DialogUpdateAppBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.ImageView p7, android.widget.ImageView p8, com.google.android.material.progressindicator.LinearProgressIndicator p9, androidx.core.widget.NestedScrollView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.view.View p14)
    {
        this.rootView = p1;
        this.btn = p2;
        this.cancel = p3;
        this.clBottom = p4;
        this.clContainer = p5;
        this.clProgress = p6;
        this.ivBg = p7;
        this.ivTitle = p8;
        this.linearProgress = p9;
        this.scrollView = p10;
        this.tvProgress = p11;
        this.updateMessage = p12;
        this.versionCode = p13;
        this.view = p14;
        return;
    }

    public static com.yunke.enterprise.databinding.DialogUpdateAppBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.enterprise.R$id.btn;
        android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.enterprise.R$id.cancel;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.enterprise.R$id.cl_bottom;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.enterprise.R$id.cl_container;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.enterprise.R$id.cl_progress;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.enterprise.R$id.iv_bg;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.enterprise.R$id.iv_title;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.enterprise.R$id.linear_progress;
                                    com.google.android.material.progressindicator.LinearProgressIndicator v12_1 = ((com.google.android.material.progressindicator.LinearProgressIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.enterprise.R$id.scrollView;
                                        androidx.core.widget.NestedScrollView v13_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.enterprise.R$id.tv_progress;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.enterprise.R$id.update_message;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.enterprise.R$id.version_code;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.enterprise.R$id.view;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0);
                                                        if (v17 != null) {
                                                            return new com.yunke.enterprise.databinding.DialogUpdateAppBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17);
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

    public static com.yunke.enterprise.databinding.DialogUpdateAppBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.DialogUpdateAppBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.DialogUpdateAppBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.DialogUpdateAppBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.dialog_update_app, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.DialogUpdateAppBinding.bind(v2_1);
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
