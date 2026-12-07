package com.yunke.module_call.databinding;
public final class DialogUacProfileBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivRadioLegacy;
    public final android.widget.ImageView ivRadioUsb;
    public final android.widget.ImageView ivRadioV2;
    public final android.widget.LinearLayout layoutStatus;
    public final android.widget.LinearLayout optionLegacy;
    public final android.widget.LinearLayout optionUsb;
    public final android.widget.LinearLayout optionV2;
    public final android.widget.ProgressBar progressStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvTitle;

    private DialogUacProfileBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.ProgressBar p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.ivRadioLegacy = p2;
        this.ivRadioUsb = p3;
        this.ivRadioV2 = p4;
        this.layoutStatus = p5;
        this.optionLegacy = p6;
        this.optionUsb = p7;
        this.optionV2 = p8;
        this.progressStatus = p9;
        this.tvCancel = p10;
        this.tvConfirm = p11;
        this.tvContent = p12;
        this.tvStatus = p13;
        this.tvTitle = p14;
        return;
    }

    public static com.yunke.module_call.databinding.DialogUacProfileBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.module_call.R$id.ivRadioLegacy;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.ivRadioUsb;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.ivRadioV2;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.layoutStatus;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.optionLegacy;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.optionUsb;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.optionV2;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p18));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.progressStatus;
                                    android.widget.ProgressBar v12_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p18));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.tvCancel;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.tvConfirm;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.tvContent;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tvStatus;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.tvTitle;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.module_call.databinding.DialogUacProfileBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        mv4.b("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogUacProfileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogUacProfileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogUacProfileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogUacProfileBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_uac_profile, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogUacProfileBinding.bind(v2_1);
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
