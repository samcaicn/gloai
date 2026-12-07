package com.yunke.helper.ui.databinding;
public final class ActivityPayVipBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnPay;
    public final android.widget.RelativeLayout rlCompayVip;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView textView21;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvRewardLevel;
    public final com.yunke.helper.ui.VipListView vipProductList;

    private ActivityPayVipBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.RelativeLayout p3, android.widget.TextView p4, com.yunke.view.TitlebarUI p5, android.widget.TextView p6, android.widget.TextView p7, com.yunke.helper.ui.VipListView p8)
    {
        this.rootView = p1;
        this.btnPay = p2;
        this.rlCompayVip = p3;
        this.textView21 = p4;
        this.titlebar = p5;
        this.tvMoney = p6;
        this.tvRewardLevel = p7;
        this.vipProductList = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityPayVipBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361993;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361993));
        if (v4_1 != null) {
            v0_0 = 2131364355;
            android.widget.RelativeLayout v5_0 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364355));
            if (v5_0 != null) {
                v0_0 = 2131364829;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364829));
                if (v6_1 != null) {
                    v0_0 = 2131364893;
                    com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                    if (v7_1 != null) {
                        v0_0 = 2131365549;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365549));
                        if (v8_1 != null) {
                            v0_0 = 2131365797;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365797));
                            if (v9_1 != null) {
                                v0_0 = 2131366356;
                                com.yunke.helper.ui.VipListView v10_1 = ((com.yunke.helper.ui.VipListView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366356));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityPayVipBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityPayVipBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityPayVipBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityPayVipBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityPayVipBinding v2_1 = p2.inflate(2131558625, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityPayVipBinding.bind(v2_1);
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
