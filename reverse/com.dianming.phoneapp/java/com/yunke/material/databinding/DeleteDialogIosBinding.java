package com.yunke.material.databinding;
public final class DeleteDialogIosBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView desc;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView title;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;

    private DeleteDialogIosBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.desc = p2;
        this.title = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        return;
    }

    public static com.yunke.material.databinding.DeleteDialogIosBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.material.R$id.desc;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.title;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.tv_cancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.tv_confirm;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.material.databinding.DeleteDialogIosBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.DeleteDialogIosBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.DeleteDialogIosBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.DeleteDialogIosBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.DeleteDialogIosBinding v2_1 = p2.inflate(com.yunke.material.R$layout.delete_dialog_ios, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.DeleteDialogIosBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
