package com.yunke.helper.ui.databinding;
public final class DialogNewLogOutBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvEnsure;
    public final android.widget.TextView tvMessage;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;

    private DialogNewLogOutBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.view.View p5, android.view.View p6)
    {
        this.rootView = p1;
        this.tvCancel = p2;
        this.tvEnsure = p3;
        this.tvMessage = p4;
        this.viewLine = p5;
        this.viewLine2 = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogNewLogOutBinding bind(android.view.View p9)
    {
        int v0_0 = 2131365114;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365114));
        if (v4_1 != null) {
            v0_0 = 2131365312;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365312));
            if (v5_0 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365517));
                if (v6_1 != null) {
                    v0_0 = 2131366316;
                    android.view.View v7 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366316);
                    if (v7 != null) {
                        v0_0 = 2131366324;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366324);
                        if (v8 != null) {
                            return new com.yunke.helper.ui.databinding.DialogNewLogOutBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7, v8);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogNewLogOutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogNewLogOutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogNewLogOutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogNewLogOutBinding v2_1 = p2.inflate(2131559121, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogNewLogOutBinding.bind(v2_1);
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
