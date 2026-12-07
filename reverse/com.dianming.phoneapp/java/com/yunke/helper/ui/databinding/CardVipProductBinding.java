package com.yunke.helper.ui.databinding;
public final class CardVipProductBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RelativeLayout rlVipContainer;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRewardLevel;
    public final android.widget.TextView tvVipDesc;
    public final android.widget.TextView tvVipMoney;

    private CardVipProductBinding(android.widget.RelativeLayout p1, android.widget.RelativeLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.rlVipContainer = p2;
        this.tvName = p3;
        this.tvRewardLevel = p4;
        this.tvVipDesc = p5;
        this.tvVipMoney = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.CardVipProductBinding bind(android.view.View p7)
    {
        com.yunke.helper.ui.databinding.CardVipProductBinding v0_0 = 2131365595;
        android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131365595));
        if (v3_1 != null) {
            v0_0 = 2131365797;
            android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131365797));
            if (v4_1 != null) {
                v0_0 = 2131366123;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131366123));
                if (v5_1 != null) {
                    v0_0 = 2131366126;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131366126));
                    if (v6_1 != null) {
                        return new com.yunke.helper.ui.databinding.CardVipProductBinding(((android.widget.RelativeLayout) p7), ((android.widget.RelativeLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CardVipProductBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CardVipProductBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CardVipProductBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CardVipProductBinding v2_1 = p2.inflate(2131558955, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CardVipProductBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
