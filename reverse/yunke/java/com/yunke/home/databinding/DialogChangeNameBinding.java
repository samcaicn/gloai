package com.yunke.home.databinding;
public final class DialogChangeNameBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDialog;
    public final androidx.constraintlayout.widget.ConstraintLayout clEdit;
    public final android.widget.EditText edName;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvNumber01;
    public final android.widget.TextView tvNumber02;
    public final android.widget.TextView tvRemind;

    private DialogChangeNameBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clDialog = p2;
        this.clEdit = p3;
        this.edName = p4;
        this.slCancel = p5;
        this.slOk = p6;
        this.tvNumber01 = p7;
        this.tvNumber02 = p8;
        this.tvRemind = p9;
        return;
    }

    public static com.yunke.home.databinding.DialogChangeNameBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.cl_dialog;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_edit;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ed_name;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.sl_cancel;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.sl_ok;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_number_01;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_number_02;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_remind;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.home.databinding.DialogChangeNameBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogChangeNameBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChangeNameBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChangeNameBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChangeNameBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_change_name, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChangeNameBinding.bind(v2_1);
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
