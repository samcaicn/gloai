package com.yunke.home.databinding;
public final class DialogChangeShowCarBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDialog;
    public final androidx.constraintlayout.widget.ConstraintLayout clEdit;
    public final androidx.appcompat.widget.AppCompatEditText edName;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final androidx.appcompat.widget.AppCompatTextView tvHint;
    public final android.widget.TextView tvRemind;

    private DialogChangeShowCarBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.AppCompatEditText p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, androidx.appcompat.widget.AppCompatTextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clDialog = p2;
        this.clEdit = p3;
        this.edName = p4;
        this.slCancel = p5;
        this.slOk = p6;
        this.tvHint = p7;
        this.tvRemind = p8;
        return;
    }

    public static com.yunke.home.databinding.DialogChangeShowCarBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.cl_dialog;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_edit;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ed_name;
                androidx.appcompat.widget.AppCompatEditText v6_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.sl_cancel;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.sl_ok;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvHint;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_remind;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.DialogChangeShowCarBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogChangeShowCarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChangeShowCarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChangeShowCarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChangeShowCarBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_change_show_car, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChangeShowCarBinding.bind(v2_1);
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
