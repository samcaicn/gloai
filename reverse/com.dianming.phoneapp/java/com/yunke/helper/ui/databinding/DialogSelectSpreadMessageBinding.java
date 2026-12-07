package com.yunke.helper.ui.databinding;
public final class DialogSelectSpreadMessageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnConfirm;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tv1;
    public final android.widget.TextView tv2;
    public final android.widget.TextView tv3;

    private DialogSelectSpreadMessageBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btnConfirm = p2;
        this.tv1 = p3;
        this.tv2 = p4;
        this.tv3 = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding bind(android.view.View p8)
    {
        int v0_0 = 2131361979;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131361979));
        if (v4_1 != null) {
            v0_0 = 2131364948;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364948));
            if (v5_0 != null) {
                v0_0 = 2131364950;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364950));
                if (v6_1 != null) {
                    v0_0 = 2131364951;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364951));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding v2_1 = p2.inflate(2131559133, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogSelectSpreadMessageBinding.bind(v2_1);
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
