package com.yunke.helper.ui.databinding;
public final class DialogAddressSyncTipsBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvSync;
    public final android.widget.TextView tvTitle;

    private DialogAddressSyncTipsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.tvCancel = p2;
        this.tvMessage = p3;
        this.tvSync = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding bind(android.view.View p8)
    {
        int v0_0 = 2131365114;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365114));
        if (v4_1 != null) {
            v0_0 = 2131365517;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365517));
            if (v5_0 != null) {
                v0_0 = 2131365953;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365953));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366050));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding v2_1 = p2.inflate(2131559079, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding.bind(v2_1);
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
