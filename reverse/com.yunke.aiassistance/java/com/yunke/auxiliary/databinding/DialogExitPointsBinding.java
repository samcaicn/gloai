package com.yunke.auxiliary.databinding;
public final class DialogExitPointsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibDialogClose;
    public final android.widget.ImageView ivOptionConsumeCheck;
    public final android.widget.ImageView ivOptionNoConsumeCheck;
    public final android.widget.LinearLayout layoutOptionConsume;
    public final android.widget.LinearLayout layoutOptionNoConsume;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDialogTitle;
    public final android.widget.TextView tvOptionConsume;
    public final android.widget.TextView tvOptionNoConsume;

    private DialogExitPointsBinding(android.widget.LinearLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ibDialogClose = p2;
        this.ivOptionConsumeCheck = p3;
        this.ivOptionNoConsumeCheck = p4;
        this.layoutOptionConsume = p5;
        this.layoutOptionNoConsume = p6;
        this.tvDialogTitle = p7;
        this.tvOptionConsume = p8;
        this.tvOptionNoConsume = p9;
        return;
    }

    public static com.yunke.auxiliary.databinding.DialogExitPointsBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.auxiliary.R$id.ibDialogClose;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.auxiliary.R$id.ivOptionConsumeCheck;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.auxiliary.R$id.ivOptionNoConsumeCheck;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.auxiliary.R$id.layoutOptionConsume;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.auxiliary.R$id.layoutOptionNoConsume;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.auxiliary.R$id.tvDialogTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.auxiliary.R$id.tvOptionConsume;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.auxiliary.R$id.tvOptionNoConsume;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.auxiliary.databinding.DialogExitPointsBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.DialogExitPointsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.DialogExitPointsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.DialogExitPointsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.DialogExitPointsBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.dialog_exit_points, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.DialogExitPointsBinding.bind(v2_1);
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
