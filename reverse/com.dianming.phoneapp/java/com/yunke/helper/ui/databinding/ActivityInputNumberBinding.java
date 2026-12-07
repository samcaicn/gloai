package com.yunke.helper.ui.databinding;
public final class ActivityInputNumberBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.EditText etNumber;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvClear;
    public final android.widget.TextView tvText;

    private ActivityInputNumberBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.EditText p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btn = p2;
        this.etNumber = p3;
        this.titleBar = p4;
        this.tvClear = p5;
        this.tvText = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityInputNumberBinding bind(android.view.View p9)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131363095;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363095));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131365142;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365142));
                    if (v7_1 != null) {
                        v0_0 = 2131365996;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365996));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityInputNumberBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityInputNumberBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityInputNumberBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityInputNumberBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityInputNumberBinding v2_1 = p2.inflate(2131558580, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityInputNumberBinding.bind(v2_1);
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
