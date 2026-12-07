package com.yunke.helper.ui.databinding;
public final class ActivityVipActiveBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.LinearLayout container;
    public final android.widget.EditText etCode;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;

    private ActivityVipActiveBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, android.widget.EditText p4, com.yunke.view.TitlebarUI p5)
    {
        this.rootView = p1;
        this.btn = p2;
        this.container = p3;
        this.etCode = p4;
        this.titlebar = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityVipActiveBinding bind(android.view.View p8)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131363047;
            android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363047));
            if (v6_1 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364893));
                if (v7_1 != null) {
                    return new com.yunke.helper.ui.databinding.ActivityVipActiveBinding(((android.widget.LinearLayout) p8), v4_1, ((android.widget.LinearLayout) p8), v6_1, v7_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityVipActiveBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityVipActiveBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityVipActiveBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityVipActiveBinding v2_1 = p2.inflate(2131558694, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityVipActiveBinding.bind(v2_1);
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
