package com.yunke.helper.ui.databinding;
public final class DialogEnterpriseVipBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvTitle;

    private DialogEnterpriseVipBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivTop = p2;
        this.slBtn = p3;
        this.tvMessage = p4;
        this.tvRight = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363808;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363808));
        if (v4_1 != null) {
            v0_0 = 2131364582;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364582));
            if (v5_0 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365517));
                if (v6_1 != null) {
                    v0_0 = 2131365801;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365801));
                    if (v7_1 != null) {
                        v0_0 = 2131366050;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding v2_1 = p2.inflate(2131559102, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogEnterpriseVipBinding.bind(v2_1);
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
