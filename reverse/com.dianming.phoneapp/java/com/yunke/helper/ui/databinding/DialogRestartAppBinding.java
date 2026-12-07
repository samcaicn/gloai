package com.yunke.helper.ui.databinding;
public final class DialogRestartAppBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMsg;
    public final android.widget.TextView tvTopTitle;

    private DialogRestartAppBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivTop = p2;
        this.tvMsg = p3;
        this.tvTopTitle = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogRestartAppBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.DialogRestartAppBinding v0_0 = 2131363808;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363808));
        if (v1_2 != null) {
            v0_0 = 2131365574;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365574));
            if (v2_1 != null) {
                v0_0 = 2131366085;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366085));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.DialogRestartAppBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogRestartAppBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogRestartAppBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogRestartAppBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogRestartAppBinding v2_1 = p2.inflate(2131559129, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogRestartAppBinding.bind(v2_1);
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
