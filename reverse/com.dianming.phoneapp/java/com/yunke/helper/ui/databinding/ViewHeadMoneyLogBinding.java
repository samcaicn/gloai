package com.yunke.helper.ui.databinding;
public final class ViewHeadMoneyLogBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDescribe;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvTaskStart;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUnit;

    private ViewHeadMoneyLogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.tvDescribe = p2;
        this.tvMoney = p3;
        this.tvTaskStart = p4;
        this.tvTitle = p5;
        this.tvUnit = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding bind(android.view.View p9)
    {
        int v0_0 = 2131365281;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365281));
        if (v4_1 != null) {
            v0_0 = 2131365549;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365549));
            if (v5_0 != null) {
                v0_0 = 2131365984;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365984));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                    if (v7_1 != null) {
                        v0_0 = 2131366105;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366105));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding v2_1 = p2.inflate(2131560466, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewHeadMoneyLogBinding.bind(v2_1);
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
