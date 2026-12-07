package com.yunke.module_base.databinding;
public final class DialogTipsBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;

    private DialogTipsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvConfirm = p2;
        this.tvContent = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.module_base.databinding.DialogTipsBinding bind(android.view.View p4)
    {
        com.yunke.module_base.databinding.DialogTipsBinding v0_0 = com.yunke.module_base.R$id.tvConfirm;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_base.R$id.tvContent;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = com.yunke.module_base.R$id.tvTitle;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.module_base.databinding.DialogTipsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_base.databinding.DialogTipsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_base.databinding.DialogTipsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_base.databinding.DialogTipsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_base.databinding.DialogTipsBinding v2_1 = p2.inflate(com.yunke.module_base.R$layout.dialog_tips, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_base.databinding.DialogTipsBinding.bind(v2_1);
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
