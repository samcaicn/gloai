package com.yunke.helper.ui.databinding;
public final class DialogSelectStringEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView cancel;
    public final android.widget.EditText etEdit;
    public final android.widget.TextView ok;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tv;
    public final android.widget.TextView tvTitle;

    private DialogSelectStringEditBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.EditText p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.cancel = p2;
        this.etEdit = p3;
        this.ok = p4;
        this.tv = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogSelectStringEditBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362037;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362037));
        if (v4_1 != null) {
            v0_0 = 2131363062;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363062));
            if (v5_0 != null) {
                v0_0 = 2131364194;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364194));
                if (v6_1 != null) {
                    v0_0 = 2131364914;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364914));
                    if (v7_1 != null) {
                        v0_0 = 2131366050;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogSelectStringEditBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogSelectStringEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogSelectStringEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogSelectStringEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogSelectStringEditBinding v2_1 = p2.inflate(2131559135, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogSelectStringEditBinding.bind(v2_1);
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
