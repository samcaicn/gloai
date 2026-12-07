package com.yunke.home.databinding;
public final class DialogAddDigitalPersonBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnConfirm;
    public final androidx.constraintlayout.widget.ConstraintLayout clEdit;
    public final android.widget.EditText etStreamUrl;
    public final android.widget.ImageView ivClear;
    public final android.widget.ImageView ivClosed;
    public final android.widget.ImageView ivQrScan;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvError;
    public final android.widget.TextView tvStreamUrlLabel;
    public final android.widget.TextView tvTitle;

    private DialogAddDigitalPersonBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.btnConfirm = p2;
        this.clEdit = p3;
        this.etStreamUrl = p4;
        this.ivClear = p5;
        this.ivClosed = p6;
        this.ivQrScan = p7;
        this.root = p8;
        this.tvError = p9;
        this.tvStreamUrlLabel = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.home.databinding.DialogAddDigitalPersonBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.btn_confirm;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_edit;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.et_stream_url;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_clear;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_closed;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.iv_qr_scan;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_error;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_stream_url_label;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v12_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_title;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v13_1 != null) {
                                            return new com.yunke.home.databinding.DialogAddDigitalPersonBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v11_1, v12_1, v13_1);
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

    public static com.yunke.home.databinding.DialogAddDigitalPersonBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogAddDigitalPersonBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogAddDigitalPersonBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogAddDigitalPersonBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_add_digital_person, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogAddDigitalPersonBinding.bind(v2_1);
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
