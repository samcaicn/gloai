package com.yunke.enterprise.databinding;
public final class DialogDeleteBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView dialogMass;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView title;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvRight;

    private DialogDeleteBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.dialogMass = p2;
        this.title = p3;
        this.tvLeft = p4;
        this.tvRight = p5;
        return;
    }

    public static com.yunke.enterprise.databinding.DialogDeleteBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.enterprise.R$id.dialog_mass;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.enterprise.R$id.title;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.enterprise.R$id.tv_left;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.enterprise.R$id.tv_right;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.enterprise.databinding.DialogDeleteBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.DialogDeleteBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.DialogDeleteBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.DialogDeleteBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.DialogDeleteBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.dialog_delete, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.DialogDeleteBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
