package com.yunke.helper.ui.databinding;
public final class DialogAwtDeletePhoneBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvTitle;
    public final android.view.View viewCenter;
    public final android.view.View viewLine;

    private DialogAwtDeletePhoneBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.view.View p6, android.view.View p7)
    {
        this.rootView = p1;
        this.tvLeft = p2;
        this.tvMessage = p3;
        this.tvRight = p4;
        this.tvTitle = p5;
        this.viewCenter = p6;
        this.viewLine = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding bind(android.view.View p10)
    {
        int v0_0 = 2131365468;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365468));
        if (v4_1 != null) {
            v0_0 = 2131365517;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365517));
            if (v5_0 != null) {
                v0_0 = 2131365801;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365801));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366050));
                    if (v7_1 != null) {
                        v0_0 = 2131366303;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366303);
                        if (v8 != null) {
                            v0_0 = 2131366316;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366316);
                            if (v9 != null) {
                                return new com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8, v9);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding v2_1 = p2.inflate(2131559086, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAwtDeletePhoneBinding.bind(v2_1);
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
