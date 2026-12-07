package com.yunke.module_call.databinding;
public final class DialogEditExtractFieldBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout etLabelLayout;
    public final android.widget.EditText etPrompt;
    public final androidx.constraintlayout.widget.ConstraintLayout etPromptLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvLabelCount;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvPromptCount;
    public final android.widget.TextView tvPromptTip;
    public final android.widget.TextView tvPromptTitle;
    public final android.widget.TextView tvTitle;

    private DialogEditExtractFieldBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.etLabel = p2;
        this.etLabelLayout = p3;
        this.etPrompt = p4;
        this.etPromptLayout = p5;
        this.tvCancel = p6;
        this.tvConfirm = p7;
        this.tvLabelCount = p8;
        this.tvLabelTitle = p9;
        this.tvPromptCount = p10;
        this.tvPromptTip = p11;
        this.tvPromptTitle = p12;
        this.tvTitle = p13;
        return;
    }

    public static com.yunke.module_call.databinding.DialogEditExtractFieldBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.module_call.R$id.etLabel;
        android.widget.EditText v5_1 = ((android.widget.EditText) ww4.a(v1_0, p17));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.etLabelLayout;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p17));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.etPrompt;
                android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v1_0, p17));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.etPromptLayout;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p17));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.tvCancel;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.tvConfirm;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.tvLabelCount;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.tvLabelTitle;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.tvPromptCount;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.tvPromptTip;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.tvPromptTitle;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tvTitle;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.module_call.databinding.DialogEditExtractFieldBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        mv4.b("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogEditExtractFieldBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogEditExtractFieldBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogEditExtractFieldBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogEditExtractFieldBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_edit_extract_field, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogEditExtractFieldBinding.bind(v2_1);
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
