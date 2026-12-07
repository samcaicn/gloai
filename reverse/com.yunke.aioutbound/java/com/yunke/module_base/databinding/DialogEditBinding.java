package com.yunke.module_base.databinding;
public final class DialogEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etContent;
    public final androidx.constraintlayout.widget.ConstraintLayout etLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvTitle;

    private DialogEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.etContent = p2;
        this.etLayout = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.tvCount = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.module_base.databinding.DialogEditBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.module_base.R$id.etContent;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_base.R$id.etLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_base.R$id.tvCancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_base.R$id.tvConfirm;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_base.R$id.tvCount;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_base.R$id.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.module_base.databinding.DialogEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_base.databinding.DialogEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_base.databinding.DialogEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_base.databinding.DialogEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_base.databinding.DialogEditBinding v2_1 = p2.inflate(com.yunke.module_base.R$layout.dialog_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_base.databinding.DialogEditBinding.bind(v2_1);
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
