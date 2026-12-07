package com.yunke.enterprise.databinding;
public final class DialogMainInitBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView dialogMass;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView title;
    public final android.widget.TextView tvButton;

    private DialogMainInitBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.dialogMass = p2;
        this.title = p3;
        this.tvButton = p4;
        return;
    }

    public static com.yunke.enterprise.databinding.DialogMainInitBinding bind(android.view.View p4)
    {
        com.yunke.enterprise.databinding.DialogMainInitBinding v0_0 = com.yunke.enterprise.R$id.dialog_mass;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.enterprise.R$id.title;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.enterprise.R$id.tv_button;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.enterprise.databinding.DialogMainInitBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.DialogMainInitBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.DialogMainInitBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.DialogMainInitBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.DialogMainInitBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.dialog_main_init, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.DialogMainInitBinding.bind(v2_1);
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
