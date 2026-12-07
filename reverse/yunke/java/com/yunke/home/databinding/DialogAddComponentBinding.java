package com.yunke.home.databinding;
public final class DialogAddComponentBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvComponents;
    public final android.widget.TextView tvTitle;

    private DialogAddComponentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.rvComponents = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.home.databinding.DialogAddComponentBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.DialogAddComponentBinding v0_0 = com.yunke.home.R$id.ivClose;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.rvComponents;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tvTitle;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.DialogAddComponentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogAddComponentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogAddComponentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogAddComponentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogAddComponentBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_add_component, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogAddComponentBinding.bind(v2_1);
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
