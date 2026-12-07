package com.yunke.module_call.databinding;
public final class DialogBtDataModeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivRadioBle;
    public final android.widget.ImageView ivRadioClassic;
    public final android.widget.ImageView ivRadioDual;
    public final android.widget.ImageView ivRadioUsb;
    public final android.widget.LinearLayout layoutStatus;
    public final android.widget.LinearLayout optionBle;
    public final android.widget.LinearLayout optionClassic;
    public final android.widget.LinearLayout optionDual;
    public final android.widget.LinearLayout optionUsb;
    public final android.widget.ProgressBar progressStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvTitle;

    private DialogBtDataModeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.LinearLayout p9, android.widget.LinearLayout p10, android.widget.ProgressBar p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.ivRadioBle = p2;
        this.ivRadioClassic = p3;
        this.ivRadioDual = p4;
        this.ivRadioUsb = p5;
        this.layoutStatus = p6;
        this.optionBle = p7;
        this.optionClassic = p8;
        this.optionDual = p9;
        this.optionUsb = p10;
        this.progressStatus = p11;
        this.tvCancel = p12;
        this.tvConfirm = p13;
        this.tvContent = p14;
        this.tvStatus = p15;
        this.tvTitle = p16;
        return;
    }

    public static com.yunke.module_call.databinding.DialogBtDataModeBinding bind(android.view.View p20)
    {
        int v1_0 = com.yunke.module_call.R$id.ivRadioBle;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.ivRadioClassic;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.ivRadioDual;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.ivRadioUsb;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.layoutStatus;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.optionBle;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.optionClassic;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.optionDual;
                                    android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.optionUsb;
                                        android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.progressStatus;
                                            android.widget.ProgressBar v14_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p20));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.tvCancel;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tvConfirm;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.tvContent;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.tvStatus;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.tvTitle;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                                if (v19_1 != null) {
                                                                    return new com.yunke.module_call.databinding.DialogBtDataModeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
        mv4.b("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogBtDataModeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogBtDataModeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogBtDataModeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogBtDataModeBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_bt_data_mode, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogBtDataModeBinding.bind(v2_1);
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
