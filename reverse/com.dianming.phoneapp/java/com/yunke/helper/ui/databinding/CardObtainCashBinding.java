package com.yunke.helper.ui.databinding;
public final class CardObtainCashBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView textView23;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvStatus;

    private CardObtainCashBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.textView23 = p2;
        this.tvDate = p3;
        this.tvMoney = p4;
        this.tvStatus = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.CardObtainCashBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364830;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364830));
        if (v4_1 != null) {
            v0_0 = 2131365267;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365267));
            if (v5_0 != null) {
                v0_0 = 2131365549;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365549));
                if (v6_1 != null) {
                    v0_0 = 2131365944;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365944));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.CardObtainCashBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CardObtainCashBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CardObtainCashBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CardObtainCashBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CardObtainCashBinding v2_1 = p2.inflate(2131558949, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CardObtainCashBinding.bind(v2_1);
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
